#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 8 (Bab 266-270)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH8 = [
    {
        "unitNumber": 266,
        "hskLevel": 6,
        "title": "Kausalitas Kompleks, Premis, Hipotesis & Deduksi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Premis, Hipotesis & Makna Tersirat",
                "words": [
                    {"hanzi": "前提", "pinyin": "qiántí", "indo": "syarat utama / premis"},
                    {"hanzi": "假设", "pinyin": "jiǎshè", "indo": "andaikan / hipotesis"},
                    {"hanzi": "含义", "pinyin": "hányì", "indo": "makna / arti mendalam"},
                ],
                "part1Sentences": [
                    {"hanzi": "安全 是 我们 出行 旅游 的 第一 前提", "pinyin": "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí", "indo": "Keamanan adalah syarat utama kita saat bepergian wisata."},
                    {"hanzi": "假设 明天 下雨 我们 就 改去 博物馆", "pinyin": "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn", "indo": "Andaikan besok hujan, kita ganti pergi ke museum."},
                ],
                "part2Sentences": [
                    {"hanzi": "这句 古代 诗句 蕴含 着 深刻 的 含义", "pinyin": "Zhèjù gǔdài shījù yùnhán zhe shēnkè de hányì", "indo": "Bait puisi kuno ini mengandung makna yang sangat mendalam."},
                    {"hanzi": "互相 信任 是 长期 合作 的 重要 前提", "pinyin": "Hùxiāng xìnrèn shì chángqī hézuò de zhòngyào qiántí", "indo": "Saling percaya adalah premis penting bagi kerja sama jangka panjang."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Isyarat, Petunjuk & Kira-Kira",
                "words": [
                    {"hanzi": "暗示", "pinyin": "ànshì", "indo": "mengisyaratkan / kode"},
                    {"hanzi": "提示", "pinyin": "tíshì", "indo": "petunjuk / notifikasi"},
                    {"hanzi": "大致", "pinyin": "dàzhì", "indo": "kira-kira / garis besar"},
                ],
                "part1Sentences": [
                    {"hanzi": "按照 屏幕 上 的 提示 操作 非常 简单", "pinyin": "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān", "indo": "Mengikuti petunjuk di layar sangat mudah dilakukan."},
                    {"hanzi": "我已经 大致 了解 了 这个 项目 的 流程", "pinyin": "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng", "indo": "Saya sudah memahami garis besar alur proyek ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 眼神 暗示 我 会议 马上 要 结束了", "pinyin": "Tā yǎnshén ànshì wǒ huìyì mǎshàng yào jiéshùle", "indo": "Tatapannya mengisyaratkan bahwa rapat segera berakhir."},
                    {"hanzi": "手机 弹出 提示 提醒 我 下午 三点 开会", "pinyin": "Shǒujī tánchū tíshì tíxǐng wǒ xiàwǔ sāndiǎn kāihuì", "indo": "Ponsel memunculkan notifikasi pengingat rapat pukul tiga sore."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Tahap Awal, Sebelumnya & Berbuah",
                "words": [
                    {"hanzi": "前期", "pinyin": "qiánqī", "indo": "tahap awal"},
                    {"hanzi": "先前", "pinyin": "xiānqián", "indo": "sebelumnya"},
                    {"hanzi": "结果", "pinyin": "jiēguǒ", "indo": "berbuah / hasil"},
                ],
                "part1Sentences": [
                    {"hanzi": "前期 准备 做得 越 充分 后面 越 顺利", "pinyin": "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì", "indo": "Semakin matang persiapan tahap awal, selanjutnya makin lancar."},
                    {"hanzi": "这家 店比 先前 装修 得 更加 温馨 了", "pinyin": "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le", "indo": "Toko ini direnovasi lebih nyaman dibanding sebelumnya."},
                ],
                "part2Sentences": [
                    {"hanzi": "院子里 那棵 苹果树 今年 终于 开花 结果 了", "pinyin": "Yuànzilǐ nàkē píngguǒshù jīnnián zhōngyú kāihuā jiēguǒ le", "indo": "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah."},
                    {"hanzi": "经过 前期 调研 我们 确定 了 最终 方案", "pinyin": "Jīngguò qiánqī diàoyán wǒmen quèdìng le zuìzhōng fāng'àn", "indo": "Setelah survei tahap awal, kami menetapkan rencana final."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Membuka Kelas, Tautan & Mengekstrak",
                "words": [
                    {"hanzi": "开设", "pinyin": "kāishè", "indo": "membuka kelas/cabang"},
                    {"hanzi": "链接", "pinyin": "liànjiē", "indo": "tautan / link"},
                    {"hanzi": "提取", "pinyin": "tíqǔ", "indo": "mengambil / mengekstrak"},
                ],
                "part1Sentences": [
                    {"hanzi": "学校 这学期 新 开设 了 人工智能 兴趣课", "pinyin": "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè", "indo": "Sekolah semester ini membuka kelas minat kecerdasan buatan."},
                    {"hanzi": "请把 报名 网页 的 链接 发到 群里 吧", "pinyin": "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba", "indo": "Tolong kirim tautan halaman pendaftaran ke grup."},
                ],
                "part2Sentences": [
                    {"hanzi": "带着 身份证 可以 去 银行 柜台 提取 现金", "pinyin": "Dàizhe shēnfènzhèng kěyǐ qù yínháng guìtái tíqǔ xiànjīn", "indo": "Membawa kartu identitas bisa mengambil uang tunai di loket bank."},
                    {"hanzi": "这家 咖啡 品牌在 市中心 新 开设 了 门店", "pinyin": "Zhèjiā kāfēi pǐnpáizài shìzhōngxīn xīn kāishè le méndiàn", "indo": "Merek kopi ini membuka gerai baru di pusat kota."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Tegas Lugas, Tidak Biasa & Memperbincangkan",
                "words": [
                    {"hanzi": "干脆", "pinyin": "gāncuì", "indo": "langsung saja / tegas"},
                    {"hanzi": "异常", "pinyin": "yìcháng", "indo": "tidak biasa / sangat"},
                    {"hanzi": "议论", "pinyin": "yìlùn", "indo": "memperbincangkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "外面 雨 越下越大 我们 干脆 在家 做饭 吧", "pinyin": "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba", "indo": "Di luar hujan makin deras, langsung saja kita masak di rumah."},
                    {"hanzi": "今天 晚霞 异常 美丽 大家 纷纷 拍照", "pinyin": "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào", "indo": "Awan senja hari ini luar biasa indah, semua ramai memotret."},
                ],
                "part2Sentences": [
                    {"hanzi": "下课 后 同学们 都在 热烈 议论 这部 新电影", "pinyin": "Xiàkè hòu tóngxuémen dōuzài rèliè yìlùn zhèbù xīndiànyǐng", "indo": "Seusai kelas, siswa ramai memperbincangkan film baru ini."},
                    {"hanzi": "如果 机器 出现 异常 声音 请 立刻 停机", "pinyin": "Rúguǒ jīqì chūxiàn yìcháng shēngyīn qǐng lìkè tíngjī", "indo": "Jika mesin mengeluarkan bunyi tidak biasa, segera matikan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Sengketa, Duta Besar & Mengerahkan Tenaga",
                "words": [
                    {"hanzi": "纠纷", "pinyin": "jiūfēn", "indo": "perselisihan / sengketa"},
                    {"hanzi": "大使", "pinyin": "dàshǐ", "indo": "duta besar"},
                    {"hanzi": "使劲", "pinyin": "shǐjìn", "indo": "mengerahkan tenaga"},
                ],
                "part1Sentences": [
                    {"hanzi": "邻里 之间 发生 小 纠纷 最好 友好 协商", "pinyin": "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng", "indo": "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik."},
                    {"hanzi": "文化 大使为 两国 友谊 做出 了 重要 贡献", "pinyin": "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn", "indo": "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara."},
                ],
                "part2Sentences": [
                    {"hanzi": "瓶盖 拧得 太紧 我 使劲 才把 它 打开", "pinyin": "Pínggài nǐngde tàijǐn wǒ shǐjìn cáibǎ tā dǎkāi", "indo": "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya."},
                    {"hanzi": "拔河 比赛 时 大家 使劲 往后 拉 绳子", "pinyin": "Báhé bǐsài shí dàjiā shǐjìn wǎnghòu lā shéngzi", "indo": "Saat lomba tarik tambang, semua mengerahkan tenaga menarik tali ke belakang."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Permen & Menggoreng/Meledak",
                "words": [
                    {"hanzi": "糖果", "pinyin": "tángguǒ", "indo": "permen"},
                    {"hanzi": "炸", "pinyin": "zhà", "indo": "menggoreng / meledak"},
                ],
                "part1Sentences": [
                    {"hanzi": "过年 时 家里 桌上 摆满了 坚果 和 糖果", "pinyin": "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ", "indo": "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen."},
                    {"hanzi": "周末 妈妈 在 厨房 炸 了 香脆的 鸡排", "pinyin": "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái", "indo": "Akhir pekan Ibu menggoreng ayam renyah di dapur."},
                ],
                "part2Sentences": [
                    {"hanzi": "小朋友 少吃 糖果 晚上 睡前 记得 刷牙", "pinyin": "Xiǎopéngyou shǎochī tángguǒ wǎnshang shuìqián jìde shuāyá", "indo": "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur."},
                    {"hanzi": "油炸 食品 虽然 香 但 平时 不宜 多吃", "pinyin": "Yóuzhà shípǐn suīrán xiāng dàn píngshí bùyí duōchī", "indo": "Makanan gorengan meski harum tapi sebaiknya tidak terlalu banyak dimakan."},
                ],
            },
        ],
    },
    {
        "unitNumber": 267,
        "hskLevel": 6,
        "title": "Konsesi, Kontras Tajam, Pengecualian & Retorika Balik",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Meskipun, Kalaupun & Walau",
                "words": [
                    {"hanzi": "即便", "pinyin": "jíbiàn", "indo": "meskipun / sekalipun"},
                    {"hanzi": "就算", "pinyin": "jiùsuàn", "indo": "kalaupun / meskipun"},
                    {"hanzi": "虽", "pinyin": "suī", "indo": "walaupun / meski"},
                ],
                "part1Sentences": [
                    {"hanzi": "即便 工作 再忙 他 也 每天 坚持 读书", "pinyin": "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū", "indo": "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari."},
                    {"hanzi": "就算 明天 下雨 我们的 计划 也 不变", "pinyin": "Jiùsuàn míngtiān xiàyǔ wǒmende jìhuà yě búbiàn", "indo": "Kalaupun besok hujan, rencana kita tetap tidak berubah."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 小店 地方 虽小 但 菜品 非常 地道", "pinyin": "Zhèjiā xiǎodiàn dìfang suīxiǎo dàn càipǐn fēicháng dìdào", "indo": "Kedai kecil ini meski tempatnya mungil tapi masakannya sangat autentik."},
                    {"hanzi": "即便 遇到 挫折 我们 也 不能 轻易 放弃", "pinyin": "Jíbiàn yùdào cuòzhé wǒmen yě bùnéng qīngyì fàngqì", "indo": "Sekalipun menghadapi hambatan, kita tidak boleh mudah menyerah."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Kecuali, Selain Itu & Pengecualian",
                "words": [
                    {"hanzi": "除非", "pinyin": "chúfēi", "indo": "kecuali jika"},
                    {"hanzi": "除", "pinyin": "chú", "indo": "kecuali / selain"},
                    {"hanzi": "例外", "pinyin": "lìwài", "indo": "pengecualian"},
                ],
                "part1Sentences": [
                    {"hanzi": "除非 提前 预约 否则 周末 很难 排到 位子", "pinyin": "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi", "indo": "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja."},
                    {"hanzi": "这项 规定 适用于 所有 成员 无 一 例外", "pinyin": "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài", "indo": "Aturan ini berlaku bagi semua anggota tanpa terkecuali."},
                ],
                "part2Sentences": [
                    {"hanzi": "除 星期一 闭馆 外 博物馆 每天 都 开放", "pinyin": "Chú xīngqīyī bìguǎn wài bówùguǎn měitiān dōu kāifàng", "indo": "Selain hari Senin tutup, museum buka setiap hari."},
                    {"hanzi": "他 平时 很少 迟到 今天 只是 个 例外", "pinyin": "Tā píngshí hěnshǎo chídào jīntiān zhǐshì gè lìwài", "indo": "Dia biasanya jarang terlambat, hari ini hanya pengecualian."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Daripada, Entah...Atau & Agar Tidak",
                "words": [
                    {"hanzi": "与其", "pinyin": "yǔqí", "indo": "daripada"},
                    {"hanzi": "要么", "pinyin": "yàome", "indo": "entah... atau..."},
                    {"hanzi": "以免", "pinyin": "yǐmiǎn", "indo": "agar tidak / supaya jangan"},
                ],
                "part1Sentences": [
                    {"hanzi": "与其 在家 焦虑 不如 立刻 行动 起来", "pinyin": "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái", "indo": "Daripada cemas di rumah, lebih baik segera mulai bertindak."},
                    {"hanzi": "周末 要么 去 爬山 要么 去 图书馆 看书", "pinyin": "Zhōumò yàome qù páshān yàome qù túshūguǎn kànshū", "indo": "Akhir pekan entah mendaki gunung atau membaca buku di perpustakaan."},
                ],
                "part2Sentences": [
                    {"hanzi": "出门 带把 雨伞 以免 下午 突然 下雨 淋湿", "pinyin": "Chūmén dàibǎ yǔsǎn yǐmiǎn xiàwǔ tūrán xiàyǔ línshī", "indo": "Bawa payung saat keluar agar tidak kehujanan jika sore tiba-tiba hujan."},
                    {"hanzi": "请 提前 备份 文件 以免 电脑 故障 丢失", "pinyin": "Qǐng tíqián bèifèn wénjiàn yǐmiǎn diànnǎo gùzhàng diūshī", "indo": "Mohon cadangkan berkas lebih awal agar tidak hilang bila komputer rusak."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Alasan Mengapa, Oleh Karena Itu & Lebih Lanjut",
                "words": [
                    {"hanzi": "之所以", "pinyin": "zhīsuǒyǐ", "indo": "alasan mengapa"},
                    {"hanzi": "为此", "pinyin": "wèicǐ", "indo": "untuk itu / karenanya"},
                    {"hanzi": "进而", "pinyin": "jìn'ér", "indo": "lalu / lebih lanjut"},
                ],
                "part1Sentences": [
                    {"hanzi": "他 之所以 进步 快是 因为 每天 坚持 练习", "pinyin": "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí", "indo": "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari."},
                    {"hanzi": "为了 这次 演出 团队 为此 排练 了两 个月", "pinyin": "Wèile zhècì yǎnchū tuánduì wèicǐ páiliàn leliǎng gèyuè", "indo": "Demi pertunjukan ini, tim karenanya berlatih selama dua bulan."},
                ],
                "part2Sentences": [
                    {"hanzi": "先 听懂 基本 对话 进而 提升 口语 表达", "pinyin": "Xiān tīngdǒng jīběn duìhuà jìn'ér tíshēng kǒuyǔ biǎodá", "indo": "Pahami percakapan dasar dulu, lalu tingkatkan kemampuan berbicara."},
                    {"hanzi": "这本书 之所以 畅销 是 因为 内容 很 实用", "pinyin": "Zhèběnshū zhīsuǒyǐ chàngxiāo shì yīnwèi nèiróng hěn shíyòng", "indo": "Buku ini laris karena isinya sangat praktis."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Tak Disangka, Nanti & Sepenuh Hati",
                "words": [
                    {"hanzi": "不料", "pinyin": "búliào", "indo": "tak disangka"},
                    {"hanzi": "回头", "pinyin": "huítóu", "indo": "nanti / menoleh"},
                    {"hanzi": "尽", "pinyin": "jìn", "indo": "sepenuhnya / berusaha maksimal"},
                ],
                "part1Sentences": [
                    {"hanzi": "早上 还是 大晴天 不料 下午 突然 下雨 了", "pinyin": "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le", "indo": "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan."},
                    {"hanzi": "我 现在 有点 忙 回头 再给 你 回电话", "pinyin": "Wǒ xiànzài yǒudiǎn máng huítóu zàigěi nǐ huídiànhuà", "indo": "Saya sekarang agak sibuk, nanti saya telepon balik ya."},
                ],
                "part2Sentences": [
                    {"hanzi": "只要 尽了 最大 努力 就 不会 留下 遗憾", "pinyin": "Zhǐyào jìnle zuìdà nǔlì jiù búhuì liúxià yíhàn", "indo": "Asal sudah berusaha semaksimal mungkin, tidak akan ada penyesalan."},
                    {"hanzi": "这份 资料 你先 看看 回头 我们 再 讨论", "pinyin": "Zhèfèn zīliào nǐxiān kànkan huítóu wǒmen zài tǎolùn", "indo": "Materi ini kamu lihat dulu, nanti kita diskusikan lagi."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Umpan Balik, Memperkokoh & Menerapkan",
                "words": [
                    {"hanzi": "反馈", "pinyin": "fǎnkuì", "indo": "umpan balik / masukan"},
                    {"hanzi": "巩固", "pinyin": "gǒnggù", "indo": "memperkuat / memantapkan"},
                    {"hanzi": "加以", "pinyin": "jiāyǐ", "indo": "melakukan / menerapkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "欢迎 大家 积极 提出 使用 体验 和 反馈", "pinyin": "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì", "indo": "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua."},
                    {"hanzi": "学完 新 单词 及时 复习 能 巩固 记忆", "pinyin": "Xuéwán xīn dāncí jíshí fùxí néng gǒnggù jìyì", "indo": "Segera mengulang setelah belajar kosakata baru dapat memantapkan ingatan."},
                ],
                "part2Sentences": [
                    {"hanzi": "对于 发现的 问题 我们 会 及时 加以 改进", "pinyin": "Duìyú fāxiànde wèntí wǒmen huì jíshí jiāyǐ gǎijìn", "indo": "Terhadap masalah yang ditemukan, kami akan segera melakukan perbaikan."},
                    {"hanzi": "客户对 这款 新 服务 的 反馈 非常 正面", "pinyin": "Kèhùduì zhèkuǎn xīn fúwù de fǎnkuì fēicháng zhèngmiàn", "indo": "Umpan balik pelanggan terhadap layanan baru ini sangat positif."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Membongkar & Mengalihkan Hak",
                "words": [
                    {"hanzi": "拆除", "pinyin": "chāichú", "indo": "membongkar"},
                    {"hanzi": "转让", "pinyin": "zhuǎnràng", "indo": "mengalihkan / oper kontrak"},
                ],
                "part1Sentences": [
                    {"hanzi": "那座 破旧的 老仓库 上个月 已经 拆除 了", "pinyin": "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le", "indo": "Gudang tua yang rusak itu bulan lalu sudah dibongkar."},
                    {"hanzi": "他 因为 搬去 外地 打算 转让 这家 咖啡馆", "pinyin": "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn", "indo": "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "我有 两张 音乐会 门票 临时 去不了 想 转让", "pinyin": "Wǒyǒu liǎngzhāng yīnyuèhuì ménpiào línshí qùbùliǎo xiǎng zhuǎnràng", "indo": "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper."},
                    {"hanzi": "拆除外墙 脚手架 后 新 大楼 显得 格外 气派", "pinyin": "Chāichúwàiqiáng jiǎoshǒujià hòu xīn dàlóu xiǎnde géwài qìpài", "indo": "Setelah perancah dinding luar dibongkar, gedung baru tampak megah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 268,
        "hskLevel": 6,
        "title": "Derajat Ekstrem, Intensitas, Proporsi & Batas",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Sangat Amat, Ekstrem & Hebat",
                "words": [
                    {"hanzi": "极为", "pinyin": "jíwéi", "indo": "sangat amat"},
                    {"hanzi": "极端", "pinyin": "jíduān", "indo": "ekstrem"},
                    {"hanzi": "剧烈", "pinyin": "jùliè", "indo": "hebat / intens / keras"},
                ],
                "part1Sentences": [
                    {"hanzi": "保持 良好 睡眠 对 身体健康 极为 重要", "pinyin": "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào", "indo": "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh."},
                    {"hanzi": "遇到 极端 天气时 尽量 留在 室内 保证 安全", "pinyin": "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán", "indo": "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan."},
                ],
                "part2Sentences": [
                    {"hanzi": "刚 吃饱 饭 不要 立刻 进行 剧烈 运动", "pinyin": "Gāng chībǎo fàn búyào lìkè jìnxíng jùliè yùndòng", "indo": "Baru selesai makan jangan langsung melakukan olahraga berat."},
                    {"hanzi": "这位 老师 讲课 方式 极为 生动 有趣", "pinyin": "Zhèwèi lǎoshī jiǎngkè fāngshì jíwéi shēngdòng yǒuqù", "indo": "Cara mengajar guru ini sangat amat hidup dan menarik."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Penuh, Cukup & Memadai",
                "words": [
                    {"hanzi": "十足", "pinyin": "shízú", "indo": "penuh / seratus persen"},
                    {"hanzi": "足", "pinyin": "zú", "indo": "cukup / penuh"},
                    {"hanzi": "足以", "pinyin": "zúyǐ", "indo": "cukup untuk"},
                ],
                "part1Sentences": [
                    {"hanzi": "充分 准备 之后 他 上台 时 信心 十足", "pinyin": "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú", "indo": "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh."},
                    {"hanzi": "这杯 鲜榨 橙汁 分量 很足 喝着 很 过瘾", "pinyin": "Zhèbēi xiānzhà chéngzhī fènliàng hěnzú hēzhe hěn guòyǐn", "indo": "Porsi jus jeruk peras ini sangat penuh dan nikmat diminum."},
                ],
                "part2Sentences": [
                    {"hanzi": "这些 证据 已经 足以 说明 事情 的 经过", "pinyin": "Zhèxiē zhèngjù yǐjīng zúyǐ shuōmíng shìqing de jīngguò", "indo": "Bukti-bukti ini sudah cukup untuk menjelaskan jalannya peristiwa."},
                    {"hanzi": "年轻人 精力 十足 熬夜 后 很快 就 恢复了", "pinyin": "Niánqīngrén jīnglì shízú áoyè hòu hěnkuài jiù huīfùle", "indo": "Anak muda tenaganya penuh, habis begadang cepat pulih lagi."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Membatasi, Batas Maksimal & Terbatas Pada",
                "words": [
                    {"hanzi": "限", "pinyin": "xiàn", "indo": "membatasi / kuota"},
                    {"hanzi": "限度", "pinyin": "xiàndù", "indo": "batas maksimal"},
                    {"hanzi": "限于", "pinyin": "xiànyú", "indo": "terbatas pada"},
                ],
                "part1Sentences": [
                    {"hanzi": "这款 特价 咖啡 每人 限 购 两杯", "pinyin": "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi", "indo": "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang."},
                    {"hanzi": "任何 事情 都有 限度 凡事 要 懂得 适可而止", "pinyin": "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ", "indo": "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti."},
                ],
                "part2Sentences": [
                    {"hanzi": "限于 时间 关系 今天 我们先 讨论 到 这里", "pinyin": "Xiànyú shíjiān guānxi jīntiān wǒmenxiān tǎolùn dào zhèlǐ", "indo": "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini."},
                    {"hanzi": "大家 在 各自 能力 限度 内 互相 帮忙", "pinyin": "Dàjiā zài gèzì nénglì xiàndù nèi hùxiāng bāngmáng", "indo": "Semua saling membantu sesuai batas kemampuan masing-masing."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Keterbatasan, Tenggat Waktu & Lengkap",
                "words": [
                    {"hanzi": "局限", "pinyin": "júxiàn", "indo": "keterbatasan / terbatas"},
                    {"hanzi": "期限", "pinyin": "qīxiàn", "indo": "batas waktu / tenggat"},
                    {"hanzi": "齐全", "pinyin": "qíquán", "indo": "lengkap serba ada"},
                ],
                "part1Sentences": [
                    {"hanzi": "不要把 自己 局限 在 舒适圈 里 多去 尝试", "pinyin": "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì", "indo": "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru."},
                    {"hanzi": "这笔 借款 的 还款 期限 是 三 年", "pinyin": "Zhèbǐ jièkuǎn de huánkuǎn qīxiàn shì sān nián", "indo": "Batas waktu pelunasan pinjaman ini adalah tiga tahun."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 超市 商品 齐全 几乎 什么 都能 买到", "pinyin": "Zhèjiā chāoshì shāngpǐn qíquán jīhū shénme dōunéng mǎidào", "indo": "Supermarket ini barangnya lengkap, hampir semua bisa dibeli."},
                    {"hanzi": "请 在 规定 期限 内 完成 网上 注册", "pinyin": "Qǐng zài guīdìng qīxiàn nèi wánchéng wǎngshàng zhùcè", "indo": "Mohon selesaikan pendaftaran daring dalam batas waktu yang ditentukan."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Akurat, Lensa & Kamera",
                "words": [
                    {"hanzi": "精准", "pinyin": "jīngzhǔn", "indo": "akurat / presisi"},
                    {"hanzi": "镜头", "pinyin": "jìngtóu", "indo": "lensa kamera / adegan"},
                    {"hanzi": "摄像头", "pinyin": "shèxiàngtóu", "indo": "kamera pengawas / webcam"},
                ],
                "part1Sentences": [
                    {"hanzi": "地图 软件 的 路线 导航 非常 精准 好用", "pinyin": "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng", "indo": "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai."},
                    {"hanzi": "大家 看着 镜头 微笑 一二三 拍 合照 啦", "pinyin": "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la", "indo": "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!"},
                ],
                "part2Sentences": [
                    {"hanzi": "视频 会议 开始 前请 先 打开 电脑 摄像头", "pinyin": "Shìpín huìyì kāishǐ qiánqǐng xiān dǎkāi diànnǎo shèxiàngtóu", "indo": "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu."},
                    {"hanzi": "摄影师 换了 一个 长焦 镜头 拍 远处 飞鸟", "pinyin": "Shèyǐngshī huànle yígè chángjiāo jìngtóu pāi yuǎnchù fēiniǎo", "indo": "Fotografer mengganti lensa tele untuk memotret burung di kejauhan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Permulaan, Pikiran & Satu Jam",
                "words": [
                    {"hanzi": "开头", "pinyin": "kāitóu", "indo": "permulaan / awal"},
                    {"hanzi": "头脑", "pinyin": "tóunǎo", "indo": "pikiran / otak"},
                    {"hanzi": "钟头", "pinyin": "zhōngtóu", "indo": "jam (durasi)"},
                ],
                "part1Sentences": [
                    {"hanzi": "万事 开头 难 迈出 第一步 就 成功 一半", "pinyin": "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn", "indo": "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil."},
                    {"hanzi": "遇到 紧急 情况 一定要 保持 清醒 的 头脑", "pinyin": "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo", "indo": "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih."},
                ],
                "part2Sentences": [
                    {"hanzi": "从家坐 地铁 到 机场 大约 需要 一个 钟头", "pinyin": "Cóngjiāzuò dìtiě dào jīchǎng dàyuē xūyào yígè zhōngtóu", "indo": "Dari rumah naik MRT ke bandara butuh sekitar satu jam."},
                    {"hanzi": "这部 悬疑 电影 的 开头 非常 吸引 观众", "pinyin": "Zhèbù xuányí diànyǐng de kāitóu fēicháng xīyǐn guānzhòng", "indo": "Bagian awal film misteri ini sangat memikat penonton."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bantal & Lidah",
                "words": [
                    {"hanzi": "枕头", "pinyin": "zhěntou", "indo": "bantal"},
                    {"hanzi": "舌头", "pinyin": "shétou", "indo": "lidah"},
                ],
                "part1Sentences": [
                    {"hanzi": "换了 一个 记忆棉 枕头 昨晚 睡得 特别 香", "pinyin": "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng", "indo": "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak."},
                    {"hanzi": "汤 太烫 喝得 太急 不小心 烫到 舌头 了", "pinyin": "Tāng tàitàng hēde tàijí bùxiǎoxīn tàngdào shétou le", "indo": "Supnya terlalu panas, diminum terburu-buru jadi lidah kepanasan."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 天气 好把 被子 和 枕头 拿出去 晒晒", "pinyin": "Zhōumò tiānqì hǎobǎ bèizi hé zhěntou náchūqù shàishai", "indo": "Akhir pekan cuaca cerah, jemur selimut dan bantal di luar."},
                    {"hanzi": "看中医 时 医生 常常 让 病人 伸出 舌头", "pinyin": "KànZhōngyī shí yīshēng chángcháng ràng bìngrén shēnchū shétou", "indo": "Saat berobat ke tabib Tiongkok, dokter sering meminta pasien menjulurkan lidah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 269,
        "hskLevel": 6,
        "title": "Temporalitas Lanjut, Kronologi, Durasi & Momentum",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Saat Ini, Sepanjang Tahun & Berlanjut",
                "words": [
                    {"hanzi": "当今", "pinyin": "dāngjīn", "indo": "masa kini / zaman sekarang"},
                    {"hanzi": "常年", "pinyin": "chángnián", "indo": "sepanjang tahun"},
                    {"hanzi": "延续", "pinyin": "yánxù", "indo": "berlanjut / meneruskan"},
                ],
                "part1Sentences": [
                    {"hanzi": "当今 社会 终身 学习 变得 越来越 重要", "pinyin": "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào", "indo": "Di masyarakat masa kini, belajar sepanjang hayat makin penting."},
                    {"hanzi": "这座 海滨 城市 常年 气候 温暖 如春", "pinyin": "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn", "indo": "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi."},
                ],
                "part2Sentences": [
                    {"hanzi": "春节 贴 春联 的 习俗 已经 延续 上千年", "pinyin": "Chūnjié tiē chūnlián de xísú yǐjīng yánxù shàngqiānnián", "indo": "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun."},
                    {"hanzi": "好天气 预计 将 延续 到 本周 日", "pinyin": "Hǎotiānqì yùjì jiāng yánxù dào běnzhōu rì", "indo": "Cuaca cerah diperkirakan akan berlanjut hingga hari Minggu ini."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Seketika, Sekejap & Berturut-turut",
                "words": [
                    {"hanzi": "顿时", "pinyin": "dùnshí", "indo": "seketika / langsung"},
                    {"hanzi": "瞬间", "pinyin": "shùnjiān", "indo": "sekejap / momen singkat"},
                    {"hanzi": "接连", "pinyin": "jiēlián", "indo": "berturut-turut"},
                ],
                "part1Sentences": [
                    {"hanzi": "听到 录取 消息 全家人 顿时 欢呼 起来", "pinyin": "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái", "indo": "Mendengar kabar diterima, sekeluarga seketika bersorak gembira."},
                    {"hanzi": "摄影师 抓拍 了 烟花 绽放 的 精彩 瞬间", "pinyin": "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān", "indo": "Fotografer menangkap momen indah saat kembang api mekar."},
                ],
                "part2Sentences": [
                    {"hanzi": "最近 一周 接连 下了 好几天 绵绵 细雨", "pinyin": "Zuìjìn yìzhōu jiēlián xiàle hǎojǐtiān miánmián xìyǔ", "indo": "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari."},
                    {"hanzi": "喝了 一杯 热姜茶 身体 顿时 暖和 多了", "pinyin": "Hēle yìbēi rèjiāngchá shēntǐ dùnshí nuǎnhuo duōle", "indo": "Minum segelas teh jahe hangat, tubuh seketika terasa jauh lebih hangat."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Jeda, Bergiliran & Selama Itu",
                "words": [
                    {"hanzi": "间隔", "pinyin": "jiàngé", "indo": "jarak waktu / jeda"},
                    {"hanzi": "轮流", "pinyin": "lúnliú", "indo": "bergiliran"},
                    {"hanzi": "其间", "pinyin": "qíjiān", "indo": "selama waktu itu"},
                ],
                "part1Sentences": [
                    {"hanzi": "早高峰 地铁 发车 间隔 只有 两 分钟", "pinyin": "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng", "indo": "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit."},
                    {"hanzi": "长途 自驾 游 我们 两个 人 轮流 开车", "pinyin": "Chángtú zìjià yóu wǒmen liǎnggè rén lúnliú kāichē", "indo": "Saat perjalanan darat jarak jauh, kami berdua menyetir bergiliran."},
                ],
                "part2Sentences": [
                    {"hanzi": "他在 上海 住了 三年 其间 结识 很多 好友", "pinyin": "Tāzài Shànghǎi zhùle sānnián qíjiān jiéshí hěnduō hǎoyǒu", "indo": "Dia tinggal di Shanghai tiga tahun, selama itu mengenal banyak sahabat."},
                    {"hanzi": "宿舍 卫生 由 室友们 每周 轮流 打扫", "pinyin": "Sùshè wèishēng yóu shìyǒumen měizhōu lúnliú dǎsǎo", "indo": "Kebersihan asrama dibersihkan bergiliran oleh teman sekamar tiap minggu."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Topik Hangat, Titik Sulit & Kelemahan",
                "words": [
                    {"hanzi": "热点", "pinyin": "rèdiǎn", "indo": "topik hangat / hotspot"},
                    {"hanzi": "难点", "pinyin": "nándiǎn", "indo": "bagian tersulit"},
                    {"hanzi": "弱点", "pinyin": "ruòdiǎn", "indo": "kelemahan"},
                ],
                "part1Sentences": [
                    {"hanzi": "新能源汽车 是 今年 车展 的 关注 热点", "pinyin": "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn", "indo": "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini."},
                    {"hanzi": "老师 重点 讲解了 这篇 课文 的 语法 难点", "pinyin": "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn", "indo": "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini."},
                ],
                "part2Sentences": [
                    {"hanzi": "了解 自己 的 弱点 才能 有针对性地 提升", "pinyin": "Liǎojiě zìjǐ de ruòdiǎn cáinéng yǒuzhēnduìxìngde tíshēng", "indo": "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah."},
                    {"hanzi": "手机 开个 个人 热点 帮我 连一下 网 吧", "pinyin": "Shǒujī kāigè gèrén rèdiǎn bāngwǒ liányíxià wǎng ba", "indo": "Nyalakan hotspot ponselmu sebentar untuk bantu saya terhubung internet."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Mengklik, Menyalakan & Masa Remaja",
                "words": [
                    {"hanzi": "点击", "pinyin": "diǎnjī", "indo": "mengklik"},
                    {"hanzi": "点燃", "pinyin": "diǎnrán", "indo": "menyalakan api / membakar semangat"},
                    {"hanzi": "青春期", "pinyin": "qīngchūnqī", "indo": "masa remaja / pubertas"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 点击 屏幕 右下角 的 按钮 确认 提交", "pinyin": "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo", "indo": "Silakan klik tombol di pojok kanan bawah layar untuk mengirim."},
                    {"hanzi": "生日 派对上 大家 点燃 了 蛋糕 上的 蜡烛", "pinyin": "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú", "indo": "Di pesta ulang tahun semua menyalakan lilin di atas kue."},
                ],
                "part2Sentences": [
                    {"hanzi": "父母 要多 倾听 青春期 孩子 的 内心 想法", "pinyin": "Fùmǔ yàoduō qīngtīng qīngchūnqī háizi de nèixīn xiǎngfǎ", "indo": "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja."},
                    {"hanzi": "点击 这里 可以 免费 试听 第一课 音频", "pinyin": "Diǎnjī zhèlǐ kěyǐ miǎnfèi shìtīng dìyīkè yīnpín", "indo": "Klik di sini untuk mendengarkan contoh audio pelajaran pertama gratis."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Terhubung, Selisih & Tidak Langsung",
                "words": [
                    {"hanzi": "相连", "pinyin": "xiānglián", "indo": "saling terhubung"},
                    {"hanzi": "相差", "pinyin": "xiāngchà", "indo": "berselisih / berbeda"},
                    {"hanzi": "间接", "pinyin": "jiànjiē", "indo": "tidak langsung"},
                ],
                "part1Sentences": [
                    {"hanzi": "这 两栋 教学楼 通过 空中 走廊 彼此 相连", "pinyin": "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián", "indo": "Kedua gedung kelas ini saling terhubung lewat jembatan koridor."},
                    {"hanzi": "我和 妹妹 年龄 相差 三岁 感情 非常 好", "pinyin": "Wǒhé mèimei niánlíng xiāngchà sānsuì gǎnqíng fēicháng hǎo", "indo": "Usia saya dan adik berselisih tiga tahun, hubungan kami sangat akrab."},
                ],
                "part2Sentences": [
                    {"hanzi": "这 两款 手机 价格 相差 不大 功能 各有优势", "pinyin": "Zhè liǎngkuǎn shǒujī jiàgé xiāngchà búdà gōngnéng gèyǒuyōushì", "indo": "Harga kedua ponsel ini tidak berselisih jauh, fiturnya punya keunggulan masing-masing."},
                    {"hanzi": "熬夜 会 间接 影响 第二天 的 工作 专注力", "pinyin": "Áoyè huì jiànjiē yǐngxiǎng dì'èrtiān de gōngzuò zhuānzhùlì", "indo": "Begadang secara tidak langsung memengaruhi fokus kerja keesokan harinya."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Mengalir Masuk & Mengalihkan",
                "words": [
                    {"hanzi": "流入", "pinyin": "liúrù", "indo": "mengalir masuk"},
                    {"hanzi": "转移", "pinyin": "zhuǎnyí", "indo": "mengalihkan / memindahkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "清澈的 溪水 顺着 山谷 缓缓 流入 大河", "pinyin": "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé", "indo": "Air sungai kecil yang jernih mengalir pelan ke sungai besar."},
                    {"hanzi": "心情 不好 时 听听 音乐 可以 转移 注意力", "pinyin": "Xīnqíng bùhǎo shí tīngting yīnyuè kěyǐ zhuǎnyí zhùyìlì", "indo": "Saat suasana hati kurang baik, mendengar musik bisa mengalihkan perhatian."},
                ],
                "part2Sentences": [
                    {"hanzi": "大雨 来临 前 工作人员 及时 转移 了 物资", "pinyin": "Dàyǔ láilín qián gōngzuòrényuán jíshí zhuǎnyí le wùzī", "indo": "Sebelum hujan deras datang, petugas segera memindahkan barang persediaan."},
                    {"hanzi": "融化的 雪水 汇成 小溪 流入 下游 水库", "pinyin": "Rónghuàde xuěshuǐ huìchéng xiǎoxī liúrù xiàyóu shuǐkù", "indo": "Air salju yang mencair mengalir masuk ke waduk di hilir."},
                ],
            },
        ],
    },
    {
        "unitNumber": 270,
        "hskLevel": 6,
        "title": "Perubahan Drastis, Krisis, Titik Balik & Evolusi",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Mengoptimalkan, Evolusi & Sangat Besar",
                "words": [
                    {"hanzi": "优化", "pinyin": "yōuhuà", "indo": "mengoptimalkan"},
                    {"hanzi": "进化", "pinyin": "jìnhuà", "indo": "evolusi / berkembang maju"},
                    {"hanzi": "庞大", "pinyin": "pángdà", "indo": "sangat besar / masif"},
                ],
                "part1Sentences": [
                    {"hanzi": "技术 团队 不断 优化 软件 的 运行 速度", "pinyin": "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù", "indo": "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi."},
                    {"hanzi": "自然 博物馆 介绍了 生物 漫长的 进化 过程", "pinyin": "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng", "indo": "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang."},
                ],
                "part2Sentences": [
                    {"hanzi": "这座 城市 拥有 非常 庞大 的 地铁 网络", "pinyin": "Zhèzuò chéngshì yōngyǒu fēicháng pángdà de dìtiě wǎngluò", "indo": "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar."},
                    {"hanzi": "优化 每天 的 作息 安排 让 效率 更高", "pinyin": "Yōuhuà měitiān de zuòxī ānpái ràng xiàolǜ gènggāo", "indo": "Mengoptimalkan jadwal harian membuat efisiensi lebih tinggi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Hambatan, Masa Lalu & Sebagian Besar",
                "words": [
                    {"hanzi": "挫折", "pinyin": "cuòzhé", "indo": "kegagalan / rintangan"},
                    {"hanzi": "以往", "pinyin": "yǐwǎng", "indo": "masa lalu / sebelumnya"},
                    {"hanzi": "大都", "pinyin": "dàdū", "indo": "sebagian besar"},
                ],
                "part1Sentences": [
                    {"hanzi": "经历 过 挫折 后他 变得 更加 成熟 坚强", "pinyin": "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng", "indo": "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh."},
                    {"hanzi": "今年 夏天的 气温 比 以往 稍微 凉爽 一点", "pinyin": "Jīnnián xiàtiānde qìwēn bǐ yǐwǎng shāowēi liángshuǎng yìdiǎn", "indo": "Suhu musim panas tahun ini sedikit lebih sejuk dibanding sebelumnya."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末来 公园 锻炼 的 大都 是 附近 居民", "pinyin": "Zhōumòlái gōngyuán duànliàn de dàdū shì fùjìn jūmín", "indo": "Yang berolahraga di taman akhir pekan sebagian besar warga sekitar."},
                    {"hanzi": "别 害怕 挫折 每一次 跌倒 都是 成长 机会", "pinyin": "Bié hàipà cuòzhé měiyícì diēdǎo dōushì chéngzhǎng jīhuì", "indo": "Jangan takut kegagalan, setiap jatuh adalah kesempatan bertumbuh."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Berputar, Memutar & Berbalik Badan",
                "words": [
                    {"hanzi": "旋转", "pinyin": "xuánzhuǎn", "indo": "berputar melingkar"},
                    {"hanzi": "转动", "pinyin": "zhuàndòng", "indo": "memutar / berputar"},
                    {"hanzi": "转身", "pinyin": "zhuǎnshēn", "indo": "berbalik badan"},
                ],
                "part1Sentences": [
                    {"hanzi": "游乐园 的 旋转 木马 亮起了 温暖的 灯光", "pinyin": "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng", "indo": "Komidi putar di taman hiburan menyalakan lampu-lampu hangat."},
                    {"hanzi": "风 吹过 山坡 巨大的 风车 缓缓 转动 起来", "pinyin": "Fēng chuīguò shānpō jùdàde fēngchē huǎnhuǎn zhuàndòng qǐlái", "indo": "Angin bertiup melewati bukit, kincir angin raksasa berputar pelan."},
                ],
                "part2Sentences": [
                    {"hanzi": "听到 有人叫 自己 名字 他 立刻 转身 微笑", "pinyin": "Tīngdào yǒurénjiào zìjǐ míngzi tā lìkè zhuǎnshēn wēixiào", "indo": "Mendengar ada yang memanggil namanya, dia langsung berbalik tersenyum."},
                    {"hanzi": "轻轻 转动 门把手 门 就 顺利 打开 了", "pinyin": "Qīngqīng zhuàndòng ménbǎshǒu mén jiù shùnlì dǎkāi le", "indo": "Putar pegangan pintu pelan-pelan, pintu langsung terbuka lancar."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Berlari, Berbelok & Berputar",
                "words": [
                    {"hanzi": "奔跑", "pinyin": "bēnpǎo", "indo": "berlari kencang"},
                    {"hanzi": "拐", "pinyin": "guǎi", "indo": "berbelok"},
                    {"hanzi": "转", "pinyin": "zhuàn", "indo": "berputar / jalan-jalan"},
                ],
                "part1Sentences": [
                    {"hanzi": "小狗 在 绿油油 的 草坪 上 欢快地 奔跑", "pinyin": "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo", "indo": "Anak anjing berlari riang di atas rumput yang hijau segar."},
                    {"hanzi": "往前 走 两百米 向左 拐 就能 看到 书店", "pinyin": "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn", "indo": "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat."},
                ],
                "part2Sentences": [
                    {"hanzi": "晚饭 后我 喜欢 去 附近 商场 随便 转转", "pinyin": "Wǎnfàn hòuwǒ xǐhuan qù fùjìn shāngchǎng suíbiàn zhuànzhuàn", "indo": "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini."},
                    {"hanzi": "孩子们 在 海滩 上 迎着 海风 自由 奔跑", "pinyin": "Háizimen zài hǎitān shàng yíngzhe hǎifēng zìyóu bēnpǎo", "indo": "Anak-anak berlari bebas di pantai menyambut angin laut."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Melipat, Membuka Mata & Menampung",
                "words": [
                    {"hanzi": "折", "pinyin": "zhé", "indo": "melipat / diskon"},
                    {"hanzi": "睁", "pinyin": "zhēng", "indo": "membuka mata"},
                    {"hanzi": "盛", "pinyin": "chéng", "indo": "menyendok / menampung"},
                ],
                "part1Sentences": [
                    {"hanzi": "妹妹 灵巧地 用 彩纸 折 了 一只 千纸鹤", "pinyin": "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè", "indo": "Adik dengan terampil melipat kertas warna menjadi bangau kertas."},
                    {"hanzi": "早上 闹钟 一响 我 立刻 睁开 眼睛 起床", "pinyin": "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng", "indo": "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 给我 盛 了 一大碗 热乎乎 的 鸡汤", "pinyin": "Māma gěiwǒ chéng le yídàwǎn rèhūhū de jītāng", "indo": "Ibu menyendokkan saya semangkuk besar sup ayam hangat."},
                    {"hanzi": "请 帮 我 再 盛 半碗 米饭 谢谢", "pinyin": "Qǐng bāng wǒ zài chéng bànwǎn mǐfàn xièxie", "indo": "Tolong bantu ambilkan saya setengah mangkuk nasi lagi, terima kasih."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Memainkan Musik, Menempuh Studi & Paman",
                "words": [
                    {"hanzi": "演奏", "pinyin": "yǎnzòu", "indo": "memainkan alat musik"},
                    {"hanzi": "就读", "pinyin": "jiùdú", "indo": "menempuh pendidikan di"},
                    {"hanzi": "舅舅", "pinyin": "jiùjiu", "indo": "paman (kakak/adik ibu)"},
                ],
                "part1Sentences": [
                    {"hanzi": "小提琴家 在 音乐厅 精彩 演奏 了 经典 名曲", "pinyin": "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ", "indo": "Pemain biola memainkan karya klasik dengan memukau di gedung konser."},
                    {"hanzi": "表弟 目前 就读于 北京 的 一所 重点 大学", "pinyin": "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué", "indo": "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 舅舅 开车带 我们 去 郊外 摘 草莓", "pinyin": "Zhōumò jiùjiu kāichēdài wǒmen qù jiāowài zhāi cǎoméi", "indo": "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota."},
                    {"hanzi": "她演奏 钢琴 时 专注 的 神情 非常 迷人", "pinyin": "Tāyǎnzòu gāngqín shí zhuānzhù de shénqíng fēicháng mírén", "indo": "Ekspresi fokusnya saat memainkan piano sangat memukau."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Sudut Ruangan & Penuaan",
                "words": [
                    {"hanzi": "角落", "pinyin": "jiǎoluò", "indo": "sudut / pojok"},
                    {"hanzi": "衰老", "pinyin": "shuāilǎo", "indo": "menua / penuaan"},
                ],
                "part1Sentences": [
                    {"hanzi": "咖啡馆 安静的 角落 很 适合 看书 和 写字", "pinyin": "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì", "indo": "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis."},
                    {"hanzi": "规律 运动和 乐观 心态 能 有效 延缓 衰老", "pinyin": "Guīlǜ yùndònghé lèguān xīntài néng yǒuxiào yánhuǎn shuāilǎo", "indo": "Olahraga teratur dan pikiran optimis efektif memperlambat penuaan."},
                ],
                "part2Sentences": [
                    {"hanzi": "客厅 角落 里 摆着 一盆 绿意盎然 的 琴叶榕", "pinyin": "Kètīng jiǎoluò lǐ bǎizhe yìpén lǜyì'àngrán de qínyèróng", "indo": "Di sudut ruang tamu diletakkan sepot tanaman hijau yang segar."},
                    {"hanzi": "多吃 新鲜 蔬果对 皮肤 抗 衰老 很有 帮助", "pinyin": "Duōchī xīnxiān shūguǒduì pífū kàng shuāilǎo hěnyǒu bāngzhù", "indo": "Banyak makan sayur dan buah segar membantu kulit melawan penuaan."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH8:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 266-270 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
