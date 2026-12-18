# MASTER BLUEPRINT: RANCANGAN KURIKULUM RESMI NEW HSK 4 (BAB 56 – BAB 105)
## HaloHanzi Pedagogical Curriculum Expansion (1.000 Kosakata Resmi New HSK 4)

> Dokumen ini memetakan seluruh **1.000 Kosakata Resmi New HSK 4 (HSK 3.0 Band 4, entri ID 1 – 1000 pada `new_hsk_4.json`)** ke dalam **50 Bab Tematik Komprehensif (Bab 56 s/d Bab 105)** yang terkelompok dalam **10 Modul Makro**.
> Disusun mengikuti standar akademis internasional kemahiran bahasa Mandarin (Hanban / CTI / International Chinese Language Education Framework GF 0025-2021) dengan kepatuhan mutlak terhadap `docs/EXERCISE_CONTRACT.md` (termasuk Rule 10 s/d Rule 16) dan `docs/CARTOON_ILLUSTRATION_STYLE_GUIDE.md`.

---

## 1. Analisis & Metrik Kurikulum New HSK 4
- **Total Kosakata Standar Resmi New HSK 4**: **1.000 Entri Resmi** (Kumulatif New HSK 1 [300 kata] + HSK 2 [200 kata] + HSK 3 [500 kata] + HSK 4 [1.000 kata] = **2.000 Kosakata Total**).
  - *Catatan Homograf & Polisemi Resmi CTI*: `重` (`chóng` ID 86 & `zhòng` ID 960), `空` (`kōng` ID 436 & `kòng` ID 439), serta `生` (`shēng` Kata Kerja ID 646 & `shēng` Kata Sifat ID 647) seluruhnya dipetakan terpisah berdasarkan ID resmi sehingga 0 kata terlewat dan 0 tumpang tindih.
- **Cakupan Bab Baru**: **50 Bab Tematik (Bab 56 hingga Bab 105)** melanjutkan Bab 1 s/d Bab 55.
- **Struktur Modul Paralel (Siap Kolaborasi `dev1` & `dev2`)**:
  - `tools/curriculum_data_56_65.py`: Bab 56–65 (Modul 1–2: Sosial, Emosi, Psikologi, Pendidikan & Akademik — 200 kata)
  - `tools/curriculum_data_66_75.py`: Bab 66–75 (Modul 3–4: Karier, Organisasi, Ekonomi & Bisnis — 200 kata)
  - `tools/curriculum_data_76_85.py`: Bab 76–85 (Modul 5–6: Teknologi, Sains, Perjalanan & Tata Kota — 200 kata)
  - `tools/curriculum_data_86_95.py`: Bab 86–95 (Modul 7–8: Kesehatan, Gaya Hidup, Seni, Budaya & Alam — 200 kata)
  - `tools/curriculum_data_96_105.py`: Bab 96–105 (Modul 9–10: Hukum, Masyarakat, Logika Wacana & Grand Sintesis HSK 4 — 200 kata)
- **Distribusi Stage per Bab**: Tepat **5 Stage per Bab** (Total **250 Stage Aktif**).
- **Distribusi Part Latihan**: **2 Part per Stage** (Total **500 Part Latihan**).
- **Total Soal Interaktif**: **5.000 Latihan Soal** (10 Soal per Part = 100 Soal per Bab; distribusi seimbang *Picture Choice*, *Sentence Builder*, *Match Pairs*, *Pinyin Keyboard*, *Sentence Choice*, dan *Listening*).
- **Tingkat Cakupan Kosakata**: **100.0% (1.000 dari 1.000 entri resmi New HSK 4 terpetakan tuntas)**.

### Disiplin Kontrak Desain Mutlak (`docs/EXERCISE_CONTRACT.md`)
- **Rule 10 (Zero Background Mandate pada Listening)**: Seluruh soal listening (*"Apa yang Anda dengar?"*) wajib `illustrationRes = 0` berlatar putih bersih.
- **Rule 11 & 12 (Safe Padding & Kode Bersih)**: Unclipped safe padding pada seluruh kartu opsi dan kode bersih bebas dead comments.
- **Rule 13 (Zero Emoji & Zero Generic Placeholder)**: `emoji = ""` pada seluruh `PictureOption`; dilarang menggunakan `ic_target`, `ic_crown`, `ic_book`, `ic_cap`, `ic_coin` sebagai placeholder generik.
- **Rule 14 (Ilustrasi Kartun 2D Ekspresif HaloHanzi)**: Mengutamakan aset kartun 2D ekspresif (`art_*.webp`, 512x512, latar `#FFFFFF`, margin aman >= 10%) dan ikon semantik 1:1.
- **Rule 15 (Kode & Dokumentasi 100% Orisinal)**: Dilarang keras mencantumkan nama/identitas aplikasi kompetitor atau referensi eksternal pada komentar, nama fungsi, nama kelas, maupun dokumentasi.
- **Rule 16 (Presisi Hanzi-Pinyin & Zero Truncation)**: Rasio 1:1 mutlak antara token `targetHanzi` dan `targetPinyin` pada seluruh `wordChips`, prompt, dan `options`, dengan chip adaptif bebas terpotong serta alignment rata tengah presisi.

---

## 2. Ringkasan Matriks 50 Bab New HSK 4 (Bab 56 – Bab 105)

| No | Judul Bab (Indonesia & Mandarin) | Tema Utama & Fokus Komunikasi | Kosakata Kunci | Jml Stage | Part / Soal | Status |
|:---|:---|:---|:---|:---:|:---:|:---:|
| Bab 56 | **Cinta, Kasih Sayang & Relasi Dekat**<br>`情感挚爱与亲密关系` | Mengungkapkan cinta, kasih sayang, keluarga, persahabatan erat, pernikah... | 爱情, 爱心, 抱, 父女, 父亲, 父子... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 57 | **Etika Sosial, Pergaulan & Reputasi**<br>`社交礼仪、人际交往与印象` | Membangun jejaring sosial, tata krama pergaulan, kesan pertama, penghorm... | 打招呼, 对方, 干杯, 各, 各位, 害羞... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 58 | **Dinamika Emosi, Ketenangan & Ketegangan**<br>`情绪波动、心理状态与心态` | Mendeskripsikan spektrum emosi mendalam: sukacita, kegelisahan, kekecewa... | 得意, 烦, 烦恼, 放松, 感觉, 感情... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 59 | **Karakter Pribadi, Sikap & Watak**<br>`性格特质、品德修养与态度` | Menggambarkan kepribadian, integritas, ketekunan, keberanian, kejujuran,... | 笨, 诚实, 粗, 粗心, 敢, 积极... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 60 | **Komunikasi, Diskusi & Ekspresi Pendapat**<br>`沟通对话、观点表达与交流` | Menyampaikan argumen, berdiskusi, bernegosiasi, menyetujui, menolak, dan... | 表示, 表扬, 答应, 答, 答案, 回复... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 61 | **Kehidupan Kampus, Jurusan & Gelar**<br>`校园生活、专业选择与学位` | Membahas perkuliahan, pemilihan jurusan, fakultas, beasiswa, wisuda, dan... | 报名, 毕业, 毕业生, 博士, 多数, 奖学金... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 62 | **Penelitian, Ujian & Prestasi Belajar**<br>`学术研究、考试评估与学业` | Membahas metode riset, evaluasi ujian, nilai akademik, tugas ilmiah, dan... | 报考, 背, 笔试, 不论, 达到, 调查... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 63 | **Membaca, Menulis & Literasi Bahasa**<br>`阅读写作、文字表达与语言` | Menguasai kosakata literasi, struktur teks, penerjemahan, kamus, tanda b... | 词语, 翻译, 父母, 回信, 口语, 两... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 64 | **Keterampilan, Bakat & Pertumbuhan Diri**<br>`技能提升、才华培养与成长` | Membahas pelatihan keahlian, bakat, kebiasaan produktif, latihan berulan... | 成功, 成为, 发送, 功夫, 家乡, 理想... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 65 | **Pengetahuan, Pengalaman & Kebijaksanaan**<br>`知识积累、实践经验与智慧` | Membahas wawasan, pelajaran hidup, logika berpikir, ingatan, pemahaman m... | 猜, 感受, 估计, 好笑, 怀疑, 回忆... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 66 | **Rekrutmen, Wawancara & Awal Karier**<br>`求职招聘、面试入职与职业` | Membahas lamaran kerja, CV, wawancara, rekrutmen, kontrak kerja, dan ori... | 大大, 待, 低, 赶, 工资, 喊... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 67 | **Tugas Kantor, Rapat & Kolaborasi Tim**<br>`办公事务、会议汇报与协作` | Membahas agenda kerja, rapat, laporan, jadwal, dokumen kantor, dan siner... | 安排, 表, 表格, 打印, 打印机, 复印... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 68 | **Manajemen, Tanggung Jawab & Kepemimpinan**<br>`管理统筹、职责担当与领导` | Membahas kepemimpinan, organisasi, pengambilan keputusan, pengawasan, de... | 部分, 部门, 查看, 查找, 从此, 单位... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 69 | **Kinerja, Promosi & Profesionalisme**<br>`工作绩效、晋升发展与专业` | Membahas efisiensi, target kerja, evaluasi kinerja, promosi jabatan, ino... | 办理, 办事, 标准, 步, 错过, 赶紧... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 70 | **Profesi, Industri & Layanan Publik**<br>`行业分工、职业群体与服务` | Mengenal ragam profesi modern, sektor industri, layanan pelanggan, dan p... | 厨师, 大巴, 感人, 歌手, 工人, 顾客... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 71 | **Belanja, Harga & Transaksi Konsumen**<br>`消费购物、价格折扣与交易` | Membahas negosiasi harga, diskon, metode pembayaran, struk, pengiriman, ... | 打折, 低价, 费, 费用, 付, 赶快... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 72 | **Keuangan Pribadi, Bank & Anggaran**<br>`理财储蓄、银行金融与预算` | Membahas perbankan, tabungan, pinjaman, mata uang, anggaran rumah tangga... | 各地, 故意, 换乘, 获取, 加快, 价钱... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 73 | **Perusahaan, Pasar & Pemasaran**<br>`企业运营、市场竞争与营销` | Membahas pendirian usaha, strategi pasar, persaingan bisnis, kerja sama ... | 饼干, 操场, 低于, 点头, 多样, 放弃... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 74 | **Kualitas Produk, Merek & Produksi**<br>`产品质量、品牌口碑与生产` | Membahas manufaktur, bahan baku, kontrol mutu, desain produk, merek daga... | 保证, 背包, 材料, 产生, 各种, 红包... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 75 | **Investasi, Pendapatan & Pembangunan Ekonomi**<br>`经济贸易、收入增长与发展` | Membahas ekonomi makro, pertumbuhan pendapatan, investasi, sumber daya, ... | 掉, 丰富, 赶上, 国际, 加入, 减... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 76 | **Internet, Aplikasi & Komunikasi Digital**<br>`网络应用、数字通信与信息` | Membahas dunia daring, situs web, media sosial, unggah-unduh, keamanan a... | 点名, 短信, 互联网, 接着, 连, 密码... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 77 | **Perangkat Pintar, Komputer & Data**<br>`智能设备、电脑软件与数据` | Membahas perangkat keras, perangkat lunak, layar, baterai, penyimpanan d... | 厕所, 超过, 乘坐, 重新, 打扰, 地址... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 78 | **Media Massa, Berita & Iklan**<br>`新闻传媒、广播出版与广告` | Membahas jurnalisme, siaran televisi, surat kabar, wawancara media, ikla... | 本科, 播放, 不满, 出行, 道, 道歉... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 79 | **Sains, Eksperimen & Inovasi Teknologi**<br>`科学探索、实验发现与创新` | Membahas ilmu pengetahuan alam, penemuan, eksperimen, teknologi mutakhir... | 棒, 吃惊, 地球, 反对, 挂, 基本上... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 80 | **Energi, Mesin & Infrastruktur Modern**<br>`能源动力、机械工程与设施` | Membahas listrik, energi terbarukan, mesin, konstruksi, jembatan, komuni... | 厂, 底下, 高于, 工厂, 功课, 积累... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 81 | **Bandara, Keamanan & Penerbangan**<br>`航空出行、安检登机与旅途` | Membahas pemeriksaan keamanan, paspor, visa, bagasi, jadwal penerbangan,... | 安检, 乘, 乘客, 出差, 到来, 登机... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 82 | **Lalu Lintas, Kendaraan & Keselamatan Jalan**<br>`道路交通、车辆驾驶与安全` | Membahas berkendara, kemacetan, rambu lalu lintas, transportasi umum, pa... | 车速, 车位, 道路, 电动车, 动车, 堵车... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 83 | **Pariwisata, Pemandangan & Akomodasi**<br>`旅游观光、风景名胜与住宿` | Membahas destinasi wisata, pemandu, hotel, pemandangan indah, foto kenan... | 白酒, 参观, 大厅, 导游, 度假, 风景... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 84 | **Tata Ruang Kota, Bangunan & Lingkungan Hunian**<br>`城市建筑、街区布局与居住` | Membahas arsitektur, apartemen, sewa rumah, fasilitas umum, tata kota, d... | 便于, 城, 出口, 出租, 厨房, 窗... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 85 | **Geografi, Wilayah & Arah Spasial**<br>`地理风貌、区域位置与空间` | Membahas wilayah geografis, batas negara, benua, samudra, arah mata angi... | 北部, 从中, 到底, 东部, 对面, 方面... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 86 | **Kesehatan Fisik, Gejala & Medis**<br>`身体健康、病症诊疗与医疗` | Membahas pemeriksaan medis, gejala penyakit, pengobatan, pencegahan, nut... | 鼻子, 打针, 肚子, 感, 胳膊, 护士... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 87 | **Olahraga, Kebugaran & Semangat Kompetisi**<br>`体育健身、竞技赛事与活力` | Membahas cabang olahraga, latihan kebugaran, pertandingan, skor, kemenan... | 参赛, 打败, 大赛, 队, 队员, 汗... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 88 | **Kuliner, Cita Rasa & Pola Makan**<br>`饮食烹饪、风味口感与营养` | Membahas bahan makanan, teknik memasak, cita rasa, gizi, restoran, dan e... | 烤, 苦, 辣, 零食, 满, 美食... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 89 | **Rumah Tangga, Perabot & Kebersihan**<br>`居家生活、日用器具与整理` | Membahas perlengkapan rumah tangga, perabotan, pekerjaan rumah, kerapian... | 擦, 袋子, 关键, 盒子, 家具, 家庭... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 90 | **Mode, Penampilan & Kebiasaan Harian**<br>`衣着打扮、外貌形象与作息` | Membahas busana, gaya penampilan, perawatan diri, rutinitas harian, dan ... | 餐厅, 戴, 符合, 理发, 亮, 毛衣... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 91 | **Film, Musik & Seni Pertunjukan**<br>`影视音乐、舞台演出与娱乐` | Membahas perfilman, musik, konser, teater, akting, hiburan, dan apresias... | 按照, 表现, 不断, 电视剧, 钢琴, 歌声... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 92 | **Seni Rupa, Sastra & Estetika**<br>`艺术创作、文学欣赏与审美` | Membahas seni lukis, kaligrafi, patung, sastra, puisi, novel, pameran, d... | 本来, 打工, 幅, 干活儿, 国籍, 看法... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 93 | **Tradisi, Adat Istiadat & Warisan Budaya**<br>`传统文化、风俗习惯与遗产` | Membahas sejarah, perayaan tradisional, adat istiadat, warisan budaya, n... | 不便, 不如, 大夫, 逛, 交流, 节假日... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 94 | **Alam Semesta, Cuaca & Ekosistem**<br>`自然生态、气候变化与景物` | Membahas iklim, cuaca ekstrem, musim, bentang alam, fenomena langit, dan... | 吹, 大自然, 倒, 低温, 干, 高温... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 95 | **Lingkungan Hidup, Konservasi & Hewan**<br>`环保节能、生态保护与生物` | Membahas perlindungan lingkungan, polusi, daur ulang, flora, fauna, dan ... | 保护, 茶叶, 大约, 感动, 环保, 节约... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 96 | **Hukum, Aturan & Ketertiban Umum**<br>`法律法规、制度规范与秩序` | Membahas undang-undang, hak dan kewajiban warga, keadilan, ketertiban, k... | 办公, 刀, 儿童, 法, 法律, 交警... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 97 | **Isu Sosial, Kesejahteraan & Komunitas**<br>`社会民生、公益福利与社区` | Membahas kehidupan bermasyarakat, kepedulian sosial, sukarelawan, genera... | 抱歉, 公共, 共, 老年, 老是, 男性... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 98 | **Masalah, Risiko & Pemecahan Konflik**<br>`问题挑战、风险应对与解决` | Membahas identifikasi masalah, krisis, konflik, risiko, penanggulangan, ... | 此次, 错误, 复杂, 互相, 坏处, 将来... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 99 | **Perubahan, Tren & Dinamika Zaman**<br>`时代变迁、趋势发展与改革` | Membahas transformasi sosial, inovasi zaman, tren masa depan, reformasi,... | 不够, 出现, 此, 从来, 存, 当... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 100 | **Perbandingan, Penilaian & Standar Mutu**<br>`比较衡量、评价标准与优劣` | Membahas evaluasi objektif, kelebihan dan kekurangan, kriteria penilaian... | 等, 等到, 好好, 将, 棵, 另... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 101 | **Waktu, Durasi, Urutan & Momentum**<br>`时间节点、过程顺序与节奏` | Menguasai penanda waktu presisi, durasi, urutan kronologis, frekuensi, k... | 按时, 迟, 重, 既然, 竟然, 空... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 102 | **Kuantitas, Satuan Penggolong & Proporsi**<br>`数量计量、量词搭配与比例` | Menguasai kata penggolong HSK 4, satuan ukur, pecahan, persentase, estim... | 倍, 部, 场, 顿, 份, 公里... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 103 | **Kausalitas, Syarat & Hubungan Logis**<br>`因果条件、转折递进与逻辑` | Menguasai konjungsi kompleks, kalimat majemuk bertingkat, hubungan sebab... | 按, 并且, 不过, 不管, 不光, 此外... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 104 | **Modalitas, Derajat Penegasan & Nuansa Tutur**<br>`语气副词、程度表达与情态` | Menguasai adverbia modal, derajat kepastian, penegasan retoris, perkiraa... | 并, 差点儿, 底, 光, 仅, 仅仅... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |
| Bab 105 | **Grand Sintesis HSK 4: Wacana Akademik & Evaluasi Akhir**<br>`高阶融通、篇章综合与终极测评` | Mengintegrasikan seluruh 1.000 kosakata New HSK 4 dalam wacana analitis,... | 啊, 不必, 不得不, 不仅, 基本, 目的... (20 kata) | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |

---

## 3. Silabus Rinci Per Bab (Bab 56 s/d Bab 105)

### Bab 56: Cinta, Kasih Sayang & Relasi Dekat (情感挚爱与亲密关系)
- **Fokus & Konteks Akademis**: Mengungkapkan cinta, kasih sayang, keluarga, persahabatan erat, pernikahan, dan empati antarsesama.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ekspresi relasi afektif dan empati dalam wacana interpersonal.
  2. Penggunaan kata kerja perasaan dengan pelengkap derajat (得/很/非常).
  3. Pola kalimat pemberian perhatian, terima kasih, dan permohonan maaf formal.
  4. Kolokasi kata benda abstrak relasional dalam percakapan sehari-hari.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 56** (Mengenal 爱情, 爱心, 抱, 父女)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 56** (Mengenal 父亲, 父子, 感谢, 姑娘)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 56** (Mengenal 家长, 母女, 母亲, 母子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 56** (Mengenal 陪, 亲戚, 孙女, 孙子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 56** (Mengenal 幸福, 友情, 友谊, 原谅)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #2 | **爱情** | `àiqíng` | Kata Benda | cinta | love |
| 2 | #3 | **爱心** | `àixīn` | Kata Benda | kasih sayang, perhatian | compassion, caring |
| 3 | #16 | **抱** | `bào` | Kata Kerja | memegang, untuk merangkul, untuk memeluk | to hold, to embrace, to hug |
| 4 | #211 | **父女** | `fùnǚ` | Kata Benda | ayah dan anak perempuan | father and daughter |
| 5 | #212 | **父亲** | `fùqīn` | Kata Benda | ayah | father |
| 6 | #217 | **父子** | `fùzǐ` | Kata Benda | ayah dan anak | father and son |
| 7 | #233 | **感谢** | `gǎnxiè` | Kata Kerja | berterima kasih | to thank |
| 8 | #264 | **姑娘** | `gūniang` | Kata Benda | gadis | girl |
| 9 | #344 | **家长** | `jiāzhǎng` | Kata Benda | orang tua, kepala keluarga | parent, the head of the family |
| 10 | #514 | **母女** | `mǔnǚ` | Kata Benda | ibu dan anak perempuannya | mother and daughter |
| 11 | #515 | **母亲** | `mǔqīn` | Kata Benda | ibu | mother |
| 12 | #516 | **母子** | `mǔzǐ` | Kata Benda | ibu dan anak laki laki | mother and son |
| 13 | #549 | **陪** | `péi` | Kata Kerja | menemani, menemani seseorang | to accompany, to keep someone company |
| 14 | #584 | **亲戚** | `qīnqi` | Kata Benda | saudara, anggota keluarga saudara | relative, relative family member |
| 15 | #711 | **孙女** | `sūnnǚ` | Kata Benda | cucu perempuan | granddaughter |
| 16 | #712 | **孙子** | `sūnzi` | Kata Benda | cucu | grandson |
| 17 | #830 | **幸福** | `xìngfú` | Kata Benda / Kata Sifat | kebahagiaan; bahagia, membahagiakan | happiness; happy, blissful |
| 18 | #890 | **友情** | `yǒuqíng` | Kata Benda | persahabatan | friendship |
| 19 | #893 | **友谊** | `yǒuyì` | Kata Benda | persahabatan | friendship |
| 20 | #901 | **原谅** | `yuánliàng` | Kata Kerja | memaafkan, mengampuni | to forgive, to excuse, to pardon |

---

### Bab 57: Etika Sosial, Pergaulan & Reputasi (社交礼仪、人际交往与印象)
- **Fokus & Konteks Akademis**: Membangun jejaring sosial, tata krama pergaulan, kesan pertama, penghormatan, dan interaksi komunitas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan kesantunan, penghormatan, dan penerimaan tamu dalam konteks sosial.
  2. Struktur 对...有印象 / 留下印象 untuk menggambarkan kesan pertama.
  3. Penggunaan kata sifat evaluatif sosial untuk mendeskripsikan reputasi.
  4. Kalimat undangan, penyambutan, dan perpisahan bergaya semi-formal.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 57** (Mengenal 打招呼, 对方, 干杯, 各)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 57** (Mengenal 各位, 害羞, 聚, 聚餐)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 57** (Mengenal 聚会, 客气, 礼貌, 联系)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 57** (Mengenal 目前, 敲, 扔, 熟悉)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 57** (Mengenal 往往, 邀请, 印象, 尊重)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #115 | **打招呼** | `dǎ zhāohu` | Kosakata | menyapa, untuk menyapa | to greet, to say hello |
| 2 | #174 | **对方** | `duìfāng` | Kata Benda | pihak lain, rekan | the other party, counterpart |
| 3 | #221 | **干杯** | `gānbēi` | Kata Kerja | bersulang, bersorak | to toast, cheers |
| 4 | #244 | **各** | `gè` | Kata Ganti / Kata Keterangan | masing-masing, setiap; masing-masing | each, every; respectively |
| 5 | #247 | **各位** | `gèwèi` | Kata Ganti | semuanya, semuanya (hormat) | everyone, all (respectful) |
| 6 | #284 | **害羞** | `hàixiū` | Kata Sifat | malu, sayang sekali | shy, bshful |
| 7 | #413 | **聚** | `jù` | Kata Kerja | berkumpul | to gather, to assemble, to get together |
| 8 | #414 | **聚餐** | `jùcān` | Kata Kerja | makan malam bersama | to have a dinner together, to dine together |
| 9 | #415 | **聚会** | `jùhuì` | Kata Kerja / Kata Benda | berkumpul, bertemu; pesta, pertemuan | to get together, to meet, to gather; party, gathering, meeting |
| 10 | #432 | **客气** | `kèqi` | Kata Sifat / Kata Kerja | sopan; bersikap sopan, mengucapkan kata-kata yang sopan | polite, courteous; to be polite, to say polite remarks |
| 11 | #462 | **礼貌** | `lǐmào` | Kata Benda / Kata Sifat | kesopanan; sopan | courtesy, politeness; polite |
| 12 | #470 | **联系** | `liánxì` | Kata Kerja | menghubungi, untuk terhubung | to contact, to connect |
| 13 | #520 | **目前** | `mùqián` | Kata Benda | saat ini | currently, at present |
| 14 | #580 | **敲** | `qiāo` | Kata Kerja | mengetuk, menyerang | to knock, to tap, to strike |
| 15 | #615 | **扔** | `rēng` | Kata Kerja | melempar, untuk melemparkan | to throw, to toss |
| 16 | #689 | **熟悉** | `shúxi` | Kata Kerja | mengenal, untuk mengetahui dengan baik | to be familiar with, to know well |
| 17 | #766 | **往往** | `wǎngwǎng` | Kata Keterangan | sering | often, frequently |
| 18 | #858 | **邀请** | `yāoqǐng` | Kata Kerja | mengundang | to invite |
| 19 | #873 | **印象** | `yìnxiàng` | Kata Benda | kesan | impression |
| 20 | #989 | **尊重** | `zūnzhòng` | Kata Kerja / Kata Sifat | menghormati, menghargai; dihormati | to respect, to value; respected |

---

### Bab 58: Dinamika Emosi, Ketenangan & Ketegangan (情绪波动、心理状态与心态)
- **Fokus & Konteks Akademis**: Mendeskripsikan spektrum emosi mendalam: sukacita, kegelisahan, kekecewaan, amarah, ketenangan, dan motivasi batin.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola 令/让/使 + objek + kata sifat emosi untuk menyatakan penyebab perasaan.
  2. Penggunaan adverbia intensitas (极其/十分/格外/稍微) pada kondisi psikologis.
  3. Kontras antara ketenangan batin dan tekanan emosional dalam narasi reflektif.
  4. Pelengkap hasil dan keadaan pada kata kerja psikologis.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 58** (Mengenal 得意, 烦, 烦恼, 放松)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 58** (Mengenal 感觉, 感情, 后悔, 激动)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 58** (Mengenal 骄傲, 今后, 紧张, 冷静)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 58** (Mengenal 伤心, 失去, 头痛, 羡慕)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 58** (Mengenal 心情, 兴奋, 压, 压力)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #145 | **得意** | `déyì` | Kata Sifat | bangga, puas diri | proud, complacent |
| 2 | #190 | **烦** | `fán` | Kata Sifat / Kata Kerja | kesal, jengkel; mengganggu | annoyed, vexed; to bother |
| 3 | #191 | **烦恼** | `fánnǎo` | Kata Sifat | khawatir, tertekan | worried, distressed |
| 4 | #198 | **放松** | `fàngsōng` | Kata Kerja | bersantai | to relax |
| 5 | #227 | **感觉** | `gǎnjué` | Kata Benda / Kata Kerja | perasaan, rasa; untuk merasakan | feeling, sense; to feel |
| 6 | #229 | **感情** | `gǎnqíng` | Kata Benda | emosi, perasaan | emotion, feeling |
| 7 | #297 | **后悔** | `hòuhuǐ` | Kata Kerja | menyesali | regret |
| 8 | #322 | **激动** | `jīdòng` | Kata Sifat / Kata Kerja | bersemangat, gelisah, tergerak secara emosional; untuk menggairahkan, untuk mengagitasi, untuk bergerak (secara emosional) | excited, agitated, emotionally moved; to excite, to agitate, to move (emotionally) |
| 9 | #368 | **骄傲** | `jiāo’ào` | Kata Sifat / Kata Benda | sombong, angkuh; kesombongan | proud, arrogant, conceited; pride, arrogance |
| 10 | #387 | **今后** | `jīnhòu` | Kata Benda | mulai sekarang, di masa depan, selanjutnya | from now on, in the future, henceforth |
| 11 | #391 | **紧张** | `jǐnzhāng` | Kata Sifat | gugup, tegang, kekurangan pasokan | nervous, tense, strained, in short supply |
| 12 | #459 | **冷静** | `lěngjìng` | Kata Sifat | tenang, berkepala dingin | calm, cool-headed |
| 13 | #631 | **伤心** | `shāngxīn` | Kata Sifat | sedih, patah hati | sad, heartbroken |
| 14 | #654 | **失去** | `shīqù` | Kata Kerja | kalah, tersesat | to lose, to be lost |
| 15 | #751 | **头痛** | `tóutòng` | Kata Sifat | sakit kepala | headache |
| 16 | #798 | **羡慕** | `xiànmù` | Kata Kerja | iri, untuk mengagumi | to envy, to admire |
| 17 | #821 | **心情** | `xīnqíng` | Kata Benda | suasana hati, perasaan | mood, feeling |
| 18 | #825 | **兴奋** | `xīngfèn` | Kata Sifat / Kata Kerja | bersemangat, gembira; untuk menggairahkan, untuk membuat bersemangat | excited, thrilled; to excite, to get excited |
| 19 | #839 | **压** | `yā` | Kata Kerja | menekan, untuk menekan, untuk membebani | to press, to push down, to weigh down |
| 20 | #840 | **压力** | `yālì` | Kata Benda | tekanan, stres | pressure, stress |

---

### Bab 59: Karakter Pribadi, Sikap & Watak (性格特质、品德修养与态度)
- **Fokus & Konteks Akademis**: Menggambarkan kepribadian, integritas, ketekunan, keberanian, kejujuran, dan sikap hidup seseorang.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Deskripsi watak menggunakan pola 既...又... dan 不但...而且....
  2. Kata keterangan sikap (主动/自觉/认真/仔细) sebagai modifikator predikat.
  3. Struktur 对...的态度 untuk membahas pandangan terhadap suatu persoalan.
  4. Pemakaian kata sifat dwisuku ulang (AABB) untuk nuansa karakter.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 59** (Mengenal 笨, 诚实, 粗, 粗心)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 59** (Mengenal 敢, 积极, 将要, 懒)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 59** (Mengenal 耐心, 脾气, 实在, 熟)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 59** (Mengenal 态度, 细心, 性, 性格)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 59** (Mengenal 严格, 勇敢, 仔细, 自信)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #26 | **笨** | `bèn` | Kata Sifat | bodoh | stupid, foolish |
| 2 | #81 | **诚实** | `chéngshí` | Kata Sifat | jujur | honest |
| 3 | #105 | **粗** | `cū` | Kata Sifat | kasar, tebal | coarse, rough, thick |
| 4 | #106 | **粗心** | `cūxīn` | Kata Sifat | ceroboh | careless |
| 5 | #223 | **敢** | `gǎn` | Kata Kerja | berani | to dare |
| 6 | #323 | **积极** | `jījí` | Kata Sifat | positif | positive |
| 7 | #358 | **将要** | `jiāngyào` | Kata Keterangan | akan | will, be going to, be about to |
| 8 | #452 | **懒** | `lǎn` | Kata Sifat | malas, menganggur | lazy, idle |
| 9 | #521 | **耐心** | `nàixīn` | Kata Sifat / Kata Benda | sabar; kesabaran | patient; patience |
| 10 | #552 | **脾气** | `píqi` | Kata Benda | temperamen, watak | temperament, disposition, temper |
| 11 | #664 | **实在** | `shízài` | Kata Sifat / Kata Keterangan | jujur, dapat diandalkan; sungguh, tentu saja | honest, reliable; really, indeed |
| 12 | #688 | **熟** | `shú/shóu` | Kata Sifat | matang | ripe, cooked, mature |
| 13 | #717 | **态度** | `tàidù` | Kata Benda | sikap, cara | attitude, manner |
| 14 | #792 | **细心** | `xìxīn` | Kata Sifat | teliti, cermat, penuh perhatian | careful, attentive |
| 15 | #828 | **性** | `xìng` | Akhiran | akhiran yang berarti sifat, karakter, kualitas | suffix meaning nature, character, quality |
| 16 | #831 | **性格** | `xìnggé` | Kata Benda | karakter | character |
| 17 | #845 | **严格** | `yángé` | Kata Sifat / Kata Kerja | ketat; untuk membatasi secara ketat | strict, stringent; to restrict strictly |
| 18 | #877 | **勇敢** | `yǒnggǎn` | Kata Sifat | berani | brave, courageous |
| 19 | #979 | **仔细** | `zǐxì` | Kata Sifat | hati-hati, penuh perhatian, teliti | careful, attentive, meticulous |
| 20 | #983 | **自信** | `zìxìn` | Kata Kerja / Kata Benda / Kata Sifat | percaya pada diri sendiri; kepercayaan diri; percaya diri | to believe in oneself; self-confidence, confidence; confident |

---

### Bab 60: Komunikasi, Diskusi & Ekspresi Pendapat (沟通对话、观点表达与交流)
- **Fokus & Konteks Akademis**: Menyampaikan argumen, berdiskusi, bernegosiasi, menyetujui, menolak, dan merespons lawan bicara secara lugas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola penyampaian opini: 在我看来 / 据我所知 / 就...而言.
  2. Verba pelaporan tuturan (表示/指出/强调/否认/建议) dalam wacana formal.
  3. Kalimat retoris dan sanggahan halus dengan 难道...吗 dan 未必.
  4. Kata seru dan partikel modal akhir kalimat untuk nuansa percakapan alami.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 60** (Mengenal 表示, 表扬, 答应, 答)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 60** (Mengenal 答案, 回复, 建议, 接受)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 60** (Mengenal 解释, 拒绝, 批评, 说明)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 60** (Mengenal 谈, 讨论, 提, 提到)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 60** (Mengenal 相反, 笑话, 意见, 重点)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #35 | **表示** | `biǎoshì` | Kata Kerja | mengungkapkan, untuk menunjukkan | to express, to indicate, to show |
| 2 | #37 | **表扬** | `biǎoyáng` | Kata Kerja | memuji | to praise, to commend |
| 3 | #111 | **答应** | `dāying` | Kata Kerja | menyetujui, berjanji, membalas | to agree, to promise, to reply |
| 4 | #112 | **答** | `dá` | Kata Kerja | menjawab, untuk membalas | to answer, to reply |
| 5 | #113 | **答案** | `dá’àn` | Kata Benda | jawaban, solusi | answer, solution |
| 6 | #307 | **回复** | `huífù` | Kata Kerja | membalas | reply |
| 7 | #354 | **建议** | `jiànyì` | Kata Kerja / Kata Benda | menyarankan, mengusulkan, merekomendasikan; saran, usulan, rekomendasi | to suggest, to propose, to recommend; suggestion, proposal, recommendation |
| 8 | #380 | **接受** | `jiēshòu` | Kata Kerja | menerima | accept |
| 9 | #386 | **解释** | `jiěshì` | Kata Kerja | menjelaskan, untuk menafsirkan, untuk menjelaskan | to explain, to interpret, to account for |
| 10 | #416 | **拒绝** | `jùjué` | Kata Kerja | menolak | to refuse, to reject, to decline |
| 11 | #550 | **批评** | `pīpíng` | Kata Kerja | mengkritik | to criticize |
| 12 | #700 | **说明** | `shuōmíng` | Kata Kerja / Kata Benda | menjelaskan, untuk memperjelas; penjelasan, instruksi | to explain, to clarify; explanation, instructions |
| 13 | #719 | **谈** | `tán` | Kata Kerja | berbicara, berdiskusi | to talk, to discuss |
| 14 | #723 | **讨论** | `tǎolùn` | Kata Kerja | berdiskusi, untuk membicarakan | to discuss, to talk over |
| 15 | #726 | **提** | `tí` | Kata Kerja | membawa, mengangkat, menyebutkan, membesarkan | to carry, to lift, to mention, to bring up |
| 16 | #728 | **提到** | `tídào` | Kata Kerja | menyebutkan, untuk merujuk | to mention, to refer to |
| 17 | #804 | **相反** | `xiāngfǎn` | Kata Sifat / Kata Sambung | berlawanan, sebaliknya; sebaliknya | opposite, contrary; on the contrary |
| 18 | #817 | **笑话** | `xiàohua` | Kata Benda / Kata Kerja | lelucon, tawa; untuk bercanda, untuk ditertawakan | joke, laughter; to joke, to laugh at |
| 19 | #868 | **意见** | `yìjiàn` | Kata Benda | pendapat | opinion |
| 20 | #961 | **重点** | `zhòngdiǎn` | Kata Benda / Kata Keterangan | poin kunci, penekanan; terutama, dengan tegas | key point, emphasis; mainly, emphatically |

---

### Bab 61: Kehidupan Kampus, Jurusan & Gelar (校园生活、专业选择与学位)
- **Fokus & Konteks Akademis**: Membahas perkuliahan, pemilihan jurusan, fakultas, beasiswa, wisuda, dan kehidupan akademik kampus.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan pilihan jurusan dan jenjang akademik (主修/毕业/获得学位).
  2. Penggunaan kata kerja bantu 打算 / 准备 / 决定 untuk rencana studi.
  3. Struktur 从...毕业 dan 考上... dalam narasi riwayat pendidikan.
  4. Kolokasi kosakata administrasi kampus dan pendaftaran kuliah.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 61** (Mengenal 报名, 毕业, 毕业生, 博士)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 61** (Mengenal 多数, 奖学金, 教授, 教学)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 61** (Mengenal 教育, 课堂, 期, 期末)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 61** (Mengenal 入学, 身份证, 申请, 师生)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 61** (Mengenal 学院, 研究生, 院长, 专业)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #18 | **报名** | `bàomíng` | Kata Kerja | mendaftar, untuk mendaftar | to sign up, to register |
| 2 | #29 | **毕业** | `bìyè` | Kata Kerja | lulus | to graduate |
| 3 | #30 | **毕业生** | `bìyèshēng` | Kata Benda | lulus | graduate |
| 4 | #42 | **博士** | `bóshì` | Kata Benda | dokter | doctor |
| 5 | #181 | **多数** | `duōshù` | Kata Benda | mayoritas | majority |
| 6 | #361 | **奖学金** | `jiǎngxuéjīn` | Kata Benda | beasiswa, persekutuan | scholarship, fellowship |
| 7 | #375 | **教授** | `jiàoshòu` | Kata Benda | profesor | professor |
| 8 | #376 | **教学** | `jiàoxué` | Kata Benda | mengajar | teach |
| 9 | #377 | **教育** | `jiàoyù` | Kata Benda / Kata Kerja | pendidikan; untuk mendidik | education; to educate |
| 10 | #433 | **课堂** | `kètáng` | Kata Benda | kelas | classroom |
| 11 | #564 | **期** | `qī` | Satuan | periode, fase; kata bantu bilangan untuk masalah, semester, dll. | period, phase; measure word for issues, semesters, etc. |
| 12 | #565 | **期末** | `qīmò` | Kata Benda | akhir semester | end of term, end of semester |
| 13 | #624 | **入学** | `rùxué` | Kata Kerja | masuk sekolah, untuk mendaftar | to enter school, to enroll |
| 14 | #643 | **身份证** | `shēnfènzhèng` | Kata Benda | kartu identitas | ID card, identification card |
| 15 | #644 | **申请** | `shēnqǐng` | Kata Kerja | melamar, untuk mengajukan lamaran | to apply, to file an application |
| 16 | #655 | **师生** | `shīshēng` | Kata Benda | guru dan murid | teacher and student, teachers and students |
| 17 | #838 | **学院** | `xuéyuàn` | Kata Benda | perguruan tinggi, akademi, institut | college, academy, institute |
| 18 | #847 | **研究生** | `yánjiūshēng` | Kata Benda | mahasiswa pascasarjana, pascasarjana | graduate student, postgraduate |
| 19 | #904 | **院长** | `yuànzhǎng` | Kata Benda | dekan, kepala perguruan tinggi atau institut | dean, head of a college or institute |
| 20 | #969 | **专业** | `zhuānyè` | Kata Benda / Kata Sifat | spesialisasi, jurusan; profesional, terspesialisasi | specialty, major; professional, specialized |

---

### Bab 62: Penelitian, Ujian & Prestasi Belajar (学术研究、考试评估与学业)
- **Fokus & Konteks Akademis**: Membahas metode riset, evaluasi ujian, nilai akademik, tugas ilmiah, dan pencapaian belajar.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola kausalitas hasil akademik (通过...取得... / 由于...导致...).
  2. Kata kerja proses riset (调查/分析/总结/证明) dengan objek klausa.
  3. Struktur perbandingan peningkatan capaian (比以前提高了...).
  4. Penggunaan pelengkap potensi (V得懂 / V不出来 / V得了) dalam konteks belajar.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 62** (Mengenal 报考, 背, 笔试, 不论)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 62** (Mengenal 达到, 调查, 方式, 分数)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 62** (Mengenal 高考, 路过, 试题, 顺便)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 62** (Mengenal 通过, 无论, 研究, 预习)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 62** (Mengenal 证, 证明, 自习, 做法)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #17 | **报考** | `bàokǎo` | Kata Kerja | melamar ujian, untuk mendaftar ujian | to apply for an exam, to register for a test |
| 2 | #20 | **背** | `bēi` | Kata Kerja | membawa di belakang | to carry on the back |
| 3 | #28 | **笔试** | `bǐshì` | Kata Kerja | tes tertulis, untuk mengikuti ujian tertulis | written test, to take a written exam |
| 4 | #48 | **不论** | `búlùn` | Kata Sambung | tidak masalah, bagaimanapun juga | no matter, regardless |
| 5 | #114 | **达到** | `dádào` | Kata Kerja | mencapai, untuk mencapai | to reach, to achieve |
| 6 | #162 | **调查** | `diàochá` | Kata Kerja | menyelidiki | to investigate |
| 7 | #194 | **方式** | `fāngshì` | Kata Benda | cara, metode | way, method |
| 8 | #201 | **分数** | `fēnshù` | Kata Benda | skor, nilai, pecahan | score, grade, fraction |
| 9 | #237 | **高考** | `gāokǎo` | Kata Benda | gaokao, ujian masuk perguruan tinggi | Gaokao, college entrance examination |
| 10 | #487 | **路过** | `lùguò` | Kata Kerja | lewat, untuk lewat | to pass by, to go by |
| 11 | #675 | **试题** | `shìtí` | Kata Benda | soal ujian, kertas ujian | test questions, exam paper |
| 12 | #696 | **顺便** | `shùnbiàn` | Kata Keterangan | dengan nyaman, sambil lalu | conveniently, in passing |
| 13 | #744 | **通过** | `tōngguò` | Kata Kerja / Kata Depan | melewati, untuk melewati; melalui | to pass through, to go through; by means of |
| 14 | #784 | **无论** | `wúlùn` | Kata Sambung | tidak peduli apa, bagaimanapun juga | no matter what, regardless |
| 15 | #846 | **研究** | `yánjiū` | Kata Kerja | meneliti, mempelajari | to research, to study |
| 16 | #899 | **预习** | `yùxí` | Kata Kerja | melihat pratinjau, untuk mempersiapkan | to preview, to prepare |
| 17 | #931 | **证** | `zhèng` | Kata Benda | sertifikat, bukti | certificate, proof, evidence |
| 18 | #935 | **证明** | `zhèngmíng` | Kata Kerja / Kata Benda | membuktikan, untuk menunjukkan; bukti, sertifikat | to prove, to demonstrate; proof, certificate |
| 19 | #982 | **自习** | `zìxí` | Kata Kerja | belajar sendiri | to study on one’s own |
| 20 | #992 | **做法** | `zuòfǎ` | Kata Benda | cara melakukan sesuatu, latihan | way of doing things, practice |

---

### Bab 63: Membaca, Menulis & Literasi Bahasa (阅读写作、文字表达与语言)
- **Fokus & Konteks Akademis**: Menguasai kosakata literasi, struktur teks, penerjemahan, kamus, tanda baca, dan keterampilan berbahasa.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola kalimat 把 untuk penyuntingan teks (把这篇文章修改一下).
  2. Penggunaan kata penggolong teks (篇/段/句/页/行/本).
  3. Struktur 用...表达 / 翻译成... dalam keterampilan lintas bahasa.
  4. Kata kerja reduplikasi (读一读/写一写/查一查) untuk instruksi literasi.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 63** (Mengenal 词语, 翻译, 父母, 回信)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 63** (Mengenal 口语, 两, 内容, 日记)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 63** (Mengenal 日期, 日子, 填写, 网页)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 63** (Mengenal 文章, 文字, 语法, 阅读)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 63** (Mengenal 者, 作家, 作文, 作者)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #98 | **词语** | `cíyǔ` | Kata Benda | kata, frasa | word, phrase |
| 2 | #189 | **翻译** | `fānyì` | Kata Kerja / Kata Benda | menerjemahkan; terjemahan | to translate; translation |
| 3 | #210 | **父母** | `fùmǔ` | Kata Benda | orang tua | parents |
| 4 | #308 | **回信** | `huíxìn` | Kata Kerja / Kata Benda | membalas surat, menulis kembali; surat balasan, tanggapan | reply to a letter, write backl; reply letter, response |
| 5 | #440 | **口语** | `kǒuyǔ` | Kata Benda | bahasa lisan | spoken language |
| 6 | #473 | **两** | `liǎng` | Satuan | kata bantu bilangan untuk kendaraan, hewan, dll. | measure word for vehicles, animals, etc. |
| 7 | #529 | **内容** | `nèiróng` | Kata Benda | isi, substansi | content, substance |
| 8 | #619 | **日记** | `rìjì` | Kata Benda | buku harian | diary |
| 9 | #620 | **日期** | `rìqī` | Kata Benda | tanggal | date |
| 10 | #621 | **日子** | `rìzi` | Kata Benda | hari, kehidupan, waktu | day, life, time |
| 11 | #735 | **填写** | `tiánxiě` | Kata Kerja | mengisi, untuk melengkapi (formulir) | to fill in, to complete (a form) |
| 12 | #767 | **网页** | `wǎngyè` | Kata Benda | halaman web | webpage |
| 13 | #778 | **文章** | `wénzhāng` | Kata Benda | esai, artikel | essay, article |
| 14 | #779 | **文字** | `wénzì` | Kata Benda | menulis, karakter | writing, character |
| 15 | #898 | **语法** | `yǔfǎ` | Kata Benda | tata bahasa | grammar |
| 16 | #909 | **阅读** | `yuèdú` | Kata Kerja | membaca, membaca dengan suara keras | to read, to read aloud |
| 17 | #926 | **者** | `zhě` | Partikel | akhiran yang berarti orang, orang yang | suffix meaning person, one who |
| 18 | #993 | **作家** | `zuòjiā` | Kata Benda | penulis | writer, author |
| 19 | #998 | **作文** | `zuòwén` | Kata Kerja / Kata Benda | komposisi; untuk menulis komposisi | composition; to write a composition |
| 20 | #1000 | **作者** | `zuòzhě` | Kata Benda | penulis | author, writer |

---

### Bab 64: Keterampilan, Bakat & Pertumbuhan Diri (技能提升、才华培养与成长)
- **Fokus & Konteks Akademis**: Membahas pelatihan keahlian, bakat, kebiasaan produktif, latihan berulang, dan pengembangan potensi diri.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola bersyarat 只有...才... dan 只要...就... dalam konteks pencapaian diri.
  2. Penggunaan pelengkap arah kiasan (坚持下去 / 成长起来 / 克服过来).
  3. Struktur 具备...能力 / 养成...习惯 dalam wacana pengembangan diri.
  4. Adverbia progresif 逐渐 / 慢慢 / 越来越 untuk menggambarkan pertumbuhan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 64** (Mengenal 成功, 成为, 发送, 功夫)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 64** (Mengenal 家乡, 理想, 梦, 梦想)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 64** (Mengenal 目标, 能够, 能力, 巧)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 64** (Mengenal 巧克力, 失败, 师傅, 硕士)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 64** (Mengenal 听力, 无法, 养成, 做梦)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #79 | **成功** | `chénggōng` | Kata Kerja / Kata Sifat | berhasil; berhasil | to succeed; successful |
| 2 | #82 | **成为** | `chéngwéi` | Kata Kerja | menjadi | to become |
| 3 | #186 | **发送** | `fāsòng` | Kata Kerja | mengirim | to send |
| 4 | #251 | **功夫** | `gōngfu` | Kata Benda | kung fu, keterampilan, usaha | kung fu, skill, effort |
| 5 | #341 | **家乡** | `jiāxiāng` | Kata Benda | kampung halaman | hometown |
| 6 | #463 | **理想** | `lǐxiǎng` | Kata Benda / Kata Sifat | ideal, mimpi; ideal | ideal, dream; ideal |
| 7 | #505 | **梦** | `mèng` | Kata Benda / Kata Kerja | mimpi; untuk bermimpi | dream; to dream |
| 8 | #506 | **梦想** | `mèngxiǎng` | Kata Kerja / Kata Benda | bermimpi; mimpi | to dream; dream |
| 9 | #517 | **目标** | `mùbiāo` | Kata Benda | sasaran | goal, target, objective |
| 10 | #532 | **能够** | `nénggòu` | Kata Kerja | bisa, mampu | can, be able to, be capable of |
| 11 | #533 | **能力** | `nénglì` | Kata Benda | kemampuan, kapabilitas, kapasitas | ability, capability, capacity |
| 12 | #582 | **巧** | `qiǎo` | Kata Sifat | terampil, pandai, tepat waktu | skillful, clever, opportune |
| 13 | #583 | **巧克力** | `qiǎokèlì` | Kata Benda | cokelat | chocolate |
| 14 | #652 | **失败** | `shībài` | Kata Kerja / Kata Sifat | gagal; gagal, tidak berhasil | to fail; failed, unsuccessful |
| 15 | #653 | **师傅** | `shīfu` | Kata Benda | tuan, pekerja terampil, sapaan hormat untuk seorang pedagang | master, skilled worker, respectful address for a tradesperson |
| 16 | #702 | **硕士** | `shuòshì` | Kata Benda | menguasai | master |
| 17 | #737 | **听力** | `tīnglì` | Kata Benda | kemampuan mendengarkan, pendengaran | listening ability, hearing |
| 18 | #782 | **无法** | `wúfǎ` | Kata Kerja | tidak mampu | unable, incapable |
| 19 | #856 | **养成** | `yǎngchéng` | Kata Kerja | mengembangkan, mengolah, membentuk | to develop, to cultivate, to form |
| 20 | #994 | **做梦** | `zuòmèng` | Kata Kerja | bermimpi | to dream, to have a dream |

---

### Bab 65: Pengetahuan, Pengalaman & Kebijaksanaan (知识积累、实践经验与智慧)
- **Fokus & Konteks Akademis**: Membahas wawasan, pelajaran hidup, logika berpikir, ingatan, pemahaman mendalam, dan inspirasi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Verba kognitif (意识到/体会到/感受到/认识到) diikuti klausa objek.
  2. Pola 从...中得到启发 / 吸取教训 dalam narasi reflektif.
  3. Kontras konkret vs abstrak menggunakan 不仅...而且... dan 与其...不如....
  4. Penggunaan 看来 / 显得 untuk penilaian berbasis pengamatan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 65** (Mengenal 猜, 感受, 估计, 好笑)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 65** (Mengenal 怀疑, 回忆, 经验, 考虑)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 65** (Mengenal 理解, 难忘, 判断, 深)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 65** (Mengenal 提醒, 想法, 醒, 友好)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 65** (Mengenal 原因, 知识, 只好, 主意)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #60 | **猜** | `cāi` | Kata Kerja | menebak | to guess |
| 2 | #232 | **感受** | `gǎnshòu` | Kata Kerja / Kata Benda | perasaan, pengalaman; untuk merasakan | feeling, experience; to feel |
| 3 | #263 | **估计** | `gūjì` | Kata Kerja | memperkirakan, menebak | to estimate, to guess |
| 4 | #292 | **好笑** | `hǎoxiào` | Kata Sifat | lucu, konyol | funny, ridiculous |
| 5 | #303 | **怀疑** | `huáiyí` | Kata Kerja | ragu | doubt |
| 6 | #309 | **回忆** | `huíyì` | Kata Kerja | ingatan | memory |
| 7 | #399 | **经验** | `jīngyàn` | Kata Benda | pengalaman | experience |
| 8 | #422 | **考虑** | `kǎolǜ` | Kata Kerja | mempertimbangkan, memikirkan, merenungkan | to consider, to think over, to contemplate |
| 9 | #461 | **理解** | `lǐjiě` | Kata Kerja | memahami, untuk memahami | to understand, to comprehend |
| 10 | #526 | **难忘** | `nánwàng` | Kata Kerja | tak terlupakan, sulit untuk dilupakan | unforgettable, to be hard to forget |
| 11 | #548 | **判断** | `pànduàn` | Kata Kerja | menilai, untuk menentukan | to judge, to determine |
| 12 | #642 | **深** | `shēn` | Kata Sifat / Kata Keterangan | dalam, mendalam; (sangat, terlambat) | deep, profound; (deeply, late) |
| 13 | #731 | **提醒** | `tíxǐng` | Kata Kerja | mengingatkan, untuk memperingatkan | to remind, to alert |
| 14 | #809 | **想法** | `xiǎngfǎ` | Kata Benda | pemikiran, gagasan, pendapat | thought, idea, opinion |
| 15 | #827 | **醒** | `xǐng` | Kata Kerja | bangun, untuk sadar | to wake up, to sober up |
| 16 | #889 | **友好** | `yǒuhǎo` | Kata Sifat | ramah | friendly |
| 17 | #902 | **原因** | `yuányīn` | Kata Benda | sebab, alasan | cause, reason |
| 18 | #944 | **知识** | `zhīshi` | Kata Benda | pengetahuan | knowledge |
| 19 | #953 | **只好** | `zhǐhǎo` | Kata Keterangan | harus, terpaksa | have to, be forced to |
| 20 | #964 | **主意** | `zhǔyi` | Kata Benda | ide, pemikiran, rencana | idea, thought, plan |

---

### Bab 66: Rekrutmen, Wawancara & Awal Karier (求职招聘、面试入职与职业)
- **Fokus & Konteks Akademis**: Membahas lamaran kerja, CV, wawancara, rekrutmen, kontrak kerja, dan orientasi pegawai baru.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan rekrutmen dan kualifikasi (符合条件/具备经验/参加面试).
  2. Pola kalimat pasif 被 untuk hasil lamaran (被这家公司录取了).
  3. Struktur 申请...职位 / 签订...合同 dalam konteks ketenagakerjaan.
  4. Penggunaan 关于 / 对于 saat membahas syarat dan kompensasi kerja.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 66** (Mengenal 大大, 待, 低, 赶)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 66** (Mengenal 工资, 喊, 好处, 合格)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 66** (Mengenal 寄, 面试, 实际, 使用)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 66** (Mengenal 条件, 应聘, 用于, 招聘)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 66** (Mengenal 着火, 支付, 职业, 祝贺)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #124 | **大大** | `dàdà` | Kata Keterangan | sangat, secara signifikan | greatly, significantly |
| 2 | #131 | **待** | `dāi` | Kata Kerja | tinggal | to stay |
| 3 | #149 | **低** | `dī` | Kata Sifat / Kata Kerja | rendah; untuk menurunkan | low; to lower |
| 4 | #222 | **赶** | `gǎn` | Kata Kerja | bergegas, untuk mengejar ketinggalan | to hurry, to catch up |
| 5 | #257 | **工资** | `gōngzī` | Kata Benda | upah, gaji | wage, salary |
| 6 | #287 | **喊** | `hǎn` | Kata Kerja | berteriak | shout |
| 7 | #290 | **好处** | `hǎochù` | Kata Benda | keuntungan | benefit |
| 8 | #293 | **合格** | `hégé` | Kata Sifat | memenuhi syarat | qualified |
| 9 | #328 | **寄** | `jì` | Kata Kerja | mengirim | send |
| 10 | #510 | **面试** | `miànshì` | Kata Kerja | wawancara, audisi; untuk mewawancarai | interview, audition; to interview |
| 11 | #658 | **实际** | `shíjì` | Kata Benda / Kata Sifat | kenyataan, aktualitas; aktual, praktis | reality, actuality; actual, practical |
| 12 | #668 | **使用** | `shǐyòng` | Kata Kerja | menggunakan, untuk mempekerjakan | to use, to employ |
| 13 | #736 | **条件** | `tiáojiàn` | Kata Benda | kondisi, persyaratan, syarat | condition, requirement, terms |
| 14 | #876 | **应聘** | `yìngpìn` | Kata Kerja | melamar pekerjaan, untuk menanggapi iklan pekerjaan | to apply for a job, to respond to a job advertisement |
| 15 | #880 | **用于** | `yòngyú` | Kata Kerja | digunakan, untuk diterapkan | to be used for, to be applied to |
| 16 | #923 | **招聘** | `zhāopìn` | Kata Kerja | merekrut, untuk mempekerjakan | to recruit, to hire |
| 17 | #925 | **着火** | `zháohuǒ` | Kata Kerja | terbakar, untuk menyalakan | to catch fire, to ignite |
| 18 | #940 | **支付** | `zhīfù` | Kata Kerja | membayar (uang) | to pay (money) |
| 19 | #950 | **职业** | `zhíyè` | Kata Benda | pekerjaan, profesi | occupation, profession |
| 20 | #966 | **祝贺** | `zhùhè` | Kata Kerja | mengucapkan selamat | to congratulate, to offer congratulations |

---

### Bab 67: Tugas Kantor, Rapat & Kolaborasi Tim (办公事务、会议汇报与协作)
- **Fokus & Konteks Akademis**: Membahas agenda kerja, rapat, laporan, jadwal, dokumen kantor, dan sinergi tim kerja.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Struktur penugasan dan tenggat waktu (按时完成/负责.../向...汇报).
  2. Kata depan 按照 / 根据 untuk prosedur operasional kantor.
  3. Pola koordinasi tim (与...配合 / 共同完成 / 互相支持).
  4. Kalimat instruksi sopan dengan 请 / 麻烦 / 劳驾 dalam lingkungan kerja.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 67** (Mengenal 安排, 表, 表格, 打印)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 67** (Mengenal 打印机, 复印, 共同, 计划)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 67** (Mengenal 加班, 加强, 交, 排队)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 67** (Mengenal 任务, 时间表, 通知, 外出)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 67** (Mengenal 文件, 项, 约会, 支持)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #5 | **安排** | `ānpái` | Kata Kerja | mengatur | to arrange |
| 2 | #33 | **表** | `biǎo` | Kata Benda / Kata Kerja | arloji / formulir | watch, meter, table, form; (to express) |
| 3 | #34 | **表格** | `biǎogé` | Kata Benda | bentuk, meja | form, table |
| 4 | #119 | **打印** | `dǎyìn` | Kata Kerja | mencetak | to print |
| 5 | #120 | **打印机** | `dǎyìnjī` | Kata Benda | pencetak | printer |
| 6 | #213 | **复印** | `fùyìn` | Kata Kerja | memfotokopi, untuk menggandakan | to photocopy, to duplicate |
| 7 | #259 | **共同** | `gòngtóng` | Kata Sifat | umum, bersama | common, joint |
| 8 | #329 | **计划** | `jìhuà` | Kata Benda / Kata Kerja | rencana, proyek, program, skema; merencanakan, memetakan, bermaksud | plan, project, program, scheme; to plan, to map out, to intend |
| 9 | #334 | **加班** | `jiābān` | Kata Kerja | bekerja lembur | work overtime |
| 10 | #337 | **加强** | `jiāqiáng` | Kata Kerja | memperkuat | strengthen, reinforce |
| 11 | #367 | **交** | `jiāo` | Kata Kerja / Kata Benda | menyerahkan; untuk bertemu, untuk menyeberang; untuk berteman dengan; teman, kenalan, hubungan | to hand in, to submit; to meet, to cross; to make friends with; friend, acquaintance, relationship |
| 12 | #545 | **排队** | `páiduì` | Kata Kerja | berbaris, untuk mengantri | to line up, to queue up |
| 13 | #614 | **任务** | `rènwu` | Kata Benda | tugas, misi | task, assignment, mission |
| 14 | #659 | **时间表** | `shíjiānbiǎo` | Kata Benda | jadwal | schedule, timetable |
| 15 | #745 | **通知** | `tōngzhī` | Kata Kerja / Kata Benda | memberitahu, untuk menginformasikan; pemberitahuan | to notify, to inform; notice, notification |
| 16 | #760 | **外出** | `wàichū` | Kata Kerja | keluar, meninggalkan rumah | to go out, to leave home |
| 17 | #777 | **文件** | `wénjiàn` | Kata Benda | dokumen, berkas | document, file |
| 18 | #810 | **项** | `xiàng` | Satuan | kata bantu bilangan untuk proyek, item | measure word for projects, items |
| 19 | #907 | **约会** | `yuēhuì` | Kata Kerja / Kata Benda | sampai saat ini, untuk bertemu; tanggal, janji temu | to date, to meet up; date, appointment |
| 20 | #939 | **支持** | `zhīchí` | Kata Kerja | mendukung, untuk mendukung | to support, to back |

---

### Bab 68: Manajemen, Tanggung Jawab & Kepemimpinan (管理统筹、职责担当与领导)
- **Fokus & Konteks Akademis**: Membahas kepemimpinan, organisasi, pengambilan keputusan, pengawasan, delegasi, dan akuntabilitas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola tanggung jawab 由 + subjek + 负责 untuk pembagian wewenang.
  2. Verba pengambilan keputusan (决定/采取措施/制定计划) dalam manajemen.
  3. Struktur 在...的领导下 / 在...的支持下 dalam laporan organisasi.
  4. Penggunaan 必须 / 应当 / 务必 untuk penegasan standar operasional.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 68** (Mengenal 部分, 部门, 查看, 查找)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 68** (Mengenal 从此, 单位, 定, 队长)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 68** (Mengenal 分为, 负责, 负责人, 管理)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 68** (Mengenal 规定, 任何, 收听, 说明书)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 68** (Mengenal 责任, 直接, 指, 组)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #52 | **部分** | `bùfen` | Kata Benda | bagian, porsi | part, portion |
| 2 | #57 | **部门** | `bùmén` | Kata Benda | departemen, satuan | department, unit |
| 3 | #67 | **查看** | `chákàn` | Kata Kerja | memeriksa, untuk melihat | to check, to view |
| 4 | #69 | **查找** | `cházhǎo` | Kata Kerja | mencari, untuk mencari | to search for, to look up |
| 5 | #102 | **从此** | `cóngcǐ` | Kata Keterangan | sejak saat itu | from then on, since then |
| 6 | #134 | **单位** | `dānwèi` | Kata Benda | satuan, departemen | unit, department |
| 7 | #164 | **定** | `dìng` | Kata Kerja | memperbaiki, mengatur, menentukan | to fix, to set, to determine |
| 8 | #178 | **队长** | `duìzhǎng` | Kata Benda | pemimpin tim | team leader |
| 9 | #202 | **分为** | `fēnwéi` | Kata Kerja | dibagi menjadi | to be divided into |
| 10 | #215 | **负责** | `fùzé` | Kata Kerja / Kata Sifat | bertanggung jawab; bertanggung jawab | to be responsible; responsible |
| 11 | #216 | **负责人** | `fùzérén` | Kata Benda | orang yang bertanggung jawab | person in charge |
| 12 | #273 | **管理** | `guǎnlǐ` | Kata Kerja | mengelola | manage |
| 13 | #278 | **规定** | `guīdìng` | Kata Kerja / Kata Benda | menetapkan, meresepkan, menetapkan aturan; peraturan, aturan, ketentuan | stipulate, prescribe, set rules; regulation, rule, stipulation |
| 14 | #613 | **任何** | `rènhé` | Kata Ganti | apapun | any, whatever |
| 15 | #680 | **收听** | `shōutīng` | Kata Kerja | mendengarkan, untuk mendengarkan | to listen in, to tune in |
| 16 | #701 | **说明书** | `shuōmíngshū` | Kata Benda | buku petunjuk, buku penjelasan | instruction manual, user guide, explanatory booklet |
| 17 | #920 | **责任** | `zérèn` | Kata Benda | tanggung jawab, tugas | responsibility, duty |
| 18 | #948 | **直接** | `zhíjiē` | Kata Sifat | langsung, lugas | direct, straightforward |
| 19 | #951 | **指** | `zhǐ` | Kata Kerja | menunjuk, untuk menunjukkan | to point to, to indicate |
| 20 | #987 | **组** | `zǔ` | Kata Benda / (verb / classifier) | kelompok, tim; (untuk mengatur; kata bantu bilangan untuk kelompok) | group, team; (to organize; measure word for groups) |

---

### Bab 69: Kinerja, Promosi & Profesionalisme (工作绩效、晋升发展与专业)
- **Fokus & Konteks Akademis**: Membahas efisiensi, target kerja, evaluasi kinerja, promosi jabatan, inovasi kerja, dan etos profesional.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola peningkatan efisiensi (提高效率/降低成本/优化流程).
  2. Struktur 把 + masalah + 解决掉 / 处理好 untuk penyelesaian pekerjaan.
  3. Penggunaan 无论...都... dalam menyatakan komitmen profesional.
  4. Adverbia evaluasi (顺利地/有效地/及时地/彻底地) sebelum predikat.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 69** (Mengenal 办理, 办事, 标准, 步)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 69** (Mengenal 错过, 赶紧, 果汁, 过程)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 69** (Mengenal 获奖, 奖, 奖金, 结果)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 69** (Mengenal 举, 流利, 普通话, 顺利)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 69** (Mengenal 抬头, 提出, 效果, 有效)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #11 | **办理** | `bànlǐ` | Kata Kerja | menangani, untuk memproses | to handle, to process |
| 2 | #12 | **办事** | `bànshì` | Kata Kerja | menangani masalah, untuk mengurus hal-hal | to handle matters, to take care of things |
| 3 | #32 | **标准** | `biāozhǔn` | Kata Benda / Kata Sifat | standar; standar, tipikal | standard; standard, typical |
| 4 | #49 | **步** | `bù` | Kata Benda | langkah, kecepatan | step, pace |
| 5 | #109 | **错过** | `cuòguò` | Kata Kerja | ketinggalan, tergelincir | to miss, to let slip |
| 6 | #226 | **赶紧** | `gǎnjǐn` | Kata Keterangan | dengan cepat, segera | quickly, promptly |
| 7 | #281 | **果汁** | `guǒzhī` | Kata Benda | jus buah | fruit juice |
| 8 | #282 | **过程** | `guòchéng` | Kata Benda | proses | process |
| 9 | #317 | **获奖** | `huòjiǎng` | Kata Kerja | menangkan hadiah, terima penghargaan | win a prize, receive an award |
| 10 | #359 | **奖** | `jiǎng` | Kata Benda / Kata Kerja | hadiah, penghargaan; untuk memberi penghargaan, memberi penghargaan, memuji | prize, award, reward; to award, to reward, to praise |
| 11 | #360 | **奖金** | `jiǎngjīn` | Kata Benda | bonus, hadiah uang, penghargaan uang tunai | bonus, prize money, cash award |
| 12 | #382 | **结果** | `jiéguǒ` | Kata Benda / Kata Sambung | hasil, konsekuensi; sebagai akibatnya, akibatnya, pada akhirnya | result, outcome, consequence; as a result, consequently, in the end |
| 13 | #409 | **举** | `jǔ` | Kata Kerja | menaikkan, mengangkat; untuk mengadakan (suatu acara); memberi (contoh); untuk merekomendasikan | to raise, to lift; to hold (an event); to give (an example); to recommend |
| 14 | #484 | **流利** | `liúlì` | Kata Sifat | lancar | fluent, smooth |
| 15 | #563 | **普通话** | `pǔtōnghuà` | Kata Benda | mandarin Cina, Cina standar | Mandarin Chinese, standard Chinese |
| 16 | #697 | **顺利** | `shùnlì` | Kata Sifat | lancar, sukses, berjalan dengan baik | smooth, successful, going well |
| 17 | #716 | **抬头** | `táitóu` | Kata Kerja | mengangkat kepala, untuk melihat ke atas | to raise one’s head, to look up |
| 18 | #727 | **提出** | `tíchū` | Kata Kerja | mengajukan, mengusulkan, mengangkat | to put forward, to propose, to raise |
| 19 | #816 | **效果** | `xiàoguǒ` | Kata Benda | efek, hasil | effect, result |
| 20 | #892 | **有效** | `yǒuxiào` | Kata Kerja | efektif, agar efektif | effective, to be effective |

---

### Bab 70: Profesi, Industri & Layanan Publik (行业分工、职业群体与服务)
- **Fokus & Konteks Akademis**: Mengenal ragam profesi modern, sektor industri, layanan pelanggan, dan peran pekerja dalam masyarakat.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pembentukan nomina profesi dengan sufiks -员, -师, -家, -者, -手.
  2. Pola 从事...工作 / 担任...职务 untuk menjelaskan bidang profesi.
  3. Ungkapan layanan publik (为...服务 / 满足...需求).
  4. Penggunaan kata penggolong hormat 位 untuk tokoh dan profesional.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 70** (Mengenal 厨师, 大巴, 感人, 歌手)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 70** (Mengenal 工人, 顾客, 会员, 记者)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 70** (Mengenal 教练, 教师, 警察, 课程)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 70** (Mengenal 律师, 人生, 人员, 食堂)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 70** (Mengenal 使馆, 演员, 用来, 值得)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #94 | **厨师** | `chúshī` | Kata Benda | koki, masak | chef, cook |
| 2 | #123 | **大巴** | `dàbā` | Kata Benda | bus besar, pelatih | large bus, coach |
| 3 | #230 | **感人** | `gǎnrén` | Kata Sifat | menyentuh, bergerak | touching, moving |
| 4 | #243 | **歌手** | `gēshǒu` | Kata Benda | penyanyi | singer |
| 5 | #256 | **工人** | `gōngrén` | Kata Benda | pekerja | worker |
| 6 | #266 | **顾客** | `gùkè` | Kata Benda | pelanggan | customer |
| 7 | #310 | **会员** | `huìyuán` | Kata Benda | keanggotaan | membership |
| 8 | #333 | **记者** | `jìzhě` | Kata Benda | reporter | reporter |
| 9 | #373 | **教练** | `jiàoliàn` | Kata Benda | pelatih | coach |
| 10 | #374 | **教师** | `jiàoshī` | Kata Benda | guru | teacher |
| 11 | #400 | **警察** | `jǐngchá` | Kata Benda | pOLISI | police |
| 12 | #431 | **课程** | `kèchéng` | Kata Benda | kurikulum | curriculum |
| 13 | #491 | **律师** | `lǜshī` | Kata Benda | pengacara | lawyer, attorney |
| 14 | #610 | **人生** | `rénshēng` | Kata Benda | kehidupan | life |
| 15 | #612 | **人员** | `rényuán` | Kata Benda | personel, staf | personnel, staff |
| 16 | #662 | **食堂** | `shítáng` | Kata Benda | kantin, ruang makan | cafeteria, dining hall |
| 17 | #667 | **使馆** | `shǐguǎn` | Kata Benda | kedutaan | embassy |
| 18 | #854 | **演员** | `yǎnyuán` | Kata Benda | aktor, pemain | actor, performer |
| 19 | #879 | **用来** | `yònglái` | Kata Kerja | digunakan, untuk berfungsi sebagai | to be used for, to serve as |
| 20 | #947 | **值得** | `zhídé` | Kata Kerja | menjadi layak, untuk layak | to be worth, to deserve |

---

### Bab 71: Belanja, Harga & Transaksi Konsumen (消费购物、价格折扣与交易)
- **Fokus & Konteks Akademis**: Membahas negosiasi harga, diskon, metode pembayaran, struk, pengiriman, dan perilaku belanja konsumen.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola transaksi dan potongan harga (打折/优惠/免费/退换).
  2. Struktur 花 + jumlah uang + 买... dan 值 + harga untuk nilai barang.
  3. Kalimat perbandingan harga dan kualitas (物美价廉 / 性价比高).
  4. Kata penggolong komoditas dan kemasan (件/套/盒/袋/箱/份).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 71** (Mengenal 打折, 低价, 费, 费用)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 71** (Mengenal 付, 赶快, 高价, 购买)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 71** (Mengenal 购物, 货, 价格, 结账)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 71** (Mengenal 快递, 零钱, 免费, 商品)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 71** (Mengenal 少量, 收费, 现金, 重视)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #121 | **打折** | `dǎzhé` | Kata Kerja | memberikan diskon | to give a discount |
| 2 | #150 | **低价** | `dījià` | Kata Benda | harga rendah | low price |
| 3 | #199 | **费** | `fèi` | Kata Benda / Kata Kerja | biaya, pengeluaran; untuk dibelanjakan | fee, expense; to spend |
| 4 | #200 | **费用** | `fèiyong` | Kata Benda | biaya | cost, expense |
| 5 | #209 | **付** | `fù` | Kata Kerja | membayar | to pay |
| 6 | #228 | **赶快** | `gǎnkuài` | Kata Keterangan | dengan cepat, sekaligus | quickly, at once |
| 7 | #236 | **高价** | `gāojià` | Kata Benda | harga tinggi | high price |
| 8 | #261 | **购买** | `gòumǎi` | Kata Kerja | membeli | to purchase |
| 9 | #262 | **购物** | `gòuwù` | Kata Kerja | berbelanja | to shop |
| 10 | #315 | **货** | `huò` | Kata Benda | barang, komoditas, uang | goods, commodity, money |
| 11 | #346 | **价格** | `jiàgé` | Kata Benda | harga | price |
| 12 | #385 | **结账** | `jiézhàng` | Kata Kerja | membayar tagihan, untuk melunasi rekening, untuk check out | to pay the bill, to settle an account, to check out |
| 13 | #443 | **快递** | `kuàidì` | Kata Benda | pengiriman ekspres | express delivery |
| 14 | #478 | **零钱** | `língqián` | Kata Benda | kembalian, uang pecahan kecil | change, small denominations of money |
| 15 | #508 | **免费** | `miǎnfèi` | Kata Kerja | gratis, menjadi bebas | free of charge, to be free |
| 16 | #630 | **商品** | `shāngpǐn` | Kata Benda | produk, komoditas | product, commodity |
| 17 | #636 | **少量** | `shǎoliàng` | Kata Sifat | jumlah kecil, sedikit | small amount, a little |
| 18 | #677 | **收费** | `shōufèi` | Kata Kerja | mengenakan biaya, untuk menagih pembayaran | to charge a fee, to collect payment |
| 19 | #797 | **现金** | `xiànjīn` | Kata Benda | uang tunai | cash |
| 20 | #962 | **重视** | `zhòngshì` | Kata Kerja | memperhatikan, untuk menghargai | to pay attention to, to value |

---

### Bab 72: Keuangan Pribadi, Bank & Anggaran (理财储蓄、银行金融与预算)
- **Fokus & Konteks Akademis**: Membahas perbankan, tabungan, pinjaman, mata uang, anggaran rumah tangga, dan perencanaan keuangan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Verba transaksi perbankan (存钱/取钱/转账/办卡/贷款).
  2. Pola 省下... / 浪费... untuk kebiasaan pengelolaan anggaran.
  3. Penggunaan 把 pada pemindahan dana dan penyimpanan aset.
  4. Struktur perbandingan tingkat bunga dan biaya layanan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 72** (Mengenal 各地, 故意, 换乘, 获取)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 72** (Mengenal 加快, 价钱, 进入, 进行)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 72** (Mengenal 精彩, 举例, 浪费, 浪漫)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 72** (Mengenal 零花钱, 取得, 散步, 扫码)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 72** (Mengenal 生命, 学费, 有趣, 准确)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #245 | **各地** | `gèdì` | Kata Benda | berbagai tempat | various places |
| 2 | #267 | **故意** | `gùyì` | Kata Keterangan | sengaja, dengan sengaja | deliberately, on purpose |
| 3 | #306 | **换乘** | `huànchéng` | Kata Kerja | mentransfer, mengubah | transfer, change |
| 4 | #318 | **获取** | `huòqǔ` | Kata Kerja | dapatkan | gain, obtain |
| 5 | #336 | **加快** | `jiākuài` | Kata Kerja | mempercepat | speed up, accelerate |
| 6 | #347 | **价钱** | `jiàqián` | Kata Benda | harga | price |
| 7 | #392 | **进入** | `jìnrù` | Kata Kerja | masuk, untuk mengakses, untuk diterima | to enter, to access, to be admitted to |
| 8 | #393 | **进行** | `jìnxíng` | Kata Kerja | melaksanakan, untuk melakukan, untuk melanjutkan | to carry out, to conduct, to proceed with, to undertake |
| 9 | #395 | **精彩** | `jīngcǎi` | Kata Sifat | brilian, indah, luar biasa, mengasyikkan | brilliant, splendid, wonderful, exciting |
| 10 | #411 | **举例** | `jǔlì` | Kata Kerja | memberi contoh, mengilustrasikan dengan contoh | to give an example, to illustrate with an example |
| 11 | #453 | **浪费** | `làngfèi` | Kata Kerja | menyia-nyiakan | to waste, to squander |
| 12 | #454 | **浪漫** | `làngmàn` | Kata Sifat | romantis | romantic |
| 13 | #477 | **零花钱** | `línghuāqián` | Kata Benda | uang saku, uang belanja | pocket money, spending money |
| 14 | #596 | **取得** | `qǔdé` | Kata Kerja | mendapatkan, untuk mendapatkan | to obtain, to gain |
| 15 | #626 | **散步** | `sànbù` | Kata Kerja | berjalan-jalan | to take a walk, to stroll |
| 16 | #627 | **扫码** | `sǎomǎ` | Kata Kerja | memindai kode | to scan a code |
| 17 | #648 | **生命** | `shēngmìng` | Kata Benda | kehidupan | life |
| 18 | #837 | **学费** | `xuéfèi` | Kata Benda | biaya sekolah | tuition fee |
| 19 | #891 | **有趣** | `yǒuqù` | Kata Sifat | menarik, menyenangkan | interesting, enjoyable, fun |
| 20 | #976 | **准确** | `zhǔnquè` | Kata Sifat | akurat, tepat | accurate, precise |

---

### Bab 73: Perusahaan, Pasar & Pemasaran (企业运营、市场竞争与营销)
- **Fokus & Konteks Akademis**: Membahas pendirian usaha, strategi pasar, persaingan bisnis, kerja sama dagang, dan promosi merek.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Istilah operasional korporasi (成立/经营/扩大/竞争/合作).
  2. Pola 随着...的发展 untuk tren pasar dan perubahan permintaan.
  3. Struktur 既要...又要... dalam strategi bisnis seimbang.
  4. Penggunaan kata depan 面向 / 针对 untuk target pemasaran.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 73** (Mengenal 饼干, 操场, 低于, 点头)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 73** (Mengenal 多样, 放弃, 广告, 获得)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 73** (Mengenal 竞争, 生意, 市场, 酸奶)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 73** (Mengenal 提供, 推, 吸引, 小伙子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 73** (Mengenal 亚洲, 有着, 赚, 最终)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #38 | **饼干** | `bǐnggān` | Kata Benda | biskuit, kerupuk | biscuit, cracker |
| 2 | #65 | **操场** | `cāochǎng` | Kata Benda | tempat bermain | playground |
| 3 | #152 | **低于** | `dīyú` | Kata Kerja | menjadi lebih rendah dari | to be lower than |
| 4 | #158 | **点头** | `diǎntóu` | Kata Kerja | mengangguk | to nod |
| 5 | #182 | **多样** | `duōyàng` | Kata Sifat | beragam, bervariasi | diverse, varied |
| 6 | #197 | **放弃** | `fàngqì` | Kata Kerja | menyerah | to give up |
| 7 | #276 | **广告** | `guǎnggào` | Kata Benda | iklan | advertisement |
| 8 | #316 | **获得** | `huòdé` | Kata Kerja | mendapatkan | get |
| 9 | #405 | **竞争** | `jìngzhēng` | Kata Kerja | bersaing | compete |
| 10 | #649 | **生意** | `shēngyi` | Kata Benda | bisnis, perdagangan | business, trade |
| 11 | #669 | **市场** | `shìchǎng` | Kata Benda | pasar | market, marketplace |
| 12 | #707 | **酸奶** | `suānnǎi` | Kata Benda | yogurt | yogurt |
| 13 | #729 | **提供** | `tígōng` | Kata Kerja | menyediakan, memasok, menawarkan | to provide, to supply, to offer |
| 14 | #755 | **推** | `tuī` | Kata Kerja | mendorong | to push, to shove |
| 15 | #790 | **吸引** | `xīyǐn` | Kata Kerja | menarik | to attract |
| 16 | #813 | **小伙子** | `xiǎohuǒzi` | Kata Benda | anak muda, Nak | young man, lad |
| 17 | #842 | **亚洲** | `Yàzhōu` | Kata Benda | asia | Asia |
| 18 | #894 | **有着** | `yǒuzhe` | Kata Kerja | memiliki, untuk memiliki | to have, to possess |
| 19 | #973 | **赚** | `zhuàn` | Kata Kerja | mendapatkan, untuk mendapatkan keuntungan | to earn, to make a profit |
| 20 | #988 | **最终** | `zuìzhōng` | Kata Benda | terakhir | final, ultimate |

---

### Bab 74: Kualitas Produk, Merek & Produksi (产品质量、品牌口碑与生产)
- **Fokus & Konteks Akademis**: Membahas manufaktur, bahan baku, kontrol mutu, desain produk, merek dagang, dan jaminan kualitas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Struktur 由...制成 / 用...做的 untuk menjelaskan bahan baku produk.
  2. Kata sifat komparatif fisik (轻/重/厚/薄/软/硬/结实) dalam spesifikasi.
  3. Pola jaminan mutu (保证质量 / 严格检查 / 符合标准).
  4. Penggunaan 不仅...而且... untuk keunggulan desain dan daya tahan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 74** (Mengenal 保证, 背包, 材料, 产生)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 74** (Mengenal 各种, 红包, 厚, 假)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 74** (Mengenal 量, 难受, 牌, 牌子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 74** (Mengenal 皮鞋, 汽水, 轻, 轻松)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 74** (Mengenal 缺点, 商量, 塑料, 质量)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #15 | **保证** | `bǎozhèng` | Kata Kerja / Kata Benda | menjamin, untuk memastikan; jaminan, kepastian | to guarantee, to ensure; guarantee, assurance |
| 2 | #21 | **背包** | `bēibāo` | Kata Benda | ransel | backpack |
| 3 | #61 | **材料** | `cáiliào` | Kata Benda | materi, data | material, data |
| 4 | #71 | **产生** | `chǎnshēng` | Kata Kerja | menghasilkan, untuk menghasilkan, untuk muncul | to produce, to generate, to arise |
| 5 | #248 | **各种** | `gèzhǒng` | Kata Ganti | macam-macam | various kinds, all kinds |
| 6 | #295 | **红包** | `hóngbāo` | Kata Benda | amplop merah, paket merah | red envelope, red packet |
| 7 | #296 | **厚** | `hòu` | Kata Sifat | tebal | thick |
| 8 | #345 | **假** | `jiǎ` | Kata Sifat | salah, palsu | false, fake |
| 9 | #472 | **量** | `liáng` | Kata Kerja | mengukur, untuk menimbang | to measure, to weigh |
| 10 | #525 | **难受** | `nánshòu` | Kata Sifat | tidak nyaman, menyakitkan, sulit ditanggung | uncomfortable, painful, hard to bear |
| 11 | #544 | **牌** | `pái` | Kata Benda | kartu, merek, plakat, tanda tangan | card, brand, plaque, sign |
| 12 | #547 | **牌子** | `páizi` | Kata Benda | merek, tanda, label | brand, sign, label |
| 13 | #553 | **皮鞋** | `píxié` | Kata Benda | sepatu kulit | leather shoes |
| 14 | #572 | **汽水** | `qìshuǐ` | Kata Benda | soda, minuman ringan | soda, soft drink |
| 15 | #586 | **轻** | `qīng` | Kata Sifat | ringan, tidak berat, lembut, mudah | light, not heavy, gentle, easy |
| 16 | #588 | **轻松** | `qīngsōng` | Kata Sifat | santai, ringan, mudah | relaxed, light, easy |
| 17 | #604 | **缺点** | `quēdiǎn` | Kata Benda | kekurangan, cacat | shortcoming, defect |
| 18 | #629 | **商量** | `shāngliang` | Kata Kerja | berdiskusi, berkonsultasi | to discuss, to consult |
| 19 | #705 | **塑料** | `sùliào` | Kata Benda | plastik | plastic |
| 20 | #955 | **质量** | `zhìliàng` | Kata Benda | kualitas | quality |

---

### Bab 75: Investasi, Pendapatan & Pembangunan Ekonomi (经济贸易、收入增长与发展)
- **Fokus & Konteks Akademis**: Membahas ekonomi makro, pertumbuhan pendapatan, investasi, sumber daya, dan kesejahteraan masyarakat.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Verba arah perubahan angka (增长/上升/下降/减少/翻倍).
  2. Pola 越来越... dan 日益... untuk tren pertumbuhan ekonomi.
  3. Struktur 占...的百分之... untuk persentase dan pangsa ekonomi.
  4. Kalimat kompleks sebab-akibat dengan 因此 / 从而 / 使得.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 75** (Mengenal 掉, 丰富, 赶上, 国际)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 75** (Mengenal 加入, 减, 减轻, 减少)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 75** (Mengenal 降, 降低, 经济, 零下)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 75** (Mengenal 内, 全球, 少见, 收入)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 75** (Mengenal 下降, 增加, 增长, 至少)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #161 | **掉** | `diào` | Kata Kerja | jatuh, terjatuh, turun | to fall, to drop |
| 2 | #204 | **丰富** | `fēngfù` | Kata Sifat | kaya, berlimpah | rich, abundant |
| 3 | #231 | **赶上** | `gǎnshàng` | Kata Kerja | mengejar ketinggalan, untuk mengikuti | to catch up, to keep up with |
| 4 | #280 | **国际** | `guójì` | Kata Sifat / Kata Benda | internasional; dunia | international; world |
| 5 | #338 | **加入** | `jiārù` | Kata Kerja | menambah, mencampur, bergabung, menjadi anggota | add, mix, join, become a member |
| 6 | #349 | **减** | `jiǎn` | Kata Kerja | mengurangi | to reduce, to decrease, to subtract, to lessen |
| 7 | #350 | **减轻** | `jiǎnqīng` | Kata Kerja | meringankan, mengurangi (beban, berat, tekanan) | to lighten, to ease, to alleviate, to reduce (burden, weight, pressure) |
| 8 | #351 | **减少** | `jiǎnshǎo` | Kata Kerja | mengurangi, menebang | to reduce, to decrease, to cut down, to diminish |
| 9 | #362 | **降** | `jiàng` | Kata Kerja | jatuh, turun | to fall, to drop, to descend, to lower |
| 10 | #363 | **降低** | `jiàngdī` | Kata Kerja | mengurangi, untuk menurunkan | to reduce, to lower, to bring down |
| 11 | #396 | **经济** | `jīngjì` | Kata Benda / Kata Sifat | ekonomi; ekonomis, terjangkau | economy, economics; economical, affordable |
| 12 | #476 | **零下** | `líng xià` | Kosakata | di bawah nol | below zero |
| 13 | #528 | **内** | `nèi` | Kata Benda | di dalam | inside, within |
| 14 | #601 | **全球** | `quánqiú` | Kata Benda | seluruh dunia, global | the whole world, global |
| 15 | #635 | **少见** | `shǎojiàn` | Kata Sifat | jarang, jarang terlihat | rare, seldom seen |
| 16 | #678 | **收入** | `shōurù` | Kata Kerja / Kata Benda | menerima, untuk menerima; pendapatan | to receive, to take in; income, revenue |
| 17 | #793 | **下降** | `xiàjiàng` | Kata Kerja | menurun, turun | to decline, to drop, to go down |
| 18 | #921 | **增加** | `zēngjiā` | Kata Kerja | menambah, menaikkan | to increase, to add, to raise |
| 19 | #922 | **增长** | `zēngzhǎng` | Kata Kerja | meningkat, untuk tumbuh, untuk bangkit | to increase, to grow, to rise |
| 20 | #956 | **至少** | `zhìshǎo` | Kata Keterangan | setidaknya | at least |

---

### Bab 76: Internet, Aplikasi & Komunikasi Digital (网络应用、数字通信与信息)
- **Fokus & Konteks Akademis**: Membahas dunia daring, situs web, media sosial, unggah-unduh, keamanan akun, dan pertukaran informasi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan navigasi digital (上网搜索/点击链接/输入密码/下载资料).
  2. Pola 通过网络... / 在平台上... untuk aktivitas daring.
  3. Penggunaan pelengkap hasil pada aksi digital (保存好/发出去/传上去).
  4. Kalimat peringatan keamanan digital dengan 千万不要 / 务必.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 76** (Mengenal 点名, 短信, 互联网, 接着)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 76** (Mengenal 连, 密码, 视频, 数字)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 76** (Mengenal 随着, 网购, 网友, 网址)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 76** (Mengenal 无, 线上, 线下, 消息)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 76** (Mengenal 信号, 信息, 专门, 资料)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #157 | **点名** | `diǎnmíng` | Kata Kerja | memanggil daftar, menyebutkan namanya | to call the roll, to mention by name |
| 2 | #172 | **短信** | `duǎnxìn` | Kata Benda | pesan teks | text message |
| 3 | #299 | **互联网** | `hùliánwǎng` | Kata Benda | internet | Internet |
| 4 | #381 | **接着** | `jiēzhe` | Kata Kerja / Kata Keterangan | melanjutkan, mengikuti, menangkap; lalu, selanjutnya | to continue, to follow, to catch; then, next, subsequently |
| 5 | #469 | **连** | `lián` | Kata Depan / (verb / adverb) | digunakan untuk memperkenalkan objek suatu kata kerja, menghubungkan; (bahkan, termasuk); (untuk menghubungkan, untuk menghubungkan) | used to introduce the object of a verb, linking; (even, including); (to connect, to link) |
| 6 | #507 | **密码** | `mìmǎ` | Kata Benda | kata sandi, kode PIN | password, PIN code |
| 7 | #673 | **视频** | `shìpín` | Kata Benda | video, klip video | video, video clip |
| 8 | #694 | **数字** | `shùzì` | Kata Benda | angka | digit, figure, number |
| 9 | #710 | **随着** | `suízhe` | Kata Depan | bersama dengan, berikut | along with, following |
| 10 | #765 | **网购** | `wǎnggòu` | Kata Kerja | berbelanja online | to shop online |
| 11 | #768 | **网友** | `wǎngyǒu` | Kata Benda | warganet, pengguna internet | netizen, internet user |
| 12 | #769 | **网址** | `wǎngzhǐ` | Kata Benda | uRL situs web, alamat web | website URL, web address |
| 13 | #781 | **无** | `wú` | Kata Kerja | kekurangan, tidak memiliki | to lack, to not have |
| 14 | #799 | **线上** | `xiànshàng` | Kata Benda | daring, di internet | online, on the internet |
| 15 | #800 | **线下** | `xiànxià` | Kata Benda | luring | offline |
| 16 | #811 | **消息** | `xiāoxi` | Kata Benda | berita, pesan, informasi | news, message, information |
| 17 | #822 | **信号** | `xìnhào` | Kata Benda | sinyal | signal |
| 18 | #823 | **信息** | `xìnxī` | Kata Benda | informasi, pesan | information, message |
| 19 | #968 | **专门** | `zhuānmén` | Kata Keterangan / Kata Sifat | secara khusus; spesial | specially, specifically; special |
| 20 | #978 | **资料** | `zīliào` | Kata Benda | bahan, data, informasi | materials, data, information |

---

### Bab 77: Perangkat Pintar, Komputer & Data (智能设备、电脑软件与数据)
- **Fokus & Konteks Akademis**: Membahas perangkat keras, perangkat lunak, layar, baterai, penyimpanan data, dan pemecahan gangguan teknis.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Instruksi teknis berurutan menggunakan 先...然后...最后....
  2. Pola kalimat 把 untuk pengoperasian perangkat (把软件更新一下).
  3. Ekspresi gangguan teknis (死机了/没电了/打不开/连不上).
  4. Kata kerja hasil dan potensi pada pengoperasian sistem.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 77** (Mengenal 厕所, 超过, 乘坐, 重新)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 77** (Mengenal 打扰, 地址, 动作, 鼓励)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 77** (Mengenal 活泼, 开玩笑, 例如, 例子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 77** (Mengenal 馒头, 讨厌, 童年, 一切)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 77** (Mengenal 月饼, 暂停, 证件, 装)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #66 | **厕所** | `cèsuǒ` | Kata Benda | toilet, kamar kecil | toilet, restroom |
| 2 | #74 | **超过** | `chāoguò` | Kata Kerja | melampaui | to exceed, to surpass |
| 3 | #83 | **乘坐** | `chéngzuò` | Kata Kerja | naik, untuk mengambil transportasi | to ride, to take transportation |
| 4 | #87 | **重新** | `chóngxīn` | Kata Keterangan | lagi | again, anew |
| 5 | #118 | **打扰** | `dǎrǎo` | Kata Kerja | mengganggu | to disturb, to bother |
| 6 | #156 | **地址** | `dìzhǐ` | Kata Benda | alamat | address |
| 7 | #167 | **动作** | `dòngzuò` | Kata Benda | gerakan, tindakan | movement, action |
| 8 | #265 | **鼓励** | `gǔlì` | Kata Kerja | mendorong | to encourage |
| 9 | #313 | **活泼** | `huópō` | Kata Sifat | hidup | lively |
| 10 | #419 | **开玩笑** | `kāi wánxiào` | Kosakata | bercanda, bergurau | to joke, to make fun of |
| 11 | #466 | **例如** | `lìrú` | Kata Kerja | misalnya seperti | for example, such as |
| 12 | #467 | **例子** | `lìzi` | Kata Benda | misalnya | example, instance |
| 13 | #495 | **馒头** | `mántou` | Kata Benda | roti kukus, mantou | steamed bun, mantou |
| 14 | #724 | **讨厌** | `tǎoyàn` | Kata Sifat / Kata Kerja | menjijikkan, menjengkelkan; tidak suka, membenci | disgusting, annoying; to dislike, to loathe |
| 15 | #746 | **童年** | `tóngnián` | Kata Benda | masa kecil | childhood |
| 16 | #865 | **一切** | `yíqiè` | Kata Ganti | semuanya | everything |
| 17 | #908 | **月饼** | `yuèbing` | Kata Benda | kue bulan | mooncake |
| 18 | #917 | **暂停** | `zàntíng` | Kata Kerja | menangguhkan, untuk menjeda | to suspend, to pause |
| 19 | #934 | **证件** | `zhèngjiàn` | Kata Benda | kartu ID, kredensial, kertas identifikasi | ID card, credentials, identification papers |
| 20 | #974 | **装** | `zhuāng` | Kata Kerja | memuat, mengemas, berpura-pura, memasang | to load, to pack, to pretend, to install |

---

### Bab 78: Media Massa, Berita & Iklan (新闻传媒、广播出版与广告)
- **Fokus & Konteks Akademis**: Membahas jurnalisme, siaran televisi, surat kabar, wawancara media, iklan, dan penyebaran opini publik.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Verba peliputan media (采访/报道/播出/发布/宣传).
  2. Pola 据报道 / 据说 untuk mengutip sumber berita.
  3. Struktur 受到...的关注 / 引起...的讨论 dalam berita aktual.
  4. Penggunaan 被 pada liputan media (被媒体广泛报道).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 78** (Mengenal 本科, 播放, 不满, 出行)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 78** (Mengenal 道, 道歉, 读者, 发出)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 78** (Mengenal 观众, 广播, 流行, 目的地)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 78** (Mengenal 难道, 男士, 热闹, 听众)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 78** (Mengenal 闻, 杂志, 指出, 纸巾)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #24 | **本科** | `běnkē` | Kata Benda | program sarjana | undergraduate program |
| 2 | #41 | **播放** | `bōfàng` | Kata Kerja | menyiarkan, untuk memutar | to broadcast, to play |
| 3 | #56 | **不满** | `bùmǎn` | Kata Sifat | tidak puas, tidak senang | dissatisfied, displeased |
| 4 | #91 | **出行** | `chūxíng` | Kata Kerja | bepergian, untuk pergi keluar | to travel, to go out |
| 5 | #140 | **道** | `dào` | Kata Benda / Satuan | jalan, cara, metode; kata bantu bilangan untuk benda panjang | path, way, method; measure word for long objects |
| 6 | #144 | **道歉** | `dàoqiàn` | Kata Kerja | meminta maaf | to apologize |
| 7 | #168 | **读者** | `dúzhě` | Kata Benda | pembaca | reader |
| 8 | #185 | **发出** | `fāchū` | Kata Kerja | mengirim, untuk mengeluarkan | to send out, to issue |
| 9 | #271 | **观众** | `guānzhòng` | Kata Benda | hadirin | audience |
| 10 | #275 | **广播** | `guǎngbō` | Kata Kerja / Kata Benda | siaran, udara; siaran radio | broadcast, air; radio broadcast, boradcasting |
| 11 | #486 | **流行** | `liúxíng` | Kata Kerja | menjadi populer, menjadi mode, menyebar | to be popular, to be in fashion, to spread |
| 12 | #519 | **目的地** | `mùdìdì` | Kata Benda | tujuan | destination |
| 13 | #523 | **难道** | `nándào` | Kata Keterangan | mungkinkah itu…? | could it be that…? |
| 14 | #524 | **男士** | `nánshì` | Kata Benda | kawan, tuan-tuan | man, gentleman |
| 15 | #609 | **热闹** | `rènao` | Kata Sifat / Kata Kerja / Kata Benda | hidup, ramai; untuk menghidupkan; suasana hidup | lively, bustling; to liven up; lively atmosphere |
| 16 | #738 | **听众** | `tīngzhòng` | Kata Benda | penonton, pendengar | audience, listeners |
| 17 | #776 | **闻** | `wén` | Kata Kerja | mencium, untuk mengendus | to smell, to sniff |
| 18 | #913 | **杂志** | `zázhì` | Kata Benda | majalah | magazine |
| 19 | #952 | **指出** | `zhǐchū` | Kata Kerja | menunjukkan, untuk menunjukkan | to point out, to indicate |
| 20 | #954 | **纸巾** | `zhǐjīn` | Kata Benda | kertas tisu, serbet | tissue paper, napkin |

---

### Bab 79: Sains, Eksperimen & Inovasi Teknologi (科学探索、实验发现与创新)
- **Fokus & Konteks Akademis**: Membahas ilmu pengetahuan alam, penemuan, eksperimen, teknologi mutakhir, ruang angkasa, dan inovasi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola deskripsi fenomena ilmiah (通过实验证明 / 这一发现表明).
  2. Kata kerja inovasi (发明/发现/创造/研发) dan perbedaan semantiknya.
  3. Struktur 不仅改变了...而且推动了... dalam wacana iptek.
  4. Penggunaan kata benda abstrak ilmiah sebagai subjek kalimat.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 79** (Mengenal 棒, 吃惊, 地球, 反对)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 79** (Mengenal 挂, 基本上, 基础, 技术)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 79** (Mengenal 考生, 科技, 科学, 厉害)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 79** (Mengenal 数量, 说法, 推出, 无聊)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 79** (Mengenal 现有, 详细, 阳光, 以内)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #13 | **棒** | `bàng` | Kata Sifat / Kata Benda | bagus, luar biasa; (tongkat, tongkat) | great, excellent; (stick, club) |
| 2 | #84 | **吃惊** | `chījīng` | Kata Kerja | terkejut | to be startled, to be shocked |
| 3 | #155 | **地球** | `dìqiú` | Kata Benda | bumi | earth |
| 4 | #192 | **反对** | `fǎnduì` | Kata Kerja | menentang | to oppose, to be against |
| 5 | #268 | **挂** | `guà` | Kata Kerja | menggantung, untuk menangguhkan | to hang, to suspend |
| 6 | #320 | **基本上** | `jīběnshàng` | Kata Keterangan | pada dasarnya | basically |
| 7 | #321 | **基础** | `jīchǔ` | Kata Benda | dasar-dasar | Basics |
| 8 | #331 | **技术** | `jìshù` | Kata Benda | teknologi | technology |
| 9 | #423 | **考生** | `kǎoshēng` | Kata Benda | peserta ujian | examinee |
| 10 | #425 | **科技** | `kējì` | Kata Benda | ilmu pengetahuan dan teknologi | science and technology |
| 11 | #426 | **科学** | `kēxué` | Kata Benda / Kata Sifat | sains; ilmiah | science; scientific |
| 12 | #464 | **厉害** | `lìhai` | Kata Sifat | parah, ganas, mengesankan, luar biasa | severe, fierce, impressive, excellent |
| 13 | #692 | **数量** | `shùliàng` | Kata Benda | kuantitas, jumlah | quantity, amount |
| 14 | #699 | **说法** | `shuōfǎ` | Kata Benda | cara mengatakan sesuatu, versi, pernyataan | way of saying something, version, statement |
| 15 | #757 | **推出** | `tuīchū` | Kata Kerja | meluncurkan, untuk mendorong, untuk memperkenalkan | to launch, to push out, to introduce |
| 16 | #783 | **无聊** | `wúliáo` | Kata Sifat | membosankan | boring, dull |
| 17 | #801 | **现有** | `xiànyǒu` | Kata Kerja / Kata Sifat | sudah ada, tersedia saat ini; untuk dimiliki saat ini | existing, currently available; to have currently |
| 18 | #807 | **详细** | `xiángxì` | Kata Sifat | rinci, menyeluruh | detailed, thorough |
| 19 | #855 | **阳光** | `yángguāng` | Kata Benda | sinar matahari | sunlight, sunshine |
| 20 | #867 | **以内** | `yǐnèi` | Kata Benda | di dalam | within |

---

### Bab 80: Energi, Mesin & Infrastruktur Modern (能源动力、机械工程与设施)
- **Fokus & Konteks Akademis**: Membahas listrik, energi terbarukan, mesin, konstruksi, jembatan, komunikasi fisik, dan fasilitas publik.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Struktur fungsi dan kegunaan (用来... / 起到...的作用).
  2. Kalimat pasif dengan 被 / 由 untuk proses rekayasa dan perawatan.
  3. Ungkapan keselamatan kerja dan pencegahan bahaya (防止/避免/注意安全).
  4. Kolokasi kata kerja teknis (运行/维修/建设/安装/关闭).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 80** (Mengenal 厂, 底下, 高于, 工厂)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 80** (Mengenal 功课, 积累, 加油, 加油站)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 80** (Mengenal 叫作, 空气, 力气, 能否)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 80** (Mengenal 气, 桥, 受不了, 污染)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 80** (Mengenal 修, 修理, 愉快, 之间)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #72 | **厂** | `chǎng` | Kata Benda | pabrik | factory, plant |
| 2 | #154 | **底下** | `dǐxia` | Kata Benda | di bawah | below, underneath |
| 3 | #240 | **高于** | `gāoyú` | Kata Kerja | lebih tinggi dari, di atas | higher than, above |
| 4 | #250 | **工厂** | `gōngchǎng` | Kata Benda | pabrik | factory |
| 5 | #253 | **功课** | `gōngkè` | Kata Benda | tugas sekolah, pekerjaan rumah | schoolwork, homework |
| 6 | #324 | **积累** | `jīlěi` | Kata Kerja | mengumpulkan, untuk membangun, untuk mengumpulkan | to accumulate, to build up, to amass |
| 7 | #342 | **加油** | `jiāyóu` | Kata Kerja | minyak, mengisi bahan bakar, melakukan upaya sekuat tenaga | oil, refuel,  make an all-out effort |
| 8 | #343 | **加油站** | `jiāyóuzhàn` | Kata Benda | pompa bensin | gas station |
| 9 | #378 | **叫作** | `jiàozuò` | Kata Kerja | dipanggil, dikenal sebagai | be called, be known as |
| 10 | #437 | **空气** | `kōngqì` | Kata Benda | atmosfer, udara | atmosphere, air |
| 11 | #465 | **力气** | `lìqi` | Kata Benda | kekuatan, kekuatan fisik | strength, physical power |
| 12 | #531 | **能否** | `néng fǒu` | Kosakata | apakah, bisa atau tidak bisa | whether or not, can or cannot |
| 13 | #570 | **气** | `qì` | Kata Benda / Kata Kerja | udara, gas, nafas; untuk marah, untuk membuat marah | air, gas, breath; to anger, to make angry |
| 14 | #581 | **桥** | `qiáo` | Kata Benda | menjembatani | bridge |
| 15 | #684 | **受不了** | `shòubuliǎo` | Kata Kerja | tidak mampu menanggung, tidak mampu berdiri | to be unable to bear, to be unable to stand |
| 16 | #780 | **污染** | `wūrǎn` | Kata Kerja | terkontaminasi | contaminated |
| 17 | #834 | **修** | `xiū` | Kata Kerja | memperbaiki, untuk memperbaiki | to repair, to fix |
| 18 | #835 | **修理** | `xiūlǐ` | Kata Kerja | memperbaiki, untuk memperbaiki | to repair, to fix |
| 19 | #895 | **愉快** | `yúkuài` | Kata Sifat | menyenangkan, ceria | pleasant, cheerful |
| 20 | #942 | **之间** | `zhījiān` | Kata Benda | antara, di antara | between, among |

---

### Bab 81: Bandara, Keamanan & Penerbangan (航空出行、安检登机与旅途)
- **Fokus & Konteks Akademis**: Membahas pemeriksaan keamanan, paspor, visa, bagasi, jadwal penerbangan, transit, dan perjalanan jarak jauh.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan prosedur bandara (办理登机手续/通过安检/托运行李).
  2. Pola penyebab penundaan (由于天气原因，航班延误了).
  3. Kata depan 提前 + durasi + V untuk ketepatan waktu perjalanan.
  4. Penggunaan 顺便 / 趁着 dalam merencanakan agenda perjalanan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 81** (Mengenal 安检, 乘, 乘客, 出差)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 81** (Mengenal 到来, 登机, 订, 航班)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 81** (Mengenal 及时, 降价, 降落, 旅客)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 81** (Mengenal 落, 签证, 取, 取消)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 81** (Mengenal 入住, 推迟, 转机, 座位)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #4 | **安检** | `ānjiǎn` | Kata Kerja | pemeriksaan keamanan, untuk melakukan pemeriksaan keamanan | security check, to conduct security check |
| 2 | #78 | **乘** | `chéng` | Kata Kerja | mengendarai, mengambil, melipatgandakan | to ride, to take, to multiply |
| 3 | #80 | **乘客** | `chéngkè` | Kata Benda | penumpang | passenger |
| 4 | #88 | **出差** | `chūchāi` | Kata Kerja | melakukan perjalanan bisnis | to go on a business trip |
| 5 | #142 | **到来** | `dàolái` | Kata Kerja | tiba | to arrive |
| 6 | #146 | **登机** | `dēngjī` | Kata Kerja | naik pesawat | to board a plane |
| 7 | #163 | **订** | `dìng` | Kata Kerja | memesan | to order, to book |
| 8 | #289 | **航班** | `hángbān` | Kata Benda | penerbangan | flight |
| 9 | #325 | **及时** | `jíshí` | Kata Sifat / Kata Keterangan | tepat waktu, cepat; tanpa penundaan, segera, pada waktu yang tepat | timely, prompt, in time; without delay, promptly, in a timely manner |
| 10 | #364 | **降价** | `jiàngjià` | Kata Kerja | turun, mendarat | to descend, to land, to touch down |
| 11 | #365 | **降落** | `jiàngluò` | Kata Kerja | turun, mendarat | to descend, to land, to touch down |
| 12 | #489 | **旅客** | `lǚkè` | Kata Benda | pelancong, penumpang | traveler, passenger |
| 13 | #493 | **落** | `luò` | Kata Kerja | jatuh, terjatuh, mendarat | to fall, to drop, to land |
| 14 | #576 | **签证** | `qiānzhèng` | Kata Kerja / Kata Benda | visa; untuk mengeluarkan visa | visa; to issue a visa |
| 15 | #595 | **取** | `qǔ` | Kata Kerja | mengambil, mendapatkan, memperoleh | to take, to get, to obtain |
| 16 | #597 | **取消** | `qǔxiāo` | Kata Kerja | membatalkan, untuk membatalkan | to cancel, to call off |
| 17 | #625 | **入住** | `rùzhù` | Kata Kerja | check-in, untuk pindah | to check in, to move in |
| 18 | #756 | **推迟** | `tuīchí` | Kata Kerja | menunda, untuk menunda | to postpone, to delay |
| 19 | #972 | **转机** | `zhuǎnjī` | Kata Kerja | mentransfer (penerbangan), untuk berganti pesawat | to transfer (flight), to change planes |
| 20 | #997 | **座位** | `zuòwèi` | Kata Benda | kursi | seat |

---

### Bab 82: Lalu Lintas, Kendaraan & Keselamatan Jalan (道路交通、车辆驾驶与安全)
- **Fokus & Konteks Akademis**: Membahas berkendara, kemacetan, rambu lalu lintas, transportasi umum, parkir, dan keselamatan di jalan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola larangan dan kepatuhan lalu lintas (禁止.../遵守交通规则/系好安全带).
  2. Struktur arah perjalanan (沿着...往...走 / 在...拐弯).
  3. Penggunaan 差点儿 untuk kejadian nyaris di jalan raya.
  4. Kalimat perbandingan moda transportasi (比...更方便/更快捷).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 82** (Mengenal 车速, 车位, 道路, 电动车)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 82** (Mengenal 动车, 堵车, 高速, 公路)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 82** (Mengenal 交通, 街道, 快餐, 快速)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 82** (Mengenal 十字路口, 速度, 停, 停车)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 82** (Mengenal 停车场, 停止, 通, 晚安)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #75 | **车速** | `chēsù` | Kata Benda | kecepatan kendaraan | vehicle speed |
| 2 | #76 | **车位** | `chēwèi` | Kata Benda | tempat parkir | parking space |
| 3 | #143 | **道路** | `dàolù` | Kata Benda | jalan, jalan setapak | road, path |
| 4 | #159 | **电动车** | `diàndòngchē` | Kata Benda | kendaraan listrik, e-sepeda | electric vehicle, e-bike |
| 5 | #166 | **动车** | `dòngchē` | Kata Benda | kereta berkecepatan tinggi | high-speed train |
| 6 | #169 | **堵车** | `dǔchē` | Kata Kerja | kemacetan lalu lintas | traffic jam |
| 7 | #238 | **高速** | `gāosù` | Kata Sifat | kecepatan tinggi | high speed |
| 8 | #255 | **公路** | `gōnglù` | Kata Benda | jalan raya | highway, road |
| 9 | #372 | **交通** | `jiāotōng` | Kata Benda | lalu lintas | traffic |
| 10 | #379 | **街道** | `jiēdào` | Kata Benda | jalan | street |
| 11 | #442 | **快餐** | `kuàicān` | Kata Benda | makanan cepat saji | fast food |
| 12 | #444 | **快速** | `kuàisù` | Kata Sifat | cepat, berkecepatan tinggi | fast, high-speed |
| 13 | #665 | **十字路口** | `shízì lùkǒu` | Kosakata | persimpangan, persimpangan jalan | intersection, crossroads |
| 14 | #704 | **速度** | `sùdù` | Kata Benda | kecepatan | speed |
| 15 | #739 | **停** | `tíng` | Kata Kerja | berhenti, untuk berhenti | to stop, to halt |
| 16 | #740 | **停车** | `tíngchē` | Kata Kerja | memarkir, menghentikan kendaraan | to park, to stop a vehicle |
| 17 | #741 | **停车场** | `tíngchēchǎng` | Kata Benda | tempat parkir | parking lot |
| 18 | #742 | **停止** | `tíngzhǐ` | Kata Kerja | berhenti, untuk berhenti | to stop, to cease |
| 19 | #743 | **通** | `tōng` | Kata Kerja / Kata Sifat / (classifier) | melewati, untuk menjadi terbuka; untuk mengarah ke, untuk menghubungkan; (kata bantu bilangan untuk seluruh rangkaian) | to go through, to be open; to lead to, to connect; (measure word for whole sets) |
| 20 | #763 | **晚安** | `wǎn’ān` | Kata Kerja | selamat malam | good night |

---

### Bab 83: Pariwisata, Pemandangan & Akomodasi (旅游观光、风景名胜与住宿)
- **Fokus & Konteks Akademis**: Membahas destinasi wisata, pemandu, hotel, pemandangan indah, foto kenangan, dan pengalaman liburan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola 值得 + V untuk merekomendasikan destinasi wisata (非常值得一去).
  2. Struktur 令/让人流连忘返 / 拍了很多照片 dalam cerita liburan.
  3. Penggunaan 过 untuk pengalaman wisata masa lalu.
  4. Kata sifat deskriptif panorama (壮观/迷人/清澈/古老/独特).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 83** (Mengenal 白酒, 参观, 大厅, 导游)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 83** (Mengenal 度假, 风景, 观看, 寒假)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 83** (Mengenal 假日, 景点, 景区, 景色)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 83** (Mengenal 客厅, 旅馆, 旅行, 美景)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 83** (Mengenal 拍, 暑假, 图片, 著名)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #9 | **白酒** | `báijiǔ` | Kata Benda | minuman keras, roh | liquor, spirit |
| 2 | #62 | **参观** | `cānguān` | Kata Kerja | mengunjungi, untuk tur | to visit, to tour |
| 3 | #128 | **大厅** | `dàtīng` | Kata Benda | aula, lobi | hall, lobby |
| 4 | #138 | **导游** | `dǎoyóu` | Kata Kerja / Kata Benda | pemandu wisata; untuk membimbing | tour guide; to guide |
| 5 | #170 | **度假** | `dùjià` | Kata Kerja | pergi berlibur | to go on vacation |
| 6 | #205 | **风景** | `fēngjǐng` | Kata Benda | pemandangan, lanskap | scenery, landscape |
| 7 | #270 | **观看** | `guānkàn` | Kata Kerja | menonton, untuk melihat | to watch, to view |
| 8 | #285 | **寒假** | `hánjià` | Kata Benda | liburan musim dingin | the winter vacation |
| 9 | #348 | **假日** | `jiàrì` | Kata Benda | hari libur, liburan | holiday, day off, vacation |
| 10 | #401 | **景点** | `jǐngdiǎn` | Kata Benda | tempat indah, objek wisata, tempat menarik | scenic spot, tourist attraction, point of interest |
| 11 | #402 | **景区** | `jǐngqū` | Kata Benda | area pemandangan, zona objek wisata | scenic area, tourist attraction zone |
| 12 | #403 | **景色** | `jǐngsè` | Kata Benda | pemandangan | scenery |
| 13 | #434 | **客厅** | `kètīng` | Kata Benda | ruang tamu | living room, parlor |
| 14 | #488 | **旅馆** | `lǚguǎn` | Kata Benda | hotel, penginapan | hotel, inn |
| 15 | #490 | **旅行** | `lǚxíng` | Kata Kerja | bepergian | to travel |
| 16 | #502 | **美景** | `měijǐng` | Kata Benda | pemandangan yang indah | beautiful scenery |
| 17 | #542 | **拍** | `pāi` | Kata Kerja / Kata Benda | menepuk, bertepuk tangan, mengambil (foto); ketukan, ritme | to pat, to clap, to take (a photo); beat, rhythm |
| 18 | #690 | **暑假** | `shǔjià` | Kata Benda | liburan musim panas | summer vacation |
| 19 | #753 | **图片** | `túpiàn` | Kata Benda | gambar, foto | picture, image, photograph |
| 20 | #967 | **著名** | `zhùmíng` | Kata Sifat | terkenal | famous, well-known |

---

### Bab 84: Tata Ruang Kota, Bangunan & Lingkungan Hunian (城市建筑、街区布局与居住)
- **Fokus & Konteks Akademis**: Membahas arsitektur, apartemen, sewa rumah, fasilitas umum, tata kota, dan kenyamanan lingkungan tempat tinggal.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Kalimat eksistensial dengan 存现句 (楼前有一个广场 / 墙上挂着一幅画).
  2. Struktur 离...很近/很远 untuk menjelaskan lokasi strategis hunian.
  3. Pola sewa dan pindahan (租房子/搬家/装修).
  4. Kata penggolong bangunan dan ruangan (栋/座/层/间/套).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 84** (Mengenal 便于, 城, 出口, 出租)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 84** (Mengenal 厨房, 窗, 窗户, 村)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 84** (Mengenal 大量, 房东, 房租, 郊区)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 84** (Mengenal 普遍, 入, 入口, 上门)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 84** (Mengenal 市区, 随便, 院子, 租)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #31 | **便于** | `biànyú` | Kata Kerja | menjadi nyaman, untuk memfasilitasi | to be convenient for, to facilitate |
| 2 | #77 | **城** | `chéng` | Kata Benda | kota | city, town |
| 3 | #89 | **出口** | `chūkǒu` | Kata Benda / Kata Kerja | kELUAR; (untuk mengekspor) | exit; (to export) |
| 4 | #92 | **出租** | `chūzū` | Kata Kerja | menyewakan | to rent out |
| 5 | #93 | **厨房** | `chúfáng` | Kata Benda | dapur | kitchen |
| 6 | #95 | **窗** | `chuāng` | Kata Benda | jendela | window |
| 7 | #96 | **窗户** | `chuānghu` | Kata Benda | jendela | window |
| 8 | #107 | **村** | `cūn` | Kata Benda | desa | village |
| 9 | #126 | **大量** | `dàliàng` | Kata Sifat | jumlah besar | large quantity, a large amount |
| 10 | #195 | **房东** | `fángdōng` | Kata Benda | tuan tanah | landlord |
| 11 | #196 | **房租** | `fángzū` | Kata Benda | menyewa | rent |
| 12 | #371 | **郊区** | `jiāoqū` | Kata Benda | pinggiran kota | suburb |
| 13 | #561 | **普遍** | `pǔbiàn` | Kata Sifat | tersebar luas, universal, umum | widespread, universal, common |
| 14 | #622 | **入** | `rù` | Kata Kerja | masuk, untuk masuk | to enter, to go in |
| 15 | #623 | **入口** | `rùkǒu` | Kata Benda | pintu masuk | entrance |
| 16 | #632 | **上门** | `shàngmén` | Kata Kerja | mengunjungi, pergi ke rumah seseorang | to visit, to go to someone’s house |
| 17 | #674 | **市区** | `shìqū` | Kata Benda | daerah perkotaan, pusat kota | urban area, city center |
| 18 | #709 | **随便** | `suíbiàn` | Kata Kerja / Kata Sifat / Kata Sambung | melakukan sesuka hati, santai; santai, informal; bagaimanapun, terserah | to do as one pleases, casual; casual, informal; anyway, whatever |
| 19 | #905 | **院子** | `yuànzi` | Kata Benda | halaman | courtyard, yard |
| 20 | #986 | **租** | `zū` | Kata Kerja | menyewa, untuk menyewa | to rent, to hire |

---

### Bab 85: Geografi, Wilayah & Arah Spasial (地理风貌、区域位置与空间)
- **Fokus & Konteks Akademis**: Membahas wilayah geografis, batas negara, benua, samudra, arah mata angin, jarak, dan posisi spasial.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Struktur geografis 位于... / 属于... / 靠近... untuk letak wilayah.
  2. Pola jarak 从A到B大约有...公里.
  3. Kata arah majemuk (周围/附近/对面/中央/内部/外部).
  4. Perbandingan bentang alam dan luas wilayah.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 85** (Mengenal 北部, 从中, 到底, 东部)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 85** (Mengenal 对面, 方面, 海洋, 江)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 85** (Mengenal 距离, 南部, 农村, 期中)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 85** (Mengenal 前方, 区, 森林, 省)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 85** (Mengenal 首都, 图, 西部, 中年)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #22 | **北部** | `běibù` | Kata Benda | bagian utara, utara | northern part, north |
| 2 | #104 | **从中** | `cóngzhōng` | Kata Keterangan | dari antara, dari itu | from among, from it |
| 3 | #141 | **到底** | `dàodǐ` | Kata Keterangan | akhirnya, sampai akhir | finally, after all, to the end |
| 4 | #165 | **东部** | `dōngbù` | Kata Benda | bagian timur | eastern part |
| 5 | #175 | **对面** | `duìmiàn` | Kata Benda | sisi yang berlawanan | opposite side |
| 6 | #193 | **方面** | `fāngmiàn` | Kata Benda | aspek, sisi | aspect, side |
| 7 | #283 | **海洋** | `hǎiyáng` | Kata Benda | samudra, lautan | ocean, sea |
| 8 | #355 | **江** | `jiāng` | Kata Benda | sungai | river |
| 9 | #417 | **距离** | `jùlí` | Kata Kerja / Kata Benda | berada jauh dari; jarak, kesenjangan | to be away from, to be at a distance from; distance, gap |
| 10 | #522 | **南部** | `nánbù` | Kata Benda | bagian selatan, selatan | southern part, south |
| 11 | #537 | **农村** | `nóngcūn` | Kata Benda | daerah pedesaan, pedesaan | rural area, countryside |
| 12 | #566 | **期中** | `qīzhōng` | Kata Benda | tengah semester | midterm, middle of the term |
| 13 | #577 | **前方** | `qiánfāng` | Kata Benda | depan | ahead, front |
| 14 | #593 | **区** | `qū` | Kata Benda | distrik, wilayah | district, area, region |
| 15 | #628 | **森林** | `sēnlín` | Kata Benda | hutan | forest |
| 16 | #650 | **省** | `shěng` | Kata Benda | propinsi | province |
| 17 | #682 | **首都** | `shǒudū` | Kata Benda | modal | capital |
| 18 | #752 | **图** | `tú` | Kata Benda / Kata Kerja | gambar, diagram; (merencanakan, membuat skema) | picture, drawing, diagram; (to plan, to scheme) |
| 19 | #788 | **西部** | `xībù` | Kata Benda | wilayah barat, bagian barat | western region, west part |
| 20 | #958 | **中年** | `zhōngnián` | Kata Benda | usia paruh baya | middle age |

---

### Bab 86: Kesehatan Fisik, Gejala & Medis (身体健康、病症诊疗与医疗)
- **Fokus & Konteks Akademis**: Membahas pemeriksaan medis, gejala penyakit, pengobatan, pencegahan, nutrisi tubuh, dan pemulihan kesehatan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ekspresi keluhan kesehatan dan saran dokter (感觉不舒服/按时吃药/多休息).
  2. Pola pencegahan penyakit (预防.../增强免疫力/保持健康).
  3. Struktur 动词 + 得 + 很厉害 untuk intensitas gejala.
  4. Penggunaan 千万别 / 尽量少 untuk pantangan medis.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 86** (Mengenal 鼻子, 打针, 肚子, 感)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 86** (Mengenal 胳膊, 护士, 咳, 咳嗽)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 86** (Mengenal 内心, 皮肤, 全身, 身)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 86** (Mengenal 受伤, 体检, 体温, 体重)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 86** (Mengenal 痛, 吸, 血, 心)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #27 | **鼻子** | `bízi` | Kata Benda | hidung | nose |
| 2 | #122 | **打针** | `dǎzhēn` | Kata Kerja | mendapatkan suntikan, untuk menerima suntikan | to get an injection, to receive a shot |
| 3 | #171 | **肚子** | `dùzi` | Kata Benda | perut | belly, stomach |
| 4 | #224 | **感** | `gǎn` | Akhiran | rasa, perasaan, sebagai akhiran | sense, feeling, as suffix |
| 5 | #241 | **胳膊** | `gēbo` | Kata Benda | lengan | arm |
| 6 | #300 | **护士** | `hùshi` | Kata Benda | perawat | nurse |
| 7 | #427 | **咳** | `ké` | Kata Kerja | batuk | to cough |
| 8 | #428 | **咳嗽** | `késou` | Kata Kerja | batuk | to cough |
| 9 | #530 | **内心** | `nèixīn` | Kata Benda | hati, batin | heart, inner self |
| 10 | #551 | **皮肤** | `pífū` | Kata Benda | kulit | skin |
| 11 | #602 | **全身** | `quánshēn` | Kata Benda | seluruh tubuh | whole body |
| 12 | #641 | **身** | `shēn` | Kata Benda / Satuan | tubuh, diri sendiri; kata bantu bilangan untuk pakaian | body, oneself; measure word for clothes |
| 13 | #686 | **受伤** | `shòushāng` | Kata Kerja | terluka | to be injured, to get hurt |
| 14 | #732 | **体检** | `tǐjiǎn` | Kata Kerja | menjalani pemeriksaan fisik, menjalani pemeriksaan kesehatan | to undergo a physical examination, to have a medical checkup |
| 15 | #733 | **体温** | `tǐwēn` | Kata Benda | suhu tubuh | body temperature |
| 16 | #734 | **体重** | `tǐzhòng` | Kata Benda | berat badan | body weight |
| 17 | #750 | **痛** | `tòng` | Kata Sifat / Kata Keterangan | menyakitkan, perih; (sangat, pahit) | painful, sore; (extremely, bitterly) |
| 18 | #787 | **吸** | `xī` | Kata Kerja | menghisap, menghirup, menyerap | to suck, to inhale, to absorb |
| 19 | #818 | **血** | `xiě` | Kata Benda | darah | blood |
| 20 | #819 | **心** | `xīn` | Kata Benda | jantung | heart |

---

### Bab 87: Olahraga, Kebugaran & Semangat Kompetisi (体育健身、竞技赛事与活力)
- **Fokus & Konteks Akademis**: Membahas cabang olahraga, latihan kebugaran, pertandingan, skor, kemenangan, kekalahan, dan sportivitas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola hasil pertandingan (赢了比赛/打破纪录/获得冠军).
  2. Pelengkap arah dan hasil pada aksi olahraga (跑得快/跳得高/坚持下来).
  3. Struktur 通过锻炼...使身体更健康 untuk manfaat kebugaran.
  4. Ungkapan semangat dan sportivitas (加油/重在参与/不放弃).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 87** (Mengenal 参赛, 打败, 大赛, 队)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 87** (Mengenal 队员, 汗, 活, 活动)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 87** (Mengenal 加上, 健身, 健身房, 排球)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 87** (Mengenal 破, 强, 球队, 球迷)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 87** (Mengenal 失望, 输, 赢, 赢得)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #63 | **参赛** | `cānsài` | Kata Kerja | mengikuti kompetisi | to enter a competition |
| 2 | #116 | **打败** | `dǎbài` | Kata Kerja | mengalahkan, untuk mengalahkan | to defeat, to beat |
| 3 | #127 | **大赛** | `dàsài` | Kata Benda | kompetisi besar, kontes akbar | major competition, grand contest |
| 4 | #173 | **队** | `duì` | Kata Benda / (classifier) | tim, pasukan; (kata bantu bilangan untuk tim) | team, squad; (measure word for teams) |
| 5 | #177 | **队员** | `duìyuán` | Kata Benda | anggota tim | team member |
| 6 | #288 | **汗** | `hàn` | Kata Benda | keringat | sweat |
| 7 | #311 | **活** | `huó` | Kata Kerja / Kata Sifat / Kata Benda | hidup; hidup, fleksibel; pekerjaan, penghidupan | live; alive, living, flexible; work, job, livelihood |
| 8 | #312 | **活动** | `huódòng` | Kata Kerja / Kata Benda | bergerak, berolahraga, aktif; aktivitas, acara, latihan | move, exercise, beactive; activity, event, exercise |
| 9 | #339 | **加上** | `jiāshàng` | Kata Sambung | plus, tambah, dengan tambahan | plus, add,  with the addition of |
| 10 | #352 | **健身** | `jiànshēn` | Kata Kerja | berolahraga, untuk tetap bugar, untuk terlibat dalam aktivitas kebugaran | to exercise, to work out, to keep fit, to engage in fitness activities |
| 11 | #353 | **健身房** | `jiànshēnfáng` | Kata Benda | gimnasium | gym |
| 12 | #546 | **排球** | `páiqiú` | Kata Benda | bola voli | volleyball |
| 13 | #558 | **破** | `pò` | Kata Kerja / Kata Sifat | rusak; untuk menghancurkan | broken, damaged; to break, to ruin |
| 14 | #579 | **强** | `qiáng` | Kata Sifat | kuat | strong, powerful |
| 15 | #591 | **球队** | `qiúduì` | Kata Benda | tim olahraga, tim bola | sports team, ball team |
| 16 | #592 | **球迷** | `qiúmí` | Kata Benda | penggemar, penggemar olahraga | fan, sports enthusiast |
| 17 | #656 | **失望** | `shīwàng` | Kata Kerja / Kata Sifat | kecewa, kehilangan harapan; kecewa | to be disappointed, to lose hope; disappointed |
| 18 | #687 | **输** | `shū` | Kata Kerja | kalah, dikalahkan; untuk mengangkut | to lose, to be defeated; to transport |
| 19 | #874 | **赢** | `yíng` | Kata Kerja | menang | win |
| 20 | #875 | **赢得** | `yíngdé` | Kata Kerja | untung, menang | gain, win |

---

### Bab 88: Kuliner, Cita Rasa & Pola Makan (饮食烹饪、风味口感与营养)
- **Fokus & Konteks Akademis**: Membahas bahan makanan, teknik memasak, cita rasa, gizi, restoran, dan etika bersantap.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Deskripsi cita rasa dengan pola 又...又... (又香又脆 / 又甜又酸).
  2. Kalimat instruksi resep memakai 把 (把蔬菜洗干净，然后放进锅里炒).
  3. Ungkapan pemesanan dan preferensi makanan (忌口/清淡/营养均衡).
  4. Kata penggolong hidangan dan peralatan makan (道/盘/碗/杯/双/把).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 88** (Mengenal 烤, 苦, 辣, 零食)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 88** (Mengenal 满, 美食, 葡萄酒, 生)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 88** (Mengenal 酸, 汤, 味, 味道)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 88** (Mengenal 西红柿, 鲜, 咸, 香)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 88** (Mengenal 小吃, 盐, 油, 中餐)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #421 | **烤** | `kǎo` | Kata Kerja | memanggang | to bake, to roast, to grill, to toast |
| 2 | #441 | **苦** | `kǔ` | Kata Sifat | pahit | bitter |
| 3 | #449 | **辣** | `là` | Kata Sifat | panas, pedas | hot, spicy |
| 4 | #479 | **零食** | `língshí` | Kata Benda | makanan ringan, camilan di antara waktu makan | snacks, between-meal nibbles |
| 5 | #496 | **满** | `mǎn` | Kata Sifat / Kata Kerja | penuh, terisi; untuk mengisi | full, filled; to fill |
| 6 | #504 | **美食** | `měishí` | Kata Benda | makanan lezat, masakan | delicious food, cuisine |
| 7 | #560 | **葡萄酒** | `pútaojiǔ` | Kata Benda | anggur, anggur anggur | wine, grape wine |
| 8 | #647 | **生** | `shēng` | Kata Sifat / Kata Keterangan | mentah; (sangat, sangat, sangat) | raw, uncooked, unripe; （very, extremely, terribly） |
| 9 | #706 | **酸** | `suān` | Kata Sifat | asam | sour, tart |
| 10 | #720 | **汤** | `tāng` | Kata Benda | sup | soup |
| 11 | #772 | **味** | `wèi` | Kata Benda | rasa | taste, flavor |
| 12 | #773 | **味道** | `wèidào` | Kata Benda | rasa | taste, flavor |
| 13 | #789 | **西红柿** | `xīhóngshì` | Kata Benda | tomat | tomato |
| 14 | #794 | **鲜** | `xiān` | Kata Sifat | segar | fresh |
| 15 | #796 | **咸** | `xián` | Kata Sifat | asin | salty |
| 16 | #802 | **香** | `xiāng` | Kata Sifat | harum | fragrant |
| 17 | #812 | **小吃** | `xiǎochī` | Kata Benda | camilan, makanan ringan | snack, light meal |
| 18 | #844 | **盐** | `yán` | Kata Benda | garam | salt |
| 19 | #885 | **油** | `yóu` | Kata Benda | minyak, lemak | oil, fat, grease |
| 20 | #957 | **中餐** | `zhōngcān` | Kata Benda | makanan Cina | Chinese food, Chinese meal |

---

### Bab 89: Rumah Tangga, Perabot & Kebersihan (居家生活、日用器具与整理)
- **Fokus & Konteks Akademis**: Membahas perlengkapan rumah tangga, perabotan, pekerjaan rumah, kerapian, dan kenyamanan domestik.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Kalimat 把 untuk merapikan rumah (把房间打扫干净 / 把衣服叠整齐).
  2. Pelengkap hasil pekerjaan rumah (洗干净/擦亮/收好/放回原处).
  3. Kalimat eksistensial tata letak perabot (客厅里摆着一套沙发).
  4. Kata penggolong benda rumah tangga (张/把/台/盏/条/个/只).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 89** (Mengenal 擦, 袋子, 关键, 盒子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 89** (Mengenal 家具, 家庭, 镜子, 举办)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 89** (Mengenal 垃圾, 老家, 乱, 毛巾)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 89** (Mengenal 乒乓球, 稍微, 收拾, 桶)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 89** (Mengenal 牙膏, 钥匙, 整理, 转发)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #59 | **擦** | `cā` | Kata Kerja | menyeka, untuk menggosok | to wipe, to rub |
| 2 | #133 | **袋子** | `dàizi` | Kata Benda | tas, karung | bag, sack |
| 3 | #269 | **关键** | `guānjiàn` | Kata Benda / Kata Sifat | inti; kuncinya, krusial | crux; key, crucial |
| 4 | #294 | **盒子** | `hézi` | Kata Benda | kotak | box |
| 5 | #335 | **家具** | `jiājù` | Kata Benda | mebel | furniture |
| 6 | #340 | **家庭** | `jiātíng` | Kata Benda | keluarga | family |
| 7 | #406 | **镜子** | `jìngzi` | Kata Benda | cermin | mirror |
| 8 | #410 | **举办** | `jǔbàn` | Kata Kerja | mengadakan, menjadi tuan rumah, untuk mengatur (suatu acara, kegiatan) | to hold, to host, to organize (an event, activity) |
| 9 | #448 | **垃圾** | `lājī` | Kata Benda | sampah | garbage, trash, rubbish |
| 10 | #456 | **老家** | `lǎojiā` | Kata Benda | kampung halaman, negara bagian asal | hometown, home state |
| 11 | #492 | **乱** | `luàn` | Kata Sifat / Kata Keterangan | berantakan, tidak teratur; sewenang-wenang, sembarangan | messy, disorderly; arbitrarily, recklessly |
| 12 | #497 | **毛巾** | `máojīn` | Kata Benda | handuk | towel |
| 13 | #556 | **乒乓球** | `pīngpāngqiú` | Kata Benda | tenis meja, pingpong | table tennis, ping-pong |
| 14 | #634 | **稍微** | `shāowēi` | Kata Keterangan | sedikit | a little, slightly |
| 15 | #679 | **收拾** | `shōushi` | Kata Kerja | menata, merapikan, mengemas | to put in order, to tidy up, to pack |
| 16 | #749 | **桶** | `tǒng` | Kata Benda | ember, tong | bucket, barrel |
| 17 | #841 | **牙膏** | `yágāo` | Kata Benda | pasta gigi | toothpaste |
| 18 | #860 | **钥匙** | `yàoshi` | Kata Benda | kunci | key |
| 19 | #930 | **整理** | `zhěnglǐ` | Kata Kerja | mengatur, untuk menertibkan, untuk merapikan | to arrange, to put in order, to tidy up |
| 20 | #971 | **转发** | `zhuǎnfā` | Kata Kerja | meneruskan (pesan), untuk me-retweet | to forward (a message), to retweet |

---

### Bab 90: Mode, Penampilan & Kebiasaan Harian (衣着打扮、外貌形象与作息)
- **Fokus & Konteks Akademis**: Membahas busana, gaya penampilan, perawatan diri, rutinitas harian, dan keseimbangan hidup.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Perbedaan verba pemakaian 穿 (pakaian/sepatu) vs 戴 (aksesori/kacamata/topi).
  2. Struktur 显得 + kata sifat (这件衣服穿起来显得很精神).
  3. Pola kecocokan ukuran dan warna (大小正好/颜色很搭配).
  4. Ungkapan rutinitas seimbang (早睡早起/规律作息/劳逸结合).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 90** (Mengenal 餐厅, 戴, 符合, 理发)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 90** (Mengenal 亮, 毛衣, 帽子, 美)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 90** (Mengenal 美好, 美丽, 缺少, 日常)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 90** (Mengenal 适合, 适应, 帅, 袜子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 90** (Mengenal 外套, 眼镜, 眼前, 样子)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #64 | **餐厅** | `cāntīng` | Kata Benda | restoran, ruang makan | restaurant, dining hall |
| 2 | #132 | **戴** | `dài` | Kata Kerja | memakai, untuk memakai | to wear, to put on |
| 3 | #208 | **符合** | `fúhé` | Kata Kerja | menyesuaikan diri, untuk mencocokkan | to conform to, to match |
| 4 | #460 | **理发** | `lǐfà` | Kata Kerja | potong rambut | to have a haircut, to cut hair |
| 5 | #474 | **亮** | `liàng` | Kata Sifat / Kata Kerja | cerah, ringan; untuk bersinar, untuk menunjukkan | bright, light; to shine, to show |
| 6 | #498 | **毛衣** | `máoyī` | Kata Benda | sweter, pakaian wol | sweater, woolen garment |
| 7 | #499 | **帽子** | `màozi` | Kata Benda | topi | hat, cap |
| 8 | #500 | **美** | `měi` | Kata Sifat | cantik | beautiful, pretty |
| 9 | #501 | **美好** | `měihǎo` | Kata Sifat | indah, luar biasa | beautiful, splendid |
| 10 | #503 | **美丽** | `měilì` | Kata Sifat | indah | beautiful, lovely |
| 11 | #605 | **缺少** | `quēshǎo` | Kata Kerja | kekurangan | to lack, to be short of |
| 12 | #618 | **日常** | `rìcháng` | Kata Sifat | setiap hari | daily, everyday |
| 13 | #671 | **适合** | `shìhé` | Kata Kerja | cocok | to suit, to fit, to be suitable |
| 14 | #676 | **适应** | `shìyìng` | Kata Kerja | beradaptasi, menyesuaikan | to adapt, to fit, to suit |
| 15 | #695 | **帅** | `shuài` | Kata Sifat | tampan | handsome, good-looking |
| 16 | #759 | **袜子** | `wàzi` | Kata Benda | kaus kaki | socks |
| 17 | #761 | **外套** | `wàitào` | Kata Benda | mantel, jaket | coat, jacket |
| 18 | #852 | **眼镜** | `yǎnjìng` | Kata Benda | kacamata | eyeglasses, glasses |
| 19 | #853 | **眼前** | `yǎnqián` | Kata Benda | di depan mata seseorang, pada saat ini | before one’s eyes, at the moment |
| 20 | #857 | **样子** | `yàngzi` | Kata Benda | penampilan, sikap | appearance, look, manner |

---

### Bab 91: Film, Musik & Seni Pertunjukan (影视音乐、舞台演出与娱乐)
- **Fokus & Konteks Akademis**: Membahas perfilman, musik, konser, teater, akting, hiburan, dan apresiasi karya pertunjukan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola ulasan karya seni (这部电影不仅画面优美，而且剧情非常感人).
  2. Verba panggung dan apresiasi (主演/导演/演奏/鼓掌/深受喜爱).
  3. Kata penggolong karya hiburan (部/场/首/支/段/出).
  4. Struktur 对...充满兴趣 / 给观众留下深刻印象.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 91** (Mengenal 按照, 表现, 不断, 电视剧)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 91** (Mengenal 钢琴, 歌声, 话剧, 京剧)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 91** (Mengenal 剧院, 起到, 琴, 售票员)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 91** (Mengenal 台, 为, 星星, 演)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 91** (Mengenal 演唱, 演出, 游玩, 作为)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #8 | **按照** | `ànzhào` | Kata Depan | menurut, sesuai dengan | according to, in accordance with |
| 2 | #36 | **表现** | `biǎoxiàn` | Kata Kerja | menunjukkan, menampilkan, melakukan | to show, to display, to perform |
| 3 | #45 | **不断** | `búduàn` | Kata Kerja / Kata Keterangan | terus menerus, tanpa henti; terus-menerus | continuous, unceasing; continuously, constantly |
| 4 | #160 | **电视剧** | `diànshìjù` | Kata Benda | drama TV | TV drama |
| 5 | #235 | **钢琴** | `gāngqín` | Kata Benda | piano | piano |
| 6 | #242 | **歌声** | `gēshēng` | Kata Benda | suara nyanyian, lagu | sound of singing, song |
| 7 | #302 | **话剧** | `huàjù` | Kata Benda | drama | drama |
| 8 | #397 | **京剧** | `jīngjù` | Kata Benda | opera Peking | Beijing opera |
| 9 | #418 | **剧院** | `jùyuàn` | Kata Benda | teater, gedung opera, gedung bermain | theater, opera house, playhouse |
| 10 | #569 | **起到** | `qǐdào` | Kata Kerja | memainkan peran, berfungsi sebagai, bertindak sebagai | to play the role of, to function as, to act as |
| 11 | #585 | **琴** | `qín` | Kata Benda | alat musik, piano, dll. | musical instrument, piano, etc. |
| 12 | #685 | **售票员** | `shòupiàoyuán` | Kata Benda | penjual tiket, kondektur | ticket seller, conductor |
| 13 | #714 | **台** | `tái` | Satuan / Kata Benda | kata bantu bilangan untuk mesin, kendaraan, dll; (platform, panggung) | measure word for machines, vehicles, etc.; (platform, stage) |
| 14 | #771 | **为** | `wéi` | Kata Kerja | melakukan, bertindak, melayani sebagai | to do, to act, to serve as |
| 15 | #826 | **星星** | `xīngxing` | Kata Benda | bintang | star |
| 16 | #849 | **演** | `yǎn` | Kata Kerja | bertindak, melakukan, bermain | to act, to perform, to play |
| 17 | #850 | **演唱** | `yǎnchàng` | Kata Kerja | menyanyi, tampil secara vokal | to sing, to perform vocally |
| 18 | #851 | **演出** | `yǎnchū` | Kata Kerja | tampil, untuk mengadakan pertunjukan | to perform, to put on a show |
| 19 | #887 | **游玩** | `yóuwán` | Kata Kerja | bermain, bersenang-senang, jalan-jalan | to play, to have fun, to go sightseeing |
| 20 | #996 | **作为** | `zuòwéi` | Kata Kerja / Kata Depan | bertindak sebagai, untuk melayani sebagai; sebagai, menjadi | to act as, to serve as; as, being |

---

### Bab 92: Seni Rupa, Sastra & Estetika (艺术创作、文学欣赏与审美)
- **Fokus & Konteks Akademis**: Membahas seni lukis, kaligrafi, patung, sastra, puisi, novel, pameran, dan nilai keindahan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan apresiasi estetika (构图精巧/描写生动/富有艺术魅力).
  2. Pola perbandingan gaya klasik vs modern (既有传统韵味，又有现代气息).
  3. Kata penggolong karya seni dan sastra (幅/张/首/篇/部/件).
  4. Struktur 值得细细品味 / 令人赞叹不已.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 92** (Mengenal 本来, 打工, 幅, 干活儿)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 92** (Mengenal 国籍, 看法, 拉, 其中)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 92** (Mengenal 食品, 所有, 抬, 弹)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 92** (Mengenal 小说, 小组, 辛苦, 艺术)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 92** (Mengenal 原来, 之中, 自学, 作品)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #25 | **本来** | `běnlái` | Kata Sifat / Kata Keterangan | asli, bekas; aslinya, sebenarnya | original, former; originally, actually |
| 2 | #117 | **打工** | `dǎgōng` | Kata Kerja | melakukan pekerjaan sementara | to work a temporary job |
| 3 | #207 | **幅** | `fú` | Satuan | kata bantu bilangan untuk lukisan, foto, dll. | measure word for paintings, photos, etc. |
| 4 | #234 | **干活儿** | `gànhuór` | Kata Kerja | bekerja | to work |
| 5 | #279 | **国籍** | `guójí` | Kata Benda | kebangsaan | nationality |
| 6 | #420 | **看法** | `kànfǎ` | Kata Benda | melihat | view |
| 7 | #447 | **拉** | `lā` | Kata Kerja | menarik, menyeret, menggambar | to pull, to drag, to draw |
| 8 | #568 | **其中** | `qízhōng` | Kata Benda | di antara mereka, di dalam | among them, inside |
| 9 | #661 | **食品** | `shípǐn` | Kata Benda | makanan, perbekalan | food, provisions |
| 10 | #713 | **所有** | `suǒyǒu` | Kata Sifat / (verb / noun) | semua, setiap; (memiliki, memiliki; harta benda, harta benda) | all, every; (to possess, to own; possessions, belongings) |
| 11 | #715 | **抬** | `tái` | Kata Kerja | mengangkat, untuk menaikkan | to lift, to raise |
| 12 | #718 | **弹** | `tán` | Kata Kerja | bermain, ke musim semi | to play , to spring |
| 13 | #814 | **小说** | `xiǎoshuō` | Kata Benda | novel, fiksi | novel, fiction |
| 14 | #815 | **小组** | `xiǎozǔ` | Kata Benda | kelompok kecil, tim | small group, team |
| 15 | #820 | **辛苦** | `xīnkǔ` | Kata Sifat / Kata Kerja | keras, melelahkan; bekerja keras | hard, laborious; to work hard, to toil |
| 16 | #870 | **艺术** | `yìshù` | Kata Benda | seni | art |
| 17 | #900 | **原来** | `yuánlái` | Kata Benda / Kata Sifat / Kata Keterangan | asli, bekas; aslinya, sebenarnya | original, former; originally, actually |
| 18 | #945 | **之中** | `zhīzhōng` | Kata Benda | di antara, di dalam | among, inside |
| 19 | #984 | **自学** | `zìxué` | Kata Kerja | mengajar diri sendiri, untuk belajar mandiri | to teach oneself, to self-study |
| 20 | #995 | **作品** | `zuòpǐn` | Kata Benda | karya, komposisi, kreasi | work, composition, creation |

---

### Bab 93: Tradisi, Adat Istiadat & Warisan Budaya (传统文化、风俗习惯与遗产)
- **Fokus & Konteks Akademis**: Membahas sejarah, perayaan tradisional, adat istiadat, warisan budaya, nilai luhur, dan pertukaran lintas budaya.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola sejarah dan pelestarian (有着悠久的历史 / 世代相传 / 象征着...).
  2. Struktur 具有...特色 / 体现了...精神 untuk identitas budaya.
  3. Kalimat pasif formal untuk warisan (被列入世界文化遗产名录).
  4. Perbandingan adat lintas bangsa menggunakan 与...不同的是.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 93** (Mengenal 不便, 不如, 大夫, 逛)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 93** (Mengenal 交流, 节假日, 经历, 举行)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 93** (Mengenal 留, 流, 留下, 民族)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 93** (Mengenal 末, 庆祝, 少数, 首先)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 93** (Mengenal 信心, 引起, 远离, 祝)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #44 | **不便** | `búbiàn` | Kata Sifat / Kata Kerja | tidak nyaman; menjadi kekurangan uang | inconvenient; to be short of money |
| 2 | #58 | **不如** | `bùrú` | Kata Kerja | tidak sebaik, lebih rendah dari | not as good as, inferior to |
| 3 | #125 | **大夫** | `dàifu` | Kata Benda | dokter (medis) | doctor (medical) |
| 4 | #277 | **逛** | `guàng` | Kata Kerja | berjalan-jalan, menjelajah, menelusuri, berbelanja | stroll, roam, browse, shop around |
| 5 | #370 | **交流** | `jiāoliú` | Kata Kerja | menyampaikan | communicate |
| 6 | #383 | **节假日** | `jiéjiàrì` | Kata Benda | festival dan hari libur, musim liburan | festivals and holidays, holiday season |
| 7 | #398 | **经历** | `jīnglì` | Kata Kerja / Kata Benda | mengalami, untuk melewati; pengalaman, masa lalu, sejarah | to experience, to go through; experience, past, history |
| 8 | #412 | **举行** | `jǔxíng` | Kata Kerja | mengadakan, untuk mengadakan, untuk melakukan (upacara, pertemuan, acara) | to hold, to convene, to conduct (a ceremony, meeting, event) |
| 9 | #482 | **留** | `liú` | Kata Kerja | tetap, untuk tetap, untuk menjaga | to stay, to remain, to keep |
| 10 | #483 | **流** | `liú` | Kata Kerja | mengalir, beredar | to flow, to circulate |
| 11 | #485 | **留下** | `liúxia` | Kata Kerja | meninggalkan, untuk tetap tinggal | to leave behind, to remain |
| 12 | #512 | **民族** | `mínzú` | Kata Benda | kelompok etnis, kebangsaan | ethnic group, nationality |
| 13 | #513 | **末** | `mò` | Kata Benda | akhir, terakhir | end, last |
| 14 | #590 | **庆祝** | `qìngzhù` | Kata Kerja | merayakan | to celebrate |
| 15 | #637 | **少数** | `shǎoshù` | Kata Benda | minoritas, jumlah kecil | minority, small number |
| 16 | #683 | **首先** | `shǒuxiān` | Kata Keterangan / Kata Ganti | pertama; Pertama | first, firstly; first of all |
| 17 | #824 | **信心** | `xìnxīn` | Kata Benda | keyakinan | confidence, faith |
| 18 | #872 | **引起** | `yǐnqǐ` | Kata Kerja | menyebabkan | cause |
| 19 | #903 | **远离** | `yuǎnlí` | Kata Kerja | menjauh dari, untuk menjauhi | to stay away from, to keep away from |
| 20 | #965 | **祝** | `zhù` | Kata Kerja | berharap, mengungkapkan harapan baik | to wish, to express good wishes |

---

### Bab 94: Alam Semesta, Cuaca & Ekosistem (自然生态、气候变化与景物)
- **Fokus & Konteks Akademis**: Membahas iklim, cuaca ekstrem, musim, bentang alam, fenomena langit, dan dinamika ekosistem bumi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola perubahan cuaca dan musim (气温骤降 / 渐渐转暖 / 刮起大风).
  2. Kalimat sebab-akibat bencana alam (由于连续暴雨，引发了洪水).
  3. Kata kerja proses alam (融化/结冰/蒸发/绽放/枯萎).
  4. Penggunaan 随着季节的变化 untuk transisi kondisi alam.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 94** (Mengenal 吹, 大自然, 倒, 低温)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 94** (Mengenal 干, 高温, 寒冷, 忽然)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 94** (Mengenal 火, 降温, 空, 凉)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 94** (Mengenal 气候, 气温, 摄氏度, 土)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 94** (Mengenal 温度, 烟, 云, 着)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #97 | **吹** | `chuī` | Kata Kerja | meniup | to blow |
| 2 | #130 | **大自然** | `dàzìrán` | Kata Benda | alam, dunia alami | nature, the natural world |
| 3 | #139 | **倒** | `dào` | Kata Kerja / Kata Keterangan | jatuh, roboh; (namun, tapi) | to fall, to collapse; (however, but) |
| 4 | #151 | **低温** | `dīwēn` | Kata Benda | suhu rendah | low temperature |
| 5 | #220 | **干** | `gān` | Kata Sifat / Kata Benda | kering; (makanan kering) | dry; (dried food) |
| 6 | #239 | **高温** | `gāowēn` | Kata Benda | suhu tinggi | high temperature |
| 7 | #286 | **寒冷** | `hánlěng` | Kata Sifat | dingin | cold, frigid, chilly |
| 8 | #298 | **忽然** | `hūrán` | Kata Keterangan | tiba-tiba | suddenly |
| 9 | #314 | **火** | `huǒ` | Kata Benda / Kata Sifat | api; mendesak, populer, panas | fire; urgent, popular, hot |
| 10 | #366 | **降温** | `jiàngwēn` | Kata Kerja | mendinginkan, untuk menurunkan suhu | to cool down, to lower the temperature |
| 11 | #436 | **空** | `kōng` | Kata Sifat / Kata Keterangan | kosong, berlubang; (sia-sia, sia-sia) | empty, vacant, hollow; （in vain, for nothing） |
| 12 | #471 | **凉** | `liáng` | Kata Sifat | keren, dingin | cool, cold |
| 13 | #571 | **气候** | `qìhòu` | Kata Benda | iklim | climate |
| 14 | #573 | **气温** | `qìwēn` | Kata Benda | suhu udara | air temperature |
| 15 | #640 | **摄氏度** | `shèshìdù` | Satuan | derajat Celsius | degrees Celsius |
| 16 | #754 | **土** | `tǔ` | Kata Benda / Kata Sifat | bumi, tanah; (pedesaan, tidak dimurnikan) | earth, soil, land; (rustic, unrefined) |
| 17 | #775 | **温度** | `wēndù` | Kata Benda | suhu | temperature |
| 18 | #843 | **烟** | `yān` | Kata Benda | rokok, asap, kabut | cigarette, smoke, mist |
| 19 | #911 | **云** | `yún` | Kata Benda | awan | cloud |
| 20 | #924 | **着** | `zháo` | Kata Kerja | menyentuh, untuk mencapai, untuk menangkap (api) | to touch, to get to, to catch (fire) |

---

### Bab 95: Lingkungan Hidup, Konservasi & Hewan (环保节能、生态保护与生物)
- **Fokus & Konteks Akademis**: Membahas perlindungan lingkungan, polusi, daur ulang, flora, fauna, dan keberlanjutan bumi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola seruan pelestarian (保护环境人人有责 / 减少污染 / 节约资源).
  2. Struktur 如果不...就会... untuk dampak kerusakan ekosistem.
  3. Penggunaan 呼吁 / 提倡 / 采取措施 dalam kampanye lingkungan.
  4. Kata penggolong flora dan fauna (棵/朵/片/只/头/条/群).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 95** (Mengenal 保护, 茶叶, 大约, 感动)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 95** (Mengenal 环保, 节约, 老虎, 年龄)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 95** (Mengenal 千万, 生, 食物, 树林)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 95** (Mengenal 躺, 卫生, 鲜花, 熊)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 95** (Mengenal 叶子, 一生, 植物, 种)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #14 | **保护** | `bǎohù` | Kata Kerja | melindungi | to protect |
| 2 | #68 | **茶叶** | `cháyè` | Kata Benda | daun teh | tea leaf |
| 3 | #129 | **大约** | `dàyuē` | Kata Keterangan | kira-kira, tentang | approximately, about |
| 4 | #225 | **感动** | `gǎndòng` | Kata Sifat / Kata Kerja | dipindahkan, disentuh; untuk bergerak, untuk menyentuh | moved, touched; to move, to touch |
| 5 | #305 | **环保** | `huánbǎo` | Kata Benda / Kata Sifat | perlindungan lingkungan; ramah lingkungan, hijau | environmental protection; environmentally friendly, green |
| 6 | #384 | **节约** | `jiéyuē` | Kata Kerja | menghemat, untuk menghemat, untuk melestarikan | to save, to economize, to conserve |
| 7 | #455 | **老虎** | `lǎohǔ` | Kata Benda | harimau | tiger |
| 8 | #536 | **年龄** | `niánlíng` | Kata Benda | usia | age |
| 9 | #575 | **千万** | `qiānwàn` | Kata Keterangan | sepuluh juta, tentu saja | ten million, by all means, absolutely |
| 10 | #646 | **生** | `shēng` | Kata Kerja | melahirkan, untuk menghasilkan, untuk tumbuh | to give birth, to produce, to grow |
| 11 | #663 | **食物** | `shíwù` | Kata Benda | makanan | food |
| 12 | #693 | **树林** | `shùlín` | Kata Benda | hutan | woods, forest |
| 13 | #721 | **躺** | `tǎng` | Kata Kerja | berbaring | to lie down |
| 14 | #774 | **卫生** | `wèishēng` | Kata Sifat / Kata Benda | kebersihan, sanitasi; bersih, higienis | hygiene, sanitation; clean, hygienic |
| 15 | #795 | **鲜花** | `xiānhuā` | Kata Benda | bunga segar | fresh flower |
| 16 | #833 | **熊** | `xióng` | Kata Benda | beruang | bear |
| 17 | #864 | **叶子** | `yèzi` | Kata Benda | daun | Leaf |
| 18 | #869 | **一生** | `yìshēng` | Kata Benda | seumur hidup, sepanjang hidup seseorang | lifetime, all one’s life |
| 19 | #949 | **植物** | `zhíwù` | Kata Benda | tanaman, tumbuh-tumbuhan | plant, vegetation |
| 20 | #959 | **种** | `zhòng` | Kata Kerja | menanam, tumbuh | to plant, to grow |

---

### Bab 96: Hukum, Aturan & Ketertiban Umum (法律法规、制度规范与秩序)
- **Fokus & Konteks Akademis**: Membahas undang-undang, hak dan kewajiban warga, keadilan, ketertiban, kontrak, dan kepatuhan aturan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Ungkapan legal dan normatif (依法.../严禁.../有权.../承担责任).
  2. Pola pasif hukum (被依法追究责任 / 受到法律保护).
  3. Struktur 任何人都必须... / 不得... dalam teks peraturan resmi.
  4. Perbedaan 必须 (wajib mutlak), 应当 (sepatutnya), dan 严禁 (dilarang keras).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 96** (Mengenal 办公, 刀, 儿童, 法)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 96** (Mengenal 法律, 交警, 禁止, 俩)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 96** (Mengenal 剩, 世纪, 顺序, 死)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 96** (Mengenal 许多, 允许, 早餐, 正常)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 96** (Mengenal 正好, 正确, 正式, 左右)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #10 | **办公** | `bàngōng` | Kata Kerja | menangani urusan resmi, untuk bekerja | to handle official business, to work |
| 2 | #137 | **刀** | `dāo` | Kata Benda | pisau | knife |
| 3 | #184 | **儿童** | `értóng` | Kata Benda | anak | child |
| 4 | #187 | **法** | `fǎ` | Kata Benda | hukum | law |
| 5 | #188 | **法律** | `fǎlǜ` | Kata Benda | hukum | law |
| 6 | #369 | **交警** | `jiāojǐng` | Kata Benda | polisi lalu lintas | traffic police |
| 7 | #394 | **禁止** | `jìnzhǐ` | Kata Kerja | melarang | to prohibit, to forbid, to ban |
| 8 | #468 | **俩** | `liǎ` | number-classifier | dua, keduanya | two, both |
| 9 | #651 | **剩** | `shèng` | Kata Kerja | ditinggalkan, untuk tetap tinggal | to be left over, to remain |
| 10 | #672 | **世纪** | `shìjì` | Kata Benda | abad | century |
| 11 | #698 | **顺序** | `shùnxù` | Kata Benda | urutan | order, sequence |
| 12 | #703 | **死** | `sǐ` | Kata Kerja / Kata Sifat / Kata Keterangan | mati; mati, ekstrim; sangat, sampai mati | to die, to be dead; dead, extreme; extremely, to death |
| 13 | #836 | **许多** | `xǔduō` | Angka | banyak, banyak sekali | many, numerous |
| 14 | #912 | **允许** | `yǔnxǔ` | Kata Kerja | mengizinkan, memberi izin | to permit, to allow, to give permission |
| 15 | #918 | **早餐** | `zǎocān` | Kata Benda | sarapan | breakfast |
| 16 | #932 | **正常** | `zhèngcháng` | Kata Sifat | normal, teratur, tepat | normal, regular, proper |
| 17 | #933 | **正好** | `zhènghǎo` | Kata Sifat / Kata Keterangan | tepat sekali, tepat pada waktunya; secara kebetulan | exactly right, just in time; coincidentally |
| 18 | #936 | **正确** | `zhèngquè` | Kata Sifat | benar, akurat | correct, right, accurate |
| 19 | #937 | **正式** | `zhèngshì` | Kata Sifat | formal, resmi | formal, official |
| 20 | #990 | **左右** | `zuǒyòu` | Kata Benda / Kata Kerja | tentang, sekitar, kiri dan kanan; (untuk mengontrol) | about, around, left and right; (to control) |

---

### Bab 97: Isu Sosial, Kesejahteraan & Komunitas (社会民生、公益福利与社区)
- **Fokus & Konteks Akademis**: Membahas kehidupan bermasyarakat, kepedulian sosial, sukarelawan, generasi, demografi, dan kesejahteraan publik.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola dampak sosial (对社会产生了深远影响 / 引起广泛关注).
  2. Struktur 越来越多的人开始... untuk pergeseran kebiasaan masyarakat.
  3. Ungkapan kepedulian publik (伸出援手 / 奉献爱心 / 积极参与公益).
  4. Penggunaan 作为...的一员 untuk peran warga dalam komunitas.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 97** (Mengenal 抱歉, 公共, 共, 老年)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 97** (Mengenal 老是, 男性, 年底, 女性)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 97** (Mengenal 暖和, 平常, 青年, 人数)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 97** (Mengenal 少年, 社会, 脱, 响)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 97** (Mengenal 性别, 兄弟, 幽默, 周围)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #19 | **抱歉** | `bàoqiàn` | Kata Sifat | maaf, minta maaf | sorry, apologetic |
| 2 | #252 | **公共** | `gōnggòng` | Kata Sifat | umum | public, common |
| 3 | #258 | **共** | `gòng` | Kata Keterangan | bersama-sama, secara total | together, in total |
| 4 | #457 | **老年** | `lǎonián` | Kata Benda | tua | elderly |
| 5 | #458 | **老是** | `lǎoshì` | Kata Keterangan | selalu, terus-menerus | always, constantly |
| 6 | #527 | **男性** | `nánxìng` | Kata Benda | laki-laki, maskulin | male, masculine |
| 7 | #535 | **年底** | `niándǐ` | Kata Benda | akhir tahun | end of the year |
| 8 | #539 | **女性** | `nǚxìng` | Kata Benda | perempuan, feminin | female, feminine |
| 9 | #540 | **暖和** | `nuǎnhuo` | Kata Sifat / Kata Kerja | hangat; untuk pemanasan | warm; to warm up |
| 10 | #557 | **平常** | `píngcháng` | Kata Sifat / Kata Benda | biasa; biasanya | ordinary, usual; usually, ordinarily |
| 11 | #587 | **青年** | `qīngnián` | Kata Benda | pemuda, kaum muda | youth, young people |
| 12 | #611 | **人数** | `rénshù` | Kata Benda | jumlah orang | number of people |
| 13 | #638 | **少年** | `shàonián` | Kata Benda | remaja, pemuda | juvenile, teenager, youth |
| 14 | #639 | **社会** | `shèhuì` | Kata Benda | masyarakat, komunitas | society, community |
| 15 | #758 | **脱** | `tuō` | Kata Kerja | lepas landas, untuk melepaskan | to take off, to shed |
| 16 | #808 | **响** | `xiǎng` | Kata Kerja / Kata Sifat | mengeluarkan suara, berdering; keras | to make a sound, to ring; loud |
| 17 | #829 | **性别** | `xìngbié` | Kata Benda | jenis kelamin | gender, sex |
| 18 | #832 | **兄弟** | `xiōngdì` | Kata Benda | saudara laki-laki | brothers |
| 19 | #882 | **幽默** | `yōumò` | Kata Sifat | lucu | humorous |
| 20 | #963 | **周围** | `zhōuwéi` | Kata Benda | sekitar, sekitarnya | around, surrounding |

---

### Bab 98: Masalah, Risiko & Pemecahan Konflik (问题挑战、风险应对与解决)
- **Fokus & Konteks Akademis**: Membahas identifikasi masalah, krisis, konflik, risiko, penanggulangan, kompromi, dan solusi konstruktif.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola identifikasi dan solusi (针对这一问题，我们应当采取有效措施).
  2. Struktur 即使遇到...也不要... untuk ketangguhan menghadapi risiko.
  3. Verba penanganan krisis (避免/防止/克服/化解/弥补).
  4. Penggunaan 否则 / 要不然 untuk konsekuensi jika masalah diabaikan.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 98** (Mengenal 此次, 错误, 复杂, 互相)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 98** (Mengenal 坏处, 将来, 可惜, 困)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 98** (Mengenal 困难, 麻烦, 面对, 嗯)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 98** (Mengenal 弄, 晚餐, 危险, 午餐)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 98** (Mengenal 误会, 相互, 严重, 早晨)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #100 | **此次** | `cǐ cì` | Kosakata | kali ini | this time |
| 2 | #110 | **错误** | `cuòwù` | Kata Sifat / Kata Benda | salah; kesalahan | wrong, mistaken; mistake, error |
| 3 | #214 | **复杂** | `fùzá` | Kata Sifat | rumit | complicated, complex |
| 4 | #301 | **互相** | `hùxiāng` | Kata Keterangan | satu sama lain | each other |
| 5 | #304 | **坏处** | `huàichù` | Kata Benda | kerugian, bahaya | disadvantage, harm |
| 6 | #357 | **将来** | `jiānglái` | Kata Benda | masa depan | future |
| 7 | #429 | **可惜** | `kěxī` | Kata Sifat | disesalkan, disayangkan | regrettable, unfortunate, a pity |
| 8 | #445 | **困** | `kùn` | Kata Sifat / Kata Kerja | mengantuk, lelah; (menjebak, mengurung) | sleepy, tired; （to trap, to confine） |
| 9 | #446 | **困难** | `kùnnan` | Kata Sifat / Kata Benda | sulit; kesulitan, masalah | difficult, hard; difficulty, trouble |
| 10 | #494 | **麻烦** | `máfan` | Kata Sifat / Kata Kerja / Kata Benda | merepotkan, mengganggu; kerepotan, masalah | troublesome, annoying; to trouble, to bother; trouble, inconvenience |
| 11 | #509 | **面对** | `miànduì` | Kata Kerja | menghadapi, untuk menghadapi | to face, to confront |
| 12 | #534 | **嗯** | `ǹg` | Kata Seru | uh-hah, hmm | uh-huh, hmm |
| 13 | #538 | **弄** | `nòng` | Kata Kerja | melakukan, untuk menangani, untuk mengacaukan | to do, to handle, to mess with |
| 14 | #764 | **晚餐** | `wǎncān` | Kata Benda | makan malam | dinner, supper |
| 15 | #770 | **危险** | `wēixiǎn` | Kata Sifat / Kata Benda | berbahaya; bahaya | dangerous; danger |
| 16 | #785 | **午餐** | `wǔcān` | Kata Benda | makan siang | lunch |
| 17 | #786 | **误会** | `wùhuì` | Kata Kerja / Kata Benda | salah paham; salah paham | to misunderstand; misunderstanding |
| 18 | #805 | **相互** | `xiānghù` | Kata Keterangan | saling, satu sama lain | mutual, each other |
| 19 | #848 | **严重** | `yánzhòng` | Kata Sifat | serius, parah | serious, severe, grave |
| 20 | #919 | **早晨** | `zǎochen` | Kata Benda | pagi | morning |

---

### Bab 99: Perubahan, Tren & Dinamika Zaman (时代变迁、趋势发展与改革)
- **Fokus & Konteks Akademis**: Membahas transformasi sosial, inovasi zaman, tren masa depan, reformasi, dan adaptasi terhadap perubahan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pola transformasi waktu (随着时代的变迁 / 发生了翻天覆地的变化).
  2. Struktur 从...转变为... / 由...代替 untuk perubahan peran.
  3. Adverbia temporalitas tren (日益/逐步/不断/迅速).
  4. Perbandingan masa lalu dan masa kini (过去...而如今...).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 99** (Mengenal 不够, 出现, 此, 从来)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 99** (Mengenal 存, 当, 当时, 多么)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 99** (Mengenal 改, 改变, 各个, 更加)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 99** (Mengenal 继续, 来不及, 葡萄, 前后)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 99** (Mengenal 月份, 再次, 之后, 转)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #46 | **不够** | `búgòu` | Kata Kerja / Kata Keterangan | tidak cukup; tidak cukup | not enough, insufficient; not sufficiently |
| 2 | #90 | **出现** | `chūxiàn` | Kata Kerja | muncul | to appear, to emerge |
| 3 | #99 | **此** | `cǐ` | Kata Ganti | ini | this |
| 4 | #103 | **从来** | `cónglái` | Kata Keterangan | selalu, setiap saat | always, at all times |
| 5 | #108 | **存** | `cún` | Kata Kerja | menyimpan, untuk menjaga, untuk ada | to store, to keep, to exist |
| 6 | #135 | **当** | `dāng` | Kata Kerja / Kata Depan | melayani sebagai, menjadi; pada saat | to serve as, to be; at the time of |
| 7 | #136 | **当时** | `dāngshí` | Kata Benda | pada saat itu, kalau begitu | at that time, then |
| 8 | #180 | **多么** | `duōme` | Kata Keterangan | bagaimana, jadi, apa | how, so, what |
| 9 | #218 | **改** | `gǎi` | Kata Kerja | mengubah, untuk mengubah | to change, to alter |
| 10 | #219 | **改变** | `gǎibiàn` | Kata Kerja | berubah | to change |
| 11 | #246 | **各个** | `gègè` | Kata Ganti / Kata Keterangan | masing-masing, setiap; satu per satu | each, every; one by one |
| 12 | #249 | **更加** | `gèngjiā` | Kata Keterangan | lebih, bahkan lebih | more, even more |
| 13 | #332 | **继续** | `jìxù` | Kata Kerja | melanjutkan | continue |
| 14 | #450 | **来不及** | `láibují` | Kata Kerja | tidak ada cukup waktu, sudah terlambat | there’s not enough time, it’s too late |
| 15 | #559 | **葡萄** | `pútao` | Kata Benda | anggur | grape |
| 16 | #578 | **前后** | `qiánhòu` | Kata Benda | depan dan belakang, sekitar, tentang | front and back, around, about |
| 17 | #910 | **月份** | `yuèfèn` | Kata Benda | bulan | month |
| 18 | #914 | **再次** | `zàicì` | Kata Keterangan | sekali lagi | once again, once more |
| 19 | #941 | **之后** | `zhīhòu` | Kata Benda | setelah, nanti, di belakang | after, later, behind |
| 20 | #970 | **转** | `zhuǎn` | Kata Kerja | memutar, menggeser, mentransfer | to turn, to shift, to transfer |

---

### Bab 100: Perbandingan, Penilaian & Standar Mutu (比较衡量、评价标准与优劣)
- **Fokus & Konteks Akademis**: Membahas evaluasi objektif, kelebihan dan kekurangan, kriteria penilaian, kemiripan, serta perbedaan.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Struktur perbandingan lengkap (与...相比 / 比起...来 / A不如B).
  2. Pola evaluasi seimbang (既有优点，也有不足 / 利弊共存).
  3. Penggunaan 相比之下 / 相对而言 sebagai penanda kontras wacana.
  4. Kata sifat penilaian presisi (显着/突出/明显/微弱/关键).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 100** (Mengenal 等, 等到, 好好, 将)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 100** (Mengenal 棵, 另, 普通, 其次)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 100** (Mengenal 区别, 缺, 特点, 同样)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 100** (Mengenal 相比, 相同, 优点, 优秀)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 100** (Mengenal 之前, 值, 重, 准)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #147 | **等** | `děng` | Partikel / (noun / classifier) | menunggu | and so on, etc.; (class, grade; measure word) |
| 2 | #148 | **等到** | `děngdào` | Kata Depan | sampai, pada saat itu | until, by the time |
| 3 | #291 | **好好** | `hǎohǎo` | Kata Sifat / Kata Keterangan | bagus, pantas; baik, menyeluruh, serius, habis-habisan | good, nice, proper; well, thoroughly, serious, all out |
| 4 | #356 | **将** | `jiāng` | Kata Depan / Kata Keterangan | dengan, oleh (digunakan untuk memperkenalkan objek kata kerja, mirip dengan 把); akan, akan segera terjadi | with, by (used to introduce the object of a verb, similar to 把); will, shall, be about to |
| 5 | #424 | **棵** | `kē` | Satuan | kata bantu bilangan untuk pohon, tanaman, dan objek serupa lainnya | measure word for trees, plants, and other similar objects |
| 6 | #480 | **另** | `lìng` | Kata Ganti / Kata Keterangan | lainnya; (secara terpisah, sebaliknya) | other, another; (separately, otherwise) |
| 7 | #562 | **普通** | `pǔtōng` | Kata Sifat | biasa, umum | ordinary, common |
| 8 | #567 | **其次** | `qícì` | Kata Ganti | berikutnya, kedua, lalu | next, secondly, then |
| 9 | #594 | **区别** | `qūbié` | Kata Kerja / Kata Benda | perbedaan; untuk membedakan | difference; to distinguish, to differ |
| 10 | #603 | **缺** | `quē` | Kata Kerja | kekurangan | to lack, to be short of |
| 11 | #725 | **特点** | `tèdiǎn` | Kata Benda | karakteristik, fitur | characteristic, feature |
| 12 | #748 | **同样** | `tóngyàng` | Kata Sifat | sama, mirip | same, similar |
| 13 | #803 | **相比** | `xiāngbǐ` | Kata Kerja | membandingkan dengan, untuk kontras | to compare with, to contrast |
| 14 | #806 | **相同** | `xiāngtóng` | Kata Sifat | sama, identik | same, identical |
| 15 | #881 | **优点** | `yōudiǎn` | Kata Benda | keuntungan, kelebihan | advantage, merit, strong point |
| 16 | #883 | **优秀** | `yōuxiù` | Kata Sifat | luar biasa | excellent, outstanding |
| 17 | #943 | **之前** | `zhīqián` | Kata Benda | sebelumnya | before, prior to |
| 18 | #946 | **值** | `zhí` | Kata Kerja / Kata Sifat | menjadi bernilai, setara nilainya; berharga | to be worth, to be equal in value; valuable, worthwhile |
| 19 | #960 | **重** | `zhòng` | Kata Benda / Kata Sifat | bobot, kepentingan; berat, penting | weight, importance; heavy, important |
| 20 | #975 | **准** | `zhǔn` | Kata Sifat / Kata Keterangan | akurat, tepat, standar; (pasti, tentu saja) | accurate, exact, standard; (definitely, certainly) |

---

### Bab 101: Waktu, Durasi, Urutan & Momentum (时间节点、过程顺序与节奏)
- **Fokus & Konteks Akademis**: Menguasai penanda waktu presisi, durasi, urutan kronologis, frekuensi, ketepatan waktu, dan momentum aksi.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Penanda kronologi wacana (首先...其次...接着...最后...).
  2. Perbedaan adverbia temporal 曾经 (pernah), 已经 (sudah), 仍然 (masih), 终于 (akhirnya).
  3. Pola durasi dan batas waktu (自从...以来 / 直到...才... / 在...期间).
  4. Ungkapan kesegeraan dan jeda (立刻/马上/暂时/趁早/及时).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 101** (Mengenal 按时, 迟, 重, 既然)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 101** (Mengenal 竟然, 空, 来得及, 秒)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 101** (Mengenal 仍, 仍然, 提前, 同时)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 101** (Mengenal 夜, 已, 永远, 再说)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 101** (Mengenal 暂时, 之, 准时, 自)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #7 | **按时** | `ànshí` | Kata Keterangan | tepat waktu, sesuai jadwal | on time, on schedule |
| 2 | #85 | **迟** | `chí` | Kata Sifat | terlambat, tertunda | late, delayed |
| 3 | #86 | **重** | `chóng` | Kata Keterangan / Kata Kerja | lagi, sekali lagi; (mengulangi) | again, once more; (to repeat) |
| 4 | #330 | **既然** | `jìrán` | Kata Sambung | sejak | since |
| 5 | #404 | **竟然** | `jìngrán` | Kata Keterangan | mendadak | unexpectedly |
| 6 | #439 | **空** | `kòng` | Kata Kerja / Kata Sifat / Kata Benda | membiarkan dalam keadaan kosong, meluangkan waktu; kosong, bebas, tidak berpenghuni; waktu luang, ruang kosong | to leave empty, to make time, to free up; empty, free, unoccupied; free time, empty space |
| 7 | #451 | **来得及** | `láidejí` | Kata Kerja | masih ada waktu, bisa datang tepat waktu | there’s still time, can make it in time |
| 8 | #511 | **秒** | `miǎo` | Satuan | kedua, satuan waktu | second, unit of time |
| 9 | #616 | **仍** | `réng` | Kata Keterangan | masih belum | still, yet |
| 10 | #617 | **仍然** | `réngrán` | Kata Keterangan | masih belum | still, yet |
| 11 | #730 | **提前** | `tíqián` | Kata Kerja | maju, untuk naik, untuk melakukan sesuatu sebelumnya | to advance, to move up, to do something ahead of time |
| 12 | #747 | **同时** | `tóngshí` | Kata Benda / Kata Sambung | pada saat yang sama; sementara itu, terlebih lagi | at the same time; meanwhile, moreover |
| 13 | #862 | **夜** | `yè` | Kata Benda / Satuan | malam; kata bantu bilangan untuk segmen malam | night; measure word for segments of the night |
| 14 | #866 | **已** | `yǐ` | Kata Keterangan | sudah | already |
| 15 | #878 | **永远** | `yǒngyuǎn` | Kata Keterangan / Kata Benda | selamanya, selalu; keabadian, selamanya | forever, always; eternity, forever |
| 16 | #915 | **再说** | `zàishuō` | Kata Kerja / Kata Sambung | menunda, untuk menunda; selain itu, terlebih lagi | to put off, to postpone; besides, moreover |
| 17 | #916 | **暂时** | `zànshí` | Kata Sifat | sementara, untuk saat ini | temporary, for the time being |
| 18 | #938 | **之** | `zhī` | Partikel | kata bantu (klasik) | auxiliary word (classical) |
| 19 | #977 | **准时** | `zhǔnshí` | Kata Sifat | tepat waktu | on time, punctual |
| 20 | #980 | **自** | `zì` | Kata Depan | dari, sejak itu, diri sendiri | from, since, oneself |

---

### Bab 102: Kuantitas, Satuan Penggolong & Proporsi (数量计量、量词搭配与比例)
- **Fokus & Konteks Akademis**: Menguasai kata penggolong HSK 4, satuan ukur, pecahan, persentase, estimasi jumlah, dan skala kuantitatif.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Pemakaian kata penggolong khusus HSK 4 (份/批/趟/顿/颗/场/幅/项/届).
  2. Struktur proporsi dan perkiraan (大约/左右/以上/以下/百分之/几倍).
  3. Pola kecukupan dan kekurangan (足够.../缺乏.../远远不够).
  4. Penggunaan kata bilangan bertingkat dan kelipatan dalam data.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 102** (Mengenal 倍, 部, 场, 顿)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 102** (Mengenal 份, 公里, 够, 克)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 102** (Mengenal 列, 排, 篇, 片)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 102** (Mengenal 千克, 首, 数, 算)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 102** (Mengenal 趟, 约, 整个, 座)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #23 | **倍** | `bèi` | Satuan | mengukur arti kata kali, -lipat | measure word meaning times, -fold |
| 2 | #50 | **部** | `bù` | Kata Benda / Satuan | departemen, bagian; kata bantu bilangan untuk buku, mesin, dll. | department, part; measure word for books, machines, etc. |
| 3 | #73 | **场** | `chǎng` | Satuan | kata bantu bilangan untuk acara, pertunjukan, dll. | measure word for events, performances, etc. |
| 4 | #179 | **顿** | `dùn` | Satuan / Kata Kerja | kata bantu bilangan untuk makanan, memarahi; (untuk jeda) | measure word for meals, scolding; (to pause) |
| 5 | #203 | **份** | `fèn` | Satuan | ukur kata untuk salinan, bagikan | measure word for copies, shares |
| 6 | #254 | **公里** | `gōnglǐ` | Satuan | kilometer | kilometer |
| 7 | #260 | **够** | `gòu` | Kata Kerja / Kata Keterangan | cukup; cukup | enough; sufficiently |
| 8 | #430 | **克** | `kè` | Satuan | gram | gram |
| 9 | #475 | **列** | `liè` | Kata Kerja / Satuan | mengatur dalam satu baris, untuk membuat daftar; kata bantu bilangan untuk baris atau garis | to arrange in a row, to list; measure word for rows or lines |
| 10 | #543 | **排** | `pái` | Kata Kerja / Kata Benda / Satuan | berbaris, untuk mengatur; baris, garis; kata bantu bilangan demi baris | to line up, to arrange; row, line; measure word for rows |
| 11 | #554 | **篇** | `piān` | Kata Benda / Satuan | kata bantu bilangan untuk esai, artikel, makalah; potongan, lembaran | measure word for essays, articles, papers; piece, sheet |
| 12 | #555 | **片** | `piàn` | Kata Benda / Satuan | potongan, irisan, area; kata bantu bilangan untuk benda datar | piece, slice, area; measure word for flat objects |
| 13 | #574 | **千克** | `qiānkè` | Satuan | kilogram | kilogram |
| 14 | #681 | **首** | `shǒu` | Satuan | kata bantu bilangan untuk lagu, puisi, dll. | measure word for songs, poems, etc. |
| 15 | #691 | **数** | `shù` | Kata Benda / Angka | nomor, gambar; beberapa | number, figure; several, a few |
| 16 | #708 | **算** | `suàn` | Kata Kerja / Kata Keterangan | menghitung; akhirnya dipertimbangkan | to calculate, to count; considered, at last |
| 17 | #722 | **趟** | `tàng` | Satuan | kata bantu bilangan untuk perjalanan, perjalanan | measure word for trips, journeys |
| 18 | #906 | **约** | `yuē` | Kata Kerja / Kata Keterangan | membuat janji, untuk mengatur; tentang, kira-kira | to make an appointment, to arrange; about, approximately |
| 19 | #929 | **整个** | `zhěnggè` | Kata Sifat | keseluruhan, semua | whole, entire, all |
| 20 | #991 | **座** | `zuò` | Kata Benda / Satuan | tempat duduk, tempat; kata bantu bilangan untuk kursi | seat, place; measure word for seats |

---

### Bab 103: Kausalitas, Syarat & Hubungan Logis (因果条件、转折递进与逻辑)
- **Fokus & Konteks Akademis**: Menguasai konjungsi kompleks, kalimat majemuk bertingkat, hubungan sebab-akibat, konsesif, dan syarat logis.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Kalimat majemuk konsesif (尽管...还是... / 即使...也... / 既然...就...).
  2. Pola kausalitas formal (由于...因此... / 之所以...是因为...).
  3. Konjungsi korelatif bertingkat (不仅...而且... / 宁可...也不... / 与其...不如...).
  4. Kata depan rujukan dan tujuan (根据/按照/为了/以免/关于/对于).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 103** (Mengenal 按, 并且, 不过, 不管)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 103** (Mengenal 不光, 此外, 对于, 而)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 103** (Mengenal 否则, 管, 即使, 既)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 103** (Mengenal 尽管, 另外, 却, 然而)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 103** (Mengenal 要是, 由, 由于, 于是)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #6 | **按** | `àn` | Kata Kerja / Kata Depan | menekan, untuk mendorong; menurut | to press, to push; according to |
| 2 | #40 | **并且** | `bìngqiě` | Kata Sambung | dan, terlebih lagi, lebih jauh lagi | and, moreover, furthermore |
| 3 | #47 | **不过** | `búguò` | Kata Sambung / Kata Keterangan | tapi, bagaimanapun; (hanya saja) | but, however; (only, merely) |
| 4 | #53 | **不管** | `bùguǎn` | Kata Sambung | tidak masalah, terlepas dari itu | no matter, regardless of |
| 5 | #54 | **不光** | `bùguāng` | Kata Keterangan / Kata Sambung | tidak hanya; tidak hanya… (tetapi juga) | not only; not only… (but also) |
| 6 | #101 | **此外** | `cǐwài` | Kata Sambung | selain itu, terlebih lagi | besides, in addition, moreover |
| 7 | #176 | **对于** | `duìyú` | Kata Depan | mengenai | regarding, concerning |
| 8 | #183 | **而** | `ér` | Kata Sambung | tapi, dan, belum | but, and, yet |
| 9 | #206 | **否则** | `fǒuzé` | Kata Sambung | jika tidak | otherwise, if not |
| 10 | #272 | **管** | `guǎn` | Kata Kerja / (noun / classifier) | mengendalikan, mengelola, peduli, mengganggu; (pipa, tabung); (kata bantu bilangan untuk benda berbentuk tabung) | control, manage, care about, bother with; (pipe, tube); (measure word for tubular objects) |
| 11 | #326 | **即使** | `jíshǐ` | Kata Sambung | meskipun | even if |
| 12 | #327 | **既** | `jì` | Kata Keterangan / Kata Sambung | sudah, sejak; keduanya … dan …, serta (digunakan dalam pola 既…又/也…) | already, since; both … and …, as well as (used in the pattern 既…又/也…) |
| 13 | #389 | **尽管** | `jǐnguǎn` | Kata Keterangan / Kata Sambung | jangan ragu, jangan ragu (sering dalam pola 尽管 + kata kerja); meskipun | feel free to, not hesitate to (often in the pattern 尽管 + verb); although, even though, despite |
| 14 | #481 | **另外** | `lìngwài` | Kata Ganti / Kata Keterangan / Kata Sambung | lainnya, yang lain; selain itu; selain itu, lebih jauh lagi | other, else; in addition, moreover; besides, furthermore |
| 15 | #606 | **却** | `què` | Kata Keterangan | tapi, namun, bagaimanapun juga | but, yet, however |
| 16 | #608 | **然而** | `rán’ér` | Kata Sambung | namun, tapi | however, but |
| 17 | #859 | **要是** | `yàoshi` | Kata Sambung | jika, misalkan | if, suppose |
| 18 | #884 | **由** | `yóu` | Kata Depan | oleh, melalui, dari, karena | by, through, from, because of |
| 19 | #888 | **由于** | `yóuyú` | Kata Depan / Kata Sambung | karena; karena | because of, due to; owing to |
| 20 | #896 | **于是** | `yúshì` | Kata Sambung | oleh karena itu, demikian | therefore, hence, so |

---

### Bab 104: Modalitas, Derajat Penegasan & Nuansa Tutur (语气副词、程度表达与情态)
- **Fokus & Konteks Akademis**: Menguasai adverbia modal, derajat kepastian, penegasan retoris, perkiraan, dan nuansa pragmatis penutur asli.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Nuansa adverbia modal terduga vs tak terduga (果然 vs 竟然/居然).
  2. Penegasan retoris dan penyelidikan (难道...吗 / 到底 / 究竟 / 何必).
  3. Derajat kepastian dan perkiraan (肯定/未必/恐怕/大概/似乎/简直).
  4. Partikel akhir dan penanda ringkasan wacana (总之/反正/其实/说白了).
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 104** (Mengenal 并, 差点儿, 底, 光)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 104** (Mengenal 仅, 仅仅, 究竟, 就是)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 104** (Mengenal 肯定, 恐怕, 全, 确实)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 104** (Mengenal 稍, 十分, 实际上, 完全)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 104** (Mengenal 也许, 尤其, 真正, 自然)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #39 | **并** | `bìng` | Kata Kerja / Kata Keterangan / Kata Sambung | menggabungkan, untuk menggabungkan; sebenarnya, memang; dan juga | to combine, to merge; actually, indeed; and, also |
| 2 | #70 | **差点儿** | `chàdiǎnr` | Kata Sifat / Kata Keterangan | miskin, tidak cukup baik; hampir | poor, not good enough; almost, nearly |
| 3 | #153 | **底** | `dǐ` | Kata Benda | bawah, alas | bottom, base |
| 4 | #274 | **光** | `guāng` | Kata Benda / Kata Sifat / Kata Kerja / Kata Keterangan | ringan, halus, berkilau, habis dipakai; telanjang, menyingkapkan; hanya, sekedar, semata-mata | light, rayl smooth, shiny, used up; bare, expose; only, merely, solely |
| 5 | #388 | **仅** | `jǐn` | Kata Keterangan | hanya, sekedar, semata-mata | only, merely, solely |
| 6 | #390 | **仅仅** | `jǐnjǐn` | Kata Keterangan | hanya, nyaris, sederhana | only, merely, barely, simply |
| 7 | #407 | **究竟** | `jiūjìng` | Kata Keterangan / Kata Benda | sebenarnya, tepatnya, bagaimanapun juga (digunakan untuk penekanan dalam pertanyaan); hasilnya, rincian suatu situasi | actually, exactly, after all (used for emphasis in questions); the outcome, the details of a situation |
| 8 | #408 | **就是** | `jiùshì` | Partikel / Kata Keterangan / Kata Sambung | tepat, tepat (digunakan untuk penekanan); hanya, sekedar, sederhana; bahkan jika, bahkan (seperti dalam 就是…也…) | precisely, exactly (used for emphasis); only, merely, simply; even if, even (as in 就是…也…) |
| 9 | #435 | **肯定** | `kěndìng` | Kata Kerja / Kata Sifat / Kata Keterangan | memastikan, untuk memastikan, untuk menegaskan; positif, afirmatif, pasti; pastinya | to be certain, to be sure, to affirm; positive, affirmative, definite; surely, certainly, definitely |
| 10 | #438 | **恐怕** | `kǒngpà` | Kata Kerja / Kata Keterangan | takut; Aku takut, mungkin | to fear, to be afraid; I’m afraid, perhaps, maybe |
| 11 | #598 | **全** | `quán` | Kata Sifat / Kata Keterangan | keseluruhan; sepenuhnya, seluruhnya | whole, entire; completely, entirely |
| 12 | #607 | **确实** | `quèshí` | Kata Keterangan | memang, sungguh | indeed, really |
| 13 | #633 | **稍** | `shāo` | Kata Keterangan | sedikit | a little, slightly |
| 14 | #657 | **十分** | `shífēn` | Kata Keterangan | sangat, sepenuhnya | very, extremely, fully |
| 15 | #660 | **实际上** | `shíjìshàng` | Kata Keterangan | sebenarnya | actually, in fact |
| 16 | #762 | **完全** | `wánquán` | Kata Sifat / Kata Keterangan | lengkap, total; sepenuhnya, tentu saja | complete, total; completely, absolutely |
| 17 | #861 | **也许** | `yěxǔ` | Kata Keterangan | mungkin | maybe, perhaps |
| 18 | #886 | **尤其** | `yóuqí` | Kata Keterangan | khususnya | especially, particularly |
| 19 | #927 | **真正** | `zhēnzhèng` | Kata Sifat / Kata Keterangan | benar, asli; sungguh, tentu saja | true, genuine; truly, indeed |
| 20 | #981 | **自然** | `zìrán` | Kata Benda / Kata Sifat / Kata Keterangan | alam; alami; tentu saja | nature; natural; naturally, of course |

---

### Bab 105: Grand Sintesis HSK 4: Wacana Akademik & Evaluasi Akhir (高阶融通、篇章综合与终极测评)
- **Fokus & Konteks Akademis**: Mengintegrasikan seluruh 1.000 kosakata New HSK 4 dalam wacana analitis, abstraksi konsep, dan evaluasi komprehensif tingkat menengah-atas.
- **Struktur Tata Bahasa Inti (Grammar Points)**:
  1. Integrasi wacana multi-paragraf (总而言之 / 综上所述 / 从整体来看).
  2. Struktur analisis faktor dan aspek (从...方面来看 / 受到多种因素的影响).
  3. Sintesis pola kalimat kompleks HSK 4 (把/被/连...都.../越...越.../只有...才...).
  4. Evaluasi komprehensif 1.000 kosakata resmi New HSK 4 siap menuju HSK 5.
- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)
- **Rincian Pembagian Stage**:
  - **Stage 1: Fondasi Kosakata Inti Bab 105** (Mengenal 啊, 不必, 不得不, 不仅)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 2: Ekspansi Konteks & Kolokasi Bab 105** (Mengenal 基本, 目的, 偶尔, 情况)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 3: Aplikasi Kalimat & Wacana Bab 105** (Mengenal 全部, 全都, 甚至, 使)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 4: Pendalaman Nuansa & Struktur Bab 105** (Mengenal 是否, 细, 夜晚, 因此)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
  - **Stage 5: Sintesis & Evaluasi Akhir Bab 105** (Mengenal 与, 整, 总结, 作用)
    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)
    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)
- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:

| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |
|:---:|:---:|:---:|:---|:---|:---|:---|
| 1 | #1 | **啊** | `ā` | Kata Seru | kata seru (ah/oh) | ah, oh |
| 2 | #43 | **不必** | `búbì` | Kata Keterangan | tidak perlu | need not, not necessary |
| 3 | #51 | **不得不** | `bùdébù` | Kata Keterangan | harus, tidak bisa tidak | have to, cannot but |
| 4 | #55 | **不仅** | `bùjǐn` | Kata Sambung | tidak hanya | not only |
| 5 | #319 | **基本** | `jīběn` | Kata Sifat / Kata Keterangan | mendasar, esensial; pada dasarnya, secara keseluruhan | basic, fundamental, essential; basically, essentially, on the whole |
| 6 | #518 | **目的** | `mùdì` | Kata Benda | maksud, tujuan, sasaran | purpose, aim, goal |
| 7 | #541 | **偶尔** | `ǒu’ěr` | Kata Keterangan / Kata Sifat | kadang-kadang; sesekali | occasionally, sometimes; occasional |
| 8 | #589 | **情况** | `qíngkuàng` | Kata Benda | situasi, keadaan | situation, circumstance |
| 9 | #599 | **全部** | `quánbù` | Kata Benda | semuanya | all, the whole thing |
| 10 | #600 | **全都** | `quándōu` | Kata Keterangan | semuanya, seluruhnya | all, entirely |
| 11 | #645 | **甚至** | `shènzhì` | Kata Sambung | bahkan, sebanyak itu | even, so much as that |
| 12 | #666 | **使** | `shǐ` | Kata Kerja | membuat, menyebabkan, menggunakan | to make, to cause, to use |
| 13 | #670 | **是否** | `shìfǒu` | Kata Keterangan | apakah atau tidak, jika | whether or not, if |
| 14 | #791 | **细** | `xì` | Kata Sifat | tipis, halus, detail | thin, fine, detailed |
| 15 | #863 | **夜晚** | `yèwǎn` | Kata Benda | malam | night, evening |
| 16 | #871 | **因此** | `yīncǐ` | Kata Sambung | karena itu | therefore |
| 17 | #897 | **与** | `yǔ` | Kata Depan / Kata Sambung | dengan, dan | with, and |
| 18 | #928 | **整** | `zhěng` | Kata Sifat | utuh, lengkap | whole, complete, entire |
| 19 | #985 | **总结** | `zǒngjié` | Kata Kerja / Kata Benda | meringkas, untuk menyimpulkan; ringkasan | to summarize, to sum up; summary |
| 20 | #999 | **作用** | `zuòyòng` | Kata Benda / Kata Kerja | fungsi, peran; (untuk melayani sebagai, untuk memainkan peran) | function, role; (to serve as, to play a role) |

---

## 4. Panduan Implementasi & Validasi Otomatis HSK 4

### 4.1. Distribusi Tipe Soal (10 Soal per Part)
Setiap Part memuat 10 soal interaktif bergradasi kognitif sesuai pola HaloHanzi:
1. **Soal 1 & 7 (`PICTURE_CHOICE`)**: Mencocokkan kosakata target dengan ilustrasi kartun 2D (`art_*.webp`) atau ikon semantik 1:1 (Rule 13 & Rule 14).
2. **Soal 2 & 9 (`SENTENCE_BUILDER`)**: Menyusun kalimat HSK 4 dengan chip `Hanzi:Pinyin` berasio 1:1 tanpa pemotongan karakter (Rule 16).
3. **Soal 3 & 10 (`MATCH_PAIRS`)**: Mencocokkan 4 pasangan Hanzi, Pinyin, dan arti Indonesia secara ringkas.
4. **Soal 4 & 8 (`PINYIN_KEYBOARD`)**: Mengetik pinyin presisi tanpa tanda nada dengan tombol karakter yang mencukupi.
5. **Soal 5 (`SENTENCE_BUILDER` Listening — *"Apa yang Anda dengar?"*)**: Wajib `illustrationRes = 0` (Rule 10) dan simetri token 1:1 (Rule 16).
6. **Soal 6 (`SENTENCE_CHOICE`)**: Memilih terjemahan kalimat paling tepat dengan 3 opsi berformat `Pinyin\nHanzi` yang simetris 1:1.

### 4.2. Registrasi Kurikulum & Pembagian Paralel
- Seluruh 50 unit HSK 4 akan didaftarkan secara modular pada `Hsk4UnitsData.kt` (unit `unit_56` s/d `unit_105`, `level = "Level {N} (HSK 4)"`) dan dihubungkan ke `LearningRepository.units` serta filter HSK 4 pada `HomeScreen.kt`.
- Validasi otomatis cakupan 1.000 kosakata dijalankan melalui `python3 tools/check_hsk4_words.py`, dilengkapi verifikasi kontrak per bab `tools/verify_bab{N}_contract.py` serta `./gradlew compileDebugKotlin testDebugUnitTest`.
