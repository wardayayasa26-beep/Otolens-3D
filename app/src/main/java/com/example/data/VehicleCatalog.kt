package com.example.data

import com.example.model.ComponentCategory
import com.example.model.PartMeshId
import com.example.model.RiskSeverity
import com.example.model.SpecItem
import com.example.model.Vec3
import com.example.model.VehicleComponent
import com.example.model.VehicleType

object VehicleCatalog {

    fun getComponents(vehicleType: VehicleType): List<VehicleComponent> = when (vehicleType) {
        VehicleType.MOTOR -> motorComponents
        VehicleType.MOBIL -> mobilComponents
        VehicleType.BUS -> HeavyVehicleCatalog.busComponents
        VehicleType.TRUK -> HeavyVehicleCatalog.trukComponents
    }

    fun findComponent(vehicleType: VehicleType, partMeshId: PartMeshId): VehicleComponent {
        return getComponents(vehicleType).firstOrNull { it.partMeshId == partMeshId }
            ?: getComponents(vehicleType).first()
    }

    private val motorComponents = listOf(
        VehicleComponent(
            id = "motor_ban",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.TIRE,
            name = "Ban Motor",
            subtitle = "Tubeless & Tube Type",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Ban adalah satu-satunya komponen motor yang bersentuhan langsung dengan permukaan aspal. Terbuat dari kompon karet sintetis, serat nilon/kawat baja, dan alur kembangan (tread) untuk membuang air.",
            howItWorks = "Menopang seluruh beban pengendara dan motor, menyalurkan tenaga dorong dari mesin ke jalan, meredam getaran awal, serta menjaga traksi saat menikung dan mengerem di jalan kering maupun basah.",
            warningSigns = listOf(
                "Alur kembangan sudah menyentuh tanda TWI (Tread Wear Indicator) alias botak.",
                "Muncul benjolan di dinding ban atau retak rambut akibat karet mengeras.",
                "Motor terasa oleng/goyang di kecepatan rendah maupun saat melewati marka jalan.",
                "Tekanan angin sering turun drastis dalam 1–2 hari."
            ),
            emergencyActions = listOf(
                "Jika ban bocor mendadak saat melaju: JANGAN injak rem depan mendadak! Lepas gas perlahan, pegang setang kuat dan lurus, lalu rem perlahan menggunakan rem belakang.",
                "Menepi ke bahu jalan yang aman, nyalakan lampu hazard atau sein.",
                "Untuk ban tubeless tertusuk paku: JANGAN langsung cabut paku jika belum ada alat tambal; biarkan paku menyumbat agar bisa berjalan pelan ke bengkel tambal terdekat.",
                "Jika ban kempis total, hindari memaksa berkendara karena akan merusak bibir velg dan dinding ban."
            ),
            preventiveCare = listOf(
                "Cek tekanan angin setiap 1–2 minggu (Depan 28–29 PSI, Belakang 32–33 PSI).",
                "Ganti ban tiap 15.000–25.000 km atau maksimal usia karet 4–5 tahun.",
                "Gunakan cairan anti-bocor seperlunya dan periksa pentil dari kebocoran."
            ),
            specs = listOf(
                SpecItem("Tekanan Depan", "28 – 29 PSI"),
                SpecItem("Tekanan Belakang", "32 – 33 PSI"),
                SpecItem("Batas Alur Minimal", "1.0 mm (TWI)")
            ),
            hotspot3D = Vec3(1.18f, -0.58f, 0.25f),
            quickQuestions = listOf(
                "Ban motor saya sering kempis padahal tidak ada paku, kenapa?",
                "Cara membedakan ban motor yang sudah kadaluarsa?",
                "Apakah aman menambal ban tubeless di bagian samping?"
            )
        ),
        VehicleComponent(
            id = "motor_velg",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.RIM,
            name = "Velg Motor",
            subtitle = "Cast Wheel (Racing) & Spoke (Jari-jari)",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Velg (pelek) adalah rangka logam melingkar tempat terpasangnya ban, bearing (laher), dan cakram rem. Umumnya terbuat dari paduan aluminium cetak (CW) atau baja berjari-jari.",
            howItWorks = "Menjaga bentuk ban tetap presisi melingkar saat berputar tinggi, meneruskan torsi dari as roda ke ban, serta menahan benturan lubang jalan.",
            warningSigns = listOf(
                "Setang bergetar hebat pada kecepatan di atas 50 km/jam.",
                "Terlihat bagian bibir velg penyok/peyang setelah menghantam lubang keras.",
                "Angin ban tubeless terus merembes dari pinggiran velg.",
                "Terdengar bunyi 'kretek' atau roda goyang saat digerakkan ke kiri-kanan (laher/bearing aus)."
            ),
            emergencyActions = listOf(
                "Segera turunkan kecepatan di bawah 40 km/jam jika setang tiba-tiba bergetar keras usai menghantam lubang.",
                "Berhenti di tempat aman dan periksa visual apakah ada retakan pada palang velg.",
                "Jika velg RETAK pada palangnya: STOP berkendara! Risiko velg pecah sangat tinggi; panggil layanan angkut motor.",
                "Jika hanya peyang ringan dan tidak bocor, bawa perlahan ke bengkel press velg profesional."
            ),
            preventiveCare = listOf(
                "Jaga tekanan angin ban sesuai standar agar velg tidak langsung menghantam lubang.",
                "Cek kekencangan jari-jari (untuk velg spoke) dan kondisi bearing roda setiap servis berkala.",
                "Hindari menghantam polisi tidur atau lubang dengan kecepatan tinggi."
            ),
            specs = listOf(
                SpecItem("Ukuran Umum", "Ring 14 – 17 Inci"),
                SpecItem("Material", "Aluminium Alloy / Steel"),
                SpecItem("Toleransi Oleng", "Maks. 2.0 mm")
            ),
            hotspot3D = Vec3(-1.18f, -0.58f, 0.25f),
            quickQuestions = listOf(
                "Velg motor peyang sedikit apakah bisa dipress atau harus ganti baru?",
                "Kelebihan velg jari-jari dibanding velg racing untuk jalan rusak?",
                "Kenapa angin ban tubeless sering bocor halus di bibir velg?"
            )
        ),
        VehicleComponent(
            id = "motor_mesin",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.ENGINE,
            name = "Mesin Motor",
            subtitle = "4-Tak Injeksi / Karburator",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Mesin adalah jantung penggerak motor yang mengubah energi kimia bahan bakar bensin menjadi energi gerak putar melalui proses pembakaran di dalam silinder.",
            howItWorks = "Piston bergerak naik-turun dalam 4 langkah (Hisap, Kompresi, Usaha, Buang). Busi memercikkan api membakar campuran udara-bensin, lalu mendorong piston memutar poros engkol (kruk as).",
            warningSigns = listOf(
                "Asap knalpot berwarna putih pekat (oli ikut terbakar / ring piston aus) atau hitam pekat.",
                "Suara mesin kasar seperti ketukan logam ('klotok-klotok') atau ngelitik.",
                "Tarikan terasa berat (brebet), sering mati mendadak saat langsam (idle).",
                "Lampu indikator Check Engine (MIL) menyala atau berkedip di speedometer."
            ),
            emergencyActions = listOf(
                "Jika mesin tiba-tiba mati mendadak: menepi, cek indikator bensin, tombol Engine Cut-Off, dan posisi standar samping (Side Stand Switch).",
                "Jika keluar asap tebal atau bau terbakar dari mesin: segera matikan kunci kontak, jauhkan dari sumber api, dan tunggu mesin dingin sebelum diperiksa.",
                "JANGAN langsung memaksakan starter berulang kali saat mesin macet/ngejim karena bisa merusak piston dan stang seher lebih parah.",
                "Cek dipstick oli mesin — jika kering total, jangan nyalakan mesin sebelum diisi oli baru."
            ),
            preventiveCare = listOf(
                "Ganti oli mesin rutin setiap 2.000 – 3.000 km atau 2 bulan sekali.",
                "Bersihkan/ganti filter udara dan busi setiap 8.000 – 12.000 km.",
                "Gunakan bahan bakar sesuai rasio kompresi mesin (RON 90/92+)."
            ),
            specs = listOf(
                SpecItem("Kapasitas Oli", "0.8 – 1.2 Liter"),
                SpecItem("Interval Oli", "2.000 – 3.000 km"),
                SpecItem("Celah Busi", "0.7 – 0.9 mm")
            ),
            hotspot3D = Vec3(0.12f, -0.35f, 0.28f),
            quickQuestions = listOf(
                "Mesin motor keluar asap putih tipis saat pagi hari, apa penyebabnya?",
                "Lampu indikator Check Engine motor saya berkedip, apa artinya?",
                "Apa bahayanya telat ganti oli mesin motor?"
            )
        ),
        VehicleComponent(
            id = "motor_rem",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.BRAKE,
            name = "Sistem Rem Motor",
            subtitle = "Cakram Hidrolik & Tromol",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Sistem pengereman berfungsi memperlambat hingga menghentikan laju motor dengan menciptakan gesekan antara kampas rem dan piringan cakram atau tromol.",
            howItWorks = "Saat tuas rem ditekan, master rem mendorong minyak rem bertekanan tinggi ke kaliper, sehingga piston menjepit kampas rem ke piringan cakram yang berputar bersama roda.",
            warningSigns = listOf(
                "Bunyi decitan besi nyaring saat tuas rem ditekan (kampas rem habis).",
                "Tuas rem terasa sangat dalam/ngempos (masuk angin atau minyak rem bocor).",
                "Pengereman terasa bergetar (piringan cakram oleng/bengkok).",
                "Roda terasa seret saat didorong meski rem tidak ditekan (kaliper macet)."
            ),
            emergencyActions = listOf(
                "Jika rem blong di turunan: JANGAN matikan mesin! Tutup gas penuh, manfaatkan Engine Brake (turunkan gigi secara bertahap pada motor manual/bebek) dan pompa tuas rem berulang-ulang.",
                "Gunakan rem cadangan (jika depan blong, gunakan rem belakang dengan halus agar roda tidak terkunci).",
                "Cari area landai, rumput, atau jalur penyelamat untuk menghentikan laju secara aman.",
                "Setelah berhenti di turunan panjang, biarkan cakram dingin alami — JANGAN disiram air dingin karena piringan bisa melengkung!"
            ),
            preventiveCare = listOf(
                "Periksa ketebalan kampas rem tiap 4.000 km; ganti sebelum menyentuh plat besi.",
                "Kuras dan ganti minyak rem (DOT 3 / DOT 4) setiap 2 tahun atau 24.000 km.",
                "Bersihkan kaliper dan pin slider dari debu jalan agar rem tidak macet."
            ),
            specs = listOf(
                SpecItem("Minyak Rem", "DOT 3 / DOT 4"),
                SpecItem("Ketebalan Kampas Min.", "1.5 – 2.0 mm"),
                SpecItem("Ganti Minyak Rem", "Tiap 24.000 km")
            ),
            hotspot3D = Vec3(1.18f, -0.30f, -0.22f),
            quickQuestions = listOf(
                "Kenapa rem cakram motor bunyi decit padahal kampas masih tebal?",
                "Cara mengatasi rem motor matic supaya tidak blong di turunan curam?",
                "Kapan piringan cakram motor harus diganti?"
            )
        ),
        VehicleComponent(
            id = "motor_suspensi",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.SUSPENSION,
            name = "Suspensi Motor",
            subtitle = "Teleskopik Depan & Monoshock",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.SEDANG,
            whatIsIt = "Suspensi (sokbreker) adalah sistem pegas dan peredam hidrolik yang menghubungkan roda dengan rangka motor untuk menyerap guncangan permukaan jalan.",
            howItWorks = "Pegas menahan beban dan menyerap benturan, sementara oli di dalam tabung shock mengontrol kecepatan pantulan (rebound) agar roda tetap menapak stabil di aspal.",
            warningSigns = listOf(
                "Terdapat rembesan oli basah dan debu menempel di batang as sokbreker (seal bocor).",
                "Motor terasa mantul-mantul keras (jedug) saat melewati jalan bergelombang.",
                "Handling miring atau tidak stabil saat menikung."
            ),
            emergencyActions = listOf(
                "Kurangi kecepatan terutama saat jalan rusak atau menikung agar ban tidak kehilangan traksi.",
                "Hindari membawa beban/boncengan berlebih saat sokbreker sudah bocor parah.",
                "Segera ganti seal shock dan isi ulang oli shock dengan takaran seimbang kiri-kanan."
            ),
            preventiveCare = listOf(
                "Rajin mencuci kotoran/pasir di batang as sokbreker agar tidak menggores seal karet.",
                "Ganti oli sokbreker depan setiap 15.000–20.000 km.",
                "Jangan membawa muatan melebihi batas kapasitas motor."
            ),
            specs = listOf(
                SpecItem("Tipe Depan", "Teleskopik / USD"),
                SpecItem("Interval Oli Shock", "15.000 – 20.000 km"),
                SpecItem("Tipe Belakang", "Dual / Monoshock")
            ),
            hotspot3D = Vec3(0.92f, 0.12f, 0.26f),
            quickQuestions = listOf(
                "Seal shock depan motor bocor, apakah harus ganti as shock juga?",
                "Kenapa sokbreker belakang terasa keras dan jedug?"
            )
        ),
        VehicleComponent(
            id = "motor_aki",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.BATTERY,
            name = "Aki & Kelistrikan",
            subtitle = "Aki Kering MF 12V & Kiprok",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Aki (baterai 12V) menyimpan energi listrik untuk menghidupkan starter elektrik, ECU/sistem injeksi, fuel pump, klakson, serta seluruh lampu motor.",
            howItWorks = "Saat kunci kontak ON, aki menyuplai listrik ke ECU dan dinamo starter. Begitu mesin hidup, spul dan kiprok (regulator) mengisi ulang daya aki secara konstan.",
            warningSigns = listOf(
                "Starter elektrik melemah, berbunyi 'tek-tek', atau gagal memutar mesin.",
                "Klakson sember dan lampu utama redup saat mesin langsam.",
                "Layar speedometer berkedip atau reset saat tombol starter ditekan."
            ),
            emergencyActions = listOf(
                "Jika motor punya kick starter (engkol), gunakan engkol untuk menyalakan mesin sementara.",
                "Untuk motor tanpa kick starter (matic modern): matikan lampu tambahan/aksesori, tunggu 2 menit lalu coba starter lagi, atau lakukan jumper aki 12V (merah ke +, hitam ke -).",
                "Periksa sekring (fuse) di kotak aki jika kelistrikan mati total.",
                "Jika aki baru diganti tapi cepat tekor lagi, periksa kiprok dan spul di bengkel."
            ),
            preventiveCare = listOf(
                "Panaskan motor minimal 2–3 kali seminggu jika jarang dipakai.",
                "Cek tegangan aki rutin (Normal 12.4V–12.8V mati; 13.8V–14.5V mesin hidup).",
                "Hindari menambah lampu tembak berdaya besar tanpa relay."
            ),
            specs = listOf(
                SpecItem("Tegangan Normal", "12.4 – 12.8 Volt"),
                SpecItem("Tegangan Cas", "13.8 – 14.5 Volt"),
                SpecItem("Usia Pakai", "1.5 – 3 Tahun")
            ),
            hotspot3D = Vec3(-0.35f, 0.08f, 0.28f),
            quickQuestions = listOf(
                "Aki motor baru diganti tapi 1 minggu sudah tekor lagi, apa penyebabnya?",
                "Motor matic tanpa engkol akinya drop di jalan, bagaimana solusinya?"
            )
        ),
        VehicleComponent(
            id = "motor_radiator",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.RADIATOR,
            name = "Radiator & Pendingin",
            subtitle = "Liquid Cooler & Coolant",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Radiator mendinginkan suhu mesin motor berpendingin cairan menggunakan sirkulasi air radiator (coolant) yang melewati sirip-sirip aluminium.",
            howItWorks = "Water pump memompa coolant panas dari blok mesin menuju radiator. Terpaan angin dan kipas radiator membuang panas ke udara sebelum coolant kembali mendinginkan mesin.",
            warningSigns = listOf(
                "Lampu indikator suhu merah menyala di dashboard speedometer.",
                "Kipas radiator terus menyala kencang atau tidak menyala sama sekali saat panas.",
                "Tetesan cairan hijau/merah muda di bawah mesin atau tabung reservoir kosong."
            ),
            emergencyActions = listOf(
                "SEGERA menepi dan matikan mesin bila indikator suhu merah menyala! Memaksa jalan bisa membuat kepala silinder melengkung.",
                "BAHAYA: JANGAN pernah membuka tutup radiator saat mesin masih panas! Cairan bertekanan tinggi bisa menyembur dan melukai kulit.",
                "Tunggu 20–30 menit hingga mesin benar-benar dingin, cek tabung cadangan (reservoir), lalu tambahkan coolant atau air mineral darurat.",
                "Periksa selang radiator apakah sobek atau klem kendur sebelum melanjutkan ke bengkel."
            ),
            preventiveCare = listOf(
                "Cek level cairan di tabung reservoir setiap bulan (antara garis Lower & Upper).",
                "Kuras dan ganti radiator coolant tiap 12.000–24.000 km. Jangan pakai air keran biasa.",
                "Bersihkan lumpur dari kisi-kisi radiator dengan semprotan air pelan."
            ),
            specs = listOf(
                SpecItem("Cairan", "Radiator Coolant 50:50"),
                SpecItem("Kuras Coolant", "Tiap 12.000 – 24.000 km"),
                SpecItem("Suhu Kerja", "85°C – 102°C")
            ),
            hotspot3D = Vec3(0.62f, -0.15f, 0.25f),
            quickQuestions = listOf(
                "Bolehkah mengisi radiator motor dengan air mineral saat darurat?",
                "Kenapa air radiator motor sering berkurang padahal tidak ada tetesan?"
            )
        ),
        VehicleComponent(
            id = "motor_transmisi",
            vehicleType = VehicleType.MOTOR,
            partMeshId = PartMeshId.TRANSMISSION,
            name = "Transmisi / CVT & Rantai",
            subtitle = "Penggerak Roda Belakang",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Sistem pemindah tenaga dari mesin ke roda belakang — menggunakan rantai & gir pada motor manual/sport, atau V-Belt & roller CVT pada motor matic.",
            howItWorks = "Mengatur rasio putaran mesin terhadap roda sehingga motor kuat menanjak pada kecepatan rendah dan tetap efisien melaju pada kecepatan tinggi.",
            warningSigns = listOf(
                "Motor matic bergetar hebat (gredeg) saat tarikan awal di kemacetan.",
                "Suara berisik 'kemricik' atau hentakan saat ganti gigi pada rantai yang kendor.",
                "Rpm mesin tinggi tapi motor tidak melaju kencang (V-Belt/kampas kopling selip)."
            ),
            emergencyActions = listOf(
                "Jika rantai putus atau terlepas di jalan: tarik kopling/lepas gas, jaga keseimbangan hingga berhenti tanpa panik.",
                "Jika V-Belt matic putus (mesin hidup tapi roda tidak jalan sama sekali): menepi dengan aman, dorong ke bengkel terdekat karena tidak bisa diperbaiki tanpa sparepart V-Belt baru.",
                "Untuk rantai kendor ekstrem, jangan ngebut agar rantai tidak melompat mengunci roda belakang."
            ),
            preventiveCare = listOf(
                "Lumasi rantai dengan chain lube setiap 500 km atau setelah hujan; setel kekencangan 2–3 cm.",
                "Servis bersih CVT matic tiap 8.000 km dan ganti V-Belt tiap 24.000 km.",
                "Ganti oli gardan matic setiap 2 kali ganti oli mesin."
            ),
            specs = listOf(
                SpecItem("Ganti V-Belt", "20.000 – 25.000 km"),
                SpecItem("Jarak Main Rantai", "20 – 30 mm"),
                SpecItem("Oli Gardan Matic", "100 – 120 ml")
            ),
            hotspot3D = Vec3(-0.65f, -0.50f, -0.25f),
            quickQuestions = listOf(
                "Bagaimana cara menghilangkan gredeg pada CVT motor matic?",
                "Apa tanda V-Belt motor matic sudah hampir putus?"
            )
        )
    )

    private val mobilComponents = listOf(
        VehicleComponent(
            id = "mobil_ban",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.TIRE,
            name = "Ban Mobil",
            subtitle = "Radial Tubeless",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Ban mobil radial tubeless memiliki struktur sabuk baja (steel belt) di bawah telapak karet yang dirancang menopang bobot 1–2 ton dengan stabilitas tinggi di jalan tol.",
            howItWorks = "Menyalurkan tenaga akselerasi dan pengereman ke aspal, membuang genangan air lewat alur longitudinal agar terhindar dari aquaplaning, dan meredam ketidakrataan jalan.",
            warningSigns = listOf(
                "Telapak aus tidak merata (hanya sisi dalam/luar) — tanda spooring/balancing bermasalah.",
                "Dinding ban benjol (benang baja putus) atau retak halus di sela alur.",
                "Suara dengungan keras dari kolong roda saat melaju di atas 60 km/jam.",
                "Lampu indikator TPMS (tekanan ban) menyala di panel instrumen."
            ),
            emergencyActions = listOf(
                "Jika ban pecah di kecepatan tinggi: JANGAN injak rem mendadak dan JANGAN banting setir! Tahan setir lurus kuat-kuat, angkat pedal gas perlahan, biarkan laju melambat alami baru menepi.",
                "Nyalakan lampu hazard, pasang segitiga pengaman 30–50 meter di belakang mobil.",
                "Tarik rem tangan penuh, masukkan gigi P (matic) atau Gigi 1 (manual), ganjal roda berlawanan, lalu ganti dengan ban serep menggunakan dongkrak di titik tumpu sasis.",
                "Kendurkan mur roda sedikit SEBELUM mobil didongkrak, dan kencangkan menyilang (pola bintang) setelah turun."
            ),
            preventiveCare = listOf(
                "Cek tekanan ban dalam kondisi dingin tiap 2 minggu (umumnya 30–35 PSI sesuai stiker pilar pintu).",
                "Lakukan rotasi ban, spooring, dan balancing setiap 10.000 km.",
                "Jangan lupa cek tekanan angin ban serep!"
            ),
            specs = listOf(
                SpecItem("Tekanan Standar", "30 – 35 PSI"),
                SpecItem("Rotasi & Spooring", "Tiap 10.000 km"),
                SpecItem("Batas Alur TWI", "1.6 mm")
            ),
            hotspot3D = Vec3(1.12f, -0.45f, 0.96f),
            quickQuestions = listOf(
                "Apa penyebab ban mobil hanya habis di sisi bagian dalam?",
                "Berapa tekanan angin ban mobil yang ideal saat muatan penuh mudik?",
                "Cara membaca kode produksi tahun pembuatan di dinding ban?"
            )
        ),
        VehicleComponent(
            id = "mobil_velg",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.RIM,
            name = "Velg Mobil",
            subtitle = "Alloy Wheel & Steel Rim",
            category = ComponentCategory.RODA_BAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Velg mobil menopang ban sekaligus berfungsi sebagai saluran pendingin udara untuk sistem rem cakram. Umumnya terbuat dari paduan aluminium ringan (alloy) dengan spesifikasi PCD dan offset tertentu.",
            howItWorks = "Mengunci posisi ban tubeless secara kedap udara melalui bead seat, menyalurkan torsi poros as roda, dan menjaga keseimbangan putaran (balancing) di kecepatan tinggi.",
            warningSigns = listOf(
                "Setir terasa bergetar keras pada rentang kecepatan 80–100 km/jam.",
                "Terlihat retakan halus, bibir velg peyang, atau timah balancing terlepas.",
                "Baut roda berkarat parah atau muncul bunyi ketukan berirama mengikuti putaran roda."
            ),
            emergencyActions = listOf(
                "Bila setir mendadak bergetar setelah menghantam lubang besar, menepi dan cek kondisi fisik velg serta kekencangan semua baut roda.",
                "Jika velg pecah atau retak, segera pasang ban serep — JANGAN memaksa melaju di tol.",
                "Pastikan semua mur roda kencang merata; baut roda kendur bisa menyebabkan roda terlepas."
            ),
            preventiveCare = listOf(
                "Lakukan balancing roda setiap 10.000 km atau setiap selesai ganti ban.",
                "Kencangkan baut roda sesuai torsi (umumnya 100–110 Nm), hindari menginjak kunci roda berlebihan.",
                "Bersihkan debu kampas rem yang menempel di velg agar tidak merusak lapisan pelindung."
            ),
            specs = listOf(
                SpecItem("Ukuran Umum", "Ring 14 – 18 Inci"),
                SpecItem("Torsi Baut Roda", "100 – 115 Nm"),
                SpecItem("Balancing", "Tiap 10.000 km")
            ),
            hotspot3D = Vec3(-1.12f, -0.45f, 0.96f),
            quickQuestions = listOf(
                "Apakah aman ganti velg mobil ukuran lebih besar (upsize) dari standar?",
                "Apa itu PCD dan Offset pada velg mobil?"
            )
        ),
        VehicleComponent(
            id = "mobil_mesin",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.ENGINE,
            name = "Mesin Mobil",
            subtitle = "DOHC 4-Silinder EFI / Turbo",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Mesin pembakaran dalam 4-silinder (bensin/diesel) yang dikontrol komputer ECU secara presisi untuk menghasilkan tenaga dorong, menggerakkan AC, alternator, dan sistem bantu mobil.",
            howItWorks = "Sensor udara dan oksigen memberi data ke ECU untuk menyemprotkan bahan bakar optimal ke 4 ruang bakar. Urutan pengapian (1-3-4-2) menciptakan putaran halus pada poros engkol.",
            warningSigns = listOf(
                "Lampu Check Engine (kuning) atau Tekanan Oli (merah) menyala di dashboard.",
                "Mesin pincang/bergetar hebat (misfire), tenaga drop drastis saat menanjak.",
                "Terdengar bunyi ketukan logam, mendesis dari selang vakum, atau oli menetes di garasi.",
                "Asap knalpot putih pekat, kebiruan, atau bau bahan bakar menyengat."
            ),
            emergencyActions = listOf(
                "Jika lampu indikator OLI MERAH menyala: MATIKAN MESIN SEGERA dalam hitungan detik! Melaju tanpa tekanan oli akan merusak mesin total (turun mesin).",
                "Jika Check Engine BERKEDIP: kurangi kecepatan, menepi, dan jangan pacu mesin karena berisiko merusak catalytic converter.",
                "Jika Check Engine menyala diam: periksa tutup tangki bensin dan tutup oli, lalu segera scan OBD-II di bengkel.",
                "Periksa warna oli di dipstick — jika berubah warna seperti kopi susu, artinya air radiator bocor masuk ke mesin (paking silinder rusak); JANGAN jalankan mobil."
            ),
            preventiveCare = listOf(
                "Ganti oli mesin dan filter oli tiap 5.000 – 10.000 km (atau 6 bulan sekali).",
                "Ganti filter udara tiap 20.000 km dan cek timing belt/fan belt tiap 40.000 km.",
                "Lakukan tune-up dan pembersihan throttle body/injektor berkala."
            ),
            specs = listOf(
                SpecItem("Kapasitas Oli", "3.5 – 4.5 Liter"),
                SpecItem("Interval Oli", "5.000 – 10.000 km"),
                SpecItem("Idle RPM", "700 – 850 RPM")
            ),
            hotspot3D = Vec3(1.10f, 0.15f, 0.0f),
            quickQuestions = listOf(
                "Oli mobil warnanya seperti kopi susu, apa penyebab dan bahayanya?",
                "Mesin mobil bergetar saat berhenti di lampu merah posisi D, kenapa?",
                "Lampu Check Engine menyala, apakah mobil masih boleh dipakai jalan?"
            )
        ),
        VehicleComponent(
            id = "mobil_rem",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.BRAKE,
            name = "Sistem Rem ABS",
            subtitle = "Cakram Berventilasi & Booster",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Sistem pengereman hidrolik berbantuan vakum booster dan modul ABS (Anti-lock Braking System) untuk menghentikan mobil berat secara terkendali tanpa roda terkunci.",
            howItWorks = "Pedal rem mendorong master silinder mengalirkan minyak rem ke 4 roda. Sensor kecepatan roda melapor ke modul ABS untuk mengatur tekanan rem puluhan kali per detik saat pengereman darurat.",
            warningSigns = listOf(
                "Pedal rem terasa empuk/ambles terlalu dalam atau sebaliknya sangat keras.",
                "Setir bergetar saat mengerem di kecepatan tinggi (piringan cakram bergelombang).",
                "Mobil menarik ke kiri atau kanan saat direm.",
                "Lampu peringatan rem (!) atau lampu ABS menyala terus di dashboard."
            ),
            emergencyActions = listOf(
                "Jika pedal rem ambles/blong saat melaju: NYALAKAN HAZARD, pompa pedal rem cepat berulang kali untuk membangun tekanan hidrolik sisa.",
                "Turunkan transmisi ke gigi rendah secara bertahap (D -> 3 -> 2 -> L pada matic, atau turunkan gigi manual) untuk Engine Brake.",
                "Tarik rem tangan SECARA PERLAHAN sambil menekan tombol pelepas (jangan langsung ditarik penuh agar mobil tidak melintir!).",
                "Jika perlu, gesekkan sisi ban perlahan ke pembatas lunak atau arahkan ke jalur penyelamat."
            ),
            preventiveCare = listOf(
                "Cek ketebalan kampas rem tiap servis 10.000 km.",
                "Kuras total minyak rem (DOT 3/DOT 4) tiap 2 tahun atau 40.000 km untuk mencegah vapor lock.",
                "Bersihkan sensor ABS dan lakukan bubut/ganti disc jika sudah beralur dalam."
            ),
            specs = listOf(
                SpecItem("Minyak Rem", "DOT 3 / DOT 4"),
                SpecItem("Ganti Minyak Rem", "Tiap 40.000 km / 2 Th"),
                SpecItem("Usia Kampas", "30.000 – 50.000 km")
            ),
            hotspot3D = Vec3(1.12f, -0.35f, -0.75f),
            quickQuestions = listOf(
                "Kenapa pedal rem terasa bergetar keras saat mengerem mendadak di jalan basah?",
                "Lampu ABS menyala di dashboard, apakah rem mobil masih berfungsi?"
            )
        ),
        VehicleComponent(
            id = "mobil_suspensi",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.SUSPENSION,
            name = "Suspensi & Kaki-kaki",
            subtitle = "MacPherson Strut, Ball Joint & Tie Rod",
            category = ComponentCategory.REM_SUSPENSI,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Rangkaian peredam kejut, pegas keong, lower arm, bushing, dan ball joint yang menjaga kenyamanan kabin serta memastikan keempat ban selalu menapak optimal.",
            howItWorks = "Shock absorber meredam osilasi pegas saat melewati jalan berlubang, sedangkan ball joint dan tie rod memungkinkan roda depan berbelok presisi mengikuti kemudi.",
            warningSigns = listOf(
                "Bunyi 'gluduk-gluduk' di kolong depan saat melewati jalan paving atau polisi tidur.",
                "Bodi mobil limbung parah saat menikung atau memantul berkali-kali usai lewat gundukan.",
                "Setir terasa ada speling kosong (oblak) atau tidak mau kembali lurus usai belok."
            ),
            emergencyActions = listOf(
                "Jika terdengar bunyi besi patah/ketukan sangat keras di roda depan: segera menepi dan cek apakah roda terlihat miring ekstrem (ball joint lepas).",
                "Jangan memaksa melaju jika ball joint lepas karena roda bisa terlipat mendadak.",
                "Untuk shock bocor atau link stabilizer bunyi, kurangi kecepatan di jalan rusak dan jadwalkan cek kaki-kaki."
            ),
            preventiveCare = listOf(
                "Lewati polisi tidur dan jalan rusak secara perlahan agar bushing dan shock awet.",
                "Periksa karet boot CV Joint dan rack steer dari sobekan tiap servis rutin.",
                "Lakukan spooring setelah mengganti komponen kaki-kaki."
            ),
            specs = listOf(
                SpecItem("Tipe Depan", "MacPherson Strut"),
                SpecItem("Usia Shock", "60.000 – 80.000 km"),
                SpecItem("Cek Kaki-kaki", "Tiap 20.000 km")
            ),
            hotspot3D = Vec3(-1.12f, -0.05f, -0.68f),
            quickQuestions = listOf(
                "Mobil bunyi gluduk-gluduk saat lewat jalan berlubang, komponen apa yang biasa rusak?",
                "Bagaimana cara mengetes shock absorber mobil masih bagus atau sudah lemah?"
            )
        ),
        VehicleComponent(
            id = "mobil_aki",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.BATTERY,
            name = "Aki 12V & Alternator",
            subtitle = "Baterai Starter & Sistem Pengisian",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Aki menyuplai arus besar (CCA) untuk memutar motor starter dan menjaga kestabilan tegangan seluruh modul elektronik, dibantu alternator sebagai generator saat mesin hidup.",
            howItWorks = "Alternator yang diputar V-belt mesin mengisi ulang aki di kisaran 13.8–14.4 Volt sekaligus menyuplai listrik untuk AC, audio, ECU, dan lampu.",
            warningSigns = listOf(
                "Starter terasa berat/panjang di pagi hari.",
                "Lampu indikator gambar AKI berwarna merah menyala saat mesin sedang hidup (tanda alternator rusak!).",
                "Muncul kerak serbuk putih/kehijauan di kepala terminal aki.",
                "Lampu kabin/headlamp meredup saat klakson atau power window dioperasikan."
            ),
            emergencyActions = listOf(
                "Jika lampu indikator AKI menyala saat berkendara: MATIKAN AC, audio, dan aksesori listrik agar daya aki cukup sampai ke bengkel terdekat (alternator tidak mengisi).",
                "Jika mobil tidak mau distarter: lakukan jumper aki dengan mobil lain. Urutan kabel: Merah (+) aki mati -> Merah (+) aki donor -> Hitam (-) aki donor -> Hitam (-) ke bodi logam/massa mobil mati.",
                "Jangan pernah mencabut kabel aki saat mesin mobil injeksi sedang hidup karena bisa merusak ECU!"
            ),
            preventiveCare = listOf(
                "Cek level air aki (untuk aki basah) tiap bulan agar selalu di antara Lower & Upper.",
                "Bersihkan kerak terminal aki menggunakan air hangat dan kencangkan klemnya.",
                "Pastikan semua lampu kabin dan headlamp mati sebelum meninggalkan mobil."
            ),
            specs = listOf(
                SpecItem("Tegangan Standar", "12.5 – 12.8 Volt"),
                SpecItem("Output Alternator", "13.8 – 14.4 Volt"),
                SpecItem("Usia Pakai", "1.5 – 2.5 Tahun")
            ),
            hotspot3D = Vec3(1.22f, 0.05f, 0.62f),
            quickQuestions = listOf(
                "Urutan yang benar dan aman saat jumper aki mobil mogok?",
                "Lampu indikator aki menyala saat mobil berjalan, apa yang harus dilakukan?"
            )
        ),
        VehicleComponent(
            id = "mobil_radiator",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.RADIATOR,
            name = "Radiator & Pendingin",
            subtitle = "Sistem Pendingin Mesin & Extra Fan",
            category = ComponentCategory.MESIN,
            riskSeverity = RiskSeverity.KRITIS,
            whatIsIt = "Penukar panas utama di bagian depan kap mesin yang menjaga suhu kerja mesin mobil tetap stabil di sekitar 90°C meski terjebak macet berjam-jam.",
            howItWorks = "Thermostat membuka aliran coolant panas menuju kisi radiator saat suhu mencapai ~85°C. Extra fan listrik menyedot udara dingin melewati sirip radiator untuk menurunkan suhu cairan.",
            warningSigns = listOf(
                "Jarum temperatur naik melewati setengah (mendekati H) atau lampu overheat merah menyala.",
                "AC mobil mendadak tidak dingin (hanya angin) saat macet — sering kali extra fan mati!",
                "Keluar uap putih dari sela-sela kap mesin.",
                "Air di tabung reservoir cepat habis atau mendidih."
            ),
            emergencyActions = listOf(
                "Matikan AC segera untuk mengurangi beban mesin; jika suhu terus naik, SEGERA menepi dan matikan mesin!",
                "Buka kap mesin agar panas cepat terbuang, tetapi DILARANG KERAS membuka tutup radiator saat mesin panas (risiko semburan air mendidih!).",
                "Tunggu minimal 30–45 menit sampai selang atas radiator terasa hangat/dingin. Baru buka tutup menggunakan kain tebal secara perlahan.",
                "Cek kebocoran selang dan putaran kipas radiator; jika kipas mati total atau selang pecah, panggil derek daripada merusak kepala silinder."
            ),
            preventiveCare = listOf(
                "Gunakan Radiator Coolant asli (anti-karat dan titik didih lebih tinggi), jangan pakai air sumur.",
                "Kuras radiator setiap 40.000 km atau 2 tahun.",
                "Periksa kelenturan selang karet radiator dan kondisi tutup radiator tiap servis."
            ),
            specs = listOf(
                SpecItem("Suhu Normal", "88°C – 95°C"),
                SpecItem("Tekanan Tutup", "0.9 – 1.1 Bar"),
                SpecItem("Kuras Coolant", "Tiap 40.000 km")
            ),
            hotspot3D = Vec3(1.66f, 0.0f, 0.0f),
            quickQuestions = listOf(
                "Mobil overheat saat macet tapi dingin saat jalan lancar, apa penyebabnya?",
                "Kenapa AC mobil tiba-tiba panas bersamaan dengan jarum suhu naik?"
            )
        ),
        VehicleComponent(
            id = "mobil_transmisi",
            vehicleType = VehicleType.MOBIL,
            partMeshId = PartMeshId.TRANSMISSION,
            name = "Transmisi & Kopling",
            subtitle = "Manual, AT Konvensional & CVT",
            category = ComponentCategory.KELISTRIKAN,
            riskSeverity = RiskSeverity.TINGGI,
            whatIsIt = "Unit girboks yang mengubah torsi dan kecepatan putaran mesin ke roda penggerak, memungkinkan mobil melaju maju, mundur, hingga menanjak curam.",
            howItWorks = "Transmisi manual menggunakan kopling gesek dan gigi bertingkat, sedangkan transmisi otomatis menggunakan torque converter/sabuk baja CVT yang diatur secara hidrolik dan elektronik.",
            warningSigns = listOf(
                "Perpindahan gigi terasa menghentak keras (jedug) atau ada jeda lama saat pindah dari N ke D/R.",
                "RPM mesin naik tinggi tapi kecepatan mobil lamban (kopling/CVT selip).",
                "Terdengar suara dengungan keras atau bau sangit terbakar dari bawah kabin saat menanjak.",
                "Rembesan oli transmisi berwarna merah/coklat gelap di bawah mobil."
            ),
            emergencyActions = listOf(
                "Jika transmisi matic masuk Limp Mode (stuck di gigi 3 / lampu AT menyala): menepi aman, matikan mesin 5 menit lalu nyalakan ulang untuk cek sementara, lalu segera bawa perlahan ke bengkel transmisi.",
                "Jika tercium bau kopling gosong di tanjakan curam: menepi di tempat aman, ganjal roda, dan istirahatkan mobil 20–30 menit agar plat kopling dingin.",
                "JANGAN menderek mobil matic dengan roda penggerak menempel di aspal (gunakan towing gendong / flatbed) agar girboks tidak hancur!"
            ),
            preventiveCare = listOf(
                "Ganti oli transmisi (ATF / CVTF / Oli Gardan) rutin tiap 40.000 km — jangan percaya mitos 'oli seumur hidup'.",
                "Saat berhenti lama di lampu merah (>30 detik), pindahkan tuas matic ke N dan tarik rem tangan.",
                "Selalu pastikan mobil berhenti total sebelum pindah dari D ke R atau P."
            ),
            specs = listOf(
                SpecItem("Ganti Oli ATF/CVT", "Tiap 40.000 km"),
                SpecItem("Tipe Oli", "Sesuai Spek Pabrikan"),
                SpecItem("Towing Matic", "Wajib Gendong (Flatbed)")
            ),
            hotspot3D = Vec3(0.35f, -0.25f, 0.0f),
            quickQuestions = listOf(
                "Lebih baik ganti oli matic dengan cara kuras (flushing) atau ganti biasa?",
                "Cara mengemudi mobil CVT yang benar di tanjakan curam agar sabuk baja awet?"
            )
        )
    )
}
