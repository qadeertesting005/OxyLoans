import React, { useState } from "react";
import CustomerIdCreationForm from "./CustomerIdCreationForm.jsx";
import LoanApplication from "./LoanApplication.jsx";
import LoanAppraisal from "./LoanAppraisal.jsx";

export default function App() {
  const [module, setModule] = useState("customer");
  return <>
    <nav className="flex justify-end gap-2 border-b border-slate-200 bg-white px-4 py-2 text-sm"><button className={module === "customer" ? "font-semibold text-[#0F2A43]" : "text-slate-500"} onClick={() => setModule("customer")}>Customer & Linked Parties</button><span className="text-slate-300">|</span><button className={module === "loan" ? "font-semibold text-[#0F2A43]" : "text-slate-500"} onClick={() => setModule("loan")}>Loan Application</button><span className="text-slate-300">|</span><button className={module === "appraisal" ? "font-semibold text-[#0F2A43]" : "text-slate-500"} onClick={() => setModule("appraisal")}>Loan Appraisal</button></nav>
    {module === "customer" ? <CustomerIdCreationForm /> : module === "loan" ? <LoanApplication /> : <LoanAppraisal />}
  </>;
}
