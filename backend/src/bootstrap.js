'use strict';
const bcrypt = require('bcryptjs');
const prisma = require('./db/prismaClient');
const logger = require('./utils/logger');
const defaults = require('./lib/defaultProducts');
const catalog = require('./services/catalog');
const { phoneKey } = require('./lib/phone');

async function bootstrap() { /* withheld */ }
module.exports = { bootstrap };
