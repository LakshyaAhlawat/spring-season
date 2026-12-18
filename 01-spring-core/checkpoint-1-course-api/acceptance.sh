#!/usr/bin/env bash
# Acceptance tests for the Course API.
# Start the app first, then run: bash acceptance.sh [base-url]
# Creates its own courses and deletes them afterwards. Exits 1 if any check fails.

BASE_URL="${1:-http://localhost:8080}"
COURSES="${BASE_URL%/}/courses"
passed=0
failed=0
created_ids=()
status=""
body=""

# request METHOD PATH [JSON]: sets $status and $body
request() {
    local args=(-s -m 5 -w '\n%{http_code}' -X "$1")
    if [ -n "${3:-}" ]; then
        args+=(-H 'Content-Type: application/json' -d "$3")
    fi
    local output
    output=$(curl "${args[@]}" "$COURSES$2")
    status="${output##*$'\n'}"
    body="${output%$'\n'*}"
}

# check NAME EXPECTED_STATUS METHOD PATH [JSON] [TEXT_EXPECTED_IN_BODY]
check() {
    request "$3" "$4" "${5:-}"
    if [ "$status" = "$2" ] && [[ "$body" == *"${6:-}"* ]]; then
        passed=$((passed + 1))
        echo "PASS  $1"
    else
        failed=$((failed + 1))
        echo "FAIL  $1: $3 /courses$4 expected $2 ${6:-}, got $status $body"
    fi
}

# Remember the id of the course just created so that it can be deleted later
remember_id() {
    created_id=$(printf '%s' "$body" | sed -n 's/.*"id":\([0-9][0-9]*\).*/\1/p')
    if [ "$status" = "201" ] && [ -n "$created_id" ]; then
        created_ids+=("$created_id")
    else
        echo "Could not create a test course, stopping."
        exit 1
    fi
}

cleanup() {
    local id
    for id in "${created_ids[@]}"; do
        curl -s -m 5 -o /dev/null -X DELETE "$COURSES/$id"
    done
}
trap cleanup EXIT

if ! curl -s -f -m 5 -o /dev/null "$COURSES"; then
    echo "No Course API at $COURSES. Start it with: ./mvnw spring-boot:run"
    exit 1
fi

echo "== Create"
check "trims text and uppercases the code" 201 POST "" '{"code":" zza901 ","title":" Acceptance Alpha ","credits":3}' '"code":"ZZA901","title":"Acceptance Alpha","credits":3'
remember_id; id="$created_id"
check "accepts 2 letters and 1 credit" 201 POST "" '{"code":"ZZ901","title":"Acceptance Low","credits":1}' '"code":"ZZ901"'
remember_id
check "accepts 4 letters and 5 credits" 201 POST "" '{"code":"ZZZA901","title":"Acceptance High","credits":5}' '"code":"ZZZA901"'
remember_id

echo "== Read"
check "lists courses" 200 GET "" "" '"code":"ZZA901"'
check "filters by title, ignoring case" 200 GET "?title=ACCEPTANCE%20ALPHA" "" '"code":"ZZA901"'
check "filters by credits" 200 GET "?credits=5" "" '"code":"ZZZA901"'
check "applies both filters" 200 GET "?title=acceptance&credits=1" "" '"code":"ZZ901"'
check "returns an empty list for no match" 200 GET "?title=no-such-course" "" '[]'
check "finds a course by id" 200 GET "/$id" "" '"code":"ZZA901"'
check "counts courses" 200 GET "/count" "" '"count":'
check "missing course" 404 GET "/999999"
check "non-numeric id" 400 GET "/abc"
check "non-numeric credits filter" 400 GET "?credits=abc"

echo "== Reject bad input"
check "duplicate code" 409 POST "" '{"code":"ZZA901","title":"X","credits":3}'
check "duplicate code in lowercase" 409 POST "" '{"code":"zza901","title":"X","credits":3}'
check "1 letter" 400 POST "" '{"code":"Z902","title":"X","credits":3}'
check "5 letters" 400 POST "" '{"code":"ZZZZZ902","title":"X","credits":3}'
check "2 digits" 400 POST "" '{"code":"ZZA90","title":"X","credits":3}'
check "4 digits" 400 POST "" '{"code":"ZZA9020","title":"X","credits":3}'
check "separator in code" 400 POST "" '{"code":"ZZA,902","title":"X","credits":3}'
check "missing code" 400 POST "" '{"title":"X","credits":3}'
check "blank code" 400 POST "" '{"code":" ","title":"X","credits":3}'
check "missing title" 400 POST "" '{"code":"ZZA902","credits":3}'
check "blank title" 400 POST "" '{"code":"ZZA902","title":" ","credits":3}'
check "missing credits" 400 POST "" '{"code":"ZZA902","title":"X"}'
check "0 credits" 400 POST "" '{"code":"ZZA902","title":"X","credits":0}'
check "6 credits" 400 POST "" '{"code":"ZZA902","title":"X","credits":6}'
check "credits as text" 400 POST "" '{"code":"ZZA902","title":"X","credits":"many"}'
check "broken JSON" 400 POST "" '{bad'
check "empty body" 400 POST ""

echo "== Update"
check "updates a course" 200 PUT "/$id" '{"code":"ZZA901","title":"Acceptance Updated","credits":4}' '"title":"Acceptance Updated","credits":4'
check "keeps the update" 200 GET "/$id" "" '"title":"Acceptance Updated","credits":4'
check "missing course" 404 PUT "/999999" '{"code":"ZZA903","title":"X","credits":3}'
check "code used by another course" 409 PUT "/$id" '{"code":"ZZ901","title":"X","credits":3}'
check "invalid code" 400 PUT "/$id" '{"code":"BAD","title":"X","credits":3}'

echo "== Delete"
check "deletes a course" 204 DELETE "/$id"
check "course is gone" 404 GET "/$id"
check "missing course" 404 DELETE "/999999"

echo "== Request id"
headers=$(curl -s -m 5 -D - -o /dev/null -H 'X-Request-Id: acceptance-1' "$COURSES" | tr -d '\r')
if printf '%s\n' "$headers" | grep -qi '^x-request-id: acceptance-1$'; then
    passed=$((passed + 1)); echo "PASS  returns the request id it was sent"
else
    failed=$((failed + 1)); echo "FAIL  returns the request id it was sent"
fi
headers=$(curl -s -m 5 -D - -o /dev/null "$COURSES" | tr -d '\r')
if printf '%s\n' "$headers" | grep -qiE '^x-request-id: .+'; then
    passed=$((passed + 1)); echo "PASS  creates a request id when none is sent"
else
    failed=$((failed + 1)); echo "FAIL  creates a request id when none is sent"
fi

echo
echo "$passed passed, $failed failed"
[ "$failed" -eq 0 ]
