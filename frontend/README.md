# Frontend

Run `npm install` then `npm run dev`. Optionally create `.env` with `VITE_API_URL=http://localhost:8080/api`.

Camera barcode scanning requires HTTPS or `localhost` and a browser camera permission. The app uses `@zxing/browser`; USB barcode scanners also work when they send the code into an input integration you add.
# Authentication addition

The React frontend now includes the laboratory authentication requirements:

- `Register` and `Login` screens with links between them.
- Client validation, success notices, API error notices, and loading state.
- Successful login routes into the existing POS dashboard; logout returns to Login.
- Passwords use `<input type="password">`, are transmitted only to the matching endpoint, and are not placed in browser storage.
- The backend hashes passwords with BCrypt and persists only `password_hash` (mapped from `passwordHash`) in the `app_users` table.

See `../API-CONTRACT.md` for endpoint examples.
