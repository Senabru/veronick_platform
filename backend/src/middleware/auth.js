'use strict';
const { verifyAccessToken } = require('../utils/jwt');

function requireAuth(req, res, next) { /* withheld */ }

function optionalAuth(req, res, next) { /* withheld */ }

function requireRole(...roles) { /* withheld */ }

module.exports = { requireAuth, optionalAuth, requireRole };
