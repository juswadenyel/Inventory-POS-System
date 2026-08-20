# API Data Contract

Base URL: `http://localhost:8080/api` (or the `VITE_API_URL` value). All JSON requests use `Content-Type: application/json`.

## Register a user

`POST /auth/register` creates a POS user. The password is sent only over the request and is hashed with BCrypt by the backend; it is never returned or stored by the React app.

Request body:
```json
{"name":"Noreen Santos","email":"noreen@example.com","password":"safePass123"}
```

| Field | Type | Rules |
|---|---|---|
| name | string | required, maximum 80 characters |
| email | string | required, valid email |
| password | string | required, 8–72 characters |

Success: **201 Created**
```json
{"id":1,"name":"Noreen Santos","email":"noreen@example.com","message":"Registration successful. Please log in."}
```

Errors: **400 Bad Request** for duplicate email or invalid data. Example: `{"message":"An account with that email already exists."}`. Bean-validation errors also use HTTP 400.

## Log in

`POST /auth/login` verifies the email and BCrypt password hash.

Request body:
```json
{"email":"noreen@example.com","password":"safePass123"}
```

| Field | Type | Rules |
|---|---|---|
| email | string | required, valid email |
| password | string | required |

Success: **200 OK**
```json
{"id":1,"name":"Noreen Santos","email":"noreen@example.com","message":"Login successful."}
```

Errors: **400 Bad Request** for invalid credentials or malformed request. Example: `{"message":"Invalid email or password."}`.

## Frontend behavior

`frontend/src/App.jsx` sends both requests through `fetch` in `src/api.js`. Browser required-field and email checks run first, then custom validation checks that passwords match and are at least eight characters. On successful login, only the returned user identity is stored in `sessionStorage` as `pos-user`; the password is neither retained nor rendered. The dashboard is shown after that response, and logout removes the session entry.
