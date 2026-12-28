package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart36: List<Story> by lazy {
    listOf(
        // Cerita HSK 3 #38: Grinding Axe (磨斧子)
        Story(
            id = "story_grinding_axe_hsk3",
            titleHanzi = "磨斧子",
            titlePinyin = "Mó Fǔzi",
            titleTranslation = "Mengasah Kapak",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang penebang kayu bekerja semakin keras setiap hari namun hasil tebangannya terus menurun—ternyata bukan karena tenaganya melemah, melainkan karena ia tak pernah meluangkan waktu mengasah kapaknya.",
            coverEmoji = "🪓",
            coverImageRes = R.drawable.cover_story_grinding_axe_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_gaxe_1",
                    hanzi = "有个工人在一家木材厂找到了一份工作，报酬不错，工作条件也好，所以他很珍惜，下决心要好好干。第一天，老板给了他一把锋利的斧子，他砍了18棵树。第二天他干得更加起劲，但是只砍了15棵树。第三天他加倍努力，可是只砍了10棵。工人觉得很惭愧，跑到老板那儿道歉，说自己的力气好像越来越小了。",
                    pinyin = "yǒu gè gōng rén zài yī jiā mù cái chǎng zhǎo dào le yī fèn gōng zuò, bào chou bù cuò, gōng zuò tiáo jiàn yě hǎo, suǒ yǐ tā hěn zhēn xī, xià jué xīn yào hǎo hǎo gàn. dì yī tiān, lǎo bǎn gěi le tā yī bǎ fēng lì de fǔ zi, tā kǎn le 18 kē shù. dì èr tiān tā gàn de gèng jiā qǐ jìn, dàn shì zhǐ kǎn le 15 kē shù. dì sān tiān tā jiā bèi nǔ lì, kě shì zhǐ kǎn le 10 kē. gōng rén jué de hěn cán kuì, pǎo dào lǎo bǎn nàr dào qiàn, shuō zì jǐ de lì qi hǎo xiàng yuè lái yuè xiǎo le.",
                    translation = "Seorang pekerja mendapat pekerjaan di pabrik kayu dengan gaji dan kondisi kerja yang baik, sehingga ia sangat menghargainya dan bertekad bekerja sungguh-sungguh. Hari pertama bos memberinya kapak tajam dan ia menebang 18 pohon. Hari kedua ia bekerja lebih giat namun hanya menebang 15 pohon. Hari ketiga ia berusaha dua kali lipat tetapi hanya menebang 10 pohon. Ia merasa malu dan meminta maaf kepada bos, mengira tenaganya semakin melemah.",
                    tokens = listOf(
                        WordToken("条件", "tiáo jiàn", "kondisi / syarat", "Kosakata HSK 3"),
                        WordToken("道歉", "dào qiàn", "meminta maaf", "Kosakata HSK 3"),
                        WordToken("力气", "lì qi", "tenaga / kekuatan", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_gaxe_2",
                    hanzi = "老板问他：“你上一次磨斧子是什么时候？”工人诧异地说：“我每天忙着砍树，哪里有时间磨斧子！”老板笑着说：“不是你的力气变小了，而是因为你的斧子已经不像第一天那样锋利了。”",
                    pinyin = "lǎo bǎn wèn tā: \"nǐ shàng yī cì mó fǔ zi shì shén me shí hou?\" gōng rén chà yì de shuō: \"wǒ měi tiān máng zhe kǎn shù, nǎ lǐ yǒu shí jiān mó fǔ zi!\" lǎo bǎn xiào zhe shuō: \"bù shì nǐ de lì qi biàn xiǎo le, ér shì yīn wèi nǐ de fǔ zi yǐ jīng bù xiàng dì yī tiān nà yàng fēng lì le.\"",
                    translation = "Bos bertanya kepadanya: 'Kapan terakhir kali kamu mengasah kapakmu?' Pekerja itu menjawab heran: 'Setiap hari aku sibuk menebang pohon, mana ada waktu mengasah kapak!' Bos tersenyum dan berkata: 'Bukan tenagamu yang berkurang, melainkan kapakmu sudah tidak setajam hari pertama.'",
                    tokens = listOf(
                        WordToken("斧子", "fǔ zi", "kapak", "Nama alat"),
                        WordToken("锋利", "fēng lì", "tajam", "Kata sifat"),
                        WordToken("不是……而是……", "bù shì ... ér shì ...", "bukan... melainkan...", "Pola kalimat HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_gaxe_1",
                    questionText = "工人每天砍的树越来越少，真正的原因是什么？ (Apa alasan sebenarnya jumlah pohon yang ditebang pekerja itu terus menurun?)",
                    options = listOf("他的力气变小了 (Tenaganya melemah)", "他没有时间磨斧子，斧子变钝了 (Ia tidak mengasah kapaknya sehingga tumpul)", "树越来越粗了 (Pohonnya makin besar)", "他每天偷懒休息 (Ia bermalas-malasan)"),
                    correctAnswerIndex = 1,
                    explanation = "Bos menjelaskan bahwa kapaknya sudah tidak tajam lagi karena tidak pernah diasah."
                )
            )
        ),

        // Cerita HSK 3 #39: The Essence of Learning (学习的真谛)
        Story(
            id = "story_essence_of_learning_hsk3",
            titleHanzi = "学习的真谛",
            titlePinyin = "Xuéxí de Zhēndì",
            titleTranslation = "Hakikat Sejati dari Belajar",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang murid meminta gurunya langsung memberikan seluruh intisari kebijaksanaannya, lalu sang guru memberi pelajaran tak terlupakan menggunakan sebutir apel merah.",
            coverEmoji = "🍎",
            coverImageRes = R.drawable.cover_story_essence_of_learning_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_learn_1",
                    hanzi = "曾经，有一个学生对自己的老师说：“老师！您可以把您智慧的精华都告诉我吗？这样我就能变得像您一样聪明了。”老师笑了笑，拿起一个苹果大大地咬了一口，咀嚼了一会儿，把嚼烂的苹果吐在手中伸给学生说：“把这些吃下去！”",
                    pinyin = "céng jīng, yǒu yī gè xué shēng duì zì jǐ de lǎo shī shuō: \"lǎo shī! nín kě yǐ bǎ nín zhì huì de jīng huá dōu gào su wǒ ma? zhè yàng wǒ jiù néng biàn de xiàng nín yī yàng cōng míng le.\" lǎo shī xiào le xiào, ná qǐ yī gè píng guǒ dà dà de yǎo le yī kǒu, jǔ jué le yī huìr, bǎ jiáo làn de píng guǒ tǔ zài shǒu zhōng shēn gěi xué shēng shuō: \"bǎ zhè xiē chī xià qù!\"",
                    translation = "Suatu ketika, seorang murid berkata kepada gurunya: 'Guru! Bisakah Anda langsung memberitahukan seluruh intisari kebijaksanaan Anda padaku agar aku menjadi sepintar Anda?' Guru tersenyum, mengambil sebuah apel, menggigitnya besar-besar, mengunyahnya sejenak, lalu mengeluarkan apel yang sudah dikunyah ke tangannya dan menyodorkannya: 'Makanlah ini!'",
                    tokens = listOf(
                        WordToken("智慧", "zhì huì", "kebijaksanaan", "Kosakata HSK 3"),
                        WordToken("聪明", "cōng míng", "pintar / cerdas", "Kosakata HSK 3: 聪明"),
                        WordToken("苹果", "píng guǒ", "apel", "Kosakata HSK 1")
                    )
                ),
                Sentence(
                    id = "s_learn_2",
                    hanzi = "学生惊讶地说：“老师！这怎么能吃呢？”老师说：“其实，我拥有的智慧的精华就像这咀嚼过的苹果，我可以直接给你，但它已经失去了原来新鲜而甜美的滋味了。学习需要亲自去咀嚼和体会，许多答案只有经过你自己的思考才能得到。”",
                    pinyin = "xué shēng jīng yà de shuō: \"lǎo shī! zhè zěn me néng chī ne?\" lǎo shī shuō: \"qí shí, wǒ yōng yǒu de zhì huì de jīng huá jiù xiàng zhè jǔ jué guo de píng guǒ, wǒ kě yǐ zhí jiē gěi nǐ, dàn tā yǐ jīng shī qù le yuán lái xīn xiān ér tián měi de zī wèi le. xué xí xū yào qīn zì qù jǔ jué hé tǐ huì, xǔ duō dá àn zhǐ yǒu jīng guò nǐ zì jǐ de sī kǎo cái néng dé dào.\"",
                    translation = "Murid itu terkejut: 'Guru! Mana mungkin ini bisa dimakan?' Guru menjawab: 'Sebenarnya, intisari kebijaksanaanku sama seperti apel yang sudah dikunyah ini; aku bisa langsung memberikannya padamu, tapi sudah hilang rasa segar dan manisnya. Belajar harus dikunyah dan dihayati sendiri, banyak jawaban hanya bisa ditemukan lewat pemikiranmu sendiri.'",
                    tokens = listOf(
                        WordToken("亲自", "qīn zì", "secara pribadi / sendiri", "Kosakata HSK 3"),
                        WordToken("体会", "tǐ huì", "menghayati / merasakan", "Kosakata HSK 3"),
                        WordToken("思考", "sī kǎo", "berpikir mendalam", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_learn_1",
                    questionText = "老师用咀嚼过的苹果想告诉学生什么道理？ (Pelajaran apa yang ingin disampaikan guru lewat apel yang sudah dikunyah?)",
                    options = listOf("不要在课堂上吃苹果 (Jangan makan apel di kelas)", "学习需要亲自思考和体会，不能只靠别人直接给答案 (Belajar harus dipikirkan dan dihayati sendiri, bukan sekadar menerima jawaban instan)", "苹果洗干净才能吃 (Apel harus dicuci dulu)", "老师不愿意教学生 (Guru tidak mau mengajar)"),
                    correctAnswerIndex = 1,
                    explanation = "Guru menekankan bahwa banyak jawaban hanya bisa diperoleh melalui proses berpikir dan penghayatan sendiri."
                )
            )
        ),

        // Cerita HSK 3 #40: The Result of Coveting Little Advantages (贪小便宜的后果)
        Story(
            id = "story_coveting_little_advantages_hsk3",
            titleHanzi = "贪小便宜的后果",
            titlePinyin = "Tān Xiǎopiányi de Hòuguǒ",
            titleTranslation = "Akibat Suka Mengambil Keuntungan Kecil",
            level = "HSK 3",
            category = "Humor & Cerita Pendek",
            description = "Xiao Zhang yang pelit dan suka mengambil untung makan membabi buta saat ditraktir Xiao Li, hingga perutnya bermasalah dan akhirnya malah mengeluarkan uang lebih banyak di rumah sakit.",
            coverEmoji = "🍜",
            coverImageRes = R.drawable.cover_story_coveting_little_advantages_hsk3,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_covet_1",
                    hanzi = "小张是个爱贪小便宜的人。有一天，小张领了不少薪水，小李知道后想让小张请客吃饭，小张只好答应了。吃饭时，小张对小李说：“这顿饭我请客，可是下次你拿薪水了，一定也要请我吃饭啊！”",
                    pinyin = "Xiǎo Zhāng shì gè ài tān xiǎo pián yi de rén. yǒu yī tiān, Xiǎo Zhāng lǐng le bù shǎo xīn shuǐ, Xiǎo Lǐ zhī dào hòu xiǎng ràng Xiǎo Zhāng qǐng kè chī fàn, Xiǎo Zhāng zhǐ hǎo dā ying le. chī fàn shí, Xiǎo Zhāng duì Xiǎo Lǐ shuō: \"zhè dùn fàn wǒ qǐng kè, kě shì xià cì nǐ ná xīn shuǐ le, yī dìng yě yào qǐng wǒ chī fàn a!\"",
                    translation = "Xiao Zhang adalah orang yang suka mengambil keuntungan kecil. Suatu hari, Xiao Zhang menerima gaji cukup besar; mengetahui hal itu Xiao Li memintanya mentraktir makan, dan Xiao Zhang terpaksa setuju. Saat makan, Xiao Zhang berkata: 'Kali ini aku yang traktir, tapi nanti kalau kamu gajian, kamu juga wajib mentraktirku ya!'",
                    tokens = listOf(
                        WordToken("贪小便宜", "tān xiǎo pián yi", "suka mengambil keuntungan kecil", "Ungkapan populer"),
                        WordToken("薪水", "xīn shuǐ", "gaji", "Kosakata pekerjaan"),
                        WordToken("只好", "zhǐ hǎo", "terpaksa / tidak ada pilihan lain", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_covet_2",
                    hanzi = "一段时间后，小李领了薪水，记着之前的约定请小张去吃饭。可是没想到这次吃饭小张花的钱更多。原来这次因为是小李请客，于是他疯狂地吃，结果吃太饱了，把胃撑出了问题，最后只能去医院看医生了。",
                    pinyin = "yī duàn shí jiān hòu, Xiǎo Lǐ lǐng le xīn shuǐ, jì zhe zhī qián de yuē dìng qǐng Xiǎo Zhāng qù chī fàn. kě shì méi xiǎng dào zhè cì chī fàn Xiǎo Zhāng huā de qián gèng duō. yuán lái zhè cì yīn wèi shì Xiǎo Lǐ qǐng kè, yú shì tā fēng kuáng de chī, jié guǒ chī tài bǎo le, bǎ wèi chēng chū le wèn tí, zuì hòu zhǐ néng qù yī yuàn kàn yī shēng le.",
                    translation = "Beberapa waktu kemudian, Xiao Li gajian dan menepati janjinya mentraktir Xiao Zhang makan. Namun tak disangka, kali ini Xiao Zhang justru mengeluarkan uang lebih banyak. Ternyata karena ditraktir Xiao Li, ia makan menggila hingga terlalu kekenyangan dan lambungnya bermasalah, akhirnya terpaksa pergi ke rumah sakit berobat ke dokter.",
                    tokens = listOf(
                        WordToken("约定", "yuē dìng", "janji / kesepakatan", "Kosakata HSK 3"),
                        WordToken("胃", "wèi", "lambung / perut", "Bagian tubuh"),
                        WordToken("医院", "yī yuàn", "rumah sakit", "Kosakata HSK 1")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_covet_1",
                    questionText = "小李请客吃饭，为什么小张最后花的钱反而更多？ (Mengapa Xiao Zhang justru keluar uang lebih banyak saat ditraktir Xiao Li?)",
                    options = listOf("因为饭馆算错了账 (Karena restoran salah hitung)", "因为他吃太饱把胃撑坏了，最后要去医院看医生 (Karena ia makan terlalu banyak hingga lambungnya sakit dan harus ke rumah sakit)", "因为他弄丢了钱包 (Karena dompetnya hilang)", "因为他请了所有人吃饭 (Karena ia mentraktir semua orang)"),
                    correctAnswerIndex = 1,
                    explanation = "Karena serakah saat ditraktir, Xiao Zhang makan berlebihan hingga lambungnya bermasalah dan harus berobat ke rumah sakit."
                )
            )
        ),

        // Cerita HSK 3 #41: Travel (旅行)
        Story(
            id = "story_travel_independent_hsk3",
            titleHanzi = "旅行",
            titlePinyin = "Lǚxíng",
            titleTranslation = "Berwisata Mandiri",
            level = "HSK 3",
            category = "Gaya Hidup & Perjalanan",
            description = "Seiring membaiknya perekonomian Tiongkok, wisata menjadi bagian penting gaya hidup; kaum lansia memilih agen tur, sementara anak muda makin menggemari wisata mandiri yang hemat dan fleksibel.",
            coverEmoji = "✈️",
            coverImageRes = R.drawable.cover_story_travel_independent_hsk3,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_trav_1",
                    hanzi = "现在中国的经济发展越来越快，人们的生活也越来越好，开始注重寻找生活的乐趣。当人们有假期的时候，就会选择去旅游。年纪大的人会选择旅行社或者找导游，年轻人大部分会选择自助旅游。",
                    pinyin = "xiàn zài Zhōng guó de jīng jì fā zhǎn yuè lái yuè kuài, rén men de shēng huó yě yuè lái yuè hǎo, kāi shǐ zhù zhòng xún zhǎo shēng huó de lè qù. dāng rén men yǒu jià qī de shí hou, jiù huì xuǎn zé qù lǚ yóu. nián jì dà de rén huì xuǎn zé lǚ xíng shè huò zhě zhǎo dǎo yóu, nián qīng rén dà bù fen huì xuǎn zé zì zhù lǚ yóu.",
                    translation = "Sekarang perkembangan ekonomi Tiongkok semakin pesat dan kehidupan masyarakat semakin baik, sehingga orang mulai fokus mencari kesenangan hidup. Saat liburan tiba, mereka memilih berwisata. Orang yang lebih tua memilih biro perjalanan atau pemandu wisata, sedangkan sebagian besar anak muda memilih wisata mandiri.",
                    tokens = listOf(
                        WordToken("经济", "jīng jì", "ekonomi", "Kosakata HSK 3"),
                        WordToken("导游", "dǎo yóu", "pemandu wisata", "Kosakata perjalanan"),
                        WordToken("自助旅游", "zì zhù lǚ yóu", "wisata mandiri", "Gaya perjalanan")
                    )
                ),
                Sentence(
                    id = "s_trav_2",
                    hanzi = "自助旅游可以节省很多钱，时间和计划也更灵活，而且还能带给人们很多乐趣。很多时候他们都会在小地方发现有意思的东西，遇见可爱的人。所以现在自助旅游越来越受人们欢迎了。",
                    pinyin = "zì zhù lǚ yóu kě yǐ jié shěng hěn duō qián, shí jiān hé jì huà yě gèng líng huó, ér qiě hái néng dài gěi rén men hěn duō lè qù. hěn duō shí hou tā men dōu huì zài xiǎo dì fang fā xiàn yǒu yì si de dōng xi, yù jiàn kě ài de rén. suǒ yǐ xiàn zài zì zhù lǚ yóu yuè lái yuè shòu rén men huān yíng le.",
                    translation = "Wisata mandiri dapat menghemat banyak uang, waktu dan rencananya lebih fleksibel, serta memberi banyak keseruan. Sering kali mereka menemukan hal-hal menarik di tempat-tempat kecil dan bertemu orang-orang yang ramah. Oleh karena itu, wisata mandiri kini semakin digemari.",
                    tokens = listOf(
                        WordToken("节省", "jié shěng", "menghemat", "Kosakata HSK 3"),
                        WordToken("灵活", "líng huó", "fleksibel / luwes", "Kosakata HSK 3"),
                        WordToken("欢迎", "huān yíng", "disambut baik / digemari", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_trav_1",
                    questionText = "根据文章，自助旅游有哪些好处？ (Menurut artikel, apa keunggulan wisata mandiri?)",
                    options = listOf("不用买机票 (Tidak perlu beli tiket)", "节省钱、时间和计划更灵活、更有乐趣 (Hemat biaya, waktu dan rencana lebih fleksibel, serta lebih seru)", "有导游全程安排 (Diatur penuh pemandu wisata)", "只适合年纪大的人 (Hanya cocok untuk lansia)"),
                    correctAnswerIndex = 1,
                    explanation = "Artikel menyebutkan wisata mandiri menghemat biaya, jadwal lebih fleksibel, dan penuh kejutan menyenangkan."
                )
            )
        ),

        // Cerita HSK 3 #42: The Weight of a Glass of Water (一杯水的重量)
        Story(
            id = "story_weight_of_glass_of_water_hsk3",
            titleHanzi = "一杯水的重量",
            titlePinyin = "Yī Bēi Shuǐ de Zhòngliàng",
            titleTranslation = "Berat Segelas Air",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang guru mengangkat segelas air 200 gram di depan kelas untuk mengajarkan filosofi mengelola stres: bukan berat bebannya yang melelahkan, melainkan berapa lama kita menahannya tanpa meletakkannya.",
            coverEmoji = "🥛",
            coverImageRes = R.drawable.cover_story_weight_of_glass_of_water_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_gwat_1",
                    hanzi = "有一位老师正在给学生们上课，老师拿起一杯水问：“大家认为这杯水有多重？”有人说200克，也有人说300克。老师说：“它只有200克。那么这杯水你们可以拿多久呢？拿1分钟没问题；拿1个小时可能觉得手酸；拿1天或1个星期呢？那可能得叫救护车了。”大家都笑了。",
                    pinyin = "yǒu yī wèi lǎo shī zhèng zài gěi xué shēng men shàng kè, lǎo shī ná qǐ yī bēi shuǐ wèn: \"dà jiā rèn wéi zhè bēi shuǐ yǒu duō zhòng?\" yǒu rén shuō 200 kè, yě yǒu rén shuō 300 kè. lǎo shī shuō: \"tā zhǐ yǒu 200 kè. nà me zhè bēi shuǐ nǐ men kě yǐ ná duō jiǔ ne? ná 1 fēn zhōng méi wèn tí; ná 1 gè xiǎo shí kě néng jué de shǒu suān; ná 1 tiān huò 1 gè xīng qī ne? nà kě néng děi jiào jiù hù chē le.\" dà jiā dōu xiào le.",
                    translation = "Seorang guru sedang mengajar di kelas; ia mengangkat segelas air dan bertanya: 'Menurut kalian seberapa berat segelas air ini?' Ada yang menjawab 200 gram, ada yang 300 gram. Guru berkata: 'Beratnya hanya 200 gram. Tapi berapa lama kalian bisa memegangnya? Satu menit tidak masalah; satu jam tangan mulai pegal; bagaimana kalau sehari atau seminggu? Mungkin harus memanggil ambulans.' Semua murid tertawa.",
                    tokens = listOf(
                        WordToken("重量", "zhòng liàng", "berat / bobot", "Kosakata HSK 3"),
                        WordToken("救护车", "jiù hù chē", "ambulans", "Kosakata darurat")
                    )
                ),
                Sentence(
                    id = "s_gwat_2",
                    hanzi = "老师继续说：“其实这杯水的重量很轻，但是你拿得越久，就觉得越沉重。这如同把压力放在身上，不管压力是否很重，时间长了就会觉得越来越沉重而无法承担。所以我们所承担的压力，应该在适当的时候放下，然后再重新拿起来，如此才能坚持更久。”",
                    pinyin = "lǎo shī jì xù shuō: \"qí shí zhè bēi shuǐ de zhòng liàng hěn qīng, dàn shì nǐ ná de yuè jiǔ, jiù jué de yuè chén zhòng. zhè rú tóng bǎ yā lì fàng zài shēn shàng, bù guǎn yā lì shì fǒu hěn zhòng, shí jiān cháng le jiù huì jué de yuè lái yuè chén zhòng ér wú fǎ chéng dān. suǒ yǐ wǒ men suǒ chéng dān de yā lì, yīng gāi zài shì dàng de shí hou fàng xià, rán hòu zài chóng xīn ná qǐ lái, rú cǐ cái néng jiān chí gèng jiǔ.\"",
                    translation = "Guru melanjutkan: 'Sebenarnya air ini sangat ringan, tapi semakin lama dipegang, semakin terasa berat. Ini sama seperti memikul tekanan; tak peduli seberapa beratnya, jika ditahan terlalu lama kita tak akan sanggup menanggungnya. Maka tekanan yang kita pikul sebaiknya diletakkan sejenak di waktu yang tepat, lalu diangkat kembali agar kita bisa bertahan lebih lama.'",
                    tokens = listOf(
                        WordToken("压力", "yā lì", "tekanan / stres", "Kosakata HSK 3"),
                        WordToken("承担", "chéng dān", "menanggung / memikul", "Kosakata HSK 3"),
                        WordToken("放下", "fàng xià", "meletakkan / melepaskan", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_gwat_1",
                    questionText = "面对生活中的压力，老师建议我们应该怎么做？ (Menghadapi tekanan hidup, apa saran sang guru?)",
                    options = listOf("一直拿在手里不放 (Terus memegangnya tanpa henti)", "在适当的时候放下休息，再重新拿起来 (Meletakkannya sejenak di waktu yang tepat untuk istirahat, lalu mengangkatnya lagi)", "永远不要承担压力 (Jangan pernah memikul tanggung jawab)", "多喝200克水 (Minum 200 gram air)"),
                    correctAnswerIndex = 1,
                    explanation = "Guru menyarankan untuk meletakkan beban stres pada waktu yang tepat agar kita bisa kembali kuat dan bertahan lebih lama."
                )
            )
        ),

        // Cerita HSK 3 #43: "万" Is Hard to Write ("万"字难写)
        Story(
            id = "story_wan_hard_to_write_hsk3",
            titleHanzi = "“万”字难写",
            titlePinyin = "\"Wàn\" Zì Nán Xiě",
            titleTranslation = "Huruf 'Wan' Sulit Ditulis",
            level = "HSK 3",
            category = "Fabel & Hikmah",
            description = "Anak seorang pedagang merasa sudah menguasai seluruh aksara Mandarin hanya setelah belajar menulis 一, 二, dan 三, lalu kewalahan saat diminta menulis huruf 万 (sepuluh ribu).",
            coverEmoji = "🖌️",
            coverImageRes = R.drawable.cover_story_wan_hard_to_write_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_wan3_1",
                    hanzi = "从前，有个商人聘请了一位老师教他儿子认字。第一天老师写了一笔，说这是“一”字；第二天写了两笔，说这是“二”字；第三天写了三笔，说这是“三”字。儿子觉得写字很简单，自己已经学会写字了，就请父亲辞退了老师。",
                    pinyin = "cóng qián, yǒu gè shāng rén pìn qǐng le yī wèi lǎo shī jiāo tā ér zi rèn zì. dì yī tiān lǎo shī xiě le yī bǐ, shuō zhè shì \"yī\" zì; dì èr tiān xiě le liǎng bǐ, shuō zhè shì \"èr\" zì; dì sān tiān xiě le sān bǐ, shuō zhè shì \"sān\" zì. ér zi jué de xiě zì hěn jiǎn dān, zì jǐ yǐ jīng xué huì xiě zì le, jiù qǐng fù qīn cí tuì le lǎo shī.",
                    translation = "Dahulu seorang pedagang menyewa guru untuk mengajari putranya membaca dan menulis. Hari pertama guru menulis satu goresan untuk huruf '一' (satu); hari kedua dua goresan untuk '二' (dua); hari ketiga tiga goresan untuk '三' (tiga). Sang anak merasa menulis sangat mudah dan mengira dirinya sudah mahir, lalu meminta ayahnya memberhentikan sang guru.",
                    tokens = listOf(
                        WordToken("商人", "shāng rén", "pedagang", "Kosakata profesi"),
                        WordToken("简单", "jiǎn dān", "sederhana / mudah", "Kosakata HSK 3"),
                        WordToken("辞退", "cí tuì", "memberhentikan", "Kosakata pekerjaan")
                    )
                ),
                Sentence(
                    id = "s_wan3_2",
                    hanzi = "过了几天，商人让儿子写“万”字，可是写了一天也没写好。儿子说：“‘万’字竟然这么难写，我写了一天才写了3000划。”知识是无穷无尽的，如果我们学习只满足于一知半解，那和这个笨儿子又有什么区别呢？",
                    pinyin = "guò le jǐ tiān, shāng rén ràng ér zi xiě \"wàn\" zì, kě shì xiě le yī tiān yě méi xiě hǎo. ér zi shuō: \"'wàn' zì jìng rán zhè me nán xiě, wǒ xiě le yī tiān cái xiě le 3000 huà.\" zhī shi shì wú qióng wú jìn de, rú guǒ wǒ men xué xí zhǐ mǎn zú yú yī zhī bàn jiě, nà hé zhè gè bèn ér zi yòu yǒu shén me qū bié ne?",
                    translation = "Beberapa hari kemudian, sang pedagang menyuruh putranya menulis huruf '万' (sepuluh ribu), tetapi seharian penuh tidak selesai. Sang anak mengeluh: 'Huruf sepuluh ribu ternyata susah sekali, aku menulis seharian baru dapat 3.000 goresan.' Ilmu pengetahuan tidak ada batasnya; jika kita puas hanya dengan pemahaman setengah-setengah, apa bedanya kita dengan anak yang bodoh ini?",
                    tokens = listOf(
                        WordToken("知识", "zhī shi", "pengetahuan", "Kosakata HSK 3"),
                        WordToken("满足", "mǎn zú", "merasa puas", "Kosakata HSK 3"),
                        WordToken("区别", "qū bié", "perbedaan", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_wan3_1",
                    questionText = "商人的儿子为什么写了一天“万”字还没写完？ (Mengapa putra pedagang itu menulis huruf '万' seharian tapi belum selesai?)",
                    options = listOf("因为他的笔坏了 (Karena kuasnya rusak)", "因为他以为“万”字要画一万笔，才画了3000划 (Karena ia mengira huruf '万' harus ditulis 10.000 goresan, baru selesai 3.000)", "因为他忘记了怎么写“一” (Karena lupa menulis '一')", "因为他睡着了 (Karena ia ketiduran)"),
                    correctAnswerIndex = 1,
                    explanation = "Ia mengira pola satu-dua-tiga goresan berlaku untuk semua angka, sehingga ia mencoba menggambar 10.000 garis."
                )
            )
        ),

        // Cerita HSK 3 #44: Big Stone (搬不走的石头)
        Story(
            id = "story_big_stone_hsk3",
            titleHanzi = "搬不走的石头",
            titlePinyin = "Bān Bù Zǒu de Shítou",
            titleTranslation = "Batu Besar yang Dikira Tak Bisa Dipindahkan",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Batu besar di depan rumah dibiarkan bertahun-tahun karena sang ayah yakin mustahil dipindahkan—hingga putranya mencoba menggali tanah di sekelilingnya dan berhasil memindahkannya dengan mudah.",
            coverEmoji = "🪨",
            coverImageRes = R.drawable.cover_story_big_stone_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_bstone_1",
                    hanzi = "从前，一户人家的门前有一块大石头，不但妨碍大家进出，而且还常常有人被它绊倒。有一天，儿子问父亲：“爸爸，门前的那块石头那么危险，我们一起来把它搬走吧！”父亲笑着回答：“那块大石头很重的，我爷爷生活的时代就在了，如果那么简单就能搬走，哪会让它留到现在啊？”",
                    pinyin = "cóng qián, yī hù rén jiā de mén qián yǒu yī kuài dà shí tou, bù dàn fáng ài dà jiā jìn chū, ér qiě hái cháng cháng yǒu rén bèi tā bàn dǎo. yǒu yī tiān, ér zi wèn fù qīn: \"bà ba, mén qián de nà kuài shí tou nà me wēi xiǎn, wǒ men yī qǐ lái bǎ tā bān zǒu ba!\" fù qīn xiào zhe huí dá: \"nà kuài dà shí tou hěn zhòng de, wǒ yé ye shēng huó de shí dài jiù zài le, rú guǒ nà me jiǎn dān jiù néng bān zǒu, nǎ huì ràng tā liú dào xiàn zài a?\"",
                    translation = "Dahulu di depan rumah sebuah keluarga ada sebuah batu besar yang bukan hanya menghalangi keluar-masuk, tetapi juga sering membuat orang tersandung. Suatu hari sang anak bertanya pada ayahnya: 'Ayah, batu di depan pintu itu berbahaya sekali, ayo kita pindahkan bersama!' Ayahnya tertawa: 'Batu itu sangat berat, sejak zaman kakekku sudah di situ; kalau semudah itu dipindahkan, mana mungkin dibiarkan sampai sekarang?'",
                    tokens = listOf(
                        WordToken("危险", "wēi xiǎn", "berbahaya", "Kosakata HSK 3"),
                        WordToken("进出", "jìn chū", "keluar masuk", "Kosakata arah"),
                        WordToken("时代", "shí dài", "zaman / era", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_bstone_2",
                    hanzi = "不过，儿子没有放弃。第二天，他自己用锄头把大石头周围的泥土都挖开，没想到很快整个大石头就松动了。他赶快叫别人来帮忙，轻而易举地就把那块石头搬走了。有时阻碍我们去发现、去创造的，正是我们自己一直“认为”的东西。没有真正尝试过，怎么知道事情一定会像我们想的一样呢？",
                    pinyin = "bù guò, ér zi méi yǒu fàng qì. dì èr tiān, tā zì jǐ yòng chú tou bǎ dà shí tou zhōu wéi de ní tǔ dōu wā kāi, méi xiǎng dào hěn kuài zhěng gè dà shí tou jiù sōng dòng le. tā gǎn kuài jiào bié rén lái bāng máng, qīng ér yì jǔ de jiù bǎ nà kuài shí tou bān zǒu le. yǒu shí zǔ ài wǒ men qù fā xiàn, qù chuàng zào de, zhèng shì wǒ men zì jǐ yī zhí \"rèn wéi\" de dōng xi. méi yǒu zhēn zhèng cháng shì guo, zěn me zhī dào shì qing yī dìng huì xiàng wǒ men xiǎng de yī yàng ne?",
                    translation = "Namun sang anak tidak menyerah. Keesokan harinya ia menggali tanah di sekeliling batu dengan cangkul, dan tak disangka seluruh batu segera longgar. Ia segera memanggil orang lain membantu dan memindahkan batu itu dengan mudah. Terkadang yang menghalangi kita menemukan dan mencipta adalah anggapan kita sendiri. Tanpa benar-benar mencoba, bagaimana kita tahu hasilnya pasti seperti yang kita kira?",
                    tokens = listOf(
                        WordToken("放弃", "fàng qì", "menyerah", "Kosakata HSK 3"),
                        WordToken("轻而易举", "qīng ér yì jǔ", "dengan sangat mudah", "Chengyu populer"),
                        WordToken("尝试", "cháng shì", "mencoba", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_bstone_1",
                    questionText = "这个故事想告诉我们什么道理？ (Pelajaran apa yang ingin disampaikan cerita ini?)",
                    options = listOf("大石头都很轻 (Semua batu besar itu ringan)", "不要被固有想法阻碍，要勇于真正去尝试 (Jangan terhalang anggapan sendiri, beranilah benar-benar mencoba)", "不要听父母的话 (Jangan dengarkan orang tua)", "挖土是最好的运动 (Menggali tanah olahraga terbaik)"),
                    correctAnswerIndex = 1,
                    explanation = "Cerita ini menegaskan bahwa sebelum mencoba sendiri, kita tidak boleh langsung menganggap sesuatu mustahil."
                )
            )
        ),

        // Cerita HSK 3 #45: Please Don't Open the Wrong Window (请不要开错窗)
        Story(
            id = "story_dont_open_wrong_window_hsk3",
            titleHanzi = "请不要开错窗",
            titlePinyin = "Qǐng Bùyào Kāi Cuò Chuāng",
            titleTranslation = "Jangan Membuka Jendela yang Salah",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang gadis kecil menangis sedih melihat pemandangan di luar satu jendela, lalu kakeknya mengajaknya menengok ke jendela lain yang menghadap taman bunga indah—mengajarkan arti melihat harapan.",
            coverEmoji = "🌷",
            coverImageRes = R.drawable.cover_story_dont_open_wrong_window_hsk3,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_wwin_1",
                    hanzi = "一个小女孩站在窗边，看窗外的人正埋葬他们可爱的小狗，小女孩看了难过得哭了起来。她的爷爷看见了，马上把她带到了另一扇窗户旁边，让她看美丽的花园。花非常漂亮，果然小女孩看见花后，心情马上就变好了，很快高兴得笑了起来。",
                    pinyin = "yī gè xiǎo nǚ hái zhàn zài chuāng biān, kàn chuāng wài de rén zhèng mái zàng tā men kě ài de xiǎo gǒu, xiǎo nǚ hái kàn le nán guò de kū le qǐ lái. tā de yé ye kàn jiàn le, mǎ shàng bǎ tā dài dào le lìng yī shàn chuāng hu páng biān, ràng tā kàn měi lì de huā yuán. huā fēi cháng piào liang, guǒ rán xiǎo nǚ hái kàn jiàn huā hòu, xīn qíng mǎ shàng jiù biàn hǎo le, hěn kuài gāo xìng de xiào le qǐ lái.",
                    translation = "Seorang gadis kecil berdiri di dekat jendela, melihat orang di luar sedang menguburkan anjing kecil mereka yang lucu, sehingga ia sedih dan menangis. Kakeknya melihat hal itu dan segera mengajaknya ke jendela lain untuk melihat taman bunga yang indah. Bunga-bunga itu sangat cantik; benar saja, suasana hati gadis kecil itu langsung membaik dan ia segera tersenyum gembira.",
                    tokens = listOf(
                        WordToken("窗户", "chuāng hu", "jendela", "Kosakata HSK 3"),
                        WordToken("花园", "huā yuán", "taman bunga", "Kosakata HSK 3"),
                        WordToken("果然", "guǒ rán", "benar saja / ternyata benar", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_wwin_2",
                    hanzi = "爷爷对小女孩说：“孩子，你开错了窗户。你看，换了一扇窗户，世界是不是就不一样了？”遇到失败请不要难过，打开失败旁边的窗户，也许你就看到了希望。",
                    pinyin = "yé ye duì xiǎo nǚ hái shuō: \"hái zi, nǐ kāi cuò le chuāng hu. nǐ kàn, huàn le yī shàn chuāng hu, shì jiè shì bù shì jiù bù yī yàng le?\" yù dào shī bài qǐng bù yào nán guò, dǎ kāi shī bài páng biān de chuāng hu, yě xǔ nǐ jiù kàn dào le xī wàng.",
                    translation = "Kakek berkata kepada gadis kecil itu: 'Nak, kamu membuka jendela yang salah. Lihat, setelah berganti jendela, bukankah dunianya jadi berbeda?' Saat menghadapi kegagalan janganlah bersedih; bukalah jendela di sebelah kegagalan itu, mungkin kamu akan melihat harapan.",
                    tokens = listOf(
                        WordToken("失败", "shī bài", "kegagalan", "Kosakata HSK 3"),
                        WordToken("希望", "xī wàng", "harapan", "Kosakata HSK 3: 希望")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_wwin_1",
                    questionText = "爷爷把小女孩带到另一扇窗户旁边看到了什么？ (Apa yang dilihat gadis kecil itu setelah kakeknya mengajaknya ke jendela lain?)",
                    options = listOf("一只可爱的小狗 (Seekor anjing lucu)", "美丽的花园和漂亮的花 (Taman bunga yang indah dan bunga-bunga cantik)", "很多小朋友在玩耍 (Banyak anak bermain)", "正在下雨的天空 (Langit hujan)"),
                    correctAnswerIndex = 1,
                    explanation = "Kakeknya mengajaknya melihat taman bunga yang indah di luar jendela lain sehingga hatinya kembali ceria."
                )
            )
        )
    )
}
