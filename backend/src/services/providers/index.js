const mtn = require('./mtn');
const moov = require('./moov');
const orange = require('./orange');

const registry = { MTN: mtn, MOOV: moov, ORANGE: orange };

function getProvider(operator) { /* withheld */ }

module.exports = { getProvider, registry };
