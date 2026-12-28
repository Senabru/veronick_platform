'use strict';
const PERIOD_DAYS = 30;
const DAY = 86400000;

function planTotal(product, plan) { /* withheld */ }

function nextPayment(order, product) { /* withheld */ }

function applyPayment(order, product, payment, now = new Date()) { /* withheld */ }

function commissionAmount(base, rate) { /* withheld */ }

function commissionAmounts(base, rate, levels = 2) { /* withheld */ }

module.exports = { planTotal, nextPayment, applyPayment, commissionAmount, commissionAmounts, PERIOD_DAYS };
