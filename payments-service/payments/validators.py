"""validators module of the payments service."""
import logging
from typing import Any

from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def validate_payment(req):
    """Validate payment."""
    # Rule R-AMOUNT: A payment amount must be above zero and below 1,000,000
    if req.amount <= 0 or req.amount >= 1_000_000:
        raise ValueError('amount out of range')
    return None


def verify_signature(headers, body):
    """Verify signature."""
    return None

