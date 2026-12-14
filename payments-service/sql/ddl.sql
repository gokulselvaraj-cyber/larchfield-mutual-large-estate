CREATE TABLE invoice (invoice_no text primary key, policy_no text not null, amount numeric(12,2) not null, status text not null, updated_at timestamptz);
CREATE TABLE payment (id serial primary key, invoice_no text not null, amount numeric(12,2) not null, method text, status text default 'PENDING');
CREATE TABLE refund (id serial primary key, payment_id int not null, amount numeric(12,2) not null, reason text);
CREATE TABLE ledger_entry (id serial primary key, policy_no text, amount numeric(12,2), reconciled boolean default false);
CREATE TABLE audit_log (id serial primary key, event text, at timestamptz default now());
CREATE TABLE ext_mandate (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_chargeback (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_fee (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_tax (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_currency (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_bank (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_card (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_remittance (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_settlement (id serial primary key, name text, status text, updated_at timestamptz);
CREATE TABLE ext_statement (id serial primary key, name text, status text, updated_at timestamptz);

CREATE FUNCTION fn_post_ledger() RETURNS trigger AS $$
BEGIN
    INSERT INTO ledger_entry (policy_no, amount) VALUES (NEW.invoice_no, NEW.amount);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_payment_received AFTER INSERT ON payment FOR EACH ROW EXECUTE FUNCTION fn_post_ledger();

CREATE FUNCTION fn_check_invoice_status() RETURNS trigger AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_invoice_status BEFORE UPDATE ON invoice FOR EACH ROW EXECUTE FUNCTION fn_check_invoice_status();

CREATE FUNCTION fn_ext_mandate_stamp() RETURNS trigger AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_ext_mandate_stamp BEFORE UPDATE ON ext_mandate FOR EACH ROW EXECUTE FUNCTION fn_ext_mandate_stamp();

CREATE FUNCTION fn_ext_chargeback_stamp() RETURNS trigger AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_ext_chargeback_stamp BEFORE UPDATE ON ext_chargeback FOR EACH ROW EXECUTE FUNCTION fn_ext_chargeback_stamp();

CREATE FUNCTION fn_ext_fee_stamp() RETURNS trigger AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_ext_fee_stamp BEFORE UPDATE ON ext_fee FOR EACH ROW EXECUTE FUNCTION fn_ext_fee_stamp();

CREATE FUNCTION fn_ext_tax_stamp() RETURNS trigger AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_ext_tax_stamp BEFORE UPDATE ON ext_tax FOR EACH ROW EXECUTE FUNCTION fn_ext_tax_stamp();
