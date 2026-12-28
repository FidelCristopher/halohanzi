#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 6 (Bab 256-260)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH6 = [
    {
        "unitNumber": 256,
        "hskLevel": 6,
        "title": "Pendidikan Tinggi, Akademisi, Gelar & Keilmuan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Gelar, Pembimbing & Lanjut Studi",
                "words": [
                    {"hanzi": "学位", "pinyin": "xuéwèi", "indo": "gelar akademik"},
                    {"hanzi": "导师", "pinyin": "dǎoshī", "indo": "dosen pembimbing"},
                    {"hanzi": "升学", "pinyin": "shēngxué", "indo": "melanjutkan studi"},
                ],
                "part1Sentences": [
                    {"hanzi": "姐姐 明年 夏天 就 拿到 硕士 学位 了", "pinyin": "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le", "indo": "Musim panas tahun depan kakak sudah meraih gelar magister."},
                    {"hanzi": "我的 论文 导师 对 学术 研究 非常 严谨", "pinyin": "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn", "indo": "Dosen pembimbing skripsi saya sangat teliti dalam penelitian."},
                ],
                "part2Sentences": [
                    {"hanzi": "初三 学生 最近 都在 认真 准备 升学 考试", "pinyin": "Chūsān xuésheng zuìjìn dōuzài rènzhēn zhǔnbèi shēngxué kǎoshì", "indo": "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut."},
                    {"hanzi": "遇到 论文 难题 可以 随时 请教 导师", "pinyin": "Yùdào lùnwén nántí kěyǐ suíshí qǐngjiào dǎoshī", "indo": "Jika menemui kesulitan skripsi, bisa berkonsultasi ke pembimbing kapan saja."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Dasar, Lanjutan & Pengantar",
                "words": [
                    {"hanzi": "初等", "pinyin": "chūděng", "indo": "tingkat dasar"},
                    {"hanzi": "高等", "pinyin": "gāoděng", "indo": "tingkat tinggi / lanjut"},
                    {"hanzi": "入门", "pinyin": "rùmén", "indo": "pengantar / dasar pemula"},
                ],
                "part1Sentences": [
                    {"hanzi": "这本 教材 非常 适合 初等 水平 的 学习者", "pinyin": "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě", "indo": "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar."},
                    {"hanzi": "大一 学生 每天 都 要 上 高等 数学课", "pinyin": "Dàyī xuésheng měitiān dōu yào shàng gāoděng shùxuékè", "indo": "Mahasiswa tahun pertama harus mengikuti kelas matematika tingkat lanjut."},
                ],
                "part2Sentences": [
                    {"hanzi": "学 吉他 其实 很 容易 入门 难在 坚持", "pinyin": "Xué jítā qíshí hěn róngyì rùmén nánzài jiānchí", "indo": "Belajar gitar sebenarnya mudah di tahap pemula, sulitnya di konsistensi."},
                    {"hanzi": "我 买了 一本 摄影 入门 指南 打算 自学", "pinyin": "Wǒ mǎile yìběn shèyǐng rùmén zhǐnán dǎsuàn zìxué", "indo": "Saya membeli buku pengantar fotografi untuk belajar mandiri."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Bimbingan, Diskusi Ilmiah & Maestro",
                "words": [
                    {"hanzi": "辅导", "pinyin": "fǔdǎo", "indo": "membimbing / les"},
                    {"hanzi": "研讨", "pinyin": "yántǎo", "indo": "berdiskusi ilmiah / seminar"},
                    {"hanzi": "大师", "pinyin": "dàshī", "indo": "maestro / pakar besar"},
                ],
                "part1Sentences": [
                    {"hanzi": "晚上 爸爸 经常 耐心地 辅导 弟弟 做 作业", "pinyin": "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè", "indo": "Malam hari Ayah sering sabar membimbing adik mengerjakan PR."},
                    {"hanzi": "下周 学校 举办 一场 教育 创新 研讨会", "pinyin": "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì", "indo": "Minggu depan sekolah mengadakan seminar inovasi pendidikan."},
                ],
                "part2Sentences": [
                    {"hanzi": "美术馆 正在 展出 国画 大师 的 经典 作品", "pinyin": "Měishùguǎn zhèngzài zhǎnchū guóhuà dàshī de jīngdiǎn zuòpǐn", "indo": "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok."},
                    {"hanzi": "老师 课后 留下 专门 给 同学 辅导 语法", "pinyin": "Lǎoshī kèhòu liúxià zhuānmén gěi tóngxué fǔdǎo yǔfǎ", "indo": "Guru tinggal seusai kelas khusus membimbing tata bahasa siswa."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Membangun, Populer & Posisi Kerja",
                "words": [
                    {"hanzi": "打造", "pinyin": "dǎzào", "indo": "membangun / menciptakan"},
                    {"hanzi": "热门", "pinyin": "rèmén", "indo": "populer / ramai diminati"},
                    {"hanzi": "职位", "pinyin": "zhíwèi", "indo": "jabatan / lowongan posisi"},
                ],
                "part1Sentences": [
                    {"hanzi": "团队 齐心协力 打造 出了 一款 爆款 应用", "pinyin": "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng", "indo": "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer."},
                    {"hanzi": "人工智能 是 近年 最 热门 的 大学 专业", "pinyin": "Réngōngzhìnéng shì jìnnián zuì rèmén de dàxué zhuānyè", "indo": "Kecerdasan buatan adalah jurusan kuliah paling populer belakangan ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "他在 招聘 网站 申请 了 产品 经理 职位", "pinyin": "Tāzài zhāopìn wǎngzhàn shēnqǐng le chǎnpǐn jīnglǐ zhíwèi", "indo": "Dia melamar posisi manajer produk di situs lowongan kerja."},
                    {"hanzi": "节假日 热门 景区 的 门票 要 提前 预订", "pinyin": "Jiéjiàrì rèmén jǐngqū de ménpiào yào tíqián yùdìng", "indo": "Tiket tempat wisata populer saat hari libur harus dipesan lebih awal."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mengembalikan, Selisih & Tagihan",
                "words": [
                    {"hanzi": "归还", "pinyin": "guīhuán", "indo": "mengembalikan"},
                    {"hanzi": "出入", "pinyin": "chūrù", "indo": "selisih / keluar masuk"},
                    {"hanzi": "账单", "pinyin": "zhàngdān", "indo": "tagihan / bon"},
                ],
                "part1Sentences": [
                    {"hanzi": "图书馆 借的 书请 在 一个月 内 按时 归还", "pinyin": "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán", "indo": "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan."},
                    {"hanzi": "这个 方案的 预算 和 实际 花费 有些 出入", "pinyin": "Zhège fāng'ànde yùsuàn hé shíjì huāfèi yǒuxiē chūrù", "indo": "Anggaran rencana ini sedikit berselisih dengan pengeluaran aktual."},
                ],
                "part2Sentences": [
                    {"hanzi": "服务员 你好 请 把 我们的 账单 拿 过来", "pinyin": "Fúwùyuán nǐhǎo qǐng bǎ wǒmende zhàngdān ná guòlái", "indo": "Permisi pelayan, tolong bawakan tagihan kami."},
                    {"hanzi": "每月底 我 都会 检查 信用卡 账单 明细", "pinyin": "Měiyuèdǐ wǒ dōuhuì jiǎnchá xìnyòngkǎ zhàngdān míngxì", "indo": "Setiap akhir bulan saya selalu memeriksa rincian tagihan kartu kredit."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Guru/Suhu, Desain Gaya & Larut Malam",
                "words": [
                    {"hanzi": "师父", "pinyin": "shīfu", "indo": "guru seni/bela diri / suhu"},
                    {"hanzi": "造型", "pinyin": "zàoxíng", "indo": "desain bentuk / gaya"},
                    {"hanzi": "深夜", "pinyin": "shēnyè", "indo": "larut malam"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 跟着 师父 学了 五年 传统 木雕 手艺", "pinyin": "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì", "indo": "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya."},
                    {"hanzi": "这座 新 博物馆 的 建筑 造型 非常 独特", "pinyin": "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè", "indo": "Desain bentuk arsitektur museum baru ini sangat unik."},
                ],
                "part2Sentences": [
                    {"hanzi": "已经 深夜 了 大家 都 早点 休息 吧", "pinyin": "Yǐjīng shēnyè le dàjiā dōu zǎodiǎn xiūxi ba", "indo": "Sudah larut malam, ayo semua segera beristirahat."},
                    {"hanzi": "甜品店 的 小熊 造型 蛋糕 特别 可爱", "pinyin": "Tiánpǐndiàn de xiǎoxióng zàoxíng dàngāo tèbié kě'ài", "indo": "Kue berbentuk beruang kecil di toko kue itu sangat lucu."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Kuntum Bunga & Menggali",
                "words": [
                    {"hanzi": "花朵", "pinyin": "huāduǒ", "indo": "kuntum bunga"},
                    {"hanzi": "挖", "pinyin": "wā", "indo": "menggali"},
                ],
                "part1Sentences": [
                    {"hanzi": "春天 来了 公园 里 盛开 着 五颜六色的 花朵", "pinyin": "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ", "indo": "Musim semi tiba, di taman bermekaran bunga warna-warni."},
                    {"hanzi": "孩子们 在 沙滩 上 开心地 挖 沙堡", "pinyin": "Háizimen zài shātān shàng kāixīnde wā shābǎo", "indo": "Anak-anak dengan gembira menggali pasir membuat istana di pantai."},
                ],
                "part2Sentences": [
                    {"hanzi": "清晨 露珠 挂在 娇嫩的 花朵 上 格外 美丽", "pinyin": "Qīngchén lùzhū guàzài jiāonènde huāduǒ shàng géwài měilì", "indo": "Embun pagi menempel di kuntum bunga yang lembut terlihat sangat indah."},
                    {"hanzi": "工人 正在 路边 挖坑 准备 种 新 树苗", "pinyin": "Gōngrén zhèngzài lùbiān wākēng zhǔnbèi zhòng xīn shùmiáo", "indo": "Pekerja sedang menggali lubang di tepi jalan untuk menanam bibit pohon baru."},
                ],
            },
        ],
    },
    {
        "unitNumber": 257,
        "hskLevel": 6,
        "title": "Sastra, Puisi, Novel, Naskah & Kritik Karya",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Puisi Klasik, Sajak & Prosa",
                "words": [
                    {"hanzi": "诗词", "pinyin": "shīcí", "indo": "puisi klasik"},
                    {"hanzi": "诗歌", "pinyin": "shīgē", "indo": "puisi / sajak"},
                    {"hanzi": "散文", "pinyin": "sǎnwén", "indo": "prosa / esai sastra"},
                ],
                "part1Sentences": [
                    {"hanzi": "妈妈 从小 就 教 我 背诵 古代 诗词", "pinyin": "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí", "indo": "Ibu sejak kecil mengajari saya menghafal puisi klasik."},
                    {"hanzi": "我 喜欢 在 咖啡馆 里 读 现代 诗歌", "pinyin": "Wǒ xǐhuan zài kāfēiguǎn lǐ dú xiàndài shīgē", "indo": "Saya suka membaca puisi modern di dalam kafe."},
                ],
                "part2Sentences": [
                    {"hanzi": "这位 作家的 散文 语言 优美 读着 很 温暖", "pinyin": "Zhèwèi zuòjiāde sǎnwén yǔyán yōuměi dúzhe hěn wēnnuǎn", "indo": "Prosa penulis ini bahasanya indah dan terasa hangat saat dibaca."},
                    {"hanzi": "周末 书店 举办 了 一场 诗歌 朗诵会", "pinyin": "Zhōumò shūdiàn jǔbàn le yìchǎng shīgē lǎngsònghuì", "indo": "Akhir pekan toko buku mengadakan acara pembacaan puisi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Naskah, Draf & Skenario",
                "words": [
                    {"hanzi": "稿件", "pinyin": "gǎojiàn", "indo": "naskah artikel"},
                    {"hanzi": "稿子", "pinyin": "gǎozi", "indo": "draf tulisan"},
                    {"hanzi": "剧本", "pinyin": "jùběn", "indo": "naskah drama / skenario"},
                ],
                "part1Sentences": [
                    {"hanzi": "编辑 正在 仔细 审阅 作者 寄来的 稿件", "pinyin": "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn", "indo": "Editor sedang memeriksa naskah kiriman penulis dengan teliti."},
                    {"hanzi": "演讲 之前 我把 演讲 稿子 修改 了 三遍", "pinyin": "Yǎnjiǎng zhīqián wǒbǎ yǎnjiǎng gǎozi xiūgǎi le sānbiàn", "indo": "Sebelum berpidato, saya merevisi draf pidato tiga kali."},
                ],
                "part2Sentences": [
                    {"hanzi": "这部 悬疑 电影 的 剧本 写得 非常 精彩", "pinyin": "Zhèbù xuányí diànyǐng de jùběn xiěde fēicháng jīngcǎi", "indo": "Skenario film misteri ini ditulis dengan sangat memukau."},
                    {"hanzi": "记者 熬夜 终于 把 新闻 稿件 写完了", "pinyin": "Jìzhě áoyè zhōngyú bǎ xīnwén gǎojiàn xiěwánle", "indo": "Wartawan begadang dan akhirnya menyelesaikan naskah berita."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Karya Tulis, Literatur & Ilmu Pengetahuan",
                "words": [
                    {"hanzi": "著作", "pinyin": "zhùzuò", "indo": "karya tulis / buku ilmiah"},
                    {"hanzi": "文献", "pinyin": "wénxiàn", "indo": "literatur / referensi"},
                    {"hanzi": "学问", "pinyin": "xuéwen", "indo": "ilmu pengetahuan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这位老 教授 一生 出版 了 多部 学术 著作", "pinyin": "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò", "indo": "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya."},
                    {"hanzi": "写 毕业 论文 需要 查阅 大量 中英文 文献", "pinyin": "Xiě bìyè lùnwén xūyào cháyuè dàliàng ZhōngYīngwén wénxiàn", "indo": "Menulis skripsi perlu menelusuri banyak literatur Mandarin dan Inggris."},
                ],
                "part2Sentences": [
                    {"hanzi": "别看 做菜 简单 其实 里面 学问 很大", "pinyin": "Biékàn zuòcài jiǎndān qíshí lǐmiàn xuéwen hěndà", "indo": "Jangan anggap memasak itu mudah, sebenarnya ilmunya sangat dalam."},
                    {"hanzi": "图书馆 保存 着 许多 珍贵的 历史 文献", "pinyin": "Túshūguǎn bǎocún zhe xǔduō zhēnguìde lìshǐ wénxiàn", "indo": "Perpustakaan menyimpan banyak dokumen literatur sejarah berharga."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Sastra & Seni, Bernyanyi & Jilid",
                "words": [
                    {"hanzi": "文艺", "pinyin": "wényì", "indo": "sastra dan seni"},
                    {"hanzi": "歌唱", "pinyin": "gēchàng", "indo": "bernyanyi"},
                    {"hanzi": "卷", "pinyin": "juàn", "indo": "jilid / volume buku"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 街区 里 开了 很多 文艺 风格的 书店", "pinyin": "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn", "indo": "Di kawasan itu buka banyak toko buku bergaya seni dan sastra."},
                    {"hanzi": "孩子们 在 舞台 上 欢快地 歌唱 祖国", "pinyin": "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó", "indo": "Anak-anak bernyanyi dengan riang di atas panggung."},
                ],
                "part2Sentences": [
                    {"hanzi": "这套 历史 百科 全书 一共 有 十 卷", "pinyin": "Zhètào lìshǐ bǎikē quánshū yígòng yǒu shí juàn", "indo": "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid."},
                    {"hanzi": "校庆 晚会 上 的 文艺 演出 非常 精彩", "pinyin": "Xiàoqìng wǎnhuì shàng de wényì yǎnchū fēicháng jīngcǎi", "indo": "Pertunjukan seni pada malam perayaan sekolah sangat meriah."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Memberi Makna, Transisi & Signifikan",
                "words": [
                    {"hanzi": "赋予", "pinyin": "fùyǔ", "indo": "memberikan makna/peran"},
                    {"hanzi": "过渡", "pinyin": "guòdù", "indo": "transisi / peralihan"},
                    {"hanzi": "显著", "pinyin": "xiǎnzhù", "indo": "signifikan / mencolok"},
                ],
                "part1Sentences": [
                    {"hanzi": "设计师 为 这座 老建筑 赋予 了 新的 生命", "pinyin": "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng", "indo": "Desainer memberikan kehidupan baru bagi bangunan tua ini."},
                    {"hanzi": "从校园 到 职场 需要 一个 适应 过渡 期", "pinyin": "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī", "indo": "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi."},
                ],
                "part2Sentences": [
                    {"hanzi": "每天 坚持 练习 口语 三个月 效果 非常 显著", "pinyin": "Měitiān jiānchí liànxí kǒuyǔ sāngèyuè xiàoguǒ fēicháng xiǎnzhù", "indo": "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan."},
                    {"hanzi": "文章 这两段 之间 的 过渡 非常 自然", "pinyin": "Wénzhāng zhèliǎngduàn zhījiān de guòdù fēicháng zìrán", "indo": "Transisi antara kedua paragraf artikel ini sangat halus."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Kuota, Keliru & Meledak Viral",
                "words": [
                    {"hanzi": "名额", "pinyin": "míng'é", "indo": "kuota / jumlah tempat"},
                    {"hanzi": "误", "pinyin": "wù", "indo": "keliru / ketinggalan"},
                    {"hanzi": "爆", "pinyin": "bào", "indo": "meledak / viral penuh"},
                ],
                "part1Sentences": [
                    {"hanzi": "这次 免费 讲座 名额 有限 请 尽快 报名", "pinyin": "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng", "indo": "Kuota seminar gratis ini terbatas, silakan segera mendaftar."},
                    {"hanzi": "出门 早一点 免得 路上 堵车 误 了 火车", "pinyin": "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē", "indo": "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 新开的 甜品店 周末 生意 火 爆", "pinyin": "Zhèjiā xīnkāide tiánpǐndiàn zhōumò shēngyi huǒ bào", "indo": "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan."},
                    {"hanzi": "不好意思 我 误 把 你的 雨伞 拿走了", "pinyin": "Bùhǎoyìsi wǒ wù bǎ nǐde yǔsǎn názǒule", "indo": "Maaf, saya keliru mengambil payungmu."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Kuning & Jarum",
                "words": [
                    {"hanzi": "黄", "pinyin": "huáng", "indo": "kuning"},
                    {"hanzi": "针", "pinyin": "zhēn", "indo": "jarum / suntikan"},
                ],
                "part1Sentences": [
                    {"hanzi": "秋天 到了 银杏 树叶 全部 变 黄 了", "pinyin": "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le", "indo": "Musim gugur tiba, daun ginkgo semuanya berubah kuning."},
                    {"hanzi": "扣子 掉了 我找 根 针 帮 你 缝上", "pinyin": "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng", "indo": "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali."},
                ],
                "part2Sentences": [
                    {"hanzi": "小朋友 很勇敢 打 预防 针 一点 也 没哭", "pinyin": "Xiǎopéngyou hěnyǒnggǎn dǎ yùfáng zhēn yìdiǎn yě méikū", "indo": "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali."},
                    {"hanzi": "夕阳 下 金 黄 色的 稻田 格外 迷人", "pinyin": "Xīyáng xià jīn huáng sède dàotián géwài mírén", "indo": "Di bawah senja, sawah kuning keemasan terlihat sangat mempesona."},
                ],
            },
        ],
    },
    {
        "unitNumber": 258,
        "hskLevel": 6,
        "title": "Seni Rupa, Kaligrafi, Patung & Estetika Visual",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Melukis, Komik & Kaligrafi",
                "words": [
                    {"hanzi": "绘画", "pinyin": "huìhuà", "indo": "seni lukis / melukis"},
                    {"hanzi": "漫画", "pinyin": "mànhuà", "indo": "komik / kartun"},
                    {"hanzi": "书画", "pinyin": "shūhuà", "indo": "kaligrafi dan lukisan"},
                ],
                "part1Sentences": [
                    {"hanzi": "妹妹 从小 就 展现 出 极高的 绘画 天赋", "pinyin": "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù", "indo": "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi."},
                    {"hanzi": "我书架 上 收藏 了 很多 经典 漫画 书", "pinyin": "Wǒshūjià shàng shōucáng le hěnduō jīngdiǎn mànhuà shū", "indo": "Di rak buku saya tersimpan banyak koleksi buku komik klasik."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 博物馆 举办 了 传统 书画 艺术展", "pinyin": "Zhōumò bówùguǎn jǔbàn le chuántǒng shūhuà yìshùzhǎn", "indo": "Akhir pekan museum mengadakan pameran seni kaligrafi dan lukisan tradisional."},
                    {"hanzi": "周末 我 报了 一个 零基础 油画 绘画班", "pinyin": "Zhōumò wǒ bàole yígè língjīchǔ yóuhuà huìhuàbān", "indo": "Akhir pekan saya mendaftar kelas melukis cat minyak untuk pemula."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Kreativitas, Ikut Pameran & Estetis",
                "words": [
                    {"hanzi": "创意", "pinyin": "chuàngyì", "indo": "kreativitas / ide kreatif"},
                    {"hanzi": "参展", "pinyin": "cānzhǎn", "indo": "ikut serta pameran"},
                    {"hanzi": "美观", "pinyin": "měiguān", "indo": "indah dipandang / estetis"},
                ],
                "part1Sentences": [
                    {"hanzi": "这个 环保 包装 的 设计 创意 真 巧妙", "pinyin": "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào", "indo": "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas."},
                    {"hanzi": "今年 有 两百 多家 企业 来到 上海 参展", "pinyin": "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn", "indo": "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai."},
                ],
                "part2Sentences": [
                    {"hanzi": "这把 书桌 椅子 既 实用 又 简洁 美观", "pinyin": "Zhèbǎ shūzhuō yǐzi jì shíyòng yòu jiǎnjié měiguān", "indo": "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang."},
                    {"hanzi": "我们 团队 的 广告 创意 获得了 客户 赞赏", "pinyin": "Wǒmen tuánduì de guǎnggào chuàngyì huòdéle kèhù zànshǎng", "indo": "Ide kreatif iklan tim kami mendapat pujian dari klien."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Menggambarkan, Membentuk & Mendirikan",
                "words": [
                    {"hanzi": "描绘", "pinyin": "miáohuì", "indo": "menggambarkan / melukiskan"},
                    {"hanzi": "塑造", "pinyin": "sùzào", "indo": "membentuk karakter"},
                    {"hanzi": "创立", "pinyin": "chuànglì", "indo": "mendirikan merek/lembaga"},
                ],
                "part1Sentences": [
                    {"hanzi": "这幅画 细腻地 描绘 了 江南 水乡 的 秋景", "pinyin": "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng", "indo": "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus."},
                    {"hanzi": "演员 用心 塑造了 一个 令人 难忘 的 角色", "pinyin": "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè", "indo": "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 运动 品牌 创立 于 三十 年 前", "pinyin": "Zhège yùndòng pǐnpái chuànglì yú sānshí nián qián", "indo": "Merek olahraga ini didirikan tiga puluh tahun yang lalu."},
                    {"hanzi": "运动 不仅 强身健体 还 能 塑造 良好 体型", "pinyin": "Yùndòng bùjǐn qiángshēnjiàntǐ hái néng sùzào liánghǎo tǐxíng", "indo": "Olahraga tidak hanya menyehatkan, tapi juga membentuk postur tubuh ideal."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Visual, Pendengaran & Menulis",
                "words": [
                    {"hanzi": "视觉", "pinyin": "shìjué", "indo": "indra penglihatan / visual"},
                    {"hanzi": "听觉", "pinyin": "tīngjué", "indo": "indra pendengaran"},
                    {"hanzi": "书写", "pinyin": "shūxiě", "indo": "menulis (aksara)"},
                ],
                "part1Sentences": [
                    {"hanzi": "这部 科幻 大片 的 视觉 效果 非常 震撼", "pinyin": "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn", "indo": "Efek visual film fiksi ilmiah ini sangat memukau."},
                    {"hanzi": "现场 交响乐 演奏 是 一场 绝佳的 听觉 盛宴", "pinyin": "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn", "indo": "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa."},
                ],
                "part2Sentences": [
                    {"hanzi": "现在 大家 习惯 打字 平时 很少 提笔 书写", "pinyin": "Xiànzài dàjiā xíguàn dǎzì píngshí hěnshǎo tíbǐ shūxiě", "indo": "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan."},
                    {"hanzi": "请 用 黑色 水笔 清晰 书写 您的 姓名", "pinyin": "Qǐng yòng hēisè shuǐbǐ qīngxī shūxiě nínde xìngmíng", "indo": "Mohon tulis nama Anda dengan jelas menggunakan pena hitam."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Buku-Buku, Suka Belajar & Saat Ini",
                "words": [
                    {"hanzi": "书籍", "pinyin": "shūjí", "indo": "buku-buku"},
                    {"hanzi": "好学", "pinyin": "hàoxué", "indo": "gemar belajar"},
                    {"hanzi": "此刻", "pinyin": "cǐkè", "indo": "saat ini juga"},
                ],
                "part1Sentences": [
                    {"hanzi": "阅读 优秀 书籍 可以 让 内心 更加 充实", "pinyin": "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí", "indo": "Membaca buku-buku bermutu dapat membuat batin lebih kaya."},
                    {"hanzi": "弟弟 非常 好学 遇到 不懂的 总 爱 提问", "pinyin": "Dìdi fēicháng hàoxué yùdào bùdǒngde zǒng ài tíwèn", "indo": "Adik sangat gemar belajar, kalau tidak paham selalu rajin bertanya."},
                ],
                "part2Sentences": [
                    {"hanzi": "此刻 窗外 下着 小雨 室内 却 格外 温暖", "pinyin": "Cǐkè chuāngwài xiàzhe xiǎoyǔ shìnèi què géwài wēnnuǎn", "indo": "Saat ini di luar jendela turun hujan rintik, namun di dalam sangat hangat."},
                    {"hanzi": "书店 里 分类 摆放 着 各种 专业 书籍", "pinyin": "Shūdiàn lǐ fēnlèi bǎifàng zhe gèzhǒng zhuānyè shūjí", "indo": "Di toko buku tertata rapi berbagai kategori buku keahlian."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Sejenak, Kaisar & Membenci",
                "words": [
                    {"hanzi": "片刻", "pinyin": "piànkè", "indo": "sejenak / sesaat"},
                    {"hanzi": "皇帝", "pinyin": "huángdì", "indo": "kaisar"},
                    {"hanzi": "恨", "pinyin": "hèn", "indo": "membenci / menyesali"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 稍等 片刻 经理 马上 就 过来 见您", "pinyin": "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín", "indo": "Mohon tunggu sejenak, manajer segera datang menemui Anda."},
                    {"hanzi": "北京 故宫 曾是 明清 两代 皇帝 的 皇宫", "pinyin": "Běijīng Gùgōng céngshì MíngQīng liǎngdài huángdì de huánggōng", "indo": "Kota Terlarang Beijing dulunya adalah istana kaisar Dinasti Ming dan Qing."},
                ],
                "part2Sentences": [
                    {"hanzi": "别把 过去的 不愉快 一直 放在 心上 恨 别人", "pinyin": "Biébǎ guòqùde bùyúkuài yìzhí fàngzài xīnshàng hèn biérén", "indo": "Jangan terus menyimpan kekesalan masa lalu dan membenci orang lain."},
                    {"hanzi": "午休 时 闭目 休息 片刻 下午 更有 精神", "pinyin": "Wǔxiū shí bìmù xiūxi piànkè xiàwǔ gèngyǒu jīngshen", "indo": "Saat istirahat siang pejamkan mata sejenak agar sore lebih segar."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Cuci Muka/Gosok Gigi & Lemak",
                "words": [
                    {"hanzi": "洗漱", "pinyin": "xǐshù", "indo": "cuci muka dan gosok gigi"},
                    {"hanzi": "脂肪", "pinyin": "zhīfáng", "indo": "lemak"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 每天 早上 七点 起床 洗漱 吃 早饭", "pinyin": "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn", "indo": "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan."},
                    {"hanzi": "坚持 有氧 运动 可以 有效 燃烧 多余 脂肪", "pinyin": "Jiānchí yǒuyǎng yùndòng kěyǐ yǒuxiào ránshāo duōyú zhīfáng", "indo": "Rutin olahraga aerobik dapat membakar lemak berlebih secara efektif."},
                ],
                "part2Sentences": [
                    {"hanzi": "出差前 记得 带上 牙刷 毛巾 等 洗漱 用品", "pinyin": "Chūchāiqián jìde dàishàng yáshuā máojīn děng xǐshù yòngpǐn", "indo": "Sebelum dinas, ingat bawa perlengkapan mandi seperti sikat gigi dan handuk."},
                    {"hanzi": "这瓶 牛奶 标注 着低 脂肪 很 适合 减脂期", "pinyin": "Zhèpíng niúnǎi biāozhù zhedī zhīfáng hěn shìhé jiǎnzhīqī", "indo": "Susu botol ini berlabel rendah lemak, sangat cocok saat diet."},
                ],
            },
        ],
    },
    {
        "unitNumber": 259,
        "hskLevel": 6,
        "title": "Musik, Teater, Tari, Film & Seni Pertunjukan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Berperan, Pemeran Utama & Naik Panggung",
                "words": [
                    {"hanzi": "扮演", "pinyin": "bànyǎn", "indo": "memerankan tokoh"},
                    {"hanzi": "主演", "pinyin": "zhǔyǎn", "indo": "pemeran utama / membintangi"},
                    {"hanzi": "上台", "pinyin": "shàngtái", "indo": "naik ke atas panggung"},
                ],
                "part1Sentences": [
                    {"hanzi": "她在 这部 话剧 中 扮演 一位 善良的 老师", "pinyin": "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī", "indo": "Dia memerankan seorang guru yang baik hati dalam drama ini."},
                    {"hanzi": "这部 新 电影 由 两位 实力派 演员 主演", "pinyin": "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn", "indo": "Film baru ini dibintangi oleh dua aktor berbakat."},
                ],
                "part2Sentences": [
                    {"hanzi": "第一次 上台 演讲 时 我 心里 有点 紧张", "pinyin": "Dìyīcì shàngtái yǎnjiǎng shí wǒ xīnlǐ yǒudiǎn jǐnzhāng", "indo": "Pertama kali naik panggung berpidato, hati saya agak gugup."},
                    {"hanzi": "家庭 在 孩子 成长 中 扮演 重要 角色", "pinyin": "Jiātíng zài háizi chéngzhǎng zhōng bànyǎn zhòngyào juésè", "indo": "Keluarga memainkan peran penting dalam tumbuh kembang anak."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Opera Tradisional, Komposisi Musik & Tragedi",
                "words": [
                    {"hanzi": "戏曲", "pinyin": "xìqǔ", "indo": "opera tradisional Tiongkok"},
                    {"hanzi": "乐曲", "pinyin": "yuèqǔ", "indo": "komposisi / alunan musik"},
                    {"hanzi": "悲剧", "pinyin": "bēijù", "indo": "tragedi"},
                ],
                "part1Sentences": [
                    {"hanzi": "奶奶 非常 喜欢 在 电视 上看 传统 戏曲", "pinyin": "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ", "indo": "Nenek sangat suka menonton opera tradisional di televisi."},
                    {"hanzi": "这首 轻快的 钢琴 乐曲 听着 让人 心情 舒畅", "pinyin": "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng", "indo": "Alunan musik piano yang ceria ini membuat hati terasa rileks."},
                ],
                "part2Sentences": [
                    {"hanzi": "相比 感伤的 悲剧 我更 喜欢 看 轻松 喜剧", "pinyin": "Xiāngbǐ gǎnshāngde bēijù wǒgèng xǐhuan kàn qīngsōng xǐjù", "indo": "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan."},
                    {"hanzi": "京剧 是 中国 最具 代表性 的 戏曲 之一", "pinyin": "Jīngjù shì Zhōngguó zuìjù dàibiǎoxìng de xìqǔ zhīyī", "indo": "Opera Beijing adalah salah satu opera tradisional paling ikonik Tiongkok."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Gembira, Menginspirasi & Suka Menolong",
                "words": [
                    {"hanzi": "欢乐", "pinyin": "huānlè", "indo": "riang gembira"},
                    {"hanzi": "鼓舞", "pinyin": "gǔwǔ", "indo": "menyemangati / menginspirasi"},
                    {"hanzi": "乐于", "pinyin": "lèyú", "indo": "senang hati / bersedia"},
                ],
                "part1Sentences": [
                    {"hanzi": "游乐园 里 到处 充满 了 孩子们的 欢乐 笑声", "pinyin": "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng", "indo": "Di taman hiburan terdengar tawa riang anak-anak di mana-mana."},
                    {"hanzi": "教练 的话 极大地 鼓舞 了 队员们 的 士气", "pinyin": "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì", "indo": "Kata-kata pelatih sangat membangkitkan semangat para pemain."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 性格 开朗 平时 总是 乐于 帮助 邻居", "pinyin": "Tā xìnggé kāilǎng píngshí zǒngshì lèyú bāngzhù línjū", "indo": "Dia berkarakter ceria dan selalu senang hati membantu tetangga."},
                    {"hanzi": "大家 一起 聚餐 度过了 一个 欢乐 的 周末", "pinyin": "Dàjiā yìqǐ jùcān dùguòle yígè huānlè de zhōumò", "indo": "Semua makan bersama melewati akhir pekan yang gembira."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Klub, Seluncur Es & Biliar",
                "words": [
                    {"hanzi": "俱乐部", "pinyin": "jùlèbù", "indo": "klub / komunitas"},
                    {"hanzi": "滑冰", "pinyin": "huábīng", "indo": "bermain seluncur es"},
                    {"hanzi": "台球", "pinyin": "táiqiú", "indo": "biliar"},
                ],
                "part1Sentences": [
                    {"hanzi": "我 加入了 公司 的 羽毛球 俱乐部 每周 打球", "pinyin": "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú", "indo": "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu."},
                    {"hanzi": "冬天 我最 喜欢 和 朋友 去 滑冰场 滑冰", "pinyin": "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng", "indo": "Musim dingin saya paling suka bermain seluncur es bersama teman."},
                ],
                "part2Sentences": [
                    {"hanzi": "下班后 我们 偶尔 去 附近 打 一会儿 台球", "pinyin": "Xiàbānhòu wǒmen ǒu'ěr qù fùjìn dǎ yíhuìr táiqiú", "indo": "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini."},
                    {"hanzi": "这个 读书 俱乐部 每月 都会 组织 线下 分享", "pinyin": "Zhège dúshū jùlèbù měiyuè dōuhuì zǔzhī xiànxià fēnxiǎng", "indo": "Klub buku ini setiap bulan mengadakan sesi berbagi tatap muka."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Tiba, Topan & Memburuk",
                "words": [
                    {"hanzi": "抵达", "pinyin": "dǐdá", "indo": "tiba / sampai tujuan"},
                    {"hanzi": "台风", "pinyin": "táifēng", "indo": "angin topan"},
                    {"hanzi": "加剧", "pinyin": "jiājù", "indo": "semakin parah / meningkat"},
                ],
                "part1Sentences": [
                    {"hanzi": "航班 准点 起飞 预计 下午 三点 抵达 北京", "pinyin": "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng", "indo": "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore."},
                    {"hanzi": "台风快 来了 请 大家 关好 门窗 减少 外出", "pinyin": "Táifēngkuài láile qǐng dàjiā guānhǎo ménchuāng jiǎnshǎo wàichū", "indo": "Topan segera datang, tutup pintu jendela dan kurangi keluar rumah."},
                ],
                "part2Sentences": [
                    {"hanzi": "早高峰 加上 下雨 让 市区 拥堵 进一步 加剧", "pinyin": "Zǎogāofēng jiāshàng xiàyǔ ràng shìqū yōngdǔ jìnyíbù jiājù", "indo": "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah."},
                    {"hanzi": "我们 顺利 抵达 酒店 放下 行李 就去 吃饭", "pinyin": "Wǒmen shùnlì dǐdá jiǔdiàn fàngxià xíngli jiùqù chīfàn", "indo": "Kami tiba di hotel dengan lancar, taruh koper lalu pergi makan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Tanpa Terkecuali, Terpaksa & Merasa Kurang",
                "words": [
                    {"hanzi": "一律", "pinyin": "yílǜ", "indo": "semua sama / tanpa kecuali"},
                    {"hanzi": "只得", "pinyin": "zhǐdé", "indo": "terpaksa / hanya bisa"},
                    {"hanzi": "嫌", "pinyin": "xián", "indo": "merasa kurang / keberatan"},
                ],
                "part1Sentences": [
                    {"hanzi": "店庆 期间 全场 图书 一律 八折 优惠", "pinyin": "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì", "indo": "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen."},
                    {"hanzi": "外面 突然 下 大雨 我们 只得 改乘 地铁", "pinyin": "Wàimiàn tūrán xià dàyǔ wǒmen zhǐdé gǎichéng dìtiě", "indo": "Di luar tiba-tiba hujan deras, kami terpaksa beralih naik MRT."},
                ],
                "part2Sentences": [
                    {"hanzi": "他嫌 这双 鞋子 颜色 太 亮 换了 黑色的", "pinyin": "Tāxián zhèshuāng xiézi yánsè tài liàng huànle hēisède", "indo": "Dia merasa warna sepatu ini terlalu mencolok lalu menukar yang hitam."},
                    {"hanzi": "进入 实验室 的 人员 一律 要 佩戴 防护镜", "pinyin": "Jìnrù shíyànshì de rényuán yílǜ yào pèidài fánghùjìng", "indo": "Semua orang yang masuk laboratorium wajib mengenakan kacamata pelindung."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Debu & Bayangan",
                "words": [
                    {"hanzi": "灰尘", "pinyin": "huīchén", "indo": "debu"},
                    {"hanzi": "影子", "pinyin": "yǐngzi", "indo": "bayangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "书架 很久 没 擦 上面 落了 一层 灰尘", "pinyin": "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén", "indo": "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu."},
                    {"hanzi": "傍晚 夕阳 把 我们的 影子 拉得 很 长", "pinyin": "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng", "indo": "Matahari senja membuat bayangan kami memanjang jauh."},
                ],
                "part2Sentences": [
                    {"hanzi": "大扫除 时 记得 把 窗台 上的 灰尘 擦干净", "pinyin": "Dàsǎochú shí jìde bǎ chuāngtái shàngde huīchén cāgānjìng", "indo": "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela."},
                    {"hanzi": "路灯 下 地上 映出 大树 摇晃 的 影子", "pinyin": "Lùdēng xià dìshàng yìngchū dàshù yáohuàng de yǐngzi", "indo": "Di bawah lampu jalan, bayangan pohon besar yang bergoyang tampak di tanah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 260,
        "hskLevel": 6,
        "title": "Sejarah Peradaban, Arkeologi, Dinasti & Warisan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Peradaban, Artefak & Situs Bersejarah",
                "words": [
                    {"hanzi": "文明", "pinyin": "wénmíng", "indo": "peradaban / beradab"},
                    {"hanzi": "文物", "pinyin": "wénwù", "indo": "benda cagar budaya / artefak"},
                    {"hanzi": "古迹", "pinyin": "gǔjì", "indo": "situs bersejarah"},
                ],
                "part1Sentences": [
                    {"hanzi": "外出 旅游 时 我们 要 做到 文明 游览", "pinyin": "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn", "indo": "Saat berwisata, kita harus menjaga sikap berwisata yang beradab."},
                    {"hanzi": "博物馆 里 珍藏 着 许多 精美的 古代 文物", "pinyin": "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù", "indo": "Di museum tersimpan banyak artefak kuno yang sangat indah."},
                ],
                "part2Sentences": [
                    {"hanzi": "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹", "pinyin": "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì", "indo": "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota."},
                    {"hanzi": "参观 展览 时 请 勿 触摸 珍贵 文物", "pinyin": "Cānguān zhǎnlǎn shí qǐng wù chùmō zhēnguì wénwù", "indo": "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Dinasti, Orang Zaman Dulu & Arkeologi",
                "words": [
                    {"hanzi": "朝代", "pinyin": "cháodài", "indo": "dinasti"},
                    {"hanzi": "古人", "pinyin": "gǔrén", "indo": "orang zaman kuno"},
                    {"hanzi": "考古", "pinyin": "kǎogǔ", "indo": "arkeologi"},
                ],
                "part1Sentences": [
                    {"hanzi": "唐朝是 中国 历史 上 文化 繁荣 的 朝代", "pinyin": "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài", "indo": "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok."},
                    {"hanzi": "古人 留下了 许多 充满 智慧 的 成语 故事", "pinyin": "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi", "indo": "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan."},
                ],
                "part2Sentences": [
                    {"hanzi": "考古 队员 在 山谷 里 发现了 一座 古墓", "pinyin": "Kǎogǔ duìyuán zài shāngǔ lǐ fāxiànle yízuò gǔmù", "indo": "Tim arkeologi menemukan sebuah makam kuno di lembah."},
                    {"hanzi": "他对 中国 各个 朝代 的 历史 了如指掌", "pinyin": "Tāduì Zhōngguó gègè cháodài de lìshǐ liǎorúzhǐzhǎng", "indo": "Dia sangat hafal sejarah setiap dinasti di Tiongkok."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Reruntuhan, Jejak & Asal Muasal",
                "words": [
                    {"hanzi": "遗址", "pinyin": "yízhǐ", "indo": "situs reruntuhan kuno"},
                    {"hanzi": "痕迹", "pinyin": "hénjì", "indo": "jejak / bekas"},
                    {"hanzi": "由来", "pinyin": "yóulái", "indo": "asal mula / sejarah"},
                ],
                "part1Sentences": [
                    {"hanzi": "这处 古城 遗址 见证 了 千年前 的 繁华", "pinyin": "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá", "indo": "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu."},
                    {"hanzi": "雪地 上 留着 一串 小动物 走过 的 痕迹", "pinyin": "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì", "indo": "Di atas salju tertinggal jejak langkah hewan kecil."},
                ],
                "part2Sentences": [
                    {"hanzi": "你 知道 端午节 吃 粽子 的 由来 吗", "pinyin": "Nǐ zhīdào Duānwǔjié chī zòngzi de yóulái ma", "indo": "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?"},
                    {"hanzi": "老师 给 我们 讲了 这个 地名 的 由来", "pinyin": "Lǎoshī gěi wǒmen jiǎngle zhège dìmíng de yóulái", "indo": "Guru menceritakan asal mula nama tempat ini kepada kami."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Panjang Pendek, Panjang Umur & Sangat Lama",
                "words": [
                    {"hanzi": "长短", "pinyin": "chángduǎn", "indo": "panjang pendeknya"},
                    {"hanzi": "长寿", "pinyin": "chángshòu", "indo": "panjang umur"},
                    {"hanzi": "漫长", "pinyin": "màncháng", "indo": "sangat panjang / lama"},
                ],
                "part1Sentences": [
                    {"hanzi": "这条 裤子 的 长短 刚好 不需要 修改", "pinyin": "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi", "indo": "Panjang celana ini pas sekali, tidak perlu dipotong."},
                    {"hanzi": "保持 乐观 心态 和 规律 饮食 有助于 长寿", "pinyin": "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu", "indo": "Menjaga pikiran optimis dan makan teratur membantu panjang umur."},
                ],
                "part2Sentences": [
                    {"hanzi": "经过 漫长 的 冬天 春天 终于 来了", "pinyin": "Jīngguò màncháng de dōngtiān chūntiān zhōngyú láile", "indo": "Setelah musim dingin yang panjang, musim semi akhirnya tiba."},
                    {"hanzi": "生日 吃 一碗 长寿面 是 传统 习俗", "pinyin": "Shēngrì chī yìwǎn chángshòumiàn shì chuántǒng xísú", "indo": "Makan semangkuk mi panjang umur saat ulang tahun adalah tradisi."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Selama Bertahun-tahun, Menggantikan & Keahlian",
                "words": [
                    {"hanzi": "历年", "pinyin": "lìnián", "indo": "tahun-tahun sebelumnya"},
                    {"hanzi": "取代", "pinyin": "qǔdài", "indo": "menggantikan"},
                    {"hanzi": "特长", "pinyin": "tècháng", "indo": "bakat / keahlian khusus"},
                ],
                "part1Sentences": [
                    {"hanzi": "考前 多做 历年 真题 能 熟悉 考试 题型", "pinyin": "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng", "indo": "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal."},
                    {"hanzi": "移动 支付 已经 逐渐 取代 了 现金 付款", "pinyin": "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn", "indo": "Pembayaran digital perlahan sudah menggantikan pembayaran tunai."},
                ],
                "part2Sentences": [
                    {"hanzi": "每个 孩子 都有 自己 独特的 兴趣 和 特长", "pinyin": "Měigè háizi dōuyǒu zìjǐ dútède xìngqù hé tècháng", "indo": "Setiap anak memiliki minat dan keahlian uniknya masing-masing."},
                    {"hanzi": "电子书 很 方便 但 无法 完全 取代 纸质书", "pinyin": "Diànzǐshū hěn fāngbiàn dàn wúfǎ wánquán qǔdài zhǐzhìshū", "indo": "Buku elektronik praktis, tapi tidak bisa sepenuhnya menggantikan buku cetak."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Mewarisi Genetik, Penerangan & Pusat",
                "words": [
                    {"hanzi": "遗传", "pinyin": "yíchuán", "indo": "warisan genetik / menurun"},
                    {"hanzi": "照明", "pinyin": "zhàomíng", "indo": "penerangan / lampu"},
                    {"hanzi": "中央", "pinyin": "zhōngyāng", "indo": "tengah / pusat"},
                ],
                "part1Sentences": [
                    {"hanzi": "女儿 卷卷的 头发 是 遗传 了 妈妈", "pinyin": "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma", "indo": "Rambut keriting putrinya adalah warisan genetik dari ibunya."},
                    {"hanzi": "走廊 新 换了 感应 照明灯 晚上 很 亮", "pinyin": "Zǒuláng xīn huànle gǎnyìng zhàomíngdēng wǎnshang hěn liàng", "indo": "Koridor baru diganti lampu penerangan sensor sehingga malam hari sangat terang."},
                ],
                "part2Sentences": [
                    {"hanzi": "广场 中央 建有 一座 漂亮的 音乐 喷泉", "pinyin": "Guǎngchǎng zhōngyāng jiànyǒu yízuò piàoliangde yīnyuè pēnquán", "indo": "Di tengah alun-alun terdapat air mancur musik yang indah."},
                    {"hanzi": "露营 时 记得 带上 强光 手电筒 用于 照明", "pinyin": "Lùyíng shí jìde dàishàng qiángguāng shǒudiàntǒng yòngyú zhàomíng", "indo": "Saat berkemah ingat bawa senter terang untuk penerangan."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Rasa Lapar & Beristirahat",
                "words": [
                    {"hanzi": "饥饿", "pinyin": "jī'è", "indo": "rasa lapar"},
                    {"hanzi": "歇", "pinyin": "xiē", "indo": "beristirahat sejenak"},
                ],
                "part1Sentences": [
                    {"hanzi": "爬了 半天 山 大家 又累 又 感到 饥饿", "pinyin": "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è", "indo": "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar."},
                    {"hanzi": "走了 这么远 我们 找把 长椅 歇 一会儿 吧", "pinyin": "Zǒule zhèmeyuǎn wǒmen zhǎobǎ chángyǐ xiē yíhuìr ba", "indo": "Sudah jalan sejauh ini, ayo cari bangku panjang istirahat sebentar."},
                ],
                "part2Sentences": [
                    {"hanzi": "别 等到 极度 饥饿 时才 想起 吃 午饭", "pinyin": "Bié děngdào jídù jī'è shícái xiǎngqǐ chī wǔfàn", "indo": "Jangan menunggu sangat lapar baru ingat makan siang."},
                    {"hanzi": "累了 就 停下来 歇 一歇 喝口 温水", "pinyin": "Lèile jiù tíngxiàlái xiē yìxiē hēkǒu wēnshuǐ", "indo": "Kalau lelah berhenti istirahat sejenak dan minum air hangat."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH6:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 256-260 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
