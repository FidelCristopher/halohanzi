#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 2 (Bab 236-240)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH2 = [
    {
        "unitNumber": 236,
        "hskLevel": 6,
        "title": "Ekonomi Makro, Pertumbuhan, Pendapatan & Pasar",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Sesi, Adegan & Mengagumi",
                "words": [
                    {"hanzi": "场次", "pinyin": "chǎngcì", "indo": "jumlah sesi / jadwal"},
                    {"hanzi": "场面", "pinyin": "chǎngmiàn", "indo": "suasana / adegan"},
                    {"hanzi": "观赏", "pinyin": "guānshǎng", "indo": "menikmati pemandangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 电影院 增加了 不少 热门 场次", "pinyin": "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì", "indo": "Akhir pekan bioskop menambah banyak jadwal tayang populer."},
                    {"hanzi": "音乐会 结束 时 现场 场面 非常 热烈", "pinyin": "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè", "indo": "Saat konser berakhir, suasana di lokasi sangat meriah."},
                ],
                "part2Sentences": [
                    {"hanzi": "春天 我们 去 公园 观赏 樱花 吧", "pinyin": "Chūntiān wǒmen qù gōngyuán guānshǎng yīnghuā ba", "indo": "Musim semi ayo kita pergi ke taman menikmati bunga sakura."},
                    {"hanzi": "今天 这部 电影 晚上 还有 两场 场次", "pinyin": "Jīntiān zhèbù diànyǐng wǎnshang háiyǒu liǎngchǎng chǎngcì", "indo": "Hari ini film ini masih ada dua jadwal tayang malam."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Megah, Merata & Siklus",
                "words": [
                    {"hanzi": "宏大", "pinyin": "hóngdà", "indo": "megah / berskala besar"},
                    {"hanzi": "均匀", "pinyin": "jūnyún", "indo": "merata / seimbang"},
                    {"hanzi": "周期", "pinyin": "zhōuqī", "indo": "siklus / periode"},
                ],
                "part1Sentences": [
                    {"hanzi": "这座 新 体育场 的 规模 十分 宏大", "pinyin": "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà", "indo": "Skala stadion baru ini sangat megah."},
                    {"hanzi": "烤 蛋糕 前 要把 奶油 涂 均匀", "pinyin": "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún", "indo": "Sebelum memanggang kue, krim harus dioleskan secara merata."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 新 产品 的 研发 周期 很 短", "pinyin": "Zhège xīn chǎnpǐn de yánfā zhōuqī hěn duǎn", "indo": "Siklus riset dan pengembangan produk baru ini sangat singkat."},
                    {"hanzi": "他 说话 语速 均匀 听起来 很 舒服", "pinyin": "Tā shuōhuà yǔsù jūnyún tīngqǐlái hěn shūfu", "indo": "Kecepatan bicaranya stabil merata sehingga nyaman didengar."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Per Kapita, SDM & Sudut Pandang",
                "words": [
                    {"hanzi": "人均", "pinyin": "rénjūn", "indo": "per kapita / rata-rata"},
                    {"hanzi": "人事", "pinyin": "rénshì", "indo": "sumber daya manusia (HR)"},
                    {"hanzi": "立场", "pinyin": "lìchǎng", "indo": "pendirian / sudut pandang"},
                ],
                "part1Sentences": [
                    {"hanzi": "这家 餐厅 人均 消费 大概 八十 元", "pinyin": "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán", "indo": "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan."},
                    {"hanzi": "明天 上午 人事 部门 会 安排 面试", "pinyin": "Míngtiān shàngwǔ rénshì bùmén huì ānpái miànshì", "indo": "Besok pagi departemen SDM akan menjadwalkan wawancara."},
                ],
                "part2Sentences": [
                    {"hanzi": "讨论 问题 时 要 尊重 别人的 立场", "pinyin": "Tǎolùn wèntí shí yào zūnzhòng biérénde lìchǎng", "indo": "Saat berdiskusi, kita harus menghormati sudut pandang orang lain."},
                    {"hanzi": "这几年 大家 的 人均 收入 提高 了", "pinyin": "Zhèjǐnián dàjiā de rénjūn shōurù tígāo le", "indo": "Beberapa tahun ini pendapatan rata-rata per kapita meningkat."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Memohon, Meminta Bantuan & Masukan",
                "words": [
                    {"hanzi": "求", "pinyin": "qiú", "indo": "meminta / mencari"},
                    {"hanzi": "求助", "pinyin": "qiúzhù", "indo": "meminta bantuan"},
                    {"hanzi": "征求", "pinyin": "zhēngqiú", "indo": "meminta pendapat"},
                ],
                "part1Sentences": [
                    {"hanzi": "遇到 困难 时 别 害怕 向 朋友 求助", "pinyin": "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù", "indo": "Saat menghadapi kesulitan, jangan takut meminta bantuan teman."},
                    {"hanzi": "搬家 前 我 想 征求 一下 家人的 意见", "pinyin": "Bānjiā qián wǒ xiǎng zhēngqiú yíxià jiārénde yìjiàn", "indo": "Sebelum pindah rumah, saya ingin meminta pendapat keluarga dulu."},
                ],
                "part2Sentences": [
                    {"hanzi": "做事 不要 只求 快 不求 好", "pinyin": "Zuòshì búyào zhǐqiú kuài bùqiú hǎo", "indo": "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas."},
                    {"hanzi": "迷路 的 游客 正在 向 警察 求助", "pinyin": "Mílù de yóukè zhèngzài xiàng jǐngchá qiúzhù", "indo": "Wisatawan yang tersesat sedang meminta bantuan kepada polisi."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menunjuk, Memimpin & Arahan",
                "words": [
                    {"hanzi": "指定", "pinyin": "zhǐdìng", "indo": "menentukan / menunjuk"},
                    {"hanzi": "指挥", "pinyin": "zhǐhuī", "indo": "mengarahkan / memimpin"},
                    {"hanzi": "指示", "pinyin": "zhǐshì", "indo": "petunjuk / instruksi"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 把 快递 送到 指定 的 地点", "pinyin": "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn", "indo": "Mohon antar paket ke lokasi yang telah ditentukan."},
                    {"hanzi": "交警 正在 路口 忙着 指挥 交通", "pinyin": "Jiāojǐng zhèngzài lùkǒu mángzhe zhǐhuī jiāotōng", "indo": "Polisi lalu lintas sedang sibuk mengatur lalu lintas di persimpangan."},
                ],
                "part2Sentences": [
                    {"hanzi": "跟着 路牌 指示 走 就 不会 迷路", "pinyin": "Gēnzhe lùpái zhǐshì zǒu jiù búhuì mílù", "indo": "Ikuti petunjuk rambu jalan agar tidak tersesat."},
                    {"hanzi": "大家 在 指定 时间 准时 到达 了", "pinyin": "Dàjiā zài zhǐdìng shíjiān zhǔnshí dàodá le", "indo": "Semua orang tiba tepat pada waktu yang ditentukan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Mengkritik, Mengalami & Terjebak",
                "words": [
                    {"hanzi": "指责", "pinyin": "zhǐzé", "indo": "menyalahkan / mengkritik"},
                    {"hanzi": "历经", "pinyin": "lìjīng", "indo": "melewati / mengalami"},
                    {"hanzi": "陷入", "pinyin": "xiànrù", "indo": "terjebak / tenggelam dalam"},
                ],
                "part1Sentences": [
                    {"hanzi": "出了 问题 应该 解决 而不是 互相 指责", "pinyin": "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé", "indo": "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan."},
                    {"hanzi": "这座 古桥 历经 百年 依然 很 坚固", "pinyin": "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù", "indo": "Jembatan kuno ini melewati seratus tahun dan tetap kokoh."},
                ],
                "part2Sentences": [
                    {"hanzi": "听完 这番话 他 陷入 了 深深 的 思考", "pinyin": "Tīngwán zhèfānhuà tā xiànrù le shēnshēn de sīkǎo", "indo": "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam."},
                    {"hanzi": "别 总是 指责 自己 下次 做好 就 行", "pinyin": "Bié zǒngshì zhǐzé zìjǐ xiàcì zuòhǎo jiù xíng", "indo": "Jangan terus menyalahkan diri sendiri, lain kali kerjakan lebih baik saja."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Catur Go & Satu Per Satu",
                "words": [
                    {"hanzi": "围棋", "pinyin": "wéiqí", "indo": "permainan catur Go"},
                    {"hanzi": "一一", "pinyin": "yīyī", "indo": "satu per satu"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 爸爸 经常 和 邻居 下 围棋", "pinyin": "Zhōumò bàba jīngcháng hé línjū xià wéiqí", "indo": "Akhir pekan Ayah sering bermain catur Go bersama tetangga."},
                    {"hanzi": "老师 对 同学们的 提问 一一 作了 回答", "pinyin": "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá", "indo": "Guru menjawab pertanyaan para siswa satu per satu."},
                ],
                "part2Sentences": [
                    {"hanzi": "学 下 围棋 可以 锻炼 逻辑 思维", "pinyin": "Xué xià wéiqí kěyǐ duànliàn luójí sīwéi", "indo": "Belajar bermain catur Go dapat melatih pola pikir logis."},
                    {"hanzi": "出门 前 请 一一 检查 门窗 是否 关好", "pinyin": "Chūmén qián qǐng yīyī jiǎnchá ménchuāng shìfǒu guānhǎo", "indo": "Sebelum keluar, periksa pintu dan jendela satu per satu."},
                ],
            },
        ],
    },
    {
        "unitNumber": 237,
        "hskLevel": 6,
        "title": "Korporasi, Merger, Akuisisi & Struktur Organisasi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Korporasi, Merger & Tata Kelola",
                "words": [
                    {"hanzi": "集团", "pinyin": "jítuán", "indo": "grup perusahaan / korporasi"},
                    {"hanzi": "合并", "pinyin": "hébìng", "indo": "menggabungkan / merger"},
                    {"hanzi": "治理", "pinyin": "zhìlǐ", "indo": "mengelola / menata"},
                ],
                "part1Sentences": [
                    {"hanzi": "这 两家 公司 决定 明年 正式 合并", "pinyin": "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng", "indo": "Kedua perusahaan ini memutuskan resmi bergabung tahun depan."},
                    {"hanzi": "他 毕业 后 进入 一家 大型 集团 工作", "pinyin": "Tā bìyè hòu jìnrù yìjiā dàxíng jítuán gōngzuò", "indo": "Setelah lulus, dia masuk bekerja di sebuah grup perusahaan besar."},
                ],
                "part2Sentences": [
                    {"hanzi": "经过 多年 治理 这条 河水 变 清澈 了", "pinyin": "Jīngguò duōnián zhìlǐ zhètiáo héshuǐ biàn qīngchè le", "indo": "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih."},
                    {"hanzi": "请 把 这 两个 表格 合并 成 一个", "pinyin": "Qǐng bǎ zhè liǎnggè biǎogé hébìng chéng yígè", "indo": "Tolong gabungkan kedua tabel ini menjadi satu."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Kelompok, Berkumpul & Magang",
                "words": [
                    {"hanzi": "团体", "pinyin": "tuántǐ", "indo": "kelompok / rombongan"},
                    {"hanzi": "团圆", "pinyin": "tuányuán", "indo": "berkumpul kembali"},
                    {"hanzi": "徒弟", "pinyin": "túdì", "indo": "murid magang / anak didik"},
                ],
                "part1Sentences": [
                    {"hanzi": "买 团体 门票 可以 享受 八折 优惠", "pinyin": "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì", "indo": "Membeli tiket rombongan bisa mendapat diskon dua puluh persen."},
                    {"hanzi": "中秋节 是 全家人 团圆 的 好 日子", "pinyin": "Zhōngqiūjié shì quánjiārén tuányuán de hǎo rìzi", "indo": "Festival Pertengahan Musim Gugur adalah hari baik berkumpulnya seluruh keluarga."},
                ],
                "part2Sentences": [
                    {"hanzi": "老 师傅 耐心地 教 徒弟 做 木工", "pinyin": "Lǎo shīfu nàixīnde jiāo túdì zuò mùgōng", "indo": "Pengrajin senior dengan sabar mengajari muridnya bertukang kayu."},
                    {"hanzi": "春节 时 大家 都 盼望 回家 团圆", "pinyin": "Chūnjié shí dàjiā dōu pànwàng huíjiā tuányuán", "indo": "Saat Tahun Baru Imlek, semua orang berharap pulang berkumpul bersama keluarga."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Berkarier, Peluang & Momen Tepat",
                "words": [
                    {"hanzi": "从业", "pinyin": "cóngyè", "indo": "bekerja di bidang profesi"},
                    {"hanzi": "机遇", "pinyin": "jīyù", "indo": "peluang emas"},
                    {"hanzi": "时机", "pinyin": "shíjī", "indo": "momen yang tepat"},
                ],
                "part1Sentences": [
                    {"hanzi": "她 在 教育 行业 从业 已经 十年 了", "pinyin": "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le", "indo": "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun."},
                    {"hanzi": "这次 出差 给 他 带来 了 新 机遇", "pinyin": "Zhècì chūchāi gěi tā dàilái le xīn jīyù", "indo": "Perjalanan dinas kali ini memberinya peluang baru."},
                ],
                "part2Sentences": [
                    {"hanzi": "现在 是 推出 新 产品 的 最佳 时机", "pinyin": "Xiànzài shì tuīchū xīn chǎnpǐn de zuìjiā shíjī", "indo": "Sekarang adalah momen terbaik untuk meluncurkan produk baru."},
                    {"hanzi": "机会 总是 留给 抓住 机遇 的 人", "pinyin": "Jīhuì zǒngshì liúgěi zhuāzhù jīyù de rén", "indo": "Kesempatan selalu berpihak pada orang yang menangkap peluang."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Pengumuman, Hal Penting & Setelahnya",
                "words": [
                    {"hanzi": "启事", "pinyin": "qǐshì", "indo": "pengumuman / iklan singkat"},
                    {"hanzi": "事项", "pinyin": "shìxiàng", "indo": "hal / poin penting"},
                    {"hanzi": "事后", "pinyin": "shìhòu", "indo": "setelah kejadian"},
                ],
                "part1Sentences": [
                    {"hanzi": "小区 门口 贴了 一张 寻物 启事", "pinyin": "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì", "indo": "Di gerbang kompleks ditempel selembar pengumuman barang hilang."},
                    {"hanzi": "出发 前 请 仔细 阅读 注意 事项", "pinyin": "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng", "indo": "Sebelum berangkat, harap baca poin-poin penting dengan saksama."},
                ],
                "part2Sentences": [
                    {"hanzi": "事后 他 才 发现 自己 忘带 钥匙 了", "pinyin": "Shìhòu tā cái fāxiàn zìjǐ wàngdài yàoshi le", "indo": "Setelah kejadian itu, dia baru sadar lupa membawa kunci."},
                    {"hanzi": "合同 里 写清了 所有 合作 事项", "pinyin": "Hétong lǐ xiěqīngle suǒyǒu hézuò shìxiàng", "indo": "Di dalam kontrak tertulis jelas seluruh poin kerja sama."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Bertengkar, Berkelahi & Kokoh",
                "words": [
                    {"hanzi": "吵架", "pinyin": "chǎojià", "indo": "bertengkar mulut"},
                    {"hanzi": "打架", "pinyin": "dǎjià", "indo": "berkelahi"},
                    {"hanzi": "牢", "pinyin": "láo", "indo": "kuat / kokoh"},
                ],
                "part1Sentences": [
                    {"hanzi": "夫妻 之间 偶尔 吵架 很 正常", "pinyin": "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng", "indo": "Pasangan suami istri sesekali bertengkar itu hal biasa."},
                    {"hanzi": "小朋友 之间 要 友好 相处 别 打架", "pinyin": "Xiǎopéngyou zhījiān yào yǒuhǎo xiāngchǔ bié dǎjià", "indo": "Sesama anak-anak harus rukun, jangan berkelahi."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 绳结 系得 很 牢 不 会 松开", "pinyin": "Zhège shéngjié jìde hěn láo bù huì sōngkāi", "indo": "Simpul tali ini diikat sangat kuat, tidak akan lepas."},
                    {"hanzi": "他们 昨天 吵架 了 今天 又 和好 了", "pinyin": "Tāmen zuótiān chǎojià le jīntiān yòu héhǎo le", "indo": "Mereka kemarin bertengkar, hari ini sudah berbaikan lagi."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Masa Muda, Masehi & Anak Panah",
                "words": [
                    {"hanzi": "青春", "pinyin": "qīngchūn", "indo": "masa muda"},
                    {"hanzi": "公元", "pinyin": "gōngyuán", "indo": "tarikh Masehi"},
                    {"hanzi": "箭", "pinyin": "jiàn", "indo": "anak panah"},
                ],
                "part1Sentences": [
                    {"hanzi": "大学 四年 是 我 最 美好 的 青春", "pinyin": "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn", "indo": "Empat tahun kuliah adalah masa muda terindah saya."},
                    {"hanzi": "这座 寺庙 建于 公元 五百 年 左右", "pinyin": "Zhèzuò sìmiào jiànyú gōngyuán wǔbǎi nián zuǒyòu", "indo": "Kuil ini dibangun sekitar tahun lima ratus Masehi."},
                ],
                "part2Sentences": [
                    {"hanzi": "运动员 拉开 弓 把 箭 射向 靶心", "pinyin": "Yùndòngyuán lākāi gōng bǎ jiàn shèxiàng bǎxīn", "indo": "Atlet menarik busur dan melesatkan anak panah ke titik tengah sasaran."},
                    {"hanzi": "珍惜 青春 时光 多 做 有意义 的 事", "pinyin": "Zhēnxī qīngchūn shíguāng duō zuò yǒuyìyì de shì", "indo": "Hargai masa muda dan lakukan lebih banyak hal bermakna."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Kura-Kura & Tenggelam",
                "words": [
                    {"hanzi": "乌龟", "pinyin": "wūguī", "indo": "kura-kura"},
                    {"hanzi": "淹没", "pinyin": "yānmò", "indo": "menenggelamkan / merendam"},
                ],
                "part1Sentences": [
                    {"hanzi": "池塘 边 有 两只 小 乌龟 在 晒太阳", "pinyin": "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng", "indo": "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur."},
                    {"hanzi": "暴雨 过后 河水 淹没 了 低洼 的 路面", "pinyin": "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn", "indo": "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah."},
                ],
                "part2Sentences": [
                    {"hanzi": "热烈的 掌声 淹没 了 主持人 的 声音", "pinyin": "Rèliède zhǎngshēng yānmò le zhǔchírén de shēngyīn", "indo": "Tepuk tangan meriah menenggelamkan suara pembawa acara."},
                    {"hanzi": "虽然 乌龟 爬得慢 但 它 一直 没 放弃", "pinyin": "Suīrán wūguī pádemàn dàn tā yìzhí méi fàngqì", "indo": "Meskipun kura-kura merangkak pelan, ia tidak pernah menyerah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 238,
        "hskLevel": 6,
        "title": "Keuangan, Investasi, Saham, Pajak & Aset",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Keuangan, Aset & Kekayaan",
                "words": [
                    {"hanzi": "金融", "pinyin": "jīnróng", "indo": "keuangan / finansial"},
                    {"hanzi": "财产", "pinyin": "cáichǎn", "indo": "harta / properti"},
                    {"hanzi": "财富", "pinyin": "cáifù", "indo": "kekayaan"},
                ],
                "part1Sentences": [
                    {"hanzi": "姐姐 在 金融 中心 的 银行 工作", "pinyin": "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò", "indo": "Kakak perempuan bekerja di bank di pusat keuangan."},
                    {"hanzi": "出门 旅游 时 要 保管好 个人 财产", "pinyin": "Chūmén lǚyóu shí yào bǎoguǎnhǎo gèrén cáichǎn", "indo": "Saat bepergian wisata, jagalah harta pribadi dengan baik."},
                ],
                "part2Sentences": [
                    {"hanzi": "健康 是 人生 最 宝贵 的 财富", "pinyin": "Jiànkāng shì rénshēng zuì bǎoguì de cáifù", "indo": "Kesehatan adalah kekayaan paling berharga dalam hidup."},
                    {"hanzi": "他 大学 学的 专业 是 国际 金融", "pinyin": "Tā dàxué xuéde zhuānyè shì guójì jīnróng", "indo": "Jurusan yang dia ambil saat kuliah adalah keuangan internasional."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Urusan Keuangan, Mengelola Uang & Modal",
                "words": [
                    {"hanzi": "财务", "pinyin": "cáiwù", "indo": "urusan keuangan"},
                    {"hanzi": "理财", "pinyin": "lǐcái", "indo": "mengelola keuangan"},
                    {"hanzi": "资本", "pinyin": "zīběn", "indo": "modal"},
                ],
                "part1Sentences": [
                    {"hanzi": "月底 财务 部门 通常 非常 忙碌", "pinyin": "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù", "indo": "Di akhir bulan, departemen keuangan biasanya sangat sibuk."},
                    {"hanzi": "年轻人 早点 学习 理财 很有 必要", "pinyin": "Niánqīngrén zǎodiǎn xuéxí lǐcái hěnyǒu bìyào", "indo": "Anak muda sangat perlu belajar mengelola keuangan sejak dini."},
                ],
                "part2Sentences": [
                    {"hanzi": "创业 初期 需要 准备 充足 的 资本", "pinyin": "Chuàngyè chūqī xūyào zhǔnbèi chōngzú de zīběn", "indo": "Pada tahap awal merintis usaha, perlu menyiapkan modal yang cukup."},
                    {"hanzi": "合理的 理财 可以 让 生活 更 安心", "pinyin": "Hélǐde lǐcái kěyǐ ràng shēnghuó gèng ānxīn", "indo": "Pengelolaan keuangan yang bijak membuat hidup lebih tenang."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Investasi, Saham & Main Saham",
                "words": [
                    {"hanzi": "投资", "pinyin": "tóuzī", "indo": "investasi / berinvestasi"},
                    {"hanzi": "股票", "pinyin": "gǔpiào", "indo": "saham"},
                    {"hanzi": "炒股", "pinyin": "chǎogǔ", "indo": "bermain saham"},
                ],
                "part1Sentences": [
                    {"hanzi": "投资 有 风险 做 决定 前 要 谨慎", "pinyin": "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn", "indo": "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan."},
                    {"hanzi": "这家 科技 公司 的 股票 最近 涨了", "pinyin": "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle", "indo": "Saham perusahaan teknologi ini belakangan ini naik."},
                ],
                "part2Sentences": [
                    {"hanzi": "叔叔 退休 后 偶尔 用 闲钱 炒股", "pinyin": "Shūshu tuìxiū hòu ǒu'ěr yòng xiánqián chǎogǔ", "indo": "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin."},
                    {"hanzi": "学习 新 技能 是 最 好的 自我 投资", "pinyin": "Xuéxí xīn jìnéng shì zuì hǎode zìwǒ tóuzī", "indo": "Mempelajari keterampilan baru adalah investasi diri terbaik."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Dana, Go Public & Aset",
                "words": [
                    {"hanzi": "基金", "pinyin": "jījīn", "indo": "reksa dana / dana"},
                    {"hanzi": "上市", "pinyin": "shàngshì", "indo": "melantai di bursa / rilis"},
                    {"hanzi": "资产", "pinyin": "zīchǎn", "indo": "aset"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 每月 定投 一点 指数 基金", "pinyin": "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn", "indo": "Saya rutin menabung sedikit di reksa dana indeks setiap bulan."},
                    {"hanzi": "今年 的 新鲜 草莓 已经 提前 上市 了", "pinyin": "Jīnnián de xīnxiān cǎoméi yǐjīng tíqián shàngshì le", "indo": "Stroberi segar tahun ini sudah rilis di pasar lebih awal."},
                ],
                "part2Sentences": [
                    {"hanzi": "房子 和 存款 都 属于 家庭 资产", "pinyin": "Fángzi hé cúnkuǎn dōu shǔyú jiātíng zīchǎn", "indo": "Rumah dan tabungan semuanya termasuk aset keluarga."},
                    {"hanzi": "那家 创业 公司 去年 成功 上市 了", "pinyin": "Nàjiā chuàngyè gōngsī qùnián chénggōng shàngshì le", "indo": "Perusahaan rintisan itu berhasil melantai di bursa tahun lalu."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Nominal, Uang & Kupon",
                "words": [
                    {"hanzi": "金额", "pinyin": "jīn'é", "indo": "jumlah nominal uang"},
                    {"hanzi": "金钱", "pinyin": "jīnqián", "indo": "uang"},
                    {"hanzi": "券", "pinyin": "quàn", "indo": "kupon / voucher"},
                ],
                "part1Sentences": [
                    {"hanzi": "付款 前 请 核对 一下 账单 金额", "pinyin": "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é", "indo": "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu."},
                    {"hanzi": "有些 东西 是 金钱 买 不 到 的", "pinyin": "Yǒuxiē dōngxi shì jīnqián mǎi bú dào de", "indo": "Ada beberapa hal yang tidak dapat dibeli dengan uang."},
                ],
                "part2Sentences": [
                    {"hanzi": "我 领了 一张 咖啡店 的 优惠 券", "pinyin": "Wǒ lǐngle yìzhāng kāfēidiàn de yōuhuì quàn", "indo": "Saya mendapatkan selembar kupon diskon kedai kopi."},
                    {"hanzi": "转账 时 千万 别 输错 金额", "pinyin": "Zhuǎnzhàng shí qiānwàn bié shūcuò jīn'é", "indo": "Saat mentransfer, jangan sampai salah memasukkan nominal uang."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Bebas Pajak, Restitusi & Memilih",
                "words": [
                    {"hanzi": "免税", "pinyin": "miǎnshuì", "indo": "bebas bea / bebas pajak"},
                    {"hanzi": "退税", "pinyin": "tuìshuì", "indo": "pengembalian pajak"},
                    {"hanzi": "投票", "pinyin": "tóupiào", "indo": "memberikan suara / voting"},
                ],
                "part1Sentences": [
                    {"hanzi": "朋友 托我 在 机场 免税店 买 香水", "pinyin": "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ", "indo": "Teman menitip saya membeli parfum di toko bebas bea bandara."},
                    {"hanzi": "在 机场 办理 退税 需要 出示 发票", "pinyin": "Zài jīchǎng bànlǐ tuìshuì xūyào chūshì fāpiào", "indo": "Mengurus pengembalian pajak di bandara perlu menunjukkan struk."},
                ],
                "part2Sentences": [
                    {"hanzi": "大家 正在 投票 决定 团建 地点", "pinyin": "Dàjiā zhèngzài tóupiào juédìng tuánjiàn dìdiǎn", "indo": "Semua orang sedang voting menentukan lokasi acara kebersamaan tim."},
                    {"hanzi": "离境 前 记得 留出 时间 去 退税", "pinyin": "Líjìng qián jìde liúchū shíjiān qù tuìshuì", "indo": "Sebelum keberangkatan, ingat sisakan waktu untuk mengurus pengembalian pajak."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Lotere & Sosis",
                "words": [
                    {"hanzi": "彩票", "pinyin": "cǎipiào", "indo": "tiket lotere"},
                    {"hanzi": "香肠", "pinyin": "xiāngcháng", "indo": "sosis"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 偶尔 买 一张 彩票 碰碰 运气", "pinyin": "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì", "indo": "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan."},
                    {"hanzi": "早餐 我 喜欢 吃 煎蛋 配 烤 香肠", "pinyin": "Zǎocān wǒ xǐhuan chī jiāndàn pèi kǎo xiāngcháng", "indo": "Untuk sarapan, saya suka makan telur goreng dengan sosis panggang."},
                ],
                "part2Sentences": [
                    {"hanzi": "冰箱 里 还 剩下 两根 广式 香肠", "pinyin": "Bīngxiāng lǐ hái shèngxià liǎnggēn Guǎngshì xiāngcháng", "indo": "Di dalam kulkas masih tersisa dua batang sosis gaya Kanton."},
                    {"hanzi": "中 彩票 的 概率 其实 非常 低", "pinyin": "Zhòng cǎipiào de gàilǜ qíshí fēicháng dī", "indo": "Kemungkinan memenangkan lotere sebenarnya sangat rendah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 239,
        "hskLevel": 6,
        "title": "Perdagangan Internasional, Ekspor-Impor & Bea Cukai",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Perdagangan, Merek Dagang & Pengeluaran",
                "words": [
                    {"hanzi": "贸易", "pinyin": "màoyì", "indo": "perdagangan"},
                    {"hanzi": "商标", "pinyin": "shāngbiāo", "indo": "merek dagang"},
                    {"hanzi": "支出", "pinyin": "zhīchū", "indo": "pengeluaran"},
                ],
                "part1Sentences": [
                    {"hanzi": "两国 之间 的 贸易 往来 越来越 频繁", "pinyin": "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán", "indo": "Hubungan perdagangan antara kedua negara semakin sering."},
                    {"hanzi": "设计 好 品牌 后 要 及时 注册 商标", "pinyin": "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo", "indo": "Setelah merancang merek, harus segera mendaftarkan merek dagang."},
                ],
                "part2Sentences": [
                    {"hanzi": "记账 能 帮 我们 控制 日常 支出", "pinyin": "Jìzhàng néng bāng wǒmen kòngzhì rìcháng zhīchū", "indo": "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian."},
                    {"hanzi": "他 在 一家 外贸 公司 做 国际 贸易", "pinyin": "Tā zài yìjiā wàimào gōngsī zuò guójì màoyì", "indo": "Dia bekerja di bidang perdagangan internasional di perusahaan ekspor-impor."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Hasil Produksi, Menunjukkan & Laporan",
                "words": [
                    {"hanzi": "产出", "pinyin": "chǎnchū", "indo": "hasil produksi / output"},
                    {"hanzi": "出示", "pinyin": "chūshì", "indo": "menunjukkan"},
                    {"hanzi": "汇报", "pinyin": "huìbào", "indo": "melaporkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "进站 时 请 主动 出示 您的 身份证", "pinyin": "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng", "indo": "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif."},
                    {"hanzi": "周五 下午 我 要 向 经理 汇报 进度", "pinyin": "Zhōuwǔ xiàwǔ wǒ yào xiàng jīnglǐ huìbào jìndù", "indo": "Jumat sore saya harus melaporkan progres kepada manajer."},
                ],
                "part2Sentences": [
                    {"hanzi": "提高 效率 后 工厂 的 产出 增加了", "pinyin": "Tígāo xiàolǜ hòu gōngchǎng de chǎnchū zēngjiāle", "indo": "Setelah efisiensi meningkat, hasil produksi pabrik bertambah."},
                    {"hanzi": "结账 时 请 出示 会员卡 积分", "pinyin": "Jiézhàng shí qǐng chūshì huìyuánkǎ jīfēn", "indo": "Saat membayar di kasir, silakan tunjukkan kartu anggota untuk poin."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Terkenal, Unggul & Industri",
                "words": [
                    {"hanzi": "出名", "pinyin": "chūmíng", "indo": "terkenal"},
                    {"hanzi": "杰出", "pinyin": "jiéchū", "indo": "luar biasa / unggul"},
                    {"hanzi": "业", "pinyin": "yè", "indo": "industri / bidang usaha"},
                ],
                "part1Sentences": [
                    {"hanzi": "这家 老字号 面馆 在 当地 很 出名", "pinyin": "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng", "indo": "Kedai mi legendaris ini sangat terkenal di daerah setempat."},
                    {"hanzi": "她 是 一位 非常 杰出 的 建筑 设计师", "pinyin": "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī", "indo": "Dia adalah seorang arsitek yang sangat unggul."},
                ],
                "part2Sentences": [
                    {"hanzi": "近几年 旅游 业 发展 得 非常 迅速", "pinyin": "Jìnjǐnián lǚyóu yè fāzhǎn de fēicháng xùnsù", "indo": "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat."},
                    {"hanzi": "这个 小镇 以 制作 手工 陶瓷 而 出名", "pinyin": "Zhège xiǎozhèn yǐ zhìzuò shǒugōng táocí ér chūmíng", "indo": "Kota kecil ini terkenal karena kerajinan keramik buatannya."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Karena, Mudah & Mengirim Uang",
                "words": [
                    {"hanzi": "出于", "pinyin": "chūyú", "indo": "karena / didasari oleh"},
                    {"hanzi": "易于", "pinyin": "yìyú", "indo": "mudah untuk"},
                    {"hanzi": "汇", "pinyin": "huì", "indo": "mengirim uang / berkumpul"},
                ],
                "part1Sentences": [
                    {"hanzi": "出于 安全 考虑 请 大家 系好 安全带", "pinyin": "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài", "indo": "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman."},
                    {"hanzi": "这种 材料 轻便 而且 易于 清洗", "pinyin": "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ", "indo": "Bahan ini ringan dan mudah dibersihkan."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 昨天 去 银行 给 弟弟 汇了 学费", "pinyin": "Māma zuótiān qù yínháng gěi dìdi huìle xuéfèi", "indo": "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik."},
                    {"hanzi": "他 提出 这个 建议 完全 是 出于 好意", "pinyin": "Tā tíchū zhège jiànyì wánquán shì chūyú hǎoyì", "indo": "Dia mengajukan saran ini sepenuhnya karena niat baik."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Dari Luar, Pinggiran Kota & Keponakan",
                "words": [
                    {"hanzi": "外来", "pinyin": "wàilái", "indo": "dari luar / asing"},
                    {"hanzi": "郊外", "pinyin": "jiāowài", "indo": "pinggiran kota"},
                    {"hanzi": "外甥", "pinyin": "wàisheng", "indo": "keponakan laki-laki"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 我们 开车 去 郊外 露营 野餐", "pinyin": "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān", "indo": "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik."},
                    {"hanzi": "小区 规定 外来 车辆 需要 登记 进入", "pinyin": "Xiǎoqū guīdìng wàilái chēliàng xūyào dēngjì jìnrù", "indo": "Aturan kompleks mewajibkan kendaraan dari luar mendaftar saat masuk."},
                ],
                "part2Sentences": [
                    {"hanzi": "我 的 小 外甥 今年 刚 上 小学", "pinyin": "Wǒ de xiǎo wàisheng jīnnián gāng shàng xiǎoxué", "indo": "Keponakan laki-laki saya tahun ini baru masuk sekolah dasar."},
                    {"hanzi": "郊外 的 空气 比 市中心 清新 多了", "pinyin": "Jiāowài de kōngqì bǐ shìzhōngxīn qīngxīn duōle", "indo": "Udara di pinggiran kota jauh lebih segar daripada pusat kota."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Paru-Paru, Bedah & Gandum",
                "words": [
                    {"hanzi": "肺", "pinyin": "fèi", "indo": "paru-paru"},
                    {"hanzi": "外科", "pinyin": "wàikē", "indo": "bedah / poli bedah"},
                    {"hanzi": "小麦", "pinyin": "xiǎomài", "indo": "gandum"},
                ],
                "part1Sentences": [
                    {"hanzi": "多 呼吸 新鲜 空气 对 肺 很 有好处", "pinyin": "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù", "indo": "Banyak menghirup udara segar sangat baik bagi paru-paru."},
                    {"hanzi": "他 的 哥哥 是 一名 优秀的 外科 医生", "pinyin": "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng", "indo": "Kakak laki-lakinya adalah seorang dokter bedah yang hebat."},
                ],
                "part2Sentences": [
                    {"hanzi": "北方 农田 里 种着 大片 金黄的 小麦", "pinyin": "Běifāng nóngtián lǐ zhòngzhe dàpiàn jīnhuángde xiǎomài", "indo": "Di ladang utara terhampar luas tanaman gandum berwarna keemasan."},
                    {"hanzi": "医生 建议 少 抽烟 保护 肺部 健康", "pinyin": "Yīshēng jiànyì shǎo chōuyān bǎohù fèibù jiànkāng", "indo": "Dokter menyarankan kurangi merokok demi menjaga kesehatan paru-paru."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Raja & Bulan",
                "words": [
                    {"hanzi": "国王", "pinyin": "guówáng", "indo": "raja"},
                    {"hanzi": "月球", "pinyin": "yuèqiú", "indo": "bulan (satelit bumi)"},
                ],
                "part1Sentences": [
                    {"hanzi": "童话 故事 里 有一位 善良的 国王", "pinyin": "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng", "indo": "Di dalam cerita dongeng ada seorang raja yang baik hati."},
                    {"hanzi": "人类 早就 实现了 登上 月球 的 梦想", "pinyin": "Rénlèi zǎojiù shíxiànle dēngshàng yuèqiú de mèngxiǎng", "indo": "Manusia sejak lama telah mewujudkan impian mendarat di bulan."},
                ],
                "part2Sentences": [
                    {"hanzi": "用 望远镜 可以 清楚 看到 月球 表面", "pinyin": "Yòng wàngyuǎnjìng kěyǐ qīngchu kàndào yuèqiú biǎomiàn", "indo": "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas."},
                    {"hanzi": "狮子 常常 被 人们 称为 森林 国王", "pinyin": "Shīzi chángcháng bèi rénmen chēngwéi sēnlín guówáng", "indo": "Singa sering dijuluki oleh orang-orang sebagai raja hutan."},
                ],
            },
        ],
    },
    {
        "unitNumber": 240,
        "hskLevel": 6,
        "title": "Strategi Bisnis, Persaingan, Merek & Konsumen",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Laris, Promosi & Produk Olahan",
                "words": [
                    {"hanzi": "畅销", "pinyin": "chàngxiāo", "indo": "laris manis"},
                    {"hanzi": "推销", "pinyin": "tuīxiāo", "indo": "mempromosikan / menjual"},
                    {"hanzi": "制品", "pinyin": "zhìpǐn", "indo": "produk olahan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这本 新 出版 的 小说 非常 畅销", "pinyin": "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo", "indo": "Novel yang baru terbit ini sangat laris manis."},
                    {"hanzi": "销售员 热情地 向 顾客 推销 新 款式", "pinyin": "Xiāoshòuyuán rèqíngde xiàng gùkè tuīxiāo xīn kuǎnshì", "indo": "Tenaga penjual dengan ramah mempromosikan model baru kepada pelanggan."},
                ],
                "part2Sentences": [
                    {"hanzi": "我们 平时 应该 尽量 少用 塑料 制品", "pinyin": "Wǒmen píngshí yīnggāi jǐnliàng shǎoyòng sùliào zhìpǐn", "indo": "Sehari-hari kita sebaiknya mengurangi penggunaan produk plastik."},
                    {"hanzi": "这款 保温杯 是 店里 最 畅销 的 商品", "pinyin": "Zhèkuǎn bǎowēnbēi shì diànlǐ zuì chàngxiāo de shāngpǐn", "indo": "Tumbler ini adalah barang paling laris di toko."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Pasar Saham, Membatalkan & Rekrutmen",
                "words": [
                    {"hanzi": "股市", "pinyin": "gǔshì", "indo": "pasar saham"},
                    {"hanzi": "撤销", "pinyin": "chèxiāo", "indo": "membatalkan"},
                    {"hanzi": "招", "pinyin": "zhāo", "indo": "merekrut / mencari"},
                ],
                "part1Sentences": [
                    {"hanzi": "今天 股市 行情 不错 很多 板块 上涨", "pinyin": "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng", "indo": "Kondisi pasar saham hari ini bagus, banyak sektor naik."},
                    {"hanzi": "因为 计划 变更 我们 撤销 了 原先的 订单", "pinyin": "Yīnwèi jìhuà biàngēng wǒmen chèxiāo le yuánxiānde dìngdān", "indo": "Karena perubahan rencana, kami membatalkan pesanan sebelumnya."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 新开 的 书店 正在 招 兼职 店员", "pinyin": "Zhèjiā xīnkāi de shūdiàn zhèngzài zhāo jiānzhí diànyuán", "indo": "Toko buku yang baru buka ini sedang merekrut pegawai paruh waktu."},
                    {"hanzi": "如果你 改变 主意 随时 可以 撤销 申请", "pinyin": "Rúguǒnǐ gǎibiàn zhǔyì suíshí kěyǐ chèxiāo shēnqǐng", "indo": "Jika kamu berubah pikiran, permohonan bisa dibatalkan kapan saja."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Koordinasi, Celah & Terputus",
                "words": [
                    {"hanzi": "对接", "pinyin": "duìjiē", "indo": "menghubungkan / koordinasi"},
                    {"hanzi": "漏洞", "pinyin": "lòudòng", "indo": "celah / kekurangan"},
                    {"hanzi": "中断", "pinyin": "zhōngduàn", "indo": "terputus / terhenti"},
                ],
                "part1Sentences": [
                    {"hanzi": "明天 我 去 和 合作方 对接 活动 细节", "pinyin": "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié", "indo": "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara."},
                    {"hanzi": "工程师 很快 修复 了 这个 系统 漏洞", "pinyin": "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng", "indo": "Insinyur dengan cepat memperbaiki celah sistem ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "刚才 突然 停电 导致 会议 暂时 中断", "pinyin": "Gāngcái tūrán tíngdiàn dǎozhì huìyì zànshí zhōngduàn", "indo": "Barusan listrik padam mendadak sehingga rapat terhenti sementara."},
                    {"hanzi": "两个 团队 对接 顺畅 项目 进展 很 快", "pinyin": "Liǎnggè tuánduì duìjiē shùnchàng xiàngmù jìnzhǎn hěn kuài", "indo": "Koordinasi kedua tim lancar sehingga progres proyek sangat cepat."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Berjuang, Menghadapi & Berlawanan",
                "words": [
                    {"hanzi": "斗争", "pinyin": "dòuzhēng", "indo": "berjuang / perjuangan"},
                    {"hanzi": "对抗", "pinyin": "duìkàng", "indo": "menghadapi / melawan"},
                    {"hanzi": "对立", "pinyin": "duìlì", "indo": "berlawanan / bertentangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 勇敢地 与 病魔 斗争 终于 康复 了", "pinyin": "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le", "indo": "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh."},
                    {"hanzi": "这 场 篮球 对抗 赛 打得 十分 精彩", "pinyin": "Zhè chǎng lánqiú duìkàng sài dǎde shífēn jīngcǎi", "indo": "Pertandingan basket saling berhadapan ini berlangsung sangat seru."},
                ],
                "part2Sentences": [
                    {"hanzi": "其实 我们 的 观点 并不 完全 对立", "pinyin": "Qíshí wǒmen de guāndiǎn bìngbù wánquán duìlì", "indo": "Sebenarnya pandangan kita tidak sepenuhnya bertentangan."},
                    {"hanzi": "规律 作息 能 帮助 身体 对抗 疲劳", "pinyin": "Guīlǜ zuòxī néng bāngzhù shēntǐ duìkàng píláo", "indo": "Pola istirahat teratur membantu tubuh melawan kelelahan."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Berdebat, Memperebutkan & Di Tempat",
                "words": [
                    {"hanzi": "争吵", "pinyin": "zhēngchǎo", "indo": "berdebat / bertengkar"},
                    {"hanzi": "争夺", "pinyin": "zhēngduó", "indo": "memperebutkan"},
                    {"hanzi": "当场", "pinyin": "dāngchǎng", "indo": "di tempat / seketika"},
                ],
                "part1Sentences": [
                    {"hanzi": "遇到 分歧 要 冷静 沟通 不要 争吵", "pinyin": "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo", "indo": "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar."},
                    {"hanzi": "两支 强队 正在 决赛 中 争夺 冠军", "pinyin": "Liǎngzhī qiángduì zhèngzài juésài zhōng zhēngduó guànjūn", "indo": "Dua tim kuat sedang memperebutkan gelar juara di babak final."},
                ],
                "part2Sentences": [
                    {"hanzi": "魔术师 的 表演 赢得 了 观众 当场 喝彩", "pinyin": "Móshùshī de biǎoyǎn yíngdé le guānzhòng dāngchǎng hècǎi", "indo": "Pertunjukan pesulap itu langsung mendapat sorakan penonton di tempat."},
                    {"hanzi": "比赛 结束 后 裁判 当场 宣布 了 成绩", "pinyin": "Bǐsài jiéshù hòu cáipàn dāngchǎng xuānbù le chéngjì", "indo": "Setelah pertandingan usai, wasit langsung mengumumkan hasil di tempat."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Simetris, Merah Muda & Menempel",
                "words": [
                    {"hanzi": "对称", "pinyin": "duìchèn", "indo": "simetris"},
                    {"hanzi": "粉", "pinyin": "fěn", "indo": "bubuk / merah muda"},
                    {"hanzi": "粘", "pinyin": "zhān", "indo": "menempel / merekat"},
                ],
                "part1Sentences": [
                    {"hanzi": "中国 传统 建筑 非常 讲究 左右 对称", "pinyin": "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn", "indo": "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan."},
                    {"hanzi": "春天 公园 里 开满了 粉 红色 的 桃花", "pinyin": "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā", "indo": "Di musim semi taman dipenuhi bunga persik berwarna merah muda."},
                ],
                "part2Sentences": [
                    {"hanzi": "请 用 胶水 把 这张 照片 粘在 本子上", "pinyin": "Qǐng yòng jiāoshuǐ bǎ zhèzhāng zhàopiàn zhānzài běnzishàng", "indo": "Tolong tempel foto ini di buku catatan dengan lem."},
                    {"hanzi": "蝴蝶 的 两只 翅膀 图案 完全 对称", "pinyin": "Húdié de liǎngzhī chìbǎng tú'àn wánquán duìchèn", "indo": "Pola kedua sayap kupu-kupu itu sepenuhnya simetris."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Menembak & Pencuri",
                "words": [
                    {"hanzi": "射", "pinyin": "shè", "indo": "menembak / memancar"},
                    {"hanzi": "小偷儿", "pinyin": "xiǎotōur", "indo": "pencuri"},
                ],
                "part1Sentences": [
                    {"hanzi": "清晨 温暖的 阳光 射 进 了 卧室", "pinyin": "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì", "indo": "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur."},
                    {"hanzi": "在 人多 的 车站 要 小心 防范 小偷儿", "pinyin": "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur", "indo": "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri."},
                ],
                "part2Sentences": [
                    {"hanzi": "前锋 抓住 机会 一脚 把 球 射进 球门", "pinyin": "Qiánfēng zhuāzhù jīhuì yìjiǎo bǎ qiú shèjìn qiúmén", "indo": "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang."},
                    {"hanzi": "警察 很快 抓住了 那个 偷 自行车 的 小偷儿", "pinyin": "Jǐngchá hěnkuài zhuāzhùle nàgè tōu zìxíngchē de xiǎotōur", "indo": "Polisi dengan cepat menangkap pencuri sepeda itu."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH2:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 236-240 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
