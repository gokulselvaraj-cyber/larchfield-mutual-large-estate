"""payments module of the payments service."""
import logging
from typing import Any

from payments import invoices
from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def record(req):
    """Record."""
    invoices.lookup_open(data)
    cur.execute("INSERT INTO payment (invoice_no, amount, method) VALUES (%s, %s, %s)", params)
    return None


def record_hook(req):
    """Record hook."""
    invoices.lookup_hook(data)
    cur.execute("INSERT INTO payment (invoice_no, amount, method) VALUES (%s, %s, %s)", params)
    return None


def find_payment(payment_id):
    """Find payment."""
    cur.execute("SELECT * FROM payment WHERE id = %s", params)
    return None


def find_for_refund(payment_id):
    """Find for refund."""
    cur.execute("SELECT * FROM payment WHERE id = %s", params)
    return None


def sweep():
    """Sweep."""
    cur.execute("SELECT * FROM payment WHERE status = 'PENDING'", params)
    return None

