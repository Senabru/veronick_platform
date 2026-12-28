'use strict';
const axios = require('axios');
const logger = require('../../utils/logger');
const { verifyHmacSignature } = require('../../utils/hmac');

const http = axios.create({ timeout: 15000 });
const tokens = {};

const KEYS = () => { /* withheld */ };
const currencyOf = (c) => { /* withheld */ };

async function getToken(product) { /* withheld */ }

async function request(product, path, body, externalId, extra = {}) { /* withheld */ }

async function collect({ externalId, phoneNumber, amount, currency }) { /* withheld */ }

async function disburse({ externalId, phoneNumber, amount, currency }) { /* withheld */ }

async function checkStatus({ externalId, direction }) { /* withheld */ }

function verifyWebhook({ payloadRaw, headers }) { /* withheld */ }

function parseWebhook(body) { /* withheld */ }

module.exports = { collect, disburse, checkStatus, verifyWebhook, parseWebhook };
