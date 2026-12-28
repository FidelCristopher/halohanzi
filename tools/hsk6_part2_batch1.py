#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 1 (Bab 231-235)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH1 = [
    {
        "unitNumber": 231,
        "hskLevel": 6,
        "title": "Transportasi Canggih, Penerbangan & Logistik Global",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Pelabuhan, Penerbangan & Truk",
                "words": [
                    {"hanzi": "港口", "pinyin": "gǎngkǒu", "indo": "pelabuhan"},
                    {"hanzi": "航空", "pinyin": "hángkōng", "indo": "penerbangan"},
                    {"hanzi": "货车", "pinyin": "huòchē", "indo": "truk barang"},
                ],
                "part1Sentences": [
                    {"hanzi": "这座 港口 每天 都 有 很多 货船", "pinyin": "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán", "indo": "Pelabuhan ini setiap hari kedatangan banyak kapal barang."},
                    {"hanzi": "现在 航空 物流 越来越 方便 了", "pinyin": "Xiànzài hángkōng wùliú yuèláiyuè fāngbiàn le", "indo": "Sekarang logistik penerbangan semakin praktis."},
                ],
                "part2Sentences": [
                    {"hanzi": "那 辆 货车 正 往 港口 开 去", "pinyin": "Nà liàng huòchē zhèng wǎng gǎngkǒu kāi qù", "indo": "Truk barang itu sedang melaju menuju pelabuhan."},
                    {"hanzi": "他 在 一家 航空 公司 工作", "pinyin": "Tā zài yìjiā hángkōng gōngsī gōngzuò", "indo": "Dia bekerja di sebuah perusahaan penerbangan."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Praktis, Lancar & Cepat",
                "words": [
                    {"hanzi": "便捷", "pinyin": "biànjié", "indo": "praktis dan cepat"},
                    {"hanzi": "畅通", "pinyin": "chàngtōng", "indo": "lancar tanpa hambatan"},
                    {"hanzi": "快捷", "pinyin": "kuàijié", "indo": "cepat dan efisien"},
                ],
                "part1Sentences": [
                    {"hanzi": "坐 高铁 去 机场 非常 便捷", "pinyin": "Zuò gāotiě qù jīchǎng fēicháng biànjié", "indo": "Naik kereta cepat ke bandara sangat praktis dan cepat."},
                    {"hanzi": "今天 早上 高速 公路 一路 畅通", "pinyin": "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng", "indo": "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan."},
                ],
                "part2Sentences": [
                    {"hanzi": "网上 订 机票 既 省时 又 快捷", "pinyin": "Wǎngshàng dìng jīpiào jì shěngshí yòu kuàijié", "indo": "Memesan tiket pesawat secara daring hemat waktu dan cepat."},
                    {"hanzi": "新 地铁 开通 后 出行 更 便捷", "pinyin": "Xīn dìtiě kāitōng hòu chūxíng gèng biànjié", "indo": "Setelah kereta bawah tanah baru dibuka, bepergian jadi lebih praktis."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Kondisi & Permukaan Jalan",
                "words": [
                    {"hanzi": "路况", "pinyin": "lùkuàng", "indo": "kondisi jalan"},
                    {"hanzi": "路面", "pinyin": "lùmiàn", "indo": "permukaan jalan"},
                    {"hanzi": "赶忙", "pinyin": "gǎnmáng", "indo": "buru-buru"},
                ],
                "part1Sentences": [
                    {"hanzi": "出门 前 记得 先 看看 路况", "pinyin": "Chūmén qián jìde xiān kànkan lùkuàng", "indo": "Sebelum keluar rumah, ingat cek kondisi jalan dulu."},
                    {"hanzi": "下 完 雨 后 路面 有点 滑", "pinyin": "Xià wán yǔ hòu lùmiàn yǒudiǎn huá", "indo": "Setelah hujan reda, permukaan jalan agak licin."},
                ],
                "part2Sentences": [
                    {"hanzi": "听说 要 堵车 他 赶忙 出门 了", "pinyin": "Tīngshuō yào dǔchē tā gǎnmáng chūmén le", "indo": "Mendengar akan macet, dia buru-buru keluar rumah."},
                    {"hanzi": "雨天 开车 一定要 注意 路面 安全", "pinyin": "Yǔtiān kāichē yídìngyào zhùyì lùmiàn ānquán", "indo": "Saat menyetir di hari hujan, harus perhatikan keamanan permukaan jalan."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Pengangkutan & Operasional",
                "words": [
                    {"hanzi": "运送", "pinyin": "yùnsòng", "indo": "mengangkut"},
                    {"hanzi": "运行", "pinyin": "yùnxíng", "indo": "beroperasi"},
                    {"hanzi": "流通", "pinyin": "liútōng", "indo": "beredar"},
                ],
                "part1Sentences": [
                    {"hanzi": "这 批 水果 连夜 运送 到 市场", "pinyin": "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng", "indo": "Buah-buahan ini diangkut semalaman ke pasar."},
                    {"hanzi": "地铁 系统 今天 运行 非常 稳定", "pinyin": "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng", "indo": "Sistem kereta bawah tanah hari ini beroperasi sangat stabil."},
                ],
                "part2Sentences": [
                    {"hanzi": "商品 流通 加快 让 购物 更 方便", "pinyin": "Shāngpǐn liútōng jiākuài ràng gòuwù gèng fāngbiàn", "indo": "Peredaran barang yang makin cepat membuat belanja lebih mudah."},
                    {"hanzi": "新 线路 从 下个月 开始 正式 运行", "pinyin": "Xīn xiànlù cóng xiàgèyuè kāishǐ zhèngshì yùnxíng", "indo": "Rute baru mulai resmi beroperasi bulan depan."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Komunikasi & Percakapan",
                "words": [
                    {"hanzi": "通话", "pinyin": "tōnghuà", "indo": "berbicara di telepon"},
                    {"hanzi": "通讯", "pinyin": "tōngxùn", "indo": "komunikasi"},
                    {"hanzi": "交谈", "pinyin": "jiāotán", "indo": "berbincang"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 刚才 和 司机 通话 了 五分钟", "pinyin": "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng", "indo": "Saya barusan berbicara di telepon dengan sopir selama lima menit."},
                    {"hanzi": "山区 的 手机 通讯 信号 变 好 了", "pinyin": "Shānqū de shǒujī tōngxùn xìnhào biàn hǎo le", "indo": "Sinyal komunikasi ponsel di daerah pegunungan sudah membaik."},
                ],
                "part2Sentences": [
                    {"hanzi": "我们 在 候机室 里 愉快 地 交谈", "pinyin": "Wǒmen zài hòujīshì lǐ yúkuài de jiāotán", "indo": "Kami berbincang dengan santai di ruang tunggu bandara."},
                    {"hanzi": "航班 延误 时 请 保持 通讯 畅通", "pinyin": "Hángbān yánwù shí qǐng bǎochí tōngxùn chàngtōng", "indo": "Saat penerbangan tertunda, mohon jaga komunikasi tetap lancar."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Toserba, Mata Uang & Stok",
                "words": [
                    {"hanzi": "百货", "pinyin": "bǎihuò", "indo": "toko serba ada"},
                    {"hanzi": "货币", "pinyin": "huòbì", "indo": "mata uang"},
                    {"hanzi": "现货", "pinyin": "xiànhuò", "indo": "stok siap kirim"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 我 想 去 百货 商场 逛逛", "pinyin": "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang", "indo": "Akhir pekan saya ingin jalan-jalan ke toko serba ada."},
                    {"hanzi": "出国 旅游 前 要 换 点 当地 货币", "pinyin": "Chūguó lǚyóu qián yào huàn diǎn dāngdì huòbì", "indo": "Sebelum wisata ke luar negeri, perlu menukar sedikit mata uang lokal."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 款 耳机 店里 现在 有 现货", "pinyin": "Zhè kuǎn ěrjī diànlǐ xiànzài yǒu xiànhuò", "indo": "Headset model ini sekarang tersedia stok siap kirim di toko."},
                    {"hanzi": "不同 国家 使用 的 货币 不 一样", "pinyin": "Bùtóng guójiā shǐyòng de huòbì bù yíyàng", "indo": "Mata uang yang digunakan di setiap negara berbeda-beda."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Boneka & Kemunculan Baru",
                "words": [
                    {"hanzi": "娃娃", "pinyin": "wáwa", "indo": "boneka"},
                    {"hanzi": "涌现", "pinyin": "yǒngxiàn", "indo": "bermunculan"},
                ],
                "part1Sentences": [
                    {"hanzi": "妹妹 抱着 她 最 喜欢 的 布 娃娃", "pinyin": "Mèimei bàozhe tā zuì xǐhuan de bù wáwa", "indo": "Adik perempuan memeluk boneka kain kesukaannya."},
                    {"hanzi": "这几年 涌现 了 很多 新 物流 公司", "pinyin": "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī", "indo": "Beberapa tahun ini bermunculan banyak perusahaan logistik baru."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 从 机场 给 女儿 带回 一个 娃娃", "pinyin": "Tā cóng jīchǎng gěi nǚ'ér dàihuí yígè wáwa", "indo": "Dia membawakan sebuah boneka dari bandara untuk putrinya."},
                    {"hanzi": "科技 领域 不断 涌现 优秀 人才", "pinyin": "Kējì lǐngyù búduàn yǒngxiàn yōuxiù réncái", "indo": "Bidang teknologi terus memunculkan talenta-talenta unggul."},
                ],
            },
        ],
    },
    {
        "unitNumber": 232,
        "hskLevel": 6,
        "title": "Manufaktur, Otomasi, Bahan Baku & Standar Industri",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Tekstur, Bahan Mentah & Bahan Baku",
                "words": [
                    {"hanzi": "材质", "pinyin": "cáizhì", "indo": "bahan dan tekstur"},
                    {"hanzi": "原材料", "pinyin": "yuáncáiliào", "indo": "bahan mentah"},
                    {"hanzi": "原料", "pinyin": "yuánliào", "indo": "bahan baku"},
                ],
                "part1Sentences": [
                    {"hanzi": "这件 外套 的 材质 摸起来 很 舒服", "pinyin": "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu", "indo": "Bahan jaket ini terasa sangat nyaman saat disentuh."},
                    {"hanzi": "工厂 每天 需要 大量 优质 原材料", "pinyin": "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào", "indo": "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas."},
                ],
                "part2Sentences": [
                    {"hanzi": "做 面包 的 原料 必须 保持 新鲜", "pinyin": "Zuò miànbāo de yuánliào bìxū bǎochí xīnxiān", "indo": "Bahan baku membuat roti harus tetap segar."},
                    {"hanzi": "杯子 的 材质 很 轻 而且 耐热", "pinyin": "Bēizi de cáizhì hěn qīng érqiě nàirè", "indo": "Bahan gelas ini sangat ringan dan tahan panas."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Prosedur, Alur & Sistem",
                "words": [
                    {"hanzi": "工序", "pinyin": "gōngxù", "indo": "tahap pengerjaan"},
                    {"hanzi": "流程", "pinyin": "liúchéng", "indo": "alur kerja"},
                    {"hanzi": "体系", "pinyin": "tǐxì", "indo": "sistem"},
                ],
                "part1Sentences": [
                    {"hanzi": "每 一 道 工序 都 要 严格 检查", "pinyin": "Měi yí dào gōngxù dōu yào yángé jiǎnchá", "indo": "Setiap tahap pengerjaan harus diperiksa dengan ketat."},
                    {"hanzi": "简化 流程 后 工作 效率 提高 了", "pinyin": "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le", "indo": "Setelah alur kerja disederhanakan, efisiensi kerja meningkat."},
                ],
                "part2Sentences": [
                    {"hanzi": "公司 建立 了 完善 的 质量 体系", "pinyin": "Gōngsī jiànlì le wánshàn de zhìliàng tǐxì", "indo": "Perusahaan membangun sistem kualitas yang lengkap."},
                    {"hanzi": "请 按照 流程 提交 你 的 申请", "pinyin": "Qǐng ànzhào liúchéng tíjiāo nǐ de shēnqǐng", "indo": "Silakan ajukan permohonan Anda sesuai alur kerja."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Sintesis, Produksi & Menambahkan",
                "words": [
                    {"hanzi": "合成", "pinyin": "héchéng", "indo": "menyusun / sintesis"},
                    {"hanzi": "生成", "pinyin": "shēngchéng", "indo": "menghasilkan"},
                    {"hanzi": "添加", "pinyin": "tiānjiā", "indo": "menambahkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这 种 新 材料 是 人工 合成 的", "pinyin": "Zhè zhǒng xīn cáiliào shì réngōng héchéng de", "indo": "Bahan baru ini dibuat secara sintesis buatan."},
                    {"hanzi": "软件 可以 自动 生成 详细 的 报告", "pinyin": "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào", "indo": "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis."},
                ],
                "part2Sentences": [
                    {"hanzi": "请 不要 在 饮料 里 添加 太多 糖", "pinyin": "Qǐng búyào zài yǐnliào lǐ tiānjiā tàiduō táng", "indo": "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman."},
                    {"hanzi": "系统 几 秒钟 就 生成 了 订单", "pinyin": "Xìtǒng jǐ miǎozhōng jiù shēngchéng le dìngdān", "indo": "Sistem menghasilkan pesanan hanya dalam beberapa detik."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Kapasitas, Seri & Manufaktur",
                "words": [
                    {"hanzi": "容量", "pinyin": "róngliàng", "indo": "kapasitas"},
                    {"hanzi": "系列", "pinyin": "xìliè", "indo": "seri"},
                    {"hanzi": "制", "pinyin": "zhì", "indo": "memproduksi"},
                ],
                "part1Sentences": [
                    {"hanzi": "这部 新 手机 的 电池 容量 很 大", "pinyin": "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà", "indo": "Kapasitas baterai ponsel baru ini sangat besar."},
                    {"hanzi": "品牌 推出 了 一 系列 环保 产品", "pinyin": "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn", "indo": "Merek tersebut meluncurkan satu seri produk ramah lingkungan."},
                ],
                "part2Sentences": [
                    {"hanzi": "这把 椅子 是 用 竹子 制成 的", "pinyin": "Zhèbǎ yǐzi shì yòng zhúzi zhìchéng de", "indo": "Kursi ini diproduksi menggunakan bahan bambu."},
                    {"hanzi": "硬盘 容量 不够 了 得 清理 文件", "pinyin": "Yìngpán róngliàng búgòu le děi qīnglǐ wénjiàn", "indo": "Kapasitas hard disk sudah tidak cukup, harus membersihkan berkas."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menutupi, Berlipat Ganda & Asli",
                "words": [
                    {"hanzi": "覆盖", "pinyin": "fùgài", "indo": "menutupi"},
                    {"hanzi": "加倍", "pinyin": "jiābèi", "indo": "berlipat ganda"},
                    {"hanzi": "原始", "pinyin": "yuánshǐ", "indo": "asli / awal"},
                ],
                "part1Sentences": [
                    {"hanzi": "白雪 覆盖 了 整个 小 村庄", "pinyin": "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng", "indo": "Salju putih menutupi seluruh desa kecil itu."},
                    {"hanzi": "快 考试 了 他 加倍 努力 复习", "pinyin": "Kuài kǎoshì le tā jiābèi nǔlì fùxí", "indo": "Ujian sudah dekat, dia belajar lebih giat berlipat ganda."},
                ],
                "part2Sentences": [
                    {"hanzi": "请 保存 好 这 份 原始 数据", "pinyin": "Qǐng bǎocún hǎo zhè fèn yuánshǐ shùjù", "indo": "Mohon simpan data asli ini dengan baik."},
                    {"hanzi": "无线 网络 已经 覆盖 了 整 栋 楼", "pinyin": "Wúxiàn wǎngluò yǐjīng fùgài le zhěng dòng lóu", "indo": "Jaringan nirkabel sudah mencakup seluruh gedung."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Buruk, Berkedip & Miring",
                "words": [
                    {"hanzi": "恶劣", "pinyin": "èliè", "indo": "buruk / ekstrem"},
                    {"hanzi": "闪", "pinyin": "shǎn", "indo": "berkedip"},
                    {"hanzi": "歪", "pinyin": "wāi", "indo": "miring / bengkok"},
                ],
                "part1Sentences": [
                    {"hanzi": "今天 天气 恶劣 航班 临时 取消", "pinyin": "Jīntiān tiānqì èliè hángbān línshí qǔxiāo", "indo": "Cuaca hari ini buruk, penerbangan dibatalkan sementara."},
                    {"hanzi": "墙上 的 指示灯 一直在 闪", "pinyin": "Qiángshàng de zhǐshìdēng yìzhízài shǎn", "indo": "Lampu indikator di dinding terus berkedip."},
                ],
                "part2Sentences": [
                    {"hanzi": "这幅 画 挂歪 了 我 来 扶正", "pinyin": "Zhèfú huà guàwāi le wǒ lái fúzhèng", "indo": "Lukisan ini tergantung miring, biar saya luruskan."},
                    {"hanzi": "夜空 中 突然 闪 过 一 道 亮光", "pinyin": "Yèkōng zhōng tūrán shǎn guò yí dào liàngguāng", "indo": "Di langit malam tiba-tiba berkelebat seberkas cahaya terang."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bahan & Perkiraan",
                "words": [
                    {"hanzi": "料", "pinyin": "liào", "indo": "bahan"},
                    {"hanzi": "料到", "pinyin": "liàodào", "indo": "memperkirakan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这碗 面 的 料 给得 非常 足", "pinyin": "Zhèwǎn miàn de liào gěide fēicháng zú", "indo": "Isian bahan semangkuk mi ini diberikan sangat melimpah."},
                    {"hanzi": "谁 也 没 料到 今天 会 下 大雪", "pinyin": "Shéi yě méi liàodào jīntiān huì xià dàxuě", "indo": "Tidak ada yang memperkirakan hari ini akan turun salju lebat."},
                ],
                "part2Sentences": [
                    {"hanzi": "厨师 提前 准备 好 了 各种 调料", "pinyin": "Chúshī tíqián zhǔnbèi hǎo le gèzhǒng tiáoliào", "indo": "Koki menyiapkan berbagai bahan bumbu lebih awal."},
                    {"hanzi": "我 早就 料到 你 会 同意 这个 计划", "pinyin": "Wǒ zǎojiù liàodào nǐ huì tóngyì zhège jìhuà", "indo": "Saya sudah memperkirakan sejak awal bahwa kamu akan menyetujui rencana ini."},
                ],
            },
        ],
    },
    {
        "unitNumber": 233,
        "hskLevel": 6,
        "title": "Pengukuran, Eksperimen, Instrumen & Presisi Ilmiah",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Mengukur, Menguji & Akurat",
                "words": [
                    {"hanzi": "测量", "pinyin": "cèliáng", "indo": "mengukur"},
                    {"hanzi": "检测", "pinyin": "jiǎncè", "indo": "menguji / mendeteksi"},
                    {"hanzi": "精确", "pinyin": "jīngquè", "indo": "akurat dan tepat"},
                ],
                "part1Sentences": [
                    {"hanzi": "工人 正在 用 尺子 测量 房间 宽度", "pinyin": "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù", "indo": "Pekerja sedang mengukur lebar ruangan dengan penggaris."},
                    {"hanzi": "这 台 仪器 可以 精确 检测 水质", "pinyin": "Zhè tái yíqì kěyǐ jīngquè jiǎncè shuǐzhì", "indo": "Alat ini dapat menguji kualitas air secara akurat."},
                ],
                "part2Sentences": [
                    {"hanzi": "实验 数据 必须 非常 精确", "pinyin": "Shíyàn shùjù bìxū fēicháng jīngquè", "indo": "Data eksperimen harus sangat akurat."},
                    {"hanzi": "进站 前 需要 检测 体温 和 行李", "pinyin": "Jìnzhàn qián xūyào jiǎncè tǐwēn hé xíngli", "indo": "Sebelum masuk stasiun, perlu pemeriksaan suhu tubuh dan bagasi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Pemeriksaan, Verifikasi & Konfirmasi",
                "words": [
                    {"hanzi": "检验", "pinyin": "jiǎnyàn", "indo": "memeriksa / menguji"},
                    {"hanzi": "验证", "pinyin": "yànzhèng", "indo": "memverifikasi"},
                    {"hanzi": "证实", "pinyin": "zhèngshí", "indo": "mengonfirmasi"},
                ],
                "part1Sentences": [
                    {"hanzi": "产品 出厂 前 都 经过 严格 检验", "pinyin": "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn", "indo": "Sebelum keluar pabrik, produk melewati pemeriksaan ketat."},
                    {"hanzi": "登录 账号 时 需要 手机 短信 验证", "pinyin": "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng", "indo": "Saat masuk akun, diperlukan verifikasi SMS ponsel."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 消息 已经 得到 了 官方 证实", "pinyin": "Zhège xiāoxi yǐjīng dédào le guānfāng zhèngshí", "indo": "Kabar ini sudah mendapatkan konfirmasi resmi."},
                    {"hanzi": "我们 用 实验 验证 了 这个 想法", "pinyin": "Wǒmen yòng shíyàn yànzhèng le zhège xiǎngfǎ", "indo": "Kami memverifikasi gagasan ini dengan eksperimen."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Ujian, Jujur & Tenang Mantap",
                "words": [
                    {"hanzi": "考验", "pinyin": "kǎoyàn", "indo": "menguji / ujian"},
                    {"hanzi": "老实", "pinyin": "lǎoshi", "indo": "jujur / lugu"},
                    {"hanzi": "踏实", "pinyin": "tāshi", "indo": "mantap / tenang"},
                ],
                "part1Sentences": [
                    {"hanzi": "这次 任务 是 对 团队 的 重大 考验", "pinyin": "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn", "indo": "Tugas kali ini adalah ujian besar bagi tim."},
                    {"hanzi": "他 为人 非常 老实 大家 都 信任 他", "pinyin": "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā", "indo": "Dia orangnya sangat jujur, semua orang memercayainya."},
                ],
                "part2Sentences": [
                    {"hanzi": "把 工作 做 完 心里 才 觉得 踏实", "pinyin": "Bǎ gōngzuò zuò wán xīnlǐ cái juéde tāshi", "indo": "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap."},
                    {"hanzi": "时间 会 考验 我们 之间 的 友谊", "pinyin": "Shíjiān huì kǎoyàn wǒmen zhījiān de yǒuyì", "indo": "Waktu akan menguji persahabatan di antara kita."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Realistis, Hemat & Kuota Data",
                "words": [
                    {"hanzi": "切实", "pinyin": "qièshí", "indo": "realistis dan nyata"},
                    {"hanzi": "实惠", "pinyin": "shíhuì", "indo": "hemat / terjangkau"},
                    {"hanzi": "流量", "pinyin": "liúliàng", "indo": "kuota data / arus"},
                ],
                "part1Sentences": [
                    {"hanzi": "我们 要 制定 一个 切实 可行 的 计划", "pinyin": "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà", "indo": "Kita harus menyusun rencana yang realistis dan dapat dijalankan."},
                    {"hanzi": "这 家 小 饭馆 菜 好吃 又 实惠", "pinyin": "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì", "indo": "Rumah makan kecil ini masakannya enak dan terjangkau."},
                ],
                "part2Sentences": [
                    {"hanzi": "看 高清 视频 会 消耗 很多 手机 流量", "pinyin": "Kàn gāoqīng shìpín huì xiāohào hěnduō shǒujī liúliàng", "indo": "Menonton video HD akan menghabiskan banyak kuota data ponsel."},
                    {"hanzi": "超市 打折 时 买 日用品 很 实惠", "pinyin": "Chāoshì dǎzhé shí mǎi rìyòngpǐn hěn shíhuì", "indo": "Membeli kebutuhan harian saat supermarket diskon sangat hemat."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Kata Bantu: Untai, Tetes & Topi",
                "words": [
                    {"hanzi": "串", "pinyin": "chuàn", "indo": "untai / tusuk"},
                    {"hanzi": "滴", "pinyin": "dī", "indo": "tetes"},
                    {"hanzi": "顶", "pinyin": "dǐng", "indo": "puncak / buah (topi)"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 在 夜市 买 了 一 串 糖葫芦", "pinyin": "Wǒ zài yèshì mǎi le yí chuàn tánghúlu", "indo": "Saya membeli setusuk manisan buah di pasar malam."},
                    {"hanzi": "窗户 上 落 了 几 滴 雨水", "pinyin": "Chuānghu shàng luò le jǐ dī yǔshuǐ", "indo": "Beberapa tetes air hujan jatuh di kaca jendela."},
                ],
                "part2Sentences": [
                    {"hanzi": "太阳 很 晒 我 戴了 一顶 草帽", "pinyin": "Tàiyáng hěn shài wǒ dàile yìdǐng cǎomào", "indo": "Matahari sangat terik, saya memakai sebuah topi jerami."},
                    {"hanzi": "桌子上 放着 一 串 家门 钥匙", "pinyin": "Zhuōzishàng fàngzhe yí chuàn jiāmén yàoshi", "indo": "Di atas meja tergeletak serangkaian kunci pintu rumah."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Kata Bantu: Gedung, Kali & Putaran",
                "words": [
                    {"hanzi": "栋", "pinyin": "dòng", "indo": "gedung (satuan)"},
                    {"hanzi": "番", "pinyin": "fān", "indo": "kali / babak"},
                    {"hanzi": "轮", "pinyin": "lún", "indo": "putaran / giliran"},
                ],
                "part1Sentences": [
                    {"hanzi": "校园 里 新 盖 了 一 栋 教学楼", "pinyin": "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu", "indo": "Di dalam kampus baru dibangun satu gedung perkuliahan."},
                    {"hanzi": "经过 一 番 努力 他 终于 成功 了", "pinyin": "Jīngguò yì fān nǔlì tā zhōngyú chénggōng le", "indo": "Setelah melalui satu babak usaha keras, dia akhirnya berhasil."},
                ],
                "part2Sentences": [
                    {"hanzi": "比赛 已经 进行 到 最后 一 轮 了", "pinyin": "Bǐsài yǐjīng jìnxíng dào zuìhòu yì lún le", "indo": "Pertandingan sudah memasuki putaran terakhir."},
                    {"hanzi": "那 栋 大楼 是 市中心 的 图书馆", "pinyin": "Nà dòng dàlóu shì shìzhōngxīn de túshūguǎn", "indo": "Gedung tinggi itu adalah perpustakaan pusat kota."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Jenis & Alat Musik",
                "words": [
                    {"hanzi": "样", "pinyin": "yàng", "indo": "macam / jenis"},
                    {"hanzi": "乐器", "pinyin": "yuèqì", "indo": "alat musik"},
                ],
                "part1Sentences": [
                    {"hanzi": "桌子上 摆 了 五 样 家常菜", "pinyin": "Zhuōzishàng bǎi le wǔ yàng jiāchángcài", "indo": "Di atas meja tersaji lima macam masakan rumahan."},
                    {"hanzi": "弟弟 从小 就 喜欢 练习 各种 乐器", "pinyin": "Dìdi cóngxiǎo jiù xǐhuan liànxí gèzhǒng yuèqì", "indo": "Adik laki-laki sejak kecil suka berlatih berbagai alat musik."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 家 乐器 店 可以 试 弹 吉他", "pinyin": "Zhè jiā yuèqì diàn kěyǐ shì tán jítā", "indo": "Toko alat musik ini memperbolehkan mencoba bermain gitar."},
                    {"hanzi": "每 一 样 礼物 都 充满 了 心意", "pinyin": "Měi yí yàng lǐwù dōu chōngmǎn le xīnyì", "indo": "Setiap macam hadiah penuh dengan ketulusan."},
                ],
            },
        ],
    },
    {
        "unitNumber": 234,
        "hskLevel": 6,
        "title": "Telekomunikasi, Satelit, Sinyal & Media Interaktif",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Menyampaikan, Transmisi & Komunikasi",
                "words": [
                    {"hanzi": "传达", "pinyin": "chuándá", "indo": "menyampaikan"},
                    {"hanzi": "传输", "pinyin": "chuánshū", "indo": "mengirimkan / transmisi"},
                    {"hanzi": "通信", "pinyin": "tōngxìn", "indo": "komunikasi"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 帮我 把 这个 通知 传达 给 大家", "pinyin": "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā", "indo": "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang."},
                    {"hanzi": "光纤 让 数据 传输 速度 变得 很 快", "pinyin": "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài", "indo": "Serat optik membuat kecepatan transmisi data menjadi sangat cepat."},
                ],
                "part2Sentences": [
                    {"hanzi": "卫星 通信 让 远洋 船只 随时 联系", "pinyin": "Wèixīng tōngxìn ràng yuǎnyáng chuánzhī suíshí liánxì", "indo": "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja."},
                    {"hanzi": "用 蓝牙 传输 照片 非常 方便", "pinyin": "Yòng lányá chuánshū zhàopiàn fēicháng fāngbiàn", "indo": "Mengirim foto menggunakan Bluetooth sangat praktis."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Saluran, Frekuensi & Hotline",
                "words": [
                    {"hanzi": "频道", "pinyin": "píndào", "indo": "saluran / kanal"},
                    {"hanzi": "频率", "pinyin": "pínlǜ", "indo": "frekuensi"},
                    {"hanzi": "热线", "pinyin": "rèxiàn", "indo": "saluran layanan (hotline)"},
                ],
                "part1Sentences": [
                    {"hanzi": "爷爷 每天 晚上 都 看 新闻 频道", "pinyin": "Yéye měitiān wǎnshang dōu kàn xīnwén píndào", "indo": "Kakek setiap malam menonton saluran berita."},
                    {"hanzi": "我 最近 去 健身房 的 频率 提高 了", "pinyin": "Wǒ zuìjìn qù jiànshēnfáng de pínlǜ tígāo le", "indo": "Belakangan ini frekuensi saya pergi ke pusat kebugaran meningkat."},
                ],
                "part2Sentences": [
                    {"hanzi": "有 问题 可以 拨打 客服 热线", "pinyin": "Yǒu wèntí kěyǐ bōdǎ kèfú rèxiàn", "indo": "Jika ada masalah, Anda dapat menghubungi saluran layanan pelanggan."},
                    {"hanzi": "请 把 收音机 调 到 音乐 频道", "pinyin": "Qǐng bǎ shōuyīnjī tiáo dào yīnyuè píndào", "indo": "Tolong setel radio ke saluran musik."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Lorong, Jalur & Umum Dipakai",
                "words": [
                    {"hanzi": "通道", "pinyin": "tōngdào", "indo": "lorong / jalur"},
                    {"hanzi": "途径", "pinyin": "tújìng", "indo": "cara / jalur"},
                    {"hanzi": "通用", "pinyin": "tōngyòng", "indo": "berlaku umum"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 不要 在 安全 通道 里 堆放 物品", "pinyin": "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn", "indo": "Mohon jangan menumpuk barang di jalur evakuasi."},
                    {"hanzi": "阅读 是 增长 知识 的 重要 途径", "pinyin": "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng", "indo": "Membaca adalah jalur penting untuk menambah pengetahuan."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 种 充电 接口 几乎 全球 通用", "pinyin": "Zhè zhǒng chōngdiàn jiēkǒu jīhū quánqiú tōngyòng", "indo": "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia."},
                    {"hanzi": "机场 为 老人 开通 了 绿色 通道", "pinyin": "Jīchǎng wèi lǎorén kāitōng le lǜsè tōngdào", "indo": "Bandara membuka jalur prioritas untuk lansia."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Probabilitas, Laju & Output",
                "words": [
                    {"hanzi": "概率", "pinyin": "gàilǜ", "indo": "kemungkinan / probabilitas"},
                    {"hanzi": "率", "pinyin": "lǜ", "indo": "laju / rasio"},
                    {"hanzi": "输出", "pinyin": "shūchū", "indo": "mengeluarkan / output"},
                ],
                "part1Sentences": [
                    {"hanzi": "天气预报 说 明天 下雨 的 概率 很 高", "pinyin": "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo", "indo": "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi."},
                    {"hanzi": "大家 一起 努力 让 成功 率 大大 提高", "pinyin": "Dàjiā yìqǐ nǔlì ràng chénggōng lǜ dàdà tígāo", "indo": "Semua bekerja keras bersama sehingga rasio keberhasilan meningkat drastis."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 台 音响 的 声音 输出 很 清晰", "pinyin": "Zhè tái yīnxiǎng de shēngyīn shūchū hěn qīngxī", "indo": "Keluaran suara pengeras suara ini sangat jernih."},
                    {"hanzi": "坚持 锻炼 可以 降低 生病 的 概率", "pinyin": "Jiānchí duànliàn kěyǐ jiàngdī shēngbìng de gàilǜ", "indo": "Rutin berolahraga dapat menurunkan kemungkinan sakit."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menyerukan, Memelopori & Setiap",
                "words": [
                    {"hanzi": "号召", "pinyin": "hàozhào", "indo": "menyerukan / mengajak"},
                    {"hanzi": "率先", "pinyin": "shuàixiān", "indo": "memelopori / lebih dulu"},
                    {"hanzi": "凡是", "pinyin": "fánshì", "indo": "setiap / semua yang"},
                ],
                "part1Sentences": [
                    {"hanzi": "社区 号召 居民 一起 做好 垃圾 分类", "pinyin": "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi", "indo": "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik."},
                    {"hanzi": "他 率先 提出 了 一个 环保 新 方案", "pinyin": "Tā shuàixiān tíchū le yígè huánbǎo xīn fāng'àn", "indo": "Dia lebih dulu mengajukan rencana baru yang ramah lingkungan."},
                ],
                "part2Sentences": [
                    {"hanzi": "凡是 报名 参加 的 人 都 有 纪念品", "pinyin": "Fánshì bàomíng cānjiā de rén dōu yǒu jìniànpǐn", "indo": "Setiap orang yang mendaftar ikut serta akan mendapat suvenir."},
                    {"hanzi": "学校 号召 学生 每天 坚持 运动", "pinyin": "Xuéxiào hàozhào xuésheng měitiān jiānchí yùndòng", "indo": "Sekolah mengajak siswa untuk rutin berolahraga setiap hari."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Offline, Garis & Melengkung",
                "words": [
                    {"hanzi": "下线", "pinyin": "xiàxiàn", "indo": "luring / offline"},
                    {"hanzi": "线", "pinyin": "xiàn", "indo": "kabel / garis"},
                    {"hanzi": "弯曲", "pinyin": "wānqū", "indo": "berkelok / melengkung"},
                ],
                "part1Sentences": [
                    {"hanzi": "时间 不早 了 我 先 下线 休息 了", "pinyin": "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le", "indo": "Sudah larut, saya offline dulu untuk beristirahat."},
                    {"hanzi": "我 找不到 手机 充电 线 了", "pinyin": "Wǒ zhǎobudào shǒujī chōngdiàn xiàn le", "indo": "Saya tidak menemukan kabel pengisi daya ponsel."},
                ],
                "part2Sentences": [
                    {"hanzi": "通往 山顶 的 小路 非常 弯曲", "pinyin": "Tōngwǎng shāndǐng de xiǎolù fēicháng wānqū", "indo": "Jalan setapak menuju puncak gunung sangat berkelok-kelok."},
                    {"hanzi": "请 沿着 地上 的 黄 线 排队 等候", "pinyin": "Qǐng yánzhe dìshàng de huáng xiàn páiduì děnghòu", "indo": "Mohon antre menunggu mengikuti garis kuning di lantai."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Memotong & Satuan Pintu",
                "words": [
                    {"hanzi": "割", "pinyin": "gē", "indo": "memotong / menyabit"},
                    {"hanzi": "扇", "pinyin": "shàn", "indo": "daun (pintu/jendela)"},
                ],
                "part1Sentences": [
                    {"hanzi": "切菜 时 小心 别 割 伤 手指", "pinyin": "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ", "indo": "Saat memotong sayur, hati-hati jangan sampai jari teriris."},
                    {"hanzi": "房间里 有 一扇 朝南 的 大 窗户", "pinyin": "Fángjiānlǐ yǒu yíshàn cháonán de dà chuānghu", "indo": "Di dalam kamar ada sebuah jendela besar yang menghadap ke selatan."},
                ],
                "part2Sentences": [
                    {"hanzi": "农民 伯伯 正在 田里 割 稻子", "pinyin": "Nóngmín bóbo zhèngzài tiánlǐ gē dàozi", "indo": "Paman petani sedang menyabit padi di sawah."},
                    {"hanzi": "请 帮忙 关 上 那 扇 玻璃门", "pinyin": "Qǐng bāngmáng guān shàng nà shàn bōlimén", "indo": "Tolong bantu tutup pintu kaca itu."},
                ],
            },
        ],
    },
    {
        "unitNumber": 235,
        "hskLevel": 6,
        "title": "Etika Teknologi, Inovasi Masa Depan & Revolusi Industri",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Langkah, Awal & Kemajuan",
                "words": [
                    {"hanzi": "步骤", "pinyin": "bùzhòu", "indo": "langkah / tahapan"},
                    {"hanzi": "初步", "pinyin": "chūbù", "indo": "awal / pendahuluan"},
                    {"hanzi": "进度", "pinyin": "jìndù", "indo": "progres / kemajuan"},
                ],
                "part1Sentences": [
                    {"hanzi": "按照 说明书 的 步骤 安装 很 简单", "pinyin": "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān", "indo": "Memasang sesuai langkah di buku petunjuk sangat mudah."},
                    {"hanzi": "我们 已经 制定 了 初步 的 旅行 计划", "pinyin": "Wǒmen yǐjīng zhìdìng le chūbù de lǚxíng jìhuà", "indo": "Kami sudah menyusun rencana perjalanan awal."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 项目 的 进度 比 预计 的 快", "pinyin": "Zhège xiàngmù de jìndù bǐ yùjì de kuài", "indo": "Progres proyek ini lebih cepat dari yang diperkirakan."},
                    {"hanzi": "做 蛋糕 最 重要 的 步骤 是 烤制", "pinyin": "Zuò dàngāo zuì zhòngyào de bùzhòu shì kǎozhì", "indo": "Langkah paling penting dalam membuat kue adalah memanggangnya."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Perkembangan, Prospek & Revolusi",
                "words": [
                    {"hanzi": "进展", "pinyin": "jìnzhǎn", "indo": "perkembangan"},
                    {"hanzi": "前景", "pinyin": "qiánjǐng", "indo": "prospek masa depan"},
                    {"hanzi": "革命", "pinyin": "gémìng", "indo": "revolusi"},
                ],
                "part1Sentences": [
                    {"hanzi": "最近 你的 研究 有 什么 新 进展 吗", "pinyin": "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma", "indo": "Belakangan ini apakah penelitianmu ada perkembangan baru?"},
                    {"hanzi": "清洁 能源 行业 的 发展 前景 很 好", "pinyin": "Qīngjié néngyuán hángyè de fāzhǎn qiánjǐng hěn hǎo", "indo": "Prospek perkembangan industri energi bersih sangat bagus."},
                ],
                "part2Sentences": [
                    {"hanzi": "信息 技术 带来 了 一 场 科技 革命", "pinyin": "Xìnxī jìshù dàilái le yì chǎng kējì gémìng", "indo": "Teknologi informasi membawa sebuah revolusi teknologi."},
                    {"hanzi": "谈判 取得 了 积极 的 进展", "pinyin": "Tánpàn qǔdé le jījí de jìnzhǎn", "indo": "Negosiasi mencapai perkembangan yang positif."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Dampak, Sains Populer & Peringkat",
                "words": [
                    {"hanzi": "冲击", "pinyin": "chōngjī", "indo": "dampak / guncangan"},
                    {"hanzi": "科普", "pinyin": "kēpǔ", "indo": "edukasi sains populer"},
                    {"hanzi": "等级", "pinyin": "děngjí", "indo": "tingkatan / peringkat"},
                ],
                "part1Sentences": [
                    {"hanzi": "网购 给 传统 商店 带来 了 很大 冲击", "pinyin": "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī", "indo": "Belanja daring membawa dampak besar bagi toko tradisional."},
                    {"hanzi": "我 很 喜欢 看 有趣 的 科普 短视频", "pinyin": "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín", "indo": "Saya sangat suka menonton video pendek edukasi sains yang menarik."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 茶叶 按 质量 分为 三个 等级", "pinyin": "Zhège cháyè àn zhìliàng fēnwéi sāngè děngjí", "indo": "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya."},
                    {"hanzi": "博物馆 周末 会 举办 免费 科普 讲座", "pinyin": "Bówùguǎn zhōumò huì jǔbàn miǎnfèi kēpǔ jiǎngzuò", "indo": "Museum akan mengadakan seminar sains populer gratis akhir pekan ini."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Daerah Asal, Memanfaatkan & Kembali",
                "words": [
                    {"hanzi": "产地", "pinyin": "chǎndì", "indo": "daerah asal produksi"},
                    {"hanzi": "趁", "pinyin": "chèn", "indo": "mumpung / memanfaatkan"},
                    {"hanzi": "归", "pinyin": "guī", "indo": "kembali / menjadi milik"},
                ],
                "part1Sentences": [
                    {"hanzi": "买 水果 时 我 喜欢 看看 产地", "pinyin": "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì", "indo": "Saat membeli buah, saya suka melihat daerah asal produksinya."},
                    {"hanzi": "趁 今天 天气好 我们 去 公园 散步 吧", "pinyin": "Chèn jīntiān tiānqìhǎo wǒmen qù gōngyuán sànbù ba", "indo": "Mumpung cuaca hari ini cerah, ayo kita jalan santai di taman."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 件 事情 归 我 负责 请 放心", "pinyin": "Zhè jiàn shìqing guī wǒ fùzé qǐng fàngxīn", "indo": "Urusan ini menjadi tanggung jawab saya, silakan tenang saja."},
                    {"hanzi": "趁 年轻 多 学 几 项 实用 技能", "pinyin": "Chèn niánqīng duō xué jǐ xiàng shíyòng jìnéng", "indo": "Mumpung masih muda, pelajari lebih banyak keterampilan praktis."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Poli Anak, Penyakit Dalam & Takaran",
                "words": [
                    {"hanzi": "儿科", "pinyin": "érkē", "indo": "poli anak / pediatri"},
                    {"hanzi": "内科", "pinyin": "nèikē", "indo": "penyakit dalam"},
                    {"hanzi": "毫升", "pinyin": "háoshēng", "indo": "mililiter"},
                ],
                "part1Sentences": [
                    {"hanzi": "妈妈 带 发烧的 宝宝 去 医院 挂 儿科", "pinyin": "Māma dài fāshāode bǎobao qù yīyuàn guà érkē", "indo": "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak."},
                    {"hanzi": "感冒 咳嗽 一般 需要 去 看 内科", "pinyin": "Gǎnmào késou yìbān xūyào qù kàn nèikē", "indo": "Flu dan batuk biasanya perlu diperiksa ke poli penyakit dalam."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 瓶 矿泉水 的 容量 是 五百 毫升", "pinyin": "Zhè píng kuàngquánshuǐ de róngliàng shì wǔbǎi háoshēng", "indo": "Kapasitas sebotol air mineral ini adalah lima ratus mililiter."},
                    {"hanzi": "儿科 医生 对 小朋友 特别 有 耐心", "pinyin": "Érkē yīshēng duì xiǎopéngyou tèbié yǒu nàixīn", "indo": "Dokter poli anak sangat sabar terhadap anak-anak."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Liter, Di Hadapan & Yang Pertama",
                "words": [
                    {"hanzi": "升", "pinyin": "shēng", "indo": "liter"},
                    {"hanzi": "跟前", "pinyin": "gēnqián", "indo": "di hadapan / di dekat"},
                    {"hanzi": "前者", "pinyin": "qiánzhě", "indo": "yang pertama"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 帮我 给 汽车 加 三十升 油", "pinyin": "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu", "indo": "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil."},
                    {"hanzi": "小狗 摇着 尾巴 跑 到 我 跟前", "pinyin": "Xiǎogǒu yáozhe wěiba pǎo dào wǒ gēnqián", "indo": "Anak anjing itu berlari ke hadapan saya sambil menggoyangkan ekor."},
                ],
                "part2Sentences": [
                    {"hanzi": "喝茶 和 喝咖啡 我 更 喜欢 前者", "pinyin": "Hēchá hé hēkāfēi wǒ gèng xǐhuan qiánzhě", "indo": "Antara minum teh dan minum kopi, saya lebih suka yang pertama."},
                    {"hanzi": "这个 热水壶 一次 能 烧 两 升 水", "pinyin": "Zhège rèshuǐhú yícì néng shāo liǎng shēng shuǐ", "indo": "Teko listrik ini sekali rebus bisa menampung dua liter air."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Di Masa Depan & Pada",
                "words": [
                    {"hanzi": "日后", "pinyin": "rìhòu", "indo": "di masa depan / kelak"},
                    {"hanzi": "于", "pinyin": "yú", "indo": "pada / di"},
                ],
                "part1Sentences": [
                    {"hanzi": "今天 的 积累 日后 一定 会 派上用场", "pinyin": "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng", "indo": "Bekal yang dikumpulkan hari ini kelak pasti akan berguna."},
                    {"hanzi": "这 座 博物馆 建 于 一九九零 年", "pinyin": "Zhè zuò bówùguǎn jiàn yú yījiǔjiǔlíng nián", "indo": "Museum ini dibangun pada tahun seribu sembilan ratus sembilan puluh."},
                ],
                "part2Sentences": [
                    {"hanzi": "希望 日后 我们 还 有 机会 再 合作", "pinyin": "Xīwàng rìhòu wǒmen hái yǒu jīhuì zài hézuò", "indo": "Semoga kelak kita masih punya kesempatan bekerja sama lagi."},
                    {"hanzi": "他 出生 于 一个 美丽 的 海滨 城市", "pinyin": "Tā chūshēng yú yígè měilì de hǎibīn chéngshì", "indo": "Dia lahir di sebuah kota pesisir yang indah."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH1:
        written = write_v2_chapter_files(ch)
        total_files += len(written)
        unit_blocks.append(build_unit_course_kotlin(ch, emoji="", color_hex="0xFF1565C0"))
        print(f"Bab {ch['unitNumber']}: wrote {len(written)} stage files")

    hsk6_part2_path = os.path.join(REPO_DIR, "Hsk6UnitsDataPart2.kt")
    header = '''package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 6 Units — Part 2 (Bab 231 - Bab 275, owned by dev1).
 */
val hsk6UnitsPart2: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
'''
    footer = '''
    )
}
'''
    with open(hsk6_part2_path, "w", encoding="utf-8") as f:
        f.write(header + ",\n".join(unit_blocks) + footer)

    print(f"Done! Wrote {total_files} stage files + Hsk6UnitsDataPart2.kt (Bab 231-235, 700 questions).")


if __name__ == "__main__":
    main()
