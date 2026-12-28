#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 4 (Bab 246-250)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH4 = [
    {
        "unitNumber": 246,
        "hskLevel": 6,
        "title": "Hukum, Perundang-undangan, Larangan & Sanksi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Hukum, Aturan & Standar",
                "words": [
                    {"hanzi": "法定", "pinyin": "fǎdìng", "indo": "resmi menurut hukum"},
                    {"hanzi": "法规", "pinyin": "fǎguī", "indo": "peraturan perundang-undangan"},
                    {"hanzi": "规范", "pinyin": "guīfàn", "indo": "standar / menertibkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "国庆节 是 全国 放假 的 法定 节假日", "pinyin": "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì", "indo": "Hari Nasional adalah hari libur resmi nasional."},
                    {"hanzi": "每个 公民 都 应该 遵守 交通 法规", "pinyin": "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī", "indo": "Setiap warga negara harus mematuhi peraturan lalu lintas."},
                ],
                "part2Sentences": [
                    {"hanzi": "写 汉字 时 笔画 顺序 要 尽量 规范", "pinyin": "Xiě Hànzì shí bǐhuà shùnxù yào jǐnliàng guīfàn", "indo": "Saat menulis Hanzi, urutan goresan harus sesuai standar."},
                    {"hanzi": "新 法规 对 保护 个人 隐私 很有 帮助", "pinyin": "Xīn fǎguī duì bǎohù gèrén yǐnsī hěnyǒu bāngzhù", "indo": "Peraturan baru sangat membantu melindungi privasi pribadi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Hukuman, Sanksi & Pelanggaran",
                "words": [
                    {"hanzi": "惩罚", "pinyin": "chéngfá", "indo": "menghukum"},
                    {"hanzi": "处罚", "pinyin": "chǔfá", "indo": "memberi sanksi"},
                    {"hanzi": "犯", "pinyin": "fàn", "indo": "melakukan kesalahan"},
                ],
                "part1Sentences": [
                    {"hanzi": "开车 闯红灯 会 受到 严厉的 交通 处罚", "pinyin": "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá", "indo": "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas."},
                    {"hanzi": "谁都 难免 犯 错 关键 是 及时 改正", "pinyin": "Shéidōu nánmiǎn fàn cuò guānjiàn shì jíshí gǎizhèng", "indo": "Siapa pun tak luput berbuat salah, kuncinya segera memperbaiki."},
                ],
                "part2Sentences": [
                    {"hanzi": "游戏 输了 的人 要 接受 唱歌 的 惩罚", "pinyin": "Yóuxì shūle derén yào jiēshòu chànggē de chéngfá", "indo": "Orang yang kalah permainan harus menerima hukuman bernyanyi."},
                    {"hanzi": "以后 千万 别再 犯 同样的 小 错误 了", "pinyin": "Yǐhòu qiānwàn biézài fàn tóngyàngde xiǎo cuòwù le", "indo": "Ke depannya jangan sampai mengulangi kesalahan kecil yang sama."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Ketat, Dilarang Keras & Tegas",
                "words": [
                    {"hanzi": "严", "pinyin": "yán", "indo": "ketat"},
                    {"hanzi": "严禁", "pinyin": "yánjìn", "indo": "melarang keras"},
                    {"hanzi": "严厉", "pinyin": "yánlì", "indo": "tegas / keras"},
                ],
                "part1Sentences": [
                    {"hanzi": "加油站 附近 严禁 吸烟 和 使用 明火", "pinyin": "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ", "indo": "Di sekitar SPBU dilarang keras merokok dan menyalakan api."},
                    {"hanzi": "虽然 教练 要求 很严 但 大家 进步 很快", "pinyin": "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài", "indo": "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat."},
                ],
                "part2Sentences": [
                    {"hanzi": "图书馆 内 严禁 大声 喧哗 请 保持 安静", "pinyin": "Túshūguǎn nèi yánjìn dàshēng xuānhuá qǐng bǎochí ānjìng", "indo": "Di dalam perpustakaan dilarang keras berisik, harap tenang."},
                    {"hanzi": "爸爸 对 我们 的 学习 态度 非常 严厉", "pinyin": "Bàba duì wǒmen de xuéxí tàidù fēicháng yánlì", "indo": "Ayah sangat tegas terhadap sikap belajar kami."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Batas Akhir, Hingga & Tak Terhenti",
                "words": [
                    {"hanzi": "截止", "pinyin": "jiézhǐ", "indo": "batas akhir / ditutup"},
                    {"hanzi": "为止", "pinyin": "wéizhǐ", "indo": "sampai / hingga"},
                    {"hanzi": "不止", "pinyin": "bùzhǐ", "indo": "lebih dari / tak berhenti"},
                ],
                "part1Sentences": [
                    {"hanzi": "这次 比赛 的 报名 时间 周五 截止", "pinyin": "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ", "indo": "Waktu pendaftaran lomba kali ini ditutup hari Jumat."},
                    {"hanzi": "到 目前 为止 一切 准备 工作 都很 顺利", "pinyin": "Dào mùqián wéizhǐ yíqiè zhǔnbèi gōngzuò dōuhěn shùnlì", "indo": "Hingga saat ini semua persiapan berjalan sangat lancar."},
                ],
                "part2Sentences": [
                    {"hanzi": "这本 精彩的 小说 我 已经 读了 不止 两遍", "pinyin": "Zhèběn jīngcǎide xiǎoshuō wǒ yǐjīng dúle bùzhǐ liǎngbiàn", "indo": "Novel menarik ini sudah saya baca lebih dari dua kali."},
                    {"hanzi": "活动 优惠 将 持续 到 本月底 为止", "pinyin": "Huódòng yōuhuì jiāng chíxù dào běnyuèdǐ wéizhǐ", "indo": "Promo acara ini akan berlangsung hingga akhir bulan ini."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Tak Kuasa, Dingin Ekstrem & Kejahatan",
                "words": [
                    {"hanzi": "不禁", "pinyin": "bùjīn", "indo": "tak kuasa menahan"},
                    {"hanzi": "严寒", "pinyin": "yánhán", "indo": "dingin menusuk"},
                    {"hanzi": "罪", "pinyin": "zuì", "indo": "kejahatan / dosa"},
                ],
                "part1Sentences": [
                    {"hanzi": "看到 感人的 电影 结局 她 不禁 流下 眼泪", "pinyin": "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi", "indo": "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata."},
                    {"hanzi": "北方 冬天 严寒 出门 要 穿 厚 羽绒服", "pinyin": "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú", "indo": "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal."},
                ],
                "part2Sentences": [
                    {"hanzi": "听完 这个 笑话 大家 不禁 哈哈 大笑", "pinyin": "Tīngwán zhège xiàohua dàjiā bùjīn hāhā dàxiào", "indo": "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak."},
                    {"hanzi": "法律 面前 人人 平等 违法 必 究 罪", "pinyin": "Fǎlǜ miànqián rénrén píngděng wéifǎ bì jiū zuì", "indo": "Di hadapan hukum semua setara, pelanggaran pasti ditindak."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Pulpen, Cincin & Ilmu Sosial",
                "words": [
                    {"hanzi": "钢笔", "pinyin": "gāngbǐ", "indo": "pulpen tinta"},
                    {"hanzi": "戒指", "pinyin": "jièzhi", "indo": "cincin"},
                    {"hanzi": "文科", "pinyin": "wénkē", "indo": "jurusan ilmu sosial/sastra"},
                ],
                "part1Sentences": [
                    {"hanzi": "爷爷 送给 我 一支 非常 精致的 钢笔", "pinyin": "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ", "indo": "Kakek menghadiahkan saya sebatang pulpen yang sangat indah."},
                    {"hanzi": "她 手上 戴着 一枚 简洁的 银 戒指", "pinyin": "Tā shǒushàng dàizhe yìméi jiǎnjiéde yín jièzhi", "indo": "Di jarinya melingkar sebuah cincin perak yang simpel."},
                ],
                "part2Sentences": [
                    {"hanzi": "高中 分班 时 姐姐 选择 了 文科", "pinyin": "Gāozhōng fēnbān shí jiějie xuǎnzé le wénkē", "indo": "Saat penjurusan SMA, kakak perempuan memilih jurusan sastra dan sosial."},
                    {"hanzi": "用 钢笔 练字 可以 让 字体 更 好看", "pinyin": "Yòng gāngbǐ liànzì kěyǐ ràng zìtǐ gèng hǎokàn", "indo": "Berlatih menulis dengan pulpen membuat tulisan tangan lebih rapi."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Menantu Perempuan & Bibi",
                "words": [
                    {"hanzi": "媳妇", "pinyin": "xífu", "indo": "menantu perempuan / istri"},
                    {"hanzi": "姨", "pinyin": "yí", "indo": "bibi / tante"},
                ],
                "part1Sentences": [
                    {"hanzi": "婆婆 逢人 就 夸 自己 的 媳妇 勤快", "pinyin": "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài", "indo": "Ibu mertua selalu memuji menantu perempuannya yang rajin."},
                    {"hanzi": "周末 我去 姨 家 吃 了 丰盛的 午饭", "pinyin": "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn", "indo": "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat."},
                ],
                "part2Sentences": [
                    {"hanzi": "小姨 每次 来看 我都 会 带 好吃的 点心", "pinyin": "Xiǎoyí měicì láikàn wǒdōu huì dài hǎochīde diǎnxin", "indo": "Tante setiap kali menjenguk saya selalu membawa camilan enak."},
                    {"hanzi": "哥哥 结婚 后新 媳妇 和 家人 相处 融洽", "pinyin": "Gēge jiéhūn hòuxīn xífu hé jiārén xiāngchǔ róngqià", "indo": "Setelah kakak menikah, menantu baru akrab sekali dengan keluarga."},
                ],
            },
        ],
    },
    {
        "unitNumber": 247,
        "hskLevel": 6,
        "title": "Peradilan, Kasus Hukum, Bukti & Pembelaan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Kasus, Arsip & Pencarian Data",
                "words": [
                    {"hanzi": "案例", "pinyin": "ànlì", "indo": "kasus / studi kasus"},
                    {"hanzi": "档案", "pinyin": "dàng'àn", "indo": "arsip / berkas"},
                    {"hanzi": "查询", "pinyin": "cháxún", "indo": "mengecek / menelusuri"},
                ],
                "part1Sentences": [
                    {"hanzi": "老师 在 课上 分析 了 一个 经典 案例", "pinyin": "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì", "indo": "Guru menganalisis sebuah studi kasus klasik di kelas."},
                    {"hanzi": "手机 上 随时 可以 查询 快递 物流 信息", "pinyin": "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī", "indo": "Di ponsel kita bisa mengecek info pengiriman paket kapan saja."},
                ],
                "part2Sentences": [
                    {"hanzi": "公司 把 员工 档案 整理 得 井井有条", "pinyin": "Gōngsī bǎ yuángōng dàng'àn zhěnglǐ de jǐngjǐngyǒutiáo", "indo": "Perusahaan menata arsip karyawan dengan sangat rapi."},
                    {"hanzi": "请问 在 哪里 可以 查询 考试 成绩", "pinyin": "Qǐngwèn zài nǎlǐ kěyǐ cháxún kǎoshì chéngjì", "indo": "Permisi, di mana saya bisa mengecek nilai ujian?"},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Adil, Keadilan & Sisi Positif",
                "words": [
                    {"hanzi": "公正", "pinyin": "gōngzhèng", "indo": "adil / objektif"},
                    {"hanzi": "正义", "pinyin": "zhèngyì", "indo": "keadilan"},
                    {"hanzi": "正面", "pinyin": "zhèngmiàn", "indo": "bagian depan / positif"},
                ],
                "part1Sentences": [
                    {"hanzi": "裁判 的 判罚 非常 公正 赢得 大家 认可", "pinyin": "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě", "indo": "Keputusan wasit sangat adil dan diakui semua orang."},
                    {"hanzi": "他是 一个 充满 正义 感 的 好 青年", "pinyin": "Tāshì yígè chōngmǎn zhèngyì gǎn de hǎo qīngnián", "indo": "Dia adalah pemuda baik yang penuh rasa keadilan."},
                ],
                "part2Sentences": [
                    {"hanzi": "请把 身份证 的 正面 和 反面 都 复印", "pinyin": "Qǐngbǎ shēnfènzhèng de zhèngmiàn hé fǎnmiàn dōu fùyìn", "indo": "Tolong fotokopi sisi depan dan belakang kartu identitas."},
                    {"hanzi": "我们 应该用 正面 积极 的 心态 面对 生活", "pinyin": "Wǒmen yīnggāiyòng zhèngmiàn jījí de xīntài miànduì shēnghuó", "indo": "Kita harus menghadapi hidup dengan sikap positif."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Meluruskan, Pengaduan & Keputusan",
                "words": [
                    {"hanzi": "纠正", "pinyin": "jiūzhèng", "indo": "memperbaiki / meluruskan"},
                    {"hanzi": "投诉", "pinyin": "tóusù", "indo": "mengajukan keluhan"},
                    {"hanzi": "决策", "pinyin": "juécè", "indo": "pengambilan keputusan"},
                ],
                "part1Sentences": [
                    {"hanzi": "老师 耐心地 帮 我 纠正 了 发音 错误", "pinyin": "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù", "indo": "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan."},
                    {"hanzi": "如果 服务 不好 顾客 可以 拨打 电话 投诉", "pinyin": "Rúguǒ fúwù bùhǎo gùkè kěyǐ bōdǎ diànhuà tóusù", "indo": "Jika layanan kurang baik, pelanggan bisa menelepon untuk mengeluh."},
                ],
                "part2Sentences": [
                    {"hanzi": "领导 听取 大家 建议 后 做出 正确 决策", "pinyin": "Lǐngdǎo tīngqǔ dàjiā jiànyì hòu zuòchū zhèngquè juécè", "indo": "Setelah mendengar saran semua orang, pimpinan mengambil keputusan tepat."},
                    {"hanzi": "发现 坐姿 不对 要 及时 纠正", "pinyin": "Fāxiàn zuòzī búduì yào jíshí jiūzhèng", "indo": "Jika menyadari posisi duduk salah, segera perbaiki."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Awalnya, Titik Awal & Asal Usul",
                "words": [
                    {"hanzi": "起初", "pinyin": "qǐchū", "indo": "pada awalnya"},
                    {"hanzi": "起点", "pinyin": "qǐdiǎn", "indo": "titik awal / garis start"},
                    {"hanzi": "起源", "pinyin": "qǐyuán", "indo": "berasal dari / asal usul"},
                ],
                "part1Sentences": [
                    {"hanzi": "起初 我 觉得 中文 很难 现在 越来越 喜欢", "pinyin": "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan", "indo": "Awalnya saya merasa Mandarin sulit, sekarang makin suka."},
                    {"hanzi": "运动员们 站在 起点 准备 鸣枪 起跑", "pinyin": "Yùndòngyuánmen zhànzài qǐdiǎn zhǔnbèi míngqiāng qǐpǎo", "indo": "Para atlet berdiri di garis start bersiap berlari."},
                ],
                "part2Sentences": [
                    {"hanzi": "茶 文化 起源 于 中国 已有 几千年 历史", "pinyin": "Chá wénhuà qǐyuán yú Zhōngguó yǐyǒu jǐqiānnián lìshǐ", "indo": "Budaya teh berasal dari Tiongkok dengan sejarah ribuan tahun."},
                    {"hanzi": "毕业 不是 终点 而是 人生 新 的 起点", "pinyin": "Bìyè búshì zhōngdiǎn érshì rénshēng xīn de qǐdiǎn", "indo": "Kelulusan bukan akhir, melainkan titik awal baru kehidupan."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menghargai, Meremehkan & Bangkit",
                "words": [
                    {"hanzi": "看得起", "pinyin": "kàndeqǐ", "indo": "menghargai / menghormati"},
                    {"hanzi": "看不起", "pinyin": "kànbuqǐ", "indo": "meremehkan"},
                    {"hanzi": "兴起", "pinyin": "xīngqǐ", "indo": "mulai populer / bangkit"},
                ],
                "part1Sentences": [
                    {"hanzi": "任何 职业 都 值得 尊重 别 看不起 别人", "pinyin": "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén", "indo": "Profesi apa pun layak dihormati, jangan meremehkan orang lain."},
                    {"hanzi": "谢谢 你 这么 看得起 我把 重任 交给 我", "pinyin": "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ", "indo": "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "近几年 户外 露营 在 年轻人 中 迅速 兴起", "pinyin": "Jìnjǐnián hùwài lùyíng zài niánqīngrén zhōng xùnsù xīngqǐ", "indo": "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda."},
                    {"hanzi": "凭 自己 本事 努力 生活 大家 都 看得起", "pinyin": "Píng zìjǐ běnshi nǔlì shēnghuó dàjiā dōu kàndeqǐ", "indo": "Hidup bekerja keras dengan kemampuan sendiri dihormati semua orang."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "CEO, Motif & Perak",
                "words": [
                    {"hanzi": "总裁", "pinyin": "zǒngcái", "indo": "presiden direktur / CEO"},
                    {"hanzi": "图案", "pinyin": "tú'àn", "indo": "motif / pola gambar"},
                    {"hanzi": "银", "pinyin": "yín", "indo": "perak"},
                ],
                "part1Sentences": [
                    {"hanzi": "公司 总裁在 年会 上 发表 了 热情 演讲", "pinyin": "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng", "indo": "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan."},
                    {"hanzi": "这块 丝巾 上的 传统 花卉 图案 很 精美", "pinyin": "Zhèkuài sījīn shàngde chuántǒng huāhuì tú'àn hěn jīngměi", "indo": "Motif bunga tradisional pada syal sutra ini sangat indah."},
                ],
                "part2Sentences": [
                    {"hanzi": "这枚 银 胸针 是我 在 云南 旅游 买的", "pinyin": "Zhèméi yín xiōngzhēn shìwǒ zài Yúnnán lǚyóu mǎide", "indo": "Bros perak ini saya beli saat berwisata ke Yunnan."},
                    {"hanzi": "设计师 为 咖啡杯 画了 可爱的 熊猫 图案", "pinyin": "Shèjìshī wèi kāfēibēi huàle kě'àide xióngmāo tú'àn", "indo": "Desainer menggambar motif panda lucu untuk cangkir kopi."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Parit & Kematian",
                "words": [
                    {"hanzi": "沟", "pinyin": "gōu", "indo": "parit / selokan"},
                    {"hanzi": "死亡", "pinyin": "sǐwáng", "indo": "kematian"},
                ],
                "part1Sentences": [
                    {"hanzi": "路边有 一条 排水 沟 走路 小心 别 踩空", "pinyin": "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng", "indo": "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok."},
                    {"hanzi": "及时 抢救 有效 降低了 事故 的 死亡 率", "pinyin": "Jíshí qiǎngjiù yǒuxiào jiàngdīle shìgù de sǐwáng lǜ", "indo": "Pertolongan cepat efektif menurunkan tingkat kematian akibat kecelakaan."},
                ],
                "part2Sentences": [
                    {"hanzi": "雨季 来临前 村里 清理 了 所有 排水 沟", "pinyin": "Yǔjì láilínqián cūnlǐ qīnglǐ le suǒyǒu páishuǐ gōu", "indo": "Sebelum musim hujan tiba, warga desa membersihkan semua parit saluran air."},
                    {"hanzi": "珍爱 生命 遵守 交通 规则 远离 危险", "pinyin": "Zhēn'ài shēngmìng zūnshǒu jiāotōng guīzé yuǎnlí wēixiǎn", "indo": "Hargai nyawa, patuhi aturan lalu lintas, dan jauhi bahaya."},
                ],
            },
        ],
    },
    {
        "unitNumber": 248,
        "hskLevel": 6,
        "title": "Pemerintahan, Birokrasi, Kebijakan & Reformasi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Kebijakan, Resmi & Mekanisme",
                "words": [
                    {"hanzi": "政策", "pinyin": "zhèngcè", "indo": "kebijakan"},
                    {"hanzi": "官方", "pinyin": "guānfāng", "indo": "resmi (pemerintah/lembaga)"},
                    {"hanzi": "机制", "pinyin": "jīzhì", "indo": "mekanisme / sistem"},
                ],
                "part1Sentences": [
                    {"hanzi": "新 出台 的 环保 政策 受到 市民 欢迎", "pinyin": "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng", "indo": "Kebijakan lingkungan yang baru terbit disambut baik warga."},
                    {"hanzi": "具体 活动 时间 请 以 官方 通知 为准", "pinyin": "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn", "indo": "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi."},
                ],
                "part2Sentences": [
                    {"hanzi": "良好的 奖励 机制 能 激发 员工 热情", "pinyin": "Liánghǎode jiǎnglì jīzhì néng jīfā yuángōng rèqíng", "indo": "Mekanisme penghargaan yang baik dapat memacu semangat karyawan."},
                    {"hanzi": "大家 可以 在 官方 网站 下载 报名表", "pinyin": "Dàjiā kěyǐ zài guānfāng wǎngzhàn xiàzǎi bàomíngbiǎo", "indo": "Semua orang dapat mengunduh formulir pendaftaran di situs resmi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Pejabat, Pemerintahan & PBB",
                "words": [
                    {"hanzi": "官", "pinyin": "guān", "indo": "pejabat"},
                    {"hanzi": "官员", "pinyin": "guānyuán", "indo": "pejabat pemerintah"},
                    {"hanzi": "联合国", "pinyin": "Liánhéguó", "indo": "Perserikatan Bangsa-Bangsa"},
                ],
                "part1Sentences": [
                    {"hanzi": "各地 官员 来到 这里 交流 城市 建设 经验", "pinyin": "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn", "indo": "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota."},
                    {"hanzi": "联合国 总部 位于 美国 纽约市", "pinyin": "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì", "indo": "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York."},
                ],
                "part2Sentences": [
                    {"hanzi": "他担任 了这次 公益 活动 的 形象 推广 官", "pinyin": "Tādānrèn lezhècì gōngyì huódòng de xíngxiàng tuīguǎng guān", "indo": "Dia menjabat sebagai duta promosi acara sosial kali ini."},
                    {"hanzi": "中文 是 联合国 的 六种 官方 语言 之一", "pinyin": "Zhōngwén shì Liánhéguó de liùzhǒng guānfāng yǔyán zhīyī", "indo": "Bahasa Mandarin adalah salah satu dari enam bahasa resmi PBB."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Merancang, Merenovasi & Memperkirakan",
                "words": [
                    {"hanzi": "策划", "pinyin": "cèhuà", "indo": "merencanakan acara"},
                    {"hanzi": "改造", "pinyin": "gǎizào", "indo": "merenovasi / mengubah"},
                    {"hanzi": "推测", "pinyin": "tuīcè", "indo": "memperkirakan / menduga"},
                ],
                "part1Sentences": [
                    {"hanzi": "我们 正在 为 公司 周年庆 策划 精彩 节目", "pinyin": "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù", "indo": "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan."},
                    {"hanzi": "这片 老 厂房 经过 改造 变成了 艺术区", "pinyin": "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū", "indo": "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni."},
                ],
                "part2Sentences": [
                    {"hanzi": "看天上 的 乌云 我 推测 下午 会 下雨", "pinyin": "Kàntiānshàng de wūyún wǒ tuīcè xiàwǔ huì xiàyǔ", "indo": "Melihat awan gelap di langit, saya perkirakan sore akan hujan."},
                    {"hanzi": "她策划 的 生日 派对 让 朋友 非常 惊喜", "pinyin": "Tācèhuà de shēngrì pàiduì ràng péngyou fēicháng jīngxǐ", "indo": "Pesta ulang tahun yang dia rancang membuat temannya sangat terkejut senang."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Tanah Air, Lagu Kebangsaan & Negara Bagian",
                "words": [
                    {"hanzi": "祖国", "pinyin": "zǔguó", "indo": "tanah air"},
                    {"hanzi": "国歌", "pinyin": "guógē", "indo": "lagu kebangsaan"},
                    {"hanzi": "州", "pinyin": "zhōu", "indo": "negara bagian / prefektur"},
                ],
                "part1Sentences": [
                    {"hanzi": "升旗 仪式 上 大家 齐声 高唱 国歌", "pinyin": "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē", "indo": "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan."},
                    {"hanzi": "无论 走到 哪里 我们都 热爱 自己 的 祖国", "pinyin": "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó", "indo": "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri."},
                ],
                "part2Sentences": [
                    {"hanzi": "暑假 我们 自驾 游览 了 几个 美丽的 州", "pinyin": "Shǔjià wǒmen zìjià yóulǎn le jǐgè měilìde zhōu", "indo": "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah."},
                    {"hanzi": "每次 听到 国歌 响起 心里 都 感到 自豪", "pinyin": "Měicì tīngdào guógē xiǎngqǐ xīnlǐ dōu gǎndào zìháo", "indo": "Setiap kali mendengar lagu kebangsaan berkumandang, hati terasa bangga."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Arah, Meter Persegi & Tempat Jauh",
                "words": [
                    {"hanzi": "方位", "pinyin": "fāngwèi", "indo": "arah / posisi"},
                    {"hanzi": "平方米", "pinyin": "píngfāngmǐ", "indo": "meter persegi"},
                    {"hanzi": "远方", "pinyin": "yuǎnfāng", "indo": "tempat yang jauh"},
                ],
                "part1Sentences": [
                    {"hanzi": "这套 新 公寓 的 面积 大约 九十 平方米", "pinyin": "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ", "indo": "Luas apartemen baru ini sekitar sembilan puluh meter persegi."},
                    {"hanzi": "在 野外 可以 通过 太阳 辨别 方位", "pinyin": "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi", "indo": "Di alam terbuka kita bisa mengenali arah melalui matahari."},
                ],
                "part2Sentences": [
                    {"hanzi": "趁着 假期 我 想 去 远方 看看 风景", "pinyin": "Chènzhe jiàqī wǒ xiǎng qù yuǎnfāng kànkan fēngjǐng", "indo": "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan."},
                    {"hanzi": "客厅 宽敞 明亮 足足 有 三十 平方米", "pinyin": "Kètīng kuānchang míngliàng zúzú yǒu sānshí píngfāngmǐ", "indo": "Ruang tamu luas dan terang, genap tiga puluh meter persegi."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Zat Padat, Zat Cair & Kaleng",
                "words": [
                    {"hanzi": "固体", "pinyin": "gùtǐ", "indo": "zat padat"},
                    {"hanzi": "液体", "pinyin": "yètǐ", "indo": "zat cair"},
                    {"hanzi": "罐", "pinyin": "guàn", "indo": "kaleng / stoples"},
                ],
                "part1Sentences": [
                    {"hanzi": "水 在 零度 以下 会 结冰 变成 固体", "pinyin": "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ", "indo": "Air di bawah nol derajat akan membeku menjadi zat padat."},
                    {"hanzi": "坐飞机 时 随身 携带 的 液体 不能 超量", "pinyin": "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng", "indo": "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas."},
                ],
                "part2Sentences": [
                    {"hanzi": "茶几 上 放着 一 罐 刚 买的 绿茶", "pinyin": "Chájī shàng fàngzhe yí guàn gāng mǎide lǜchá", "indo": "Di atas meja teh ada sekaleng teh hijau yang baru dibeli."},
                    {"hanzi": "请 帮 我 递 过来 那 罐 蜂蜜", "pinyin": "Qǐng bāng wǒ dì guòlái nà guàn fēngmì", "indo": "Tolong ambilkan saya stoples madu itu."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bayi & Satuan Kapal",
                "words": [
                    {"hanzi": "婴儿", "pinyin": "yīng'ér", "indo": "bayi"},
                    {"hanzi": "艘", "pinyin": "sōu", "indo": "buah (satuan kapal)"},
                ],
                "part1Sentences": [
                    {"hanzi": "摇篮 里 的 小 婴儿 睡得 真 香甜", "pinyin": "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián", "indo": "Bayi kecil di dalam buaian tidur dengan sangat nyenyak."},
                    {"hanzi": "远处 海面 上 驶来 一 艘 白色 邮轮", "pinyin": "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún", "indo": "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih."},
                ],
                "part2Sentences": [
                    {"hanzi": "商场 二楼 设有 干净 舒适的 婴儿 护理室", "pinyin": "Shāngchǎng èrlóu shèyǒu gānjìng shūshìde yīng'ér hùlǐshì", "indo": "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman."},
                    {"hanzi": "码头 上 停靠 着 好几 艘 远洋 货船", "pinyin": "Mǎtóu shàng tíngkào zhe hǎojǐ sōu yuǎnyáng huòchuán", "indo": "Di dermaga bersandar beberapa buah kapal barang samudra."},
                ],
            },
        ],
    },
    {
        "unitNumber": 249,
        "hskLevel": 6,
        "title": "Diplomasi, Hubungan Internasional & Kerja Sama Global",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Diplomasi, Dalam & Luar Negeri, Pergaulan",
                "words": [
                    {"hanzi": "外交", "pinyin": "wàijiāo", "indo": "diplomasi"},
                    {"hanzi": "海内外", "pinyin": "hǎinèiwài", "indo": "dalam dan luar negeri"},
                    {"hanzi": "交际", "pinyin": "jiāojì", "indo": "interaksi sosial"},
                ],
                "part1Sentences": [
                    {"hanzi": "学好 外语 有助于 开展 文化 外交 交流", "pinyin": "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú", "indo": "Menguasai bahasa asing membantu pertukaran diplomasi budaya."},
                    {"hanzi": "这场 国际 展会 吸引了 众多 海内外 客商", "pinyin": "Zhèchǎng guójì zhǎnhuì xīyǐnle zhòngduō hǎinèiwài kèshāng", "indo": "Pameran internasional ini menarik banyak pebisnis dalam dan luar negeri."},
                ],
                "part2Sentences": [
                    {"hanzi": "真诚 倾听 是 日常 交际 中很 重要的 技巧", "pinyin": "Zhēnchéng qīngtīng shì rìcháng jiāojì zhōnghěn zhòngyàode jìqiǎo", "indo": "Mendengarkan dengan tulus adalah keterampilan penting dalam pergaulan."},
                    {"hanzi": "这首 经典 老歌 在 海内外 都很 受 欢迎", "pinyin": "Zhèshǒu jīngdiǎn lǎogē zài hǎinèiwài dōuhěn shòu huānyíng", "indo": "Lagu klasik ini sangat digemari di dalam maupun luar negeri."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Produk Lokal, Seprofesi & Luar Dalam",
                "words": [
                    {"hanzi": "国产", "pinyin": "guóchǎn", "indo": "buatan dalam negeri"},
                    {"hanzi": "同行", "pinyin": "tóngháng", "indo": "rekan seprofesi"},
                    {"hanzi": "内外", "pinyin": "nèiwài", "indo": "bagian dalam dan luar"},
                ],
                "part1Sentences": [
                    {"hanzi": "现在 很多 国产 电子 产品 质量 非常 好", "pinyin": "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo", "indo": "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus."},
                    {"hanzi": "这次 行业 峰会 让 很多 同行 聚在 一起", "pinyin": "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ", "indo": "Konferensi industri ini mempertemukan banyak rekan seprofesi."},
                ],
                "part2Sentences": [
                    {"hanzi": "过年前 全家 把 房子 内外 打扫 得很 干净", "pinyin": "Guòniánqián quánjiā bǎ fángzi nèiwài dǎsǎo dehěn gānjìng", "indo": "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih."},
                    {"hanzi": "国产 新能源 汽车 越来越 受到 消费者 青睐", "pinyin": "Guóchǎn xīnnéngyuán qìchē yuèláiyuè shòudào xiāofèizhě qīnglài", "indo": "Mobil energi baru buatan dalam negeri makin diminati konsumen."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Menarik Kembali, Melemah & Tertutup",
                "words": [
                    {"hanzi": "撤回", "pinyin": "chèhuí", "indo": "menarik kembali pesan"},
                    {"hanzi": "减弱", "pinyin": "jiǎnruò", "indo": "melemah / berkurang"},
                    {"hanzi": "封闭", "pinyin": "fēngbì", "indo": "ditutup / tertutup"},
                ],
                "part1Sentences": [
                    {"hanzi": "发错 消息 后 两分钟 内 可以 撤回", "pinyin": "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí", "indo": "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali."},
                    {"hanzi": "傍晚 时分 台风 的 风力 已经 明显 减弱", "pinyin": "Bàngwǎn shífēn táifēng de fēnglì yǐjīng míngxiǎn jiǎnruò", "indo": "Menjelang sore, kekuatan angin topan sudah melemah drastis."},
                ],
                "part2Sentences": [
                    {"hanzi": "因为 道路 维修 这个 路口 暂时 封闭", "pinyin": "Yīnwèi dàolù wéixiū zhège lùkǒu zànshí fēngbì", "indo": "Karena perbaikan jalan, persimpangan ini ditutup sementara."},
                    {"hanzi": "雨势 减弱 后 我们 决定 继续 出发", "pinyin": "Yǔshì jiǎnruò hòu wǒmen juédìng jìxù chūfā", "indo": "Setelah hujan mereda, kami memutuskan melanjutkan perjalanan."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menyalin, Naik Kendaraan & Melangkah",
                "words": [
                    {"hanzi": "抄", "pinyin": "chāo", "indo": "menyalin catatan"},
                    {"hanzi": "乘", "pinyin": "chéng", "indo": "naik kendaraan"},
                    {"hanzi": "迈", "pinyin": "mài", "indo": "melangkah"},
                ],
                "part1Sentences": [
                    {"hanzi": "我把 老师 写的 重点 句子 抄在 笔记本 上", "pinyin": "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng", "indo": "Saya menyalin kalimat penting dari guru ke buku catatan."},
                    {"hanzi": "明天 早上 我 乘 高铁 去 上海 出差", "pinyin": "Míngtiān zǎoshang wǒ chéng gāotiě qù Shànghǎi chūchāi", "indo": "Besok pagi saya naik kereta cepat ke Shanghai untuk dinas."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 勇敢地 迈 出了 创业 的 第一步", "pinyin": "Tā yǒnggǎnde mài chūle chuàngyè de dìyībù", "indo": "Dia dengan berani melangkahkan langkah pertama berwirausaha."},
                    {"hanzi": "下班 高峰期 乘 地铁 比 开车 更 省时间", "pinyin": "Xiàbān gāofēngqī chéng dìtiě bǐ kāichē gèng shěngshíjiān", "indo": "Saat jam pulang kerja, naik MRT lebih hemat waktu daripada menyetir."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menerobos, Merebut & Memperhatikan",
                "words": [
                    {"hanzi": "闯", "pinyin": "chuǎng", "indo": "menerobos / merantau"},
                    {"hanzi": "夺", "pinyin": "duó", "indo": "merebut / meraih"},
                    {"hanzi": "顾", "pinyin": "gù", "indo": "mengurus / memperhatikan"},
                ],
                "part1Sentences": [
                    {"hanzi": "无论 多 着急 过马路 都 不能 闯 红灯", "pinyin": "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng", "indo": "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah."},
                    {"hanzi": "中国 跳水队 再次 成功 夺 得 冠军", "pinyin": "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn", "indo": "Tim loncat indah Tiongkok kembali berhasil meraih juara."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 最近 太忙 连 吃饭 都顾 不 上", "pinyin": "Tā zuìjìn tàimáng lián chīfàn dōugù bú shàng", "indo": "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan."},
                    {"hanzi": "年轻人 应该 勇敢去 外面 的 世界 闯 一闯", "pinyin": "Niánqīngrén yīnggāi yǒnggǎnqù wàimiàn de shìjiè chuǎng yìchuǎng", "indo": "Anak muda sebaiknya berani merantau mencoba dunia luar."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Mengancingkan, Memutar & Menuntun",
                "words": [
                    {"hanzi": "扣", "pinyin": "kòu", "indo": "mengancingkan / memotong"},
                    {"hanzi": "扭", "pinyin": "niǔ", "indo": "memutar / terkilir"},
                    {"hanzi": "牵", "pinyin": "qiān", "indo": "menggandeng / menuntun"},
                ],
                "part1Sentences": [
                    {"hanzi": "外面 起风 了快 把 外套 扣子 扣 好", "pinyin": "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo", "indo": "Di luar berangin, cepat kancingkan jaketmu dengan baik."},
                    {"hanzi": "打球 时 不小心 把 脚踝 扭 伤 了", "pinyin": "Dǎqiú shí bùxiǎoxīn bǎ jiǎohuái niǔ shāng le", "indo": "Saat bermain bola tidak sengaja pergelangan kaki terkilir."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 牵 着 孩子 的 小手 过 马路", "pinyin": "Māma qiān zhe háizi de xiǎoshǒu guò mǎlù", "indo": "Ibu menggandeng tangan kecil anaknya menyeberang jalan."},
                    {"hanzi": "请 轻轻 扭 开 瓶盖 别 用力 过猛", "pinyin": "Qǐng qīngqīng niǔ kāi pínggài bié yònglì guòměng", "indo": "Tolong putar buka tutup botol pelan-pelan, jangan terlalu keras."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Menggantung & Memasukkan",
                "words": [
                    {"hanzi": "吊", "pinyin": "diào", "indo": "menggantung"},
                    {"hanzi": "塞", "pinyin": "sāi", "indo": "memasukkan / menyumpal"},
                ],
                "part1Sentences": [
                    {"hanzi": "客厅 天花板 上 吊 着 一盏 漂亮的 水晶灯", "pinyin": "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng", "indo": "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah."},
                    {"hanzi": "行李箱 已经 塞 满了 再也 装不 下 了", "pinyin": "Xínglixiāng yǐjīng sāi mǎnle zàiyě zhuāngbú xià le", "indo": "Koper sudah terisi penuh sesak, tidak muat lagi."},
                ],
                "part2Sentences": [
                    {"hanzi": "出门 时 奶奶 往我 包里 塞了 好多 零食", "pinyin": "Chūmén shí nǎinai wǎngwǒ bāolǐ sāile hǎoduō língshí", "indo": "Saat hendak pergi, Nenek memasukkan banyak camilan ke tas saya."},
                    {"hanzi": "阳台 上 吊 着 几盆 绿油油 的 吊兰", "pinyin": "Yángtái shàng diào zhe jǐpén lǜyóuyóu de diàolán", "indo": "Di balkon tergantung beberapa pot tanaman hijau segar."},
                ],
            },
        ],
    },
    {
        "unitNumber": 250,
        "hskLevel": 6,
        "title": "Pertahanan, Keamanan Nasional, Konflik & Perdamaian",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Perdamaian, Harmonis & Ramah Lembut",
                "words": [
                    {"hanzi": "和平", "pinyin": "hépíng", "indo": "perdamaian"},
                    {"hanzi": "和谐", "pinyin": "héxié", "indo": "harmonis"},
                    {"hanzi": "温和", "pinyin": "wēnhé", "indo": "lembut / sejuk"},
                ],
                "part1Sentences": [
                    {"hanzi": "我们 珍惜 来之不易 的 和平 幸福 生活", "pinyin": "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó", "indo": "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat."},
                    {"hanzi": "邻里 之间 互相 帮助 社区 气氛 非常 和谐", "pinyin": "Línlǐ zhījiān hùxiāng bāngzhù shèqū qìfēn fēicháng héxié", "indo": "Tetangga saling membantu sehingga suasana lingkungan sangat harmonis."},
                ],
                "part2Sentences": [
                    {"hanzi": "这里 四季 气候 温和 非常 适合 居住", "pinyin": "Zhèlǐ sìjì qìhòu wēnhé fēicháng shìhé jūzhù", "indo": "Iklim empat musim di sini sejuk dan sangat cocok untuk ditinggali."},
                    {"hanzi": "王老师 脾气 温和 从来 不 对 学生 发火", "pinyin": "Wánglǎoshī píqi wēnhé cónglái bù duì xuésheng fāhuǒ", "indo": "Guru Wang bertutur lembut dan tidak pernah marah pada murid."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Bendera, Harta Nasional & Kondisi Negara",
                "words": [
                    {"hanzi": "国旗", "pinyin": "guóqí", "indo": "bendera nasional"},
                    {"hanzi": "国宝", "pinyin": "guóbǎo", "indo": "harta nasional"},
                    {"hanzi": "国情", "pinyin": "guóqíng", "indo": "kondisi nasional"},
                ],
                "part1Sentences": [
                    {"hanzi": "每周一 早上 学校 操场 都会 升起 国旗", "pinyin": "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí", "indo": "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional."},
                    {"hanzi": "可爱的 大熊猫 是 闻名 世界 的 国宝", "pinyin": "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo", "indo": "Panda raksasa yang lucu adalah harta nasional terkenal di dunia."},
                ],
                "part2Sentences": [
                    {"hanzi": "制定 发展 规划要 结合 本国 的 实际 国情", "pinyin": "Zhìdìng fāzhǎn guīhuàyào jiéhé běnguó de shíjì guóqíng", "indo": "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara."},
                    {"hanzi": "广场 上 鲜艳的 国旗 迎风 飘扬", "pinyin": "Guǎngchǎng shàng xiānyànde guóqí yíngfēng piāoyáng", "indo": "Bendera nasional yang cerah berkibar tertiup angin di alun-alun."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Pahlawan, Juara Dua & Sederhana",
                "words": [
                    {"hanzi": "英雄", "pinyin": "yīngxióng", "indo": "pahlawan"},
                    {"hanzi": "亚军", "pinyin": "yàjūn", "indo": "juara kedua / runner-up"},
                    {"hanzi": "平凡", "pinyin": "píngfán", "indo": "biasa / sederhana"},
                ],
                "part1Sentences": [
                    {"hanzi": "在 危急 时刻 挺身而出 的 消防员 是 英雄", "pinyin": "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng", "indo": "Petugas pemadam yang maju di saat genting adalah pahlawan."},
                    {"hanzi": "我们 班 篮球队 在 校赛 中 获得了 亚军", "pinyin": "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn", "indo": "Tim basket kelas kami meraih juara kedua di turnamen sekolah."},
                ],
                "part2Sentences": [
                    {"hanzi": "许多 平凡 的 岗位 也 在 默默 奉献", "pinyin": "Xǔduō píngfán de gǎngwèi yě zài mòmò fèngxiàn", "indo": "Banyak pekerjaan sederhana juga berkontribusi dalam diam."},
                    {"hanzi": "虽然只 拿到 亚军 但 大家 已经 拼尽 全力", "pinyin": "Suīránzhǐ nádào yàjūn dàn dàjiā yǐjīng pīnjìn quánlì", "indo": "Meski hanya meraih juara dua, semua sudah berjuang sekuat tenaga."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Pasukan, Tentara & Jenderal",
                "words": [
                    {"hanzi": "部队", "pinyin": "bùduì", "indo": "pasukan / kesatuan"},
                    {"hanzi": "军队", "pinyin": "jūnduì", "indo": "tentara / militer"},
                    {"hanzi": "将军", "pinyin": "jiāngjūn", "indo": "jenderal"},
                ],
                "part1Sentences": [
                    {"hanzi": "洪水 来临 时 救援 部队 第一时间 赶到", "pinyin": "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào", "indo": "Saat banjir datang, pasukan penyelamat segera tiba pertama kali."},
                    {"hanzi": "这支 纪律 严明的 军队 守护 着 边境 安全", "pinyin": "Zhèzhī jìlǜ yánmíngde jūnduì shǒuhù zhe biānjìng ānquán", "indo": "Tentara yang berdisiplin tinggi ini menjaga keamanan perbatasan."},
                ],
                "part2Sentences": [
                    {"hanzi": "历史书 里记载 了 这位 古代 将军 的 故事", "pinyin": "Lìshǐshū lǐjìzǎi le zhèwèi gǔdài jiāngjūn de gùshi", "indo": "Di buku sejarah tercatat kisah jenderal zaman kuno ini."},
                    {"hanzi": "哥哥 退伍 前在 部队 锻炼 了 两 年", "pinyin": "Gēge tuìwǔ qiánzài bùduì duànliàn le liǎng nián", "indo": "Sebelum selesai dinas, kakak berlatih di kesatuan selama dua tahun."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mengalahkan, Berjuang & Perang",
                "words": [
                    {"hanzi": "战胜", "pinyin": "zhànshèng", "indo": "mengalahkan / mengatasi"},
                    {"hanzi": "战斗", "pinyin": "zhàndòu", "indo": "bertempur / berjuang"},
                    {"hanzi": "战争", "pinyin": "zhànzhēng", "indo": "peperangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "只要 保持 信心 我们 一定 能 战胜 困难", "pinyin": "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan", "indo": "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan."},
                    {"hanzi": "人类 历史 上的 战争 带来 了 无数 痛苦", "pinyin": "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ", "indo": "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga."},
                ],
                "part2Sentences": [
                    {"hanzi": "医护 人员 始终 战斗 在 救死扶伤 的 一线", "pinyin": "Yīhù rényuán shǐzhōng zhàndòu zài jiùsǐfúshāng de yíxiàn", "indo": "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa."},
                    {"hanzi": "他战胜 了 内心 的 紧张 顺利 完成 演讲", "pinyin": "Tāzhànshèng le nèixīn de jǐnzhāng shùnlì wánchéng yǎnjiǎng", "indo": "Dia mengatasi rasa gugupnya dan menyelesaikan pidato dengan lancar."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Berdebat, Kontroversi & Mengabaikan",
                "words": [
                    {"hanzi": "争论", "pinyin": "zhēnglùn", "indo": "berdebat"},
                    {"hanzi": "争议", "pinyin": "zhēngyì", "indo": "kontroversi / perselisihan"},
                    {"hanzi": "忽略", "pinyin": "hūlüè", "indo": "mengabaikan / melewatkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "大家 就 这个 方案 展开 了 激烈的 争论", "pinyin": "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn", "indo": "Semua orang berdebat hangat mengenai rencana ini."},
                    {"hanzi": "这部新 电影 上映 后 引起 了 不少 争议", "pinyin": "Zhèbùxīn diànyǐng shàngyìng hòu yǐnqǐ le bùshǎo zhēngyì", "indo": "Film baru ini menimbulkan cukup banyak kontroversi setelah tayang."},
                ],
                "part2Sentences": [
                    {"hanzi": "工作 再忙 也 不要 忽略 自己 的 身体健康", "pinyin": "Gōngzuò zàimáng yě búyào hūlüè zìjǐ de shēntǐjiànkāng", "indo": "Sesibuk apa pun bekerja, jangan abaikan kesehatan tubuh sendiri."},
                    {"hanzi": "检查 作业 时别 忽略 这些 容易 错的 细节", "pinyin": "Jiǎnchá zuòyè shíbié hūlüè zhèxiē róngyì cuòde xìjié", "indo": "Saat memeriksa tugas, jangan lewatkan detail yang mudah salah ini."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Luas Membentang & Senjata",
                "words": [
                    {"hanzi": "广阔", "pinyin": "guǎngkuò", "indo": "luas membentang"},
                    {"hanzi": "武器", "pinyin": "wǔqì", "indo": "senjata"},
                ],
                "part1Sentences": [
                    {"hanzi": "站在 山顶 放眼 望去 眼前 是 广阔的 草原", "pinyin": "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán", "indo": "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas."},
                    {"hanzi": "知识 是 我们 改变 命运 最 有力的 武器", "pinyin": "Zhīshi shì wǒmen gǎibiàn mìngyùn zuì yǒulìde wǔqì", "indo": "Pengetahuan adalah senjata terkuat kita untuk mengubah nasib."},
                ],
                "part2Sentences": [
                    {"hanzi": "人工智能 领域 拥有 非常 广阔 的 发展 空间", "pinyin": "Réngōngzhìnéng lǐngyù yōngyǒu fēicháng guǎngkuò de fāzhǎn kōngjiān", "indo": "Bidang kecerdasan buatan memiliki ruang pengembangan yang sangat luas."},
                    {"hanzi": "博物馆 里 展出 了 许多 古代 青铜 武器", "pinyin": "Bówùguǎn lǐ zhǎnchū le xǔduō gǔdài qīngtóng wǔqì", "indo": "Di museum dipamerkan banyak senjata perunggu zaman kuno."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH4:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 246-250 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
