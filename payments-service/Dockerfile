FROM python:3.12-slim
WORKDIR /srv
COPY requirements.txt .
RUN pip install -r requirements.txt
COPY payments /srv/payments
CMD ["python", "-m", "payments.main"]
