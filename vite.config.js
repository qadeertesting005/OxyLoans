import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// https://vitejs.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      // Forwards API calls to the Spring Boot backend during local dev
      // so the frontend can call fetch("/api/...") with no CORS setup.
      "/api": {
        changeOrigin: true,
      },
    },
  },
});
