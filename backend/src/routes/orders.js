'use strict';
const express = require('express');
const { z } = require('zod');
const prisma = require('../db/prismaClient');
const { requireAuth, optionalAuth } = require('../middleware/auth');
const { publicWriteLimiter } = require('../middleware/limits');
const orderService = require('../services/orderService');

const router = express.Router();

const createSchema = z.object({
  productCode: z.enum(['LOOM', 'PATTERNING']),
  plan: z.enum(['ONE_TIME', 'MONTHLY']),
  lastName: z.string().trim().min(1), firstName: z.string().trim().min(1),
  momoPhone: z.string().trim().min(8), whatsappPhone: z.string().trim().optional(), city: z.string().trim().optional(),
  referralCode: z.string().trim().optional(),
});

router.post('/', publicWriteLimiter, optionalAuth, async (req, res, next) => { /* withheld */ });

router.get('/public/:id', async (req, res, next) => { /* withheld */ });

router.get('/mine', requireAuth, async (req, res, next) => { /* withheld */ });

router.get('/:id', requireAuth, async (req, res, next) => { /* withheld */ });

module.exports = router;
