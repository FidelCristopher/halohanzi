#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 3 (Bab 241-245)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH3 = [
    {
        "unitNumber": 241,
        "hskLevel": 6,
        "title": "Manajemen Proyek, Koordinasi, Target & Evaluasi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Pembagian Kerja, Koordinasi & Pengawas",
                "words": [
                    {"hanzi": "分工", "pinyin": "fēngōng", "indo": "pembagian kerja"},
                    {"hanzi": "协调", "pinyin": "xiétiáo", "indo": "berkoordinasi"},
                    {"hanzi": "主管", "pinyin": "zhǔguǎn", "indo": "pengawas / kepala bagian"},
                ],
                "part1Sentences": [
                    {"hanzi": "大家 分工 明确 工作 效率 提高 很多", "pinyin": "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō", "indo": "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat."},
                    {"hanzi": "我们 需要 提前 协调 好 会议 时间", "pinyin": "Wǒmen xūyào tíqián xiétiáo hǎo huìyì shíjiān", "indo": "Kita perlu mengoordinasikan waktu rapat lebih awal."},
                ],
                "part2Sentences": [
                    {"hanzi": "请假 前 要 先 告诉 部门 主管", "pinyin": "Qǐngjià qián yào xiān gàosu bùmén zhǔguǎn", "indo": "Sebelum izin cuti, harus memberi tahu kepala bagian dulu."},
                    {"hanzi": "团队 之间 协调 顺畅 任务 才能 完成", "pinyin": "Tuánduì zhījiān xiétiáo shùnchàng rènwu cáinéng wánchéng", "indo": "Koordinasi antartim harus lancar agar tugas dapat selesai."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Survei, Penilaian & Evaluasi",
                "words": [
                    {"hanzi": "考察", "pinyin": "kǎochá", "indo": "meninjau / survei"},
                    {"hanzi": "考核", "pinyin": "kǎohé", "indo": "penilaian kinerja"},
                    {"hanzi": "评估", "pinyin": "pínggū", "indo": "mengevaluasi"},
                ],
                "part1Sentences": [
                    {"hanzi": "团队 下周 去 外地 考察 新 工厂", "pinyin": "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng", "indo": "Tim minggu depan pergi ke luar kota meninjau pabrik baru."},
                    {"hanzi": "年底 公司 会 对 员工 进行 绩效 考核", "pinyin": "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé", "indo": "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan."},
                ],
                "part2Sentences": [
                    {"hanzi": "做 决定 前 要 充分 评估 潜在 风险", "pinyin": "Zuò juédìng qián yào chōngfèn pínggū qiánzài fēngxiǎn", "indo": "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh."},
                    {"hanzi": "我们 实地 考察 了 几家 合作 餐厅", "pinyin": "Wǒmen shídì kǎochá le jǐjiā hézuò cāntīng", "indo": "Kami meninjau langsung beberapa restoran mitra."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Hasil Nyata, Khasiat & Komentar",
                "words": [
                    {"hanzi": "成效", "pinyin": "chéngxiào", "indo": "hasil nyata / efektivitas"},
                    {"hanzi": "功效", "pinyin": "gōngxiào", "indo": "khasiat / manfaat"},
                    {"hanzi": "评论", "pinyin": "pínglùn", "indo": "berkomentar / ulasan"},
                ],
                "part1Sentences": [
                    {"hanzi": "坚持 运动 一个月 已经 看到 明显 成效", "pinyin": "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào", "indo": "Rutin berolahraga sebulan sudah terlihat hasil nyatanya."},
                    {"hanzi": "喝 菊花茶 有 清热 解渴 的 功效", "pinyin": "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào", "indo": "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga."},
                ],
                "part2Sentences": [
                    {"hanzi": "网购 前 我 习惯 先 看看 买家 评论", "pinyin": "Wǎnggòu qián wǒ xíguàn xiān kànkan mǎijiā pínglùn", "indo": "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu."},
                    {"hanzi": "这个 学习 方法 简单 而且 很有 成效", "pinyin": "Zhège xuéxí fāngfǎ jiǎndān érqiě hěnyǒu chéngxiào", "indo": "Metode belajar ini sederhana dan sangat efektif."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Memadukan, Melengkapi & Satu Paket",
                "words": [
                    {"hanzi": "搭配", "pinyin": "dāpèi", "indo": "memadukan / kombinasi"},
                    {"hanzi": "配备", "pinyin": "pèibèi", "indo": "melengkapi fasilitas"},
                    {"hanzi": "配套", "pinyin": "pèitào", "indo": "fasilitas pendukung"},
                ],
                "part1Sentences": [
                    {"hanzi": "这件 衬衫 搭配 牛仔裤 非常 好看", "pinyin": "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn", "indo": "Kemeja ini dipadukan dengan celana jins sangat bagus."},
                    {"hanzi": "每间 教室 都 配备 了 投影仪 和 空调", "pinyin": "Měijiān jiàoshì dōu pèibèi le tóuyǐngyí hé kōngtiáo", "indo": "Setiap ruang kelas dilengkapi proyektor dan pendingin udara."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 新小区 周边 的 配套 设施 很 全", "pinyin": "Zhège xīnxiǎoqū zhōubiān de pèitào shèshī hěn quán", "indo": "Fasilitas pendukung di sekitar kompleks baru ini sangat lengkap."},
                    {"hanzi": "饮食 要 注意 荤素 搭配 才 更 健康", "pinyin": "Yǐnshí yào zhùyì hūnsù dāpèi cái gèng jiànkāng", "indo": "Pola makan harus memadukan sayur dan daging agar lebih sehat."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Rasio Nilai, Daftar Isi & Mata Pelajaran",
                "words": [
                    {"hanzi": "性价比", "pinyin": "xìngjiàbǐ", "indo": "rasio harga-kualitas"},
                    {"hanzi": "目录", "pinyin": "mùlù", "indo": "daftar isi / katalog"},
                    {"hanzi": "科目", "pinyin": "kēmù", "indo": "mata pelajaran / materi"},
                ],
                "part1Sentences": [
                    {"hanzi": "这款 耳机 音质 好 而且 性价比 很 高", "pinyin": "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo", "indo": "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi."},
                    {"hanzi": "看 目录 可以 快速 找到 需要 的 章节", "pinyin": "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié", "indo": "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat."},
                ],
                "part2Sentences": [
                    {"hanzi": "这学期 我 最 喜欢 的 科目 是 历史", "pinyin": "Zhèxuéqī wǒ zuì xǐhuan de kēmù shì lìshǐ", "indo": "Semester ini mata pelajaran yang paling saya sukai adalah sejarah."},
                    {"hanzi": "这家 酒店 干净 舒适 性价比 不错", "pinyin": "Zhèjiā jiǔdiàn gānjìng shūshì xìngjiàbǐ búcuò", "indo": "Hotel ini bersih, nyaman, dan sepadan dengan harganya."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Marah, Menembak & Kalung",
                "words": [
                    {"hanzi": "愤怒", "pinyin": "fènnù", "indo": "marah / geram"},
                    {"hanzi": "射击", "pinyin": "shèjī", "indo": "menembak (olahraga)"},
                    {"hanzi": "项链", "pinyin": "xiàngliàn", "indo": "kalung"},
                ],
                "part1Sentences": [
                    {"hanzi": "愤怒 时 先 深呼吸 让自己 冷静 下来", "pinyin": "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái", "indo": "Saat marah, tarik napas dalam dulu agar diri sendiri tenang."},
                    {"hanzi": "他 在 奥运会 射击 比赛 中 赢得 金牌", "pinyin": "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái", "indo": "Dia memenangkan medali emas pada cabang menembak Olimpiade."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 生日 时 我 送了 她 一条 项链", "pinyin": "Māma shēngrì shí wǒ sòngle tā yìtiáo xiàngliàn", "indo": "Saat ulang tahun Ibu, saya memberinya seuntai kalung."},
                    {"hanzi": "这条 银色 项链 戴 起来 非常 优雅", "pinyin": "Zhètiáo yínsè xiàngliàn dài qǐlái fēicháng yōuyǎ", "indo": "Kalung perak ini terlihat sangat anggun saat dipakai."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Dada & Pembuluh Darah",
                "words": [
                    {"hanzi": "胸", "pinyin": "xiōng", "indo": "dada"},
                    {"hanzi": "血管", "pinyin": "xuèguǎn", "indo": "pembuluh darah"},
                ],
                "part1Sentences": [
                    {"hanzi": "走路 时 要 挺起 胸 保持 良好 姿势", "pinyin": "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì", "indo": "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik."},
                    {"hanzi": "多 吃 蔬菜 有助于 保护 血管 健康", "pinyin": "Duō chī shūcài yǒuzhùyú bǎohù xuèguǎn jiànkāng", "indo": "Banyak makan sayuran membantu menjaga kesehatan pembuluh darah."},
                ],
                "part2Sentences": [
                    {"hanzi": "适度 运动 能 让 血管 更 有 弹性", "pinyin": "Shìdù yùndòng néng ràng xuèguǎn gèng yǒu tánxìng", "indo": "Olahraga teratur dapat membuat pembuluh darah lebih elastis."},
                    {"hanzi": "他 拍了拍 胸 自信地 表示 没问题", "pinyin": "Tā pāilepāi xiōng zìxìnde biǎoshì méiwèntí", "indo": "Dia menepuk dadanya dan berkata dengan percaya diri bahwa tidak masalah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 242,
        "hskLevel": 6,
        "title": "Kontrak, Negosiasi, Hak Kekayaan & Kepatuhan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Negosiasi, Berdiskusi & Wawancara",
                "words": [
                    {"hanzi": "谈判", "pinyin": "tánpàn", "indo": "bernegosiasi"},
                    {"hanzi": "谈论", "pinyin": "tánlùn", "indo": "membicarakan / berdiskusi"},
                    {"hanzi": "访谈", "pinyin": "fǎngtán", "indo": "wawancara / bincang"},
                ],
                "part1Sentences": [
                    {"hanzi": "经过 三天 谈判 双方 终于 达成 协议", "pinyin": "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì", "indo": "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan."},
                    {"hanzi": "午休 时 同事们 正在 谈论 新 上映的 电影", "pinyin": "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng", "indo": "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang."},
                ],
                "part2Sentences": [
                    {"hanzi": "昨晚 的 人物 访谈 节目 非常 感人", "pinyin": "Zuówǎn de rénwù fǎngtán jiémù fēicháng gǎnrén", "indo": "Acara bincang tokoh semalam sangat menyentuh."},
                    {"hanzi": "他们 坐下来 一起 谈论 未来 的 规划", "pinyin": "Tāmen zuòxiàlái yìqǐ tánlùn wèilái de guīhuà", "indo": "Mereka duduk bersama membicarakan rencana masa depan."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Jaminan, Memberikan & Melanggar Aturan",
                "words": [
                    {"hanzi": "保障", "pinyin": "bǎozhàng", "indo": "menjamin / perlindungan"},
                    {"hanzi": "给予", "pinyin": "jǐyǔ", "indo": "memberikan"},
                    {"hanzi": "违规", "pinyin": "wéiguī", "indo": "melanggar aturan"},
                ],
                "part1Sentences": [
                    {"hanzi": "完善 的 制度 能 保障 消费者 权益", "pinyin": "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì", "indo": "Sistem yang baik dapat menjamin hak-hak konsumen."},
                    {"hanzi": "感谢 老师 在 学习上 给予 我 很多 帮助", "pinyin": "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù", "indo": "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar."},
                ],
                "part2Sentences": [
                    {"hanzi": "在 路边 违规 停车 会 被 贴 罚单", "pinyin": "Zài lùbiān wéiguī tíngchē huì bèi tiē fádān", "indo": "Parkir melanggar aturan di pinggir jalan akan kena surat tilang."},
                    {"hanzi": "充足 的 睡眠 是 健康 生活 的 保障", "pinyin": "Chōngzú de shuìmián shì jiànkāng shēnghuó de bǎozhàng", "indo": "Tidur yang cukup adalah jaminan hidup sehat."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Edisi, Versi & Model",
                "words": [
                    {"hanzi": "版", "pinyin": "bǎn", "indo": "edisi / cetakan"},
                    {"hanzi": "版本", "pinyin": "bǎnběn", "indo": "versi"},
                    {"hanzi": "款", "pinyin": "kuǎn", "indo": "model / jenis / dana"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 买了 这本 词典 的 最新 修订 版", "pinyin": "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn", "indo": "Saya membeli edisi revisi terbaru dari kamus ini."},
                    {"hanzi": "请 把 手机 软件 更新 到 最新 版本", "pinyin": "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn", "indo": "Silakan perbarui aplikasi ponsel ke versi terbaru."},
                ],
                "part2Sentences": [
                    {"hanzi": "这款 背包 轻便 耐用 很 受 欢迎", "pinyin": "Zhèkuǎn bēibāo qīngbiàn nàiyòng hěn shòu huānyíng", "indo": "Tas ransel model ini ringan, awet, dan sangat digemari."},
                    {"hanzi": "新 版本 修复 了 之前 的 卡顿 问题", "pinyin": "Xīn bǎnběn xiūfù le zhīqián de kǎdùn wèntí", "indo": "Versi baru memperbaiki masalah macet sebelumnya."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Pinjaman, Transfer & Sisa",
                "words": [
                    {"hanzi": "贷款", "pinyin": "dàikuǎn", "indo": "pinjaman / kredit"},
                    {"hanzi": "汇款", "pinyin": "huìkuǎn", "indo": "mengirim uang / transfer"},
                    {"hanzi": "剩余", "pinyin": "shèngyú", "indo": "tersisa / sisa"},
                ],
                "part1Sentences": [
                    {"hanzi": "他们 夫妻 申请 了 银行 贷款 买 新房", "pinyin": "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng", "indo": "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru."},
                    {"hanzi": "通过 手机 银行 汇款 几秒钟 就 到账", "pinyin": "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng", "indo": "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik."},
                ],
                "part2Sentences": [
                    {"hanzi": "距离 考试 结束 还有 剩余 十 分钟", "pinyin": "Jùlí kǎoshì jiéshù háiyǒu shèngyú shí fēnzhōng", "indo": "Menjelang ujian selesai masih tersisa sepuluh menit."},
                    {"hanzi": "剩余 的 饭菜 请 放进 冰箱 保鲜", "pinyin": "Shèngyú de fàncài qǐng fàngjìn bīngxiāng bǎoxiān", "indo": "Sisa makanan tolong masukkan ke kulkas agar tetap segar."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menyertai, Manfaat & Hambatan",
                "words": [
                    {"hanzi": "伴随", "pinyin": "bànsuí", "indo": "menyertai / mengiringi"},
                    {"hanzi": "益处", "pinyin": "yìchù", "indo": "manfaat / kegunaan"},
                    {"hanzi": "障碍", "pinyin": "zhàng'ài", "indo": "hambatan / rintangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "优美的 音乐 伴随 我们 度过 愉快 夜晚", "pinyin": "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn", "indo": "Musik yang merdu mengiringi kami melewati malam yang menyenangkan."},
                    {"hanzi": "每天 坚持 晨跑 对 身体 很有 益处", "pinyin": "Měitiān jiānchí chénpǎo duì shēntǐ hěnyǒu yìchù", "indo": "Rutin lari pagi setiap hari sangat bermanfaat bagi tubuh."},
                ],
                "part2Sentences": [
                    {"hanzi": "学好 外语 可以 消除 沟通 上 的 障碍", "pinyin": "Xuéhǎo wàiyǔ kěyǐ xiāochú gōutōng shàng de zhàng'ài", "indo": "Menguasai bahasa asing dapat menghilangkan hambatan komunikasi."},
                    {"hanzi": "成长 的 过程 总是 伴随 各种 挑战", "pinyin": "Chéngzhǎng de guòchéng zǒngshì bànsuí gèzhǒng tiǎozhàn", "indo": "Proses bertumbuh selalu disertai berbagai tantangan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Wakil, Mencampur & Perkemahan",
                "words": [
                    {"hanzi": "副", "pinyin": "fù", "indo": "wakil"},
                    {"hanzi": "混合", "pinyin": "hùnhé", "indo": "mencampur / gabungan"},
                    {"hanzi": "夏令营", "pinyin": "xiàlìngyíng", "indo": "perkemahan musim panas"},
                ],
                "part1Sentences": [
                    {"hanzi": "明天 的 会议 由 副 经理 主持", "pinyin": "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí", "indo": "Rapat besok akan dipimpin oleh wakil manajer."},
                    {"hanzi": "把 牛奶 和 咖啡 混合 味道 很 香醇", "pinyin": "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún", "indo": "Mencampur susu dan kopi menghasilkan rasa yang sangat harum."},
                ],
                "part2Sentences": [
                    {"hanzi": "暑假 儿子 报名 参加 了 科技 夏令营", "pinyin": "Shǔjià érzi bàomíng cānjiā le kējì xiàlìngyíng", "indo": "Liburan musim panas anak laki-laki mendaftar perkemahan sains."},
                    {"hanzi": "他 刚 被 提拔 为 公司 副 总裁", "pinyin": "Tā gāng bèi tíbá wéi gōngsī fù zǒngcái", "indo": "Dia baru saja dipromosikan menjadi wakil presiden perusahaan."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Menderita Penyakit & Golongan Darah",
                "words": [
                    {"hanzi": "患", "pinyin": "huàn", "indo": "menderita (penyakit)"},
                    {"hanzi": "血型", "pinyin": "xuèxíng", "indo": "golongan darah"},
                ],
                "part1Sentences": [
                    {"hanzi": "换季 时 注意 保暖 防止 患 感冒", "pinyin": "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào", "indo": "Saat pergantian musim, jaga kehangatan agar tidak terkena flu."},
                    {"hanzi": "体检 报告 上 写着 我 的 血型", "pinyin": "Tǐjiǎn bàogào shàng xiězhe wǒ de xuèxíng", "indo": "Di laporan pemeriksaan kesehatan tertulis golongan darah saya."},
                ],
                "part2Sentences": [
                    {"hanzi": "你 知道 自己 是 什么 血型 吗", "pinyin": "Nǐ zhīdào zìjǐ shì shénme xuèxíng ma", "indo": "Apakah kamu tahu apa golongan darahmu?"},
                    {"hanzi": "爷爷 患 高血压 多年 饮食 一直 很 清淡", "pinyin": "Yéye huàn gāoxuèyā duōnián yǐnshí yìzhí hěn qīngdàn", "indo": "Kakek sudah bertahun-tahun menderita hipertensi sehingga makannya selalu rendah garam."},
                ],
            },
        ],
    },
    {
        "unitNumber": 243,
        "hskLevel": 6,
        "title": "Dunia Kerja, Kepemimpinan, Promosi & Profesionalisme",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Staf, Memimpin & Berkemajuan",
                "words": [
                    {"hanzi": "职员", "pinyin": "zhíyuán", "indo": "pegawai / staf kantor"},
                    {"hanzi": "主导", "pinyin": "zhǔdǎo", "indo": "memimpin / mendominasi"},
                    {"hanzi": "上进", "pinyin": "shàngjìn", "indo": "bersemangat maju"},
                ],
                "part1Sentences": [
                    {"hanzi": "这栋 写字楼 里 有 上千 名 公司 职员", "pinyin": "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán", "indo": "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan."},
                    {"hanzi": "这个 重点 项目 由 李经理 负责 主导", "pinyin": "Zhège zhòngdiǎn xiàngmù yóu Lǐjīnglǐ fùzé zhǔdǎo", "indo": "Proyek utama ini dipimpin oleh Manajer Li."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 是 个 非常 上进 的 年轻人", "pinyin": "Tā shì gè fēicháng shàngjìn de niánqīngrén", "indo": "Dia adalah anak muda yang sangat bersemangat untuk maju."},
                    {"hanzi": "新 职员 入职 前 需要 参加 岗前 培训", "pinyin": "Xīn zhíyuán rùzhí qián xūyào cānjiā gǎngqián péixùn", "indo": "Pegawai baru perlu mengikuti pelatihan sebelum mulai bekerja."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Berkunjung, Melengkapi & Menopang",
                "words": [
                    {"hanzi": "拜访", "pinyin": "bàifǎng", "indo": "mengunjungi (formal)"},
                    {"hanzi": "补", "pinyin": "bǔ", "indo": "menambal / melengkapi"},
                    {"hanzi": "撑", "pinyin": "chēng", "indo": "menopang / membuka payung"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 我 打算 去 拜访 大学 时的 导师", "pinyin": "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī", "indo": "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah."},
                    {"hanzi": "昨晚 熬夜 了 今天 中午 得 补 一觉", "pinyin": "Zuówǎn áoyè le jīntiān zhōngwǔ děi bǔ yíjiào", "indo": "Semalam begadang, siang ini harus menebus tidur sebentar."},
                ],
                "part2Sentences": [
                    {"hanzi": "外面 下雨 了 出门 记得 撑 伞", "pinyin": "Wàimiàn xiàyǔ le chūmén jìde chēng sǎn", "indo": "Di luar sedang hujan, ingat buka payung saat keluar."},
                    {"hanzi": "明天 下午 我们 一起 去 拜访 重要 客户", "pinyin": "Míngtiān xiàwǔ wǒmen yìqǐ qù bàifǎng zhòngyào kèhù", "indo": "Besok sore kita bersama-sama mengunjungi klien penting."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Membawa, Melewati & Menghampar",
                "words": [
                    {"hanzi": "端", "pinyin": "duān", "indo": "membawa (dengan tangan)"},
                    {"hanzi": "穿过", "pinyin": "chuānguò", "indo": "melewati / melintasi"},
                    {"hanzi": "铺", "pinyin": "pū", "indo": "membentangkan / melapisi"},
                ],
                "part1Sentences": [
                    {"hanzi": "服务员 端 来 两碗 热腾腾 的 牛肉面", "pinyin": "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn", "indo": "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas."},
                    {"hanzi": "穿过 这条 小巷 就能 看到 地铁站 了", "pinyin": "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le", "indo": "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 给 餐桌 铺 上 了 新 桌布", "pinyin": "Māma gěi cānzhuō pū shàng le xīn zhuōbù", "indo": "Ibu membentangkan taplak meja baru di atas meja makan."},
                    {"hanzi": "汤 很 烫 端 的 时候 请 小心", "pinyin": "Tāng hěn tàng duān de shíhou qǐng xiǎoxīn", "indo": "Supnya sangat panas, hati-hati saat membawanya."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Sisi, Garpu & Lingkaran",
                "words": [
                    {"hanzi": "侧", "pinyin": "cè", "indo": "sisi / sebelah"},
                    {"hanzi": "叉", "pinyin": "chā", "indo": "garpu / menyilang"},
                    {"hanzi": "圈", "pinyin": "quān", "indo": "lingkaran / putaran"},
                ],
                "part1Sentences": [
                    {"hanzi": "道路 两 侧 种满了 高大的 梧桐树", "pinyin": "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù", "indo": "Kedua sisi jalan ditanami penuh pohon besar yang rindang."},
                    {"hanzi": "吃 西餐 时 通常 左手 拿叉 右手 拿刀", "pinyin": "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo", "indo": "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau."},
                ],
                "part2Sentences": [
                    {"hanzi": "晚饭 后 我 绕着 公园 跑了 三 圈", "pinyin": "Wǎnfàn hòu wǒ ràozhe gōngyuán pǎole sān quān", "indo": "Setelah makan malam, saya berlari mengelilingi taman tiga putaran."},
                    {"hanzi": "请 把 重点 词语 用 红笔 圈 出来", "pinyin": "Qǐng bǎ zhòngdiǎn cíyǔ yòng hóngbǐ quān chūlái", "indo": "Tolong lingkari kosakata penting dengan pena merah."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mengejek, Menghindari & Melacak",
                "words": [
                    {"hanzi": "嘲笑", "pinyin": "cháoxiào", "indo": "mengejek / menertawakan"},
                    {"hanzi": "躲避", "pinyin": "duǒbì", "indo": "menghindari / berlindung"},
                    {"hanzi": "跟踪", "pinyin": "gēnzōng", "indo": "melacak / memantau"},
                ],
                "part1Sentences": [
                    {"hanzi": "不要 嘲笑 别人 的 失误 要 多 鼓励", "pinyin": "Búyào cháoxiào biérén de shīwù yào duō gǔlì", "indo": "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat."},
                    {"hanzi": "行人 纷纷 跑进 屋檐 下 躲避 大雨", "pinyin": "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ", "indo": "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras."},
                ],
                "part2Sentences": [
                    {"hanzi": "在 手机 上 可以 实时 跟踪 快递 位置", "pinyin": "Zài shǒujī shàng kěyǐ shíshí gēnzōng kuàidì wèizhì", "indo": "Di ponsel kita bisa melacak posisi paket secara langsung."},
                    {"hanzi": "遇到 困难 应该 勇敢 面对 而不是 躲避", "pinyin": "Yùdào kùnnan yīnggāi yǒnggǎn miànduì érbúshì duǒbì", "indo": "Saat menghadapi kesulitan, hadapi dengan berani bukan menghindarinya."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Basah Kuyup, Memadamkan & Menebang",
                "words": [
                    {"hanzi": "淋", "pinyin": "lín", "indo": "kehujanan / menyiram"},
                    {"hanzi": "灭", "pinyin": "miè", "indo": "padam / memadamkan"},
                    {"hanzi": "砍", "pinyin": "kǎn", "indo": "memotong / menebang"},
                ],
                "part1Sentences": [
                    {"hanzi": "没带伞 他 在 路上 淋得 浑身 湿透", "pinyin": "Méidàisǎn tā zài lùshàng línde húnshēn shītòu", "indo": "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan."},
                    {"hanzi": "离开 房间 前 记得 把 灯光 全部 灭掉", "pinyin": "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào", "indo": "Sebelum meninggalkan kamar, ingat matikan semua lampu."},
                ],
                "part2Sentences": [
                    {"hanzi": "保护 森林 严禁 随意 乱 砍 树木", "pinyin": "Bǎohù sēnlín yánjìn suíyì luàn kǎn shùmù", "indo": "Lindungi hutan, dilarang keras menebang pohon sembarangan."},
                    {"hanzi": "消防员 很快 就 把 大火 扑 灭 了", "pinyin": "Xiāofángyuán hěnkuài jiù bǎ dàhuǒ pū miè le", "indo": "Petugas pemadam kebakaran segera memadamkan api besar itu."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bercampur & Berperang",
                "words": [
                    {"hanzi": "混", "pinyin": "hùn", "indo": "bercampur / membaur"},
                    {"hanzi": "打仗", "pinyin": "dǎzhàng", "indo": "berperang"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 不要 把 生食 和 熟食 混 在一起", "pinyin": "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ", "indo": "Tolong jangan mencampur makanan mentah dan matang jadi satu."},
                    {"hanzi": "全世界 人民 都 渴望 和平 反对 打仗", "pinyin": "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng", "indo": "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 刚来 公司 几天 就 和 大家 混熟了", "pinyin": "Tā gānglái gōngsī jǐtiān jiù hé dàjiā hùnshúle", "indo": "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang."},
                    {"hanzi": "这部 历史电影 还原 了 古代 打仗 的 场景", "pinyin": "Zhèbù lìshǐdiànyǐng huányuán le gǔdài dǎzhàng de chǎngjǐng", "indo": "Film sejarah ini menggambarkan kembali adegan perang zaman kuno."},
                ],
            },
        ],
    },
    {
        "unitNumber": 244,
        "hskLevel": 6,
        "title": "Kewirausahaan, Risiko Usaha, Modal & Ekspansi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Pabrikan, Mendirikan & Memperluas",
                "words": [
                    {"hanzi": "厂商", "pinyin": "chǎngshāng", "indo": "pabrikan / produsen"},
                    {"hanzi": "创办", "pinyin": "chuàngbàn", "indo": "mendirikan usaha"},
                    {"hanzi": "扩展", "pinyin": "kuòzhǎn", "indo": "memperluas / ekspansi"},
                ],
                "part1Sentences": [
                    {"hanzi": "很多 手机 厂商 今年 推出了 折叠屏 手机", "pinyin": "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī", "indo": "Banyak produsen ponsel tahun ini merilis ponsel layar lipat."},
                    {"hanzi": "大学毕业 后 他 和 朋友 创办 了 工作室", "pinyin": "Dàxuébìyè hòu tā hé péngyou chuàngbàn le gōngzuòshì", "indo": "Setelah lulus kuliah, dia mendirikan studio bersama temannya."},
                ],
                "part2Sentences": [
                    {"hanzi": "公司 计划 明年 把 业务 扩展 到 东南亚", "pinyin": "Gōngsī jìhuà míngnián bǎ yèwù kuòzhǎn dào Dōngnányà", "indo": "Perusahaan berencana memperluas bisnis ke Asia Tenggara tahun depan."},
                    {"hanzi": "多 读书 可以 不断 扩展 我们 的 视野", "pinyin": "Duō dúshū kěyǐ búduàn kuòzhǎn wǒmen de shìyě", "indo": "Banyak membaca dapat terus memperluas wawasan kita."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Rugi, Tutup Usaha & Bangkrut",
                "words": [
                    {"hanzi": "亏损", "pinyin": "kuīsǔn", "indo": "mengalami kerugian"},
                    {"hanzi": "倒闭", "pinyin": "dǎobì", "indo": "tutup usaha / gulung tikar"},
                    {"hanzi": "破产", "pinyin": "pòchǎn", "indo": "bangkrut / pailit"},
                ],
                "part1Sentences": [
                    {"hanzi": "经过 调整 这家 店 终于 扭转 了 亏损", "pinyin": "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn", "indo": "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian."},
                    {"hanzi": "因为 经营 不善 街角 那家 书店 倒闭 了", "pinyin": "Yīnwèi jīngyíng búshàn jiējiǎo nàjiā shūdiàn dǎobì le", "indo": "Karena pengelolaan kurang baik, toko buku di sudut jalan tutup."},
                ],
                "part2Sentences": [
                    {"hanzi": "如果 盲目 扩张 企业 很 容易 面临 破产", "pinyin": "Rúguǒ mángmù kuòzhāng qǐyè hěn róngyì miànlín pòchǎn", "indo": "Jika ekspansi tanpa perhitungan, perusahaan mudah terancam bangkrut."},
                    {"hanzi": "合理 控制 成本 能 有效 避免 经营 亏损", "pinyin": "Hélǐ kòngzhì chéngběn néng yǒuxiào bìmiǎn jīngyíng kuīsǔn", "indo": "Mengontrol biaya dengan bijak dapat menghindari kerugian usaha."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Mengambil Risiko, Menerjang & Untungnya",
                "words": [
                    {"hanzi": "冒险", "pinyin": "màoxiǎn", "indo": "mengambil risiko / petualangan"},
                    {"hanzi": "冒", "pinyin": "mào", "indo": "menerjang / mengepul"},
                    {"hanzi": "多亏", "pinyin": "duōkuī", "indo": "untungnya / berkat"},
                ],
                "part1Sentences": [
                    {"hanzi": "天色 已经 晚了 别 冒险 走 山路 了", "pinyin": "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le", "indo": "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung."},
                    {"hanzi": "快递员 冒 着 大雨 把 包裹 准时 送到", "pinyin": "Kuàidìyuán mào zhe dàyǔ bǎ bāoguǒ zhǔnshí sòngdào", "indo": "Kurir menerjang hujan deras untuk mengantar paket tepat waktu."},
                ],
                "part2Sentences": [
                    {"hanzi": "多亏 你 提醒 我 差点 忘了 带 护照", "pinyin": "Duōkuī nǐ tíxǐng wǒ chàdiǎn wàngle dài hùzhào", "indo": "Untungnya kamu mengingatkan, saya hampir lupa membawa paspor."},
                    {"hanzi": "刚 出锅 的 包子 正在 冒 着 热气", "pinyin": "Gāng chūguō de bāozi zhèngzài mào zhe rèqì", "indo": "Bakpao yang baru diangkat dari kukusan sedang mengepulkan uap panas."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Meniru, Model Peraga & Miniatur",
                "words": [
                    {"hanzi": "模仿", "pinyin": "mófǎng", "indo": "meniru"},
                    {"hanzi": "模特儿", "pinyin": "mótèr", "indo": "model peraga"},
                    {"hanzi": "模型", "pinyin": "móxíng", "indo": "model / miniatur"},
                ],
                "part1Sentences": [
                    {"hanzi": "学 外语 时 多 模仿 母语者 的 发音", "pinyin": "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn", "indo": "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli."},
                    {"hanzi": "时装周 舞台 上 的 模特儿 走得 很有 自信", "pinyin": "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn", "indo": "Model di panggung pekan mode berjalan dengan sangat percaya diri."},
                ],
                "part2Sentences": [
                    {"hanzi": "弟弟 书架 上 摆满了 各种 飞机 模型", "pinyin": "Dìdi shūjià shàng bǎimǎnle gèzhǒng fēijī móxíng", "indo": "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang."},
                    {"hanzi": "小孩子 非常 喜欢 模仿 大人 说话", "pinyin": "Xiǎoháizi fēicháng xǐhuan mófǎng dàrén shuōhuà", "indo": "Anak kecil sangat suka meniru cara bicara orang dewasa."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Merusak, Cedera & Berlebihan",
                "words": [
                    {"hanzi": "损坏", "pinyin": "sǔnhuài", "indo": "merusak / rusak"},
                    {"hanzi": "损伤", "pinyin": "sǔnshāng", "indo": "cedera / merusak fungsi"},
                    {"hanzi": "夸张", "pinyin": "kuāzhāng", "indo": "berlebihan / lebay"},
                ],
                "part1Sentences": [
                    {"hanzi": "借阅 图书馆 的 书籍 要 爱护 别 损坏", "pinyin": "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài", "indo": "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak."},
                    {"hanzi": "长时间 戴耳机 听 大声 音乐 会 损伤 听力", "pinyin": "Chángshíjiān dàiěrjī tīng dàshēng yīnyuè huì sǔnshāng tīnglì", "indo": "Memakai headset terlalu lama dengan volume keras dapat merusak pendengaran."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 讲 故事 时的 表情 非常 夸张 有趣", "pinyin": "Tā jiǎng gùshi shíde biǎoqíng fēicháng kuāzhāng yǒuqù", "indo": "Ekspresinya saat bercerita sangat berlebihan dan lucu."},
                    {"hanzi": "收货 时 请 检查 外包装 有没有 损坏", "pinyin": "Shōuhuò shí qǐng jiǎnchá wàibāozhuāng yǒuméiyǒu sǔnhuài", "indo": "Saat menerima barang, periksa apakah kemasan luarnya ada yang rusak."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Berpendapat, Tersebut & Memungut",
                "words": [
                    {"hanzi": "主张", "pinyin": "zhǔzhāng", "indo": "berpendapat / menganjurkan"},
                    {"hanzi": "该", "pinyin": "gāi", "indo": "tersebut / seharusnya"},
                    {"hanzi": "拾", "pinyin": "shí", "indo": "memungut"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 主张 周末 出门 运动 别 总 宅在家", "pinyin": "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā", "indo": "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah."},
                    {"hanzi": "该 公园 每天 早上 六点 准时 免费 开放", "pinyin": "Gāi gōngyuán měitiān zǎoshang liùdiǎn zhǔnshí miǎnfèi kāifàng", "indo": "Taman tersebut setiap pagi pukul enam dibuka gratis tepat waktu."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 在 路上 拾到 一个 钱包 交给了 警察", "pinyin": "Tā zài lùshàng shídào yígè qiánbāo jiāogěile jǐngchá", "indo": "Dia memungut sebuah dompet di jalan dan menyerahkannya ke polisi."},
                    {"hanzi": "专家 主张 每天 保持 均衡 饮食", "pinyin": "Zhuānjiā zhǔzhāng měitiān bǎochí jūnhéng yǐnshí", "indo": "Para ahli menganjurkan menjaga pola makan seimbang setiap hari."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Darah & Tangkai",
                "words": [
                    {"hanzi": "血液", "pinyin": "xuèyè", "indo": "darah"},
                    {"hanzi": "枝", "pinyin": "zhī", "indo": "tangkai / batang"},
                ],
                "part1Sentences": [
                    {"hanzi": "坚持 锻炼 可以 促进 全身 血液 循环", "pinyin": "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán", "indo": "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh."},
                    {"hanzi": "花瓶 里 插着 一 枝 新鲜的 红玫瑰", "pinyin": "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī", "indo": "Di dalam vas bunga tertancap setangkai mawar merah segar."},
                ],
                "part2Sentences": [
                    {"hanzi": "树 枝 上 停着 两只 唱歌 的 小鸟", "pinyin": "Shù zhī shàng tíngzhe liǎngzhī chànggē de xiǎoniǎo", "indo": "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau."},
                    {"hanzi": "无偿献血 能 为 急需 血液 的 病人 带来希望", "pinyin": "Wúchángxiànxuè néng wèi jíxū xuèyè de bìngrén dàiláixīwàng", "indo": "Donor darah sukarela memberi harapan bagi pasien yang membutuhkan darah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 245,
        "hskLevel": 6,
        "title": "Layanan Pelanggan, Distribusi, Gudang & Rantai Pasok",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Gudang, Menyimpan & Penyimpanan Data",
                "words": [
                    {"hanzi": "仓库", "pinyin": "cāngkù", "indo": "gudang"},
                    {"hanzi": "储存", "pinyin": "chǔcún", "indo": "menyimpan persediaan"},
                    {"hanzi": "存储", "pinyin": "cúnchǔ", "indo": "menyimpan data"},
                ],
                "part1Sentences": [
                    {"hanzi": "这批 货物 昨晚 已经 全部 运进 仓库", "pinyin": "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù", "indo": "Barang-barang ini semalam sudah semuanya masuk ke gudang."},
                    {"hanzi": "红酒 最好 储存 在 阴凉 干燥 的 地方", "pinyin": "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang", "indo": "Anggur merah paling baik disimpan di tempat yang sejuk dan kering."},
                ],
                "part2Sentences": [
                    {"hanzi": "云盘 可以 方便 地 存储 照片 和 文档", "pinyin": "Yúnpán kěyǐ fāngbiàn de cúnchǔ zhàopiàn hé wéndàng", "indo": "Penyimpanan awan memudahkan menyimpan foto dan dokumen."},
                    {"hanzi": "手机 存储 空间 快 满了 得 清理 一下", "pinyin": "Shǒujī cúnchǔ kōngjiān kuài mǎnle děi qīnglǐ yíxià", "indo": "Ruang penyimpanan ponsel hampir penuh, perlu dibersihkan sebentar."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Pasokan, Menyediakan & Mengalirkan",
                "words": [
                    {"hanzi": "供应", "pinyin": "gōngyìng", "indo": "memasok / persediaan"},
                    {"hanzi": "供给", "pinyin": "gōngjǐ", "indo": "menyediakan pasokan"},
                    {"hanzi": "输送", "pinyin": "shūsòng", "indo": "menyalurkan / mengangkut"},
                ],
                "part1Sentences": [
                    {"hanzi": "春节 期间 超市 蔬菜 水果 供应 充足", "pinyin": "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú", "indo": "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi."},
                    {"hanzi": "这座 发电厂 为 附近 城市 供给 电力", "pinyin": "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì", "indo": "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar."},
                ],
                "part2Sentences": [
                    {"hanzi": "管道 把 清洁的 自来水 输送 到 每家 每户", "pinyin": "Guǎndào bǎ qīngjiéde zìláishuǐ shūsòng dào měijiā měihù", "indo": "Pipa menyalurkan air bersih ke setiap rumah tangga."},
                    {"hanzi": "酒店 全天 供应 热水 和 免费 早餐", "pinyin": "Jiǔdiàn quántiān gōngyìng rèshuǐ hé miǎnfèi zǎocān", "indo": "Hotel menyediakan air panas sepanjang hari dan sarapan gratis."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Saluran Distribusi, Membagikan & Faktur",
                "words": [
                    {"hanzi": "渠道", "pinyin": "qúdào", "indo": "saluran / kanal"},
                    {"hanzi": "发放", "pinyin": "fāfàng", "indo": "membagikan / menyalurkan"},
                    {"hanzi": "发票", "pinyin": "fāpiào", "indo": "faktur / nota resmi"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 通过 正规 渠道 购买 演唱会 门票", "pinyin": "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào", "indo": "Mohon beli tiket konser melalui saluran resmi."},
                    {"hanzi": "公司 每月 十号 准时 发放 工资", "pinyin": "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī", "indo": "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh."},
                ],
                "part2Sentences": [
                    {"hanzi": "您好 麻烦 帮我 开 一张 电子 发票", "pinyin": "Nínhǎo máfan bāngwǒ kāi yìzhāng diànzǐ fāpiào", "indo": "Permisi, tolong bantu buatkan selembar faktur elektronik."},
                    {"hanzi": "志愿者 正在 广场 发放 环保 宣传单", "pinyin": "Zhìyuànzhě zhèngzài guǎngchǎng fāfàng huánbǎo xuānchuándān", "indo": "Relawan sedang membagikan brosur lingkungan di alun-alun."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Urusan, Jabatan & Membangun Citra",
                "words": [
                    {"hanzi": "事务", "pinyin": "shìwù", "indo": "urusan / administrasi"},
                    {"hanzi": "职务", "pinyin": "zhíwù", "indo": "jabatan / tugas"},
                    {"hanzi": "树立", "pinyin": "shùlì", "indo": "membangun / menegakkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 每天 要 处理 很多 日常 行政 事务", "pinyin": "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù", "indo": "Dia setiap hari harus menangani banyak urusan administrasi harian."},
                    {"hanzi": "无论 担任 什么 职务 都 要 认真 负责", "pinyin": "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé", "indo": "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh."},
                ],
                "part2Sentences": [
                    {"hanzi": "父母 要 为 孩子 树立 良好的 榜样", "pinyin": "Fùmǔ yào wèi háizi shùlì liánghǎode bǎngyàng", "indo": "Orang tua harus memberikan teladan yang baik bagi anak-anak."},
                    {"hanzi": "优质的 服务 帮 品牌 树立 了 好 口碑", "pinyin": "Yōuzhìde fúwù bāng pǐnpái shùlì le hǎo kǒubēi", "indo": "Layanan berkualitas membantu merek membangun reputasi baik."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mendadak, Meledak & Efek",
                "words": [
                    {"hanzi": "突发", "pinyin": "tūfā", "indo": "mendadak / darurat"},
                    {"hanzi": "爆发", "pinyin": "bàofā", "indo": "meledak / pecah"},
                    {"hanzi": "效应", "pinyin": "xiàoyìng", "indo": "efek / dampak berantai"},
                ],
                "part1Sentences": [
                    {"hanzi": "面对 突发 情况 大家 要 保持 冷静", "pinyin": "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng", "indo": "Menghadapi situasi mendadak, semua orang harus tetap tenang."},
                    {"hanzi": "演出 结束 时 剧场里 爆发 出 热烈 掌声", "pinyin": "Yǎnchū jiéshù shí jùchǎnglǐ bàofā chū rèliè zhǎngshēng", "indo": "Saat pertunjukan usai, tepuk tangan meriah pecah di dalam teater."},
                ],
                "part2Sentences": [
                    {"hanzi": "这部 电影 带动 了 当地 的 旅游 效应", "pinyin": "Zhèbù diànyǐng dàidòng le dāngdì de lǚyóu xiàoyìng", "indo": "Film ini mendorong efek positif bagi pariwisata setempat."},
                    {"hanzi": "社区 定期 演练 如何 应对 突发 事件", "pinyin": "Shèqū dìngqī yǎnliàn rúhé yìngduì tūfā shìjiàn", "indo": "Komunitas rutin berlatih cara menangani kejadian darurat."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Mengikuti, Canggung & Waduk",
                "words": [
                    {"hanzi": "跟随", "pinyin": "gēnsuí", "indo": "mengikuti"},
                    {"hanzi": "尴尬", "pinyin": "gāngà", "indo": "canggung / kikuk"},
                    {"hanzi": "水库", "pinyin": "shuǐkù", "indo": "waduk / bendungan"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 各位 游客 紧紧 跟随 导游 不要 掉队", "pinyin": "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì", "indo": "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal."},
                    {"hanzi": "叫错 别人 的 名字 真是 太 尴尬 了", "pinyin": "Jiàocuò biérén de míngzi zhēnshì tài gāngà le", "indo": "Salah memanggil nama orang lain sungguh sangat canggung."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 很多 市民 喜欢 去 水库 边 钓鱼", "pinyin": "Zhōumò hěnduō shìmín xǐhuan qù shuǐkù biān diàoyú", "indo": "Akhir pekan banyak warga suka memancing di tepi waduk."},
                    {"hanzi": "小狗 每天 都 跟随 主人 去 公园 散步", "pinyin": "Xiǎogǒu měitiān dōu gēnsuí zhǔrén qù gōngyuán sànbù", "indo": "Anak anjing setiap hari mengikuti pemiliknya berjalan-jalan di taman."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Protein & Gatal",
                "words": [
                    {"hanzi": "蛋白质", "pinyin": "dànbáizhì", "indo": "protein"},
                    {"hanzi": "痒", "pinyin": "yǎng", "indo": "gatal"},
                ],
                "part1Sentences": [
                    {"hanzi": "鸡蛋 和 牛奶 含有 丰富的 蛋白质", "pinyin": "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì", "indo": "Telur dan susu mengandung banyak protein."},
                    {"hanzi": "夏天 被 蚊子 咬了 一口 皮肤 很 痒", "pinyin": "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng", "indo": "Di musim panas digigit nyamuk membuat kulit sangat gatal."},
                ],
                "part2Sentences": [
                    {"hanzi": "健身 后 适当 补充 蛋白质 帮助 肌肉 恢复", "pinyin": "Jiànshēn hòu shìdàng bǔchōng dànbáizhì bāngzhù jīròu huīfù", "indo": "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot."},
                    {"hanzi": "皮肤 痒 的 时候 尽量 不要 用手 抓", "pinyin": "Pífū yǎng de shíhou jǐnliàng búyào yòngshǒu zhuā", "indo": "Saat kulit terasa gatal, usahakan jangan menggaruknya dengan tangan."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH3:
        written = write_v2_chapter_files(ch)
        total_files += len(written)
        unit_blocks.append(build_unit_course_kotlin(ch, emoji="", color_hex="0xFF1565C0"))
        print(f"Bab {ch['unitNumber']}: wrote {len(written)} stage files")

    hsk6_part2_path = os.path.join(REPO_DIR, "Hsk6UnitsDataPart2.kt")
    with open(hsk6_part2_path, "r", encoding="utf-8") as f:
        existing = f.read()

    marker = "\n    )\n}"
    assert marker in existing, "Marker not found in Hsk6UnitsDataPart2.kt"
    updated = existing.replace(marker, ",\n" + ",\n".join(unit_blocks) + marker, 1)
    with open(hsk6_part2_path, "w", encoding="utf-8") as f:
        f.write(updated)

    print(f"Done! Wrote {total_files} stage files + appended Bab 241-245 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
