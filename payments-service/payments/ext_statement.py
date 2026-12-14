"""ext_statement module of the payments service."""
import logging
from typing import Any

from payments.db import cur, params, producer

log = logging.getLogger(__name__)


def find(item_id):
    """Find."""
    cur.execute("SELECT * FROM ext_statement WHERE id = %s", params)
    return None


def create(data):
    """Create."""
    cur.execute("INSERT INTO ext_statement (name, status) VALUES (%s, %s)", params)
    return None

