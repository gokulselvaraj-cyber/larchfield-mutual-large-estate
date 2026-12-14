"""refunds module of the payments service."""
import logging
from typing import Any

from payments import payments
from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def issue(data):
    """Issue."""
    payments.find_for_refund(data)
    cur.execute("INSERT INTO refund (payment_id, amount, reason) VALUES (%s, %s, %s)", params)
    return None

