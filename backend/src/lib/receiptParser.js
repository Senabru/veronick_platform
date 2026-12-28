'use strict';

const { toNational10 } = require('./phone');

const INCOMING_RE = /re[cç]u|received|credit|crédit|dépôt|depot|paiement re[cç]u|payment received/i;
const AMOUNT_RE = /(\d{1,3}(?:[ .,]\d{3})+|\d+)(?:[.,]\d{1,2})?\s*(?:FCFA|XOF|F\s?CFA|CFA)/gi;
const NOT_THE_PAYMENT_RE = /solde|balance|frais|fee|commission/i;

function operatorOf(text, sender) { /* withheld */ }

function parseAmount(t) { /* withheld */ }

function parsePayerPhone(t) { /* withheld */ }

function parseTxnId(t) { /* withheld */ }

function parseReceipt(text, sender = '') { /* withheld */ }

module.exports = { parseReceipt };
