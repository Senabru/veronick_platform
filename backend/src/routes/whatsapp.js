'use strict';
const express = require('express');
const { z } = require('zod');
const prisma = require('../db/prismaClient');
const { requireAuth, requireRole } = require('../middleware/auth');
const { parseWhatsAppMessage, hasKnownTag } = require('../lib/whatsappParser');
const { phoneKey } = require('../lib/phone');
const { sha256 } = require('../lib/shortRef');
const { httpError } = require('../lib/errors');

const router = express.Router();
router.use(requireAuth, requireRole('ADMIN'));
const PLACEHOLDER_HASH = 'WHATSAPP_ONLY';

const memberCard = (u) => { /* withheld */ };
const byPhone = (key) => { /* withheld */ };

router.post('/events', async (req, res, next) => { /* withheld */ });

router.get('/events', async (req, res, next) => { /* withheld */ });

router.post('/events/:id/approve', async (req, res, next) => { /* withheld */ });

router.post('/events/:id/reject', async (req, res, next) => { /* withheld */ });

module.exports = router;
