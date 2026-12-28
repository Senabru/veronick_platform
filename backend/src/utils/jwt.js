'use strict';
const jwt = require('jsonwebtoken');
const crypto = require('crypto');

const accessSecret = () => { /* withheld */ };
const refreshSecret = () => { /* withheld */ };

function signAccessToken(user, deviceId) { /* withheld */ }

function signRefreshToken(user, deviceId) { /* withheld */ }

const verifyAccessToken = (t) => { /* withheld */ };
const verifyRefreshToken = (t) => { /* withheld */ };

module.exports = { signAccessToken, signRefreshToken, verifyAccessToken, verifyRefreshToken };
