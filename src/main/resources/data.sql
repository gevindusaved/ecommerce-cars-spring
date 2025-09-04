INSERT INTO car (
  vin, car_name, sold, brand, model, variant,
  fuel_type, transmission, body_type, color, link_image,
  manufacture_date, registration_date, date_created,
  engine_capacity, horsepower, mileage, odometer_reading,
  is_new, condition, price, insurance_number, insurance_expiry
) VALUES

-- 1961 Corvette
('1G1YY2165M5100001', '1961 CHEVROLET', false, 'Chevrolet', 'Corvette', 'C1', 'Petrol', 'Manual', 'Convertible', 'Red', '106',
 '1961-05-10', '1961-06-15', NOW(), 5300, 315, 5.5, 89000, false, 'Classic', 98000.00, 'INS0001', '2025-12-31'),

-- 2004 Porsche Carrera GT
('WP0CA29894L000002', 'Porsche Carrera GT', false, 'Porsche', 'Carrera GT', 'Base', 'Petrol', 'Manual', 'Roadster', 'Silver', '107',
 '2004-04-22', '2004-06-10', NOW(),
 5733, 603, 6.7,
 15000, false, 'Excellent', 1200000.00,
 'INS0002', '2026-03-31'),

-- 2025 Toyota Corolla
('JTDBL40E399000003', '2025 Toyota Corolla', true, 'Toyota', 'Corolla', 'LE Hybrid', 'Hybrid', 'CVT', 'Sedan', 'White', '108',
 '2025-01-01', '2025-02-15', NOW(),
 1800, 138, 20.1,
 4500, true, 'New', 26000.00,
 'INS0003', '2026-01-01'),

-- Ford Focus Titanium 1.5 EcoBlue
('WF0AXXWPMAD000004', 'Ford Focus Titanium', false, 'Ford', 'Focus', 'Titanium 1.5 EcoBlue', 'Diesel', 'Manual', 'Hatchback', 'Blue', '109',
 '2023-09-01', '2023-10-05', NOW(),
 1500, 120, 24.5,
 7000, true, 'Excellent', 27000.00,
 'INS0004', '2026-02-01'),

-- 2025 Kia Seltos
('KNDPVCA65M7000005', '2025 Kia Seltos', false, 'Kia', 'Seltos', 'GT Line', 'Petrol', 'Automatic', 'SUV', 'Orange', '110',
 '2025-02-20', '2025-03-10', NOW(),
 1500, 158, 17.0,
 3000, true, 'New', 28000.00,
 'INS0005', '2026-04-20'),

-- Mahindra Thar SUV
('MA1ZD2AF7M2000006', 'Mahindra Thar', false, 'Mahindra', 'Thar', 'LX 4WD', 'Diesel', 'Manual', 'SUV', 'Black', '111',
 '2024-11-01', '2024-12-10', NOW(),
 2184, 130, 15.2,
 9000, true, 'Very Good', 19000.00,
 'INS0006', '2025-12-01'),

-- Porsche 911 Turbo (930)
('WP0ZZZ93ZGS000007', 'Porsche 911 Turbo (930)', false, 'Porsche', '911', 'Turbo 930', 'Petrol', 'Manual', 'Coupe', 'Orange', '112',
 '1984-03-10', '1984-04-01', NOW(),
 3299, 282, 9.5,
 45000, false, 'Classic', 180000.00,
 'INS0007', '2026-06-01'),

-- Porsche 911 GT3 RS
('WP0AF2A91GS000008', 'Porsche 911 GT3 RS', false, 'Porsche', '911', 'GT3 RS', 'Petrol', 'Automatic', 'Coupe', 'Silver', '113',
 '2023-06-15', '2023-07-20', NOW(),
 3996, 518, 7.0,
 2000, true, 'Excellent', 250000.00,
 'INS0008', '2026-06-15');
