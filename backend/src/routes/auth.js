'use strict';
const express = require('express');
const bcrypt = require('bcryptjs');
const { z } = require('zod');
const prisma = require('../db/prismaClient');
const { signAccessToken, signRefreshToken, verifyRefreshToken } = require('../utils/jwt');
const { resolveReferralCode, buildReferralLink } = require('../services/referralService');
const { requireAuth } = require('../middleware/auth');
const { authLimiter } = require('../middleware/limits');
const { phoneKey } = require('../lib/phone');
const { sha256 } = require('../lib/shortRef');
const { httpError } = require('../lib/errors');

const router = express.Router();
const PLACEHOLDER_HASH = 'WHATSAPP_ONLY';

const signupSchema = z.object({
  lastName: z.string().trim().min(1), firstName: z.string().trim().min(1),
  country: z.string().trim().optional(), city: z.string().trim().optional(),
  momoPhone: z.string().trim().min(8), whatsappPhone: z.string().trim().optional(),
  email: z.string().trim().toLowerCase().email(), password: z.string().min(8),
  referralCode: z.string().trim().optional(), 
  deviceId: z.string().min(1), deviceLabel: z.string().optional(),
});

async function openSession(user, deviceId, deviceLabel) { /* withheld */ }

router.post('/signup', authLimiter, async (req, res, next) => { /* withheld */ });

const signinSchema = z.object({
  email: z.string().trim().toLowerCase().email(), password: z.string().min(1),
  deviceId: z.string().min(1), deviceLabel: z.string().optional(),
});

router.post('/signin', authLimiter, async (req, res, next) => { /* withheld */ });

router.post('/refresh', async (req, res) => { /* withheld */ });

router.post('/logout', async (req, res, next) => { /* withheld */ });

const changePwSchema = z.object({ currentPassword: z.string().min(1), newPassword: z.string().min(8) });
router.post('/change-password', requireAuth, authLimiter, async (req, res, next) => { /* withheld */ });

router.post('/admin/device/reset', requireAuth, async (req, res, next) => { /* withheld */ });

router.get('/me', requireAuth, async (req, res, next) => { /* withheld */ });

function publicUser(u) { /* withheld */ }

module.exports = router;
