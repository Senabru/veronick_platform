'use strict';
const rateLimit = require('express-rate-limit');
const json = (error) => { /* withheld */ };
module.exports = {
  authLimiter: rateLimit({ windowMs: 15 * 60 * 1000, max: 30, standardHeaders: true, legacyHeaders: false, message: json('Too many attempts, try again later.') }),
  publicWriteLimiter: rateLimit({ windowMs: 10 * 60 * 1000, max: 40, standardHeaders: true, legacyHeaders: false, message: json('Too many requests, slow down.') }),
};
