package com.example.chineselearning.data.repository

import androidx.annotation.DrawableRes
import com.example.chineselearning.R

data class RoleplayChoice(
    val id: String,
    val hanzi: String,
    val pinyin: String,
    val translation: String,
    val isCorrect: Boolean,
    val feedback: String
)

data class ImmersionTurn(
    val id: String,
    val speakerName: String,
    val speakerHanzi: String,
    val speakerPinyin: String,
    val speakerTranslation: String,
    val learnerPrompt: String,
    val choices: List<RoleplayChoice>
)

data class ImmersionScenario(
    val id: String,
    val title: String,
    val titleHanzi: String,
    val titlePinyin: String,
    val hskLevel: String,
    val category: String,
    val setting: String,
    val xpReward: Int,
    @param:DrawableRes val illustrationRes: Int,
    val turns: List<ImmersionTurn>
)

object ImmersionScenariosRepository {
    val scenarios: List<ImmersionScenario> = listOf(
        ImmersionScenario(
            id = "imersi_01_restaurant",
            title = "Memesan Makanan di Restoran",
            titleHanzi = "在餐厅点菜",
            titlePinyin = "Zài cāntīng diǎncài",
            hskLevel = "HSK 1",
            category = "Kuliner",
            setting = "Restoran Mi Hangat di Beijing",
            xpReward = 35,
            illustrationRes = R.drawable.art_food_noodles,
            turns = listOf(
                ImmersionTurn(
                    id = "r1_t1",
                    speakerName = "Pelayan",
                    speakerHanzi = "您好！欢迎光临，请问您想吃什么？",
                    speakerPinyin = "Nín hǎo! Huānyíng guānglín, qǐngwèn nín xiǎng chī shénme?",
                    speakerTranslation = "Halo! Selamat datang, permisi Anda ingin makan apa?",
                    learnerPrompt = "Pesan semangkuk mi yang enak dengan sopan.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "r1_t1_a",
                            hanzi = "你好，我要一碗面条。",
                            pinyin = "Nǐ hǎo, wǒ yào yì wǎn miàntiáo.",
                            translation = "Halo, saya mau semangkuk mi.",
                            isCorrect = true,
                            feedback = "Tepat! Pola '我要 + satuan + makanan' adalah cara paling alami memesan makanan."
                        ),
                        RoleplayChoice(
                            id = "r1_t1_b",
                            hanzi = "现在是上午八点。",
                            pinyin = "Xiànzài shì shàngwǔ bā diǎn.",
                            translation = "Sekarang pukul delapan pagi.",
                            isCorrect = false,
                            feedback = "Kurang tepat — kalimat ini menyatakan waktu, bukan memesan makanan."
                        ),
                        RoleplayChoice(
                            id = "r1_t1_c",
                            hanzi = "我去学校看书。",
                            pinyin = "Wǒ qù xuéxiào kànshū.",
                            translation = "Saya pergi ke sekolah membaca buku.",
                            isCorrect = false,
                            feedback = "Kurang tepat — pelayan menanyakan menu yang ingin kamu pesan."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "r1_t2",
                    speakerName = "Pelayan",
                    speakerHanzi = "好的，一碗面条。您想喝点儿什么？",
                    speakerPinyin = "Hǎo de, yì wǎn miàntiáo. Nín xiǎng hē diǎnr shénme?",
                    speakerTranslation = "Baik, semangkuk mi. Anda ingin minum sesuatu?",
                    learnerPrompt = "Pesan secangkir teh hangat.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "r1_t2_a",
                            hanzi = "请给我一杯热茶，谢谢。",
                            pinyin = "Qǐng gěi wǒ yì bēi rè chá, xièxie.",
                            translation = "Tolong beri saya secangkir teh hangat, terima kasih.",
                            isCorrect = true,
                            feedback = "Bagus sekali! '请给我一杯热茶' sopan dan tepat untuk memesan minuman."
                        ),
                        RoleplayChoice(
                            id = "r1_t2_b",
                            hanzi = "今天天气非常冷。",
                            pinyin = "Jīntiān tiānqì fēicháng lěng.",
                            translation = "Cuaca hari ini sangat dingin.",
                            isCorrect = false,
                            feedback = "Kurang tepat — pilih kalimat yang menyebutkan minuman."
                        ),
                        RoleplayChoice(
                            id = "r1_t2_c",
                            hanzi = "这件衣服很大。",
                            pinyin = "Zhè jiàn yīfu hěn dà.",
                            translation = "Baju ini sangat besar.",
                            isCorrect = false,
                            feedback = "Kurang tepat — ini tentang pakaian, bukan minuman."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "r1_t3",
                    speakerName = "Pelayan",
                    speakerHanzi = "您的面条和热茶都好了，请慢用！一共三十五元。",
                    speakerPinyin = "Nín de miàntiáo hé rè chá dōu hǎo le, qǐng mànyòng! Yígòng sānshíwǔ yuán.",
                    speakerTranslation = "Mi dan teh hangat Anda sudah siap, selamat menikmati! Totalnya 35 yuan.",
                    learnerPrompt = "Ucapkan terima kasih dan sampaikan bahwa kamu akan membayarnya.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "r1_t3_a",
                            hanzi = "谢谢！真好吃，我用手机付款。",
                            pinyin = "Xièxie! Zhēn hǎochī, wǒ yòng shǒujī fùkuǎn.",
                            translation = "Terima kasih! Sangat enak, saya bayar pakai ponsel.",
                            isCorrect = true,
                            feedback = "Sempurna! Pembayaran via ponsel (手机付款) sangat umum di Tiongkok."
                        ),
                        RoleplayChoice(
                            id = "r1_t3_b",
                            hanzi = "明天我要去医院。",
                            pinyin = "Míngtiān wǒ yào qù yīyuàn.",
                            translation = "Besok saya harus pergi ke rumah sakit.",
                            isCorrect = false,
                            feedback = "Kurang tepat — respon yang sesuai adalah berterima kasih dan membayar."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_02_neighbor",
            title = "Sapaan & Perkenalan Tetangga Baru",
            titleHanzi = "认识新邻居",
            titlePinyin = "Rènshi xīn línjū",
            hskLevel = "HSK 1",
            category = "Sosial",
            setting = "Koridor Apartemen Pagi Hari",
            xpReward = 35,
            illustrationRes = R.drawable.art_rel_neighbor,
            turns = listOf(
                ImmersionTurn(
                    id = "n2_t1",
                    speakerName = "Tetangga",
                    speakerHanzi = "早上好！你是刚搬来的新邻居吗？",
                    speakerPinyin = "Zǎoshang hǎo! Nǐ shì gāng bān lái de xīn línjū ma?",
                    speakerTranslation = "Selamat pagi! Apakah kamu tetangga baru yang baru pindah?",
                    learnerPrompt = "Balas sapaan pagi dan konfirmasi bahwa kamu baru pindah.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "n2_t1_a",
                            hanzi = "早上好！是的，我昨天刚搬来。",
                            pinyin = "Zǎoshang hǎo! Shì de, wǒ zuótiān gāng bān lái.",
                            translation = "Selamat pagi! Betul, saya baru pindah kemarin.",
                            isCorrect = true,
                            feedback = "Ramah dan natural! '昨天刚搬来' artinya baru saja pindah kemarin."
                        ),
                        RoleplayChoice(
                            id = "n2_t1_b",
                            hanzi = "我想买两个苹果。",
                            pinyin = "Wǒ xiǎng mǎi liǎng ge píngguǒ.",
                            translation = "Saya ingin membeli dua apel.",
                            isCorrect = false,
                            feedback = "Kurang tepat — balas sapaan tetangga barumu terlebih dahulu."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "n2_t2",
                    speakerName = "Tetangga",
                    speakerHanzi = "欢迎你！请问你叫什么名字？是哪国人？",
                    speakerPinyin = "Huānyíng nǐ! Qǐngwèn nǐ jiào shénme míngzi? Shì nǎ guó rén?",
                    speakerTranslation = "Selamat datang! Permisi siapa namamu? Kamu berasal dari negara mana?",
                    learnerPrompt = "Perkenalkan dirimu sebagai pelajar dari Indonesia.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "n2_t2_a",
                            hanzi = "我叫小明，我是印度尼西亚人。",
                            pinyin = "Wǒ jiào Xiǎomíng, wǒ shì Yìndùníxīyà rén.",
                            translation = "Nama saya Xiaoming, saya orang Indonesia.",
                            isCorrect = true,
                            feedback = "Tepat sekali! Struktur perkenalan nama dan kebangsaan sangat rapi."
                        ),
                        RoleplayChoice(
                            id = "n2_t2_b",
                            hanzi = "那家商店很远。",
                            pinyin = "Nà jiā shāngdiàn hěn yuǎn.",
                            translation = "Toko itu sangat jauh.",
                            isCorrect = false,
                            feedback = "Kurang tepat — jawab pertanyaan tentang nama dan asal negara."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "n2_t3",
                    speakerName = "Tetangga",
                    speakerHanzi = "很高兴认识你！以后有什么需要帮忙的，随时告诉我。",
                    speakerPinyin = "Hěn gāoxìng rènshi nǐ! Yǐhòu yǒu shénme xūyào bāngmáng de, suíshí gàosu wǒ.",
                    speakerTranslation = "Senang sekali mengenalmu! Kalau nanti butuh bantuan apa pun, beri tahu saya kapan saja.",
                    learnerPrompt = "Ucapkan senang berkenalan dan terima kasih atas kebaikannya.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "n2_t3_a",
                            hanzi = "我也很高兴认识你，谢谢你！",
                            pinyin = "Wǒ yě hěn gāoxìng rènshi nǐ, xièxie nǐ!",
                            translation = "Saya juga senang mengenalmu, terima kasih!",
                            isCorrect = true,
                            feedback = "Luar biasa! '我也很高兴认识你' menutup perkenalan dengan hangat."
                        ),
                        RoleplayChoice(
                            id = "n2_t3_b",
                            hanzi = "这碗米饭太热了。",
                            pinyin = "Zhè wǎn mǐfàn tài rè le.",
                            translation = "Semangkuk nasi ini terlalu panas.",
                            isCorrect = false,
                            feedback = "Kurang tepat — balas ucapan ramah tetanggamu."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_03_taxi",
            title = "Naik Taksi & Tanya Arah ke Stasiun",
            titleHanzi = "打车去火车站",
            titlePinyin = "Dǎchē qù huǒchēzhàn",
            hskLevel = "HSK 2",
            category = "Transportasi",
            setting = "Di Dalam Taksi Menuju Stasiun Kereta",
            xpReward = 40,
            illustrationRes = R.drawable.art_trans_car,
            turns = listOf(
                ImmersionTurn(
                    id = "t3_t1",
                    speakerName = "Sopir Taksi",
                    speakerHanzi = "师傅您好，请问您要去哪儿？",
                    speakerPinyin = "Shīfu nín hǎo, qǐngwèn nín yào qù nǎr?",
                    speakerTranslation = "Halo, permisi Anda mau pergi ke mana?",
                    learnerPrompt = "Beri tahu sopir bahwa kamu ingin pergi ke stasiun kereta.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "t3_t1_a",
                            hanzi = "师傅你好，请去火车站。",
                            pinyin = "Shīfu nǐ hǎo, qǐng qù huǒchēzhàn.",
                            translation = "Halo Pak Sopir, tolong ke stasiun kereta.",
                            isCorrect = true,
                            feedback = "Mantap! Menyapa sopir dengan '师傅' (shīfu) sangat sopan dan autentik."
                        ),
                        RoleplayChoice(
                            id = "t3_t1_b",
                            hanzi = "我喜欢踢足球。",
                            pinyin = "Wǒ xǐhuan tī zúqiú.",
                            translation = "Saya suka bermain sepak bola.",
                            isCorrect = false,
                            feedback = "Kurang tepat — sopir menanyakan tujuan perjalananmu."
                        ),
                        RoleplayChoice(
                            id = "t3_t1_c",
                            hanzi = "我的手机在桌子上。",
                            pinyin = "Wǒ de shǒujī zài zhuōzi shàng.",
                            translation = "Ponsel saya ada di atas meja.",
                            isCorrect = false,
                            feedback = "Kurang tepat — sebutkan tujuan '火车站' (stasiun kereta)."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "t3_t2",
                    speakerName = "Sopir Taksi",
                    speakerHanzi = "好的，火车站不远，前面右转再直走就到了。",
                    speakerPinyin = "Hǎo de, huǒchēzhàn bù yuǎn, qiánmiàn yòuzhuǎn zài zhízǒu jiù dào le.",
                    speakerTranslation = "Baik, stasiun kereta tidak jauh, di depan belok kanan lalu lurus saja sudah sampai.",
                    learnerPrompt = "Tanyakan kira-kira berapa lama waktu tempuhnya.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "t3_t2_a",
                            hanzi = "请问大概要多长时间？",
                            pinyin = "Qǐngwèn dàgài yào duō cháng shíjiān?",
                            translation = "Permisi kira-kira butuh berapa lama?",
                            isCorrect = true,
                            feedback = "Tepat! '大概要多长时间' sangat praktis untuk menanyakan durasi perjalanan."
                        ),
                        RoleplayChoice(
                            id = "t3_t2_b",
                            hanzi = "这个苹果多少钱？",
                            pinyin = "Zhège píngguǒ duōshao qián?",
                            translation = "Apel ini berapa harganya?",
                            isCorrect = false,
                            feedback = "Kurang tepat — kamu perlu menanyakan estimasi waktu tempuh."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "t3_t3",
                    speakerName = "Sopir Taksi",
                    speakerHanzi = "不堵车的话十五分钟就到。已经到站口了，一共二十八元。",
                    speakerPinyin = "Bù dǔchē dehuà shíwǔ fēnzhōng jiù dào. Yǐjīng dào zhànkǒu le, yígòng èrshíbā yuán.",
                    speakerTranslation = "Kalau tidak macet 15 menit sampai. Sudah tiba di pintu stasiun, totalnya 28 yuan.",
                    learnerPrompt = "Ucapkan terima kasih dan sampaikan ongkos sudah dibayar.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "t3_t3_a",
                            hanzi = "太好了，钱付好了，谢谢师傅！",
                            pinyin = "Tài hǎo le, qián fù hǎo le, xièxie shīfu!",
                            translation = "Bagus sekali, uangnya sudah dibayar, terima kasih Pak Sopir!",
                            isCorrect = true,
                            feedback = "Sempurna! '钱付好了' menandakan pembayaran telah selesai dengan jelas."
                        ),
                        RoleplayChoice(
                            id = "t3_t3_b",
                            hanzi = "请给我菜单。",
                            pinyin = "Qǐng gěi wǒ càidān.",
                            translation = "Tolong beri saya buku menu.",
                            isCorrect = false,
                            feedback = "Kurang tepat — kita sudah sampai di stasiun, bukan di restoran."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_04_shopping",
            title = "Belanja & Tawar-Menawar di Mal",
            titleHanzi = "在商场买衣服",
            titlePinyin = "Zài shāngchǎng mǎi yīfu",
            hskLevel = "HSK 2",
            category = "Belanja",
            setting = "Butik Pakaian di Pusat Perbelanjaan",
            xpReward = 40,
            illustrationRes = R.drawable.art_shop_mall,
            turns = listOf(
                ImmersionTurn(
                    id = "s4_t1",
                    speakerName = "Penjaga Toko",
                    speakerHanzi = "欢迎光临！这件白色衬衫是新款，您想试试吗？",
                    speakerPinyin = "Huānyíng guānglín! Zhè jiàn báisè chènshān shì xīnkuǎn, nín xiǎng shìshi ma?",
                    speakerTranslation = "Selamat datang! Kemeja putih ini model terbaru, apakah Anda ingin mencobanya?",
                    learnerPrompt = "Katakan kamu menyukai warnanya dan ingin mencoba ukuran sedang.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "s4_t1_a",
                            hanzi = "颜色很好看，我可以试试中号吗？",
                            pinyin = "Yánsè hěn hǎokàn, wǒ kěyǐ shìshi zhōnghào ma?",
                            translation = "Warnanya sangat bagus, bolehkah saya coba ukuran sedang?",
                            isCorrect = true,
                            feedback = "Keren! '可以试试...吗？' adalah frasa wajib saat berbelanja pakaian."
                        ),
                        RoleplayChoice(
                            id = "s4_t1_b",
                            hanzi = "火车站离这里很近。",
                            pinyin = "Huǒchēzhàn lí zhèlǐ hěn jìn.",
                            translation = "Stasiun kereta sangat dekat dari sini.",
                            isCorrect = false,
                            feedback = "Kurang tepat — respon pertanyaan penjaga toko tentang kemeja."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "s4_t2",
                    speakerName = "Penjaga Toko",
                    speakerHanzi = "您穿起来非常合适！原价两百元。",
                    speakerPinyin = "Nín chuān qǐlái fēicháng héshì! Yuánjià liǎngbǎi yuán.",
                    speakerTranslation = "Sangat pas saat Anda kenakan! Harga aslinya 200 yuan.",
                    learnerPrompt = "Tanyakan dengan sopan apakah bisa sedikit lebih murah.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "s4_t2_a",
                            hanzi = "有点儿贵，可以便宜一点儿吗？",
                            pinyin = "Yǒudiǎnr guì, kěyǐ piányi yìdiǎnr ma?",
                            translation = "Agak mahal, bolehkah lebih murah sedikit?",
                            isCorrect = true,
                            feedback = "Jitu! '有点儿贵，可以便宜一点儿吗？' sangat sopan untuk menawar."
                        ),
                        RoleplayChoice(
                            id = "s4_t2_b",
                            hanzi = "昨天晚上我睡得很好。",
                            pinyin = "Zuótiān wǎnshang wǒ shuì de hěn hǎo.",
                            translation = "Tadi malam saya tidur nyenyak.",
                            isCorrect = false,
                            feedback = "Kurang tepat — gunakan kalimat tawar-menawar."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "s4_t3",
                    speakerName = "Penjaga Toko",
                    speakerHanzi = "今天有活动，给您打八折，一百六十元怎么样？",
                    speakerPinyin = "Jīntiān yǒu huódòng, gěi nín dǎ bā zhé, yìbǎi liùshí yuán zěnmeyàng?",
                    speakerTranslation = "Hari ini ada promo, saya beri diskon 20% (bayar 80%), bagaimana kalau 160 yuan?",
                    learnerPrompt = "Setujui harganya dan beli kemeja itu.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "s4_t3_a",
                            hanzi = "太划算了，我就买这件吧！",
                            pinyin = "Tài huásuàn le, wǒ jiù mǎi zhè jiàn ba!",
                            translation = "Sangat sepadan, saya beli yang ini saja!",
                            isCorrect = true,
                            feedback = "Sempurna! '打八折' dalam bahasa Mandarin artinya bayar 80% (diskon 20%)."
                        ),
                        RoleplayChoice(
                            id = "s4_t3_b",
                            hanzi = "请问洗手间在哪里？",
                            pinyin = "Qǐngwèn xǐshǒujiān zài nǎlǐ?",
                            translation = "Permisi di mana kamar kecilnya?",
                            isCorrect = false,
                            feedback = "Kurang tepat — setujui tawaran harga dari penjaga toko."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_05_hotel",
            title = "Check-in Bandara & Hotel",
            titleHanzi = "办理酒店入住",
            titlePinyin = "Bànlǐ jiǔdiàn rùzhù",
            hskLevel = "HSK 2",
            category = "Wisata",
            setting = "Resepsionis Hotel Dekat Bandara",
            xpReward = 40,
            illustrationRes = R.drawable.art_tour_airport,
            turns = listOf(
                ImmersionTurn(
                    id = "h5_t1",
                    speakerName = "Resepsionis",
                    speakerHanzi = "您好，欢迎入住！请问您提前预订房间了吗？",
                    speakerPinyin = "Nín hǎo, huānyíng rùzhù! Qǐngwèn nín tíqián yùdìng fángjiān le ma?",
                    speakerTranslation = "Halo, selamat datang! Apakah Anda sudah memesan kamar sebelumnya?",
                    learnerPrompt = "Jawab bahwa kamu sudah memesan satu kamar standar untuk dua malam.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "h5_t1_a",
                            hanzi = "是的，我预订了一间标准间，住两晚。",
                            pinyin = "Shì de, wǒ yùdìng le yì jiān biāozhǔnjiān, zhù liǎng wǎn.",
                            translation = "Ya, saya memesan satu kamar standar untuk menginap dua malam.",
                            isCorrect = true,
                            feedback = "Tepat! '预订' (memesan) dan '标准间' (kamar standar) sangat berguna saat bepergian."
                        ),
                        RoleplayChoice(
                            id = "h5_t1_b",
                            hanzi = "我每天早上喝咖啡。",
                            pinyin = "Wǒ měitiān zǎoshang hē kāfēi.",
                            translation = "Saya minum kopi setiap pagi.",
                            isCorrect = false,
                            feedback = "Kurang tepat — konfirmasi reservasi kamarmu."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "h5_t2",
                    speakerName = "Resepsionis",
                    speakerHanzi = "查到了，这是您的房卡，房间在五楼五零八号。",
                    speakerPinyin = "Chádào le, zhè shì nín de fángkǎ, fángjiān zài wǔ lóu wǔ-líng-bā hào.",
                    speakerTranslation = "Sudah ketemu, ini kartu kamar Anda, kamar ada di lantai 5 nomor 508.",
                    learnerPrompt = "Tanyakan jam berapa sarapan disediakan besok pagi.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "h5_t2_a",
                            hanzi = "谢谢！请问明天早餐几点开始？",
                            pinyin = "Xièxie! Qǐngwèn míngtiān zǎocān jǐ diǎn kāishǐ?",
                            translation = "Terima kasih! Permisi besok sarapan mulai jam berapa?",
                            isCorrect = true,
                            feedback = "Mantap! Pertanyaan yang jelas dan sopan untuk resepsionis."
                        ),
                        RoleplayChoice(
                            id = "h5_t2_b",
                            hanzi = "今天外面在下雪。",
                            pinyin = "Jīntiān wàimiàn zài xiàxuě.",
                            translation = "Hari ini di luar sedang turun salju.",
                            isCorrect = false,
                            feedback = "Kurang tepat — tanyakan jadwal sarapan hotel."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "h5_t3",
                    speakerName = "Resepsionis",
                    speakerHanzi = "早餐从早上七点到十点在一楼餐厅，祝您入住愉快！",
                    speakerPinyin = "Zǎocān cóng zǎoshang qī diǎn dào shí diǎn zài yī lóu cāntīng, zhù nín rùzhù yúkuài!",
                    speakerTranslation = "Sarapan dari pukul 7 sampai 10 pagi di restoran lantai 1, selamat menikmati masa menginap!",
                    learnerPrompt = "Ucapkan terima kasih dan sampaikan semuanya sudah jelas.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "h5_t3_a",
                            hanzi = "明白了，非常感谢您的帮助！",
                            pinyin = "Míngbai le, fēicháng gǎnxiè nín de bāngzhù!",
                            translation = "Sudah jelas, terima kasih banyak atas bantuan Anda!",
                            isCorrect = true,
                            feedback = "Sempurna! '非常感谢您的帮助' memberi kesan sangat sopan."
                        ),
                        RoleplayChoice(
                            id = "h5_t3_b",
                            hanzi = "我要一碗牛肉面。",
                            pinyin = "Wǒ yào yì wǎn niúròumiàn.",
                            translation = "Saya mau semangkuk mi daging sapi.",
                            isCorrect = false,
                            feedback = "Kurang tepat — ucapkan terima kasih kepada resepsionis."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_06_clinic",
            title = "Berobat & Konsultasi di Klinik",
            titleHanzi = "在医院看病",
            titlePinyin = "Zài yīyuàn kànbìng",
            hskLevel = "HSK 3",
            category = "Kesehatan",
            setting = "Ruang Periksa Dokter Umum",
            xpReward = 45,
            illustrationRes = R.drawable.art_person_dokter,
            turns = listOf(
                ImmersionTurn(
                    id = "c6_t1",
                    speakerName = "Dokter",
                    speakerHanzi = "请坐。你哪里不舒服？症状持续几天了？",
                    speakerPinyin = "Qǐng zuò. Nǐ nǎlǐ bù shūfu? Zhèngzhuàng chíxù jǐ tiān le?",
                    speakerTranslation = "Silakan duduk. Bagian mana yang tidak enak? Gejalanya sudah berlangsung berapa hari?",
                    learnerPrompt = "Jelaskan bahwa kamu demam dan batuk sejak dua hari lalu.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "c6_t1_a",
                            hanzi = "医生，我发烧而且咳嗽两天了。",
                            pinyin = "Yīshēng, wǒ fāshāo érqiě késou liǎng tiān le.",
                            translation = "Dokter, saya demam dan batuk sudah dua hari.",
                            isCorrect = true,
                            feedback = "Sangat jelas! '发烧' (demam) dan '咳嗽' (batuk) adalah kosakata kunci di klinik."
                        ),
                        RoleplayChoice(
                            id = "c6_t1_b",
                            hanzi = "我周末想去公园照相。",
                            pinyin = "Wǒ zhōumò xiǎng qù gōngyuán zhàoxiàng.",
                            translation = "Akhir pekan saya ingin ke taman berfoto.",
                            isCorrect = false,
                            feedback = "Kurang tepat — jelaskan gejala kesehatanmu kepada dokter."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "c6_t2",
                    speakerName = "Dokter",
                    speakerHanzi = "只是普通感冒，不用太担心。我给你开点儿药。",
                    speakerPinyin = "Zhǐshì pǔtōng gǎnmào, búyòng tài dānxīn. Wǒ gěi nǐ kāi diǎnr yào.",
                    speakerTranslation = "Hanya flu biasa, tidak perlu terlalu khawatir. Saya resepkan sedikit obat untukmu.",
                    learnerPrompt = "Tanyakan bagaimana aturan minum obatnya.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "c6_t2_a",
                            hanzi = "请问这个药每天吃几次？",
                            pinyin = "Qǐngwèn zhège yào měitiān chī jǐ cì?",
                            translation = "Permisi obat ini diminum berapa kali sehari?",
                            isCorrect = true,
                            feedback = "Tepat sekali! Di Mandarin, minum obat memakai kata kerja '吃药' (chī yào)."
                        ),
                        RoleplayChoice(
                            id = "c6_t2_b",
                            hanzi = "请问这双鞋多少钱？",
                            pinyin = "Qǐngwèn zhè shuāng xié duōshao qián?",
                            translation = "Permisi sepatu ini berapa harganya?",
                            isCorrect = false,
                            feedback = "Kurang tepat — tanyakan dosis minum obat kepada dokter."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "c6_t3",
                    speakerName = "Dokter",
                    speakerHanzi = "每天三次，饭后吃。这几天一定要多喝热水，好好休息。",
                    speakerPinyin = "Měitiān sān cì, fànhòu chī. Zhè jǐ tiān yídìng yào duō hē rèshuǐ, hǎohāo xiūxi.",
                    speakerTranslation = "Tiga kali sehari, diminum setelah makan. Beberapa hari ini pastikan banyak minum air hangat dan istirahat cukup.",
                    learnerPrompt = "Berterima kasih dan katakan kamu akan mengikuti anjuran dokter.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "c6_t3_a",
                            hanzi = "好的，我会按时吃药，谢谢医生！",
                            pinyin = "Hǎo de, wǒ huì ànshí chīyào, xièxie yīshēng!",
                            translation = "Baik, saya akan minum obat tepat waktu, terima kasih Dokter!",
                            isCorrect = true,
                            feedback = "Bagus sekali! '按时吃药' artinya minum obat sesuai jadwal."
                        ),
                        RoleplayChoice(
                            id = "c6_t3_b",
                            hanzi = "我想订一张去上海的机票。",
                            pinyin = "Wǒ xiǎng dìng yì zhāng qù Shànghǎi de jīpiào.",
                            translation = "Saya ingin memesan satu tiket pesawat ke Shanghai.",
                            isCorrect = false,
                            feedback = "Kurang tepat — balas nasihat dokter dengan sopan."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_07_interview",
            title = "Wawancara Kerja & Kantor",
            titleHanzi = "求职面试",
            titlePinyin = "Qiúzhí miànshì",
            hskLevel = "HSK 3",
            category = "Karier",
            setting = "Ruang Rapat Perusahaan Teknologi",
            xpReward = 45,
            illustrationRes = R.drawable.art_work_office,
            turns = listOf(
                ImmersionTurn(
                    id = "w7_t1",
                    speakerName = "Pewawancara",
                    speakerHanzi = "你好！请先简单介绍一下你的工作经验吧。",
                    speakerPinyin = "Nǐ hǎo! Qǐng xiān jiǎndān jièshào yíxià nǐ de gōngzuò jīngyàn ba.",
                    speakerTranslation = "Halo! Tolong perkenalkan secara singkat pengalaman kerjamu dulu ya.",
                    learnerPrompt = "Jelaskan bahwa kamu punya 2 tahun pengalaman di bidang manajemen proyek.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "w7_t1_a",
                            hanzi = "您好，我有两年项目管理经验，喜欢团队合作。",
                            pinyin = "Nín hǎo, wǒ yǒu liǎng nián xiàngmù guǎnlǐ jīngyàn, xǐhuan tuánduì hézuò.",
                            translation = "Halo, saya punya 2 tahun pengalaman manajemen proyek dan suka kerja tim.",
                            isCorrect = true,
                            feedback = "Profesional sekali! Menyebutkan pengalaman dan kerja tim (团队合作) sangat meyakinkan."
                        ),
                        RoleplayChoice(
                            id = "w7_t1_b",
                            hanzi = "我最喜欢吃蛋糕和水果。",
                            pinyin = "Wǒ zuì xǐhuan chī dàngāo hé shuǐguǒ.",
                            translation = "Saya paling suka makan kue dan buah.",
                            isCorrect = false,
                            feedback = "Kurang tepat — fokus pada pengalaman kerjamu saat wawancara."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "w7_t2",
                    speakerName = "Pewawancara",
                    speakerHanzi = "很不错！你为什么想加入我们公司？",
                    speakerPinyin = "Hěn búcuò! Nǐ wèishénme xiǎng jiārù wǒmen gōngsī?",
                    speakerTranslation = "Bagus sekali! Mengapa kamu ingin bergabung dengan perusahaan kami?",
                    learnerPrompt = "Sampaikan bahwa kamu mengagumi budaya inovasi perusahaan dan ingin berkembang.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "w7_t2_a",
                            hanzi = "贵公司非常重视创新，我希望在这里不断成长。",
                            pinyin = "Guì gōngsī fēicháng zhòngshì chuàngxīn, wǒ xīwàng zài zhèlǐ búduàn chéngzhǎng.",
                            translation = "Perusahaan Anda sangat menghargai inovasi, saya berharap terus berkembang di sini.",
                            isCorrect = true,
                            feedback = "Istimewa! Istilah hormat '贵公司' (perusahaan Anda) sangat tepat di wawancara formal."
                        ),
                        RoleplayChoice(
                            id = "w7_t2_b",
                            hanzi = "外面的雨下得越来越大了。",
                            pinyin = "Wàimiàn de yǔ xià de yuèláiyuè dà le.",
                            translation = "Hujan di luar turun makin deras.",
                            isCorrect = false,
                            feedback = "Kurang tepat — jawab alasan melamar di perusahaan tersebut."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "w7_t3",
                    speakerName = "Pewawancara",
                    speakerHanzi = "感谢你今天的到来，我们三天内会通过邮件通知结果。",
                    speakerPinyin = "Gǎnxiè nǐ jīntiān de dàolái, wǒmen sān tiān nèi huì tōngguò yóujiàn tōngzhī jiéguǒ.",
                    speakerTranslation = "Terima kasih atas kehadiranmu hari ini, dalam 3 hari kami akan mengabarkan hasilnya via email.",
                    learnerPrompt = "Ucapkan terima kasih atas kesempatannya dan sampaikan menanti kabar baik.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "w7_t3_a",
                            hanzi = "谢谢您给我这次机会，期待您的好消息！",
                            pinyin = "Xièxie nín gěi wǒ zhè cì jīhuì, qīdài nín de hǎo xiāoxi!",
                            translation = "Terima kasih telah memberi saya kesempatan ini, menanti kabar baik dari Anda!",
                            isCorrect = true,
                            feedback = "Sempurna! '期待您的好消息' adalah penutup wawancara yang sangat elegan."
                        ),
                        RoleplayChoice(
                            id = "w7_t3_b",
                            hanzi = "今天几月几号？",
                            pinyin = "Jīntiān jǐ yuè jǐ hào?",
                            translation = "Hari ini tanggal berapa?",
                            isCorrect = false,
                            feedback = "Kurang tepat — tutup wawancara dengan ucapan terima kasih."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_08_travel",
            title = "Merencanakan Liburan Bersama Teman",
            titleHanzi = "计划周末旅行",
            titlePinyin = "Jìhuà zhōumò lǚxíng",
            hskLevel = "HSK 3",
            category = "Wisata",
            setting = "Kafe Santai Bersama Sahabat",
            xpReward = 45,
            illustrationRes = R.drawable.art_tour_travel,
            turns = listOf(
                ImmersionTurn(
                    id = "v8_t1",
                    speakerName = "Sahabat",
                    speakerHanzi = "下个月放假，我们一起去杭州旅游怎么样？",
                    speakerPinyin = "Xià ge yuè fàngjià, wǒmen yìqǐ qù Hángzhōu lǚyóu zěnmeyàng?",
                    speakerTranslation = "Bulan depan libur, bagaimana kalau kita jalan-jalan ke Hangzhou bersama?",
                    learnerPrompt = "Setujui ide itu karena pemandangan Danau Barat di Hangzhou terkenal indah.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "v8_t1_a",
                            hanzi = "好主意！听说杭州的西湖风景特别美。",
                            pinyin = "Hǎo zhǔyi! Tīngshuō Hángzhōu de Xīhú fēngjǐng tèbié měi.",
                            translation = "Ide bagus! Kudengar pemandangan Danau Barat di Hangzhou sangat indah.",
                            isCorrect = true,
                            feedback = "Natural sekali! '好主意' (ide bagus) sangat sering dipakai dalam obrolan akrab."
                        ),
                        RoleplayChoice(
                            id = "v8_t1_b",
                            hanzi = "请把门关上。",
                            pinyin = "Qǐng bǎ mén guānshang.",
                            translation = "Tolong tutup pintunya.",
                            isCorrect = false,
                            feedback = "Kurang tepat — tanggapi ajakan liburan temanmu."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "v8_t2",
                    speakerName = "Sahabat",
                    speakerHanzi = "我们坐高铁去吧，又快又舒服！",
                    speakerPinyin = "Wǒmen zuò gāotiě qù ba, yòu kuài yòu shūfu!",
                    speakerTranslation = "Kita naik kereta cepat saja ya, sudah cepat, nyaman pula!",
                    learnerPrompt = "Usulkan untuk memesan tiket kereta lebih awal agar tidak kehabisan.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "v8_t2_a",
                            hanzi = "同意！我们最好提前在网上订票。",
                            pinyin = "Tóngyì! Wǒmen zuìhǎo tíqián zài wǎngshàng dìngpiào.",
                            translation = "Setuju! Sebaiknya kita pesan tiket secara daring lebih awal.",
                            isCorrect = true,
                            feedback = "Tepat! Pola '最好 + saran' sangat pas untuk memberi usulan bijak."
                        ),
                        RoleplayChoice(
                            id = "v8_t2_b",
                            hanzi = "这道数学题很难。",
                            pinyin = "Zhè dào shùxué tí hěn nán.",
                            translation = "Soal matematika ini sangat sulit.",
                            isCorrect = false,
                            feedback = "Kurang tepat — bicarakan persiapan tiket perjalanan."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "v8_t3",
                    speakerName = "Sahabat",
                    speakerHanzi = "没问题，我来查天气和酒店，你来安排美食攻略！",
                    speakerPinyin = "Méi wèntí, wǒ lái chá tiānqì hé jiǔdiàn, nǐ lái ānpái měishí gōnglüè!",
                    speakerTranslation = "Tidak masalah, aku yang cek cuaca dan hotel, kamu yang atur daftar kuliner!",
                    learnerPrompt = "Sambut pembagian tugas dengan antusias.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "v8_t3_a",
                            hanzi = "太棒了！分工合作，这次旅行一定很精彩！",
                            pinyin = "Tài bàng le! Fēngōng hézuò, zhè cì lǚxíng yídìng hěn jīngcǎi!",
                            translation = "Mantap! Bagi tugas bersama, liburan kali ini pasti seru sekali!",
                            isCorrect = true,
                            feedback = "Keren! '分工合作' artinya berbagi tugas dan bekerja sama."
                        ),
                        RoleplayChoice(
                            id = "v8_t3_b",
                            hanzi = "我忘了带雨伞。",
                            pinyin = "Wǒ wàng le dài yǔsǎn.",
                            translation = "Saya lupa membawa payung.",
                            isCorrect = false,
                            feedback = "Kurang tepat — tanggapi pembagian tugas liburan dengan semangat."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_09_tech",
            title = "Diskusi Teknologi & Internet Modern",
            titleHanzi = "讨论互联网与学习",
            titlePinyin = "Tǎolùn hùliánwǎng yǔ xuéxí",
            hskLevel = "HSK 4",
            category = "Teknologi",
            setting = "Diskusi Kampus & Komunitas Digital",
            xpReward = 50,
            illustrationRes = R.drawable.art_digi_internet,
            turns = listOf(
                ImmersionTurn(
                    id = "d9_t1",
                    speakerName = "Rekan Diskusi",
                    speakerHanzi = "你觉得互联网的发展对语言学习产生了哪些影响？",
                    speakerPinyin = "Nǐ juéde hùliánwǎng de fāzhǎn duì yǔyán xuéxí chǎnshēng le nǎxiē yǐngxiǎng?",
                    speakerTranslation = "Menurutmu, perkembangan internet membawa pengaruh apa saja bagi pembelajaran bahasa?",
                    learnerPrompt = "Gunakan pola HSK 4 '不仅...而且...' untuk menjelaskan manfaat belajar daring.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "d9_t1_a",
                            hanzi = "互联网不仅提供了丰富资源，而且让随时练习成为可能。",
                            pinyin = "Hùliánwǎng bùjǐn tígōng le fēngfù zīyuán, érqiě ràng suíshí liànxí chéngwéi kěnéng.",
                            translation = "Internet tidak hanya menyediakan sumber kaya, tetapi juga memungkinkan latihan kapan saja.",
                            isCorrect = true,
                            feedback = "Brilian! Struktur '不仅...而且...' (tidak hanya... tetapi juga...) sangat kuat di level HSK 4."
                        ),
                        RoleplayChoice(
                            id = "d9_t1_b",
                            hanzi = "我家里有一只小猫。",
                            pinyin = "Wǒ jiālǐ yǒu yì zhī xiǎomāo.",
                            translation = "Di rumah saya ada seekor kucing kecil.",
                            isCorrect = false,
                            feedback = "Kurang tepat — bahas dampak internet terhadap pembelajaran bahasa."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "d9_t2",
                    speakerName = "Rekan Diskusi",
                    speakerHanzi = "确实如此！不过有人担心过度依赖手机会分散注意力。",
                    speakerPinyin = "Quèshí rúcǐ! Búguò yǒurén dānxīn guòdù yīlài shǒujī huì fēnsàn zhùyìlì.",
                    speakerTranslation = "Memang demikian! Namun ada yang khawatir terlalu bergantung pada ponsel dapat memecah konsentrasi.",
                    learnerPrompt = "Setujui kekhawatiran itu dan tekankan pentingnya mengatur waktu secara bijak.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "d9_t2_a",
                            hanzi = "因此，我们必须合理安排时间，把科技当成高效工具。",
                            pinyin = "Yīncǐ, wǒmen bìxū hélǐ ānpái shíjiān, bǎ kējì dàngchéng gāoxiào gōngjù.",
                            translation = "Oleh karena itu, kita harus mengatur waktu dengan bijak dan menjadikan teknologi alat yang efisien.",
                            isCorrect = true,
                            feedback = "Tajam! Penggunaan '因此' dan pola '把...当成...' sangat berkelas."
                        ),
                        RoleplayChoice(
                            id = "d9_t2_b",
                            hanzi = "今天的午饭非常咸。",
                            pinyin = "Jīntiān de wǔfàn fēicháng xián.",
                            translation = "Makan siang hari ini sangat asin.",
                            isCorrect = false,
                            feedback = "Kurang tepat — berikan argumen yang seimbang soal penggunaan teknologi."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "d9_t3",
                    speakerName = "Rekan Diskusi",
                    speakerHanzi = "说得太有道理了！只要方法得当，科技就能发挥巨大作用。",
                    speakerPinyin = "Shuō de tài yǒu dàolǐ le! Zhǐyào fāngfǎ dédàng, kējì jiù néng fāhuī jùdà zuòyòng.",
                    speakerTranslation = "Sangat masuk akal! Selama metodenya tepat, teknologi dapat memainkan peran besar.",
                    learnerPrompt = "Tutup diskusi dengan menyimpulkan pentingnya konsistensi belajar.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "d9_t3_a",
                            hanzi = "总而言之，科技与坚持结合，进步自然会越来越快。",
                            pinyin = "Zǒng'éryánzhī, kējì yǔ jiānchí jiéhé, jìnbù zìrán huì yuèláiyuè kuài.",
                            translation = "Singkatnya, perpaduan teknologi dan ketekunan tentu membuat kemajuan kian cepat.",
                            isCorrect = true,
                            feedback = "Sempurna! '总而言之' (singkatnya) menutup diskusi akademik dengan sangat rapi."
                        ),
                        RoleplayChoice(
                            id = "d9_t3_b",
                            hanzi = "请问火车什么时候开？",
                            pinyin = "Qǐngwèn huǒchē shénme shíhou kāi?",
                            translation = "Permisi kapan keretanya berangkat?",
                            isCorrect = false,
                            feedback = "Kurang tepat — simpulkan diskusi tentang teknologi dan konsistensi belajar."
                        )
                    )
                )
            )
        ),

        ImmersionScenario(
            id = "imersi_10_culture",
            title = "Tradisi Minum Teh & Kuliner Tiongkok",
            titleHanzi = "中国茶文化与美食",
            titlePinyin = "Zhōngguó chá wénhuà yǔ měishí",
            hskLevel = "HSK 4",
            category = "Budaya",
            setting = "Rumah Teh Tradisional",
            xpReward = 50,
            illustrationRes = R.drawable.art_food_tea,
            turns = listOf(
                ImmersionTurn(
                    id = "u10_t1",
                    speakerName = "Tuan Rumah",
                    speakerHanzi = "请品尝这杯龙井绿茶！你平时了解中国茶文化吗？",
                    speakerPinyin = "Qǐng pǐncháng zhè bēi Lóngjǐng lǜchá! Nǐ píngshí liǎojiě Zhōngguó chá wénhuà ma?",
                    speakerTranslation = "Silakan cicipi secangkir teh hijau Longjing ini! Apakah kamu biasa mengenal budaya teh Tiongkok?",
                    learnerPrompt = "Puji aroma tehnya dan sampaikan ketertarikanmu pada tradisi teh.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "u10_t1_a",
                            hanzi = "茶香很清淡！我对历史悠久的茶文化非常感兴趣。",
                            pinyin = "Cháxiāng hěn qīngdàn! Wǒ duì lìshǐ yōujiǔ de chá wénhuà fēicháng gǎn xìngqù.",
                            translation = "Aroma tehnya lembut sekali! Saya sangat tertarik pada budaya teh yang bersejarah panjang.",
                            isCorrect = true,
                            feedback = "Elegan! '对...非常感兴趣' dan '历史悠久' sangat tepat untuk topik budaya."
                        ),
                        RoleplayChoice(
                            id = "u10_t1_b",
                            hanzi = "我的自行车坏了。",
                            pinyin = "Wǒ de zìxíngchē huài le.",
                            translation = "Sepeda saya rusak.",
                            isCorrect = false,
                            feedback = "Kurang tepat — komentari teh dan budaya teh yang ditawarkan tuan rumah."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "u10_t2",
                    speakerName = "Tuan Rumah",
                    speakerHanzi = "以茶会友是我们的传统，喝茶不仅解渴，还能静心交流。",
                    speakerPinyin = "Yǐ chá huì yǒu shì wǒmen de chuántǒng, hēchá bùjǐn jiěkě, hái néng jìngxīn jiāoliú.",
                    speakerTranslation = "Bertemu sahabat lewat teh adalah tradisi kami; minum teh tak hanya melepas dahaga, tetapi juga menenangkan pikiran untuk berbincang.",
                    learnerPrompt = "Sampaikan apresiasi bahwa tradisi ini mempererat persahabatan.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "u10_t2_a",
                            hanzi = "真有意思，这种方式使朋友之间的感情更加深厚。",
                            pinyin = "Zhēn yǒuyìsi, zhè zhǒng fāngshì shǐ péngyou zhījiān de gǎnqíng gèngjiā shēnhòu.",
                            translation = "Sungguh menarik, cara ini membuat hubungan antar teman semakin erat.",
                            isCorrect = true,
                            feedback = "Mengagumkan! Pemakaian '使...更加深厚' sangat fasih dan alami."
                        ),
                        RoleplayChoice(
                            id = "u10_t2_b",
                            hanzi = "明天上午有体育课。",
                            pinyin = "Míngtiān shàngwǔ yǒu tǐyù kè.",
                            translation = "Besok pagi ada pelajaran olahraga.",
                            isCorrect = false,
                            feedback = "Kurang tepat — apresiasi filosofi budaya minum teh."
                        )
                    )
                ),
                ImmersionTurn(
                    id = "u10_t3",
                    speakerName = "Tuan Rumah",
                    speakerHanzi = "下次有机会，我还想带你尝尝各地的特色点心！",
                    speakerPinyin = "Xià cì yǒu jīhuì, wǒ hái xiǎng dài nǐ chángchang gèdì de tèsè diǎnxin!",
                    speakerTranslation = "Lain kali kalau ada kesempatan, saya juga ingin mengajakmu mencicipi kudapan khas berbagai daerah!",
                    learnerPrompt = "Terima ajakannya dengan hangat dan ucapkan terima kasih atas jamuannya.",
                    choices = listOf(
                        RoleplayChoice(
                            id = "u10_t3_a",
                            hanzi = "太期待了！今天非常感谢您的热情款待。",
                            pinyin = "Tài qīdài le! Jīntiān fēicháng gǎnxiè nín de rèqíng kuǎndài.",
                            translation = "Sangat menantikannya! Terima kasih banyak atas jamuan hangat Anda hari ini.",
                            isCorrect = true,
                            feedback = "Sempurna! '热情款待' (jamuan hangat) adalah ungkapan terima kasih tingkat lanjut."
                        ),
                        RoleplayChoice(
                            id = "u10_t3_b",
                            hanzi = "这本书有两百页。",
                            pinyin = "Zhè běn shū yǒu liǎngbǎi yè.",
                            translation = "Buku ini memiliki dua ratus halaman.",
                            isCorrect = false,
                            feedback = "Kurang tepat — ucapkan terima kasih atas undangan kuliner tuan rumah."
                        )
                    )
                )
            )
        )
    )
}
