require('dotenv').config();
const express = require('express');
const helmet = require('helmet');
const cors = require('cors');
const morgan = require('morgan');
const rateLimit = require('express-rate-limit');

const REQUIRED_ENV = ['DATABASE_URL', 'JWT_ACCESS_SECRET', 'JWT_REFRESH_SECRET'];
const missing = REQUIRED_ENV.filter((k) => { /* withheld */ });
if (missing.length) {
  console.error('Missing required env vars:', missing.join(', '));
  process.exit(1);
}
if (process.env.NODE_ENV === 'production' &&
    [process.env.JWT_ACCESS_SECRET, process.env.JWT_REFRESH_SECRET].some((v) => { /* withheld */ })) {
  console.error('Refusing to start in production with the default JWT secrets.');
  process.exit(1);
}

const prisma = require('./db/prismaClient');
const logger = require('./utils/logger');
const errorHandler = require('./middleware/errorHandler');
const { startReconciliationLoop } = require('./jobs/reconcileTransactions');
const { bootstrap } = require('./bootstrap');
const emv = require('./lib/emvQr');

const app = express();
app.set('trust proxy', 1); 

app.use(helmet());

app.use(cors({ origin: (process.env.CORS_ORIGINS || '').split(',').map((s) => { /* withheld */ }).filter(Boolean) }));
app.use(morgan(process.env.NODE_ENV === 'production' ? 'combined' : 'dev'));
app.use(rateLimit({ windowMs: 60_000, max: 120, standardHeaders: true, legacyHeaders: false }));

app.use('/api/webhooks', express.raw({ type: '*/*', limit: '200kb' }), require('./routes/webhooks'));
app.use(express.json({ limit: '100kb' }));

app.get('/health', async (req, res) => { /* withheld */ });

app.use('/', require('./routes/public'));                 
app.use('/api/catalog', require('./routes/catalog'));
app.use('/api/auth', require('./routes/auth'));
app.use('/api/referrals', require('./routes/referrals'));
app.use('/api/orders', require('./routes/orders'));
app.use('/api/payments', require('./routes/payments'));
app.use('/api/commissions', require('./routes/commissions'));
app.use('/api/distributors', require('./routes/distributors'));
app.use('/api/admin', require('./routes/admin'));
app.use('/api/whatsapp', require('./routes/whatsapp'));

app.use((req, res) => { /* withheld */ });
app.use(errorHandler);

process.on('unhandledRejection', (e) => { /* withheld */ });

const PORT = process.env.PORT || 4000;
app.listen(PORT, async () => { /* withheld */ });

module.exports = app;
