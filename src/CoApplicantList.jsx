import React from 'react';
import { coApplicantApi } from './services/api.js';

const TYPE_LABEL = {
  CO_APPLICANT: 'Co-Applicant',
  CO_OBLIGANT: 'Co-Obligant',
  GUARANTOR: 'Guarantor',
};

export default function CoApplicantList({ items, onRemoved }) {
  const handleRemove = async (id) => {
    if (!window.confirm('Remove this linked party from the loan proposal?')) return;
    await coApplicantApi.remove(id);
    onRemoved(id);
  };

  return (
    <div className="list-section">
      <div className="list-header">
        <h2>Linked Parties</h2>
        <span className="count-tag">{items.length} linked</span>
      </div>

      {items.length === 0 ? (
        <div className="empty-state">
          No co-applicants, co-obligants, or guarantors linked yet. Add one using the form above.
        </div>
      ) : (
        items.map((item) => (
          <div key={item.id} className="applicant-row">
            <div className="who">
              <div className="name">
                <span className={`badge badge-${item.applicantType}`}>{TYPE_LABEL[item.applicantType]}</span>
                {item.firstName} {item.lastName}
              </div>
              <div className="meta">
                {item.generatedCustomerId} · {item.mobileNumber}
                {item.emailId ? ` · ${item.emailId}` : ''}
              </div>
            </div>
            <div className="row-actions">
              <button type="button" onClick={() => handleRemove(item.id)}>Remove</button>
            </div>
          </div>
        ))
      )}
    </div>
  );
}
