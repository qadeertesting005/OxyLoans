import React, { useEffect, useState, useMemo } from "react";
import {
  User, Phone, Briefcase, Wallet, Check, ChevronRight, ChevronLeft,
  AlertCircle, FileCheck2, Building2,
} from "lucide-react";
import { customerApi, coApplicantApi } from "./services/api.js";
import CoApplicantForm from "./CoApplicantForm.jsx";
import CoApplicantList from "./CoApplicantList.jsx";
import { buildPreviewCustomerResult, getCustomerIdForFlow, normalizeCustomerResult } from "./utils/customerFlow.js";

// ---------------------------------------------------------------------------
// Customer ID Creation — Loan Origination System (LOS)
// Matches the four capture tabs from the use case: Personal, Communication,
// Employment, Income & Expenses. On save, the Bank Officer creates a
// Customer ID which becomes the key for all further loan processing.
// ---------------------------------------------------------------------------

// Vite's dev server proxies /api/* to the Spring Boot backend (see vite.config.js).
// In production, point this at your deployed API base URL, e.g. via an env var:
// const API_BASE = import.meta.env.VITE_API_BASE_URL + "/api/customers";

const STEPS = [
  { key: "personal", label: "Personal", icon: User },
  { key: "communication", label: "Communication", icon: Phone },
  { key: "employment", label: "Employment", icon: Briefcase },
  { key: "income", label: "Income & Expenses", icon: Wallet },
];

const initialForm = {
  personal: {
    firstName: "", middleName: "", lastName: "", fatherName: "",
    dateOfBirth: "", gender: "", panNo: "", passportNo: "",
    maritalStatus: "", noOfDependents: "", ageOfDependents: "",
    nationality: "Indian", residentialStatus: "Resident", religion: "",
    educationalQualification: "", earningMemberInFamily: false,
    lengthOfRelationshipYears: "", existingBorrowerStatus: "New",
    isStaff: false, staffAccountNo: "", depositsWithBank: "",
  },
  communication: {
    currentAddressLine1: "", currentAddressLine2: "", currentCity: "",
    currentState: "", currentPincode: "", currentResidenceOwnership: "",
    livingDurationYears: "", permanentAddressLine1: "", permanentAddressLine2: "",
    permanentCity: "", permanentState: "", permanentPincode: "",
    sameAsCurrent: false, mobileNo: "", landlineNo: "", emailId: "",
  },
  employment: {
    occupation: "Salaried", companyName: "", companyAddress: "",
    designation: "", department: "", employeeNo: "", officePhoneNo: "",
    ext: "", fax: "", yearsInCurrentCompany: "", previousEmploymentHistory: "",
    totalLengthOfService: "",
  },
  income: {
    monthlyIncome: "", otherIncome: "", monthlyExpenses: "",
    savings: "", emiPayment: "", stabilityOfIncome: "Stable",
  },
};

function Field({ label, required, children, hint, span }) {
  return (
    <label className={`flex flex-col gap-1.5 ${span ? "sm:col-span-2" : ""}`}>
      <span className="text-[13px] font-medium text-slate-600 tracking-wide">
        {label} {required && <span className="text-rose-500">*</span>}
      </span>
      {children}
      {hint && <span className="text-[11px] text-slate-400">{hint}</span>}
    </label>
  );
}

const inputCls =
  "w-full rounded-md border border-slate-300 bg-white px-3 py-2 text-[14px] text-slate-800 " +
  "placeholder:text-slate-400 focus:outline-none focus:ring-2 focus:ring-[#0F2A43]/30 focus:border-[#0F2A43] transition-colors";

function TextInput(props) {
  return <input {...props} className={inputCls} />;
}
function Select({ options, ...props }) {
  return (
    <select {...props} className={inputCls}>
      <option value="">Select…</option>
      {options.map((o) => (
        <option key={o} value={o}>{o}</option>
      ))}
    </select>
  );
}

export default function CustomerIdCreationForm() {
  const [stepIdx, setStepIdx] = useState(0);
  const [form, setForm] = useState(initialForm);
  const [officer, setOfficer] = useState("");
  const [errors, setErrors] = useState({});
  const [submitting, setSubmitting] = useState(false);
  const [result, setResult] = useState(null); // { customerCode, ... }
  const [apiError, setApiError] = useState("");
  const [coApplicants, setCoApplicants] = useState([]);
  const [loadingCoApplicants, setLoadingCoApplicants] = useState(false);

  const step = STEPS[stepIdx];

  const update = (section, key, value) =>
    setForm((f) => ({ ...f, [section]: { ...f[section], [key]: value } }));

  const validateStep = () => {
    const e = {};
    if (step.key === "personal") {
      if (!form.personal.firstName) e.firstName = "Required";
      if (!form.personal.lastName) e.lastName = "Required";
      if (!form.personal.dateOfBirth) e.dateOfBirth = "Required";
    }
    if (step.key === "communication") {
      if (!form.communication.mobileNo) e.mobileNo = "Required";
      else if (!/^\d{10}$/.test(form.communication.mobileNo)) e.mobileNo = "Enter a 10-digit number";
      if (!form.communication.currentAddressLine1) e.currentAddressLine1 = "Required";
    }
    if (step.key === "income") {
      if (!form.income.monthlyIncome) e.monthlyIncome = "Required";
    }
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const goNext = () => {
    if (!validateStep()) return;
    setStepIdx((i) => Math.min(i + 1, STEPS.length - 1));
  };
  const goBack = () => setStepIdx((i) => Math.max(i - 1, 0));

  const progressPct = useMemo(
    () => ((stepIdx + 1) / STEPS.length) * 100,
    [stepIdx]
  );

  const loadCoApplicants = async (customerId) => {
    const normalizedCustomerId = getCustomerIdForFlow({ customerId }, customerId);
    if (!normalizedCustomerId) {
      setCoApplicants([]);
      return;
    }

    setLoadingCoApplicants(true);
    try {
      const items = await coApplicantApi.list(normalizedCustomerId);
      setCoApplicants(items || []);
    } catch (err) {
      console.warn("Could not load co-applicants", err);
      setCoApplicants([]);
    } finally {
      setLoadingCoApplicants(false);
    }
  };

  const handleCoApplicantCreated = (created) => {
    setCoApplicants((current) => [created, ...current]);
  };

  const handleCoApplicantRemoved = (id) => {
    setCoApplicants((current) => current.filter((item) => item.id !== id));
  };

  useEffect(() => {
    const customerId = getCustomerIdForFlow(result);
    if (customerId) {
      loadCoApplicants(customerId);
    }
  }, [result]);

  const handleSubmit = async () => {
    if (!validateStep()) return;
    if (!officer) {
      setErrors((e) => ({ ...e, officer: "Bank Officer ID required" }));
      return;
    }
    setSubmitting(true);
    setApiError("");

    const payload = {
  createdBy: officer,

  personalDetails: {
    ...form.personal,
    noOfDependents: form.personal.noOfDependents
      ? Number(form.personal.noOfDependents)
      : null,

    lengthOfRelationshipYears:
      form.personal.lengthOfRelationshipYears
        ? Number(form.personal.lengthOfRelationshipYears)
        : null,

    depositsWithBank:
      form.personal.depositsWithBank
        ? Number(form.personal.depositsWithBank)
        : null
  },

  communicationDetails: {
    ...form.communication,

    livingDurationYears:
      form.communication.livingDurationYears
        ? Number(form.communication.livingDurationYears)
        : null
  },

  employmentDetails: {
    ...form.employment,

    yearsInCurrentCompany:
      form.employment.yearsInCurrentCompany
        ? Number(form.employment.yearsInCurrentCompany)
        : null,

    totalLengthOfService:
      form.employment.totalLengthOfService
        ? Number(form.employment.totalLengthOfService)
        : null
  },

  incomeExpenseDetails: {
    ...form.income,

    monthlyIncome: Number(form.income.monthlyIncome),

    otherIncome:
      form.income.otherIncome
        ? Number(form.income.otherIncome)
        : null,

    monthlyExpenses:
      form.income.monthlyExpenses
        ? Number(form.income.monthlyExpenses)
        : null,

    savings:
      form.income.savings
        ? Number(form.income.savings)
        : null,

    emiPayment:
      form.income.emiPayment
        ? Number(form.income.emiPayment)
        : null
  }
};

    try {
      const data = await customerApi.create(payload);
      const normalizedResult = normalizeCustomerResult(data);
      setResult(normalizedResult);
      if (getCustomerIdForFlow(normalizedResult)) {
        loadCoApplicants(getCustomerIdForFlow(normalizedResult));
      }
    } catch (err) {
      // Backend not reachable in this preview — show a locally generated
      // Customer ID so the flow can still be demoed end to end.
      setApiError(`Could not reach the LOS backend (${err.message}). Showing a preview result instead.`);
      const fallback = buildPreviewCustomerResult(form, officer);
      setResult(fallback);
      setCoApplicants([]);
    } finally {
      setSubmitting(false);
    }
  };

  const resetAll = () => {
    setForm(initialForm);
    setOfficer("");
    setResult(null);
    setApiError("");
    setStepIdx(0);
    setErrors({});
  };

  if (result) {
    return (
      <div className="min-h-[600px] w-full bg-[#F5F7FA] p-6 font-sans">
        <div className="w-full max-w-3xl mx-auto bg-white rounded-xl border border-slate-200 shadow-sm overflow-hidden">
          <div className="bg-[#0F2A43] px-6 py-5 flex items-center gap-3">
            <div className="h-9 w-9 rounded-full bg-emerald-500/20 flex items-center justify-center">
              <Check className="h-5 w-5 text-emerald-400" />
            </div>
            <div>
              <p className="text-white font-serif text-lg leading-tight">Customer ID created</p>
              <p className="text-slate-300 text-[12px]">Ready for loan application capture</p>
            </div>
          </div>
          <div className="p-6 space-y-4">
            <div className="rounded-lg border border-slate-200 bg-slate-50 px-4 py-3">
              <p className="text-[11px] uppercase tracking-wider text-slate-500">Customer ID</p>
              <p className="font-mono text-xl text-[#0F2A43] font-semibold">{result.customerCode}</p>
            </div>
            <div className="grid grid-cols-2 gap-3 text-[13px]">
              <div>
                <p className="text-slate-400">Name</p>
                <p className="text-slate-800 font-medium">{result.firstName} {result.lastName}</p>
              </div>
              <div>
                <p className="text-slate-400">Mobile</p>
                <p className="text-slate-800 font-medium">{result.mobileNo || "—"}</p>
              </div>
              <div>
                <p className="text-slate-400">Status</p>
                <p className="text-emerald-600 font-medium">{result.status}</p>
              </div>
              <div>
                <p className="text-slate-400">Created by</p>
                <p className="text-slate-800 font-medium">{officer}</p>
              </div>
            </div>
            {apiError && (
              <div className="flex gap-2 rounded-md bg-amber-50 border border-amber-200 px-3 py-2 text-[12px] text-amber-800">
                <AlertCircle className="h-4 w-4 shrink-0 mt-0.5" />
                <span>{apiError}</span>
              </div>
            )}

            {getCustomerIdForFlow(result) && (
              <div className="space-y-4">
                <div className="rounded-lg border border-slate-200 bg-slate-50 px-4 py-4">
                  <p className="text-sm font-semibold text-slate-700">Linked parties</p>
                  <p className="mt-1 text-sm text-slate-500">
                    Add co-applicants, co-obligants, or guarantors for Customer ID {result.customerCode}.
                  </p>
                </div>

                <div className="space-y-4">
                  <CoApplicantForm
                    customerId={getCustomerIdForFlow(result)}
                    onCreated={handleCoApplicantCreated}
                  />

                  <CoApplicantList
                    items={coApplicants}
                    onRemoved={handleCoApplicantRemoved}
                  />
                  {loadingCoApplicants && (
                    <p className="text-sm text-slate-500">Loading linked parties…</p>
                  )}
                  {!loadingCoApplicants && coApplicants.length === 0 && (
                    <p className="text-sm text-slate-500">No linked parties yet. Add one above.</p>
                  )}
                </div>
              </div>
            )}

            <button
              onClick={resetAll}
              className="w-full rounded-md bg-[#0F2A43] text-white text-[14px] font-medium py-2.5 hover:bg-[#16385a] transition-colors"
            >
              Capture another customer
            </button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-[720px] w-full bg-[#F5F7FA] font-sans">
      {/* Header */}
      <div className="bg-[#0F2A43] px-6 sm:px-10 py-5 flex items-center gap-3">
        <div className="h-9 w-9 rounded-md bg-white/10 flex items-center justify-center">
          <Building2 className="h-5 w-5 text-white" />
        </div>
        <div>
          <p className="text-white font-serif text-[17px] leading-tight">Loan Origination System</p>
          <p className="text-slate-300 text-[12px]">Customer ID Creation</p>
        </div>
      </div>

      <div className="max-w-3xl mx-auto px-4 sm:px-6 py-8">
        {/* Officer ID */}
        <div className="mb-6 flex flex-col sm:flex-row sm:items-center gap-3 bg-white border border-slate-200 rounded-lg px-4 py-3">
          <span className="text-[13px] font-medium text-slate-600 sm:w-40 shrink-0">Bank Officer ID <span className="text-rose-500">*</span></span>
          <input
            value={officer}
            onChange={(e) => setOfficer(e.target.value)}
            placeholder="e.g. BO-1042"
            className={inputCls + " sm:max-w-xs"}
          />
          {errors.officer && <span className="text-[12px] text-rose-500">{errors.officer}</span>}
        </div>

        {/* Stepper */}
        <div className="mb-8">
          <div className="flex justify-between mb-2">
            {STEPS.map((s, i) => {
              const Icon = s.icon;
              const active = i === stepIdx;
              const done = i < stepIdx;
              return (
                <button
                  key={s.key}
                  onClick={() => setStepIdx(i)}
                  className="flex flex-col items-center gap-1.5 flex-1 group"
                >
                  <div
                    className={`h-9 w-9 rounded-full flex items-center justify-center border-2 transition-colors
                      ${active ? "border-[#0F2A43] bg-[#0F2A43] text-white" :
                        done ? "border-[#0F2A43] bg-white text-[#0F2A43]" :
                        "border-slate-300 bg-white text-slate-400"}`}
                  >
                    {done ? <Check className="h-4 w-4" /> : <Icon className="h-4 w-4" />}
                  </div>
                  <span className={`text-[11px] font-medium ${active ? "text-[#0F2A43]" : "text-slate-400"}`}>
                    {s.label}
                  </span>
                </button>
              );
            })}
          </div>
          <div className="h-1 rounded-full bg-slate-200 overflow-hidden">
            <div
              className="h-full bg-[#0F2A43] transition-all duration-300"
              style={{ width: `${progressPct}%` }}
            />
          </div>
        </div>

        {/* Form card */}
        <div className="bg-white border border-slate-200 rounded-xl shadow-sm p-6 sm:p-8">
          {step.key === "personal" && (
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-x-5 gap-y-4">
              <Field label="First Name" required>
                <TextInput value={form.personal.firstName} onChange={(e) => update("personal", "firstName", e.target.value)} />
                {errors.firstName && <ErrText>{errors.firstName}</ErrText>}
              </Field>
              <Field label="Middle Name">
                <TextInput value={form.personal.middleName} onChange={(e) => update("personal", "middleName", e.target.value)} />
              </Field>
              <Field label="Last Name" required>
                <TextInput value={form.personal.lastName} onChange={(e) => update("personal", "lastName", e.target.value)} />
                {errors.lastName && <ErrText>{errors.lastName}</ErrText>}
              </Field>
              <Field label="Father's Name">
                <TextInput value={form.personal.fatherName} onChange={(e) => update("personal", "fatherName", e.target.value)} />
              </Field>
              <Field label="Date of Birth" required>
                <TextInput type="date" value={form.personal.dateOfBirth} onChange={(e) => update("personal", "dateOfBirth", e.target.value)} />
                {errors.dateOfBirth && <ErrText>{errors.dateOfBirth}</ErrText>}
              </Field>
              <Field label="Gender">
                <Select options={["Male", "Female", "Other"]} value={form.personal.gender} onChange={(e) => update("personal", "gender", e.target.value)} />
              </Field>
              <Field label="PAN No">
                <TextInput value={form.personal.panNo} onChange={(e) => update("personal", "panNo", e.target.value.toUpperCase())} placeholder="ABCDE1234F" />
              </Field>
              <Field label="Passport No">
                <TextInput value={form.personal.passportNo} onChange={(e) => update("personal", "passportNo", e.target.value)} />
              </Field>
              <Field label="Marital Status">
                <Select options={["Single", "Married", "Divorced", "Widowed"]} value={form.personal.maritalStatus} onChange={(e) => update("personal", "maritalStatus", e.target.value)} />
              </Field>
              <Field label="No. of Dependents">
                <TextInput type="number" min="0" value={form.personal.noOfDependents} onChange={(e) => update("personal", "noOfDependents", e.target.value)} />
              </Field>
              <Field label="Age of Dependents" hint="Comma separated, e.g. 8, 14">
                <TextInput value={form.personal.ageOfDependents} onChange={(e) => update("personal", "ageOfDependents", e.target.value)} />
              </Field>
              <Field label="Nationality">
                <TextInput value={form.personal.nationality} onChange={(e) => update("personal", "nationality", e.target.value)} />
              </Field>
              <Field label="Residential Status">
                <Select options={["Resident", "NRI", "Foreign National"]} value={form.personal.residentialStatus} onChange={(e) => update("personal", "residentialStatus", e.target.value)} />
              </Field>
              <Field label="Religion">
                <TextInput value={form.personal.religion} onChange={(e) => update("personal", "religion", e.target.value)} />
              </Field>
              <Field label="Educational Qualification" span>
                <Select options={["High School", "Graduate", "Post Graduate", "Doctorate", "Other"]} value={form.personal.educationalQualification} onChange={(e) => update("personal", "educationalQualification", e.target.value)} />
              </Field>
              <Field label="Length of Relationship with Bank (yrs)">
                <TextInput type="number" step="0.5" value={form.personal.lengthOfRelationshipYears} onChange={(e) => update("personal", "lengthOfRelationshipYears", e.target.value)} />
              </Field>
              <Field label="Existing Borrower Status">
                <Select options={["New", "Existing"]} value={form.personal.existingBorrowerStatus} onChange={(e) => update("personal", "existingBorrowerStatus", e.target.value)} />
              </Field>

              <div className="sm:col-span-2 flex flex-wrap gap-6 pt-1">
                <Checkbox label="Earning member in family" checked={form.personal.earningMemberInFamily} onChange={(v) => update("personal", "earningMemberInFamily", v)} />
                <Checkbox label="Bank staff" checked={form.personal.isStaff} onChange={(v) => update("personal", "isStaff", v)} />
              </div>
              {form.personal.isStaff && (
                <>
                  <Field label="Staff Account No">
                    <TextInput value={form.personal.staffAccountNo} onChange={(e) => update("personal", "staffAccountNo", e.target.value)} />
                  </Field>
                  <Field label="Deposits with Bank">
                    <TextInput type="number" value={form.personal.depositsWithBank} onChange={(e) => update("personal", "depositsWithBank", e.target.value)} />
                  </Field>
                </>
              )}
            </div>
          )}

          {step.key === "communication" && (
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-x-5 gap-y-4">
              <p className="sm:col-span-2 text-[12px] font-semibold uppercase tracking-wider text-slate-400 mt-1">Current Address</p>
              <Field label="Address Line 1" required span>
                <TextInput value={form.communication.currentAddressLine1} onChange={(e) => update("communication", "currentAddressLine1", e.target.value)} />
                {errors.currentAddressLine1 && <ErrText>{errors.currentAddressLine1}</ErrText>}
              </Field>
              <Field label="Address Line 2" span>
                <TextInput value={form.communication.currentAddressLine2} onChange={(e) => update("communication", "currentAddressLine2", e.target.value)} />
              </Field>
              <Field label="City">
                <TextInput value={form.communication.currentCity} onChange={(e) => update("communication", "currentCity", e.target.value)} />
              </Field>
              <Field label="State">
                <TextInput value={form.communication.currentState} onChange={(e) => update("communication", "currentState", e.target.value)} />
              </Field>
              <Field label="Pincode">
                <TextInput value={form.communication.currentPincode} onChange={(e) => update("communication", "currentPincode", e.target.value)} />
              </Field>
              <Field label="Residence Ownership">
                <Select options={["Owned", "Rented", "Parental", "Company Provided"]} value={form.communication.currentResidenceOwnership} onChange={(e) => update("communication", "currentResidenceOwnership", e.target.value)} />
              </Field>
              <Field label="Living Duration (yrs)">
                <TextInput type="number" step="0.5" value={form.communication.livingDurationYears} onChange={(e) => update("communication", "livingDurationYears", e.target.value)} />
              </Field>

              <p className="sm:col-span-2 text-[12px] font-semibold uppercase tracking-wider text-slate-400 mt-3">Permanent Address</p>
              <label className="sm:col-span-2 flex items-center gap-2 text-[13px] text-slate-600 -mt-2">
                <input
                  type="checkbox"
                  checked={form.communication.sameAsCurrent}
                  onChange={(e) => {
                    const same = e.target.checked;
                    update("communication", "sameAsCurrent", same);
                    if (same) {
                      setForm((f) => ({
                        ...f,
                        communication: {
                          ...f.communication,
                          sameAsCurrent: true,
                          permanentAddressLine1: f.communication.currentAddressLine1,
                          permanentAddressLine2: f.communication.currentAddressLine2,
                          permanentCity: f.communication.currentCity,
                          permanentState: f.communication.currentState,
                          permanentPincode: f.communication.currentPincode,
                        },
                      }));
                    }
                  }}
                  className="h-4 w-4 rounded border-slate-300 text-[#0F2A43] focus:ring-[#0F2A43]/30"
                />
                Same as current address
              </label>
              <Field label="Address Line 1" span>
                <TextInput disabled={form.communication.sameAsCurrent} value={form.communication.permanentAddressLine1} onChange={(e) => update("communication", "permanentAddressLine1", e.target.value)} />
              </Field>
              <Field label="City">
                <TextInput disabled={form.communication.sameAsCurrent} value={form.communication.permanentCity} onChange={(e) => update("communication", "permanentCity", e.target.value)} />
              </Field>
              <Field label="State">
                <TextInput disabled={form.communication.sameAsCurrent} value={form.communication.permanentState} onChange={(e) => update("communication", "permanentState", e.target.value)} />
              </Field>

              <p className="sm:col-span-2 text-[12px] font-semibold uppercase tracking-wider text-slate-400 mt-3">Contact</p>
              <Field label="Mobile No" required>
                <TextInput value={form.communication.mobileNo} onChange={(e) => update("communication", "mobileNo", e.target.value.replace(/\D/g, ""))} maxLength={10} placeholder="10-digit mobile number" />
                {errors.mobileNo && <ErrText>{errors.mobileNo}</ErrText>}
              </Field>
              <Field label="Landline No">
                <TextInput value={form.communication.landlineNo} onChange={(e) => update("communication", "landlineNo", e.target.value)} />
              </Field>
              <Field label="Email ID" span>
                <TextInput type="email" value={form.communication.emailId} onChange={(e) => update("communication", "emailId", e.target.value)} />
              </Field>
            </div>
          )}

          {step.key === "employment" && (
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-x-5 gap-y-4">
              <Field label="Occupation">
                <Select options={["Salaried", "Self-Employed", "Professional", "Business Owner", "Retired"]} value={form.employment.occupation} onChange={(e) => update("employment", "occupation", e.target.value)} />
              </Field>
              <Field label="Name of the Company">
                <TextInput value={form.employment.companyName} onChange={(e) => update("employment", "companyName", e.target.value)} />
              </Field>
              <Field label="Address of the Company" span>
                <TextInput value={form.employment.companyAddress} onChange={(e) => update("employment", "companyAddress", e.target.value)} />
              </Field>
              <Field label="Designation">
                <TextInput value={form.employment.designation} onChange={(e) => update("employment", "designation", e.target.value)} />
              </Field>
              <Field label="Department">
                <TextInput value={form.employment.department} onChange={(e) => update("employment", "department", e.target.value)} />
              </Field>
              <Field label="Employee No">
                <TextInput value={form.employment.employeeNo} onChange={(e) => update("employment", "employeeNo", e.target.value)} />
              </Field>
              <Field label="Office Phone No">
                <TextInput value={form.employment.officePhoneNo} onChange={(e) => update("employment", "officePhoneNo", e.target.value)} />
              </Field>
              <Field label="Ext">
                <TextInput value={form.employment.ext} onChange={(e) => update("employment", "ext", e.target.value)} />
              </Field>
              <Field label="Fax">
                <TextInput value={form.employment.fax} onChange={(e) => update("employment", "fax", e.target.value)} />
              </Field>
              <Field label="Years in Current Company">
                <TextInput type="number" step="0.5" value={form.employment.yearsInCurrentCompany} onChange={(e) => update("employment", "yearsInCurrentCompany", e.target.value)} />
              </Field>
              <Field label="Total Length of Service (yrs)">
                <TextInput type="number" step="0.5" value={form.employment.totalLengthOfService} onChange={(e) => update("employment", "totalLengthOfService", e.target.value)} />
              </Field>
              <Field label="Previous Employment History" span>
                <textarea
                  value={form.employment.previousEmploymentHistory}
                  onChange={(e) => update("employment", "previousEmploymentHistory", e.target.value)}
                  rows={3}
                  className={inputCls}
                />
              </Field>
            </div>
          )}

          {step.key === "income" && (
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-x-5 gap-y-4">
              <Field label="Monthly Income" required>
                <TextInput type="number" value={form.income.monthlyIncome} onChange={(e) => update("income", "monthlyIncome", e.target.value)} />
                {errors.monthlyIncome && <ErrText>{errors.monthlyIncome}</ErrText>}
              </Field>
              <Field label="Other Income">
                <TextInput type="number" value={form.income.otherIncome} onChange={(e) => update("income", "otherIncome", e.target.value)} />
              </Field>
              <Field label="Monthly Expenses">
                <TextInput type="number" value={form.income.monthlyExpenses} onChange={(e) => update("income", "monthlyExpenses", e.target.value)} />
              </Field>
              <Field label="Savings">
                <TextInput type="number" value={form.income.savings} onChange={(e) => update("income", "savings", e.target.value)} />
              </Field>
              <Field label="EMI Payment">
                <TextInput type="number" value={form.income.emiPayment} onChange={(e) => update("income", "emiPayment", e.target.value)} />
              </Field>
              <Field label="Stability of Income">
                <Select options={["Stable", "Unstable"]} value={form.income.stabilityOfIncome} onChange={(e) => update("income", "stabilityOfIncome", e.target.value)} />
              </Field>

              <div className="sm:col-span-2 mt-2 rounded-lg border border-slate-200 bg-slate-50 px-4 py-3 flex items-start gap-2">
                <FileCheck2 className="h-4 w-4 text-[#0F2A43] mt-0.5 shrink-0" />
                <p className="text-[12px] text-slate-500">
                  Saving this record creates the Customer ID and enables the Bank Officer to
                  proceed with loan detail capture in LOS.
                </p>
              </div>
            </div>
          )}
        </div>

        {/* Nav buttons */}
        <div className="flex items-center justify-between mt-6">
          <button
            onClick={goBack}
            disabled={stepIdx === 0}
            className="flex items-center gap-1 text-[14px] font-medium text-slate-500 disabled:opacity-30 hover:text-slate-700 transition-colors"
          >
            <ChevronLeft className="h-4 w-4" /> Back
          </button>

          {stepIdx < STEPS.length - 1 ? (
            <button
              onClick={goNext}
              className="flex items-center gap-1 rounded-md bg-[#0F2A43] text-white text-[14px] font-medium px-5 py-2.5 hover:bg-[#16385a] transition-colors"
            >
              Next <ChevronRight className="h-4 w-4" />
            </button>
          ) : (
            <button
              onClick={handleSubmit}
              disabled={submitting}
              className="flex items-center gap-2 rounded-md bg-emerald-600 text-white text-[14px] font-medium px-5 py-2.5 hover:bg-emerald-700 transition-colors disabled:opacity-60"
            >
              {submitting ? "Creating…" : "Save & Create Customer ID"}
              {!submitting && <Check className="h-4 w-4" />}
            </button>
          )}
        </div>
      </div>
    </div>
  );
}

function ErrText({ children }) {
  return (
    <span className="flex items-center gap-1 text-[11px] text-rose-500">
      <AlertCircle className="h-3 w-3" /> {children}
    </span>
  );
}

function Checkbox({ label, checked, onChange }) {
  return (
    <label className="flex items-center gap-2 text-[13px] text-slate-600">
      <input
        type="checkbox"
        checked={checked}
        onChange={(e) => onChange(e.target.checked)}
        className="h-4 w-4 rounded border-slate-300 text-[#0F2A43] focus:ring-[#0F2A43]/30"
      />
      {label}
    </label>
  );
}
