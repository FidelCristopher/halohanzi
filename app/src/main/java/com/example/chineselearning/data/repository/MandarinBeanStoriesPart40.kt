package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart40: List<Story> by lazy {
    listOf(
        // Cerita HaloHanzi HSK3 #77: Grain in Ear (Mangzhong)
        Story(
            id = "story_hsk3_grain_in_ear",
            titleHanzi = "芒种",
            titlePinyin = "Mángzhòng",
            titleTranslation = "Grain in Ear (Mangzhong)",
            level = "HSK 3",
            category = "Budaya & Tradisi",
            description = "Mengenal Mangzhong, istilah matahari ke-9 pada 5–7 Juni saat suhu meningkat tajam dan Tiongkok selatan memasuki musim hujan.",
            coverEmoji = "🌾",
            coverImageRes = R.drawable.cover_story_hsk3_grain_in_ear,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_77_1",
                    hanzi = "芒种是二十四节气中的第九个节气，也是夏季的第三个节气。一般在每年的6月5日、6月6日或者6月7日。",
                    pinyin = "Mángzhòng shì èrshísì jiéqì zhōng de dì jiǔ gè jiéqì, yě shì xiàjì de dì sān gè jiéqì. Yībān zài měinián de liùyuè wǔ rì, liùyuè liù rì huòzhě liùyuè qī rì.",
                    translation = "Mangzhong adalah istilah matahari ke-9 dari 24 istilah matahari sekaligus yang ketiga di musim panas, biasanya jatuh pada 5, 6, atau 7 Juni setiap tahun.",
                    tokens = listOf(
                        WordToken("芒种", "Mángzhòng", "Grain in Ear", "Istilah matahari ke-9"),
                        WordToken("夏季", "xiàjì", "musim panas", "Kosakata HSK 3: 夏")
                    )
                ),
                Sentence(
                    id = "s_h3_77_2",
                    hanzi = "芒种的到来，气温明显升高，雨也会更多更大。南方进入多雨的季节。",
                    pinyin = "Mángzhòng de dàolái, qìwēn míngxiǎn shēnggāo, yǔ yě huì gèng duō gèng dà. Nánfāng jìnrù duōyǔ de jìjié.",
                    translation = "Dengan tibanya Mangzhong, suhu udara naik secara nyata dan curah hujan semakin tinggi, menandai musim hujan di wilayah selatan.",
                    tokens = listOf(
                        WordToken("明显", "míngxiǎn", "jelas / nyata", "Kosakata HSK 4: 明显"),
                        WordToken("季节", "jìjié", "musim", "Kosakata HSK 3: 季节")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_77_1",
                    questionText = "芒种到来时，天气有什么特点？ (Apa ciri cuaca saat Mangzhong tiba?)",
                    options = listOf("气温明显升高，雨更多更大 (Suhu naik jelas dan hujan lebih banyak serta deras)", "天气变冷下雪 (Cuaca dingin dan bersalju)", "完全不下雨 (Tidak hujan sama sekali)", "刮大风变干燥 (Angin kencang dan kering)"),
                    correctAnswerIndex = 0,
                    explanation = "Saat Mangzhong suhu naik signifikan dan wilayah selatan memasuki musim banyak hujan."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #78: Father's Day (Hari Ayah)
        Story(
            id = "story_hsk3_fathers_day",
            titleHanzi = "父亲节",
            titlePinyin = "Fùqīnjié",
            titleTranslation = "Father's Day (Hari Ayah)",
            level = "HSK 3",
            category = "Gaya Hidup & Keluarga",
            description = "Hari Ayah yang diperingati pada hari Minggu ketiga bulan Juni di 52 negara dan wilayah sebagai wujud syukur melalui hadiah dan kumpul keluarga.",
            coverEmoji = "👨‍👧",
            coverImageRes = R.drawable.cover_story_hsk3_fathers_day,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_78_1",
                    hanzi = "父亲节，就是感恩父亲的节日。有52个国家和地方在这一天过父亲节。我们常把6月的第三个星期天当做父亲节。",
                    pinyin = "Fùqīnjié, jiùshì gǎn'ēn fùqīn de jiérì. Yǒu wǔshí'èr gè guójiā hé dìfang zài zhè yī tiān guò Fùqīnjié. Wǒmen cháng bǎ liùyuè de dì sān gè Xīngqītiān dàngzuò Fùqīnjié.",
                    translation = "Hari Ayah adalah hari untuk berterima kasih kepada ayah. Ada 52 negara dan wilayah yang merayakannya, biasanya pada hari Minggu ketiga bulan Juni.",
                    tokens = listOf(
                        WordToken("节日", "jiérì", "hari raya / perayaan", "Kosakata HSK 3: 节日"),
                        WordToken("星期天", "Xīngqītiān", "hari Minggu", "Kosakata HSK 1: 星期")
                    )
                ),
                Sentence(
                    id = "s_h3_78_2",
                    hanzi = "在这一天，大家会送礼物给爸爸、家庭聚会等。希望我们的爸爸健康、快乐！",
                    pinyin = "Zài zhè yī tiān, dàjiā huì sòng lǐwù gěi bàba, jiātíng jùhuì děng. Xīwàng wǒmen de bàba jiànkāng, kuàilè!",
                    translation = "Pada hari ini orang-orang memberikan hadiah untuk ayah dan mengadakan acara kumpul keluarga. Semoga ayah kita selalu sehat dan bahagia!",
                    tokens = listOf(
                        WordToken("礼物", "lǐwù", "hadiah", "Kosakata HSK 3: 礼物"),
                        WordToken("快乐", "kuàilè", "bahagia", "Kosakata HSK 2: 快乐")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_78_1",
                    questionText = "人们常把哪一天当做父亲节？ (Hari apa yang biasa diperingati sebagai Hari Ayah?)",
                    options = listOf("5月的第二个星期天 (Minggu kedua Mei)", "6月的第三个星期天 (Minggu ketiga Juni)", "6月1日 (1 Juni)", "10月1日 (1 Oktober)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyebutkan bahwa hari Minggu ketiga bulan Juni biasa diperingati sebagai Hari Ayah."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #79: After-sale Service (Layanan Purna Jual)
        Story(
            id = "story_hsk3_after_sale_service",
            titleHanzi = "售后服务",
            titlePinyin = "Shòuhòu Fúwù",
            titleTranslation = "After-sale Service (Layanan Purna Jual)",
            level = "HSK 3",
            category = "Dialog Sehari-hari",
            description = "Percakapan pelanggan yang ingin mengembalikan ponsel baru yang rusak dalam seminggu dengan petugas layanan purna jual yang ramah.",
            coverEmoji = "🎧",
            coverImageRes = R.drawable.cover_story_hsk3_after_sale_service,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_79_1",
                    hanzi = "A：我的手机才用一个星期，就坏了。我要退货！B：真抱歉，给您带来不便。但是，如果您要退换货，您必须先给我看看小票和发票，您带了吗？",
                    pinyin = "A: Wǒ de shǒujī cái yòng yī gè xīngqī, jiù huài le. Wǒ yào tuìhuò! B: Zhēn bàoqiàn, gěi nín dàilái bùbiàn. Dànshì, rúguǒ nín yào tuìhuànhuò, nín bìxū xiān gěi wǒ kànkan xiǎopiào hé fāpiào, nín dài le ma?",
                    translation = "A: Ponselku baru dipakai seminggu sudah rusak. Saya mau retur! B: Mohon maaf atas ketidaknyamanannya. Namun untuk retur atau tukar barang, Anda harus menunjukkan struk dan faktur terlebih dahulu, apakah Anda membawanya?",
                    tokens = listOf(
                        WordToken("坏", "huài", "rusak", "Kosakata HSK 3: 坏"),
                        WordToken("退货", "tuìhuò", "mengembalikan barang (retur)", "Kosakata belanja: 退货")
                    )
                ),
                Sentence(
                    id = "s_h3_79_2",
                    hanzi = "A：是这两张吗？B：是的。别担心，我们的产品一般不会出很大的毛病。我们可以帮您修理。A：不用了。我对这个手机感到很不满意。我要买其他公司的手机。",
                    pinyin = "A: Shì zhè liǎng zhāng ma? B: Shì de. Bié dānxīn, wǒmen de chǎnpǐn yībān bù huì chū hěn dà de máobìng. Wǒmen kěyǐ bāng nín xiūlǐ. A: Bùyòng le. Wǒ duì zhège shǒujī gǎndào hěn bù mǎnyì. Wǒ yào mǎi qítā gōngsī de shǒujī.",
                    translation = "A: Apakah dua lembar ini? B: Benar. Jangan khawatir, produk kami biasanya tidak bermasalah besar, kami bisa membantu memperbaikinya. A: Tidak perlu, saya sangat tidak puas dengan ponsel ini dan ingin membeli merek lain.",
                    tokens = listOf(
                        WordToken("修理", "xiūlǐ", "memperbaiki", "Kosakata HSK 4: 修理"),
                        WordToken("满意", "mǎnyì", "puas", "Kosakata HSK 3: 满意")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_79_1",
                    questionText = "顾客为什么不想修理手机？ (Mengapa pelanggan tidak mau ponselnya diperbaiki?)",
                    options = listOf("没带发票 (Tidak membawa faktur)", "对这个手机感到很不满意，想买其他公司的手机 (Sangat tidak puas dan ingin membeli ponsel perusahaan lain)", "修理太慢了 (Perbaikan terlalu lama)", "手机没有坏 (Ponsel tidak rusak)"),
                    correctAnswerIndex = 1,
                    explanation = "Pelanggan merasa sangat tidak puas dan memilih membeli ponsel dari merek lain."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #80: Forget how to walk (Lupa Cara Berjalan / Handan Xuebu)
        Story(
            id = "story_hsk3_forget_how_to_walk",
            titleHanzi = "忘了怎么走路",
            titlePinyin = "Wàng le Zěnme Zǒulù",
            titleTranslation = "Forget How to Walk (Lupa Cara Berjalan)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah idiom klasik 'Handan Xuebu' dari Zhuangzi tentang pemuda Negeri Yan yang pergi ke Handan untuk meniru gaya jalan orang lain hingga lupa cara berjalannya sendiri.",
            coverEmoji = "🚶",
            coverImageRes = R.drawable.cover_story_hsk3_forget_how_to_walk,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_80_1",
                    hanzi = "两千年以前，有一个燕国人，他没有自信，常常觉得什么都比别人差——别人的衣服更好看，别人的饭菜更好吃，别人站的样子坐的样子更高雅。他看见什么学什么，学习了很多东西，但是一件事都做不好。",
                    pinyin = "Liǎngqiān nián yǐqián, yǒu yī gè Yānguórén, tā méiyǒu zìxìn, chángcháng juéde shénme dōu bǐ biérén chà — biérén de yīfu gèng hǎokàn, biérén de fàncài gèng hǎochī, biérén zhàn de yàngzi zuò de yàngzi gèng gāoyǎ. Tā kànjiàn shénme xué shénme, xuéxí le hěn duō dōngxi, dànshì yī jiàn shì dōu zuò bù hǎo.",
                    translation = "Dua ribu tahun lalu ada seorang dari Negeri Yan yang kurang percaya diri dan selalu merasa segalanya kalah dari orang lain. Ia meniru apa saja yang dilihatnya, namun tak satu pun yang dikuasainya dengan baik.",
                    tokens = listOf(
                        WordToken("自信", "zìxìn", "percaya diri", "Kosakata HSK 4: 自信"),
                        WordToken("样子", "yàngzi", "gaya / penampilan", "Kosakata HSK 4: 样子")
                    )
                ),
                Sentence(
                    id = "s_h3_80_2",
                    hanzi = "他甚至觉得自己走路的样子太丑了，别人都在笑他。他听说邯郸人走路的样子很美，然后他就去邯郸学习走路了！到了邯郸，他觉得真有意思。看见小孩走路活泼，他学；看见老人走路高雅，他学；看见女人走路美，他也学。",
                    pinyin = "Tā shènzhì juéde zìjǐ zǒulù de yàngzi tài chǒu le, biérén dōu zài xiào tā. Tā tīngshuō Hándān rén zǒulù de yàngzi hěn měi, ránhòu tā jiù qù Hándān xuéxí zǒulù le! Dào le Hándān, tā juéde zhēn yǒuyìsi. Kànjiàn xiǎohái zǒulù huópō, tā xué; kànjiàn lǎorén zǒulù gāoyǎ, tā xué; kànjiàn nǚrén zǒulù měi, tā yě xué.",
                    translation = "Ia bahkan merasa gaya jalannya buruk lalu pergi ke Handan untuk belajar berjalan. Di sana ia meniru gaya jalan anak-anak, orang tua, hingga para wanita.",
                    tokens = listOf(
                        WordToken("听说", "tīngshuō", "mendengar kabar", "Kosakata HSK 3: 听说"),
                        WordToken("活泼", "huópō", "lincah / ceria", "Kosakata HSK 4: 活泼")
                    )
                ),
                Sentence(
                    id = "s_h3_80_3",
                    hanzi = "不到半个月，他就忘了自己以前是怎么走路的，钱也用完了，只能爬着回去了。邯郸学步，意思是只学习别人，没有学到别人好的东西，又忘了自己的优点。这是《庄子》里的故事。",
                    pinyin = "Bùdào bàn gè yuè, tā jiù wàng le zìjǐ yǐqián shì zěnme zǒulù de, qián yě yòngwán le, zhǐ néng pá zhe huíqù le. Hándān xuébù, yìsi shì zhǐ xuéxí biérén, méiyǒu xuédào biérén hǎo de dōngxi, yòu wàng le zìjǐ de yōudiǎn. Zhè shì Zhuāngzǐ lǐ de gùshi.",
                    translation = "Belum setengah bulan, ia lupa cara berjalannya sendiri, uangnya habis, dan terpaksa pulang merangkak. Peribahasa 'Handan Xuebu' dari Zhuangzi menyindir orang yang meniru membabi buta hingga kehilangan kelebihannya sendiri.",
                    tokens = listOf(
                        WordToken("优点", "yōudiǎn", "kelebihan / keunggulan", "Kosakata HSK 4: 优点"),
                        WordToken("故事", "gùshi", "cerita", "Kosakata HSK 3: 故事")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_80_1",
                    questionText = "“邯郸学步”是什么意思？ (Apa arti peribahasa 'Handan Xuebu'?)",
                    options = listOf("走路非常优雅 (Berjalan sangat anggun)", "盲目学习别人，没学到好的反而忘了自己的优点 (Meniru orang lain membabi buta hingga melupakan kelebihan sendiri)", "去邯郸旅游 (Berwisata ke Handan)", "每天坚持锻炼 (Rajin berolahraga setiap hari)"),
                    correctAnswerIndex = 1,
                    explanation = "Handan Xuebu berarti meniru orang lain tanpa pandang bulu hingga gagal mendapatkan kebaikannya dan malah kehilangan jati diri."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #81: Valentine's Day (Hari Valentine)
        Story(
            id = "story_hsk3_valentines_day",
            titleHanzi = "情人节",
            titlePinyin = "Qíngrénjié",
            titleTranslation = "Valentine's Day (Hari Valentine)",
            level = "HSK 3",
            category = "Budaya & Tradisi",
            description = "Mengenal perayaan Hari Valentine 14 Februari yang populer di kalangan anak muda Tiongkok, serta Hari Kasih Sayang tradisional Tiongkok sendiri, yaitu Festival Qixi.",
            coverEmoji = "❤️",
            coverImageRes = R.drawable.cover_story_hsk3_valentines_day,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_81_1",
                    hanzi = "2月14日，情人节，是一个关于爱情的节日。这是西方国家的传统节日，但是现在已经在各个国家流行起来了。",
                    pinyin = "Èryuè shísì rì, Qíngrénjié, shì yī gè guānyú àiqíng de jiérì. Zhè shì xīfāng guójiā de chuántǒng jiérì, dànshì xiànzài yǐjīng zài gègè guójiā liúxíng qǐlái le.",
                    translation = "14 Februari, Hari Valentine, adalah perayaan tentang cinta. Ini adalah tradisi negara Barat yang kini telah populer di berbagai negara.",
                    tokens = listOf(
                        WordToken("爱情", "àiqíng", "cinta", "Kosakata HSK 4: 爱情"),
                        WordToken("流行", "liúxíng", "populer / tren", "Kosakata HSK 4: 流行")
                    )
                ),
                Sentence(
                    id = "s_h3_81_2",
                    hanzi = "这一天，恋人们互相送礼物，比如巧克力、花、贺卡等，表达爱意。中国的年轻人也很喜欢过这个节日，因为看起来非常浪漫。",
                    pinyin = "Zhè yī tiān, liànrénmen hùxiāng sòng lǐwù, bǐrú qiǎokèlì, huā, hèkǎ děng, biǎodá àiyì. Zhōngguó de niánqīngrén yě hěn xǐhuan guò zhège jiérì, yīnwèi kànqǐlái fēicháng làngmàn.",
                    translation = "Pada hari ini pasangan saling bertukar hadiah seperti cokelat, bunga, dan kartu ucapan. Anak muda Tiongkok juga menyukainya karena terasa sangat romantis.",
                    tokens = listOf(
                        WordToken("互相", "hùxiāng", "saling", "Kosakata HSK 4: 互相"),
                        WordToken("浪漫", "làngmàn", "romantis", "Kosakata HSK 4: 浪漫")
                    )
                ),
                Sentence(
                    id = "s_h3_81_3",
                    hanzi = "但是你知道吗？中国也有自己的情人节——七夕节。这是从古代就有的传统节日，只是这和西方的情人节在内容和习俗上都没有太大关系。祝大家情人节快乐！",
                    pinyin = "Dànshì nǐ zhīdào ma? Zhōngguó yě yǒu zìjǐ de Qíngrénjié — Qīxījié. Zhè shì cóng gǔdài jiù yǒu de chuántǒng jiérì, zhǐshì zhè hé xīfāng de Qíngrénjié zài nèiróng hé xísú shàng dōu méiyǒu tài dà guānxi. Zhù dàjiā Qíngrénjié kuàilè!",
                    translation = "Tahukah kamu? Tiongkok juga memiliki Hari Valentine tradisional sendiri bernama Festival Qixi sejak zaman kuno, meski isi dan adatnya berbeda dengan Valentine Barat. Selamat Hari Valentine!",
                    tokens = listOf(
                        WordToken("传统", "chuántǒng", "tradisional", "Kosakata HSK 5: 传统"),
                        WordToken("关系", "guānxi", "hubungan", "Kosakata HSK 3: 关系")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_81_1",
                    questionText = "中国自己的传统情人节叫什么？ (Apa nama Hari Valentine tradisional milik Tiongkok sendiri?)",
                    options = listOf("中秋节 (Festival Pertengahan Musim Gugur)", "七夕节 (Festival Qixi)", "端午节 (Festival Perahu Naga)", "春节 (Imlek)"),
                    correctAnswerIndex = 1,
                    explanation = "Tiongkok memiliki hari kasih sayang tradisional sejak zaman kuno yaitu Festival Qixi (七夕节)."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #82: The Death of A Senior Woman Living Alone (Lansia yang Tinggal Sendiri)
        Story(
            id = "story_hsk3_senior_living_alone",
            titleHanzi = "独居老人的死亡",
            titlePinyin = "Dújū Lǎorén de Sǐwáng",
            titleTranslation = "The Death of a Senior Woman Living Alone (Lansia yang Tinggal Sendiri)",
            level = "HSK 3",
            category = "Berita & Sosial",
            description = "Kisah pilu seorang nenek berusia 81 tahun di Nanjing yang tinggal sendiri selama 7 tahun, menjadi pengingat bagi anak-anak agar rutin menjenguk atau menelepon orang tua.",
            coverEmoji = "🏡",
            coverImageRes = R.drawable.cover_story_hsk3_senior_living_alone,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_82_1",
                    hanzi = "两个多月以前，南京一位81岁的老人，独自死在家中，最近才被邻居发现。邻居告诉记者，这位老人自己住在这里已经7年多了。平时没有亲人和朋友来看她，她也很少和邻居们说话。",
                    pinyin = "Liǎng gè duō yuè yǐqián, Nánjīng yī wèi bāshíyī suì de lǎorén, dúzì sǐ zài jiāzhōng, zuìjìn cái bèi línjū fāxiàn. Línjū gàosu jìzhě, zhè wèi lǎorén zìjǐ zhù zài zhèlǐ yǐjīng qī nián duō le. Píngshí méiyǒu qīnrén hé péngyou lái kàn tā, tā yě hěn shǎo hé línjūmen shuōhuà.",
                    translation = "Lebih dari dua bulan lalu, seorang lansia 81 tahun di Nanjing meninggal sendirian di rumah dan baru ditemukan tetangga. Ia telah tinggal sendiri lebih dari 7 tahun tanpa kerabat atau teman yang berkunjung.",
                    tokens = listOf(
                        WordToken("记者", "jìzhě", "wartawan / reporter", "Kosakata HSK 4: 记者"),
                        WordToken("平时", "píngshí", "biasanya / sehari-hari", "Kosakata HSK 4: 平时")
                    )
                ),
                Sentence(
                    id = "s_h3_82_2",
                    hanzi = "警察联系到老人的儿子。儿子在外地生活，现在已经赶回来了。老人死亡的原因，目前警察正在调查。",
                    pinyin = "Jǐngchá liánxì dào lǎorén de érzi. Érzi zài wàidì shēnghuó, xiànzài yǐjīng gǎn huílái le. Lǎorén sǐwáng de yuányīn, mùqián jǐngchá zhèngzài diàochá.",
                    translation = "Polisi berhasil menghubungi putranya yang tinggal di luar kota dan kini sudah pulang. Penyebab kematian masih diselidiki polisi.",
                    tokens = listOf(
                        WordToken("联系", "liánxì", "menghubungi", "Kosakata HSK 4: 联系"),
                        WordToken("调查", "diàochá", "menyelidiki", "Kosakata HSK 4: 调查")
                    )
                ),
                Sentence(
                    id = "s_h3_82_3",
                    hanzi = "警察也希望孩子要经常去看望独自居住生活的父母。工作忙，也应该经常打电话，以免出现这样的事。",
                    pinyin = "Jǐngchá yě xīwàng háizi yào jīngcháng qù kànwàng dúzì jūzhù shēnghuó de fùmǔ. Gōngzuò máng, yě yīnggāi jīngcháng dǎ diànhuà, yǐmiǎn chūxiàn zhèyàng de shì.",
                    translation = "Polisi berharap anak-anak rutin menjenguk orang tua yang tinggal sendiri. Meski sibuk bekerja, tetaplah sering menelepon agar kejadian serupa tak terulang.",
                    tokens = listOf(
                        WordToken("经常", "jīngcháng", "sering", "Kosakata HSK 3: 经常"),
                        WordToken("父母", "fùmǔ", "orang tua", "Kosakata HSK 4: 父母")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_82_1",
                    questionText = "警察希望孩子们怎么做？ (Apa harapan polisi kepada anak-anak?)",
                    options = listOf("经常看望独自居住的父母，工作忙也要常打电话 (Sering menjenguk orang tua yang tinggal sendiri dan rutin menelepon)", "让邻居照顾父母 (Menyuruh tetangga menjaga orang tua)", "辞职回家 (Berhenti bekerja)", "不要买手机 (Jangan membeli ponsel)"),
                    correctAnswerIndex = 0,
                    explanation = "Polisi mengimbau anak-anak agar rutin menjenguk dan menelepon orang tua yang tinggal sendiri."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #83: Shanghai Metro to Accept Mobile-App Payments (Bayar Metro Shanghai Pakai Ponsel)
        Story(
            id = "story_hsk3_shanghai_metro_pay",
            titleHanzi = "上海可以刷手机坐地铁了",
            titlePinyin = "Shànghǎi Kěyǐ Shuā Shǒujī Zuò Dìtiě le",
            titleTranslation = "Shanghai Metro Accepts Mobile-App Payments (Bayar Metro Shanghai Pakai Ponsel)",
            level = "HSK 3",
            category = "Berita & Teknologi",
            description = "Kemudahan transportasi di kota besar Tiongkok seperti Shanghai: penumpang cukup memindai ponsel lewat Alipay atau WeChat tanpa perlu kartu fisik.",
            coverEmoji = "🚇",
            coverImageRes = R.drawable.cover_story_hsk3_shanghai_metro_pay,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_83_1",
                    hanzi = "现在，在中国的一些大城市，比如上海，可以不用地铁卡或者公交卡了。只要你有手机，你就可以坐地铁和公交车。",
                    pinyin = "Xiànzài, zài Zhōngguó de yīxiē dà chéngshì, bǐrú Shànghǎi, kěyǐ bù yòng dìtiěkǎ huòzhě gōngjiāokǎ le. Zhǐyào nǐ yǒu shǒujī, nǐ jiù kěyǐ zuò dìtiě hé gōngjiāochē.",
                    translation = "Sekarang di beberapa kota besar Tiongkok seperti Shanghai, orang tidak lagi membutuhkan kartu metro atau bus; cukup dengan ponsel sudah bisa naik metro dan bus.",
                    tokens = listOf(
                        WordToken("地铁", "dìtiě", "kereta bawah tanah (metro)", "Kosakata HSK 3: 地铁"),
                        WordToken("只要", "zhǐyào", "asalkan", "Kosakata HSK 4: 只要")
                    )
                ),
                Sentence(
                    id = "s_h3_83_2",
                    hanzi = "很多APP，包括支付宝、微信，都可以代替地铁卡使用。所以，你只需要带上手机，就能方便地外出了。这也是越来越多的中国人出门只需要带手机的原因。",
                    pinyin = "Hěn duō APP, bāokuò Zhīfùbǎo, Wēixìn, dōu kěyǐ dàitì dìtiěkǎ shǐyòng. Suǒyǐ, nǐ zhǐ xūyào dàishàng shǒujī, jiù néng fāngbiàn de wàichū le. Zhè yě shì yuèláiyuè duō de Zhōngguórén chūmén zhǐ xūyào dài shǒujī de yuányīn.",
                    translation = "Banyak aplikasi termasuk Alipay dan WeChat dapat menggantikan kartu metro, sehingga bepergian cukup membawa ponsel saja.",
                    tokens = listOf(
                        WordToken("包括", "bāokuò", "termasuk", "Kosakata HSK 4: 包括"),
                        WordToken("方便", "fāngbiàn", "praktis / nyaman", "Kosakata HSK 3: 方便")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_83_1",
                    questionText = "文章提到了哪两个可以代替地铁卡的APP？ (Dua aplikasi apa yang disebutkan dapat menggantikan kartu metro?)",
                    options = listOf("支付宝和微信 (Alipay dan WeChat)", "地图和音乐 (Peta dan Musik)", "词典和新闻 (Kamus dan Berita)", "游戏和相机 (Gim dan Kamera)"),
                    correctAnswerIndex = 0,
                    explanation = "Teks menyebutkan Alipay (支付宝) dan WeChat (微信) dapat dipakai menggantikan kartu metro."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #84: The latest "big hit" game in China (Gim Viral 'Traveling Frog')
        Story(
            id = "story_hsk3_traveling_frog_game",
            titleHanzi = "中国最近的“大热”游戏",
            titlePinyin = "Zhōngguó Zuìjìn de \"Dàrè\" Yóuxì",
            titleTranslation = "The Latest \"Big Hit\" Game in China (Gim Viral di Tiongkok)",
            level = "HSK 3",
            category = "Berita & Hiburan",
            description = "Fenomena gim gratis 'Traveling Frog' yang merajai App Store Tiongkok: pemain hanya menyiapkan bekal untuk katak peliharaan dan menanti kartu pos perjalanannya bak orang tua penyayang.",
            coverEmoji = "🐸",
            coverImageRes = R.drawable.cover_story_hsk3_traveling_frog_game,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_84_1",
                    hanzi = "最近，中国App Store第一名的是一款叫“旅行青蛙”的免费游戏。几乎所有的年轻人都开始玩这个游戏，并且在社交网络上分享很多新的状态。",
                    pinyin = "Zuìjìn, Zhōngguó App Store dì yī míng de shì yī kuǎn jiào \"Lǚxíng Qīngwā\" de miǎnfèi yóuxì. Jīhū suǒyǒu de niánqīngrén dōu kāishǐ wán zhège yóuxì, bìngqiě zài shèjiāo wǎngluò shàng fēnxiǎng hěn duō xīn de zhuàngtài.",
                    translation = "Baru-baru ini peringkat pertama App Store Tiongkok ditempati gim gratis 'Traveling Frog'. Hampir semua anak muda memainkannya dan membagikan kabarnya di media sosial.",
                    tokens = listOf(
                        WordToken("免费", "miǎnfèi", "gratis", "Kosakata HSK 4: 免费"),
                        WordToken("几乎", "jīhū", "hampir", "Kosakata HSK 3: 几乎")
                    )
                ),
                Sentence(
                    id = "s_h3_84_2",
                    hanzi = "在游戏中，你有一只宠物青蛙，你可以给它起一个特别的名字。每天为它准备好食物和装备，它就会自己去旅行。它不会告诉你它去哪儿，你能做的只是等着它给你偶尔寄明信片和特产，为它骄傲，为它有新朋友开心。",
                    pinyin = "Zài yóuxì zhōng, nǐ yǒu yī zhī chǒngwù qīngwā, nǐ kěyǐ gěi tā qǐ yī gè tèbié de míngzi. Měitiān wèi tā zhǔnbèi hǎo shíwù hé zhuāngbèi, tā jiù huì zìjǐ qù lǚxíng. Tā bù huì gàosu nǐ tā qù nǎr, nǐ néng zuò de zhǐshì děng zhe tā gěi nǐ ǒu'ěr jì míngxìnpiàn hé tèchǎn, wèi tā jiāo'ào, wèi tā yǒu xīn péngyou kāixīn.",
                    translation = "Di gim ini kamu memiliki katak peliharaan. Setiap hari kamu menyiapkan makanan dan perlengkapan, lalu ia pergi berwisata sendiri dan sesekali mengirim kartu pos serta oleh-oleh.",
                    tokens = listOf(
                        WordToken("宠物", "chǒngwù", "hewan peliharaan", "Kosakata HSK 4: 宠物"),
                        WordToken("偶尔", "ǒu'ěr", "sesekali", "Kosakata HSK 4: 偶尔")
                    )
                ),
                Sentence(
                    id = "s_h3_84_3",
                    hanzi = "这是一款非常简单的游戏，没有社交，没有竞赛，没有升级。但是大家都很喜欢。好像在养一个真正的孩子，每个玩游戏的人都变成了“老父亲”“老母亲”。现在中文版和日文版的游戏都有，你想试一试吗？",
                    pinyin = "Zhè shì yī kuǎn fēicháng jiǎndān de yóuxì, méiyǒu shèjiāo, méiyǒu jìngsài, méiyǒu shēngjí. Dànshì dàjiā dōu hěn xǐhuan. Hǎoxiàng zài yǎng yī gè zhēnzhèng de háizi, měi gè wán yóuxì de rén dōu biànchéng le \"lǎo fùqīn\" \"lǎo mǔqīn\". Xiànzài Zhōngwénbǎn hé Rìwénbǎn de yóuxì dōu yǒu, nǐ xiǎng shì yī shì ma?",
                    translation = "Gim ini sangat sederhana tanpa kompetisi atau naik level, namun semua orang menyukainya karena terasa seperti membesarkan anak sendiri. Kini tersedia versi Mandarin dan Jepang—tertarik mencoba?",
                    tokens = listOf(
                        WordToken("简单", "jiǎndān", "sederhana", "Kosakata HSK 3: 简单"),
                        WordToken("升级", "shēngjí", "naik level / upgrade", "Kosakata gim: 升级")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_84_1",
                    questionText = "玩家在“旅行青蛙”里每天要为青蛙做什么？ (Apa yang dilakukan pemain setiap hari untuk kataknya?)",
                    options = listOf("带它去比赛 (Membawanya lomba)", "为它准备好食物和装备，等它寄明信片和特产 (Menyiapkan makanan dan perlengkapan lalu menanti kartu pos serta oleh-oleh)", "教它学汉语 (Mengajarinya Mandarin)", "给它买房子 (Membelikannya rumah)"),
                    correctAnswerIndex = 1,
                    explanation = "Pemain menyiapkan makanan dan perlengkapan, lalu menunggu katak tersebut pulang atau mengirim kartu pos."
                )
            )
        )
    )
}
