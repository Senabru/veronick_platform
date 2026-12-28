'use strict';
const express = require('express');
const crypto = require('crypto');
const prisma = require('../db/prismaClient');
const { requireAuth } = require('../middleware/auth');
const { httpError } = require('../lib/errors');
const router = express.Router();

router.post('/apply', requireAuth, async (req, res, next) => { /* withheld */ });

module.exports = router;
