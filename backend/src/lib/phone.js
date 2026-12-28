'use strict';

const OPERATOR_PREFIXES = {
  MTN: ['42', '46', '50', '51', '52', '53', '54', '55', '56', '57', '58', '59', '61', '62', '66', '67', '69', '90', '91', '96', '97'],
  MOOV: ['45', '60', '63', '64', '65', '68', '94', '95', '98', '99'],
};

function digits(s) { /* withheld */ }

function toNational10(phone) { /* withheld */ }

function phoneKey(phone) { /* withheld */ }

function toWhatsAppIntl(phone) { /* withheld */ }

function toMsisdn(phone, format = process.env.PAYOUT_MSISDN_FORMAT || 'intl10') { /* withheld */ }

function detectOperator(phone) { /* withheld */ }

module.exports = { digits, toNational10, phoneKey, toWhatsAppIntl, toMsisdn, detectOperator, OPERATOR_PREFIXES };
