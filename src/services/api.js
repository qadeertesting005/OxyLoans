const API_BASE_URL = (import.meta.env.VITE_API_BASE_URL || "https://dui-robinson-towns-appears.trycloudflare.com").replace(/\/$/, "");
const CUSTOMER_API_BASE = `${API_BASE_URL}/api/customers`;
const COAPPLICANT_API_BASE = `${API_BASE_URL}/api/co-applicants`;

const handleResponse = async (response) => {
  const text = await response.text();
  let body = null;
  try {
    body = text ? JSON.parse(text) : null;
  } catch {
    body = text;
  }

  if (!response.ok) {
    const error = new Error(body?.message || response.statusText || `HTTP ${response.status}`);
    error.status = response.status;
    error.body = body;
    throw error;
  }

  return body;
};

export const customerApi = {
  create: async (payload) => {
    const response = await fetch(CUSTOMER_API_BASE, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    return handleResponse(response);
  },
  get: async (id) => {
    const response = await fetch(`${CUSTOMER_API_BASE}/${id}`, {
      headers: { "Content-Type": "application/json" },
    });
    return handleResponse(response);
  },
  getByCode: async (code) => {
    const response = await fetch(`${CUSTOMER_API_BASE}/code/${encodeURIComponent(code)}`, {
      headers: { "Content-Type": "application/json" },
    });
    return handleResponse(response);
  },
};

export const coApplicantApi = {
  list: async (customerId) => {
    const query = customerId ? `?customerId=${encodeURIComponent(customerId)}` : "";
    const response = await fetch(`${COAPPLICANT_API_BASE}${query}`, {
      headers: { "Content-Type": "application/json" },
    });
    return handleResponse(response);
  },

  get: async (id) => {
    const response = await fetch(`${COAPPLICANT_API_BASE}/${id}`, {
      headers: { "Content-Type": "application/json" },
    });
    return handleResponse(response);
  },

  create: async (payload) => {
    const response = await fetch(COAPPLICANT_API_BASE, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    return handleResponse(response);
  },

  update: async (id, payload) => {
    const response = await fetch(`${COAPPLICANT_API_BASE}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    return handleResponse(response);
  },

  remove: async (id) => {
    const response = await fetch(`${COAPPLICANT_API_BASE}/${id}`, {
      method: "DELETE",
      headers: { "Content-Type": "application/json" },
    });
    return handleResponse(response);
  },
};
