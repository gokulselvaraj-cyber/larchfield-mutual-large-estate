import os


class _Cur:
    def execute(self, sql, args=None):
        return None


class _Producer:
    def send(self, topic, value):
        return None


cur = _Cur()
params = ()
producer = _Producer()
DSN = os.environ.get('PAYMENTS_DSN', 'postgresql://payments@payments-db/payments')
