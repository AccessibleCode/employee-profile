-- V1: Seed initial data for local/dev
-- Важно: порядок вставок!
-- Сначала справочники (ps_persons, legal_entity_ps), потом employee_profiles (у него FK на них).

-- -------------------------
-- PS_PERSON
-- -------------------------
insert into ps_persons (
  id, version_type,
  external_id, email, phone,
  surname_eng, name_eng, patronymic_eng,
  surname_rus, name_rus, patronymic_rus,
  birth, gender, dss,
  created_at, updated_at, last_modified_by
) values (
  '11111111-1111-1111-1111-111111111111', '1',
  '13', 'i.ivanov@mail.mail', '+70000000000',
  'Ivanov', 'Ivan', 'Ivanovich',
  'Иванов', 'Иван', 'Иванович',
  '1997-05-26', 'Male', 'Yes',
  '2024-03-15T12:00:00Z', '2024-03-20T14:30:00Z', 'admin'
)
on conflict (id) do nothing;

-- -------------------------
-- LEGAL_ENTITY_PS
-- -------------------------
insert into legal_entity_ps (
  id, version_type,
  name, external_id, inn, kpp, ogrn, founding_document, entity_type, phone,
  created_at, updated_at, last_modified_by
) values (
  '123e4567-e89b-12d3-a456-426614174000', '1.1',
  'Akme', '13', '7743013902', '770301001', '1147746123456', 'название документа', 'head', '+71111111111',
  '2024-03-15T12:00:00Z', '2024-03-20T14:30:00Z', 'admin'
)
on conflict (id) do nothing;

-- -------------------------
-- EMPLOYEE_PROFILE
-- -------------------------
insert into employee_profiles (
  id, version_type,
  prid, email, location, acc_type,
  person_id, legal_entity_ps_id,
  created_at, updated_at, last_modified_by
) values (
  '3fa85f64-5717-4562-b3fc-2c963f66afa6', '1',
  '12345', 'example@domain.com', 'Office', 'Staff',
  '11111111-1111-1111-1111-111111111111',
  '123e4567-e89b-12d3-a456-426614174000',
  '2024-03-15T12:00:00Z', '2024-03-20T14:30:00Z', 'admin'
)
on conflict (id) do nothing;
