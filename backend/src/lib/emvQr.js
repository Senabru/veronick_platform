'use strict';

const DEFAULT_TAGS = { MTN: '26', MOOV: '27', ORANGE: '28' };
const DEFAULT_GUIDS = { MTN: 'MTN.MOMO.BJ', MOOV: 'MOOV.FLOOZ.BJ', ORANGE: 'OM.ORANGE' };

function tlv(id, value) { /* withheld */ }

function crc16(str) { /* withheld */ }

function ascii(s, max) { /* withheld */ }

function operatorConfig(operator, env = process.env) { /* withheld */ }

function buildPayload({ operator, amount, reference, env = process.env }) { /* withheld */ }

function parse(payload) { /* withheld */ }

function verifyCrc(payload) { /* withheld */ }

module.exports = { buildPayload, parse, verifyCrc, crc16, operatorConfig };
