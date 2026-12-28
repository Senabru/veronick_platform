'use strict';
const express = require('express');
const { z } = require('zod');
const prisma = require('../db/prismaClient');
const { requireAuth } = require('../middleware/auth');
const { publicWriteLimiter } = require('../middleware/limits');
const paymentService = require('../services/paymentService');
const orderService = require('../services/orderService');

const router = express.Router();

function txView(tx, withQr = false) { /* withheld */ }

router.post('/qr', publicWriteLimiter, async (req, res, next) => { /* withheld */ });

router.get('/:externalId', async (req, res, next) => { /* withheld */ });

router.post('/collect', requireAuth, async (req, res, next) => { /* withheld */ });

module.exports = router;
