'use strict';

const TAGS = { promoter: 'PROMOTER', distributor: 'DISTRIBUTOR', buy: 'BUY' };
const MONTHLY_RE = /mensu|monthly|mensual/i;
const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

function splitLines(raw) { /* withheld */ }

function tagOf(lines) { /* withheld */ }

const looksLikePhone = (s) => { /* withheld */ };

function parseOriginalRule(lines) { /* withheld */ }

function parseWhatsAppMessage(rawText) { /* withheld */ }

function hasKnownTag(rawText) { /* withheld */ }

module.exports = { parseWhatsAppMessage, hasKnownTag };
