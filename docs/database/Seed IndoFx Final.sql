-- Seed Data Awal untuk db_indofx

-- 1. Users & Seller Profiles (Trigger trg_ensure_seller_profile otomatis membuat seller_profiles)
INSERT INTO public.users (name, email, password, role, is_active) VALUES
  ('Andi Pratama', 'admin@indofx.id', 'admin123', 'Admin', true),
  ('StudioNusa', 'nusa@studio.id', 'kreator123', 'Kreator', true),
  ('RakaVFX', 'raka@vfx.id', 'kreator123', 'Kreator', true),
  ('GarudaMesh', 'garuda@mesh.id', 'kreator123', 'Kreator', true),
  ('AudioWave', 'audio@wave.id', 'kreator123', 'Kreator', true),
  ('Andika Pratama', 'andika@mail.com', 'pembeli123', 'Pembeli', true),
  ('Siti Rahma', 'siti@mail.com', 'pembeli123', 'Pembeli', true),
  ('Budi Santoso', 'budi@mail.com', 'pembeli123', 'Pembeli', false)
ON CONFLICT (email) DO NOTHING;

-- Lengkapi owner_name asli pemilik toko pada seller_profiles
UPDATE public.seller_profiles sp
SET owner_name = v.owner
FROM public.users u
JOIN (VALUES
  ('nusa@studio.id', 'Dimas Prasetyo'),
  ('raka@vfx.id', 'Raka Wijaya'),
  ('garuda@mesh.id', 'Garuda Putra'),
  ('audio@wave.id', 'Arya Pratama')
) AS v(email, owner) ON u.email = v.email
WHERE sp.user_id = u.id;

-- 2. Categories (Menu 3)
INSERT INTO public.categories (name, slug, is_active) VALUES
  ('3D Environment', '3d-environment', true),
  ('Footage / VFX', 'footage-vfx', true),
  ('Audio / SFX', 'audio-sfx', true),
  ('UI Kit / HUD', 'ui-kit-hud', true)
ON CONFLICT (slug) DO NOTHING;

-- 3. Assets (Menu 1 & Menu 2)
INSERT INTO public.assets (seller_id, category_id, title, specification, price, status, admin_note)
SELECT u.id, c.id, v.title, v.spec, v.price, v.status, v.note
FROM (VALUES
  ('nusa@studio.id', '3d-environment', 'Cyberpunk City 3D Pack', 'Format: FBX, BLEND | 4K PBR Textures | 45 Modular Buildings', 250000, 'PENDING', NULL),
  ('raka@vfx.id', 'footage-vfx', 'Cinematic Fire VFX Vol.2', 'Format: MOV ProRes 4444 | 4K 60fps | 20 Overlay Clips', 120000, 'PENDING', NULL),
  ('garuda@mesh.id', '3d-environment', 'Nusantara Temple Modular Kit', 'Format: FBX, OBJ | Unity & Unreal Ready | 30 Assets', 180000, 'PENDING', NULL),
  ('audio@wave.id', 'audio-sfx', 'Sci-Fi UI & Ambience SFX', 'Format: WAV 24-bit 96kHz | 120 Sound Effects', 85000, 'AKTIF', 'Lolos uji kualitas audio.'),
  ('nusa@studio.id', 'ui-kit-hud', 'Futuristic Game HUD Pack', 'Format: PSD, FIG, PNG | 50+ Komponen HUD', 150000, 'AKTIF', 'Sesuai standar resolusi.'),
  ('raka@vfx.id', 'footage-vfx', 'Glitch Transition Starter', 'Format: MP4 | Resolusi kurang tajam', 65000, 'DITOLAK', 'Resolusi minimal Full HD 1080p tanpa watermark.')
) AS v(seller_email, cat_slug, title, spec, price, status, note)
JOIN public.users u ON u.email = v.seller_email
JOIN public.categories c ON c.slug = v.cat_slug
WHERE NOT EXISTS (SELECT 1 FROM public.assets a WHERE a.title = v.title);

-- 4. Reports (Menu 5: Laporan Masalah & Pengajuan Kreator)
INSERT INTO public.reports (reporter_id, asset_id, report_type, subject, description, status, admin_note)
SELECT u.id, a.id, v.rtype, v.subject, v.descr, v.status, v.note
FROM (VALUES
  ('andika@mail.com', 'Sci-Fi UI & Ambience SFX', 'asset_issue', 'Link download file WAV korup pada bagian 2', 'Saat ekstrak ZIP, file ambience_04.wav tidak dapat dibuka.', 'DITINJAU', NULL),
  ('siti@mail.com', NULL, 'seller_application', 'Pengajuan Upgrade Akun Kreator (Siti Studio)', 'Ingin menjual paket 3D karakter anime dan environment stylised di IndoFX.', 'DITINJAU', NULL),
  ('budi@mail.com', 'Futuristic Game HUD Pack', 'asset_issue', 'File Figma belum disertakan dalam arsip', 'Di deskripsi tertulis termasuk file FIG namun di ZIP hanya PNG.', 'SELESAI', 'Kreator sudah memperbarui arsip ZIP dengan file FIG.')
) AS v(rep_email, asset_title, rtype, subject, descr, status, note)
JOIN public.users u ON u.email = v.rep_email
LEFT JOIN public.assets a ON a.title = v.asset_title
WHERE NOT EXISTS (SELECT 1 FROM public.reports r WHERE r.subject = v.subject);

-- 5. Transactions & Transaction Details (Menu 1 KPI & Menu 6)
INSERT INTO public.transactions (buyer_id, invoice_number, commission_rate, status, paid_at)
SELECT u.id, v.inv, 10.00, v.status, CASE WHEN v.status = 'LUNAS' THEN CURRENT_TIMESTAMP ELSE NULL END
FROM (VALUES
  ('andika@mail.com', 'TRX-9081', 'LUNAS'),
  ('siti@mail.com', 'TRX-9082', 'LUNAS'),
  ('andika@mail.com', 'TRX-9083', 'MENUNGGU PEMBAYARAN')
) AS v(buyer_email, inv, status)
JOIN public.users u ON u.email = v.buyer_email
ON CONFLICT (invoice_number) DO NOTHING;

INSERT INTO public.transaction_details (transaction_id, asset_id, price)
SELECT t.id, a.id, a.price
FROM (VALUES
  ('TRX-9081', 'Sci-Fi UI & Ambience SFX'),
  ('TRX-9082', 'Futuristic Game HUD Pack'),
  ('TRX-9083', 'Cyberpunk City 3D Pack')
) AS v(inv, asset_title)
JOIN public.transactions t ON t.invoice_number = v.inv
JOIN public.assets a ON a.title = v.asset_title
ON CONFLICT (transaction_id, asset_id) DO NOTHING;

-- 6. Payouts (Menu 7: WD-500 GarudaMesh SELESAI, WD-501 StudioNusa PENDING)
INSERT INTO public.payouts (seller_id, bank_name, account_number, account_holder, amount, status, transfer_reference)
SELECT sp.user_id, v.bank, v.acc, v.holder, v.amount, v.status, v.ref
FROM (VALUES
  ('garuda@mesh.id', 'Mandiri', '1300098271', 'Garuda Putra', 850000, 'SELESAI', 'TRF-500-20261124'),
  ('nusa@studio.id', 'BCA', '8820192831', 'Dimas Prasetyo', 1500000, 'PENDING', NULL),
  ('raka@vfx.id', 'BNI', '0458821902', 'Raka Wijaya', 650000, 'PENDING', NULL),
  ('audio@wave.id', 'BRI', '0029182736', 'AudioWave', 420000, 'DITOLAK', 'Nomor rekening tidak sesuai nama pemilik.')
) AS v(seller_email, bank, acc, holder, amount, status, ref)
JOIN public.users u ON u.email = v.seller_email
JOIN public.seller_profiles sp ON sp.user_id = u.id
WHERE NOT EXISTS (SELECT 1 FROM public.payouts p WHERE p.account_number = v.acc AND p.amount = v.amount);

-- 7. Platform Settings (Menu 8)
INSERT INTO public.platform_settings (id, commission_percent, min_payout_amount, payout_policy_note)
VALUES (1, 10, 100000, 'Pencairan dana diproses maksimal 1x24 jam kerja.')
ON CONFLICT (id) DO NOTHING;