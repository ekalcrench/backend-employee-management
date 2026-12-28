CREATE TABLE employees (
	id UUID NOT NULL,
	name VARCHAR(255) NOT NULL,
	email VARCHAR(255) NOT NULL,
	address VARCHAR(255),
	
	created_at TIMESTAMPTZ NOT NULL,
	updated_at TIMESTAMPTZ NOT NULL,
	
	CONSTRAINT employees_pkey PRIMARY KEY (id)
);

CREATE UNIQUE INDEX employees_email_key ON employees(email);