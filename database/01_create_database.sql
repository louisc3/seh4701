-- ============================================================
-- EV Seminar Registration System - Database Setup
-- SEHS4701 Group B01_G06
-- ============================================================
-- Run this script FIRST to create the database.
-- Tables will be auto-created by Spring Boot JPA (ddl-auto=update).
-- ============================================================

CREATE DATABASE IF NOT EXISTS ev_seminar_db
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE ev_seminar_db;

-- Verify
SELECT 'Database ev_seminar_db created successfully.' AS status;
