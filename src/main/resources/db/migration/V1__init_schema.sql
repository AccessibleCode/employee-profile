-- V1: Initial schema for employee-profile service
-- Создаём базовую нормализованную схему под JSON:API контракты

-- =========================
-- PS_PERSON
-- =========================
create table ps_persons (
  id uuid primary key,
  version_type text not null,

  external_id text,
  email text,
  phone text,

  surname_eng text,
  name_eng text,
  patronymic_eng text,

  surname_rus text,
  name_rus text,
  patronymic_rus text,

  birth date,
  gender text,
  dss text,

  created_at timestamptz not null,
  updated_at timestamptz not null,
  last_modified_by text
);

create index idx_ps_persons_external_id on ps_persons(external_id);
create index idx_ps_persons_email on ps_persons(email);


-- =========================
-- LEGAL_ENTITY_PS
-- =========================
create table legal_entity_ps (
  id uuid primary key,
  version_type text not null,

  name text,
  external_id text,
  inn text,
  kpp text,
  ogrn text,
  founding_document text,
  entity_type text,
  phone text,

  created_at timestamptz not null,
  updated_at timestamptz not null,
  last_modified_by text
);

create index idx_legal_entity_ps_external_id on legal_entity_ps(external_id);
create index idx_legal_entity_ps_inn on legal_entity_ps(inn);


-- =========================
-- EMPLOYEE_PROFILE
-- =========================
create table employee_profiles (
  id uuid primary key,
  version_type text not null,

  prid text not null,
  email text not null,
  location text,
  acc_type text,

  person_id uuid references ps_persons(id),
  legal_entity_ps_id uuid references legal_entity_ps(id),

  created_at timestamptz not null,
  updated_at timestamptz not null,
  last_modified_by text
);

create index idx_employee_profiles_prid on employee_profiles(prid);
create index idx_employee_profiles_email on employee_profiles(email);
create index idx_employee_profiles_person_id on employee_profiles(person_id);
create index idx_employee_profiles_legal_entity_ps_id on employee_profiles(legal_entity_ps_id);
