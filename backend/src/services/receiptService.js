'use strict';
const prisma = require('../db/prismaClient');
const { parseReceipt } = require('../lib/receiptParser');
const { phoneKey } = require('../lib/phone');
const { sha256 } = require('../lib/shortRef');
const { httpError } = require('../lib/errors');
const paymentService = require('./paymentService');

async function ingestReceipt({ rawText, sender, sourcePackage }) { /* withheld */ }

async function tryMatch(receipt) { /* withheld */ }

async function attachReceipt(receiptId, transactionId) { /* withheld */ }

module.exports = { ingestReceipt, attachReceipt };
