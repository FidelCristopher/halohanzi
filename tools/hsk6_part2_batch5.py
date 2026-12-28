#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 5 (Bab 251-255)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH5 = [
    {
        "unitNumber": 251,
        "hskLevel": 6,
        "title": "Hak Asasi, Kewarganegaraan, Demokrasi & Partisipasi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Warga Negara, Demokrasi & Setara",
                "words": [
                    {"hanzi": "公民", "pinyin": "gōngmín", "indo": "warga negara"},
                    {"hanzi": "民主", "pinyin": "mínzhǔ", "indo": "demokrasi"},
                    {"hanzi": "平等", "pinyin": "píngděng", "indo": "setara"},
                ],
                "part1Sentences": [
                    {"hanzi": "爱护 公共 环境 是 每个 公民 的 责任", "pinyin": "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn", "indo": "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara."},
                    {"hanzi": "我们 团队 讨论 问题 的 气氛 非常 民主", "pinyin": "Wǒmen tuánduì tǎolùn wèntí de qìfēn fēicháng mínzhǔ", "indo": "Suasana diskusi tim kami sangat demokratis."},
                ],
                "part2Sentences": [
                    {"hanzi": "朋友 之间 应该 互相 尊重 平等 相处", "pinyin": "Péngyou zhījiān yīnggāi hùxiāng zūnzhòng píngděng xiāngchǔ", "indo": "Antarteman harus saling menghormati dan bergaul setara."},
                    {"hanzi": "每个 人 都 享有 平等 的 受教育 机会", "pinyin": "Měigè rén dōu xiǎngyǒu píngděng de shòujiàoyù jīhuì", "indo": "Setiap orang memiliki kesempatan pendidikan yang setara."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Terpilih, Seleksi & Menilai",
                "words": [
                    {"hanzi": "当选", "pinyin": "dāngxuǎn", "indo": "terpilih"},
                    {"hanzi": "入选", "pinyin": "rùxuǎn", "indo": "lolos seleksi / terpilih"},
                    {"hanzi": "评选", "pinyin": "píngxuǎn", "indo": "memilih / menilai"},
                ],
                "part1Sentences": [
                    {"hanzi": "大家 一致 投票 他 顺利 当选 为 班长", "pinyin": "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng", "indo": "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas."},
                    {"hanzi": "他 拍的 风景照 入选 了 市级 摄影展", "pinyin": "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn", "indo": "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota."},
                ],
                "part2Sentences": [
                    {"hanzi": "年底 公司 评选 出了 十位 优秀 员工", "pinyin": "Niándǐ gōngsī píngxuǎn chūle shíwèi yōuxiù yuángōng", "indo": "Akhir tahun perusahaan memilih sepuluh karyawan terbaik."},
                    {"hanzi": "恭喜 你 的 文章 入选 本期 校刊", "pinyin": "Gōngxǐ nǐ de wénzhāng rùxuǎn běnqī xiàokān", "indo": "Selamat, artikelmu terpilih masuk majalah sekolah edisi ini."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Menyaring, Menyeleksi & Mata Kuliah Pilihan",
                "words": [
                    {"hanzi": "筛选", "pinyin": "shāixuǎn", "indo": "menyaring / memfilter"},
                    {"hanzi": "选拔", "pinyin": "xuǎnbá", "indo": "menyeleksi bakat"},
                    {"hanzi": "选修", "pinyin": "xuǎnxiū", "indo": "mengambil mata kuliah pilihan"},
                ],
                "part1Sentences": [
                    {"hanzi": "经过 认真 筛选 我们 找到 合适的 供应商", "pinyin": "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng", "indo": "Setelah penyaringan cermat, kami menemukan pemasok yang tepat."},
                    {"hanzi": "学校 正在 选拔 参加 演讲 比赛 的 选手", "pinyin": "Xuéxiào zhèngzài xuǎnbá cānjiā yǎnjiǎng bǐsài de xuǎnshǒu", "indo": "Sekolah sedang menyeleksi peserta untuk lomba pidato."},
                ],
                "part2Sentences": [
                    {"hanzi": "这学期 我 选修 了 一门 摄影 艺术课", "pinyin": "Zhèxuéqī wǒ xuǎnxiū le yìmén shèyǐng yìshùkè", "indo": "Semester ini saya mengambil satu mata kuliah pilihan seni fotografi."},
                    {"hanzi": "购物 网站 可以 按 价格 筛选 商品", "pinyin": "Gòuwù wǎngzhàn kěyǐ àn jiàgé shāixuǎn shāngpǐn", "indo": "Situs belanja bisa menyaring barang berdasarkan harga."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Mewakili, Menyelenggarakan & Saat Ini",
                "words": [
                    {"hanzi": "代理", "pinyin": "dàilǐ", "indo": "mewakili / agen"},
                    {"hanzi": "主办", "pinyin": "zhǔbàn", "indo": "menyelenggarakan"},
                    {"hanzi": "当下", "pinyin": "dāngxià", "indo": "saat ini / masa kini"},
                ],
                "part1Sentences": [
                    {"hanzi": "这家 公司 负责 代理 多个 知名 品牌", "pinyin": "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái", "indo": "Perusahaan ini menjadi agen perwakilan beberapa merek ternama."},
                    {"hanzi": "这次 读书节 由 市图书馆 负责 主办", "pinyin": "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn", "indo": "Festival buku kali ini diselenggarakan oleh perpustakaan kota."},
                ],
                "part2Sentences": [
                    {"hanzi": "别 总 担心 未来 好好 珍惜 当下 吧", "pinyin": "Bié zǒng dānxīn wèilái hǎohāo zhēnxī dāngxià ba", "indo": "Jangan terus mencemaskan masa depan, nikmati saja saat ini."},
                    {"hanzi": "经理 出差 时 由 副经理 代理 日常 事务", "pinyin": "Jīnglǐ chūchāi shí yóu fùjīnglǐ dàilǐ rìcháng shìwù", "indo": "Saat manajer dinas, wakil manajer mewakili urusan harian."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Khas, Kebetulan & Sama Besar",
                "words": [
                    {"hanzi": "典型", "pinyin": "diǎnxíng", "indo": "khas / tipikal"},
                    {"hanzi": "恰好", "pinyin": "qiàhǎo", "indo": "kebetulan / pas"},
                    {"hanzi": "相等", "pinyin": "xiāngděng", "indo": "sama besar / setara"},
                ],
                "part1Sentences": [
                    {"hanzi": "这是 一道 非常 典型 的 四川 家常菜", "pinyin": "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài", "indo": "Ini adalah hidangan rumahan yang sangat khas Sichuan."},
                    {"hanzi": "我 刚 到 车站 公交车 就 恰好 来了", "pinyin": "Wǒ gāng dào chēzhàn gōngjiāochē jiù qiàhǎo láile", "indo": "Saya baru tiba di halte, busnya pas sekali datang."},
                ],
                "part2Sentences": [
                    {"hanzi": "正方形 的 四条 边 长度 完全 相等", "pinyin": "Zhèngfāngxíng de sìtiáo biān chángdù wánquán xiāngděng", "indo": "Keempat sisi persegi memiliki panjang yang sama persis."},
                    {"hanzi": "这件 外套 尺码 恰好 非常 合身", "pinyin": "Zhèjiàn wàitào chǐmǎ qiàhǎo fēicháng héshēn", "indo": "Ukuran jaket ini pas sekali di badan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Sangat Baik, Menengah & Kelembapan",
                "words": [
                    {"hanzi": "优异", "pinyin": "yōuyì", "indo": "sangat unggul / cemerlang"},
                    {"hanzi": "中等", "pinyin": "zhōngděng", "indo": "menengah / sedang"},
                    {"hanzi": "湿度", "pinyin": "shīdù", "indo": "kelembapan udara"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 凭借 优异 的 成绩 获得了 奖学金", "pinyin": "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn", "indo": "Dia meraih beasiswa berkat prestasi yang sangat cemerlang."},
                    {"hanzi": "这家 餐厅 的 消费 属于 中等 水平", "pinyin": "Zhèjiā cāntīng de xiāofèi shǔyú zhōngděng shuǐpíng", "indo": "Harga makanan di restoran ini termasuk tingkat menengah."},
                ],
                "part2Sentences": [
                    {"hanzi": "梅雨 季节 空气 湿度 很大 衣服 难干", "pinyin": "Méiyǔ jìjié kōngqì shīdù hěndà yīfu nángān", "indo": "Musim hujan kelembapan udara tinggi sehingga baju sulit kering."},
                    {"hanzi": "他在 这次 英语 比赛 中 表现 非常 优异", "pinyin": "Tāzài zhècì Yīngyǔ bǐsài zhōng biǎoxiàn fēicháng yōuyì", "indo": "Dia tampil sangat cemerlang dalam lomba bahasa Inggris kali ini."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Putri Raja & Mengagetkan",
                "words": [
                    {"hanzi": "公主", "pinyin": "gōngzhǔ", "indo": "putri raja"},
                    {"hanzi": "吓", "pinyin": "xià", "indo": "mengagetkan / menakuti"},
                ],
                "part1Sentences": [
                    {"hanzi": "小女孩 穿着 粉色 裙子 像 童话 公主", "pinyin": "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ", "indo": "Gadis kecil itu memakai gaun merah muda seperti putri dongeng."},
                    {"hanzi": "突然 响起 的 雷声 吓 了 小猫 一跳", "pinyin": "Tūrán xiǎngqǐ de léishēng xià le xiǎomāo yítiào", "indo": "Suara petir mendadak mengagetkan anak kucing itu."},
                ],
                "part2Sentences": [
                    {"hanzi": "别 从 背后 突然 拍我 真是 吓 一跳", "pinyin": "Bié cóng bèihòu tūrán pāiwǒ zhēnshì xià yítiào", "indo": "Jangan tiba-tiba menepukku dari belakang, sungguh mengagetkan."},
                    {"hanzi": "女儿 睡前 最 喜欢 听 公主 故事", "pinyin": "Nǚ'ér shuìqián zuì xǐhuan tīng gōngzhǔ gùshi", "indo": "Sebelum tidur, putri saya paling suka mendengar cerita putri raja."},
                ],
            },
        ],
    },
    {
        "unitNumber": 252,
        "hskLevel": 6,
        "title": "Regulasi, Pengawasan, Transparansi & Akuntabilitas",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Memantau, Mengawasi & Transparan",
                "words": [
                    {"hanzi": "监测", "pinyin": "jiāncè", "indo": "memantau / monitoring"},
                    {"hanzi": "监督", "pinyin": "jiāndū", "indo": "mengawasi"},
                    {"hanzi": "透明", "pinyin": "tòumíng", "indo": "transparan / bening"},
                ],
                "part1Sentences": [
                    {"hanzi": "环保 部门 每天 监测 城市 空气 质量", "pinyin": "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng", "indo": "Dinas lingkungan setiap hari memantau kualitas udara kota."},
                    {"hanzi": "欢迎 广大 市民 监督 我们 的 服务 质量", "pinyin": "Huānyíng guǎngdà shìmín jiāndū wǒmen de fúwù zhìliàng", "indo": "Kami menyambut warga untuk mengawasi kualitas layanan kami."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 店 价格 公开 透明 大家 买得 放心", "pinyin": "Zhèjiā diàn jiàgé gōngkāi tòumíng dàjiā mǎide fàngxīn", "indo": "Harga di toko ini terbuka dan transparan sehingga pembeli tenang."},
                    {"hanzi": "我 买了 一个 透明 的 玻璃 水杯", "pinyin": "Wǒ mǎile yígè tòumíng de bōli shuǐbēi", "indo": "Saya membeli sebuah gelas kaca yang bening transparan."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Total, Berjumlah & Saldo",
                "words": [
                    {"hanzi": "共计", "pinyin": "gòngjì", "indo": "berjumlah total"},
                    {"hanzi": "总计", "pinyin": "zǒngjì", "indo": "total keseluruhan"},
                    {"hanzi": "余额", "pinyin": "yú'é", "indo": "saldo tersisa"},
                ],
                "part1Sentences": [
                    {"hanzi": "这次 购物 共计 花费 了 两百 元", "pinyin": "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán", "indo": "Belanja kali ini berjumlah total dua ratus yuan."},
                    {"hanzi": "请 检查 一下 公交卡 的 剩余 余额", "pinyin": "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é", "indo": "Silakan periksa sisa saldo kartu bus Anda."},
                ],
                "part2Sentences": [
                    {"hanzi": "今年 报名 参加 马拉松 总计 五千 人", "pinyin": "Jīnnián bàomíng cānjiā mǎlāsōng zǒngjì wǔqiān rén", "indo": "Tahun ini total pendaftar maraton mencapai lima ribu orang."},
                    {"hanzi": "手机 账单 余额 不足 时会 收到 短信 提醒", "pinyin": "Shǒujī zhàngdān yú'é bùzú shíhuì shōudào duǎnxìn tíxǐng", "indo": "Saat saldo pulsa kurang, akan ada pesan pengingat masuk."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Akuntan, Tahunan & Rentang",
                "words": [
                    {"hanzi": "会计", "pinyin": "kuàijì", "indo": "akuntan"},
                    {"hanzi": "年度", "pinyin": "niándù", "indo": "tahunan / periode tahun"},
                    {"hanzi": "幅度", "pinyin": "fúdù", "indo": "jangkauan / besaran"},
                ],
                "part1Sentences": [
                    {"hanzi": "表姐 大学 毕业 后 考取 了 会计 证书", "pinyin": "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū", "indo": "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan."},
                    {"hanzi": "公司 下周 召开 年度 工作 总结 大会", "pinyin": "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì", "indo": "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan."},
                ],
                "part2Sentences": [
                    {"hanzi": "今天 降温 幅度 很大 出门 多穿 衣服", "pinyin": "Jīntiān jiàngwēn fúdù hěndà chūmén duōchuān yīfu", "indo": "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal."},
                    {"hanzi": "这家 书店 公布了 年度 最 受欢迎 书单", "pinyin": "Zhèjiā shūdiàn gōngbùle niándù zuì shòuhuānyíng shūdān", "indo": "Toko buku ini mengumumkan daftar buku terpopuler tahunan."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Melalui, Membocorkan & Menembus",
                "words": [
                    {"hanzi": "透过", "pinyin": "tòuguò", "indo": "melalui / menembus"},
                    {"hanzi": "透露", "pinyin": "tòulù", "indo": "mengungkapkan / membocorkan"},
                    {"hanzi": "透", "pinyin": "tòu", "indo": "menembus / sangat"},
                ],
                "part1Sentences": [
                    {"hanzi": "温暖的 阳光 透过 窗户 照 在 书桌 上", "pinyin": "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng", "indo": "Sinar matahari hangat menembus jendela menyinari meja belajar."},
                    {"hanzi": "导演 提前 透露 了新 电影 的 部分 剧情", "pinyin": "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng", "indo": "Sutradara lebih dulu mengungkapkan sebagian alur film barunya."},
                ],
                "part2Sentences": [
                    {"hanzi": "外面的 大雨 把他 的 鞋子 淋 透 了", "pinyin": "Wàimiànde dàyǔ bǎtā de xiézi lín tòu le", "indo": "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam."},
                    {"hanzi": "请 放心 我 绝对 不会 透露 你的 秘密", "pinyin": "Qǐng fàngxīn wǒ juéduì búhuì tòulù nǐde mìmì", "indo": "Tenang saja, saya pasti tidak akan membocorkan rahasiamu."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Bersih, Terang & Secukupnya",
                "words": [
                    {"hanzi": "清洁", "pinyin": "qīngjié", "indo": "bersih / membersihkan"},
                    {"hanzi": "明亮", "pinyin": "míngliàng", "indo": "terang benderang"},
                    {"hanzi": "适度", "pinyin": "shìdù", "indo": "secukupnya / moderat"},
                ],
                "part1Sentences": [
                    {"hanzi": "阿姨 每天 把 办公室 打扫 得 非常 清洁", "pinyin": "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié", "indo": "Bibi setiap hari membersihkan kantor dengan sangat bersih."},
                    {"hanzi": "这间新 教室 宽敞 又 明亮 大家 很 喜欢", "pinyin": "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan", "indo": "Ruang kelas baru ini luas dan terang, semua orang suka."},
                ],
                "part2Sentences": [
                    {"hanzi": "工作 劳累 时 适度 休息 能 提高 效率", "pinyin": "Gōngzuò láolèi shí shìdù xiūxi néng tígāo xiàolǜ", "indo": "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi."},
                    {"hanzi": "多 用 清洁 能源 有利于 保护 地球 环境", "pinyin": "Duō yòng qīngjié néngyuán yǒulìyú bǎohù dìqiú huánjìng", "indo": "Lebih banyak memakai energi bersih baik untuk melindungi bumi."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Kalah, Mengalahkan & Bersih Murni",
                "words": [
                    {"hanzi": "败", "pinyin": "bài", "indo": "kalah / gagal"},
                    {"hanzi": "击败", "pinyin": "jībài", "indo": "mengalahkan"},
                    {"hanzi": "净", "pinyin": "jìng", "indo": "bersih / neto / hanya"},
                ],
                "part1Sentences": [
                    {"hanzi": "我们 队在 决赛 中 击败 了 卫冕 冠军", "pinyin": "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn", "indo": "Tim kami mengalahkan juara bertahan di babak final."},
                    {"hanzi": "这包 饼干 的 净 含量 是 两百 克", "pinyin": "Zhèbāo bǐnggān de jìng hánliàng shì liǎngbǎi kè", "indo": "Berat bersih sebungkus biskuit ini adalah dua ratus gram."},
                ],
                "part2Sentences": [
                    {"hanzi": "胜败 乃 兵家 常事 别 气馁 继续 加油", "pinyin": "Shèngbài nǎi bīngjiā chángshì bié qìněi jìxù jiāyóu", "indo": "Menang kalah hal biasa, jangan berkecil hati terus semangat."},
                    {"hanzi": "她 凭借 稳定 发挥 成功 击败 了 对手", "pinyin": "Tā píngjiè wěndìng fāhuī chénggōng jībài le duìshǒu", "indo": "Berkat performa stabil, dia berhasil mengalahkan lawannya."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Panas Menyengat & Tongkat",
                "words": [
                    {"hanzi": "烫", "pinyin": "tàng", "indo": "sangat panas / melepuh"},
                    {"hanzi": "棍", "pinyin": "gùn", "indo": "tongkat / batang"},
                ],
                "part1Sentences": [
                    {"hanzi": "刚 煮好的 汤 非常 烫 喝的时候 小心点", "pinyin": "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn", "indo": "Sup yang baru matang sangat panas, hati-hati saat meminumnya."},
                    {"hanzi": "我在 公园 看到 老人 练 武术 耍木 棍", "pinyin": "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn", "indo": "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman."},
                ],
                "part2Sentences": [
                    {"hanzi": "夏天 户外 吃 一根 冰 棍 特别 凉快", "pinyin": "Xiàtiān hùwài chī yìgēn bīng gùn tèbié liángkuai", "indo": "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar."},
                    {"hanzi": "别 直接 用手 拿 烤盘 小心 烫伤 手", "pinyin": "Bié zhíjiē yòngshǒu ná kǎopán xiǎoxīn tàngshāng shǒu", "indo": "Jangan langsung memegang loyang dengan tangan, hati-hati melepuh."},
                ],
            },
        ],
    },
    {
        "unitNumber": 253,
        "hskLevel": 6,
        "title": "Geopolitik, Wilayah, Perbatasan & Kedaulatan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Lokal, Wilayah & Perairan",
                "words": [
                    {"hanzi": "本土", "pinyin": "běntǔ", "indo": "lokal / dalam negeri"},
                    {"hanzi": "地域", "pinyin": "dìyù", "indo": "wilayah / kawasan"},
                    {"hanzi": "海域", "pinyin": "hǎiyù", "indo": "wilayah perairan laut"},
                ],
                "part1Sentences": [
                    {"hanzi": "这几年 本土 咖啡 品牌 发展 得 很 快", "pinyin": "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài", "indo": "Beberapa tahun ini merek kopi lokal berkembang sangat cepat."},
                    {"hanzi": "不同 地域 的 饮食 习惯 各 有 特色", "pinyin": "Bùtóng dìyù de yǐnshí xíguàn gè yǒu tèsè", "indo": "Kebiasaan makan di setiap wilayah memiliki ciri khas masing-masing."},
                ],
                "part2Sentences": [
                    {"hanzi": "这片 海域 水质 清澈 很 适合 潜水", "pinyin": "Zhèpiàn hǎiyù shuǐzhì qīngchè hěn shìhé qiánshuǐ", "indo": "Perairan laut ini airnya jernih, sangat cocok untuk menyelam."},
                    {"hanzi": "互联网 打破 了 人们 交流 的 地域 限制", "pinyin": "Hùliánwǎng dǎpò le rénmen jiāoliú de dìyù xiànzhì", "indo": "Internet menembus batasan wilayah dalam komunikasi manusia."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Keluar Negeri, Masuk Negeri & Kawasan",
                "words": [
                    {"hanzi": "出境", "pinyin": "chūjìng", "indo": "keluar negeri / imigrasi keluar"},
                    {"hanzi": "入境", "pinyin": "rùjìng", "indo": "masuk negeri / imigrasi masuk"},
                    {"hanzi": "一带", "pinyin": "yídài", "indo": "sekitar kawasan"},
                ],
                "part1Sentences": [
                    {"hanzi": "办理 出境 手续 时 请 提前 准备好 护照", "pinyin": "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào", "indo": "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal."},
                    {"hanzi": "外国 游客 入境 时 需要 填写 入境卡", "pinyin": "Wàiguó yóukè rùjìng shí xūyào tiánxiě rùjìngkǎ", "indo": "Wisatawan asing perlu mengisi kartu kedatangan saat masuk negeri."},
                ],
                "part2Sentences": [
                    {"hanzi": "西湖 一带 的 春天 风景 美得 像 画一样", "pinyin": "Xīhú yídài de chūntiān fēngjǐng měide xiàng huàyíyàng", "indo": "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan."},
                    {"hanzi": "机场 开通 了 自助 通关 入境 非常 快", "pinyin": "Jīchǎng kāitōng le zìzhù tōngguān rùjìng fēicháng kuài", "indo": "Bandara membuka gerbang otomatis sehingga proses masuk sangat cepat."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Memimpin, Mengomando & Asosiasi",
                "words": [
                    {"hanzi": "带领", "pinyin": "dàilǐng", "indo": "memimpin / membimbing"},
                    {"hanzi": "率领", "pinyin": "shuàilǐng", "indo": "memimpin rombongan/tim"},
                    {"hanzi": "协会", "pinyin": "xiéhuì", "indo": "asosiasi / perkumpulan"},
                ],
                "part1Sentences": [
                    {"hanzi": "导游 带领 我们 参观 了 古老的 博物馆", "pinyin": "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn", "indo": "Pemandu wisata membawa kami mengunjungi museum kuno."},
                    {"hanzi": "队长 率领 全队 赢得 了 联赛 冠军", "pinyin": "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn", "indo": "Kapten memimpin seluruh tim memenangkan gelar juara liga."},
                ],
                "part2Sentences": [
                    {"hanzi": "爷爷 退休 后 加入了 社区 书法 协会", "pinyin": "Yéye tuìxiū hòu jiārùle shèqū shūfǎ xiéhuì", "indo": "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas."},
                    {"hanzi": "老师 带领 学生们 去 郊外 写生 画画", "pinyin": "Lǎoshī dàilǐng xuéshengmen qù jiāowài xiěshēng huàhuà", "indo": "Guru membimbing para siswa pergi melukis di alam terbuka."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Situasi, Babak Permainan & Tokoh Utama",
                "words": [
                    {"hanzi": "局面", "pinyin": "júmiàn", "indo": "situasi / keadaan"},
                    {"hanzi": "局", "pinyin": "jú", "indo": "babak / biro"},
                    {"hanzi": "主角", "pinyin": "zhǔjué", "indo": "tokoh utama"},
                ],
                "part1Sentences": [
                    {"hanzi": "经过 大家 努力 终于 打开 了 新 局面", "pinyin": "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn", "indo": "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah."},
                    {"hanzi": "晚饭 后 爸爸 和我 下了 两 局 象棋", "pinyin": "Wǎnfàn hòu bàba héwǒ xiàle liǎng jú xiàngqí", "indo": "Setelah makan malam, Ayah dan saya bermain dua babak catur Tiongkok."},
                ],
                "part2Sentences": [
                    {"hanzi": "这部 电影 的 主角 演技 非常 自然 感人", "pinyin": "Zhèbù diànyǐng de zhǔjué yǎnjì fēicháng zìrán gǎnrén", "indo": "Akting tokoh utama film ini sangat alami dan menyentuh."},
                    {"hanzi": "今天 是你 生日 你 就是 派对 的 主角", "pinyin": "Jīntiān shìnǐ shēngrì nǐ jiùshì pàiduì de zhǔjué", "indo": "Hari ini ulang tahunmu, kamulah bintang utama pestanya."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Pekerja Kantoran, Kamar Mandi & Musim Dingin",
                "words": [
                    {"hanzi": "白领", "pinyin": "báilǐng", "indo": "pekerja kantoran"},
                    {"hanzi": "浴室", "pinyin": "yùshì", "indo": "kamar mandi"},
                    {"hanzi": "寒冬", "pinyin": "hándōng", "indo": "musim dingin yang beku"},
                ],
                "part1Sentences": [
                    {"hanzi": "中午 写字楼 附近 有 很多 白领 买 咖啡", "pinyin": "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi", "indo": "Siang hari di dekat gedung kantor banyak pekerja membeli kopi."},
                    {"hanzi": "酒店 的 浴室 干净 宽敞 热水 很 充足", "pinyin": "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú", "indo": "Kamar mandi hotel bersih, luas, dan air panasnya melimpah."},
                ],
                "part2Sentences": [
                    {"hanzi": "寒冬 腊月 喝 一碗 热羊汤 浑身 都 暖和", "pinyin": "Hándōng làyuè hē yìwǎn rèyángtāng húnshēn dōu nuǎnhuo", "indo": "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh."},
                    {"hanzi": "浴室 地面 容易 滑 洗澡 时 注意 安全", "pinyin": "Yùshì dìmiàn róngyì huá xǐzǎo shí zhùyì ānquán", "indo": "Lantai kamar mandi mudah licin, hati-hati saat mandi."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Horizontal, Vertikal & Penggaris",
                "words": [
                    {"hanzi": "横", "pinyin": "héng", "indo": "horizontal / mendatar"},
                    {"hanzi": "竖", "pinyin": "shù", "indo": "vertikal / tegak"},
                    {"hanzi": "尺", "pinyin": "chǐ", "indo": "penggaris / satuan kaki"},
                ],
                "part1Sentences": [
                    {"hanzi": "写 汉字 时 通常 先写 横再 写 竖", "pinyin": "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù", "indo": "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak."},
                    {"hanzi": "请 借 我 一把 尺 画 一条 直线", "pinyin": "Qǐng jiè wǒ yìbǎ chǐ huà yìtiáo zhíxiàn", "indo": "Tolong pinjami saya sebuah penggaris untuk menggambar garis lurus."},
                ],
                "part2Sentences": [
                    {"hanzi": "看 视频 时把 手机 横 过来 画面 更大", "pinyin": "Kàn shìpín shíbǎ shǒujī héng guòlái huàmiàn gèngdà", "indo": "Saat menonton video, miringkan ponsel mendatar agar layar lebih besar."},
                    {"hanzi": "这件 衬衫 是细 竖 条纹 显得 很 精神", "pinyin": "Zhèjiàn chènshān shìxì shù tiáowén xiǎnde hěn jīngshen", "indo": "Kemeja ini bergaris vertikal tipis sehingga terlihat sangat rapi."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Menambah & Kantor Biro",
                "words": [
                    {"hanzi": "添", "pinyin": "tiān", "indo": "menambahkan"},
                    {"hanzi": "气象局", "pinyin": "qìxiàngjú", "indo": "badan meteorologi"},
                ],
                "part1Sentences": [
                    {"hanzi": "天气 转凉 了 记得 及时 添 衣服", "pinyin": "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu", "indo": "Cuaca mulai dingin, ingat segera menambah pakaian hangat."},
                    {"hanzi": "气象局 发布了 明天 有 大风 的 预警", "pinyin": "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng", "indo": "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok."},
                ],
                "part2Sentences": [
                    {"hanzi": "请帮 我给 茶杯 里 再 添 点 热水", "pinyin": "Qǐngbāng wǒgěi chábēi lǐ zài tiān diǎn rèshuǐ", "indo": "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya."},
                    {"hanzi": "家里 添了 一只 可爱的 小橘猫 热闹 多了", "pinyin": "Jiālǐ tiānle yìzhī kě'àide xiǎojúmāo rènao duōle", "indo": "Di rumah bertambah seekor kucing oranye lucu sehingga jauh lebih ramai."},
                ],
            },
        ],
    },
    {
        "unitNumber": 254,
        "hskLevel": 6,
        "title": "Krisis, Negosiasi Damai, Resolusi & Stabilitas",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Krisis, Salah Paham & Sukses Sempurna",
                "words": [
                    {"hanzi": "危机", "pinyin": "wēijī", "indo": "krisis"},
                    {"hanzi": "误解", "pinyin": "wùjiě", "indo": "salah paham"},
                    {"hanzi": "圆满", "pinyin": "yuánmǎn", "indo": "sukses sempurna"},
                ],
                "part1Sentences": [
                    {"hanzi": "团队 冷静 应对 顺利 化解 了 这次 危机", "pinyin": "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī", "indo": "Tim merespons dengan tenang dan berhasil mengatasi krisis ini."},
                    {"hanzi": "有 什么 想法 直接 说出来 免得 产生 误解", "pinyin": "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě", "indo": "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham."},
                ],
                "part2Sentences": [
                    {"hanzi": "经过 充分 准备 这次 活动 取得 圆满 成功", "pinyin": "Jīngguò chōngfèn zhǔnbèi zhècì huódòng qǔdé yuánmǎn chénggōng", "indo": "Berkat persiapan matang, acara kali ini meraih sukses sempurna."},
                    {"hanzi": "我们 聊开 以后 之前的 误解 全部 消除了", "pinyin": "Wǒmen liáokāi yǐhòu zhīqiánde wùjiě quánbù xiāochúle", "indo": "Setelah kami berbicara terbuka, semua salah paham sebelumnya hilang."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Menetapkan Harga, Timer & Lokasi",
                "words": [
                    {"hanzi": "定价", "pinyin": "dìngjià", "indo": "penetapan harga"},
                    {"hanzi": "定时", "pinyin": "dìngshí", "indo": "mengatur pewaktu / rutin"},
                    {"hanzi": "定位", "pinyin": "dìngwèi", "indo": "menentukan lokasi / posisi"},
                ],
                "part1Sentences": [
                    {"hanzi": "这款 新 咖啡 定价 亲民 很受 学生 欢迎", "pinyin": "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng", "indo": "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa."},
                    {"hanzi": "我 习惯 睡前 给 空调 设置 定时 关机", "pinyin": "Wǒ xíguàn shuìqián gěi kōngtiáo shèzhì dìngshí guānjī", "indo": "Saya terbiasa menyetel timer mati otomatis pada AC sebelum tidur."},
                ],
                "part2Sentences": [
                    {"hanzi": "打开 手机 定位 就能 看到 附近 的 餐厅", "pinyin": "Dǎkāi shǒujī dìngwèi jiùnéng kàndào fùjìn de cāntīng", "indo": "Nyalakan lokasi ponsel untuk melihat restoran di sekitar."},
                    {"hanzi": "手机 导航 的 定位 现在 非常 精准", "pinyin": "Shǒujī dǎoháng de dìngwèi xiànzài fēicháng jīngzhǔn", "indo": "Penentuan lokasi navigasi ponsel sekarang sangat akurat."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Definisi, Memastikan & Khusus",
                "words": [
                    {"hanzi": "定义", "pinyin": "dìngyì", "indo": "definisi"},
                    {"hanzi": "认定", "pinyin": "rèndìng", "indo": "meyakini / menetapkan"},
                    {"hanzi": "特定", "pinyin": "tèdìng", "indo": "tertentu / khusus"},
                ],
                "part1Sentences": [
                    {"hanzi": "每个 人对 幸福 的 定义 都 不太 一样", "pinyin": "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng", "indo": "Definisi kebahagiaan bagi setiap orang berbeda-beda."},
                    {"hanzi": "只要 认定 了 目标 就要 坚持 做 下去", "pinyin": "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù", "indo": "Jika sudah menetapkan tujuan, harus tekun menjalankannya."},
                ],
                "part2Sentences": [
                    {"hanzi": "这张 优惠券 只 在 特定 门店 才能 使用", "pinyin": "Zhèzhāng yōuhuìquàn zhǐ zài tèdìng méndiàn cáinéng shǐyòng", "indo": "Kupon diskon ini hanya bisa digunakan di gerai tertentu."},
                    {"hanzi": "书上 用 简单的 例子 解释 了 这个 定义", "pinyin": "Shūshàng yòng jiǎndānde lìzi jiěshì le zhège dìngyì", "indo": "Di buku, definisi ini dijelaskan dengan contoh sederhana."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menjelaskan, Menafsirkan & Menilai",
                "words": [
                    {"hanzi": "讲解", "pinyin": "jiǎngjiě", "indo": "menjelaskan / memandu"},
                    {"hanzi": "解读", "pinyin": "jiědú", "indo": "menafsirkan / membedah"},
                    {"hanzi": "鉴定", "pinyin": "jiàndìng", "indo": "menilai keaslian / identifikasi"},
                ],
                "part1Sentences": [
                    {"hanzi": "博物馆 的 讲解员 生动地 讲解 文物 历史", "pinyin": "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ", "indo": "Pemandu museum menjelaskan sejarah artefak dengan hidup."},
                    {"hanzi": "专家 为 大家 详细 解读 了 最新的 政策", "pinyin": "Zhuānjiā wèi dàjiā xiángxì jiědú le zuìxīnde zhèngcè", "indo": "Pakar membedah kebijakan terbaru secara rinci untuk semua orang."},
                ],
                "part2Sentences": [
                    {"hanzi": "这幅 古画 需要 请 专业 机构 鉴定 真伪", "pinyin": "Zhèfú gǔhuà xūyào qǐng zhuānyè jīgòu jiàndìng zhēnwěi", "indo": "Lukisan kuno ini perlu dinilai keasliannya oleh lembaga profesional."},
                    {"hanzi": "老师 把 这道 难题 讲解 得 非常 清楚", "pinyin": "Lǎoshī bǎ zhèdào nántí jiǎngjiě de fēicháng qīngchu", "indo": "Guru menjelaskan soal sulit ini dengan sangat jelas."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mengenali, Membedakan & Memesan",
                "words": [
                    {"hanzi": "识", "pinyin": "shí", "indo": "mengenal / mengetahui"},
                    {"hanzi": "识别", "pinyin": "shíbié", "indo": "mengenali / memindai"},
                    {"hanzi": "下单", "pinyin": "xiàdān", "indo": "melakukan pemesanan"},
                ],
                "part1Sentences": [
                    {"hanzi": "现在 手机 刷脸 识别 支付 非常 快捷", "pinyin": "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié", "indo": "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat."},
                    {"hanzi": "选好 菜品 后 可以 直接 扫码 下单", "pinyin": "Xuǎnhǎo càipǐn hòu kěyǐ zhíjiē sǎomǎ xiàdān", "indo": "Setelah memilih menu, bisa langsung pindai kode untuk memesan."},
                ],
                "part2Sentences": [
                    {"hanzi": "弟弟才 五岁 就 已经 识 很多 汉字 了", "pinyin": "Dìdicái wǔsuì jiù yǐjīng shí hěnduō Hànzì le", "indo": "Adik baru lima tahun sudah mengenal banyak aksara Hanzi."},
                    {"hanzi": "刚刚 在 网上 下单 买了 一箱 新鲜 苹果", "pinyin": "Gānggāng zài wǎngshàng xiàdān mǎile yìxiāng xīnxiān píngguǒ", "indo": "Barusan memesan sekotak apel segar secara daring."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Berlebihan, Berbelok & Sekitar",
                "words": [
                    {"hanzi": "多余", "pinyin": "duōyú", "indo": "berlebihan / tidak perlu"},
                    {"hanzi": "拐弯", "pinyin": "guǎiwān", "indo": "berbelok"},
                    {"hanzi": "周边", "pinyin": "zhōubiān", "indo": "daerah sekitar / suvenir"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 这里 有 一张 多余 的 电影票 你去吗", "pinyin": "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma", "indo": "Saya punya satu tiket bioskop lebih, kamu mau ikut?"},
                    {"hanzi": "前面 路口 向右 拐弯 就是 邮局 了", "pinyin": "Qiánmiàn lùkǒu xiàngyòu guǎiwān jiùshì yóujú le", "indo": "Di persimpangan depan belok kanan, langsung sampai kantor pos."},
                ],
                "part2Sentences": [
                    {"hanzi": "地铁站 周边 开了 很多 便利店 和 咖啡馆", "pinyin": "Dìtiězhàn zhōubiān kāile hěnduō biànlìdiàn hé kāfēiguǎn", "indo": "Di sekitar stasiun MRT buka banyak minimarket dan kafe."},
                    {"hanzi": "开车 拐弯 时 请 提前 减速 观察 行人", "pinyin": "Kāichē guǎiwān shí qǐng tíqián jiǎnsù guānchá xíngrén", "indo": "Saat berbelok menyetir, kurangi kecepatan dan perhatikan pejalan kaki."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Gelap & Menelan",
                "words": [
                    {"hanzi": "黑暗", "pinyin": "hēi'àn", "indo": "gelap gulita"},
                    {"hanzi": "吞", "pinyin": "tūn", "indo": "menelan"},
                ],
                "part1Sentences": [
                    {"hanzi": "停电 时 房间 一片 黑暗 我们 点了 蜡烛", "pinyin": "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú", "indo": "Saat mati lampu kamar gelap gulita, kami menyalakan lilin."},
                    {"hanzi": "吃 东西 要 慢慢 嚼别 一口 吞 下去", "pinyin": "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù", "indo": "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus."},
                ],
                "part2Sentences": [
                    {"hanzi": "吃 药片 时配 温水 会更 容易 吞 下", "pinyin": "Chī yàopiàn shípèi wēnshuǐ huìgèng róngyì tūn xià", "indo": "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan."},
                    {"hanzi": "隧道 里 虽然 黑暗 但 很快 就 走出去了", "pinyin": "Suìdào lǐ suīrán hēi'àn dàn hěnkuài jiù zǒuchūqùle", "indo": "Meski di dalam terowongan gelap, kita segera keluar dari sana."},
                ],
            },
        ],
    },
    {
        "unitNumber": 255,
        "hskLevel": 6,
        "title": "Media Berita, Opini Publik, Sensor & Komunikasi Massa",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Media Baru, Multimedia & Penyiar Live",
                "words": [
                    {"hanzi": "新媒体", "pinyin": "xīnméitǐ", "indo": "media baru / digital"},
                    {"hanzi": "多媒体", "pinyin": "duōméitǐ", "indo": "multimedia"},
                    {"hanzi": "主播", "pinyin": "zhǔbō", "indo": "penyiar / host live"},
                ],
                "part1Sentences": [
                    {"hanzi": "大学 毕业 后 她 从事 新媒体 内容 运营", "pinyin": "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng", "indo": "Setelah lulus kuliah, dia bekerja di bidang konten media baru."},
                    {"hanzi": "现在 教室 里 都 装有 先进的 多媒体 设备", "pinyin": "Xiànzài jiàoshì lǐ dōu zhuāngyǒu xiānjìnde duōméitǐ shèbèi", "indo": "Sekarang ruang kelas sudah dilengkapi perangkat multimedia canggih."},
                ],
                "part2Sentences": [
                    {"hanzi": "这位 旅游 主播 每天 直播 介绍 当地 美食", "pinyin": "Zhèwèi lǚyóu zhǔbō měitiān zhíbō jièshào dāngdì měishí", "indo": "Host live wisata ini setiap hari siaran memperkenalkan kuliner lokal."},
                    {"hanzi": "新媒体 让 信息 传播 变得 更加 迅速", "pinyin": "Xīnméitǐ ràng xìnxī chuánbō biànde gèngjiā xùnsù", "indo": "Media baru membuat penyebaran informasi menjadi jauh lebih cepat."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Koran & Majalah, Menyiarkan & Menerbitkan",
                "words": [
                    {"hanzi": "报刊", "pinyin": "bàokān", "indo": "koran dan majalah"},
                    {"hanzi": "播", "pinyin": "bō", "indo": "menyiarkan / memutar"},
                    {"hanzi": "发行", "pinyin": "fāxíng", "indo": "menerbitkan / merilis"},
                ],
                "part1Sentences": [
                    {"hanzi": "爷爷 每天 早上 都 去 图书馆 翻阅 报刊", "pinyin": "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān", "indo": "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah."},
                    {"hanzi": "咖啡馆 里 正在 轻声 播 着 爵士 音乐", "pinyin": "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè", "indo": "Di dalam kafe sedang diputar pelan musik jazz."},
                ],
                "part2Sentences": [
                    {"hanzi": "我 最 喜欢的 歌手 下个月 发行 新 专辑", "pinyin": "Wǒ zuì xǐhuande gēshǒu xiàgèyuè fāxíng xīn zhuānjí", "indo": "Penyanyi favorit saya akan merilis album baru bulan depan."},
                    {"hanzi": "晚上 八点 电视台 将 播 出 这部 纪录片", "pinyin": "Wǎnshang bādiǎn diànshìtái jiāng bō chū zhèbù jìlùpiàn", "indo": "Pukul delapan malam stasiun TV akan menyiarkan dokumenter ini."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Pengumuman, Publik & Forum",
                "words": [
                    {"hanzi": "公告", "pinyin": "gōnggào", "indo": "pengumuman resmi"},
                    {"hanzi": "公众", "pinyin": "gōngzhòng", "indo": "masyarakat umum / publik"},
                    {"hanzi": "论坛", "pinyin": "lùntán", "indo": "forum diskusi"},
                ],
                "part1Sentences": [
                    {"hanzi": "小区 电梯 里 贴了 一张 停水 维修 公告", "pinyin": "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào", "indo": "Di lift apartemen ditempel pengumuman perbaikan air mati."},
                    {"hanzi": "这座 新 公园 将于 本周六 向 公众 开放", "pinyin": "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng", "indo": "Taman baru ini akan dibuka untuk publik Sabtu ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "我常 在 摄影 论坛 里 学习 修图 技巧", "pinyin": "Wǒcháng zài shèyǐng lùntán lǐ xuéxí xiūtú jìqiǎo", "indo": "Saya sering belajar teknik edit foto di forum fotografi."},
                    {"hanzi": "请 大家 留意 网站 首页 的 最新 公告", "pinyin": "Qǐng dàjiā liúyì wǎngzhàn shǒuyè de zuìxīn gōnggào", "indo": "Mohon semua memperhatikan pengumuman terbaru di beranda situs."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Masyarakat, Massa & Umum",
                "words": [
                    {"hanzi": "民众", "pinyin": "mínzhòng", "indo": "rakyat / warga"},
                    {"hanzi": "群众", "pinyin": "qúnzhòng", "indo": "massa / masyarakat"},
                    {"hanzi": "公", "pinyin": "gōng", "indo": "publik / adil"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 广场上 聚集 了 很多 散步 的 民众", "pinyin": "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng", "indo": "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai."},
                    {"hanzi": "热心 群众 一起 帮忙 把 摔倒 老人 扶起来", "pinyin": "Rèxīn qúnzhòng yìqǐ bāngmáng bǎ shuāidǎo lǎorén fúqǐlái", "indo": "Warga yang peduli bersama-sama membantu lansia yang terjatuh."},
                ],
                "part2Sentences": [
                    {"hanzi": "处理 团队 事务 一定要 做到 公平 公 正", "pinyin": "Chǔlǐ tuánduì shìwù yídìngyào zuòdào gōngpíng gōng zhèng", "indo": "Menangani urusan tim harus dilakukan secara adil dan objektif."},
                    {"hanzi": "这项 便民 服务 受到 广大 民众 一致 好评", "pinyin": "Zhèxiàng biànmín fúwù shòudào guǎngdà mínzhòng yízhì hǎopíng", "indo": "Layanan publik ini mendapat pujian luas dari masyarakat."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Berkembang Pesat, Mendesak & Menunda",
                "words": [
                    {"hanzi": "新兴", "pinyin": "xīnxīng", "indo": "baru berkembang / naik daun"},
                    {"hanzi": "迫切", "pinyin": "pòqiè", "indo": "mendesak / sangat ingin"},
                    {"hanzi": "拖延", "pinyin": "tuōyán", "indo": "menunda-nunda"},
                ],
                "part1Sentences": [
                    {"hanzi": "人工智能 是 当下 发展 最快 的 新兴 行业", "pinyin": "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè", "indo": "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini."},
                    {"hanzi": "他 迫切 希望 尽快 收到 大学 录取 通知", "pinyin": "Tā pòqiè xīwàng jǐnkuài shōudào dàxué lùqǔ tōngzhī", "indo": "Dia sangat berharap segera menerima surat penerimaan universitas."},
                ],
                "part2Sentences": [
                    {"hanzi": "今天能 完成的 事情 千万 别 拖延 到 明天", "pinyin": "Jīntiānnéng wánchéngde shìqing qiānwàn bié tuōyán dào míngtiān", "indo": "Pekerjaan yang bisa selesai hari ini jangan ditunda sampai besok."},
                    {"hanzi": "改掉 拖延 的 坏习惯 工作 会 轻松 很多", "pinyin": "Gǎidiào tuōyán de huàixíguàn gōngzuò huì qīngsōng hěnduō", "indo": "Menghilangkan kebiasaan menunda membuat pekerjaan jauh lebih ringan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Imbalan, Patuh & Campur Aduk",
                "words": [
                    {"hanzi": "回报", "pinyin": "huíbào", "indo": "balasan / imbalan"},
                    {"hanzi": "听话", "pinyin": "tīnghuà", "indo": "patuh / penurut"},
                    {"hanzi": "杂", "pinyin": "zá", "indo": "bercampur / beragam"},
                ],
                "part1Sentences": [
                    {"hanzi": "只要 踏实 付出 努力 总会 有 回报 的", "pinyin": "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de", "indo": "Asal berusaha dengan tekun, pasti akan ada hasilnya."},
                    {"hanzi": "这只 小狗 非常 听话 叫它 坐下 就 坐下", "pinyin": "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià", "indo": "Anak anjing ini sangat patuh, disuruh duduk langsung duduk."},
                ],
                "part2Sentences": [
                    {"hanzi": "书房 里的 杂物 太多 周末 得 整理 一下", "pinyin": "Shūfáng lǐde záwù tàiduō zhōumò děi zhěnglǐ yíxià", "indo": "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan."},
                    {"hanzi": "长大了 我 要 好好 回报 父母 的 养育之恩", "pinyin": "Zhǎngdàle wǒ yào hǎohāo huíbào fùmǔ de yǎngyùzhī'ēn", "indo": "Setelah dewasa saya ingin membalas jasa orang tua dengan baik."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Teko & Menjepit",
                "words": [
                    {"hanzi": "壶", "pinyin": "hú", "indo": "teko / ketel"},
                    {"hanzi": "夹", "pinyin": "jiā", "indo": "menjepit / mengambil dengan sumpit"},
                ],
                "part1Sentences": [
                    {"hanzi": "请帮 我 沏 一 壶 热的 乌龙茶 吧", "pinyin": "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba", "indo": "Tolong bantu seduhkan seteko teh oolong panas."},
                    {"hanzi": "妈妈 用 筷子 给我 夹 了 一块 红烧肉", "pinyin": "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu", "indo": "Ibu mengambilkan saya sepotong daging semur dengan sumpit."},
                ],
                "part2Sentences": [
                    {"hanzi": "请把 这张 书签 夹 在 刚才 读到的 那页", "pinyin": "Qǐngbǎ zhèzhāng shūqiān jiā zài gāngcái dúdàode nàyè", "indo": "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca."},
                    {"hanzi": "桌上 这把 紫砂 茶 壶 造型 非常 典雅", "pinyin": "Zhuōshàng zhèbǎ zǐshā chá hú zàoxíng fēicháng diǎnyǎ", "indo": "Teko teh tanah liat di atas meja ini bentuknya sangat elegan."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH5:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 251-255 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
