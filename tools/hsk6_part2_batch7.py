#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
New HSK 6 Part 2 — Batch 7 (Bab 261-265)
Natural daily conversational Mandarin & Indonesian sentences, 7 stages/bab (2-3 words/stage).
100% compliant with docs/EXERCISE_CONTRACT.md Rules 1-22 + Rule 23.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from v2_kotlin_builder import write_v2_chapter_files, build_unit_course_kotlin, REPO_DIR

CHAPTERS_BATCH7 = [
    {
        "unitNumber": 261,
        "hskLevel": 6,
        "title": "Filsafat, Pemikiran, Nilai & Pandangan Dunia",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Konsep, Alur Pikir & Bayangan",
                "words": [
                    {"hanzi": "理念", "pinyin": "lǐniàn", "indo": "konsep / prinsip"},
                    {"hanzi": "思路", "pinyin": "sīlù", "indo": "alur pemikiran"},
                    {"hanzi": "设想", "pinyin": "shèxiǎng", "indo": "membayangkan / gagasan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这家 餐厅 坚持 健康 环保 的 经营 理念", "pinyin": "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn", "indo": "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan."},
                    {"hanzi": "他 说话 思路 非常 清晰 大家 一听 就懂", "pinyin": "Tā shuōhuà sīlù fēicháng qīngxī dàjiā yìtīng jiùdǒng", "indo": "Alur pemikirannya saat bicara sangat jelas sehingga semua langsung paham."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 改造 设想 很 有趣 我们可以 试试看", "pinyin": "Zhège gǎizào shèxiǎng hěn yǒuqù wǒmenkěyǐ shìshìkàn", "indo": "Gagasan renovasi ini sangat menarik, kita bisa mencobanya."},
                    {"hanzi": "换个 角度 思考 也许 会 打开 新的 思路", "pinyin": "Huàngè jiǎodù sīkǎo yěxǔ huì dǎkāi xīnde sīlù", "indo": "Berpikir dari sudut pandang lain mungkin membuka alur pikir baru."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Mengenang, Merindukan & Berkhayal",
                "words": [
                    {"hanzi": "怀念", "pinyin": "huáiniàn", "indo": "mengenang dengan rindu"},
                    {"hanzi": "思念", "pinyin": "sīniàn", "indo": "merindukan"},
                    {"hanzi": "幻想", "pinyin": "huànxiǎng", "indo": "berkhayal / fantasi"},
                ],
                "part1Sentences": [
                    {"hanzi": "毕业 多年 我 依然 十分 怀念 大学 时光", "pinyin": "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng", "indo": "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah."},
                    {"hanzi": "每到 中秋节 游子 格外 思念 远方的 家人", "pinyin": "Měidào Zhōngqiūjié yóuzǐ géwài sīniàn yuǎnfāngde jiārén", "indo": "Setiap Festival Pertengahan Musim Gugur, perantau sangat merindukan keluarga."},
                ],
                "part2Sentences": [
                    {"hanzi": "小时候 我 常常 幻想 自己 能在 天上 飞", "pinyin": "Xiǎoshíhou wǒ chángcháng huànxiǎng zìjǐ néngzài tiānshàng fēi", "indo": "Waktu kecil saya sering berkhayal bisa terbang di langit."},
                    {"hanzi": "给 父母 打个 电话 表达 一下 思念 之情", "pinyin": "Gěi fùmǔ dǎgè diànhuà biǎodá yíxià sīniàn zhīqíng", "indo": "Teleponlah orang tua untuk mengungkapkan rasa rindu."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Jujur, Kebenaran & Dunia Luar",
                "words": [
                    {"hanzi": "实话", "pinyin": "shíhuà", "indo": "perkataan jujur"},
                    {"hanzi": "真相", "pinyin": "zhēnxiàng", "indo": "fakta sebenarnya"},
                    {"hanzi": "外界", "pinyin": "wàijiè", "indo": "dunia luar / pihak luar"},
                ],
                "part1Sentences": [
                    {"hanzi": "说 实话 这道 菜的 味道 真的 非常 不错", "pinyin": "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò", "indo": "Jujur saja, rasa masakan ini benar-benar sangat enak."},
                    {"hanzi": "经过 仔细 调查 事情 的 真相 终于 大白", "pinyin": "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái", "indo": "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap."},
                ],
                "part2Sentences": [
                    {"hanzi": "不要 太 在意 外界 的 评价 做好 自己", "pinyin": "Búyào tài zàiyì wàijiè de píngjià zuòhǎo zìjǐ", "indo": "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja."},
                    {"hanzi": "朋友 之间 应该 坦诚 相待 多 说 实话", "pinyin": "Péngyou zhījiān yīnggāi tǎnchéng xiāngdài duō shuō shíhuà", "indo": "Antarteman harus saling terbuka dan berkata jujur."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Perhimpunan, Peserta & Kegunaan",
                "words": [
                    {"hanzi": "学会", "pinyin": "xuéhuì", "indo": "himpunan ilmiah / menguasai"},
                    {"hanzi": "学员", "pinyin": "xuéyuán", "indo": "peserta pelatihan"},
                    {"hanzi": "用处", "pinyin": "yòngchù", "indo": "kegunaan / manfaat"},
                ],
                "part1Sentences": [
                    {"hanzi": "培训班 的 学员们 都 在 认真 练习 口语", "pinyin": "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ", "indo": "Para peserta kursus semuanya serius berlatih berbicara."},
                    {"hanzi": "这本 实用 工具书 对我 的 工作 很有 用处", "pinyin": "Zhèběn shíyòng gōngjùshū duìwǒ de gōngzuò hěnyǒu yòngchù", "indo": "Buku panduan praktis ini sangat berguna bagi pekerjaan saya."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 受邀 加入了 全国 计算机 学会", "pinyin": "Tā shòuyāo jiārùle quánguó jìsuànjī xuéhuì", "indo": "Dia diundang bergabung ke himpunan ilmu komputer nasional."},
                    {"hanzi": "多学 一门 外语 在 职场 上 用处 很大", "pinyin": "Duōxué yìmén wàiyǔ zài zhíchǎng shàng yòngchù hěndà", "indo": "Menguasai satu bahasa asing lagi sangat berguna di dunia kerja."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menunda Jadwal, Piket & Teliti Melayani",
                "words": [
                    {"hanzi": "延期", "pinyin": "yánqī", "indo": "ditunda / diperpanjang"},
                    {"hanzi": "值班", "pinyin": "zhíbān", "indo": "bertugas piket / jaga"},
                    {"hanzi": "周到", "pinyin": "zhōudào", "indo": "penuh perhatian / teliti"},
                ],
                "part1Sentences": [
                    {"hanzi": "因为 下大雨 户外 音乐节 决定 延期 举行", "pinyin": "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng", "indo": "Karena hujan deras, festival musik luar ruangan diputuskan ditunda."},
                    {"hanzi": "今晚 轮到 我 在 医院 急诊科 值班", "pinyin": "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān", "indo": "Malam ini giliran saya bertugas jaga di UGD rumah sakit."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 酒店 的 服务 非常 周到 让人 宾至如归", "pinyin": "Zhèjiā jiǔdiàn de fúwù fēicháng zhōudào ràngrén bīnzhìrúguī", "indo": "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman."},
                    {"hanzi": "你 考虑 问题 总是 这么 细致 周到", "pinyin": "Nǐ kǎolǜ wèntí zǒngshì zhème xìzhì zhōudào", "indo": "Kamu selalu memikirkan segala hal dengan sangat teliti dan matang."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Harga Rumah, Main Ski & Meledak",
                "words": [
                    {"hanzi": "房价", "pinyin": "fángjià", "indo": "harga properti / rumah"},
                    {"hanzi": "滑雪", "pinyin": "huáxuě", "indo": "bermain ski"},
                    {"hanzi": "爆炸", "pinyin": "bàozhà", "indo": "meledak / ledakan"},
                ],
                "part1Sentences": [
                    {"hanzi": "最近 市区 的 房价 趋于 平稳 没怎么 涨", "pinyin": "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng", "indo": "Belakangan harga rumah di pusat kota cenderung stabil."},
                    {"hanzi": "冬天我 计划 和 朋友 去 东北 滑雪 度假", "pinyin": "Dōngtiānwǒ jìhuà hé péngyou qù Dōngběi huáxuě dùjià", "indo": "Musim dingin saya berencana liburan main ski ke timur laut bersama teman."},
                ],
                "part2Sentences": [
                    {"hanzi": "信息 爆炸的 时代 我们 要 学会 辨别 真假", "pinyin": "Xìnxī bàozhàde shídài wǒmen yào xuéhuì biànbié zhēnjiǎ", "indo": "Di era ledakan informasi, kita harus pintar memilah benar dan salah."},
                    {"hanzi": "第一次 滑雪 虽然 摔了几跤 但 非常 开心", "pinyin": "Dìyīcì huáxuě suīrán shuāilejǐjiāo dàn fēicháng kāixīn", "indo": "Pertama kali main ski meski jatuh beberapa kali tapi sangat seru."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Bahu & Bubur",
                "words": [
                    {"hanzi": "肩膀", "pinyin": "jiānbǎng", "indo": "bahu / pundak"},
                    {"hanzi": "粥", "pinyin": "zhōu", "indo": "bubur"},
                ],
                "part1Sentences": [
                    {"hanzi": "在 电脑 前 坐久了 站起来 活动 一下 肩膀", "pinyin": "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng", "indo": "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar."},
                    {"hanzi": "早上 喝 一碗 热乎乎 的 小米 粥很 养胃", "pinyin": "Zǎoshang hē yìwǎn rèhūhū de xiǎomǐ zhōuhěn yǎngwèi", "indo": "Pagi hari minum semangkuk bubur hangat sangat baik bagi lambung."},
                ],
                "part2Sentences": [
                    {"hanzi": "妈妈 熬的 红豆 粥 香甜 软糯 特别 好喝", "pinyin": "Māma áode hóngdòu zhōu xiāngtián ruǎnnuò tèbié hǎohē", "indo": "Bubur kacang merah buatan Ibu harum, lembut, dan sangat lezat."},
                    {"hanzi": "朋友 拍了拍 我的 肩膀 鼓励 我 别 放弃", "pinyin": "Péngyou pāilepāi wǒde jiānbǎng gǔlì wǒ bié fàngqì", "indo": "Teman menepuk bahu saya dan menyemangati agar tidak menyerah."},
                ],
            },
        ],
    },
    {
        "unitNumber": 262,
        "hskLevel": 6,
        "title": "Bahasa, Retorika, Wacana Formal & Gaya Penulisan",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Bahasa Ibu, Tertulis & Pengantar Singkat",
                "words": [
                    {"hanzi": "母语", "pinyin": "mǔyǔ", "indo": "bahasa ibu"},
                    {"hanzi": "书面", "pinyin": "shūmiàn", "indo": "tertulis / ragam tulisan"},
                    {"hanzi": "简介", "pinyin": "jiǎnjiè", "indo": "profil singkat / sinopsis"},
                ],
                "part1Sentences": [
                    {"hanzi": "除了 母语 之外 她还能 流利 讲 两种 外语", "pinyin": "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ", "indo": "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing."},
                    {"hanzi": "正式 场合的 书面 表达 要 尽量 严谨 规范", "pinyin": "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn", "indo": "Ungkapan tertulis pada acara formal harus rapi dan baku."},
                ],
                "part2Sentences": [
                    {"hanzi": "这本 书 封底 印着 作者 的 个人 简介", "pinyin": "Zhèběn shū fēngdǐ yìnzhe zuòzhě de gèrén jiǎnjiè", "indo": "Di sampul belakang buku ini tercetak profil singkat penulis."},
                    {"hanzi": "请 假条 需要 提交 一份 书面 申请", "pinyin": "Qǐng jiàtiáo xūyào tíjiāo yífèn shūmiàn shēnqǐng", "indo": "Izin cuti memerlukan pengajuan permohonan secara tertulis."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Tatap Muka, Dimensi & Berat Sebelah",
                "words": [
                    {"hanzi": "当面", "pinyin": "dāngmiàn", "indo": "secara langsung / tatap muka"},
                    {"hanzi": "层面", "pinyin": "céngmiàn", "indo": "tingkatan / aspek"},
                    {"hanzi": "片面", "pinyin": "piànmiàn", "indo": "berat sebelah / sepihak"},
                ],
                "part1Sentences": [
                    {"hanzi": "有 重要的 事情 我们 最好 当面 沟通 清楚", "pinyin": "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu", "indo": "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka."},
                    {"hanzi": "看问题 不能 太 片面 要 全面 了解 情况", "pinyin": "Kànwèntí bùnéng tài piànmiàn yào quánmiàn liǎojiě qíngkuàng", "indo": "Melihat masalah tidak boleh sepihak, harus memahami keseluruhan situasi."},
                ],
                "part2Sentences": [
                    {"hanzi": "这个 方案 在 技术 层面 已经 完全 可行", "pinyin": "Zhège fāng'àn zài jìshù céngmiàn yǐjīng wánquán kěxíng", "indo": "Rencana ini dari aspek teknis sudah sepenuhnya dapat dijalankan."},
                    {"hanzi": "明天 我 想 当面 向 你 表达 感谢", "pinyin": "Míngtiān wǒ xiǎng dāngmiàn xiàng nǐ biǎodá gǎnxiè", "indo": "Besok saya ingin mengucapkan terima kasih kepadamu secara langsung."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Jernih, Jelas Tajam & Cerah",
                "words": [
                    {"hanzi": "清", "pinyin": "qīng", "indo": "jernih / jelas"},
                    {"hanzi": "清晰", "pinyin": "qīngxī", "indo": "jelas dan tajam"},
                    {"hanzi": "晴朗", "pinyin": "qínglǎng", "indo": "cerah berawan bersih"},
                ],
                "part1Sentences": [
                    {"hanzi": "山间 小溪 的 泉水 非常 清能 看见 小鱼", "pinyin": "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú", "indo": "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat."},
                    {"hanzi": "这部 新 相机 拍 出来的 照片 非常 清晰", "pinyin": "Zhèbù xīn xiàngjī pāi chūláide zhàopiàn fēicháng qīngxī", "indo": "Foto yang diambil kamera baru ini sangat jelas dan tajam."},
                ],
                "part2Sentences": [
                    {"hanzi": "今天 天气 晴朗 非常 适合 去 郊外 放风筝", "pinyin": "Jīntiān tiānqì qínglǎng fēicháng shìhé qù jiāowài fàngfēngzheng", "indo": "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota."},
                    {"hanzi": "虽然 过去 多年 这段 回忆 依然 很 清晰", "pinyin": "Suīrán guòqù duōnián zhèduàn huíyì yīrán hěn qīngxī", "indo": "Meski sudah bertahun-tahun berlalu, kenangan ini tetap sangat jelas."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menyapu, Mencuci & Alat Tulis",
                "words": [
                    {"hanzi": "清扫", "pinyin": "qīngsǎo", "indo": "menyapu / membersihkan"},
                    {"hanzi": "清洗", "pinyin": "qīngxǐ", "indo": "mencuci bersih"},
                    {"hanzi": "文具", "pinyin": "wénjù", "indo": "alat tulis"},
                ],
                "part1Sentences": [
                    {"hanzi": "每天 清晨 环卫 工人 都 认真 清扫 街道", "pinyin": "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào", "indo": "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti."},
                    {"hanzi": "夏天 使用 空调 前 记得 先 清洗 滤网", "pinyin": "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng", "indo": "Sebelum memakai AC di musim panas, ingat cuci filternya dulu."},
                ],
                "part2Sentences": [
                    {"hanzi": "开学 前 妈妈 带我 去 书店 买新 文具", "pinyin": "Kāixué qián māma dàiwǒ qù shūdiàn mǎixīn wénjù", "indo": "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru."},
                    {"hanzi": "水果 吃 之前 要用 流动 清水 彻底 清洗", "pinyin": "Shuǐguǒ chī zhīqián yàoyòng liúdòng qīngshuǐ chèdǐ qīngxǐ", "indo": "Sebelum dimakan, buah harus dicuci bersih dengan air mengalir."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Perumpamaan, Memanjang & Proporsi",
                "words": [
                    {"hanzi": "比方", "pinyin": "bǐfang", "indo": "perumpamaan / contoh"},
                    {"hanzi": "延伸", "pinyin": "yánshēn", "indo": "memanjang / meluas"},
                    {"hanzi": "占比", "pinyin": "zhànbǐ", "indo": "persentase / proporsi"},
                ],
                "part1Sentences": [
                    {"hanzi": "老师 打了 一个 生动的 比方 解释 这个 原理", "pinyin": "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ", "indo": "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini."},
                    {"hanzi": "这条 滨海 步道 一直 延伸 到 灯塔 脚下", "pinyin": "Zhètiáo bīnhǎi bùdào yìzhí yánshēn dào dēngtǎ jiǎoxià", "indo": "Jalur pejalan kaki tepi pantai ini memanjang hingga kaki mercusuar."},
                ],
                "part2Sentences": [
                    {"hanzi": "清洁 能源 在 城市 用电 中的 占比 越来越高", "pinyin": "Qīngjié néngyuán zài chéngshì yòngdiàn zhōngde zhànbǐ yuèláiyuègāo", "indo": "Persentase energi bersih dalam listrik kota semakin tinggi."},
                    {"hanzi": "地铁 三号线 明年 将向 北 延伸 五 站", "pinyin": "Dìtiě sānhàoxiàn míngnián jiāngxiàng běi yánshēn wǔ zhàn", "indo": "MRT jalur tiga tahun depan akan diperpanjang lima stasiun ke utara."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Bersekolah, Sulit Berat & Wajah",
                "words": [
                    {"hanzi": "念书", "pinyin": "niànshū", "indo": "bersekolah / belajar"},
                    {"hanzi": "艰难", "pinyin": "jiānnán", "indo": "berat dan sulit"},
                    {"hanzi": "面部", "pinyin": "miànbù", "indo": "bagian wajah"},
                ],
                "part1Sentences": [
                    {"hanzi": "弟弟 现在 在 外地 上 大学 念书", "pinyin": "Dìdi xiànzài zài wàidì shàng dàxué niànshū", "indo": "Adik laki-laki sekarang sedang kuliah di luar kota."},
                    {"hanzi": "虽然 创业 初期很 艰难 但 我们 坚持 下来了", "pinyin": "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile", "indo": "Meski awal merintis usaha sangat berat, kami berhasil bertahan."},
                ],
                "part2Sentences": [
                    {"hanzi": "冬天 空气 干燥 要 注意 做好 面部 保湿", "pinyin": "Dōngtiān kōngqì gānzào yào zhùyì zuòhǎo miànbù bǎoshī", "indo": "Udara musim dingin kering, ingat jaga kelembapan kulit wajah."},
                    {"hanzi": "好好 念书 是 改变 未来 最 稳妥的 道路", "pinyin": "Hǎohāo niànshū shì gǎibiàn wèilái zuì wěntuǒde dàolù", "indo": "Belajar dengan giat adalah jalan paling mantap mengubah masa depan."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Tepung Terigu & Batu Bata",
                "words": [
                    {"hanzi": "面粉", "pinyin": "miànfěn", "indo": "tepung terigu"},
                    {"hanzi": "砖", "pinyin": "zhuān", "indo": "batu bata"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 妈妈用 面粉 和 鸡蛋 做了 香甜 松饼", "pinyin": "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng", "indo": "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur."},
                    {"hanzi": "老街 两旁 是用 青砖 砌成 的 传统 民居", "pinyin": "Lǎojiē liǎngpáng shìyòng qīngzhuān qìchéng de chuántǒng mínjū", "indo": "Di kedua sisi jalan tua berdiri rumah tradisional dari batu bata abu-abu."},
                ],
                "part2Sentences": [
                    {"hanzi": "包 饺子 之前 先把 面粉 加水 揉成 面团", "pinyin": "Bāo jiǎozi zhīqián xiānbǎ miànfěn jiāshuǐ róuchéng miàntuán", "indo": "Sebelum membuat pangsit, uleni tepung terigu dengan air menjadi adonan."},
                    {"hanzi": "这座 百年 红砖 建筑 如今 成了 网红 书店", "pinyin": "Zhèzuò bǎinián hóngzhuān jiànzhù rújīn chéngle wǎnghóng shūdiàn", "indo": "Bangunan bata merah berusia seratus tahun ini kini menjadi toko buku populer."},
                ],
            },
        ],
    },
    {
        "unitNumber": 263,
        "hskLevel": 6,
        "title": "Arsitektur Klasik, Museum, Perpustakaan & Pariwisata Budaya",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Klasik, Istana & Warisan Budaya",
                "words": [
                    {"hanzi": "古典", "pinyin": "gǔdiǎn", "indo": "klasik"},
                    {"hanzi": "宫", "pinyin": "gōng", "indo": "istana"},
                    {"hanzi": "遗产", "pinyin": "yíchǎn", "indo": "warisan budaya"},
                ],
                "part1Sentences": [
                    {"hanzi": "周末 我 喜欢 在家 泡杯茶 听 古典 音乐", "pinyin": "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè", "indo": "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah."},
                    {"hanzi": "长城是 全人类 共同 珍视 的 世界 文化 遗产", "pinyin": "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn", "indo": "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia."},
                ],
                "part2Sentences": [
                    {"hanzi": "去 北京 旅游 一定要 参观 宏伟的 故 宫", "pinyin": "Qù Běijīng lǚyóu yídìngyào cānguān hóngwěide Gù gōng", "indo": "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah."},
                    {"hanzi": "苏州 园林 充满了 浓厚的 古典 建筑 韵味", "pinyin": "Sūzhōu yuánlín chōngmǎnle nónghòude gǔdiǎn jiànzhù yùnwèi", "indo": "Taman Suzhou penuh dengan pesona arsitektur klasik."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Berwisata, Perjalanan & Di Jalan",
                "words": [
                    {"hanzi": "出游", "pinyin": "chūyóu", "indo": "bepergian wisata"},
                    {"hanzi": "旅程", "pinyin": "lǚchéng", "indo": "perjalanan wisata"},
                    {"hanzi": "旅途", "pinyin": "lǚtú", "indo": "dalam perjalanan"},
                ],
                "part1Sentences": [
                    {"hanzi": "春天 暖和了 全家人 打算 周末 开车 出游", "pinyin": "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu", "indo": "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan."},
                    {"hanzi": "祝 你 这次 云南 之行 旅途 平安 愉快", "pinyin": "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài", "indo": "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan."},
                ],
                "part2Sentences": [
                    {"hanzi": "这趟 为期 一周 的 丝绸之路 旅程 令人 难忘", "pinyin": "Zhètàng wéiqī yìzhōu de Sīchóuzhīlù lǚchéng lìngrén nánwàng", "indo": "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan."},
                    {"hanzi": "旅途中 结识 的新 朋友 让 旅程 更 精彩", "pinyin": "Lǚtúzhōng jiéshí dexīn péngyou ràng lǚchéng gèng jīngcǎi", "indo": "Teman baru yang dikenal di perjalanan membuat wisata makin berkesan."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Pameran Besar, Membangun & Mendiskusikan",
                "words": [
                    {"hanzi": "博览会", "pinyin": "bólǎnhuì", "indo": "ekspo / pameran besar"},
                    {"hanzi": "创建", "pinyin": "chuàngjiàn", "indo": "membangun / membuat"},
                    {"hanzi": "探讨", "pinyin": "tàntǎo", "indo": "membahas mendalam"},
                ],
                "part1Sentences": [
                    {"hanzi": "今年 的 国际 图书 博览会 吸引了 许多 读者", "pinyin": "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě", "indo": "Pameran buku internasional tahun ini menarik sangat banyak pembaca."},
                    {"hanzi": "我们在 手机 上 创建 了 一个 旅游 聊天群", "pinyin": "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún", "indo": "Kami membuat sebuah grup obrolan wisata di ponsel."},
                ],
                "part2Sentences": [
                    {"hanzi": "大家 围坐 在一起 热烈 探讨 环保 新 办法", "pinyin": "Dàjiā wéizuò zàiyìqǐ rèliè tàntǎo huánbǎo xīn bànfǎ", "indo": "Semua duduk melingkar membahas cara baru menjaga lingkungan."},
                    {"hanzi": "这座 城市 正在 积极 创建 绿色 宜居 社区", "pinyin": "Zhèzuò chéngshì zhèngzài jījí chuàngjiàn lǜsè yíjū shèqū", "indo": "Kota ini sedang aktif membangun lingkungan hijau yang nyaman ditinggali."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Menyederhanakan, Memperkuat & Mencari",
                "words": [
                    {"hanzi": "简化", "pinyin": "jiǎnhuà", "indo": "menyederhanakan"},
                    {"hanzi": "强化", "pinyin": "qiánghuà", "indo": "memperkuat / mengintensifkan"},
                    {"hanzi": "寻求", "pinyin": "xúnqiú", "indo": "mencari (solusi/bantuan)"},
                ],
                "part1Sentences": [
                    {"hanzi": "办事 流程 简化 以后 群众 省了 很多 时间", "pinyin": "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān", "indo": "Setelah prosedur disederhanakan, warga menghemat banyak waktu."},
                    {"hanzi": "考前 这两周 我 打算 重点 强化 听力 训练", "pinyin": "Kǎoqián zhèliǎngzhōu wǒ dǎsuàn zhòngdiǎn qiánghuà tīnglì xùnliàn", "indo": "Dua minggu sebelum ujian saya ingin memperkuat latihan mendengar."},
                ],
                "part2Sentences": [
                    {"hanzi": "遇到 解决 不了的 难题 及时 寻求 团队 帮助", "pinyin": "Yùdào jiějué bùliǎode nántí jíshí xúnqiú tuánduì bāngzhù", "indo": "Saat menemui masalah sulit, segera cari bantuan tim."},
                    {"hanzi": "日常 锻炼 可以 强化 心肺 功能 增强 体质", "pinyin": "Rìcháng duànliàn kěyǐ qiánghuà xīnfèi gōngnéng zēngqiáng tǐzhì", "indo": "Olahraga rutin dapat memperkuat fungsi jantung paru dan kebugaran."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Terpaksa, Bagaikan & Menempel",
                "words": [
                    {"hanzi": "被迫", "pinyin": "bèipò", "indo": "terpaksa"},
                    {"hanzi": "犹如", "pinyin": "yóurú", "indo": "bagaikan / seperti"},
                    {"hanzi": "粘贴", "pinyin": "zhāntiē", "indo": "menempel / paste"},
                ],
                "part1Sentences": [
                    {"hanzi": "由于 大雾 封路 户外 活动 被迫 临时 取消", "pinyin": "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo", "indo": "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan."},
                    {"hanzi": "平静 的 湖面 犹如 一面 巨大的 镜子", "pinyin": "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi", "indo": "Permukaan danau yang tenang bagaikan sebuah cermin raksasa."},
                ],
                "part2Sentences": [
                    {"hanzi": "把这段 文字 复制 后 粘贴 到 文档 里", "pinyin": "Bǎzhèduàn wénzì fùzhì hòu zhāntiē dào wéndàng lǐ", "indo": "Salin paragraf ini lalu tempelkan ke dalam dokumen."},
                    {"hanzi": "春风 吹过 满山 桃花 犹如 粉色的 云霞", "pinyin": "Chūnfēng chuīguò mǎnshān táohuā yóurú fěnsède yúnxiá", "indo": "Angin semi bertiup, bunga persik di bukit bagaikan awan merah muda."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Lorong Gedung, Harta Benda & Mendayung",
                "words": [
                    {"hanzi": "楼道", "pinyin": "lóudào", "indo": "lorong tangga gedung"},
                    {"hanzi": "财物", "pinyin": "cáiwù", "indo": "barang berharga / harta"},
                    {"hanzi": "划", "pinyin": "huá", "indo": "mendayung / menggesek"},
                ],
                "part1Sentences": [
                    {"hanzi": "请 保持 公共 楼道 畅通 不要 堆放 杂物", "pinyin": "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù", "indo": "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang."},
                    {"hanzi": "人多 拥挤 时 请 看管好 随身 贵重 财物", "pinyin": "Rénduō yōngjǐ shí qǐng kānguǎnhǎo suíshēn guìzhòng cáiwù", "indo": "Saat berada di keramaian, jaga baik-baik barang berharga Anda."},
                ],
                "part2Sentences": [
                    {"hanzi": "周末 我们 去 北海 公园 租条 小船 划船", "pinyin": "Zhōumò wǒmen qù Běihǎi gōngyuán zūtiáo xiǎochuán huáchuán", "indo": "Akhir pekan kami menyewa perahu kecil untuk mendayung di Taman Beihai."},
                    {"hanzi": "离开 房间 前请 确认 个人 财物 无 遗漏", "pinyin": "Líkāi fángjiān qiánqǐng quèrèn gèrén cáiwù wú yílòu", "indo": "Sebelum meninggalkan kamar, pastikan tidak ada barang berharga tertinggal."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Pedang & Tanaman Ladang",
                "words": [
                    {"hanzi": "剑", "pinyin": "jiàn", "indo": "pedang"},
                    {"hanzi": "庄稼", "pinyin": "zhuāngjia", "indo": "tanaman pangan / ladang"},
                ],
                "part1Sentences": [
                    {"hanzi": "每天 清晨 公园 里有 老人 练习 太极 剑", "pinyin": "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn", "indo": "Setiap pagi di taman ada lansia yang berlatih pedang tai chi."},
                    {"hanzi": "这场 及时雨 让 田里 的 庄稼 长势 更好", "pinyin": "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo", "indo": "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur."},
                ],
                "part2Sentences": [
                    {"hanzi": "秋天 到了 农田 里 的 庄稼 迎来 大丰收", "pinyin": "Qiūtiān dàole nóngtián lǐ de zhuāngjia yínglái dàfēngshōu", "indo": "Musim gugur tiba, tanaman di ladang menyambut panen raya."},
                    {"hanzi": "这把 古代 青铜 宝剑 保存 得 非常 完好", "pinyin": "Zhèbǎ gǔdài qīngtóng bǎojiàn bǎocún de fēicháng wánhǎo", "indo": "Pedang perunggu kuno ini masih terawat dengan sangat baik."},
                ],
            },
        ],
    },
    {
        "unitNumber": 264,
        "hskLevel": 6,
        "title": "Agama, Mitologi, Spiritualitas & Kearifan Timur",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Jiwa, Keyakinan & Ajaib",
                "words": [
                    {"hanzi": "心灵", "pinyin": "xīnlíng", "indo": "jiwa / batin"},
                    {"hanzi": "信念", "pinyin": "xìnniàn", "indo": "keyakinan teguh"},
                    {"hanzi": "神奇", "pinyin": "shénqí", "indo": "ajaib / menakjubkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "阅读 好书 能够 滋养 心灵 带来 内心 平静", "pinyin": "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng", "indo": "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan."},
                    {"hanzi": "正是 坚定的 信念 支撑 他 走过 艰难 岁月", "pinyin": "Zhèngshì jiāndìngde xìnniàn zhīchēng tā zǒuguò jiānnán suìyuè", "indo": "Keyakinan teguhlah yang menopangnya melewati masa-masa sulit."},
                ],
                "part2Sentences": [
                    {"hanzi": "大自然的 变化 真是 既 美丽 又 神奇", "pinyin": "Dàzìránde biànhuà zhēnshì jì měilì yòu shénqí", "indo": "Keajaiban alam sungguh indah sekaligus menakjubkan."},
                    {"hanzi": "只要 心里 有 信念 再大的 困难 也能 克服", "pinyin": "Zhǐyào xīnlǐ yǒu xìnniàn zàidàde kùnnan yěnéng kèfú", "indo": "Asal ada keyakinan di hati, kesulitan sebesar apa pun bisa diatasi."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Dongeng, Turun-Temurun & Dewa/Luar Biasa",
                "words": [
                    {"hanzi": "童话", "pinyin": "tónghuà", "indo": "cerita dongeng"},
                    {"hanzi": "相传", "pinyin": "xiāngchuán", "indo": "menurut legenda turun-temurun"},
                    {"hanzi": "神", "pinyin": "shén", "indo": "dewa / semangat / luar biasa"},
                ],
                "part1Sentences": [
                    {"hanzi": "下雪 后的 小镇 美得 像 童话 世界 一样", "pinyin": "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng", "indo": "Setelah turun salju, kota kecil itu indah seperti dunia dongeng."},
                    {"hanzi": "相传 这棵 千年 古树 是 当地 居民 种下的", "pinyin": "Xiāngchuán zhèkē qiānnián gǔshù shì dāngdì jūmín zhòngxiàde", "indo": "Menurut cerita turun-temurun, pohon kuno ini ditanam warga setempat."},
                ],
                "part2Sentences": [
                    {"hanzi": "中国 古代 神 话 故事 充满了 丰富 想象力", "pinyin": "Zhōngguó gǔdài shén huà gùshi chōngmǎnle fēngfù xiǎngxiànglì", "indo": "Kisah mitologi kuno Tiongkok penuh dengan imajinasi yang kaya."},
                    {"hanzi": "爸爸 每天 晚上 都给 孩子 讲 童话 故事", "pinyin": "Bàba měitiān wǎnshang dōugěi háizi jiǎng tónghuà gùshi", "indo": "Ayah setiap malam membacakan cerita dongeng untuk anak."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Mengajarkan, Menjelaskan & Pelajaran Hidup",
                "words": [
                    {"hanzi": "传授", "pinyin": "chuánshòu", "indo": "mewariskan ilmu / mengajarkan"},
                    {"hanzi": "解说", "pinyin": "jiěshuō", "indo": "komentator / menjelaskan"},
                    {"hanzi": "教训", "pinyin": "jiàoxùn", "indo": "pelajaran berharga"},
                ],
                "part1Sentences": [
                    {"hanzi": "老 师傅 毫无保留 地把 手艺 传授 给 徒弟", "pinyin": "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì", "indo": "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun."},
                    {"hanzi": "这位 体育 解说员 的 现场 解说 非常 专业", "pinyin": "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè", "indo": "Ulasan langsung komentator olahraga ini sangat profesional."},
                ],
                "part2Sentences": [
                    {"hanzi": "我们要 从 这次 失误 中 认真 吸取 教训", "pinyin": "Wǒmenyào cóng zhècì shīwù zhōng rènzhēn xīqǔ jiàoxùn", "indo": "Kita harus mengambil pelajaran berharga dari kesalahan kali ini."},
                    {"hanzi": "老师 耐心 传授给 我们 很多 实用 学习 方法", "pinyin": "Lǎoshī nàixīn chuánshòugěi wǒmen hěnduō shíyòng xuéxí fāngfǎ", "indo": "Guru dengan sabar mengajarkan banyak metode belajar praktis kepada kami."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Dialek, Daerah & Mikrofon",
                "words": [
                    {"hanzi": "方言", "pinyin": "fāngyán", "indo": "bahasa daerah / dialek"},
                    {"hanzi": "地方", "pinyin": "dìfāng", "indo": "daerah / tempat"},
                    {"hanzi": "话筒", "pinyin": "huàtǒng", "indo": "mikrofon"},
                ],
                "part1Sentences": [
                    {"hanzi": "虽然 各省 方言 不同 但 大家都 说 普通话", "pinyin": "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà", "indo": "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku."},
                    {"hanzi": "我很 喜欢 品尝 不同 地方 的 特色 小吃", "pinyin": "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī", "indo": "Saya sangat suka mencicipi jajanan khas dari berbagai daerah."},
                ],
                "part2Sentences": [
                    {"hanzi": "主持人 拿起 话筒 宣布 晚会 正式 开始", "pinyin": "Zhǔchírén náqǐ huàtǒng xuānbù wǎnhuì zhèngshì kāishǐ", "indo": "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai."},
                    {"hanzi": "请 试一下 这个 话筒 看看 声音 够不够 大", "pinyin": "Qǐng shìyíxià zhège huàtǒng kànkan shēngyīn gòubúgòu dà", "indo": "Silakan coba mikrofon ini untuk mengecek apakah suaranya cukup keras."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Menengadah, Jejak Kaki & Menikah",
                "words": [
                    {"hanzi": "仰", "pinyin": "yǎng", "indo": "menengadah / melihat ke atas"},
                    {"hanzi": "脚印", "pinyin": "jiǎoyìn", "indo": "jejak kaki"},
                    {"hanzi": "嫁", "pinyin": "jià", "indo": "menikah (bagi wanita)"},
                ],
                "part1Sentences": [
                    {"hanzi": "夜晚 我们 躺在 草地 上仰 望 满天 繁星", "pinyin": "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng", "indo": "Malam hari kami berbaring di rumput menengadah memandang bintang."},
                    {"hanzi": "海边 湿润的 沙滩 上 留下了 一串 脚印", "pinyin": "Hǎibiān shīrùnde shātān shàng liúxiàle yíchuàn jiǎoyìn", "indo": "Di pasir pantai yang basah tertinggal serangkaian jejak kaki."},
                ],
                "part2Sentences": [
                    {"hanzi": "表姐 去年嫁 给了 一位 温柔 体贴 的 医生", "pinyin": "Biǎojiě qùniánjià gěile yíwèi wēnróu tǐtiē de yīshēng", "indo": "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut."},
                    {"hanzi": "成长 要 一步 一个 脚印 踏踏实实 往前走", "pinyin": "Chéngzhǎng yào yíbù yígè jiǎoyìn tātāshíshí wǎngqiánzǒu", "indo": "Bertumbuh harus selangkah demi selangkah dengan mantap maju ke depan."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Berlipat Ganda, Persegi & Pusing",
                "words": [
                    {"hanzi": "倍增", "pinyin": "bèizēng", "indo": "meningkat berlipat ganda"},
                    {"hanzi": "平方", "pinyin": "píngfāng", "indo": "persegi / kuadrat"},
                    {"hanzi": "晕", "pinyin": "yūn", "indo": "pusing / pening"},
                ],
                "part1Sentences": [
                    {"hanzi": "看到 大家 的 支持 我 顿时 信心 倍增", "pinyin": "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng", "indo": "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda."},
                    {"hanzi": "这套 两室一厅 的 房子 大概 八十 平方", "pinyin": "Zhètào liǎngshìyìtīng de fángzi dàgài bāshí píngfāng", "indo": "Apartemen dua kamar ini luasnya sekitar delapan puluh meter persegi."},
                ],
                "part2Sentences": [
                    {"hanzi": "昨晚没 睡好 今天 早上 起来 头 有点 晕", "pinyin": "Zuówǎnméi shuìhǎo jīntiān zǎoshang qǐlái tóu yǒudiǎn yūn", "indo": "Semalam kurang tidur, pagi ini bangun kepala terasa agak pusing."},
                    {"hanzi": "喝杯 温水 坐下来 休息 一会儿 就不 晕 了", "pinyin": "Hēbēi wēnshuǐ zuòxiàlái xiūxi yíhuìr jiùbù yūn le", "indo": "Minum segelas air hangat dan duduk istirahat sebentar nanti tidak pusing lagi."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Alkohol Medis & Warna Cokelat",
                "words": [
                    {"hanzi": "酒精", "pinyin": "jiǔjīng", "indo": "alkohol / antiseptik"},
                    {"hanzi": "棕色", "pinyin": "zōngsè", "indo": "warna cokelat"},
                ],
                "part1Sentences": [
                    {"hanzi": "外出 吃饭 前用 酒精 湿巾 擦擦 手更 卫生", "pinyin": "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng", "indo": "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis."},
                    {"hanzi": "我买了 一双 棕色 的 秋季 短靴 很 百搭", "pinyin": "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā", "indo": "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan."},
                ],
                "part2Sentences": [
                    {"hanzi": "客厅 这张 棕色 皮沙发 坐着 非常 柔软 舒适", "pinyin": "Kètīng zhèzhāng zōngsè píshāfā zuòzhe fēicháng róuruǎn shūshì", "indo": "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman."},
                    {"hanzi": "家里 药箱 常备 医用 酒精 和 创可贴", "pinyin": "Jiālǐ yàoxiāng chángbèi yīyòng jiǔjīng hé chuāngkětiē", "indo": "Kotak obat di rumah selalu sedia alkohol medis dan plester luka."},
                ],
            },
        ],
    },
    {
        "unitNumber": 265,
        "hskLevel": 6,
        "title": "Pertukaran Budaya, Globalisasi & Identitas Bangsa",
        "stages": [
            {
                "stageNumber": 1,
                "stageTitle": "Mewariskan, Meneruskan & Mengambil Pelajaran",
                "words": [
                    {"hanzi": "传承", "pinyin": "chuánchéng", "indo": "melestarikan & meneruskan"},
                    {"hanzi": "继承", "pinyin": "jìchéng", "indo": "mewarisi"},
                    {"hanzi": "借鉴", "pinyin": "jièjiàn", "indo": "belajar dari pengalaman lain"},
                ],
                "part1Sentences": [
                    {"hanzi": "年轻 一代 正在 用新 方式 传承 传统 文化", "pinyin": "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà", "indo": "Generasi muda sedang melestarikan budaya tradisional dengan cara baru."},
                    {"hanzi": "我们可以 借鉴 别人 的 成功 经验 少走 弯路", "pinyin": "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù", "indo": "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain."},
                ],
                "part2Sentences": [
                    {"hanzi": "儿子 继承 了 父亲 经营 多年的 老茶馆", "pinyin": "Érzi jìchéng le fùqīn jīngyíng duōniánde lǎocháguǎn", "indo": "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun."},
                    {"hanzi": "这项 手工 技艺 已经 传承 了 两百 多年", "pinyin": "Zhèxiàng shǒugōng jìyì yǐjīng chuánchéng le liǎngbǎi duōnián", "indo": "Kerajinan tangan ini sudah diwariskan lebih dari dua ratus tahun."},
                ],
            },
            {
                "stageNumber": 2,
                "stageTitle": "Beragam, Berpadu & Membaur",
                "words": [
                    {"hanzi": "多元", "pinyin": "duōyuán", "indo": "beragam / multikultural"},
                    {"hanzi": "融合", "pinyin": "rónghé", "indo": "berpadu / melebur"},
                    {"hanzi": "融入", "pinyin": "róngrù", "indo": "berbaur / menyatu dengan"},
                ],
                "part1Sentences": [
                    {"hanzi": "这座 国际化 都市 拥有 非常 多元的 饮食 文化", "pinyin": "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà", "indo": "Kota internasional ini memiliki budaya kuliner yang sangat beragam."},
                    {"hanzi": "这首 音乐 巧妙 融合了 传统 民乐和 流行 元素", "pinyin": "Zhèshǒu yīnyuè qiǎomiào rónghéle chuántǒng mínyuèhé liúxíng yuánsù", "indo": "Musik ini memadukan musik rakyat tradisional dan unsur pop dengan apik."},
                ],
                "part2Sentences": [
                    {"hanzi": "他 性格 热情 很快就 融入 了 新 集体", "pinyin": "Tā xìnggé rèqíng hěnkuàijiù róngrù le xīn jítǐ", "indo": "Dia berkepribadian hangat sehingga cepat berbaur dengan tim baru."},
                    {"hanzi": "出国 留学时 积极 参加 社团 能 更快 融入", "pinyin": "Chūguó liúxuéshí jījí cānjiā shètuán néng gèngkuài róngrù", "indo": "Saat kuliah di luar negeri, aktif di klub membantu lebih cepat berbaur."},
                ],
            },
            {
                "stageNumber": 3,
                "stageTitle": "Berjanji, Sepakat Transaksi & Kelas Satu",
                "words": [
                    {"hanzi": "承诺", "pinyin": "chéngnuò", "indo": "berjanji / komitmen"},
                    {"hanzi": "成交", "pinyin": "chéngjiāo", "indo": "sepakat transaksi / deal"},
                    {"hanzi": "一流", "pinyin": "yīliú", "indo": "kelas satu / terbaik"},
                ],
                "part1Sentences": [
                    {"hanzi": "既然 对 朋友 做出了 承诺 就 一定要 做到", "pinyin": "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào", "indo": "Jika sudah berjanji kepada teman, harus benar-benar ditepati."},
                    {"hanzi": "双方 谈妥 价格 后 痛快地 握手 成交 了", "pinyin": "Shuāngfāng tántuǒ jiàgé hòu tòngkuàide wòshǒu chéngjiāo le", "indo": "Setelah sepakat harga, kedua pihak berjabat tangan menyepakati transaksi."},
                ],
                "part2Sentences": [
                    {"hanzi": "这家 医院的 医疗 设备和 服务 都是 一流 的", "pinyin": "Zhèjiā yīyuànde yīliáo shèbèihé fúwù dōushì yīliú de", "indo": "Peralatan medis dan layanan rumah sakit ini semuanya kelas satu."},
                    {"hanzi": "商家 承诺 七天 无理由 退换货 很 有 保障", "pinyin": "Shāngjiā chéngnuò qītiān wúlǐyóu tuìhuànhuò hěn yǒu bǎozhàng", "indo": "Penjual menjanjikan pengembalian tujuh hari tanpa syarat, sangat terjamin."},
                ],
            },
            {
                "stageNumber": 4,
                "stageTitle": "Homestay, Koridor & Meneruskan Barang",
                "words": [
                    {"hanzi": "民宿", "pinyin": "mínsù", "indo": "penginapan homestay"},
                    {"hanzi": "走廊", "pinyin": "zǒuláng", "indo": "koridor / selasar"},
                    {"hanzi": "转交", "pinyin": "zhuǎnjiāo", "indo": "meneruskan / menitipkan"},
                ],
                "part1Sentences": [
                    {"hanzi": "去 古镇 旅游 我更 喜欢 住 温馨的 民宿", "pinyin": "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù", "indo": "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat."},
                    {"hanzi": "请帮 我把 这份 文件 转交 给 财务部 王姐", "pinyin": "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě", "indo": "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan."},
                ],
                "part2Sentences": [
                    {"hanzi": "教学楼 的 走廊 墙壁 上 挂满了 学生 画作", "pinyin": "Jiàoxuélóu de zǒuláng qiángbì shàng guàmǎnle xuésheng huàzuò", "indo": "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa."},
                    {"hanzi": "这家 海边 民宿 推开 窗户 就能 看见 大海", "pinyin": "Zhèjiā hǎibiān mínsù tuīkāi chuānghu jiùnéng kànjiàn dàhǎi", "indo": "Homestay tepi pantai ini begitu buka jendela langsung terlihat laut."},
                ],
            },
            {
                "stageNumber": 5,
                "stageTitle": "Alam Terbuka, Liar & Aliran Air",
                "words": [
                    {"hanzi": "野外", "pinyin": "yěwài", "indo": "alam terbuka / luar ruang"},
                    {"hanzi": "野", "pinyin": "yě", "indo": "liar / alam bebas"},
                    {"hanzi": "水流", "pinyin": "shuǐliú", "indo": "aliran air"},
                ],
                "part1Sentences": [
                    {"hanzi": "春天去 野外 露营 呼吸 新鲜 空气 真 惬意", "pinyin": "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì", "indo": "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat."},
                    {"hanzi": "山坡 上 开满了 各种 五颜六色的 野 花", "pinyin": "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā", "indo": "Di lereng bukit bermekaran berbagai bunga liar warna-warni."},
                ],
                "part2Sentences": [
                    {"hanzi": "山谷 里 这条 小河 水流 清澈 而 湍急", "pinyin": "Shāngǔ lǐ zhètiáo xiǎohé shuǐliú qīngchè ér tuānjí", "indo": "Sungai kecil di lembah ini aliran airnya jernih dan deras."},
                    {"hanzi": "野外 徒步 时 一定要 穿 防滑的 登山鞋", "pinyin": "Yěwài túbù shí yídìngyào chuān fánghuáde dēngshānxié", "indo": "Saat mendaki di alam terbuka, wajib memakai sepatu gunung antiselip."},
                ],
            },
            {
                "stageNumber": 6,
                "stageTitle": "Jelas-Jelas, Bisbol & Yuanxiao",
                "words": [
                    {"hanzi": "明明", "pinyin": "míngmíng", "indo": "jelas-jelas / padahal"},
                    {"hanzi": "棒球", "pinyin": "bàngqiú", "indo": "bisbol"},
                    {"hanzi": "元宵", "pinyin": "yuánxiāo", "indo": "onde manis / Cap Go Meh"},
                ],
                "part1Sentences": [
                    {"hanzi": "钥匙 明明 放在 桌上 怎么 突然 找不到了", "pinyin": "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole", "indo": "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?"},
                    {"hanzi": "弟弟 戴着 一顶 帅气的 蓝色 棒球帽", "pinyin": "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào", "indo": "Adik memakai sebuah topi bisbol biru yang keren."},
                ],
                "part2Sentences": [
                    {"hanzi": "元宵节 晚上 全家人 一起 煮 黑芝麻 元宵 吃", "pinyin": "Yuánxiāojié wǎnshang quánjiārén yìqǐ zhǔ hēizhīma yuánxiāo chī", "indo": "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama."},
                    {"hanzi": "周末 公园 草坪 上有 年轻人 在 打 棒球", "pinyin": "Zhōumò gōngyuán cǎopíng shàngyǒu niánqīngrén zài dǎ bàngqiú", "indo": "Akhir pekan di lapangan rumput taman ada anak muda bermain bisbol."},
                ],
            },
            {
                "stageNumber": 7,
                "stageTitle": "Tulang Leher & Mabuk Kendaraan",
                "words": [
                    {"hanzi": "颈椎", "pinyin": "jǐngzhuī", "indo": "tulang leher (serviks)"},
                    {"hanzi": "晕车", "pinyin": "yùnchē", "indo": "mabuk darat / kendaraan"},
                ],
                "part1Sentences": [
                    {"hanzi": "长时间 低头 看 手机 很 容易 伤害 颈椎", "pinyin": "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī", "indo": "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher."},
                    {"hanzi": "坐长途 大巴 如果 容易 晕车 可以 坐 前排", "pinyin": "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái", "indo": "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan."},
                ],
                "part2Sentences": [
                    {"hanzi": "工作 一小时 记得 抬头 放松 一下 颈椎", "pinyin": "Gōngzuò yìxiǎoshí jìde táitóu fàngsōng yíxià jǐngzhuī", "indo": "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher."},
                    {"hanzi": "在 车上 看书 很容易 引起 头晕 和 晕车", "pinyin": "Zài chēshàng kànshū hěnróngyì yǐnqǐ tóuyūn hé yùnchē", "indo": "Membaca buku di dalam mobil sangat mudah memicu pusing dan mabuk darat."},
                ],
            },
        ],
    },
]


def main():
    total_files = 0
    unit_blocks = []
    for ch in CHAPTERS_BATCH7:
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

    print(f"Done! Wrote {total_files} stage files + appended Bab 261-265 to Hsk6UnitsDataPart2.kt (700 questions).")


if __name__ == "__main__":
    main()
