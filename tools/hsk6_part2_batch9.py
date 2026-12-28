#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 9 (Bab 271-275, Grand Finale)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH9 = [
    {
        "unitNumber": 271,
        "hskLevel": 6,
        "title": "Penilaian Kritis, Analisis Mendalam & Objektivitas",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Poin Kunci, Faktor Utama & Menimbang",
                "words": [
                    {"hanzi": "要点", "pinyin": "yàodiǎn", "indo": "poin utama"},
                    {"hanzi": "要素", "pinyin": "yàosù", "indo": "unsur penting / faktor"},
                    {"hanzi": "衡量", "pinyin": "héngliáng", "indo": "menimbang / mengukur"},
                ],
                "part1Sentences": [
                    {"hanzi": "会议 结束前 经理 总结 了 三条 核心 要点", "pinyin": "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn", "indo": "Sebelum rapat usai, manajer merangkum tiga poin utama."},
                    {"hanzi": "健康与 快乐 是 衡量 幸福 的 重要 标准", "pinyin": "Jiànkāngyǔ kuàilè shì héngliáng xìngfú de zhòngyào biāozhǔn", "indo": "Kesehatan dan kebahagiaan adalah tolok ukur penting kebahagiaan."},
                ],
                "part2Sentences": [
                    {"hanzi": "沟通与 信任 是 团队 成功 的 关键 要素", "pinyin": "Gōutōngyǔ xìnrèn shì tuánduì chénggōng de guānjiàn yàosù", "indo": "Komunikasi dan kepercayaan adalah unsur kunci keberhasilan tim."},
                    {"hanzi": "复习 时 先 记住 每章 的 知识 要点", "pinyin": "Fùxí shí xiān jìzhù měizhāng de zhīshi yàodiǎn", "indo": "Saat mengulang pelajaran, ingat dulu poin utama setiap bab."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Mendengarkan, Menyerap & Memungut Biaya",
                "words": [
                    {"hanzi": "听取", "pinyin": "tīngqǔ", "indo": "mendengarkan masukan"},
                    {"hanzi": "吸取", "pinyin": "xīqǔ", "indo": "menyerap pelajaran"},
                    {"hanzi": "收取", "pinyin": "shōuqǔ", "indo": "memungut / mengenakan biaya"},
                ],
                "part1Sentences": [
                    {"hanzi": "做决定 前 我们 要 虚心 听取 大家 建议", "pinyin": "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì", "indo": "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang."},
                    {"hanzi": "这家 公园 免费 开放 不 收取 任何 门票费", "pinyin": "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi", "indo": "Taman ini dibuka gratis tanpa memungut biaya tiket masuk."},
                ],
                "part2Sentences": [
                    {"hanzi": "从失败 中 吸取 经验 下次 一定 做得 更好", "pinyin": "Cóngshībài zhōng xīqǔ jīngyàn xiàcì yídìng zuòde gènghǎo", "indo": "Serap pengalaman dari kegagalan agar lain kali lebih baik."},
                    {"hanzi": "快递 柜 超过 二十四 小时 会 收取 存放费", "pinyin": "Kuàidì guì chāoguò èrshísì xiǎoshí huì shōuqǔ cúnfàngfèi", "indo": "Loker paket mengenakan biaya simpan jika lewat dua puluh empat jam."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Peduli, Perhatian Hangat & Ramah Tamu",
                "words": [
                    {"hanzi": "关爱", "pinyin": "guān'ài", "indo": "menyayangi / peduli"},
                    {"hanzi": "关怀", "pinyin": "guānhuái", "indo": "perhatian hangat"},
                    {"hanzi": "好客", "pinyin": "hàokè", "indo": "ramah menyambut tamu"},
                ],
                "part1Sentences": [
                    {"hanzi": "社区 志愿者 经常 去 关爱 独居 的 老人", "pinyin": "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén", "indo": "Relawan komunitas sering mengunjungi dan peduli pada lansia."},
                    {"hanzi": "这里的 居民 非常 热情 好客 让人 很 温暖", "pinyin": "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn", "indo": "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat."},
                ],
                "part2Sentences": [
                    {"hanzi": "生病 时 朋友们的 关怀 让我 很快 好了 起来", "pinyin": "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái", "indo": "Saat sakit, perhatian teman-teman membuat saya cepat pulih."},
                    {"hanzi": "关爱 家人 就从 每天 一句 温暖 问候 开始", "pinyin": "Guān'ài jiārén jiùcóng měitiān yíjù wēnnuǎn wènhòu kāishǐ", "indo": "Menyayangi keluarga dimulai dari sapaan hangat setiap hari."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Prioritas, Keterkaitan & Hingga Tanggal",
                "words": [
                    {"hanzi": "优先", "pinyin": "yōuxiān", "indo": "prioritas / diutamakan"},
                    {"hanzi": "关联", "pinyin": "guānlián", "indo": "berkaitan / terhubung"},
                    {"hanzi": "截至", "pinyin": "jiézhì", "indo": "hingga (waktu tertentu)"},
                ],
                "part1Sentences": [
                    {"hanzi": "公交车 上请 优先 给 老人 和 孕妇 让座", "pinyin": "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò", "indo": "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil."},
                    {"hanzi": "截至 今天 中午 已有 两千人 报名 参加 活动", "pinyin": "Jiézhì jīntiān zhōngwǔ yǐyǒu liǎngqiānrén bàomíng cānjiā huódòng", "indo": "Hingga siang ini sudah ada dua ribu orang mendaftar acara."},
                ],
                "part2Sentences": [
                    {"hanzi": "良好 睡眠 和 第二天 的 效率 密切 关联", "pinyin": "Liánghǎo shuìmián hé dì'èrtiān de xiàolǜ mìqiè guānlián", "indo": "Tidur yang baik berkaitan erat dengan efisiensi keesokan harinya."},
                    {"hanzi": "办理 登机 时 会员 可以 享受 优先 登机", "pinyin": "Bànlǐ dēngjī shí huìyuán kěyǐ xiǎngshòu yōuxiān dēngjī", "indo": "Saat naik pesawat, anggota dapat menikmati prioritas naik lebih dulu."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Pesimis, Memperberat & Meraih",
                "words": [
                    {"hanzi": "悲观", "pinyin": "bēiguān", "indo": "pesimis"},
                    {"hanzi": "加重", "pinyin": "jiāzhòng", "indo": "memperberat / makin parah"},
                    {"hanzi": "夺取", "pinyin": "duóqǔ", "indo": "meraih / merebut"},
                ],
                "part1Sentences": [
                    {"hanzi": "遇到 困难 别太 悲观 办法 总比 困难 多", "pinyin": "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō", "indo": "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar."},
                    {"hanzi": "感冒 了要 多 休息 熬夜 会 加重 病情", "pinyin": "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng", "indo": "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit."},
                ],
                "part2Sentences": [
                    {"hanzi": "球队 团结 拼搏 最终 夺取 了 本赛季 冠军", "pinyin": "Qiúduì tuánjié pīnbó zuìzhōng duóqǔ le běnsàijì guànjūn", "indo": "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini."},
                    {"hanzi": "保持 乐观 心态 不要 为 小事 感到 悲观", "pinyin": "Bǎochí lèguān xīntài búyào wèi xiǎoshì gǎndào bēiguān", "indo": "Jaga sikap optimis, jangan merasa pesimis karena hal kecil."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Kepopuleran, Runcing & Mendukung",
                "words": [
                    {"hanzi": "热度", "pinyin": "rèdù", "indo": "tingkat kepopuleran / panas"},
                    {"hanzi": "尖", "pinyin": "jiān", "indo": "runcing / tajam"},
                    {"hanzi": "支", "pinyin": "zhī", "indo": "menopang / mendukung"},
                ],
                "part1Sentences": [
                    {"hanzi": "这部 优质 纪录片 上映 后 热度 一直 很高", "pinyin": "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo", "indo": "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang."},
                    {"hanzi": "这支 铅笔 的 笔 尖 断了 需要 削一下", "pinyin": "Zhèzhī qiānbǐ de bǐ jiān duànle xūyào xiāoyíxià", "indo": "Ujung runcing pensil ini patah, perlu diraut sebentar."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 我们在 公园 草坪 上支 起了 一顶 帐篷", "pinyin": "Zhōumò wǒmenzài gōngyuán cǎopíng shàngzhī qǐle yìdǐng zhàngpeng", "indo": "Akhir pekan kami mendirikan sebuah tenda di rumput taman."},
                    {"hanzi": "大家对 绿色 出行 的 讨论 热度 持续 升温", "pinyin": "Dàjiāduì lǜsè chūxíng de tǎolùn rèdù chíxù shēngwēn", "indo": "Antusiasme diskusi tentang transportasi hijau terus meningkat."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bunga Krisan & Seruan Wah",
                "words": [
                    {"hanzi": "菊花", "pinyin": "júhuā", "indo": "bunga krisan"},
                    {"hanzi": "哇", "pinyin": "wā", "indo": "wah / wow"},
                ],
                "part1Sentences": [
                    {"hanzi": "秋天 公园 里 举办 了 盛大的 菊花 展览", "pinyin": "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn", "indo": "Di musim gugur taman mengadakan pameran bunga krisan yang meriah."},
                    {"hanzi": "哇今晚 的 星空 真是 太 璀璨 迷人 了", "pinyin": "Wājīnwǎn de xīngkōng zhēnshì tài cuǐcàn mírén le", "indo": "Wah, langit berbintang malam ini sungguh sangat indah berkilauan!"},
                ],
                "part2Sentences": [
                    {"hanzi": "下午 办公 累了 泡 一杯 菊花茶 非常 舒服", "pinyin": "Xiàwǔ bàngōng lèile pào yìbēi júhuāchá fēicháng shūfu", "indo": "Sore hari lelah bekerja, menyeduh secangkir teh krisan sangat nyaman."},
                    {"hanzi": "哇 这家 面包店 的 芝士 蛋糕 太香 了", "pinyin": "Wā zhèjiā miànbāodiàn de zhīshì dàngāo tàixiāng le", "indo": "Wow, kue keju di toko roti ini harum sekali!"},
                ],
            },
        ],
    },
    {
        "unitNumber": 272,
        "hskLevel": 6,
        "title": "Tindakan Strategis, Implementasi & Pengendalian",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Memulai, Membuka & Merintis",
                "words": [
                    {"hanzi": "启动", "pinyin": "qǐdòng", "indo": "memulai / meluncurkan"},
                    {"hanzi": "开启", "pinyin": "kāiqǐ", "indo": "membuka babak baru"},
                    {"hanzi": "开创", "pinyin": "kāichuàng", "indo": "merintis / mempelopori"},
                ],
                "part1Sentences": [
                    {"hanzi": "新 地铁 线路 建设 项目 下月 正式 启动", "pinyin": "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng", "indo": "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan."},
                    {"hanzi": "大学 毕业 后她 开启了 全新 的 职场 旅程", "pinyin": "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng", "indo": "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya."},
                ],
                "part2Sentences": [
                    {"hanzi": "这群 年轻人 凭着 热爱 开创 了 自己的 品牌", "pinyin": "Zhèqún niánqīngrén píngzhe rè'ài kāichuàng le zìjǐde pǐnpái", "indo": "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka."},
                    {"hanzi": "冬天 开车 前让 汽车 稍微 启动 预热 一下", "pinyin": "Dōngtiān kāichē qiánràng qìchē shāowēi qǐdòng yùrè yíxià", "indo": "Saat musim dingin, nyalakan mesin mobil sebentar sebelum jalan."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Mempersiapkan, Menerapkan & Memenuhi",
                "words": [
                    {"hanzi": "筹备", "pinyin": "chóubèi", "indo": "mempersiapkan acara"},
                    {"hanzi": "推行", "pinyin": "tuīxíng", "indo": "menerapkan kebijakan"},
                    {"hanzi": "履行", "pinyin": "lǚxíng", "indo": "menunaikan / memenuhi"},
                ],
                "part1Sentences": [
                    {"hanzi": "为了 这次 婚礼 他们 提前 半年 开始 筹备", "pinyin": "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi", "indo": "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu."},
                    {"hanzi": "小区 推行 垃圾 分类 后 环境 整洁 多了", "pinyin": "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle", "indo": "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih."},
                ],
                "part2Sentences": [
                    {"hanzi": "双方 认真 履行 合同 条款 合作 非常 愉快", "pinyin": "Shuāngfāng rènzhēn lǚxíng hétong tiáokuǎn hézuò fēicháng yúkuài", "indo": "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar."},
                    {"hanzi": "校庆 活动 正在 紧张 有序 地 筹备 中", "pinyin": "Xiàoqìng huódòng zhèngzài jǐnzhāng yǒuxù de chóubèi zhōng", "indo": "Acara ulang tahun sekolah sedang dipersiapkan dengan rapi."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Memesan Khusus, Mendarat & Tertinggal",
                "words": [
                    {"hanzi": "定制", "pinyin": "dìngzhì", "indo": "pesan khusus (custom)"},
                    {"hanzi": "落地", "pinyin": "luòdì", "indo": "mendarat / terealisasi"},
                    {"hanzi": "落后", "pinyin": "luòhòu", "indo": "tertinggal / kalah langkah"},
                ],
                "part1Sentences": [
                    {"hanzi": "我给 妈妈 定制 了 一个 专属 生日 蛋糕", "pinyin": "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo", "indo": "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu."},
                    {"hanzi": "飞机 平安 落地 后我 立刻 给 家人 报平安", "pinyin": "Fēijī píng'ān luòdì hòuwǒ lìkè gěi jiārén bàopíng'ān", "indo": "Setelah pesawat mendarat selamat, saya langsung mengabari keluarga."},
                ],
                "part2Sentences": [
                    {"hanzi": "时代 变化 很快 只有 不断 学习才 不会 落后", "pinyin": "Shídài biànhuà hěnkuài zhǐyǒu búduàn xuéxícái búhuì luòhòu", "indo": "Zaman berubah cepat, hanya dengan terus belajar kita tidak tertinggal."},
                    {"hanzi": "好的 想法 只有 真正 落地 才能 产生 价值", "pinyin": "Hǎode xiǎngfǎ zhǐyǒu zhēnzhèng luòdì cáinéng chǎnshēng jiàzhí", "indo": "Ide bagus baru menghasilkan nilai jika benar-benar terealisasi."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menyentuh Hati, Merdu & Pencerahan",
                "words": [
                    {"hanzi": "打动", "pinyin": "dǎdòng", "indo": "menyentuh hati"},
                    {"hanzi": "动听", "pinyin": "dòngtīng", "indo": "merdu didengar"},
                    {"hanzi": "启示", "pinyin": "qǐshì", "indo": "inspirasi / pencerahan"},
                ],
                "part1Sentences": [
                    {"hanzi": "他真诚 的 演讲 深深 打动 了 在场 观众", "pinyin": "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng", "indo": "Pidatonya yang tulus menyentuh hati semua penonton yang hadir."},
                    {"hanzi": "清晨 树林里 传出 小鸟 清脆 动听 的 歌声", "pinyin": "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng", "indo": "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu."},
                ],
                "part2Sentences": [
                    {"hanzi": "这本 名人 传记 给了我 很大 的 人生 启示", "pinyin": "Zhèběn míngrén zhuànjì gěilewǒ hěndà de rénshēng qǐshì", "indo": "Biografi tokoh ini memberi saya pencerahan hidup yang besar."},
                    {"hanzi": "她 唱的 这首 民谣 旋律 优美 格外 动听", "pinyin": "Tā chàngde zhèshǒu mínyáo xuánlǜ yōuměi géwài dòngtīng", "indo": "Lagu folk yang dia nyanyikan melodinya indah dan sangat merdu."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menggerakkan, Meluncurkan & Berkontribusi",
                "words": [
                    {"hanzi": "调动", "pinyin": "diàodòng", "indo": "membangkitkan / memindah tugas"},
                    {"hanzi": "发动", "pinyin": "fādòng", "indo": "menyalakan mesin / menggerakkan"},
                    {"hanzi": "出力", "pinyin": "chūlì", "indo": "turut membantu tenaga"},
                ],
                "part1Sentences": [
                    {"hanzi": "有趣的 课堂 游戏 充分 调动 了 学生 积极性", "pinyin": "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng", "indo": "Permainan kelas yang seru membangkitkan semangat belajar siswa."},
                    {"hanzi": "冬天 早上 汽车 发动 后 声音 很 平稳", "pinyin": "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn", "indo": "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus."},
                ],
                "part2Sentences": [
                    {"hanzi": "保护 家乡 环境 需要 每个 人 一起 出力", "pinyin": "Bǎohù jiāxiāng huánjìng xūyào měigè rén yìqǐ chūlì", "indo": "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang."},
                    {"hanzi": "因为 工作 需要 他被 调动 到 深圳 分公司", "pinyin": "Yīnwèi gōngzuò xūyào tābèi diàodòng dào Shēnzhèn fēngōngsī", "indo": "Karena kebutuhan kerja, dia dipindah tugaskan ke cabang Shenzhen."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Padat Bermakna, Menahan & Mengendalikan",
                "words": [
                    {"hanzi": "充实", "pinyin": "chōngshí", "indo": "padat bermakna / kaya"},
                    {"hanzi": "抑制", "pinyin": "yìzhì", "indo": "menahan / menekan"},
                    {"hanzi": "约束", "pinyin": "yuēshù", "indo": "mengendalikan diri / aturan"},
                ],
                "part1Sentences": [
                    {"hanzi": "看书 运动 做饭 这个 周末 过得 非常 充实", "pinyin": "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí", "indo": "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna."},
                    {"hanzi": "听到 获奖 消息她 难以 抑制 内心 的 喜悦", "pinyin": "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè", "indo": "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira."},
                ],
                "part2Sentences": [
                    {"hanzi": "自觉 约束 自己的 行为 是 成熟 的 表现", "pinyin": "Zìjué yuēshù zìjǐde xíngwéi shì chéngshú de biǎoxiàn", "indo": "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan."},
                    {"hanzi": "多 参加 社会 实践 能让 假期 更 充实", "pinyin": "Duō cānjiā shèhuì shíjiàn néngràng jiàqī gèng chōngshí", "indo": "Banyak ikut kegiatan sosial membuat liburan lebih berisi."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Meluncur & Tertinggal Benda",
                "words": [
                    {"hanzi": "滑行", "pinyin": "huáxíng", "indo": "meluncur di landasan/es"},
                    {"hanzi": "落", "pinyin": "là", "indo": "tertinggal / lupa bawa"},
                ],
                "part1Sentences": [
                    {"hanzi": "飞机 正在 跑道 上 缓缓 滑行 准备 起飞", "pinyin": "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi", "indo": "Pesawat sedang meluncur pelan di landasan bersiap lepas landas."},
                    {"hanzi": "糟糕 我把 手机 充电器 落在 酒店 里 了", "pinyin": "Zāogāo wǒbǎ shǒujī chōngdiànqì làzài jiǔdiàn lǐ le", "indo": "Waduh, saya kelupaan meninggalkan pengisi daya ponsel di hotel."},
                ],
                "part2Sentences": [
                    {"hanzi": "下车 前请 检查 座位 别把 东西 落 下", "pinyin": "Xiàchē qiánqǐng jiǎnchá zuòwèi biébǎ dōngxi là xià", "indo": "Sebelum turun kendaraan periksa kursi agar tidak ada barang tertinggal."},
                    {"hanzi": "他在 雪道 上 轻松 滑行 动作 非常 潇洒", "pinyin": "Tāzài xuědào shàng qīngsōng huáxíng dòngzuò fēicháng xiāosǎ", "indo": "Dia meluncur santai di lintasan salju dengan gerakan sangat luwes."},
                ],
            },
        ],
    },
    {
        "unitNumber": 273,
        "hskLevel": 6,
        "title": "Idiom Chengyu Kehidupan, Keberhasilan & Perjuangan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Peribahasa, Lancar Jaya & Multitalenta",
                "words": [
                    {"hanzi": "成语", "pinyin": "chéngyǔ", "indo": "idiom / peribahasa empat aksara"},
                    {"hanzi": "一帆风顺", "pinyin": "yīfānfēngshùn", "indo": "lancar jaya tanpa hambatan"},
                    {"hanzi": "多才多艺", "pinyin": "duōcáiduōyì", "indo": "serba bisa / multitalenta"},
                ],
                "part1Sentences": [
                    {"hanzi": "积累 常用 成语 能让 中文 表达 更 地道", "pinyin": "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào", "indo": "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami."},
                    {"hanzi": "祝你 在 新 的 工作 岗位 上 一帆风顺", "pinyin": "Zhùnǐ zài xīn de gōngzuò gǎngwèi shàng yīfānfēngshùn", "indo": "Semoga kariermu di posisi kerja baru lancar jaya tanpa hambatan."},
                ],
                "part2Sentences": [
                    {"hanzi": "表妹 会 画画 会 弹琴 真是 多才多艺", "pinyin": "Biǎomèi huì huàhuà huì tánqín zhēnshì duōcáiduōyì", "indo": "Sepupu bisa melukis dan main piano, sungguh multitalenta."},
                    {"hanzi": "人生 不可能 总是 一帆风顺 关键 是 保持 乐观", "pinyin": "Rénshēng bùkěnéng zǒngshì yīfānfēngshùn guānjiàn shì bǎochí lèguān", "indo": "Hidup tak selalu mulus tanpa hambatan, kuncinya tetap optimis."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Beribu-ribu, Setiap Rumah & Sama Persis",
                "words": [
                    {"hanzi": "成千上万", "pinyin": "chéngqiānshàngwàn", "indo": "beribu-ribu / sangat banyak"},
                    {"hanzi": "家家户户", "pinyin": "jiājiāhùhù", "indo": "setiap rumah tangga"},
                    {"hanzi": "一模一样", "pinyin": "yīmúyīyàng", "indo": "sama persis / identik"},
                ],
                "part1Sentences": [
                    {"hanzi": "每年 春天 成千上万 的 游客 来 杭州 赏花", "pinyin": "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā", "indo": "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga."},
                    {"hanzi": "春节前 家家户户 都 忙着 贴 春联 挂 灯笼", "pinyin": "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong", "indo": "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion."},
                ],
                "part2Sentences": [
                    {"hanzi": "这对 双胞胎 姐妹 长得 几乎 一模一样", "pinyin": "Zhèduì shuāngbāotāi jiěmèi zhǎngde jīhū yīmúyīyàng", "indo": "Pasangan saudari kembar ini wajahnya hampir sama persis."},
                    {"hanzi": "我 和 朋友 居然 买了 一模一样 的 运动鞋", "pinyin": "Wǒ hé péngyou jūrán mǎile yīmúyīyàng de yùndòngxié", "indo": "Saya dan teman ternyata membeli sepatu olahraga yang sama persis."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Serangkaian, Sejenis & Sesaat Angin",
                "words": [
                    {"hanzi": "一系列", "pinyin": "yíxìliè", "indo": "serangkaian"},
                    {"hanzi": "同类", "pinyin": "tónglèi", "indo": "sejenis / kategori sama"},
                    {"hanzi": "一阵", "pinyin": "yízhèn", "indo": "sebentar / seberkas"},
                ],
                "part1Sentences": [
                    {"hanzi": "学校 为 新生 安排 了 一系列 迎新 活动", "pinyin": "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng", "indo": "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru."},
                    {"hanzi": "这款 笔记本 电脑 在 同类 产品 中很 轻薄", "pinyin": "Zhèkuǎn bǐjìběn diànnǎo zài tónglèi chǎnpǐn zhōnghěn qīngbáo", "indo": "Laptop ini sangat tipis dan ringan di antara produk sejenis."},
                ],
                "part2Sentences": [
                    {"hanzi": "吹来 一阵 清凉的 晚风 大家 觉得 舒服 多了", "pinyin": "Chuīlái yízhèn qīngliángde wǎnfēng dàjiā juéde shūfu duōle", "indo": "Berhembus seberkas angin malam yang sejuk, semua merasa jauh lebih nyaman."},
                    {"hanzi": "台上 精彩 表演 赢得 台下 一阵 热烈 掌声", "pinyin": "Táishàng jīngcǎi biǎoyǎn yíngdé táixià yízhèn rèliè zhǎngshēng", "indo": "Penampilan memukau di panggung disambut tepuk tangan meriah."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Optimis, Tidak Sampai & Tertipu",
                "words": [
                    {"hanzi": "看好", "pinyin": "kànhǎo", "indo": "optimis / menjagokan"},
                    {"hanzi": "不至于", "pinyin": "búzhìyú", "indo": "tidak sampai / masa sih"},
                    {"hanzi": "上当", "pinyin": "shàngdàng", "indo": "tertipu / kena tipu"},
                ],
                "part1Sentences": [
                    {"hanzi": "许多 专家 非常 看好 新能源 产业 的 未来", "pinyin": "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái", "indo": "Banyak pakar sangat optimis terhadap masa depan industri energi baru."},
                    {"hanzi": "出门 早点 走 就算 堵车 也 不至于 迟到", "pinyin": "Chūmén zǎodiǎn zǒu jiùsuàn dǔchē yě búzhìyú chídào", "indo": "Berangkat lebih awal, kalaupun macet tidak sampai terlambat."},
                ],
                "part2Sentences": [
                    {"hanzi": "网上 遇到 陌生 链接别 乱点 以免 上当 受骗", "pinyin": "Wǎngshàng yùdào mòshēng liànjiēbié luàndiǎn yǐmiǎn shàngdàng shòupiàn", "indo": "Jangan sembarang klik tautan asing di internet agar tidak tertipu."},
                    {"hanzi": "只是 一场 小感冒 休息 两天 就好 不至于 担心", "pinyin": "Zhǐshì yìchǎng xiǎogǎnmào xiūxi liǎngtiān jiùhǎo búzhìyú dānxīn", "indo": "Hanya flu ringan, istirahat dua hari sembuh, tidak perlu sampai cemas."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Panggilan, Rupa & Awal Bulan",
                "words": [
                    {"hanzi": "称呼", "pinyin": "chēnghu", "indo": "sapaan / memanggil"},
                    {"hanzi": "模样", "pinyin": "múyàng", "indo": "penampilan / rupa"},
                    {"hanzi": "上旬", "pinyin": "shàngxún", "indo": "awal bulan (tgl 1-10)"},
                ],
                "part1Sentences": [
                    {"hanzi": "您好 请问 我 应该 怎么 称呼 您 呢", "pinyin": "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne", "indo": "Halo permisi, bagaimana saya sebaiknya menyapa Anda?"},
                    {"hanzi": "十年 没见 老家 已经 变了 全新的 模样", "pinyin": "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng", "indo": "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru."},
                ],
                "part2Sentences": [
                    {"hanzi": "新 学期 预计 在 九月 上旬 正式 开学", "pinyin": "Xīn xuéqī yùjì zài jiǔyuè shàngxún zhèngshì kāixué", "indo": "Semester baru diperkirakan resmi dimulai pada awal bulan September."},
                    {"hanzi": "小猫 睡着时 乖巧的 模样 真是 太 可爱 了", "pinyin": "Xiǎomāo shuìzháoshí guāiqiǎode múyàng zhēnshì tài kě'ài le", "indo": "Rupa anak kucing yang tenang saat tertidur sungguh sangat lucu."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Menata, Menyeduh/Menuju & Kekurangan",
                "words": [
                    {"hanzi": "摆", "pinyin": "bǎi", "indo": "menata / meletakkan"},
                    {"hanzi": "冲", "pinyin": "chōng", "indo": "menyeduh / menuju"},
                    {"hanzi": "短缺", "pinyin": "duǎnquē", "indo": "kekurangan pasokan"},
                ],
                "part1Sentences": [
                    {"hanzi": "客厅 茶几 上 摆 着 一盆 新鲜的 向日葵", "pinyin": "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí", "indo": "Di atas meja tamu diletakkan sepot bunga matahari segar."},
                    {"hanzi": "早上 我 习惯 冲 一杯 黑咖啡 提提神", "pinyin": "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén", "indo": "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar."},
                ],
                "part2Sentences": [
                    {"hanzi": "节约 用水 可以 有效 缓解 水资源 短缺 问题", "pinyin": "Jiéyuē yòngshuǐ kěyǐ yǒuxiào huǎnjiě shuǐzīyuán duǎnquē wèntí", "indo": "Menghemat air efektif membantu mengatasi kekurangan sumber air."},
                    {"hanzi": "快 开饭 了请 帮我 把 碗筷 摆 好", "pinyin": "Kuài kāifàn leqǐng bāngwǒ bǎ wǎnkuài bǎi hǎo", "indo": "Sebentar lagi makan, tolong bantu tata mangkuk dan sumpit."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Anak di Bawah Umur & Karbon Dioksida",
                "words": [
                    {"hanzi": "未成年人", "pinyin": "wèichéngniánrén", "indo": "anak di bawah umur"},
                    {"hanzi": "二氧化碳", "pinyin": "èryǎnghuàtàn", "indo": "karbon dioksida"},
                ],
                "part1Sentences": [
                    {"hanzi": "社会 各界 都 应该 共同 保护 未成年人 成长", "pinyin": "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng", "indo": "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak."},
                    {"hanzi": "绿色 植物 可以 吸收 空气 中的 二氧化碳", "pinyin": "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn", "indo": "Tanaman hijau dapat menyerap karbon dioksida di udara."},
                ],
                "part2Sentences": [
                    {"hanzi": "绿色 出行 能 减少 汽车 排放 的 二氧化碳", "pinyin": "Lǜsè chūxíng néng jiǎnshǎo qìchē páifàng de èryǎnghuàtàn", "indo": "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil."},
                    {"hanzi": "家长 要 引导 未成年人 合理 控制 上网 时间", "pinyin": "Jiāzhǎng yào yǐndǎo wèichéngniánrén hélǐ kòngzhì shàngwǎng shíjiān", "indo": "Orang tua perlu membimbing anak di bawah umur mengatur waktu internet."},
                ],
            },
        ],
    },
    {
        "unitNumber": 274,
        "hskLevel": 6,
        "title": "Idiom Chengyu Fenomena, Kejutan & Wawasan Umum",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Sangat Krusial, Diketahui Umum & Segala Aspek",
                "words": [
                    {"hanzi": "至关重要", "pinyin": "zhìguānzhòngyào", "indo": "sangat krusial / amat penting"},
                    {"hanzi": "众所周知", "pinyin": "zhòngsuǒzhōuzhī", "indo": "sebagaimana diketahui umum"},
                    {"hanzi": "方方面面", "pinyin": "fāngfāngmiànmiàn", "indo": "segala aspek / berbagai sisi"},
                ],
                "part1Sentences": [
                    {"hanzi": "团队 配合 对 比赛 获胜 至关重要", "pinyin": "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào", "indo": "Kekompakan tim sangat krusial bagi kemenangan pertandingan."},
                    {"hanzi": "众所周知 坚持 运动 对 身体 益处 多多", "pinyin": "Zhòngsuǒzhōuzhī jiānchí yùndòng duì shēntǐ yìchù duōduō", "indo": "Sebagaimana diketahui umum, rutin olahraga banyak manfaatnya bagi tubuh."},
                ],
                "part2Sentences": [
                    {"hanzi": "智能手机 已经 深入 我们 生活 的 方方面面", "pinyin": "Zhìnéngshǒujī yǐjīng shēnrù wǒmen shēnghuó de fāngfāngmiànmiàn", "indo": "Ponsel pintar sudah merasuk ke segala aspek kehidupan kita."},
                    {"hanzi": "良好的 第一印象 在 面试 中 至关重要", "pinyin": "Liánghǎode dìyīyìnxiàng zài miànshì zhōng zhìguānzhòngyào", "indo": "Kesan pertama yang baik sangat krusial dalam wawancara."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Kaget Bukan Main, Lautan Manusia & Gumam Sendiri",
                "words": [
                    {"hanzi": "大吃一惊", "pinyin": "dàchīyījīng", "indo": "sangat terkejut"},
                    {"hanzi": "人山人海", "pinyin": "rénshānrénhǎi", "indo": "lautan manusia / ramai sekali"},
                    {"hanzi": "自言自语", "pinyin": "zìyánzìyǔ", "indo": "berbicara sendiri"},
                ],
                "part1Sentences": [
                    {"hanzi": "看到 老朋友 突然 出现 我 真是 大吃一惊", "pinyin": "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng", "indo": "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut."},
                    {"hanzi": "国庆 假期 热门 景区 简直 是 人山人海", "pinyin": "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi", "indo": "Saat libur nasional, tempat wisata populer benar-benar lautan manusia."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 看着 菜单 一边 思考 一边 自言自语", "pinyin": "Tā kànzhe càidān yìbiān sīkǎo yìbiān zìyánzìyǔ", "indo": "Dia melihat menu sambil berpikir dan bergumam sendiri."},
                    {"hanzi": "夜市 开张 那天 街上 挤得 人山人海 非常 热闹", "pinyin": "Yèshì kāizhāng nàtiān jiēshàng jǐde rénshānrénhǎi fēicháng rènao", "indo": "Hari pembukaan pasar malam, jalanan padat lautan manusia sangat ramai."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Mengetahui, Meninjau Kembali & Pemahaman",
                "words": [
                    {"hanzi": "得知", "pinyin": "dézhī", "indo": "mendengar kabar / mengetahui"},
                    {"hanzi": "回顾", "pinyin": "huígù", "indo": "mengenang / meninjau kembali"},
                    {"hanzi": "认知", "pinyin": "rènzhī", "indo": "pemahaman / kognisi"},
                ],
                "part1Sentences": [
                    {"hanzi": "得知 好友 结婚的 好消息 我 立刻 送上 祝福", "pinyin": "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú", "indo": "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat."},
                    {"hanzi": "年底 回顾 这一年 我 收获 了 很多 成长", "pinyin": "Niándǐ huígù zhèyìnián wǒ shōuhuò le hěnduō chéngzhǎng", "indo": "Di akhir tahun meninjau kembali setahun ini, saya meraih banyak pertumbuhan."},
                ],
                "part2Sentences": [
                    {"hanzi": "多出去 旅游 可以 刷新 我们对 世界 的 认知", "pinyin": "Duōchūqù lǚyóu kěyǐ shuāxīn wǒmenduì shìjiè de rènzhī", "indo": "Banyak bepergian wisata dapat memperluas pemahaman kita tentang dunia."},
                    {"hanzi": "翻看 老照片 一起 回顾 童年 的 快乐 时光", "pinyin": "Fānkàn lǎozhàopiàn yìqǐ huígù tóngnián de kuàilè shíguāng", "indo": "Melihat album foto lama bersama-sama mengenang masa kecil yang bahagia."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menghargai, Menebus & Adapun",
                "words": [
                    {"hanzi": "看重", "pinyin": "kànzhòng", "indo": "sangat menghargai / mementingkan"},
                    {"hanzi": "弥补", "pinyin": "míbǔ", "indo": "menebus / menutupi kekurangan"},
                    {"hanzi": "至于", "pinyin": "zhìyú", "indo": "adapun / mengenai"},
                ],
                "part1Sentences": [
                    {"hanzi": "公司 招聘时 非常 看重 候选人 的 团队 精神", "pinyin": "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén", "indo": "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat."},
                    {"hanzi": "他用 加倍 努力 弥补 了 之前 的 失误", "pinyin": "Tāyòng jiābèi nǔlì míbǔ le zhīqián de shīwù", "indo": "Dia menebus kesalahan sebelumnya dengan usaha berlipat ganda."},
                ],
                "part2Sentences": [
                    {"hanzi": "我 喜欢 爬山 至于 游泳 我还 不太 擅长", "pinyin": "Wǒ xǐhuan páshān zhìyú yóuyǒng wǒhái bútài shàncháng", "indo": "Saya suka mendaki gunung, adapun berenang saya masih belum mahir."},
                    {"hanzi": "相比 价格 我买 东西 更 看重 实用 品质", "pinyin": "Xiāngbǐ jiàgé wǒmǎi dōngxi gèng kànzhòng shíyòng pǐnzhì", "indo": "Dibanding harga, saat belanja saya lebih mementingkan kualitas praktis."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Makmur, Generasi Penerus & Orang Banyak",
                "words": [
                    {"hanzi": "富裕", "pinyin": "fùyù", "indo": "makmur / sejahtera"},
                    {"hanzi": "后人", "pinyin": "hòurén", "indo": "generasi penerus"},
                    {"hanzi": "众人", "pinyin": "zhòngrén", "indo": "orang banyak / semua orang"},
                ],
                "part1Sentences": [
                    {"hanzi": "经过 多年 发展 这个 小村庄 变得 越来越 富裕", "pinyin": "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù", "indo": "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur."},
                    {"hanzi": "保护 好 绿水青山 是 留给 后人 最美的 礼物", "pinyin": "Bǎohù hǎo lǜshuǐqīngshān shì liúgěi hòurén zuìměide lǐwù", "indo": "Menjaga alam hijau adalah hadiah terindah bagi generasi penerus."},
                ],
                "part2Sentences": [
                    {"hanzi": "魔术师 精彩的 表演 赢得了 众人 的 阵阵 掌声", "pinyin": "Móshùshī jīngcǎide biǎoyǎn yíngdéle zhòngrén de zhènzhèn zhǎngshēng", "indo": "Aksi pesulap yang memukau disambut tepuk tangan meriah semua orang."},
                    {"hanzi": "俗话说 众人 拾柴 火焰高 团结 力量 大", "pinyin": "Súhuàshuō zhòngrén shíchái huǒyàngāo tuánjié lìliàng dà", "indo": "Pepatah berkata, bersatu kita teguh, tenaga bersama sangat besar."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Melihat, Berdiri & Merekam Video",
                "words": [
                    {"hanzi": "瞧", "pinyin": "qiáo", "indo": "lihatlah / menengok"},
                    {"hanzi": "立", "pinyin": "lì", "indo": "berdiri / memasang"},
                    {"hanzi": "摄像", "pinyin": "shèxiàng", "indo": "merekam video"},
                ],
                "part1Sentences": [
                    {"hanzi": "快 瞧 窗外 天空中 出现了 一道 漂亮的 彩虹", "pinyin": "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng", "indo": "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!"},
                    {"hanzi": "公园 湖边 立着 一块 提醒 注意安全 的 牌子", "pinyin": "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi", "indo": "Di tepi danau taman berdiri papan pengingat keselamatan."},
                ],
                "part2Sentences": [
                    {"hanzi": "爸爸 拿着 相机帮 孩子 摄像 记录 毕业 典礼", "pinyin": "Bàba názhe xiàngjībāng háizi shèxiàng jìlù bìyè diǎnlǐ", "indo": "Ayah memegang kamera merekam video acara kelulusan anaknya."},
                    {"hanzi": "快 过来 瞧瞧 我新 买的 这盆 多肉 植物", "pinyin": "Kuài guòlái qiáoqiao wǒxīn mǎide zhèpén duōròu zhíwù", "indo": "Ayo sini lihat tanaman sukulen yang baru saya beli."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Hangat & Saus",
                "words": [
                    {"hanzi": "暖", "pinyin": "nuǎn", "indo": "hangat"},
                    {"hanzi": "酱", "pinyin": "jiàng", "indo": "saus / selai"},
                ],
                "part1Sentences": [
                    {"hanzi": "冬天 晒着 太阳喝 热茶 心里 暖 烘烘 的", "pinyin": "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de", "indo": "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali."},
                    {"hanzi": "早上 烤面包 涂 一点 草莓 酱 特别 好吃", "pinyin": "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī", "indo": "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat."},
                ],
                "part2Sentences": [
                    {"hanzi": "这碗 老北京 炸酱 面 香味 扑鼻 非常 地道", "pinyin": "Zhèwǎn LǎoBěijīng zhájiàng miàn xiāngwèi pūbí fēicháng dìdào", "indo": "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik."},
                    {"hanzi": "天气 慢慢 转暖了 公园 里的 柳树 发芽 了", "pinyin": "Tiānqì mànmàn zhuǎnnuǎnle gōngyuán lǐde liǔshù fāyá le", "indo": "Cuaca perlahan menghangat, pohon willow di taman mulai bertunas."},
                ],
            },
        ],
    },
    {
        "unitNumber": 275,
        "hskLevel": 6,
        "title": "Grand Sintesis New HSK 6: Penguasaan Bahasa Tingkat Mahir",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Menguasai Mahir, Konsisten & Tingkatan",
                "words": [
                    {"hanzi": "精通", "pinyin": "jīngtōng", "indo": "menguasai dengan mahir"},
                    {"hanzi": "一贯", "pinyin": "yíguàn", "indo": "konsisten / selalu"},
                    {"hanzi": "层次", "pinyin": "céngcì", "indo": "tingkatan / lapisan"},
                ],
                "part1Sentences": [
                    {"hanzi": "她不仅 精通 中文 还 熟练 掌握 了 日语", "pinyin": "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ", "indo": "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang."},
                    {"hanzi": "这家 老店 一贯 坚持 用 新鲜 食材 做菜", "pinyin": "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài", "indo": "Restoran lama ini selalu konsisten memasak memakai bahan segar."},
                ],
                "part2Sentences": [
                    {"hanzi": "这道 甜品 口感 层次 丰富 甜而 不腻", "pinyin": "Zhèdào tiánpǐn kǒugǎn céngcì fēngfù tián'ér búnì", "indo": "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek."},
                    {"hanzi": "坚持 每天 练习 你也 能 精通 这门 技能", "pinyin": "Jiānchí měitiān liànxí nǐyě néng jīngtōng zhèmén jìnéng", "indo": "Rutin berlatih setiap hari, kamu juga bisa menguasai keahlian ini."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Puncak, Puncak Gunung & Garis Finis",
                "words": [
                    {"hanzi": "高峰", "pinyin": "gāofēng", "indo": "puncak / jam sibuk"},
                    {"hanzi": "山峰", "pinyin": "shānfēng", "indo": "puncak gunung"},
                    {"hanzi": "终点", "pinyin": "zhōngdiǎn", "indo": "titik akhir / garis finis"},
                ],
                "part1Sentences": [
                    {"hanzi": "早上 八点 是 上班 交通 高峰 容易 堵车", "pinyin": "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē", "indo": "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet."},
                    {"hanzi": "站在 山峰 顶上 俯瞰 云海 景色 非常 壮观", "pinyin": "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān", "indo": "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah."},
                ],
                "part2Sentences": [
                    {"hanzi": "坚持 跑完 最后 一公里 我 终于 冲过 终点", "pinyin": "Jiānchí pǎowán zuìhòu yìgōnglǐ wǒ zhōngyú chōngguò zhōngdiǎn", "indo": "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis."},
                    {"hanzi": "学完 本书 不是 终点 而是 精通 中文 新起点", "pinyin": "Xuéwán běnshū búshì zhōngdiǎn érshì jīngtōng Zhōngwén xīnqǐdiǎn", "indo": "Menyelesaikan buku ini bukan akhir, melainkan awal baru mahir Mandarin."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Kutub Utara, Antartika & Dua Kutub",
                "words": [
                    {"hanzi": "北极", "pinyin": "běijí", "indo": "Kutub Utara"},
                    {"hanzi": "南极洲", "pinyin": "Nánjízhōu", "indo": "Benua Antartika"},
                    {"hanzi": "两极", "pinyin": "liǎngjí", "indo": "kedua kutub bumi"},
                ],
                "part1Sentences": [
                    {"hanzi": "去北极 亲眼 看 一次 极光 是我 的 梦想", "pinyin": "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng", "indo": "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya."},
                    {"hanzi": "南极洲 终年 冰雪 覆盖 生活 着 可爱的 企鹅", "pinyin": "Nánjízhōu zhōngnián bīngxuě fùgài shēnghuó zhe kě'àide qǐ'é", "indo": "Antartika sepanjang tahun tertutup es dan dihuni penguin yang lucu."},
                ],
                "part2Sentences": [
                    {"hanzi": "全球 变暖 导致 地球 两极的 冰川 逐渐 融化", "pinyin": "Quánqiú biànnuǎn dǎozhì dìqiú liǎngjíde bīngchuān zhújiàn rónghuà", "indo": "Pemanasan global menyebabkan gletser di kedua kutub perlahan mencair."},
                    {"hanzi": "纪录片 拍摄 了 北极 熊在 冰面 上 奔跑", "pinyin": "Jìlùpiàn pāishè le běijí xióngzài bīngmiàn shàng bēnpǎo", "indo": "Dokumenter itu merekam beruang kutub berlari di atas es."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Akhir Tahun, Tahun-Tahun Lalu & Akhir Bulan",
                "words": [
                    {"hanzi": "年终", "pinyin": "niánzhōng", "indo": "akhir tahun"},
                    {"hanzi": "往年", "pinyin": "wǎngnián", "indo": "tahun-tahun sebelumnya"},
                    {"hanzi": "下旬", "pinyin": "xiàxún", "indo": "akhir bulan (tgl 21-31)"},
                ],
                "part1Sentences": [
                    {"hanzi": "发了 年终 奖金 后我 给 父母 买了 新衣服", "pinyin": "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu", "indo": "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua."},
                    {"hanzi": "今年 春天 来得 比 往年 早了 半个月 左右", "pinyin": "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu", "indo": "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya."},
                ],
                "part2Sentences": [
                    {"hanzi": "十月 下旬 香山 的 红叶 迎来 最佳 观赏期", "pinyin": "Shíyuè xiàxún Xiāngshān de hóngyè yínglái zuìjiā guānshǎngqī", "indo": "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat."},
                    {"hanzi": "公司 年终 晚会 上 大家 一起 欢唱 庆祝", "pinyin": "Gōngsī niánzhōng wǎnhuì shàng dàjiā yìqǐ huānchàng qìngzhù", "indo": "Di pesta akhir tahun kantor semua bernyanyi dan merayakan bersama."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Atasan, Yang & Maka/Sedangkan",
                "words": [
                    {"hanzi": "上级", "pinyin": "shàngjí", "indo": "atasan / tingkat atas"},
                    {"hanzi": "所", "pinyin": "suǒ", "indo": "yang (partikel kata kerja)"},
                    {"hanzi": "则", "pinyin": "zé", "indo": "sedangkan / maka"},
                ],
                "part1Sentences": [
                    {"hanzi": "这个 创新 提案 很快 获得了 上级 的 批准", "pinyin": "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn", "indo": "Proposal inovasi ini segera mendapat persetujuan dari atasan."},
                    {"hanzi": "谢谢 你为 我所 做 的 一切 贴心 安排", "pinyin": "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái", "indo": "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan."},
                ],
                "part2Sentences": [
                    {"hanzi": "哥哥 喜欢 运动 弟弟 则更 喜欢 安静 看书", "pinyin": "Gēge xǐhuan yùndòng dìdi zégèng xǐhuan ānjìng kànshū", "indo": "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang."},
                    {"hanzi": "你 所 付出的 每一份 努力 都 会 开花结果", "pinyin": "Nǐ suǒ fùchūde měiyífèn nǔlì dōu huì kāihuājiēguǒ", "indo": "Setiap usaha yang kamu curahkan pasti akan membuahkan hasil."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Baik...Maupun, Sanggup & Bulir",
                "words": [
                    {"hanzi": "也好", "pinyin": "yěhǎo", "indo": "baik... maupun... / boleh juga"},
                    {"hanzi": "得了", "pinyin": "déle", "indo": "sanggup / bisa dilakukan"},
                    {"hanzi": "粒", "pinyin": "lì", "indo": "butir / bulir"},
                ],
                "part1Sentences": [
                    {"hanzi": "喝茶 也好 喝 咖啡 也好 只要 开心 就行", "pinyin": "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng", "indo": "Minum teh boleh, minum kopi juga boleh, asal senang saja."},
                    {"hanzi": "这份 菜 分量 不多 我 一个人 吃 得了", "pinyin": "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle", "indo": "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya."},
                ],
                "part2Sentences": [
                    {"hanzi": "碗里 的每 一粒 米饭 都要 珍惜 别 浪费", "pinyin": "Wǎnlǐ deměi yílì mǐfàn dōuyào zhēnxī bié làngfèi", "indo": "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang."},
                    {"hanzi": "这些 任务 今天 下午 五点前 绝对 做 得了", "pinyin": "Zhèxiē rènwu jīntiān xiàwǔ wǔdiǎnqián juéduì zuò déle", "indo": "Tugas-tugas ini pasti sanggup diselesaikan sebelum jam lima sore ini."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Partikel Seru 'La' & Penegas 'Ma'",
                "words": [
                    {"hanzi": "啦", "pinyin": "la", "indo": "lah / deh (partikel ceria)"},
                    {"hanzi": "嘛", "pinyin": "ma", "indo": "dong / kan (partikel penegas)"},
                ],
                "part1Sentences": [
                    {"hanzi": "太棒啦 我们 终于 学完 全部 六级 课程 啦", "pinyin": "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la", "indo": "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!"},
                    {"hanzi": "好朋友 之间 互相 帮忙 是 应该 的 嘛", "pinyin": "Hǎopéngyou zhījiān hùxiāng bāngmáng shì yīnggāi de ma", "indo": "Sesama sahabat saling membantu itu sudah sewajarnya dong."},
                ],
                "part2Sentences": [
                    {"hanzi": "别客气 嘛 下次 来 我家 一定 多玩 会儿", "pinyin": "Biékèqi ma xiàcì lái wǒjiā yídìng duōwán huìr", "indo": "Jangan sungkan dong, lain kali main ke rumahku lebih lama ya."},
                    {"hanzi": "出发 啦 祝 我们的 新 旅程 一路 顺风", "pinyin": "Chūfā la zhù wǒmende xīn lǚchéng yílù shùnfēng", "indo": "Ayo berangkat, semoga perjalanan baru kita lancar jaya!"},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH9:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 271-275 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
