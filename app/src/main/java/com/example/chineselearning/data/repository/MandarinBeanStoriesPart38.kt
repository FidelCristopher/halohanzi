package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart38: List<Story> by lazy {
    listOf(
        // Cerita HaloHanzi HSK3 #59: Buying a Pair of Shoes (Orang Zheng Membeli Sepatu)
        Story(
            id = "story_hsk3_buying_shoes",
            titleHanzi = "郑人买履",
            titlePinyin = "Zhèngrén Mǎi Lǚ",
            titleTranslation = "Buying a Pair of Shoes (Orang Zheng Membeli Sepatu)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Seorang pria dari Negeri Zheng lupa membawa catatan ukuran kakinya saat membeli sepatu di pasar, lalu pulang mengambilnya hingga pasar bubar karena lebih percaya catatan daripada kakinya sendiri.",
            coverEmoji = "👞",
            coverImageRes = R.drawable.cover_story_hsk3_buying_shoes,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_59_1",
                    hanzi = "从前有个郑国人，他打算到集市上买双鞋子。于是，他先把自己的脚的长短量了一下，然后来到了集市上，找到卖鞋的地方。正要买鞋时，他忽然想起尺码忘在家里了，于是赶紧往家跑。",
                    pinyin = "Cóngqián yǒu gè Zhèngguórén, tā dǎsuàn dào jíshì shàng mǎi shuāng xiézi. Yúshì, tā xiān bǎ zìjǐ de jiǎo de chángduǎn liáng le yīxià, ránhòu láidào le jíshì shàng, zhǎodào mài xié de dìfang. Zhèng yào mǎi xié shí, tā hūrán xiǎngqǐ chǐmǎ wàng zài jiālǐ le, yúshì gǎnjǐn wǎng jiā pǎo.",
                    translation = "Dahulu ada seorang pria dari Negeri Zheng yang berencana membeli sepasang sepatu di pasar. Ia mengukur panjang kakinya terlebih dahulu lalu pergi ke pasar. Tepat saat hendak membeli, ia tiba-tiba teringat catatan ukurannya tertinggal di rumah, maka ia segera berlari pulang.",
                    tokens = listOf(
                        WordToken("打算", "dǎsuàn", "berencana", "Kosakata HSK 3: 打算"),
                        WordToken("尺码", "chǐmǎ", "ukuran", "Ukuran sepatu/pakaian")
                    )
                ),
                Sentence(
                    id = "s_h3_59_2",
                    hanzi = "他跑回家后，拿了尺码，等他再跑回集市时，集市已经散了。别人知道了这件事，觉得很奇怪，就问他：“你为什么不用自己的脚去试试鞋子呢？”这个买鞋的郑国人说：“我相信我量过的尺码很准确，至于脚，那就不一定可靠了。”",
                    pinyin = "Tā pǎo huíjiā hòu, ná le chǐmǎ, děng tā zài pǎo huí jíshì shí, jíshì yǐjīng sàn le. Biérén zhīdào le zhè jiàn shì, juéde hěn qíguài, jiù wèn tā: \"Nǐ wèishénme bù yòng zìjǐ de jiǎo qù shìshi xiézi ne?\" Zhège mǎi xié de Zhèngguórén shuō: \"Wǒ xiāngxìn wǒ liáng guò de chǐmǎ hěn zhǔnquè, zhìyú jiǎo, nà jiù bù yīdìng kěkào le.\"",
                    translation = "Setelah pulang mengambil ukuran dan berlari kembali, pasar sudah bubar. Orang-orang merasa aneh dan bertanya: \"Mengapa tidak mencoba sepatu dengan kakimu sendiri?\" Ia menjawab: \"Saya percaya ukuran yang saya catat sangat akurat, sedangkan kaki belum tentu dapat diandalkan.\"",
                    tokens = listOf(
                        WordToken("奇怪", "qíguài", "aneh / heran", "Kosakata HSK 3: 奇怪"),
                        WordToken("相信", "xiāngxìn", "percaya", "Kosakata HSK 3: 相信")
                    )
                ),
                Sentence(
                    id = "s_h3_59_3",
                    hanzi = "这个郑国人只相信自己量脚得到的尺码，而不相信自己的脚，最终不但没买到鞋子，还成为了别人的笑柄。所以我们做事要从实际出发，学会灵活变通。",
                    pinyin = "Zhège Zhèngguórén zhǐ xiāngxìn zìjǐ liáng jiǎo dédào de chǐmǎ, ér bù xiāngxìn zìjǐ de jiǎo, zuìzhōng bùdàn méi mǎidào xiézi, hái chéngwéi le biérén de xiàobǐng. Suǒyǐ wǒmen zuòshì yào cóng shíjì chūfā, xuéhuì línghuó biàntōng.",
                    translation = "Orang Zheng itu hanya percaya catatan ukuran daripada kakinya sendiri, hingga bukan saja gagal membeli sepatu, malah menjadi bahan tertawaan. Maka dalam bertindak kita harus berpijak pada kenyataan dan belajar bersikap fleksibel.",
                    tokens = listOf(
                        WordToken("不但", "bùdàn", "tidak hanya", "Kosakata HSK 3: 不但"),
                        WordToken("灵活", "línghuó", "fleksibel / luwes", "Kosakata HSK 4: 灵活")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_59_1",
                    questionText = "郑国人为什么没有买到鞋子？ (Mengapa orang Zheng itu tidak berhasil membeli sepatu?)",
                    options = listOf("忘了带钱 (Lupa membawa uang)", "跑回家拿尺码，回来时集市已经散了 (Berlari pulang mengambil ukuran, saat kembali pasar sudah bubar)", "鞋子太贵了 (Sepatunya terlalu mahal)", "没有合适的颜色 (Tidak ada warna yang cocok)"),
                    correctAnswerIndex = 1,
                    explanation = "Ia bersikeras pulang mengambil catatan ukuran kaki daripada mencoba langsung dengan kakinya, sehingga pasar keburu tutup."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #60: Sympathy (Rasa Simpati)
        Story(
            id = "story_hsk3_sympathy",
            titleHanzi = "同情",
            titlePinyin = "Tóngqíng",
            titleTranslation = "Sympathy (Rasa Simpati)",
            level = "HSK 3",
            category = "Humor & Kehidupan",
            description = "Ayah Xiaobao menceritakan masa kecilnya yang miskin agar anaknya berhenti membuang makanan, namun jawaban polos Xiaobao justru bikin tergelak.",
            coverEmoji = "🍚",
            coverImageRes = R.drawable.cover_story_hsk3_sympathy,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_60_1",
                    hanzi = "小宝经常浪费食物，为了教育他，爸爸决定给他讲一下自己小时候的艰苦生活。",
                    pinyin = "Xiǎobǎo jīngcháng làngfèi shíwù, wèile jiàoyù tā, bàba juédìng gěi tā jiǎng yīxià zìjǐ xiǎoshíhou de jiānkǔ shēnghuó.",
                    translation = "Xiaobao sering menyia-nyiakan makanan. Untuk mendidiknya, ayahnya memutuskan bercerita tentang kehidupan sulit masa kecilnya.",
                    tokens = listOf(
                        WordToken("浪费", "làngfèi", "menyia-nyiakan / boros", "Kosakata HSK 3: 浪费"),
                        WordToken("教育", "jiàoyù", "mendidik", "Kosakata HSK 3: 教育")
                    )
                ),
                Sentence(
                    id = "s_h3_60_2",
                    hanzi = "他说：“小宝，食物很珍贵，浪费食物是不对的。爸爸小时候家里很穷，有时候甚至会饿肚子。你现在多么幸福啊，有这么多东西可以吃！你知道自己以后应该怎么做了吗？”",
                    pinyin = "Tā shuō: \"Xiǎobǎo, shíwù hěn zhēnguì, làngfèi shíwù shì bù duì de. Bàba xiǎoshíhou jiālǐ hěn qióng, yǒushíhou shènzhì huì è dùzi. Nǐ xiànzài duōme xìngfú a, yǒu zhème duō dōngxi kěyǐ chī! Nǐ zhīdào zìjǐ yǐhòu yīnggāi zěnme zuò le ma?\"",
                    translation = "Ia berkata: \"Xiaobao, makanan itu sangat berharga, menyia-nyiakan makanan itu salah. Dulu keluarga Ayah sangat miskin, kadang sampai kelaparan. Betapa bahagianya kamu sekarang bisa makan sebanyak ini! Apakah kamu tahu apa yang harus kamu lakukan nanti?\"",
                    tokens = listOf(
                        WordToken("珍贵", "zhēnguì", "berharga", "Kosakata HSK 3: 珍贵"),
                        WordToken("幸福", "xìngfú", "bahagia", "Kosakata HSK 3: 幸福")
                    )
                ),
                Sentence(
                    id = "s_h3_60_3",
                    hanzi = "说到这里，爸爸觉得小宝应该已经明白了，但是小宝却哭着说：“爸爸，你小时候太可怜了，你早点到我们家来就不用饿肚子了！”",
                    pinyin = "Shuō dào zhèlǐ, bàba juéde Xiǎobǎo yīnggāi yǐjīng míngbai le, dànshì Xiǎobǎo què kū zhe shuō: \"Bàba, nǐ xiǎoshíhou tài kělián le, nǐ zǎodiǎn dào wǒmen jiā lái jiù bù yòng è dùzi le!\"",
                    translation = "Sampai di sini, ayah mengira Xiaobao sudah paham, tetapi Xiaobao malah menangis dan berkata: \"Ayah, masa kecilmu kasihan sekali, andai Ayah datang ke rumah kita lebih awal pasti tidak perlu kelaparan!\"",
                    tokens = listOf(
                        WordToken("明白", "míngbai", "mengerti", "Kosakata HSK 3: 明白"),
                        WordToken("可怜", "kělián", "kasihan", "Kosakata HSK 3: 可怜")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_60_1",
                    questionText = "爸爸为什么要讲自己小时候的艰苦生活？ (Mengapa ayah menceritakan masa kecilnya yang sulit?)",
                    options = listOf("想让小宝不要浪费食物 (Agar Xiaobao tidak menyia-nyiakan makanan)", "想让小宝给自己买东西 (Agar Xiaobao membelikannya barang)", "想夸奖小宝 (Ingin memuji Xiaobao)", "想搬家 (Ingin pindah rumah)"),
                    correctAnswerIndex = 0,
                    explanation = "Ayah ingin mendidik Xiaobao agar menghargai makanan dan berhenti membuangnya."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #61: Good News (Kabar Baik)
        Story(
            id = "story_hsk3_good_news",
            titleHanzi = "好消息",
            titlePinyin = "Hǎo Xiāoxi",
            titleTranslation = "Good News (Kabar Baik)",
            level = "HSK 3",
            category = "Humor & Kehidupan",
            description = "Seorang anak yang kembali tidak lulus ujian mencoba meredam amarah ayahnya dengan menyampaikan satu kabar buruk dan satu 'kabar baik' yang tak terduga.",
            coverEmoji = "📝",
            coverImageRes = R.drawable.cover_story_hsk3_good_news,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_61_1",
                    hanzi = "公布考试成绩的日子到了，儿子又不及格。他害怕爸爸不高兴，所以想了一个办法。从学校回来后，他对父亲说：“我有一个好消息和一个坏消息，你想先听哪个？”",
                    pinyin = "Gōngbù kǎoshì chéngjì de rìzi dào le, érzi yòu bù jígé. Tā hàipà bàba bù gāoxìng, suǒyǐ xiǎng le yī gè bànfǎ. Cóng xuéxiào huílái hòu, tā duì fùqīn shuō: \"Wǒ yǒu yī gè hǎo xiāoxi hé yī gè huài xiāoxi, nǐ xiǎng xiān tīng něi gè?\"",
                    translation = "Hari pengumuman nilai ujian tiba, dan sang anak kembali tidak lulus. Karena takut ayahnya marah, ia memikirkan sebuah cara. Sepulang sekolah, ia berkata pada ayahnya: \"Aku punya satu kabar baik dan satu kabar buruk, Ayah mau dengar yang mana dulu?\"",
                    tokens = listOf(
                        WordToken("成绩", "chéngjì", "nilai / prestasi", "Kosakata HSK 3: 成绩"),
                        WordToken("害怕", "hàipà", "takut", "Kosakata HSK 3: 害怕")
                    )
                ),
                Sentence(
                    id = "s_h3_61_2",
                    hanzi = "“坏消息！”父亲严肃地说。“我这次考试不及格。”儿子胆怯地回答。父亲听了非常生气，但是他想听听好消息是什么，于是问：“那好消息呢？”",
                    pinyin = "\"Huài xiāoxi!\" Fùqīn yánsù de shuō. \"Wǒ zhè cì kǎoshì bù jígé.\" Érzi dǎnqiè de huídá. Fùqīn tīng le fēicháng shēngqì, dànshì tā xiǎng tīngting hǎo xiāoxi shì shénme, yúshì wèn: \"Nà hǎo xiāoxi ne?\"",
                    translation = "\"Kabar buruk!\" kata ayah dengan serius. \"Aku tidak lulus ujian kali ini,\" jawab sang anak dengan takut-takut. Ayah sangat marah, tetapi ingin tahu kabar baiknya, lalu bertanya: \"Lalu kabar baiknya apa?\"",
                    tokens = listOf(
                        WordToken("严肃", "yánsù", "serius / tegas", "Kosakata HSK 3: 严肃"),
                        WordToken("生气", "shēngqì", "marah", "Kosakata HSK 3: 生气")
                    )
                ),
                Sentence(
                    id = "s_h3_61_3",
                    hanzi = "儿子骄傲地说：“老师说你不用给我交下学期的学费了！爸爸，你工作那么辛苦，我终于不用浪费你的钱了！”",
                    pinyin = "Érzi jiāo'ào de shuō: \"Lǎoshī shuō nǐ bù yòng gěi wǒ jiāo xià xuéqī de xuéfèi le! Bàba, nǐ gōngzuò nàme xīnkǔ, wǒ zhōngyú bù yòng làngfèi nǐ de qián le!\"",
                    translation = "Sang anak berkata dengan bangga: \"Guru bilang Ayah tidak perlu membayar uang sekolahku semester depan! Ayah bekerja begitu keras, akhirnya aku tidak perlu membuang-buang uang Ayah lagi!\"",
                    tokens = listOf(
                        WordToken("骄傲", "jiāo'ào", "bangga", "Kosakata HSK 3: 骄傲"),
                        WordToken("辛苦", "xīnkǔ", "bekerja keras / lelah", "Kosakata HSK 3: 辛苦")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_61_1",
                    questionText = "儿子说的“好消息”其实是什么意思？ (Apa arti sebenarnya dari 'kabar baik' yang dikatakan sang anak?)",
                    options = listOf("他得到了奖学金 (Ia mendapat beasiswa)", "他可能被学校开除或留级不用交下学期学费 (Ia tidak perlu bayar uang sekolah semester depan karena dikeluarkan)", "学校免费了 (Sekolah menjadi gratis)", "他考了第一名 (Ia juara pertama)"),
                    correctAnswerIndex = 1,
                    explanation = "Secara humoris, sang anak menyebut tidak perlu membayar SPP semester depan sebagai 'kabar baik' meski sebenarnya ia gagal ujian."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #62: Reverse Thinking (Berpikir Terbalik)
        Story(
            id = "story_hsk3_reverse_thinking",
            titleHanzi = "逆向思维",
            titlePinyin = "Nìxiàng Sīwéi",
            titleTranslation = "Reverse Thinking (Berpikir Terbalik)",
            level = "HSK 3",
            category = "Inspirasi & Kecerdasan",
            description = "Hasan kehilangan surat utang senilai 2.000 yuan, namun atas saran temannya ia menagih 2.500 yuan—sehingga si peminjam sendiri yang menulis pengakuan utang 2.000 yuan.",
            coverEmoji = "💡",
            coverImageRes = R.drawable.cover_story_hsk3_reverse_thinking,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_62_1",
                    hanzi = "有个人向哈桑借了2000元，并且写了借据。在还钱的期限快到的时候，哈桑突然发现借据丢了，这使他非常焦急！因为他知道，丢了借据，向他借钱的这个人会赖账的。",
                    pinyin = "Yǒu gè rén xiàng Hāsāng jiè le liǎngqiān yuán, bìngqiě xiě le jièjù. Zài huán qián de qīxiàn kuài dào de shíhou, Hāsāng tūrán fāxiàn jièjù diū le, zhè shǐ tā fēicháng jiāojí! Yīnwèi tā zhīdào, diū le jièjù, xiàng tā jiè qián de zhège rén huì làizhàng de.",
                    translation = "Seseorang meminjam 2.000 yuan dari Hasan dan menuliskan surat utang. Menjelang jatuh tempo, Hasan mendapati surat utangnya hilang dan menjadi sangat panik, karena ia tahu peminjam itu akan mengelak tanpa bukti tertulis.",
                    tokens = listOf(
                        WordToken("借", "jiè", "meminjam", "Kosakata HSK 3: 借"),
                        WordToken("突然", "tūrán", "tiba-tiba", "Kosakata HSK 3: 突然")
                    )
                ),
                Sentence(
                    id = "s_h3_62_2",
                    hanzi = "哈桑的朋友知道此事后，对哈桑说：“你给这个人写封信过去，要他到时候把向你借的2500元还给你。”哈桑听了很迷惑：“我丢了借据，要他还2000元都是个问题，怎么还能向他要2500元呢？”尽管哈桑没想明白，但还是照办了。",
                    pinyin = "Hāsāng de péngyou zhīdào cǐ shì hòu, duì Hāsāng shuō: \"Nǐ gěi zhège rén xiě fēng xìn guòqù, yào tā dào shíhou bǎ xiàng nǐ jiè de liǎngqiān wǔbǎi yuán huán gěi nǐ.\" Hāsāng tīng le hěn míhuò: \"Wǒ diū le jièjù, yào tā huán liǎngqiān yuán dōu shì gè wèntí, zěnme hái néng xiàng tā yào liǎngqiān wǔbǎi yuán ne?\" Jǐnguǎn Hāsāng méi xiǎng míngbai, dàn háishì zhàobàn le.",
                    translation = "Teman Hasan menyarankan: \"Kirimlah surat kepadanya agar mengembalikan 2.500 yuan yang dipinjamnya.\" Hasan bingung bagaimana mungkin menagih 2.500 yuan padahal surat utangnya hilang, tetapi ia tetap melakukannya.",
                    tokens = listOf(
                        WordToken("迷惑", "míhuò", "bingung / heran", "Kosakata HSK 3: 迷惑"),
                        WordToken("尽管", "jǐnguǎn", "meskipun", "Kosakata HSK 3: 尽管")
                    )
                ),
                Sentence(
                    id = "s_h3_62_3",
                    hanzi = "信寄出以后，哈桑很快收到了回信，借钱的人在信上写道：“我向你借的是2000元钱，不是2500元，到时候就还你。”这就是逆向思维，逆向思维会让你打开新世界的大门。",
                    pinyin = "Xìn jìchū yǐhòu, Hāsāng hěn kuài shōudào le huíxìn, jiè qián de rén zài xìn shàng xiědào: \"Wǒ xiàng nǐ jiè de shì liǎngqiān yuán qián, bù shì liǎngqiān wǔbǎi yuán, dào shíhou jiù huán nǐ.\" Zhè jiù shì nìxiàng sīwéi, nìxiàng sīwéi huì ràng nǐ dǎkāi xīn shìjiè de dàmén.",
                    translation = "Setelah surat dikirim, Hasan segera menerima balasan: \"Yang kupinjam darimu adalah 2.000 yuan, bukan 2.500 yuan, nanti akan kukembalikan.\" Itulah berpikir terbalik, yang mampu membuka pintu dunia baru.",
                    tokens = listOf(
                        WordToken("收到", "shōudào", "menerima", "Kosakata HSK 3: 收到"),
                        WordToken("世界", "shìjiè", "dunia", "Kosakata HSK 3: 世界")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_62_1",
                    questionText = "哈桑为什么故意在信里写2500元？ (Mengapa Hasan sengaja menulis 2.500 yuan dalam suratnya?)",
                    options = listOf("他算错了 (Ia salah hitung)", "想让对方在回信中自己承认借了2000元，当作新借据 (Agar pihak lawan mengakui sendiri dalam balasan bahwa utangnya 2.000 yuan sebagai bukti baru)", "想多要500元利息 (Ingin meminta bunga 500 yuan)", "朋友记错了数字 (Temannya salah ingat)"),
                    correctAnswerIndex = 1,
                    explanation = "Surat balasan si peminjam yang mengoreksi jumlah utang menjadi 2.000 yuan otomatis menjadi bukti tertulis baru."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #63: Don't Let the Cell Phone Kidnap You (Jangan Biarkan Ponsel Menyanderamu)
        Story(
            id = "story_hsk3_phone_kidnap",
            titleHanzi = "别让手机绑架了你",
            titlePinyin = "Bié Ràng Shǒujī Bǎngjià le Nǐ",
            titleTranslation = "Don't Let the Cell Phone Kidnap You (Jangan Biarkan Ponsel Menyanderamu)",
            level = "HSK 3",
            category = "Gaya Hidup Modern",
            description = "Refleksi tentang kebiasaan terpaku pada layar ponsel hingga jarang mengobrol dengan keluarga dan teman, serta ajakan untuk kembali menikmati dunia nyata.",
            coverEmoji = "📱",
            coverImageRes = R.drawable.cover_story_hsk3_phone_kidnap,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_63_1",
                    hanzi = "我的生活被手机绑架了，我不知道这是从什么时候开始的。我已经不再和朋友们进行真正的交谈了，我们只是在社交网络上发发信息、发发表情。我甚至都很少和家人说话了，他们也都在各自的手机上有着精彩的生活，就像我一样。",
                    pinyin = "Wǒ de shēnghuó bèi shǒujī bǎngjià le, wǒ bù zhīdào zhè shì cóng shénme shíhou kāishǐ de. Wǒ yǐjīng bùzài hé péngyoumen jìnxíng zhēnzhèng de jiāotán le, wǒmen zhǐshì zài shèjiāo wǎngluò shàng fāfa xìnxī, fāfa biǎoqíng. Wǒ shènzhì dōu hěn shǎo hé jiārén shuōhuà le, tāmen yě dōu zài gèzì de shǒujī shàng yǒu zhe jīngcǎi de shēnghuó, jiù xiàng wǒ yīyàng.",
                    translation = "Hidupku telah disandera oleh ponsel, entah sejak kapan dimulai. Aku tak lagi berbincang sungguhan dengan teman-teman, hanya mengirim pesan dan stiker di media sosial. Bahkan aku jarang berbicara dengan keluarga karena mereka pun sibuk dengan ponsel masing-masing.",
                    tokens = listOf(
                        WordToken("手机", "shǒujī", "ponsel", "Kosakata HSK 2: 手机"),
                        WordToken("精彩", "jīngcǎi", "menarik / seru", "Kosakata HSK 3: 精彩")
                    )
                ),
                Sentence(
                    id = "s_h3_63_2",
                    hanzi = "有时候，我会突然想起和家人朋友一起吃饭、聊天的日子，我发现自己真的很怀念那种日子。对，手机的世界很精彩，我们可以玩游戏、购物、聊天等等。",
                    pinyin = "Yǒushíhou, wǒ huì tūrán xiǎngqǐ hé jiārén péngyou yīqǐ chīfàn, liáotiān de rìzi, wǒ fāxiàn zìjǐ zhēn de hěn huáiniàn nà zhǒng rìzi. Duì, shǒujī de shìjiè hěn jīngcǎi, wǒmen kěyǐ wán yóuxì, gòuwù, liáotiān děngděng.",
                    translation = "Terkadang aku teringat masa-masa makan dan mengobrol bersama keluarga dan teman, dan menyadari betapa aku merindukannya. Memang dunia ponsel sangat seru—kita bisa bermain gim, berbelanja, dan mengobrol.",
                    tokens = listOf(
                        WordToken("聊天", "liáotiān", "mengobrol", "Kosakata HSK 3: 聊天"),
                        WordToken("怀念", "huáiniàn", "merindukan / mengenang", "Kosakata HSK 4: 怀念")
                    )
                ),
                Sentence(
                    id = "s_h3_63_3",
                    hanzi = "但是，我们需要拿出更多的时间和家人朋友相处，和现实世界相处。",
                    pinyin = "Dànshì, wǒmen xūyào náchū gèng duō de shíjiān hé jiārén péngyou xiāngchǔ, hé xiànshí shìjiè xiāngchǔ.",
                    translation = "Namun kita perlu meluangkan lebih banyak waktu untuk bersama keluarga dan teman, serta berinteraksi dengan dunia nyata.",
                    tokens = listOf(
                        WordToken("需要", "xūyào", "perlu / membutuhkan", "Kosakata HSK 3: 需要"),
                        WordToken("现实", "xiànshí", "kenyataan / dunia nyata", "Kosakata HSK 4: 现实")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_63_1",
                    questionText = "作者最后建议我们怎么做？ (Apa saran penulis di akhir cerita?)",
                    options = listOf("买一部新手机 (Membeli ponsel baru)", "拿出更多时间和家人朋友以及现实世界相处 (Meluangkan lebih banyak waktu bersama keluarga, teman, dan dunia nyata)", "不要再上网购物 (Berhenti belanja online)", "每天多玩游戏 (Lebih sering bermain gim)"),
                    correctAnswerIndex = 1,
                    explanation = "Penulis mengajak pembaca meluangkan lebih banyak waktu untuk berinteraksi dengan keluarga, teman, dan dunia nyata."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #64: Cao Chong Weighs The Elephant (Cao Chong Menimbang Gajah)
        Story(
            id = "story_hsk3_cao_chong_elephant",
            titleHanzi = "曹冲称象",
            titlePinyin = "Cáo Chōng Chēng Xiàng",
            titleTranslation = "Cao Chong Weighs the Elephant (Cao Chong Menimbang Gajah)",
            level = "HSK 3",
            category = "Sejarah & Budaya",
            description = "Kisah terkenal kecerdikan Cao Chong yang masih kecil saat menemukan cara menimbang seekor gajah raksasa menggunakan perahu dan batu.",
            coverEmoji = "🐘",
            coverImageRes = R.drawable.cover_story_hsk3_cao_chong_elephant,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_64_1",
                    hanzi = "很久以前，有个聪明的孩子叫曹冲。一天，有人送给他父亲曹操一头大象，这头大象又高又大，曹操非常高兴。由于人们没有见过大象，于是许多人都围着它看。",
                    pinyin = "Hěn jiǔ yǐqián, yǒu gè cōngmíng de háizi jiào Cáo Chōng. Yī tiān, yǒurén sòng gěi tā fùqīn Cáo Cāo yī tóu dàxiàng, zhè tóu dàxiàng yòu gāo yòu dà, Cáo Cāo fēicháng gāoxìng. Yóuyú rénmen méiyǒu jiànguò dàxiàng, yúshì xǔduō rén dōu wéi zhe tā kàn.",
                    translation = "Dahulu kala ada anak cerdas bernama Cao Chong. Suatu hari seseorang menghadiahi ayahnya, Cao Cao, seekor gajah yang sangat tinggi dan besar. Karena belum pernah melihat gajah, banyak orang berkerumun menyaksikannya.",
                    tokens = listOf(
                        WordToken("大象", "dàxiàng", "gajah", "Kosakata HSK 3: 大象"),
                        WordToken("由于", "yóuyú", "karena / disebabkan", "Kosakata HSK 4: 由于")
                    )
                ),
                Sentence(
                    id = "s_h3_64_2",
                    hanzi = "这时候，曹操对大家说：“这头大象真大，可是究竟有多重呢？你们谁能想个办法称一称？”大家你看看我，我看看你，谁都没有办法。",
                    pinyin = "Zhè shíhou, Cáo Cāo duì dàjiā shuō: \"Zhè tóu dàxiàng zhēn dà, kěshì jiūjìng yǒu duō zhòng ne? Nǐmen shéi néng xiǎng gè bànfǎ chēng yī chēng?\" Dàjiā nǐ kànkan wǒ, wǒ kànkan nǐ, shéi dōu méiyǒu bànfǎ.",
                    translation = "Cao Cao bertanya pada semua orang: \"Gajah ini besar sekali, tetapi seberapa beratkah sebenarnya? Siapa yang punya cara untuk menimbangnya?\" Semua orang saling memandang tanpa ada yang tahu caranya.",
                    tokens = listOf(
                        WordToken("办法", "bànfǎ", "cara / solusi", "Kosakata HSK 3: 办法"),
                        WordToken("究竟", "jiūjìng", "sebenarnya", "Kosakata HSK 4: 究竟")
                    )
                ),
                Sentence(
                    id = "s_h3_64_3",
                    hanzi = "这时候，小曹冲跑了过来，说：“父亲，我有个办法！”说着让人把大象牵到一条大船上，然后在水面碰到船的地方画了个记号。再把大象牵上岸，往船里装石头，一直装到水面碰到刚才画的记号时就停止。最后把船上所有的石头都称一下。做完这些工作后，小曹冲兴奋地说：“把石头的重量加起来就是大象的重量了。”人们看后都夸曹冲是个聪明的孩子。",
                    pinyin = "Zhè shíhou, xiǎo Cáo Chōng pǎo le guòlái, shuō: \"Fùqīn, wǒ yǒu gè bànfǎ!\" Shuō zhe ràng rén bǎ dàxiàng qiān dào yī tiáo dà chuán shàng, ránhòu zài shuǐmiàn pèngdào chuán de dìfang huà le gè jìhao. Zài bǎ dàxiàng qiān shàng àn, wǎng chuán lǐ zhuāng shítou, yīzhí zhuāng dào shuǐmiàn pèngdào gāngcái huà de jìhao shí jiù tíngzhǐ. Zuìhòu bǎ chuán shàng suǒyǒu de shítou dōu chēng yīxià. Zuòwán zhèxiē gōngzuò hòu, xiǎo Cáo Chōng xīngfèn de shuō: \"Bǎ shítou de zhòngliàng jiā qǐlái jiù shì dàxiàng de zhòngliàng le.\" Rénmen kàn hòu dōu kuā Cáo Chōng shì gè cōngmíng de háizi.",
                    translation = "Cao Chong kecil berlari maju dan berkata ia punya cara. Ia meminta gajah dinaikkan ke perahu besar lalu menandai batas permukaan air di lambung perahu. Setelah gajah diturunkan, batu dimuat ke perahu hingga batas air menyentuh tanda tadi, lalu semua batu ditimbang. Total berat batu itulah berat gajah! Semua orang memuji kecerdasan Cao Chong.",
                    tokens = listOf(
                        WordToken("船", "chuán", "perahu / kapal", "Kosakata HSK 3: 船"),
                        WordToken("石头", "shítou", "batu", "Kosakata HSK 3: 石头"),
                        WordToken("重量", "zhòngliàng", "berat / bobot", "Kosakata HSK 4: 重量")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_64_1",
                    questionText = "曹冲用什么代替大象来称重量？ (Apa yang digunakan Cao Chong untuk menggantikan gajah saat menimbang?)",
                    options = listOf("木头 (Kayu)", "石头 (Batu)", "沙子 (Pasir)", "水桶 (Ember air)"),
                    correctAnswerIndex = 1,
                    explanation = "Cao Chong memuat batu ke dalam perahu sampai permukaan air mencapai tanda yang sama seperti saat gajah berada di perahu."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #65: There's A Kind Of Failure Called Short-Sightedness (Kegagalan Bernama Berpandangan Sempit)
        Story(
            id = "story_hsk3_short_sightedness",
            titleHanzi = "有一种失败叫“短视”",
            titlePinyin = "Yǒu Yī Zhǒng Shībài Jiào \"Duǎnshì\"",
            titleTranslation = "There's a Kind of Failure Called Short-Sightedness (Kegagalan Bernama Berpandangan Sempit)",
            level = "HSK 3",
            category = "Karier & Motivasi",
            description = "Seorang anak magang menolak kesempatan berlatih menerjemahkan dokumen karena merasa gajinya kecil dan itu bukan tugasnya—tanpa sadar melewatkan peluang masa depan yang lebih baik.",
            coverEmoji = "💼",
            coverImageRes = R.drawable.cover_story_hsk3_short_sightedness,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_65_1",
                    hanzi = "公司来了两个实习生，我是他们的主管。有一天，吃完午饭后，我看见他们中的一个正在玩手机。我走过去问她：“我这正好有一份文件要翻译，你有时间帮忙完成一下吗？”",
                    pinyin = "Gōngsī lái le liǎng gè shíxíshēng, wǒ shì tāmen de zhǔguǎn. Yǒu yī tiān, chīwán wǔfàn hòu, wǒ kànjiàn tāmen zhōng de yī gè zhèngzài wán shǒujī. Wǒ zǒu guòqù wèn tā: \"Wǒ zhè zhènghǎo yǒu yī fèn wénjiàn yào fānyì, nǐ yǒu shíjiān bāngmáng wánchéng yīxià ma?\"",
                    translation = "Perusahaan kedatangan dua anak magang dan aku adalah atasan mereka. Suatu hari setelah makan siang, aku melihat salah satunya bermain ponsel, lalu aku bertanya apakah ia punya waktu membantu menerjemahkan sebuah dokumen.",
                    tokens = listOf(
                        WordToken("公司", "gōngsī", "perusahaan", "Kosakata HSK 2: 公司"),
                        WordToken("翻译", "fānyì", "menerjemahkan", "Kosakata HSK 4: 翻译")
                    )
                ),
                Sentence(
                    id = "s_h3_65_2",
                    hanzi = "这份文件不在她的工作量里面，不过我看她似乎有空，就打算让她锻炼一下。她回答：“有啊，可是我只是个实习生啊。”我当时突然不知道说什么好，愣了一下，说：“是的。”然后就离开了。",
                    pinyin = "Zhè fèn wénjiàn bù zài tā de gōngzuòliàng lǐmiàn, bùguò wǒ kàn tā sìhū yǒukòng, jiù dǎsuàn ràng tā duànliàn yīxià. Tā huídá: \"Yǒu a, kěshì wǒ zhǐshì gè shíxíshēng a.\" Wǒ dāngshí tūrán bù zhīdào shuō shénme hǎo, lèng le yīxià, shuō: \"Shì de.\" Ránhòu jiù líkāi le.",
                    translation = "Dokumen itu memang bukan bagian dari beban kerjanya, tetapi karena ia tampak senggang, aku berniat memberinya kesempatan berlatih. Ia menjawab: \"Ada sih, tapi aku kan cuma anak magang.\" Aku terdiam sejenak lalu pergi.",
                    tokens = listOf(
                        WordToken("锻炼", "duànliàn", "berlatih / melatih diri", "Kosakata HSK 3: 锻炼"),
                        WordToken("离开", "líkāi", "pergi / meninggalkan", "Kosakata HSK 3: 离开")
                    )
                ),
                Sentence(
                    id = "s_h3_65_3",
                    hanzi = "我觉得这个实习生很“短视”。没错，她现在只是个实习生，工资很低，而且她已经完成了自己的工作。但是，她可能因此错过了一个更好的未来。",
                    pinyin = "Wǒ juéde zhège shíxíshēng hěn \"duǎnshì\". Méicuò, tā xiànzài zhǐshì gè shíxíshēng, gōngzī hěn dī, érqiě tā yǐjīng wánchéng le zìjǐ de gōngzuò. Dànshì, tā kěnéng yīncǐ cuòguò le yī gè gèng hǎo de wèilái.",
                    translation = "Menurutku anak magang ini sangat berpandangan sempit. Benar, saat ini ia hanya anak magang bergaji kecil yang sudah menyelesaikan tugasnya, tetapi karena sikap itu ia mungkin melewatkan masa depan yang lebih baik.",
                    tokens = listOf(
                        WordToken("工资", "gōngzī", "gaji", "Kosakata HSK 4: 工资"),
                        WordToken("未来", "wèilái", "masa depan", "Kosakata HSK 4: 未来")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_65_1",
                    questionText = "主管为什么让实习生翻译文件？ (Mengapa atasan meminta anak magang menerjemahkan dokumen?)",
                    options = listOf("想惩罚她 (Ingin menghukumnya)", "看她有空，想让她锻炼一下 (Melihatnya senggang dan ingin memberinya kesempatan berlatih)", "主管自己不会翻译 (Atasan tidak bisa menerjemahkan)", "想扣她工资 (Ingin memotong gajinya)"),
                    correctAnswerIndex = 1,
                    explanation = "Atasan berniat memberi kesempatan berlatih karena melihat anak magang itu sedang senggang."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #66: The "Goubuli" Bun (Bakpao Goubuli)
        Story(
            id = "story_hsk3_goubuli_bun",
            titleHanzi = "“狗不理”包子",
            titlePinyin = "\"Gǒubùlǐ\" Bāozi",
            titleTranslation = "The \"Goubuli\" Bun (Bakpao Goubuli)",
            level = "HSK 3",
            category = "Kuliner & Budaya",
            description = "Asal-usul nama unik bakpao legendaris Tianjin 'Goubuli': sang pendiri yang punya nama kecil Gouzi terlalu sibuk melayani pelanggan hingga tak sempat mengobrol.",
            coverEmoji = "🥟",
            coverImageRes = R.drawable.cover_story_hsk3_goubuli_bun,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_66_1",
                    hanzi = "“狗不理”包子是非常有名的天津小吃。“狗不理”包子十分好吃，不论是大人还是小孩都喜欢吃，很多外国人也很喜欢。可是这么好吃的包子为什么要取这样一个名字呢？这其中还有个小故事呢。",
                    pinyin = "\"Gǒubùlǐ\" bāozi shì fēicháng yǒumíng de Tiānjīn xiǎochī. \"Gǒubùlǐ\" bāozi shífēn hǎochī, bùlùn shì dàren háishì xiǎohái dōu xǐhuan chī, hěn duō wàiguórén yě hěn xǐhuan. Kěshì zhème hǎochī de bāozi wèishénme yào qǔ zhèyàng yī gè míngzi ne? Zhè qízhōng hái yǒu gè xiǎo gùshi ne.",
                    translation = "Bakpao 'Goubuli' adalah kudapan Tianjin yang sangat terkenal dan lezat, disukai orang dewasa, anak-anak, hingga warga asing. Namun mengapa bakpao selezat ini diberi nama demikian? Ada kisah menarik di baliknya.",
                    tokens = listOf(
                        WordToken("有名", "yǒumíng", "terkenal", "Kosakata HSK 3: 有名"),
                        WordToken("故事", "gùshi", "cerita / kisah", "Kosakata HSK 3: 故事")
                    )
                ),
                Sentence(
                    id = "s_h3_66_2",
                    hanzi = "一百多年前，有个叫高贵友的人。他的父亲希望他可以健康长大，就给他取了一个小名“狗子”。14岁的时候，高贵友到天津的一家饭馆学习做包子，因为努力，他做包子的手艺进步得很快。三年后，他自己开了一家包子店，叫“德聚号”。",
                    pinyin = "Yībǎi duō nián qián, yǒu gè jiào Gāo Guìyǒu de rén. Tā de fùqīn xīwàng tā kěyǐ jiànkāng zhǎngdà, jiù gěi tā qǔ le yī gè xiǎomíng \"Gǒuzi\". Shísì suì de shíhou, Gāo Guìyǒu dào Tiānjīn de yī jiā fànguǎn xuéxí zuò bāozi, yīnwèi nǔlì, tā zuò bāozi de shǒuyì jìnbù de hěn kuài. Sān nián hòu, tā zìjǐ kāi le yī jiā bāozidiàn, jiào \"Déjùhào\".",
                    translation = "Lebih dari seratus tahun lalu, ada pria bernama Gao Guiyou dengan nama panggilan kecil 'Gouzi'. Di usia 14 tahun ia belajar membuat bakpao di Tianjin dan berkembang pesat karena gigih, hingga tiga tahun kemudian membuka kedai sendiri bernama 'Dejuhao'.",
                    tokens = listOf(
                        WordToken("健康", "jiànkāng", "sehat", "Kosakata HSK 3: 健康"),
                        WordToken("努力", "nǔlì", "giat / bekerja keras", "Kosakata HSK 3: 努力")
                    )
                ),
                Sentence(
                    id = "s_h3_66_3",
                    hanzi = "由于高贵友手艺好，做事又十分认真，所以生意非常好。来吃他包子的人越来越多，高贵友忙得顾不上跟顾客说话。吃包子的人都说他“狗子卖包子，不理人”，说得多了，人们就直接叫他“狗不理”了，把他做的包子称作“狗不理包子”。",
                    pinyin = "Yóuyú Gāo Guìyǒu shǒuyì hǎo, zuòshì yòu shífēn rènzhēn, suǒyǐ shēngyi fēicháng hǎo. Lái chī tā bāozi de rén yuèláiyuè duō, Gāo Guìyǒu máng de gùbushàng gēn gùkè shuōhuà. Chī bāozi de rén dōu shuō tā \"Gǒuzi mài bāozi, bù lǐ rén\", shuō de duō le, rénmen jiù zhíjiē jiào tā \"Gǒubùlǐ\" le, bǎ tā zuò de bāozi chēngzuò \"Gǒubùlǐ bāozi\".",
                    translation = "Karena keahliannya tinggi dan sangat tekun, usahanya laris manis hingga ia terlalu sibuk dan tak sempat mengobrol dengan pelanggan. Orang-orang berseloroh 'Gouzi jualan bakpao, tak menggubris orang', yang lama-kelamaan disingkat menjadi 'Goubuli Baozi'.",
                    tokens = listOf(
                        WordToken("认真", "rènzhēn", "tekun / serius", "Kosakata HSK 3: 认真"),
                        WordToken("顾客", "gùkè", "pelanggan", "Kosakata HSK 3: 顾客")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_66_1",
                    questionText = "“狗不理”这个名字是怎么来的？ (Dari mana asal nama 'Goubuli'?)",
                    options = listOf("连狗都不吃 (Bahkan anjing tidak mau makan)", "高贵友小名叫“狗子”，生意太忙顾不上理顾客 (Nama kecil Gao Guiyou adalah Gouzi dan ia terlalu sibuk hingga tak sempat mengobrol dengan pelanggan)", "店里养了很多狗 (Kedainya memelihara banyak anjing)", "他最喜欢狗 (Ia sangat suka anjing)"),
                    correctAnswerIndex = 1,
                    explanation = "Pelanggan menjulukinya 'Gouzi jual bakpao tidak menggubris orang' karena ia terlalu sibuk melayani pembeli."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #67: How Can I Pick The Best Watermelon? (Cara Memilih Semangka Terbaik)
        Story(
            id = "story_hsk3_pick_watermelon",
            titleHanzi = "怎样才能挑出最好的西瓜？",
            titlePinyin = "Zěnyàng Cáinéng Tiāochū Zuì Hǎo de Xīguā?",
            titleTranslation = "How Can I Pick the Best Watermelon? (Cara Memilih Semangka Terbaik)",
            level = "HSK 3",
            category = "Gaya Hidup & Tips",
            description = "Tiga tips praktis memilih semangka yang manis dan segar di musim panas: pilih yang paling berat, periksa bercak kuning di bagian bawah, dan ketuk perlahan.",
            coverEmoji = "🍉",
            coverImageRes = R.drawable.cover_story_hsk3_pick_watermelon,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_67_1",
                    hanzi = "夏天到了，你喜欢吃什么水果？苹果还是香蕉？我最喜欢的是西瓜。很多人和我一样喜欢吃西瓜，因为西瓜汁多，味道甜，最适合夏天吃。但是怎样的西瓜才是最好的呢？",
                    pinyin = "Xiàtiān dào le, nǐ xǐhuan chī shénme shuǐguǒ? Píngguǒ háishì xiāngjiāo? Wǒ zuì xǐhuan de shì xīguā. Hěn duō rén hé wǒ yīyàng xǐhuan chī xīguā, yīnwèi xīguā zhī duō, wèidào tián, zuì shìhé xiàtiān chī. Dànshì zěnyàng de xīguā cái shì zuì hǎo de ne?",
                    translation = "Musim panas telah tiba, buah apa yang paling kamu suka? Aku paling suka semangka karena banyak airnya, manis, dan paling cocok dimakan saat musim panas. Namun semangka seperti apa yang terbaik?",
                    tokens = listOf(
                        WordToken("西瓜", "xīguā", "semangka", "Kosakata HSK 2: 西瓜"),
                        WordToken("味道", "wèidào", "rasa / aroma", "Kosakata HSK 4: 味道")
                    )
                ),
                Sentence(
                    id = "s_h3_67_2",
                    hanzi = "首先，你应该在一样大小的西瓜中选择最重的那一个。然后，看西瓜的底部有没有“斑”。如果有黄色的斑，就说明西瓜熟了。",
                    pinyin = "Shǒuxiān, nǐ yīnggāi zài yīyàng dàxiǎo de xīguā zhōng xuǎnzé zuì zhòng de nà yī gè. Ránhòu, kàn xīguā de dǐbù yǒu méiyǒu \"bān\". Rúguǒ yǒu huángsè de bān, jiù shuōmíng xīguā shú le.",
                    translation = "Pertama, di antara semangka berukuran sama, pilihlah yang paling berat. Lalu periksa bagian bawahnya: jika terdapat bercak kuning, itu menandakan semangka sudah matang.",
                    tokens = listOf(
                        WordToken("选择", "xuǎnzé", "memilih", "Kosakata HSK 3: 选择"),
                        WordToken("说明", "shuōmíng", "menunjukkan / menjelaskan", "Kosakata HSK 4: 说明")
                    )
                ),
                Sentence(
                    id = "s_h3_67_3",
                    hanzi = "最后，轻轻拍一下西瓜底部，但是不要引起别人的注意。如果发出空洞的声音，就是好西瓜。如果不是，就把西瓜放下，慢慢地离开它吧。",
                    pinyin = "Zuìhòu, qīngqīng pāi yīxià xīguā dǐbù, dànshì bù yào yǐnqǐ biérén de zhùyì. Rúguǒ fāchū kōngdòng de shēngyīn, jiù shì hǎo xīguā. Rúguǒ bù shì, jiù bǎ xīguā fàngxià, mànmàn de líkāi tā ba.",
                    translation = "Terakhir, tepuk perlahan bagian bawah semangka tanpa menarik perhatian orang. Jika terdengar bunyi bergema, itulah semangka yang bagus; jika tidak, letakkan kembali dan pergilah perlahan.",
                    tokens = listOf(
                        WordToken("注意", "zhùyì", "perhatian", "Kosakata HSK 3: 注意"),
                        WordToken("声音", "shēngyīn", "suara / bunyi", "Kosakata HSK 3: 声音")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_67_1",
                    questionText = "西瓜底部有黄色的斑说明什么？ (Apa arti adanya bercak kuning di bagian bawah semangka?)",
                    options = listOf("西瓜坏了 (Semangkanya busuk)", "西瓜熟了 (Semangkanya sudah matang)", "西瓜太轻了 (Semangkanya terlalu ringan)", "西瓜不甜 (Semangkanya tidak manis)"),
                    correctAnswerIndex = 1,
                    explanation = "Bercak kuning di bagian bawah menandakan semangka sudah matang di ladang."
                )
            )
        )
    )
}
