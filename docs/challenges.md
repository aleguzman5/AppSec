# Challenges

## Standards and safety
- Maintain high code standards (clarity, correctness, and security hygiene).
- Vulnerabilities are scoped and isolated for learning and must not compromise the overall application.
- Challenges may detect payload patterns to provide feedback without executing them.

## SQLi via broken login
Status: complete

### Goal
Trigger a SQL error by injecting a single quote into the login fields.

### Steps to reproduce
1. Run the app: `mvn spring-boot:run`
2. Open `http://localhost:8080/login` (landing page is at `/`)
3. Use username `'s` (or `admin'`) and any password
4. Observe a 500 Whitelabel error page (default Spring error)
5. In DevTools → Network → response headers, read `X-Debug-SQL` for the full query

### What this teaches
- Why string concatenation in SQL is dangerous
- How malformed input breaks query syntax
- How server errors can leak sensitive details via response metadata

### Next idea
Add a safe version using prepared statements for comparison.

## DOM XSS via search
Status: in progress

### Goal
Trigger the challenge banner by entering a common DOM XSS payload pattern in the search bar.

### Steps to reproduce
1. Run the app: `mvn spring-boot:run`
2. Open `http://localhost:8080/`
3. Use a search query such as `<iframe src="javascript:alert(`xss`)">`
4. Observe the "Perform a DOM XSS attack" banner
5. When the exact payload is used, a simulated alert modal appears (no script is executed)
6. Click any badge to return to the landing page

### What this teaches
- How unsafe DOM rendering can enable XSS
- Why input handling and output encoding are critical
- How to recognize suspicious payload patterns
