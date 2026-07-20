import test from 'node:test';
import assert from 'node:assert/strict';
import { buildPreviewCustomerResult, getCustomerIdForFlow, normalizeCustomerResult } from './customerFlow.js';

test('normalizeCustomerResult coerces string and number ids', () => {
  assert.equal(normalizeCustomerResult({ customerId: '42' }).customerId, 42);
  assert.equal(normalizeCustomerResult({ customerId: 7 }).customerId, 7);
});

test('getCustomerIdForFlow returns null for missing ids', () => {
  assert.equal(getCustomerIdForFlow({ customerId: null }), null);
  assert.equal(getCustomerIdForFlow({ customerId: '' }), null);
});

test('buildPreviewCustomerResult creates a usable fallback customer id', () => {
  const preview = buildPreviewCustomerResult(
    { personal: { firstName: 'Asha', lastName: 'Patel' }, communication: { mobileNo: '9876543210' } },
    'BO-1042',
    99,
  );

  assert.equal(preview.customerId, 99);
  assert.equal(preview.createdBy, 'BO-1042');
  assert.match(preview.customerCode, /^CUST-/);
});
