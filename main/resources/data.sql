-- ============================================================
--  SUBSCRIPTION BILLING MANAGEMENT SYSTEM — SEED DATA
--  Run this script manually in MySQL against: subscription_db
--  Passwords are BCrypt-hashed for the plain text "password123"
-- ============================================================

USE subscription_db;

-- ─────────────────────────────────────────
-- 1. SUBSCRIPTION PLANS
-- ─────────────────────────────────────────
INSERT INTO subscription_plan (plan_name, price, duration, description, features, active) VALUES
('Basic',        99.00,  30,  'Entry-level plan with essential features',
 'Email Support,5 GB Storage,1 User,Basic Analytics',                         true),
('Standard',    249.00,  30,  'Perfect for small teams and growing businesses',
 'Priority Support,20 GB Storage,5 Users,Advanced Analytics,API Access',       true),
('Professional',499.00,  30,  'Full-featured plan for professionals',
 '24/7 Support,100 GB Storage,15 Users,Full Analytics,API Access,Custom Reports', true),
('Enterprise',  999.00,  30,  'Unlimited access for large organisations',
 'Dedicated Support,Unlimited Storage,Unlimited Users,Full Analytics,API Access,Custom Reports,SLA Guarantee', true),
('Starter Annual',799.00,365,'Annual basic plan with significant savings',
 'Email Support,10 GB Storage,2 Users,Basic Analytics',                        true),
('Pro Annual', 3999.00, 365, 'Annual professional plan — best value',
 '24/7 Support,200 GB Storage,30 Users,Full Analytics,API Access,Custom Reports,Priority Queue', true);

-- ─────────────────────────────────────────
-- 2. USERS  (1 admin + 15 subscribers)
--    BCrypt hash = "password123"
-- ─────────────────────────────────────────
INSERT INTO user (name, email, password, role, phone, created_at) VALUES
-- Admin
('Admin User',      'admin@subscription.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'ADMIN',      '9000000000', '2024-01-01'),

-- Subscribers
('Aarav Sharma',    'aarav.sharma@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543201', '2024-02-10'),
('Priya Nair',      'priya.nair@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543202', '2024-02-15'),
('Rohan Mehta',     'rohan.mehta@yahoo.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543203', '2024-03-01'),
('Sneha Reddy',     'sneha.reddy@outlook.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543204', '2024-03-12'),
('Kiran Patel',     'kiran.patel@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543205', '2024-03-20'),
('Ananya Singh',    'ananya.singh@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543206', '2024-04-05'),
('Vikram Joshi',    'vikram.joshi@hotmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543207', '2024-04-18'),
('Meera Gupta',     'meera.gupta@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543208', '2024-05-01'),
('Arjun Kumar',     'arjun.kumar@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543209', '2024-05-14'),
('Divya Iyer',      'divya.iyer@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543210', '2024-06-02'),
('Sanjay Verma',    'sanjay.verma@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543211', '2024-06-20'),
('Lakshmi Pillai',  'lakshmi.pillai@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543212', '2024-07-08'),
('Rahul Desai',     'rahul.desai@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543213', '2024-07-25'),
('Neha Choudhary',  'neha.choudhary@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543214', '2024-08-09'),
('Amit Tiwari',     'amit.tiwari@gmail.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
 'SUBSCRIBER', '9876543215', '2024-08-30');

-- ─────────────────────────────────────────
-- 3. SUBSCRIPTIONS
--    user_id 2-16 → subscriber users
--    plan_id 1-6
--    status: ACTIVE / EXPIRED / CANCELLED
-- ─────────────────────────────────────────
INSERT INTO subscription (start_date, end_date, status, user_id, plan_id) VALUES
-- ACTIVE subscriptions
('2025-01-01', '2025-01-31', 'ACTIVE',  2,  1),   -- Aarav      → Basic
('2025-01-15', '2025-02-14', 'ACTIVE',  3,  2),   -- Priya      → Standard
('2025-02-01', '2025-03-03', 'ACTIVE',  4,  3),   -- Rohan      → Professional
('2025-02-10', '2025-03-12', 'ACTIVE',  5,  2),   -- Sneha      → Standard
('2025-02-20', '2025-03-22', 'ACTIVE',  6,  1),   -- Kiran      → Basic
('2025-03-01', '2026-02-28', 'ACTIVE',  7,  6),   -- Ananya     → Pro Annual
('2025-03-10', '2025-04-09', 'ACTIVE',  8,  4),   -- Vikram     → Enterprise
('2025-03-15', '2025-04-14', 'ACTIVE',  9,  3),   -- Meera      → Professional
('2025-04-01', '2025-04-30', 'ACTIVE', 10,  1),   -- Arjun      → Basic
('2025-04-10', '2025-05-10', 'ACTIVE', 11,  2),   -- Divya      → Standard

-- EXPIRED subscriptions
('2024-06-01', '2024-06-30', 'EXPIRED', 12,  1),  -- Sanjay     → Basic
('2024-07-05', '2024-08-04', 'EXPIRED', 13,  2),  -- Lakshmi    → Standard
('2024-08-01', '2024-08-31', 'EXPIRED', 14,  3),  -- Rahul      → Professional
('2024-09-01', '2025-08-31', 'EXPIRED', 15,  5),  -- Neha       → Starter Annual

-- CANCELLED subscriptions
('2024-10-01', '2024-10-31', 'CANCELLED', 16, 2), -- Amit       → Standard
('2024-11-01', '2024-11-30', 'CANCELLED',  2, 3); -- Aarav (old)→ Professional

-- ─────────────────────────────────────────
-- 4. PAYMENTS
--    subscription_id maps to rows above (1-16)
--    methods: UPI, CREDIT_CARD, DEBIT_CARD, NET_BANKING
-- ─────────────────────────────────────────
INSERT INTO payment (amount, payment_date, status, payment_method, transaction_id, subscription_id) VALUES
(99.00,   '2025-01-01', 'SUCCESS',  'UPI',         'TXN1001ABX', 1),
(249.00,  '2025-01-15', 'SUCCESS',  'CREDIT_CARD',  'TXN1002CDY', 2),
(499.00,  '2025-02-01', 'SUCCESS',  'NET_BANKING',  'TXN1003EFZ', 3),
(249.00,  '2025-02-10', 'SUCCESS',  'DEBIT_CARD',   'TXN1004GHA', 4),
(99.00,   '2025-02-20', 'SUCCESS',  'UPI',          'TXN1005IJB', 5),
(3999.00, '2025-03-01', 'SUCCESS',  'CREDIT_CARD',  'TXN1006KLC', 6),
(999.00,  '2025-03-10', 'SUCCESS',  'NET_BANKING',  'TXN1007MND', 7),
(499.00,  '2025-03-15', 'SUCCESS',  'UPI',          'TXN1008OPE', 8),
(99.00,   '2025-04-01', 'SUCCESS',  'DEBIT_CARD',   'TXN1009QRF', 9),
(249.00,  '2025-04-10', 'SUCCESS',  'UPI',          'TXN1010STG', 10),
(99.00,   '2024-06-01', 'SUCCESS',  'UPI',          'TXN1011UVH', 11),
(249.00,  '2024-07-05', 'SUCCESS',  'CREDIT_CARD',  'TXN1012WXI', 12),
(499.00,  '2024-08-01', 'SUCCESS',  'NET_BANKING',  'TXN1013YZJ', 13),
(799.00,  '2024-09-01', 'SUCCESS',  'DEBIT_CARD',   'TXN1014AAK', 14),
(249.00,  '2024-10-01', 'FAILED',   'CREDIT_CARD',  'TXN1015BBL', 15),
(499.00,  '2024-11-01', 'REFUNDED', 'UPI',          'TXN1016CCM', 16);

-- ─────────────────────────────────────────
-- 5. INVOICES  (one per subscription)
-- ─────────────────────────────────────────
INSERT INTO invoice (invoice_date, total_amount, status, subscription_id) VALUES
('2025-01-01',  99.00, 'PAID',    1),
('2025-01-15', 249.00, 'PAID',    2),
('2025-02-01', 499.00, 'PAID',    3),
('2025-02-10', 249.00, 'PAID',    4),
('2025-02-20',  99.00, 'PAID',    5),
('2025-03-01',3999.00, 'PAID',    6),
('2025-03-10', 999.00, 'PAID',    7),
('2025-03-15', 499.00, 'PAID',    8),
('2025-04-01',  99.00, 'PAID',    9),
('2025-04-10', 249.00, 'PAID',   10),
('2024-06-01',  99.00, 'PAID',   11),
('2024-07-05', 249.00, 'PAID',   12),
('2024-08-01', 499.00, 'PAID',   13),
('2024-09-01', 799.00, 'PAID',   14),
('2024-10-01', 249.00, 'UNPAID', 15),
('2024-11-01', 499.00, 'PAID',   16);

-- ─────────────────────────────────────────
-- 6. COUPONS
-- ─────────────────────────────────────────
INSERT INTO coupon (code, discount, expiry) VALUES
('WELCOME10',  10.00, '2025-12-31'),
('SAVE20',     20.00, '2025-06-30'),
('FLAT50',     50.00, '2025-03-31'),
('ANNUAL30',   30.00, '2025-12-31'),
('NEWUSER15',  15.00, '2025-09-30'),
('PROMO25',    25.00, '2025-08-15'),
('LOYALTY40',  40.00, '2026-01-31'),
('SUMMER5',     5.00, '2025-05-31');

-- ─────────────────────────────────────────
-- 7. NOTIFICATIONS
-- ─────────────────────────────────────────
INSERT INTO notification (message) VALUES
('Welcome to Subscription Billing System! Your account has been created.'),
('Your Basic plan subscription is now active.'),
('Your Standard plan subscription is now active.'),
('Your Professional plan subscription has been activated successfully.'),
('Your Enterprise plan is live — enjoy unlimited access!'),
('Your Pro Annual plan is active. Thank you for your continued trust!'),
('Payment of ₹99 received successfully for your Basic plan.'),
('Payment of ₹249 received successfully for your Standard plan.'),
('Payment of ₹499 received successfully for your Professional plan.'),
('Payment of ₹999 received for your Enterprise plan.'),
('Your subscription has expired. Please renew to continue enjoying services.'),
('Renewal reminder: Your plan expires in 7 days. Renew now!'),
('Renewal reminder: Your plan expires in 3 days. Renew now!'),
('Your payment failed. Please update your payment method and retry.'),
('Coupon WELCOME10 applied — 10% discount on your next renewal.'),
('Your subscription has been cancelled as requested.'),
('Invoice #0014 has been generated for your Starter Annual plan.'),
('New plan ''Enterprise'' is now available. Upgrade for unlimited access!'),
('System maintenance scheduled on 2025-05-01 from 2:00 AM – 4:00 AM IST.'),
('Your account password was changed successfully.');
