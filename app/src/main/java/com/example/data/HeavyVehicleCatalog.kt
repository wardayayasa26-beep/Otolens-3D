package com.example.data

import com.example.model.ComponentCategory
import com.example.model.PartMeshId
import com.example.model.RiskSeverity
import com.example.model.SpecItem
import com.example.model.Vec3
import com.example.model.VehicleComponent
import com.example.model.VehicleType

object HeavyVehicleCatalog {

    val busComponents = listOf(
        VehicleComponent(
            id = "bus_ban",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.TIRE,
            name = "Ban Bus Radial",
            subtitle = "Single Depan & Dual Rear Heavy-Duty",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Ban komersial berukuran besar (umumnya 11R22.5 atau 295/80R22.5) dengan konstruksi All-Steel Radial yang dirancang membawa puluhan penumpang jarak jauh berkecepatan konstan.",
            howItWorks = "Roda depan menggunakan ban tunggal berpola kemudi (steer), sedangkan roda belakang memakai ban ganda (dual tire) untuk membagi beban penumpang, bagasi, dan mesin belakang.",
            warningSigns = listOf(
                "Batu terselip di antara celah ban belakang ganda (bisa merobek dinding ban).",
                "Suhu ban terasa sangat panas menyengat saat berhenti di rest area (tekanan kurang).",
                "Kembangan aus bergelombang atau terdapat retak pada lapisan vulkanisir (jangan pakai vulkanisir di roda depan!)."
            ),
            emergencyActions = listOf(
                "Jika ban depan pecah: tahan kemudi sekuat tenaga tetap lurus, JANGAN injak rem angin penuh secara mendadak, aktifkan exhaust brake perlahan dan menepi.",
                "Jika salah satu ban belakang ganda kempes: segera kurangi kecepatan di bawah 40 km/jam dan menepi di area aman (jangan terus jalan jauh karena ban sebelahnya menanggung beban 2x lipat dan rawan meledak/terbakar!).",
                "Evakuasi penumpang ke luar bahu jalan di belakang pagar pengaman tol sebelum proses dongkrak dan penggantian roda."
            ),
            preventiveCare = listOf(
                "Cek tekanan angin harian sebelum berangkat (100–120 PSI) dan selalu gunakan ban baru (bukan vulkanisir) untuk roda depan.",
                "Pastikan pasangan ban ganda belakang memiliki diameter dan tekanan yang sama rata.",
                "Bersihkan kerikil/benda tajam di sela ban ganda tiap istirahat."
            ),
            specs = listOf(
                SpecItem("Tekanan Standar", "100 – 120 PSI"),
                SpecItem("Ukuran Umum", "11R22.5 / 295/80R22.5"),
                SpecItem("Aturan Roda Depan", "Wajib Ban Baru (Non-Vulkanisir)")
            ),
            hotspot3D = Vec3(1.45f, -0.56f, 0.96f),
            quickQuestions = listOf(
                "Kenapa bus dilarang memakai ban vulkanisir di roda depan?",
                "Apa bahayanya jika salah satu ban ganda belakang bus kempes tapi tetap dipaksa jalan?"
            )
        ),
        VehicleComponent(
            id = "bus_velg",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.RIM,
            name = "Velg Bus Heavy-Duty",
            subtitle = "Steel / Forged Aluminum 10-Baut",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Velg baja tebal atau forged aluminium berdiameter 22.5 inci yang diikat oleh 8 hingga 10 baut roda besar untuk menahan beban total bus hingga 16–18 ton.",
            howItWorks = "Menyalurkan torsi besar mesin diesel ke aspal dan menyebarkan panas ekstrem dari tromol/cakram rem ke udara luar.",
            warningSigns = listOf(
                "Terlihat garis karat memanjang keluar dari lubang mur roda (tanda mur roda mulai kendur!).",
                "Indikator penunjuk mur roda (wheel nut indicator) bergeser tidak sejajar.",
                "Muncul retakan rambut di sekitar lubang baut atau bibir velg bengkok."
            ),
            emergencyActions = listOf(
                "Jika melihat tanda karat/mur kendur saat inspeksi rest area: segera kencangkan seluruh mur dengan kunci momen sebelum melanjutkan perjalanan.",
                "Jika ada 2 atau lebih baut roda patah: DILARANG melanjutkan perjalanan, segera panggil mekanik armada.",
                "Periksa panas tromol/velg secara hati-hati (mendekatkan punggung tangan tanpa menyentuh) — velg terlalu panas tanda rem macet dan berisiko membakar ban."
            ),
            preventiveCare = listOf(
                "Pasang Wheel Nut Indicator warna kuning/hijau untuk deteksi cepat baut kendur.",
                "Kencangkan ulang mur roda setelah 100 km pertama pasca penggantian ban.",
                "Gunakan torsi standar 500–600 Nm."
            ),
            specs = listOf(
                SpecItem("Diameter", "22.5 Inci (10 Baut)"),
                SpecItem("Torsi Mur Roda", "500 – 600 Nm"),
                SpecItem("Cek Ulang Baut", "Setelah 100 km Ganti Ban")
            ),
            hotspot3D = Vec3(-1.25f, -0.56f, 0.96f),
            quickQuestions = listOf(
                "Apa fungsi penunjuk panah kuning di baut velg bus?",
                "Kenapa velg bus kadang sangat panas hingga bisa membakar ban?"
            )
        ),
        VehicleComponent(
            id = "bus_mesin",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.ENGINE,
            name = "Mesin Diesel Turbo Bus",
            subtitle = "Rear-Engine 6-Silinder Common Rail",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Mesin diesel 6-silinder segaris berkapasitas 7.000–12.000 cc dengan turbocharger dan intercooler yang umumnya ditempatkan di buritan belakang bus demi kenyamanan penumpang.",
            howItWorks = "Udara dikompresi oleh turbo, didinginkan intercooler, lalu solar disemprotkan bertekanan sangat tinggi (Common Rail) menghasilkan torsi raksasa pada putaran rendah.",
            warningSigns = listOf(
                "Asap knalpot hitam pekat (injektor/filter udara kotor) atau putih kebiruan (seal turbo bocor).",
                "Bunyi siulan turbo melengking tidak normal atau tenaga drop (masuk angin/solar kotor).",
                "Bau solar atau oli terbakar tercium hingga bagian belakang kabin."
            ),
            emergencyActions = listOf(
                "Jika muncul asap/api dari kompartemen mesin belakang: SEGERA berhenti, matikan mesin dan saklar utama aki (battery cut-off), evakuasi seluruh penumpang lewat pintu & jendela darurat, lalu gunakan APAR.",
                "Jika mesin diesel mengalami 'runaway' (RPM meraung liar tak mau mati meski kontak OFF): jangan panik, evakuasi penumpang segera dan tutup aliran udara intake jika aman.",
                "Jika mesin masuk angin karena solar habis/filter mampet: pompa priming pump di separator solar dan buang angin lewat baut bleeding."
            ),
            preventiveCare = listOf(
                "Kuras air dari water separator solar setiap hari sebelum beroperasi.",
                "Ganti oli diesel tugas berat dan filter solar rutin tiap 10.000–15.000 km.",
                "Biarkan mesin idle 2–3 menit sebelum dimatikan agar pelumasan turbo dingin bertahap."
            ),
            specs = listOf(
                SpecItem("Kapasitas Oli", "18 – 28 Liter"),
                SpecItem("Tekanan Rail", "1.600 – 2.000 Bar"),
                SpecItem("Idle Cooldown", "2 – 3 Menit")
            ),
            hotspot3D = Vec3(-1.75f, -0.05f, 0.0f),
            quickQuestions = listOf(
                "Kenapa mesin diesel turbo bus harus didiamkan idle dulu sebelum dimatikan?",
                "Cara mengatasi mesin diesel bus yang masuk angin karena telat isi solar?"
            )
        ),
        VehicleComponent(
            id = "bus_rem",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.BRAKE,
            name = "Sistem Rem Angin (Air Brake)",
            subtitle = "Full Air Brake, Exhaust Brake & Retarder",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Sistem pengereman bertekanan udara terkompresi (7–9 Bar) yang dipadukan dengan Exhaust Brake dan Retarder untuk menghentikan bus besar secara aman di jalan menurun.",
            howItWorks = "Kompresor mengisi tabung udara. Saat pedal rem diinjak, udara mendorong kampas rem. Sebaliknya, jika tekanan udara habis total (<4 Bar), pegas darurat (Spring Brake) otomatis mengunci roda!",
            warningSigns = listOf(
                "Buzzer peringatan tekanan angin berbunyi dan jarum manometer turun di bawah 6 Bar.",
                "Suara desisan kebocoran udara keras dari bawah kolong saat berhenti.",
                "Bau kampas rem gosong menyengat di jalan turunan (brake fading).",
                "Pedal rem harus diinjak berulang kali baru terasa menggigit."
            ),
            emergencyActions = listOf(
                "DILARANG mengocok pedal rem angin terus-menerus di turunan! Mengocok rem justru menguras habis tekanan tabung udara.",
                "Gunakan gigi rendah + Exhaust Brake / Retarder sejak AWAL sebelum memasuki turunan panjang.",
                "Jika buzzer tekanan angin berbunyi di jalan: SEGERA menepi sebelum tekanan drop di bawah 4 Bar dan rem terkunci mendadak di tengah jalan!",
                "Jika rem mengalami fading (panas berlebih) di turunan, gunakan jalur penyelamat (runaway truck ramp) dan biarkan rem dingin alami tanpa disiram air."
            ),
            preventiveCare = listOf(
                "Kuras air kondensasi di tabung angin (air tank drain valve) SETIAP HARI agar katup rem tidak berkarat/macet.",
                "Ganti filter Air Dryer secara rutin tiap 6 bulan.",
                "Cek celah kampas rem (slack adjuster) sebelum perjalanan jauh."
            ),
            specs = listOf(
                SpecItem("Tekanan Kerja", "7.5 – 9.0 Bar"),
                SpecItem("Batas Buzzer Bahaya", "< 5.5 Bar"),
                SpecItem("Kuras Tabung Angin", "Wajib Setiap Hari")
            ),
            hotspot3D = Vec3(-0.25f, -0.35f, -0.68f),
            quickQuestions = listOf(
                "Kenapa mengocok pedal rem angin di turunan justru membuat bus rem blong?",
                "Apa fungsi kuras air pada tabung angin bus setiap hari?"
            )
        ),
        VehicleComponent(
            id = "bus_suspensi",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.SUSPENSION,
            name = "Suspensi Udara (Air Suspension)",
            subtitle = "Balon Udara & Leveling Valve",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Suspensi balon karet berisi udara bertekanan tinggi yang menggantikan per besi, memberikan kenyamanan empuk dan menjaga tinggi bodi bus tetap rata meski penuh penumpang.",
            howItWorks = "Leveling valve mendeteksi perubahan beban kabin dan otomatis menambah/mengurangi udara ke dalam balon (air bellows) dari tangki kompresor.",
            warningSigns = listOf(
                "Bodi bus terlihat miring ke satu sisi atau amblas rendah saat diparkir/berjalan.",
                "Terdengar suara udara mendesis terus dari area roda belakang.",
                "Bantingan mendadak terasa keras sekali seperti tanpa per."
            ),
            emergencyActions = listOf(
                "Jika balon suspensi pecah di jalan: turunkan kecepatan secara perlahan di bawah 40 km/jam karena bus hanya bertumpu pada karet bump-stop.",
                "Periksa tekanan angin rem di dashboard — pastikan kebocoran balon tidak menguras tabung rem utama (cek protection valve).",
                "Menepi di bengkel/rest area terdekat, jangan melanjutkan kecepatan tinggi."
            ),
            preventiveCare = listOf(
                "Cek keretakan dinding karet balon udara tiap minggu.",
                "Pastikan linkage leveling valve bersih dan tidak macet.",
                "Jaga sistem pengering udara (air dryer) tetap kering dari oli/air."
            ),
            specs = listOf(
                SpecItem("Tipe", "Wide Air Suspension"),
                SpecItem("Tekanan Balon", "4 – 7 Bar (Dinamis)"),
                SpecItem("Inspeksi Balon", "Mingguan")
            ),
            hotspot3D = Vec3(1.45f, -0.18f, 0.72f),
            quickQuestions = listOf(
                "Jika balon air suspension bus bocor di tol, apakah rem angin ikut mati?"
            )
        ),
        VehicleComponent(
            id = "bus_aki",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.BATTERY,
            name = "Aki 24V Seri & Cut-Off",
            subtitle = "Dual 12V 150–200Ah & Master Switch",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Sistem kelistrikan 24 Volt hasil rangkaian seri dua aki 12V berkapasitas besar untuk menghidupkan starter mesin diesel besar, AC kabin, ECU, dan penerangan bus.",
            howItWorks = "Dua baterai 12V dihubungkan seri (+ ke -) menghasilkan 24V dengan arus starter tinggi, dilengkapi Master Battery Cut-Off Switch untuk memutus arus saat darurat.",
            warningSigns = listOf(
                "Voltmeter di dashboard turun di bawah 23V saat mati atau tidak mencapai 27V saat mesin hidup.",
                "Kabel jumper antar-aki terasa sangat panas atau berbau karet terbakar.",
                "AC kabin dan lampu interior berkedip saat mesin langsam."
            ),
            emergencyActions = listOf(
                "Jika terjadi korsleting atau bau kabel terbakar di kabin/mesin: SEGERA putar Master Cut-Off Switch aki ke posisi OFF!",
                "Saat jumper darurat bus 24V: WAJIB menggunakan sumber 24V yang setara, jangan pernah men-jumper langsung dengan 1 aki mobil 12V.",
                "Periksa sekring utama dan ketegangan V-belt alternator ganda."
            ),
            preventiveCare = listOf(
                "Selalu ganti kedua aki secara berpasangan agar tidak saling menyedot daya.",
                "Cek level air aki dan kekencangan terminal setiap minggu.",
                "Pastikan saklar Cut-Off mudah diakses dan berfungsi baik."
            ),
            specs = listOf(
                SpecItem("Sistem Tegangan", "24 Volt (2x 12V Seri)"),
                SpecItem("Tegangan Pengisian", "27.5 – 28.5 Volt"),
                SpecItem("Kapasitas Umum", "150 – 200 Ah")
            ),
            hotspot3D = Vec3(0.35f, -0.20f, 0.78f),
            quickQuestions = listOf(
                "Kenapa bus dan truk memakai sistem aki 24 Volt bukan 12 Volt?"
            )
        ),
        VehicleComponent(
            id = "bus_radiator",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.RADIATOR,
            name = "Radiator & Intercooler Bus",
            subtitle = "Pendingin Mesin Belakang Heavy-Duty",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Radiator berkapasitas besar (25–40 liter coolant) yang terletak di samping/belakang ruang mesin bus untuk membuang panas mesin diesel berdaya 260–430 HP.",
            howItWorks = "Karena mesin di belakang tidak terkena angin depan secara langsung, kipas hidrolik/visco fan berdaya besar menyedot udara lewat kisi samping bodi untuk mendinginkan radiator dan intercooler.",
            warningSigns = listOf(
                "Buzzer overheat berbunyi dan jarum suhu melewati 95–100°C saat menanjak.",
                "Tenaga mesin diturunkan otomatis oleh ECU (derating) karena suhu terlalu panas.",
                "Kisi radiator tersumbat debu aspal atau plastik yang tersedot dari kolong."
            ),
            emergencyActions = listOf(
                "Segera matikan AC kabin bus, menepi di lokasi datar/aman, dan biarkan mesin idle 2–3 menit (jika air masih ada dan kipas berputar) agar sirkulasi menurunkan panas bertahap sebelum dimatikan.",
                "JANGAN buka tutup tangki ekspansi saat masih bertekanan panas!",
                "Periksa putaran kipas radiator dan kebersihan kisi dari sampah plastik/lumpur."
            ),
            preventiveCare = listOf(
                "Semprot bersih kisi radiator & intercooler dari debu jalan tiap minggu.",
                "Gunakan coolant heavy-duty (anti kavitasi liner silinder diesel).",
                "Periksa kopling kipas (visco fan) dan kondisi belt penggerak."
            ),
            specs = listOf(
                SpecItem("Kapasitas Coolant", "25 – 40 Liter"),
                SpecItem("Suhu Kerja Diesel", "82°C – 95°C"),
                SpecItem("Pembersihan Kisi", "Mingguan")
            ),
            hotspot3D = Vec3(-1.82f, -0.05f, 0.75f),
            quickQuestions = listOf(
                "Kenapa radiator mesin diesel bus wajib pakai coolant khusus anti kavitasi?"
            )
        ),
        VehicleComponent(
            id = "bus_transmisi",
            vehicleType = VehicleType.BUS,
            partMeshId = PartMeshId.TRANSMISSION,
            name = "Transmisi & Gardan Bus",
            subtitle = "6–8 Speed Manual / AMT & Final Drive",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Girboks tugas berat (manual 6–8 percepatan atau otomatis AMT) yang terhubung langsung ke gardan belakang untuk menyalurkan torsi 1.000–2.000 Nm.",
            howItWorks = "Mengatur rasio gigi halus sehingga bus mampu merayap kuat di tanjakan pegunungan sekaligus melaju efisien pada RPM rendah di jalan tol.",
            warningSigns = listOf(
                "Gigi susah masuk, sering loncat kembali ke netral, atau bunyi 'krek' keras.",
                "Pedal kopling terasa sangat keras atau selip saat menanjak penuh penumpang.",
                "Dengungan keras dari gardan belakang saat kecepatan jelajah."
            ),
            emergencyActions = listOf(
                "Jika gagal menanjak dan kopling bau terbakar: tarik rem parkir angin (handbrake), ganjal roda belakang dengan balok kayu, turunkan penumpang ke tempat aman, dan dinginkan kopling.",
                "Jangan memaksa setengah kopling di tanjakan macet.",
                "Jika transmisi macet di satu gigi, gunakan hazard dan menepi ke bengkel armada."
            ),
            preventiveCare = listOf(
                "Ganti oli transmisi dan oli gardan tiap 40.000–60.000 km sesuai spesifikasi GL-4/GL-5.",
                "Cek minyak booster kopling dan setel free-play pedal kopling berkala.",
                "Gunakan gigi rendah sejak awal tanjakan, jangan tunggu mesin hampir mati."
            ),
            specs = listOf(
                SpecItem("Oli Gardan", "SAE 85W-140 GL-5"),
                SpecItem("Interval Ganti Oli", "40.000 – 60.000 km"),
                SpecItem("Percepatan", "6 – 8 Speed + Crawler")
            ),
            hotspot3D = Vec3(-1.05f, -0.24f, 0.0f),
            quickQuestions = listOf(
                "Bagaimana teknik oper gigi bus yang aman di tanjakan curam?"
            )
        )
    )

    val trukComponents = listOf(
        VehicleComponent(
            id = "truk_ban",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.TIRE,
            name = "Ban Truk Kargo",
            subtitle = "Heavy-Duty Bias & Radial Dual Tire",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Ban berdinding super tebal (14–18 Ply Rating) untuk menopang beban logistik berat di aspal panas, tanjakan, maupun jalan proyek berlumpur.",
            howItWorks = "Konfigurasi roda belakang ganda (6–10 roda) mendistribusikan tonase muatan agar tekanan per ban tetap aman dan tidak merusak jalan.",
            warningSigns = listOf(
                "Dinding ban melembung atau muncul retakan akibat kelebihan muatan (ODOL).",
                "Ban belakang bagian dalam kempes tanpa disadari (tersembunyi di balik ban luar).",
                "Suhu ban terlalu panas dan berbau karet terbakar."
            ),
            emergencyActions = listOf(
                "Selalu ketuk kedua ban belakang (luar & dalam) saat berhenti; jika terdengar bunyi tumpul berbeda, periksa tekanan dengan tire gauge.",
                "Jika ban pecah saat bermuatan berat: tahan setir kuat, JANGAN injak rem mendadak, kurangi kecepatan dengan exhaust brake dan gigi rendah hingga menepi.",
                "Jangan pernah memaksa jalan saat 1 ban ganda kempes dengan muatan penuh — ban sebelahnya bisa meledak dan memicu kebakaran roda!"
            ),
            preventiveCare = listOf(
                "Cek tekanan angin dingin (90–125 PSI sesuai muatan) sebelum berangkat.",
                "Hindari muatan berlebih (Overload) karena panas ban meningkat eksponensial.",
                "Lakukan rotasi posisi ban agar keausan merata."
            ),
            specs = listOf(
                SpecItem("Tekanan Standar", "90 – 125 PSI"),
                SpecItem("Ply Rating", "14 PR – 18 PR"),
                SpecItem("Cek Harian", "Ban Luar & Dalam")
            ),
            hotspot3D = Vec3(1.42f, -0.58f, 0.96f),
            quickQuestions = listOf(
                "Kenapa ban truk sering meledak saat berjalan siang hari di jalan tol?",
                "Bedanya ban truk tipe Bias dan Radial untuk muatan berat?"
            )
        ),
        VehicleComponent(
            id = "truk_velg",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.RIM,
            name = "Velg Truk & Ring Pengunci",
            subtitle = "Multi-Piece / Tubeless Heavy Steel",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Velg baja tebal untuk truk ringan hingga tronton, ada yang bertipe 1-piece (tubeless) dan bertipe multi-piece dengan ring pengunci (lock ring) untuk ban dalam.",
            howItWorks = "Menahan beban ekstrem dan gaya puntir torsi tinggi dari as roda/gardan, serta menjaga jarak celah aman antara ban ganda belakang agar tidak saling bergesekan.",
            warningSigns = listOf(
                "Lubang baut velg mulai melebar/lonjong akibat sering dipakai saat baut kendur.",
                "Ring pengunci (lock ring) berkarat parah atau tidak duduk sempurna di dudukannya.",
                "Velg bengkok sehingga ban ganda saling bersentuhan di bagian bawah."
            ),
            emergencyActions = listOf(
                "PERINGATAN KESELAMATAN: Saat memompa ban truk ber-ring pengunci (multi-piece), WAJIB gunakan kerangkeng pengaman (safety cage) atau berdiri menjauh di samping telapak — ring pengunci yang terlepas dapat melesat fatal!",
                "Jika baut roda patah di jalan, berhenti segera di area datar dan ganti baut/mur set lengkap sebelum lanjut."
            ),
            preventiveCare = listOf(
                "Periksa ulir baut dan dudukan mur roda setiap penggantian ban.",
                "Bersihkan karat di alur lock ring dan pastikan ring duduk 100% rata.",
                "Cek kekencangan mur setelah 50–100 km perjalanan awal."
            ),
            specs = listOf(
                SpecItem("Ukuran Umum", "Ring 16 / 20 / 22.5 Inci"),
                SpecItem("Jumlah Baut", "6 – 10 Baut Baja"),
                SpecItem("Keamanan Pompa", "Wajib Safety Cage")
            ),
            hotspot3D = Vec3(-1.18f, -0.58f, 0.96f),
            quickQuestions = listOf(
                "Kenapa ban ganda truk yang saling menempel sangat berbahaya?"
            )
        ),
        VehicleComponent(
            id = "truk_mesin",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.ENGINE,
            name = "Mesin Diesel Truk",
            subtitle = "Cab-Over Diesel Turbo Torsi Tinggi",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Mesin diesel tugas berat di bawah kabin jungkit (Cab-Over-Engine) yang mengutamakan torsi raksasa pada putaran rendah agar sanggup menarik beban berton-ton.",
            howItWorks = "Bekerja dengan rasio kompresi tinggi tanpa busi; panas udara terkompresi menyalakan solar yang disemprotkan injektor. Kabin dapat dijungkit ke depan untuk akses servis cepat.",
            warningSigns = listOf(
                "Tenaga loyo saat menanjak dan asap knalpot hitam pekat (filter solar/udara buntu).",
                "Tekanan oli turun di bawah batas normal pada gauge dashboard.",
                "Mesin sulit hidup di pagi hari (busi pijar/glow plug atau kompresi lemah)."
            ),
            emergencyActions = listOf(
                "Jika tekanan oli drop atau indikator merah menyala: SEGERA matikan mesin di tempat aman!",
                "Sebelum menjungkit kabin truk untuk cek mesin: pastikan rem parkir penuh, gigi netral, tidak ada barang berat jatuh ke kaca depan, dan pasang pin pengunci kabin!",
                "Jika solar kotor menyumbat aliran di jalan, buang air di water separator dan ganti filter solar cadangan."
            ),
            preventiveCare = listOf(
                "Ganti oli mesin diesel (SAE 15W-40 CI-4/CK-4) dan filter oli tiap 5.000–10.000 km.",
                "Kuras water separator setiap pagi dan selalu bawa 1 filter solar cadangan.",
                "Bersihkan filter udara secara rutin terutama bila melintasi area berdebu/proyek."
            ),
            specs = listOf(
                SpecItem("Oli Mesin", "SAE 15W-40 Heavy Duty"),
                SpecItem("Kapasitas Oli", "10 – 25 Liter"),
                SpecItem("Akses Servis", "Kabin Jungkit (Tilt Cab)")
            ),
            hotspot3D = Vec3(1.42f, -0.10f, 0.0f),
            quickQuestions = listOf(
                "Kenapa truk diesel mengeluarkan asap hitam pekat saat menanjak?",
                "Langkah aman sebelum menjungkit kabin truk untuk mengecek mesin?"
            )
        ),
        VehicleComponent(
            id = "truk_rem",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.BRAKE,
            name = "Rem Truk (AOH / Full Air)",
            subtitle = "Air Over Hydraulic, Full Air & Exhaust Brake",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Sistem pengereman truk berbeban berat (Air Over Hydraulic pada truk medium atau Full Air Brake pada truk besar) yang dibantu Exhaust Brake untuk mengendalikan momentum muatan.",
            howItWorks = "Menggabungkan tekanan angin terkompresi (dan minyak rem pada AOH) untuk menekan kampas tromol besar. Exhaust brake menutup saluran gas buang untuk menahan laju mesin di turunan.",
            warningSigns = listOf(
                "Tekanan angin pada meteran lambat naik atau cepat habis saat rem dipakai.",
                "Bau gosong kampas rem kuat saat melewati jalur pegunungan.",
                "Minyak rem di tabung AOH berkurang (tanda kebocoran wheel cylinder)."
            ),
            emergencyActions = listOf(
                "ATURAN EMAS TURUNAN: Gunakan gigi yang SAMA saat turun seperti saat naik! Aktifkan Exhaust Brake sejak puncak turunan, JANGAN menunggu truk melaju kencang.",
                "JANGAN pernah memindahkan gigi ke Netral saat menurun!",
                "Bila rem terasa blong: arahkan truk ke Jalur Penyelamat (Escape Ramp) atau tebing tanah lunak, nyalakan klakson panjang & hazard untuk memperingatkan pengendara di depan.",
                "Jika rem panas/berasap setelah berhenti: JANGAN siram air ke tromol panas karena besi tromol bisa retak pecah!"
            ),
            preventiveCare = listOf(
                "Kuras air dari tabung angin setiap hari dan cek level minyak rem (AOH).",
                "Setel celah kampas rem tromol tiap minggu untuk armada jarak jauh.",
                "Pastikan switch Exhaust Brake selalu berfungsi 100% sebelum berangkat."
            ),
            specs = listOf(
                SpecItem("Tekanan Angin", "7.0 – 9.0 Bar"),
                SpecItem("Rem Bantu", "Exhaust Brake Wajib Aktif"),
                SpecItem("Pantangan", "Dilarang Netral di Turunan")
            ),
            hotspot3D = Vec3(0.25f, -0.38f, -0.82f),
            quickQuestions = listOf(
                "Apa penyebab utama truk sering mengalami rem blong di jalan turunan panjang?",
                "Bagaimana cara kerja Exhaust Brake pada truk?"
            )
        ),
        VehicleComponent(
            id = "truk_suspensi",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.SUSPENSION,
            name = "Suspensi Per Daun (Leaf Spring)",
            subtitle = "Pegas Baja Berlapis, U-Bolt & Shackle",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Susunan lembaran plat baja elastis melengkung (per daun) yang diikat baut U-Bolt ke poros as roda dan sasis tangga truk untuk memikul beban tonase ekstrem.",
            howItWorks = "Saat muatan penuh, lapisan per daun melentur bersamaan menahan bobot hingga belasan ton sekaligus menjaga posisi gardan tetap lurus sejajar sasis.",
            warningSigns = listOf(
                "Bak truk terlihat miring tajam ke salah satu sisi meski muatan rata.",
                "Terdengar bunyi 'ctak' atau benturan besi keras di bagian kolong belakang.",
                "Terlihat salah satu lembar per daun retak/patah atau baut U-Bolt bergeser."
            ),
            emergencyActions = listOf(
                "Jika per daun utama (main leaf) patah: STOP! As roda bisa bergeser dan menyebabkan truk kehilangan kendali; kurangi/pindahkan muatan dan panggil mekanik per.",
                "Jika hanya 1 lembar per tambahan yang patah: kurangi kecepatan sangat pelan, hindari lubang dan tikungan tajam, segera bawa ke bengkel per terdekat."
            ),
            preventiveCare = listOf(
                "Beri gemuk (grease) pada pin anting per (shackle pin) secara berkala.",
                "Cek kekencangan baut U-Bolt dan center bolt setiap servis berkala.",
                "Susun muatan merata di tengah bak, jangan berat sebelah."
            ),
            specs = listOf(
                SpecItem("Konstruksi", "Multi-Leaf Spring + Helper"),
                SpecItem("Pelumasan Pin", "Grease Tiap 5.000 km"),
                SpecItem("Pengikat As", "Heavy-Duty U-Bolt")
            ),
            hotspot3D = Vec3(-1.18f, -0.32f, 0.72f),
            quickQuestions = listOf(
                "Apa bahayanya jika baut U-Bolt pada per daun truk kendur?"
            )
        ),
        VehicleComponent(
            id = "truk_aki",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.BATTERY,
            name = "Aki 24V Truk & Relay",
            subtitle = "Dual Battery Rack & Sistem Starter",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.SEDANG,
            whatIsIt = "Dua buah aki 12V dirangkai seri menjadi 24V yang dipasang di rak samping sasis luar truk untuk kemudahan perawatan dan aliran udara dingin.",
            howItWorks = "Memberikan lonjakan arus besar ke motor starter kompresi tinggi mesin diesel dan menyuplai seluruh lampu penanda dimensi truk malam hari.",
            warningSigns = listOf(
                "Dinamo starter berputar lemah saat mesin dingin.",
                "Kepala aki cepat berjamur/kendor akibat getaran sasis truk.",
                "Lampu utama & lampu belakang redup saat malam hari."
            ),
            emergencyActions = listOf(
                "Cek kekencangan klem terminal aki dan kabel massa (ground) ke sasis — getaran truk sering membuat kabel kendor.",
                "Pastikan pengunci pelindung rak aki tertutup rapat untuk mencegah korsleting percikan api dari jalan.",
                "Jika aki drop di jalan, jumper wajib menggunakan sumber 24V yang sesuai."
            ),
            preventiveCare = listOf(
                "Periksa air aki seminggu sekali karena penguapan lebih tinggi di rute panas.",
                "Olesi sedikit grease tipis di terminal aki untuk mencegah korosi.",
                "Pastikan dudukan karet anti-getar aki masih utuh."
            ),
            specs = listOf(
                SpecItem("Tegangan Sistem", "24 Volt (2x 12V)"),
                SpecItem("Kapasitas Umum", "70 – 150 Ah"),
                SpecItem("Posisi", "Rak Samping Sasis")
            ),
            hotspot3D = Vec3(0.32f, -0.34f, 0.86f),
            quickQuestions = listOf(
                "Bagaimana cara mengecek alternator truk masih mengisi aki 24V dengan normal?"
            )
        ),
        VehicleComponent(
            id = "truk_radiator",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.RADIATOR,
            name = "Radiator Truk Heavy-Duty",
            subtitle = "Core Aluminium/Tembaga & Visco Fan",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Radiator berukuran besar di depan kabin yang bekerja ekstra keras saat truk bermuatan berat merayap pelan di tanjakan panjang.",
            howItWorks = "Kipas mekanis dengan kopling silikon (visco fan) otomatis berputar semakin kencang saat suhu mesin naik, menjaga coolant tetap stabil di bawah titik didih.",
            warningSigns = listOf(
                "Suhu mesin langsung melonjak saat truk mulai mendaki bukit dengan beban penuh.",
                "Kipas radiator terasa terlalu enteng diputar tangan saat mesin panas (oli silikon visco habis).",
                "Air radiator keruh berkarat atau sering menyembur keluar dari tabung cadangan."
            ),
            emergencyActions = listOf(
                "Menepi di tempat datar/aman, ganjal roda, biarkan mesin idle sejenak sambil buka gril depan — JANGAN langsung matikan jika air masih ada agar sirkulasi melepas panas puncak.",
                "DILARANG membuka tutup radiator panas! Tunggu dingin total sebelum menambah coolant.",
                "Periksa apakah kipas dan fan belt putus atau kendor."
            ),
            preventiveCare = listOf(
                "Cek ketegangan fan belt dan kondisi selang radiator tiap minggu.",
                "Gunakan radiator coolant diesel, hindari air keran agar pipa tidak tersumbat karat.",
                "Bersihkan serangga/debu di gril dan sirip radiator secara berkala."
            ),
            specs = listOf(
                SpecItem("Kapasitas Coolant", "14 – 30 Liter"),
                SpecItem("Suhu Kerja", "82°C – 95°C"),
                SpecItem("Kipas Pendingin", "Visco Clutch Fan")
            ),
            hotspot3D = Vec3(1.98f, -0.05f, 0.0f),
            quickQuestions = listOf(
                "Kenapa truk sering overheat saat menanjak tapi normal di jalan datar?"
            )
        ),
        VehicleComponent(
            id = "truk_transmisi",
            vehicleType = VehicleType.TRUK,
            partMeshId = PartMeshId.TRANSMISSION,
            name = "Transmisi, Kopel & Gardan",
            subtitle = "Drivetrain Heavy-Duty & Differential",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Rangkaian transmisi, poros kopel (propeller shaft) dengan cross joint, dan rumah gardan (differential) di as belakang untuk meneruskan tenaga raksasa ke roda ganda.",
            howItWorks = "Transmisi menggandakan torsi, poros kopel menyalurkannya sepanjang sasis ke belakang, dan gardan membagi putaran ke roda kiri-kanan sekaligus membedakan kecepatan saat berbelok.",
            warningSigns = listOf(
                "Bunyi 'gluk' keras saat mulai jalan atau perpindahan gigi (cross joint kopel oblak).",
                "Getaran hebat di lantai kabin saat kecepatan tertentu (kopel tidak seimbang).",
                "Suara mendengung nyaring dari as belakang (gigi gardan aus / oli gardan kering).",
                "Rembesan oli kental di seal pinion gardan."
            ),
            emergencyActions = listOf(
                "Jika terdengar ketukan keras di bawah sasis: segera berhenti dan cek kekencangan baut kopel & cross joint — kopel terlepas saat melaju sangat berbahaya!",
                "Jika as roda patah saat menanjak (mesin & kopel berputar tapi truk mundur/tidak bergerak): segera injak rem penuh, aktifkan rem parkir angin, dan pasang balok ganjal roda!",
                "Jangan memaksa jalan saat oli gardan bocor habis karena gigi gardan bisa terkunci mendadak."
            ),
            preventiveCare = listOf(
                "Pompa gemuk (grease) ke nipple cross joint kopel setiap 5.000 km.",
                "Ganti oli transmisi & oli gardan tiap 20.000–40.000 km.",
                "Hindari menghentak kopling mendadak saat start membawa beban penuh."
            ),
            specs = listOf(
                SpecItem("Oli Gardan", "SAE 90 / 140 GL-5"),
                SpecItem("Grease Kopel", "Tiap 5.000 km"),
                SpecItem("Ganti Oli Gardan", "Tiap 20.000 – 40.000 km")
            ),
            hotspot3D = Vec3(-0.35f, -0.46f, 0.0f),
            quickQuestions = listOf(
                "Tanda-tanda cross joint kopel truk mulai rusak dan perlu diganti?",
                "Apa penyebab as roda atau gardan truk sering patah di tanjakan?"
            )
        )
    )
}
