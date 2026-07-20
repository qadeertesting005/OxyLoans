export function coerceCustomerId(value) {
  if (value === null || value === undefined || value === "") {
    return null;
  }

  if (typeof value === "number") {
    return Number.isFinite(value) ? value : null;
  }

  const parsed = Number(value);
  return Number.isFinite(parsed) ? parsed : null;
}

export function normalizeCustomerResult(result, fallbackCustomerId = null) {
  if (!result || typeof result !== "object") {
    return { customerId: fallbackCustomerId };
  }

  return {
    ...result,
    customerId: coerceCustomerId(result.customerId ?? result.id ?? fallbackCustomerId),
  };
}

export function getCustomerIdForFlow(result, fallbackCustomerId = null) {
  return normalizeCustomerResult(result, fallbackCustomerId).customerId;
}

export function buildPreviewCustomerResult(form, officer, fallbackCustomerId = null) {
  const previewId = fallbackCustomerId ?? Date.now();

  return normalizeCustomerResult(
    {
      customerId: previewId,
      customerCode: `CUST-${new Date().getFullYear()}-${String(Math.floor(Math.random() * 900000) + 100000)}`,
      status: "ACTIVE",
      firstName: form?.personal?.firstName ?? "",
      lastName: form?.personal?.lastName ?? "",
      mobileNo: form?.communication?.mobileNo ?? "",
      createdBy: officer ?? "",
    },
    previewId,
  );
}
