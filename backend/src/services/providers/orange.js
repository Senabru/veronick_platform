const axios = require('axios').create({ timeout: 15000 });
const logger = require('../../utils/logger');
const { verifyHmacSignature } = require('../../utils/hmac');

let cachedToken = null;
let cachedExpiry = 0;

async function getAccessToken() { /* withheld */ }

async function collect({ externalId, phoneNumber, amount, currency }) { /* withheld */ }

async function disburse({ externalId, phoneNumber, amount, currency }) { /* withheld */ }

async function checkStatus({ externalId }) { /* withheld */ }

function verifyWebhook({ payloadRaw, headers }) { /* withheld */ }

function parseWebhook(body) { /* withheld */ }

module.exports = { collect, disburse, checkStatus, verifyWebhook, parseWebhook };
