'use strict';
const prisma = require('../db/prismaClient');
const { httpError } = require('../lib/errors');
const { phoneKey } = require('../lib/phone');
const { planTotal, nextPayment } = require('../lib/orderLogic');
const { resolveReferralCode } = require('./referralService');
const catalog = require('./catalog');

async function upsertOrder({ authUserId, input }) { /* withheld */ }

function publicOrderView(order, product) { /* withheld */ }

module.exports = { upsertOrder, publicOrderView };
