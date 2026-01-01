INSERT INTO contract_level_type(code,description,min_ral,max_ral)
VALUES
    ('D1', 'Entry Level', 22490, 28000),
    ('D2', 'Worker',      26000, 32000),
    ('D3', 'Senior',      30000, 40000),
    ('Q',  'Quadro',      40000, 55000),
    ('DIR', 'Dirigente',  55000, NULL);

INSERT INTO contract_schedule_type(code, description, weekly_hours, shift_type)
VALUES
    ('FT40', 'Full Time 40 ore settimanali', 40, 'DAY'),
    ('PT30', 'Part Time 30 ore settimanali', 30, 'DAY'),
    ('PT20', 'Part Time 20 ore settimanali', 20, 'DAY'),
    ('TURNI', 'Lavoro su turni', 40, 'SHIFT'),
    ('NOTT', 'Turno notturno', 40, 'NIGHT'),
    ('WKND', 'Weekend Fixed Schedule', 16, 'WEEKEND');

INSERT INTO contract_type(code, name, sector, notes)
VALUES
    ('APPREND',   'Apprendistato',          'General',    'Contratto di apprendistato, durata variabile'),
    ('STAGE',     'Tirocinio',              'General',    'Stage curriculare o extracurriculare'),
    ('CCNL_METAL', 'CCNL Metalmeccanico',   'Industria',  'CCNL metalmeccanici industria'),
    ('CCNL_COMM',  'CCNL Commercio',        'Commercio',  'CCNL terziario e distribuzione'),
    ('CCNL_CRED',  'CCNL Credito',          'Bancario',   'Settore bancario'),
    ('CCNL_ENTI',  'CCNL Enti Locali',      'Pubblico',   'Pubblica amministrazione locali'),
    ('PIVA',      'Collaborazione P.IVA',   'General',    'Collaborazione con partita IVA'),
    ('CONS',      'Contratto di Consulenza','General',    'Consulenza esterna con accordo quadro');


INSERT INTO employment_type(code, description)
VALUES
    ('STANDARD', 'Dipendente standard'),
    ('MANAGER', 'Manager o quadro'),
    ('EXEC', 'Dirigente / Executive'),
    ('TRAINEE', 'Persona in formazione'),
    ('AGENCY', 'Somministrato tramite agenzia'),
    ('EXTERNAL', 'Esterno non dipendente'),
    ('VOL', 'Volontario');
