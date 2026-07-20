import React, { useMemo, useState } from 'react';
import { coApplicantApi } from './services/api.js';

const APPLICANT_TYPES = [
  { value: 'CO_APPLICANT', label: 'Co-Applicant', desc: 'Jointly liable, shares loan ownership' },
  { value: 'CO_OBLIGANT', label: 'Co-Obligant', desc: 'Jointly liable, no ownership share' },
  { value: 'GUARANTOR', label: 'Guarantor', desc: 'Backs repayment if applicant defaults' },
];

const STEPS = ['Personal', 'Communication', 'Employment', 'Income & Expenses'];

const EMPTY_FORM = {
  applicantType: 'CO_APPLICANT',
  firstName: '', middleName: '', lastName: '', fatherName: '',
  dateOfBirth: '', gender: '', maritalStatus: '', nomineeName: '', nomineeRelation: '',
  phoneNumber: '', mobileNumber: '', emailId: '',
  residenceAddress: '', officeAddress: '', permanentAddress: '', district: '', state: '',
  employmentType: '', companyName: '', designation: '', employmentOfficeAddress: '',
  experienceYears: '', experienceMonths: '',
  monthlyIncome: '', monthlyExpenses: '', emiPayment: '',
};

const REQUIRED_BY_STEP = {
  0: ['firstName', 'lastName', 'dateOfBirth'],
  1: ['mobileNumber'],
  2: [],
  3: [],
};

function validateField(name, value) {
  switch (name) {
    case 'firstName':
    case 'lastName':
      return value.trim() ? '' : 'This field is required';
    case 'dateOfBirth':
      if (!value) return 'Date of birth is required';
      return new Date(value) < new Date() ? '' : 'Date of birth must be in the past';
    case 'mobileNumber':
      if (!value) return 'Mobile number is required';
      return /^[0-9]{10}$/.test(value) ? '' : 'Enter a 10-digit mobile number';
    case 'phoneNumber':
      return !value || /^[0-9]{6,15}$/.test(value) ? '' : 'Enter a valid phone number';
    case 'emailId':
      return !value || /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value) ? '' : 'Enter a valid email address';
    default:
      return '';
  }
}

export default function CoApplicantForm({ customerId, onCreated }) {
  const [form, setForm] = useState(EMPTY_FORM);
  const [errors, setErrors] = useState({});
  const [step, setStep] = useState(0);
  const [submitting, setSubmitting] = useState(false);
  const [banner, setBanner] = useState(null);

  const age = useMemo(() => {
    if (!form.dateOfBirth) return '';
    const dob = new Date(form.dateOfBirth);
    if (Number.isNaN(dob.getTime())) return '';
    const diff = Date.now() - dob.getTime();
    return Math.floor(diff / (365.25 * 24 * 60 * 60 * 1000));
  }, [form.dateOfBirth]);

  const setField = (name, value) => {
    setForm((f) => ({ ...f, [name]: value }));
    if (errors[name]) setErrors((e) => ({ ...e, [name]: '' }));
  };

  const validateStep = (stepIndex) => {
    const fields = REQUIRED_BY_STEP[stepIndex];
    const stepErrors = {};
    fields.forEach((f) => {
      const msg = validateField(f, form[f]);
      if (msg) stepErrors[f] = msg;
    });
    // also validate any optional-but-formatted fields touched on this step
    if (stepIndex === 1) {
      const phoneMsg = validateField('phoneNumber', form.phoneNumber);
      const emailMsg = validateField('emailId', form.emailId);
      if (phoneMsg) stepErrors.phoneNumber = phoneMsg;
      if (emailMsg) stepErrors.emailId = emailMsg;
    }
    setErrors((e) => ({ ...e, ...stepErrors }));
    return Object.keys(stepErrors).length === 0;
  };

  const goNext = () => {
    if (!validateStep(step)) return;
    setStep((s) => Math.min(s + 1, STEPS.length - 1));
  };

  const goBack = () => setStep((s) => Math.max(s - 1, 0));

  const goToStep = (target) => {
    if (target <= step) { setStep(target); return; }
    for (let i = step; i < target; i++) {
      if (!validateStep(i)) return;
    }
    setStep(target);
  };

  const resetForm = () => {
    setForm(EMPTY_FORM);
    setErrors({});
    setStep(0);
  };

  const handleSubmit = async () => {
    if (!validateStep(0) || !validateStep(1)) {
      setBanner({ type: 'error', text: 'Please resolve the highlighted fields before submitting.' });
      return;
    }
    setSubmitting(true);
    setBanner(null);
    try {
      const payload = {
        customerId,
        applicantType: form.applicantType,
        firstName: form.firstName,
        middleName: form.middleName,
        lastName: form.lastName,
        fatherName: form.fatherName,
        dateOfBirth: form.dateOfBirth || null,
        age: age || null,
        gender: form.gender || null,
        maritalStatus: form.maritalStatus || null,
        nomineeName: form.nomineeName,
        nomineeRelation: form.nomineeRelation,
        phoneNumber: form.phoneNumber,
        mobileNumber: form.mobileNumber,
        emailId: form.emailId,
        residenceAddress: form.residenceAddress,
        officeAddress: form.officeAddress,
        permanentAddress: form.permanentAddress,
        district: form.district,
        state: form.state,
        employmentType: form.employmentType || null,
        companyName: form.companyName,
        designation: form.designation,
        employmentOfficeAddress: form.employmentOfficeAddress,
        experienceYears: form.experienceYears ? Number(form.experienceYears) : null,
        experienceMonths: form.experienceMonths ? Number(form.experienceMonths) : null,
        monthlyIncome: form.monthlyIncome ? Number(form.monthlyIncome) : null,
        monthlyExpenses: form.monthlyExpenses ? Number(form.monthlyExpenses) : null,
        emiPayment: form.emiPayment ? Number(form.emiPayment) : null,
      };
      const created = await coApplicantApi.create(payload);
      setBanner({ type: 'success', text: `${labelFor(form.applicantType)} added — Customer ID ${created.generatedCustomerId}` });
      onCreated?.(created);
      resetForm();
    } catch (err) {
      const apiMsg = err?.body?.message || err?.message || 'Could not save this record. Please try again.';
      setBanner({ type: 'error', text: apiMsg });
      const fieldErrors = err?.body?.fieldErrors;
      if (fieldErrors) setErrors((e) => ({ ...e, ...fieldErrors }));
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="card form-card">
      <p className="section-sub" style={{ marginBottom: 18 }}>
        Link a party to this loan proposal. Choose the relationship, then complete their details below.
      </p>

      <div className="applicant-type-row">
        {APPLICANT_TYPES.map((t) => (
          <button
            type="button"
            key={t.value}
            className={`type-pill ${form.applicantType === t.value ? 'active' : ''}`}
            onClick={() => setField('applicantType', t.value)}
          >
            <div className="type-label">{t.label}</div>
            <div className="type-desc">{t.desc}</div>
          </button>
        ))}
      </div>

      <div className="stepper">
        {STEPS.map((label, i) => (
          <div
            key={label}
            className={`step ${i === step ? 'active' : ''} ${i < step ? 'complete' : ''}`}
            onClick={() => goToStep(i)}
          >
            <span className="step-num">{i + 1}</span>
            {label}
          </div>
        ))}
      </div>

      {banner && (
        <div className={`banner ${banner.type === 'success' ? 'banner-success' : 'banner-error'}`}>
          {banner.text}
        </div>
      )}

      {step === 0 && (
        <PersonalStep form={form} setField={setField} errors={errors} age={age} />
      )}
      {step === 1 && (
        <CommunicationStep form={form} setField={setField} errors={errors} />
      )}
      {step === 2 && (
        <EmploymentStep form={form} setField={setField} errors={errors} />
      )}
      {step === 3 && (
        <IncomeStep form={form} setField={setField} errors={errors} />
      )}

      <div className="form-actions">
        <div>
          {step > 0 && (
            <button type="button" className="btn btn-ghost" onClick={goBack}>Back</button>
          )}
        </div>
        <div>
          {step < STEPS.length - 1 ? (
            <button type="button" className="btn btn-primary" onClick={goNext}>Continue</button>
          ) : (
            <button type="button" className="btn btn-primary" disabled={submitting} onClick={handleSubmit}>
              {submitting ? 'Saving…' : 'Save & Create Customer ID'}
            </button>
          )}
        </div>
      </div>
    </div>
  );
}

function labelFor(value) {
  return APPLICANT_TYPES.find((t) => t.value === value)?.label || value;
}

function Field({ label, required, error, span2, children }) {
  return (
    <div className={`field ${span2 ? 'span-2' : ''} ${error ? 'has-error' : ''}`}>
      <label>{label}{required && <span className="req">*</span>}</label>
      {children}
      {error && <span className="error-text">{error}</span>}
    </div>
  );
}

function PersonalStep({ form, setField, errors, age }) {
  return (
    <>
      <h3 className="section-title">Personal Details</h3>
      <p className="section-sub">Legal name and identity details as per the applicant's official documents.</p>
      <div className="field-grid">
        <Field label="First Name" required error={errors.firstName}>
          <input value={form.firstName} onChange={(e) => setField('firstName', e.target.value)} />
        </Field>
        <Field label="Middle Name">
          <input value={form.middleName} onChange={(e) => setField('middleName', e.target.value)} />
        </Field>
        <Field label="Last Name" required error={errors.lastName}>
          <input value={form.lastName} onChange={(e) => setField('lastName', e.target.value)} />
        </Field>
        <Field label="Father's Name">
          <input value={form.fatherName} onChange={(e) => setField('fatherName', e.target.value)} />
        </Field>
        <Field label="Date of Birth" required error={errors.dateOfBirth}>
          <input type="date" value={form.dateOfBirth} onChange={(e) => setField('dateOfBirth', e.target.value)} />
        </Field>
        <Field label="Age">
          <input value={age} disabled placeholder="Calculated from date of birth" />
        </Field>
        <Field label="Gender">
          <select value={form.gender} onChange={(e) => setField('gender', e.target.value)}>
            <option value="">Select</option>
            <option value="MALE">Male</option>
            <option value="FEMALE">Female</option>
            <option value="OTHER">Other</option>
          </select>
        </Field>
        <Field label="Marital Status">
          <select value={form.maritalStatus} onChange={(e) => setField('maritalStatus', e.target.value)}>
            <option value="">Select</option>
            <option value="SINGLE">Single</option>
            <option value="MARRIED">Married</option>
            <option value="DIVORCED">Divorced</option>
            <option value="WIDOWED">Widowed</option>
          </select>
        </Field>
        <Field label="Nominee Name">
          <input value={form.nomineeName} onChange={(e) => setField('nomineeName', e.target.value)} />
        </Field>
        <Field label="Nominee Relation">
          <input value={form.nomineeRelation} onChange={(e) => setField('nomineeRelation', e.target.value)} />
        </Field>
      </div>
    </>
  );
}

function CommunicationStep({ form, setField, errors }) {
  return (
    <>
      <h3 className="section-title">Communication Details</h3>
      <p className="section-sub">How the bank will reach this person, and where they can be located.</p>
      <div className="field-grid">
        <Field label="Phone Number" error={errors.phoneNumber}>
          <input value={form.phoneNumber} onChange={(e) => setField('phoneNumber', e.target.value)} />
        </Field>
        <Field label="Mobile Number" required error={errors.mobileNumber}>
          <input value={form.mobileNumber} onChange={(e) => setField('mobileNumber', e.target.value)} placeholder="10-digit mobile" />
        </Field>
        <Field label="Email ID" span2 error={errors.emailId}>
          <input type="email" value={form.emailId} onChange={(e) => setField('emailId', e.target.value)} />
        </Field>
        <Field label="Residence Address" span2>
          <textarea value={form.residenceAddress} onChange={(e) => setField('residenceAddress', e.target.value)} />
        </Field>
        <Field label="Office Address" span2>
          <textarea value={form.officeAddress} onChange={(e) => setField('officeAddress', e.target.value)} />
        </Field>
        <Field label="Permanent Address" span2>
          <textarea value={form.permanentAddress} onChange={(e) => setField('permanentAddress', e.target.value)} />
        </Field>
        <Field label="District">
          <input value={form.district} onChange={(e) => setField('district', e.target.value)} />
        </Field>
        <Field label="State">
          <input value={form.state} onChange={(e) => setField('state', e.target.value)} />
        </Field>
      </div>
    </>
  );
}

function EmploymentStep({ form, setField, errors }) {
  return (
    <>
      <h3 className="section-title">Employment Details</h3>
      <p className="section-sub">Used to assess repayment capacity alongside income details.</p>
      <div className="field-grid">
        <Field label="Employment Type">
          <select value={form.employmentType} onChange={(e) => setField('employmentType', e.target.value)}>
            <option value="">Select</option>
            <option value="SALARIED">Salaried</option>
            <option value="SELF_EMPLOYED">Self-Employed</option>
            <option value="BUSINESS">Business</option>
            <option value="PROFESSIONAL">Professional</option>
            <option value="UNEMPLOYED">Unemployed</option>
            <option value="RETIRED">Retired</option>
          </select>
        </Field>
        <Field label="Company Name">
          <input value={form.companyName} onChange={(e) => setField('companyName', e.target.value)} />
        </Field>
        <Field label="Designation">
          <input value={form.designation} onChange={(e) => setField('designation', e.target.value)} />
        </Field>
        <Field label="Experience (Years)" error={errors.experienceYears}>
          <input type="number" min="0" value={form.experienceYears} onChange={(e) => setField('experienceYears', e.target.value)} />
        </Field>
        <Field label="Experience (Months)" error={errors.experienceMonths}>
          <input type="number" min="0" max="11" value={form.experienceMonths} onChange={(e) => setField('experienceMonths', e.target.value)} />
        </Field>
        <Field label="Office Address" span2>
          <textarea value={form.employmentOfficeAddress} onChange={(e) => setField('employmentOfficeAddress', e.target.value)} />
        </Field>
      </div>
    </>
  );
}

function IncomeStep({ form, setField, errors }) {
  return (
    <>
      <h3 className="section-title">Income &amp; Expenses Details</h3>
      <p className="section-sub">Monthly cash flow figures, used to calculate eligibility ratios.</p>
      <div className="field-grid">
        <Field label="Monthly Income" error={errors.monthlyIncome}>
          <input type="number" min="0" step="0.01" value={form.monthlyIncome} onChange={(e) => setField('monthlyIncome', e.target.value)} />
        </Field>
        <Field label="Monthly Expenses" error={errors.monthlyExpenses}>
          <input type="number" min="0" step="0.01" value={form.monthlyExpenses} onChange={(e) => setField('monthlyExpenses', e.target.value)} />
        </Field>
        <Field label="EMI Payment" error={errors.emiPayment}>
          <input type="number" min="0" step="0.01" value={form.emiPayment} onChange={(e) => setField('emiPayment', e.target.value)} />
        </Field>
      </div>
    </>
  );
}
