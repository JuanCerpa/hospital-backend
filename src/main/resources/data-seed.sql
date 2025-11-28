-- =====================================================
-- SEED DATA - Medicamentos con imágenes
-- =====================================================
-- Este script inserta medicamentos de prueba con URLs de imágenes reales
-- Ejecutar este script DESPUÉS de que Spring Boot haya creado las tablas

-- Nota: Las categorías deben coincidir con el enum MedicineCategory:
-- ANALGESIC, ANTIBIOTIC, ANTIHISTAMINE, ANTIDEPRESSANT, VITAMIN, CARDIOVASCULAR, DIABETES, OTHER

INSERT INTO medicines (
    name, 
    generic_name, 
    description, 
    category, 
    manufacturer, 
    stock, 
    min_stock, 
    price, 
    expiration_date, 
    requires_prescription, 
    side_effects, 
    dosage_instructions, 
    active, 
    image_url, 
    created_at,
    updated_at
) VALUES
-- Paracetamol
(
    'Paracetamol', 
    'Acetaminofén', 
    'Analgésico y antipirético eficaz para el control del dolor leve a moderado y reducción de fiebre.', 
    'ANALGESIC', 
    'Genérico', 
    100, 
    10, 
    5.00, 
    '2026-12-31', 
    false, 
    'Náuseas, mareos, reacciones alérgicas leves. En dosis altas puede causar daño hepático.', 
    'Adultos: 500-1000mg cada 6-8 horas. Máximo 4g al día. Tomar con agua, con o sin alimentos.', 
    true, 
    'https://ar.dronline.com.br/cdn-cgi/image/width=3840,quality=75,format=auto/assets/img/products/25090/paracetamol-500mg-gen-rico-tata-blister-10-comprimidos-c1-1.jpg', 
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),

-- Amoxicilina
(
    'Amoxicilina', 
    'Amoxicilina', 
    'Antibiótico de amplio espectro del grupo de las penicilinas, utilizado para tratar infecciones bacterianas.', 
    'ANTIBIOTIC', 
    'Bayer', 
    50, 
    5, 
    12.50, 
    '2025-06-30', 
    true, 
    'Diarrea, náuseas, erupciones cutáneas. En casos raros: reacciones alérgicas graves.', 
    'Adultos: 500mg cada 8 horas o 875mg cada 12 horas. Completar todo el tratamiento incluso si se siente mejor.', 
    true, 
    'https://www.cofepris.gob.mx/recursos/images/alertas/2021/Amoxicilina.jpg', 
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),

-- Ibuprofeno
(
    'Ibuprofeno', 
    'Ibuprofeno', 
    'Antiinflamatorio no esteroideo (AINE) eficaz para el tratamiento del dolor, inflamación y fiebre.', 
    'ANALGESIC', 
    'Pfizer', 
    75, 
    15, 
    8.00, 
    '2027-01-15', 
    false, 
    'Acidez estomacal, náuseas, dolor abdominal. Puede aumentar el riesgo de eventos cardiovasculares.', 
    'Adultos: 400-600mg cada 6-8 horas. Tomar con alimentos para reducir irritación gástrica. Máximo 2400mg/día.', 
    true, 
    'https://quefarmacia.com/wp-content/uploads/2019/10/Ibuprofeno-600-mg-caja-con-10-tabletas-bioquimed-768x768.jpg', 
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),

-- Loratadina
(
    'Loratadina', 
    'Loratadina', 
    'Antihistamínico de segunda generación para el tratamiento de rinitis alérgica y urticaria.', 
    'ANTIHISTAMINE', 
    'MK', 
    200, 
    20, 
    4.50, 
    '2026-05-20', 
    false, 
    'Somnolencia leve, sequedad de boca, dolor de cabeza. Menos sedante que antihistamínicos de primera generación.', 
    'Adultos y niños >12 años: 10mg una vez al día. Puede tomarse con o sin alimentos.', 
    true, 
    'https://farmaciaseconomicas.com.sv/wp-content/uploads/2021/04/LORATADINA-MK-JARABE-1.jpg', 
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
),

-- Omeprazol
(
    'Omeprazol', 
    'Omeprazol', 
    'Inhibidor de la bomba de protones utilizado para reducir la producción de ácido estomacal.', 
    'OTHER', 
    'Genfar', 
    30, 
    5, 
    6.00, 
    '2025-11-11', 
    true, 
    'Dolor de cabeza, náuseas, diarrea, dolor abdominal. Uso prolongado puede afectar absorción de vitamina B12.', 
    'Adultos: 20mg una vez al día en ayunas, 30 minutos antes del desayuno. No masticar ni triturar las cápsulas.', 
    true, 
    'https://prixz.com/salud/wp-content/uploads/2020/03/omeprazol-para-que-sirve-dosis-y-efectos-secundarios.jpg', 
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

-- =====================================================
-- Verificar la inserción
-- =====================================================
-- SELECT * FROM medicines ORDER BY created_at DESC;
