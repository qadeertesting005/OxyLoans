# LOS · Customer ID Creation — Frontend

Standalone React (Vite + Tailwind) app for the Customer ID Creation screen of
the Loan Origination System. Talks to the Spring Boot backend at `/api/customers`.

## Structure

```
frontend-project/
├── index.html
├── package.json
├── vite.config.js          # dev proxy: /api -> http://localhost:8080
├── tailwind.config.js
├── postcss.config.js
└── src/
    ├── main.jsx             # React root
    ├── App.jsx               # mounts the form
    ├── CustomerIdCreationForm.jsx   # the 4-tab LOS form (Personal, Communication, Employment, Income & Expenses)
    └── index.css              # Tailwind entry
```

## Prerequisites

- Node.js 18+ and npm
- The Spring Boot backend running locally on port 8080 (see the
  `los-backend-springboot` project), or update the proxy target / API base
  URL to point at a deployed instance.

## Setup

```bash
npm install
npm run dev
```

The app runs at `http://localhost:5173`. API calls to `/api/customers` are
proxied to `http://localhost:8080` by Vite during development (configured in
`vite.config.js`), so no CORS setup is needed locally.

## Production build

```bash
npm run build
npm run preview   # serve the built output locally to sanity-check
```

This outputs static files to `dist/`, deployable to any static host (S3 +
CloudFront, Nginx, Netlify, etc.) behind the same origin as the API, or with
`VITE_API_BASE_URL` set and `CustomerIdCreationForm.jsx` updated to read it
if the API lives on a different origin.

## Notes

- If the backend isn't reachable, the form still completes the flow using a
  locally generated preview Customer ID, so the UI can be demoed on its own.
- Styling uses Tailwind CSS utility classes and `lucide-react` icons — both
  are already declared in `package.json`.
