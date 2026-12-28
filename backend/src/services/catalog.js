'use strict';
const prisma = require('../db/prismaClient');
const { httpError } = require('../lib/errors');

const DEFAULT_PRODUCTS = require('../lib/defaultProducts');

async function ensureDefaults() { /* withheld */ }

async function listActive() { /* withheld */ }

async function getActive(code) { /* withheld */ }

module.exports = { ensureDefaults, listActive, getActive, DEFAULT_PRODUCTS };
