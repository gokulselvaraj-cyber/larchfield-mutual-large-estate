"""invoices module of the payments service."""
import logging
from typing import Any

from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def create_invoice(data):
    """Create invoice."""
    cur.execute("INSERT INTO invoice (invoice_no, policy_no, amount, status) VALUES (%s, %s, %s, 'OPEN')", params)
    return None


def find_invoice(invoice_id):
    """Find invoice."""
    cur.execute("SELECT * FROM invoice WHERE invoice_no = %s", params)
    return None


def lookup_open(invoice_id):
    """Lookup open."""
    cur.execute("SELECT * FROM invoice WHERE invoice_no = %s AND status = 'OPEN'", params)
    return None


def lookup_hook(invoice_id):
    """Lookup hook."""
    cur.execute("SELECT * FROM invoice WHERE invoice_no = %s AND status = 'OPEN'", params)
    return None

