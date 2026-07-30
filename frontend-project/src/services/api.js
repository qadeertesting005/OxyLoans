// By default the Spring Boot API runs on port 9878 on the same machine/LAN host
// serving this Vite application.  VITE_API_BASE_URL can still override this
// for a deployed environment.
const localApiBaseUrl = `${window.location.protocol}//${window.location.hostname}:9878`;
const API_BASE_URL = (import.meta.env.VITE_API_BASE_URL || localApiBaseUrl).replace(/\/$/, "");
const CUSTOMER_API_BASE = `${API_BASE_URL}/api/customers`;
const COAPPLICANT_API_BASE = `${API_BASE_URL}/api/co-applicants`;
const LOAN_APPLICATION_API_BASE = `${API_BASE_URL}/api/loan-applications`;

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

export const loanApplicationApi = {
  products: async () => handleResponse(await fetch(`${API_BASE_URL}/api/loan-products`)),
  create: async (payload) => handleResponse(await fetch(LOAN_APPLICATION_API_BASE, {
    method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify(payload),
  })),
  getByCustomer: async (customerId) => handleResponse(await fetch(`${CUSTOMER_API_BASE}/${encodeURIComponent(customerId)}/loan-applications`)),
};

const LOAN_APPRAISAL_API_BASE = `${API_BASE_URL}/api/loan-appraisal`;
export const loanAppraisalApi = {
  get: (loanId) => handleResponse(fetch(`${LOAN_APPRAISAL_API_BASE}/${loanId}`)),
  create: (payload) => handleResponse(fetch(LOAN_APPRAISAL_API_BASE, {method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(payload)})),
  update: (id,payload) => handleResponse(fetch(`${LOAN_APPRAISAL_API_BASE}/${id}`, {method:"PUT",headers:{"Content-Type":"application/json"},body:JSON.stringify(payload)})),
  submit: (id,performedBy) => handleResponse(fetch(`${LOAN_APPRAISAL_API_BASE}/${id}/submit?performedBy=${encodeURIComponent(performedBy)}`, {method:"POST"})),
  processNote: (id) => handleResponse(fetch(`${LOAN_APPRAISAL_API_BASE}/${id}/process-note`))
};
