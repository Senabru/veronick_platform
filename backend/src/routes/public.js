'use strict';
const express = require('express');
const prisma = require('../db/prismaClient');
const router = express.Router();

const esc = (s) => { /* withheld */ };
const PKG = () => { /* withheld */ };

router.get('/.well-known/assetlinks.json', (req, res) => { /* withheld */ });

router.get('/r/:code', async (req, res) => { /* withheld */ });

module.exports = router;
