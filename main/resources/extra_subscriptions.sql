-- ================================================================
--  EXTRA SUBSCRIPTIONS — varied counts per plan per month
--  Run this in MySQL Workbench against: subscription_db
--  Existing subscription IDs: 1-16, these start at 17+
-- ================================================================

USE subscription_db;

INSERT INTO subscription (start_date, end_date, status, user_id, plan_id) VALUES

-- ── January 2025 additions ───────────────────────────────────────
-- Target counts: Basic=3, Standard=2, Professional=2, Enterprise=1, Starter=0, ProAnnual=1
-- Already has: Basic×1, Standard×1
('2025-01-05', '2025-02-04', 'EXPIRED',  4, 1),   -- Basic
('2025-01-08', '2025-02-07', 'EXPIRED',  5, 1),   -- Basic
('2025-01-12', '2025-02-11', 'EXPIRED',  6, 2),   -- Standard
('2025-01-18', '2025-02-17', 'EXPIRED',  7, 3),   -- Professional
('2025-01-22', '2025-02-21', 'EXPIRED',  8, 3),   -- Professional
('2025-01-28', '2026-01-27', 'ACTIVE',   9, 6),   -- Pro Annual
('2025-01-10', '2025-02-09', 'EXPIRED', 10, 4),   -- Enterprise

-- ── February 2025 additions ──────────────────────────────────────
-- Target counts: Basic=1, Standard=4, Professional=1, Enterprise=2, Starter=2, ProAnnual=1
-- Already has: Basic×1, Standard×1, Professional×1
('2025-02-03', '2025-03-05', 'EXPIRED', 11, 2),   -- Standard
('2025-02-07', '2025-03-09', 'EXPIRED', 12, 2),   -- Standard
('2025-02-11', '2025-03-13', 'EXPIRED', 13, 2),   -- Standard
('2025-02-14', '2025-03-16', 'EXPIRED', 14, 4),   -- Enterprise
('2025-02-18', '2026-02-17', 'ACTIVE',  15, 5),   -- Starter Annual
('2025-02-21', '2026-02-20', 'ACTIVE',  16, 5),   -- Starter Annual
('2025-02-25', '2026-02-24', 'ACTIVE',   2, 6),   -- Pro Annual
('2025-02-08', '2025-03-10', 'EXPIRED',  3, 4),   -- Enterprise

-- ── March 2025 additions ─────────────────────────────────────────
-- Target counts: Basic=4, Standard=3, Professional=1, Enterprise=1, Starter=1, ProAnnual=1
-- Already has: ProAnnual×1, Enterprise×1, Professional×1
('2025-03-05', '2025-04-04', 'EXPIRED',  4, 1),   -- Basic
('2025-03-07', '2025-04-06', 'EXPIRED',  5, 1),   -- Basic
('2025-03-09', '2025-04-08', 'EXPIRED',  6, 1),   -- Basic
('2025-03-12', '2025-04-11', 'EXPIRED',  7, 1),   -- Basic
('2025-03-15', '2025-04-14', 'EXPIRED',  8, 2),   -- Standard
('2025-03-19', '2025-04-18', 'EXPIRED',  9, 2),   -- Standard
('2025-03-23', '2025-04-22', 'EXPIRED', 10, 2),   -- Standard
('2025-03-27', '2026-03-26', 'ACTIVE',  11, 5),   -- Starter Annual

-- ── April 2025 additions ─────────────────────────────────────────
-- Target counts: Basic=3, Standard=1, Professional=4, Enterprise=2, Starter=0, ProAnnual=2
-- Already has: Basic×1, Standard×1
('2025-04-05', '2025-05-05', 'ACTIVE',  12, 1),   -- Basic
('2025-04-08', '2025-05-08', 'ACTIVE',  13, 1),   -- Basic
('2025-04-12', '2025-05-12', 'ACTIVE',  14, 3),   -- Professional
('2025-04-15', '2025-05-15', 'ACTIVE',  15, 3),   -- Professional
('2025-04-19', '2025-05-19', 'ACTIVE',  16, 3),   -- Professional
('2025-04-22', '2025-05-22', 'ACTIVE',   3, 3),   -- Professional
('2025-04-25', '2025-05-25', 'ACTIVE',   4, 4),   -- Enterprise
('2025-04-27', '2025-05-27', 'ACTIVE',   5, 4),   -- Enterprise
('2025-04-10', '2026-04-09', 'ACTIVE',   6, 6),   -- Pro Annual
('2025-04-20', '2026-04-19', 'ACTIVE',   7, 6),   -- Pro Annual

-- ── May 2025 ─────────────────────────────────────────────────────
-- Target counts: Basic=5, Standard=3, Professional=2, Enterprise=1, Starter=3, ProAnnual=1
('2025-05-01', '2025-05-31', 'ACTIVE',  8, 1),    -- Basic
('2025-05-04', '2025-06-03', 'ACTIVE',  9, 1),    -- Basic
('2025-05-07', '2025-06-06', 'ACTIVE', 10, 1),    -- Basic
('2025-05-10', '2025-06-09', 'ACTIVE', 11, 1),    -- Basic
('2025-05-13', '2025-06-12', 'ACTIVE', 12, 1),    -- Basic
('2025-05-16', '2025-06-15', 'ACTIVE', 13, 2),    -- Standard
('2025-05-19', '2025-06-18', 'ACTIVE', 14, 2),    -- Standard
('2025-05-22', '2025-06-21', 'ACTIVE', 15, 2),    -- Standard
('2025-05-25', '2025-06-24', 'ACTIVE', 16, 3),    -- Professional
('2025-05-27', '2025-06-26', 'ACTIVE',  2, 3),    -- Professional
('2025-05-29', '2025-05-29', 'ACTIVE',  3, 4),    -- Enterprise
('2025-05-06', '2026-05-05', 'ACTIVE',  4, 5),    -- Starter Annual
('2025-05-14', '2026-05-13', 'ACTIVE',  5, 5),    -- Starter Annual
('2025-05-20', '2026-05-19', 'ACTIVE',  6, 5),    -- Starter Annual
('2025-05-15', '2026-05-14', 'ACTIVE',  7, 6),    -- Pro Annual

-- ── June 2025 ────────────────────────────────────────────────────
-- Target counts: Basic=2, Standard=2, Professional=5, Enterprise=4, Starter=0, ProAnnual=3
('2025-06-01', '2025-07-01', 'ACTIVE',  8, 1),    -- Basic
('2025-06-05', '2025-07-05', 'ACTIVE',  9, 1),    -- Basic
('2025-06-08', '2025-07-08', 'ACTIVE', 10, 2),    -- Standard
('2025-06-12', '2025-07-12', 'ACTIVE', 11, 2),    -- Standard
('2025-06-15', '2025-07-15', 'ACTIVE', 12, 3),    -- Professional
('2025-06-17', '2025-07-17', 'ACTIVE', 13, 3),    -- Professional
('2025-06-19', '2025-07-19', 'ACTIVE', 14, 3),    -- Professional
('2025-06-21', '2025-07-21', 'ACTIVE', 15, 3),    -- Professional
('2025-06-23', '2025-07-23', 'ACTIVE', 16, 3),    -- Professional
('2025-06-25', '2025-07-25', 'ACTIVE',  2, 4),    -- Enterprise
('2025-06-26', '2025-07-26', 'ACTIVE',  3, 4),    -- Enterprise
('2025-06-27', '2025-07-27', 'ACTIVE',  4, 4),    -- Enterprise
('2025-06-28', '2025-07-28', 'ACTIVE',  5, 4),    -- Enterprise
('2025-06-10', '2026-06-09', 'ACTIVE',  6, 6),    -- Pro Annual
('2025-06-18', '2026-06-17', 'ACTIVE',  7, 6),    -- Pro Annual
('2025-06-25', '2026-06-24', 'ACTIVE',  8, 6);    -- Pro Annual
