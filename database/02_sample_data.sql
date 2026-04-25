-- ============================================================
-- EV Seminar Registration System - Sample Data
-- SEHS4701 Group B01_G06
-- ============================================================
-- Run this AFTER the Spring Boot application has started once
-- (JPA auto-creates the tables on first startup).
-- ============================================================

USE ev_seminar_db;

-- Insert 9 Electric Vehicle models for demonstration
INSERT INTO electric_vehicle (model_number, description, picture_url, feature_functions, unit_price, seminar_date, max_seats, current_seats) VALUES
('EV-Sedan-X1', 'Premium electric sedan with cutting-edge autonomous driving capabilities and luxurious interior.', NULL, 'Autopilot Level 3, 600km Range, 0-100km/h in 3.5s, Panoramic Roof, Premium Sound System', 358000.00, '2026-06-15 10:00:00', 50, 0),
('EV-SUV-S2', 'Full-size electric SUV designed for families, combining spacious comfort with powerful performance.', NULL, 'All-Wheel Drive, 550km Range, 7-Seat Configuration, Smart Air Suspension, V2L Capability', 428000.00, '2026-06-20 14:00:00', 40, 0),
('EV-Compact-C3', 'Affordable and efficient compact EV perfect for urban commuting and city driving.', NULL, '400km Range, Fast Charging 30min to 80%, Smart Parking Assist, Connected Car Features', 198000.00, '2026-07-01 10:00:00', 60, 0),
('EV-Sport-R4', 'High-performance electric sports car with track-ready dynamics and head-turning design.', NULL, 'Dual Motor AWD, 0-100km/h in 2.9s, 500km Range, Carbon Fiber Body, Active Aero', 688000.00, '2026-07-10 14:00:00', 30, 0),
('EV-MPV-M5', 'Versatile electric MPV offering maximum flexibility for both business and leisure travel.', NULL, '6-Seat Captain Chairs, 480km Range, Sliding Doors, Entertainment System, Wireless Charging', 318000.00, '2026-07-15 10:00:00', 45, 0),
('EV-Truck-T6', 'Electric pickup truck built for work and adventure with impressive towing capacity.', NULL, '5-Ton Towing, 450km Range, Adaptive Suspension, Bed Outlet 220V, Off-Road Mode', 498000.00, '2026-08-01 10:00:00', 35, 0),
('EV-Coupe-K7', 'Sleek electric coupe combining elegant design with exhilarating driving dynamics.', NULL, 'Rear-Wheel Drive, 520km Range, Matrix LED Headlights, Sport Exhaust Sound, HUD Display', 458000.00, '2026-08-10 14:00:00', 30, 0),
('EV-Mini-N8', 'Ultra-compact city EV designed for maximum maneuverability in tight urban spaces.', NULL, '280km Range, Auto Parking, Compact Design 3.2m Length, Fast Charge, Smart Key', 128000.00, '2026-08-15 10:00:00', 70, 0),
('EV-Luxury-L9', 'Flagship luxury electric limousine with executive-class comfort and cutting-edge technology.', NULL, 'Executive Rear Seats, 650km Range, Massage Seats, 5G Connectivity, AR Navigation, LIDAR', 888000.00, '2026-09-01 14:00:00', 25, 0);

-- Verify
SELECT CONCAT('Inserted ', COUNT(*), ' electric vehicles') AS result FROM electric_vehicle;
