'use strict';
const express = require('express');
const { getProvider } = require('../services/providers');
const paymentService = require('../services/paymentService');
const logger = require('../utils/logger');
const router = express.Router();

function handleProviderWebhook(operatorKey) { /* withheld */ }

router.post('/mtn', handleProviderWebhook('MTN'));
router.post('/moov', handleProviderWebhook('MOOV'));
router.post('/orange', handleProviderWebhook('ORANGE'));
module.exports = router;
