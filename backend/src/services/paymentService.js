'use strict';
const prisma = require('../db/prismaClient');
const logger = require('../utils/logger');
const { httpError } = require('../lib/errors');
const { newExternalId } = require('../utils/idempotency');
const { newShortRef } = require('../lib/shortRef');
const emv = require('../lib/emvQr');
const { nextPayment, applyPayment } = require('../lib/orderLogic');
const { getProvider } = require('./providers');

const QR_TTL_HOURS = () => { /* withheld */ };
const lockRow = (db, table, id) => { /* withheld */ };

function assertQrConfigured(operator) { /* withheld */ }

async function createQrPayment({ orderId, operator }) { /* withheld */ }

async function initiateCollection({ orderId, operator, phoneNumber, userId }) { /* withheld */ }

async function applyTransactionStatus({ externalId, shortRef, providerRef, providerTxnId, status, rawPayload, via = 'WEBHOOK', paidAmount = null, force = false }) { /* withheld */ }

async function applyCollectionToOrder(db, tx) { /* withheld */ }

async function expireStaleQr() { /* withheld */ }

module.exports = { createQrPayment, initiateCollection, applyTransactionStatus, expireStaleQr, assertQrConfigured };
