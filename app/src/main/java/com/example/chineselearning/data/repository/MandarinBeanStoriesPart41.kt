package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart41: List<Story> by lazy {
    listOf(
        // Cerita HaloHanzi HSK3 #85: Predestination (Jodoh / Takdir)
        Story(
            id = "story_hsk3_predestination",
            titleHanzi = "缘分",
            titlePinyin = "Yuánfèn",
            titleTranslation = "Predestination (Jodoh)",
            level = "HSK 3",
            category = "Berita & Romansa",
            description = "Sepasang suami istri di Chengdu terkejut menemukan bahwa 18 tahun lalu—jauh sebelum saling mengenal—keduanya tanpa sengaja pernah terekam dalam satu foto liburan yang sama di Qingdao.",
            coverEmoji = "💞",
            coverImageRes = R.drawable.cover_story_hsk3_predestination,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_85_1",
                    hanzi = "成都的叶先生和薛女士已经结婚五年了。最近，他们惊喜地发现，他们18年前就有合影了。原来，2000年的时候，两个人只有十多岁，还不认识对方。",
                    pinyin = "Chéngdū de Yè xiānsheng hé Xuē nǚshì yǐjīng jiéhūn wǔ nián le. Zuìjìn, tāmen jīngxǐ de fāxiàn, tāmen shíbā nián qián jiù yǒu héyǐng le. Yuánlái, èrlínglínglíng nián de shíhou, liǎng gè rén zhǐyǒu shí duō suì, hái bù rènshi duìfāng.",
                    translation = "Tuan Ye dan Nyonya Xue dari Chengdu sudah menikah lima tahun. Baru-baru ini mereka terkejut menemukan keduanya sudah pernah berfoto bersama 18 tahun lalu saat masih remaja dan belum saling mengenal.",
                    tokens = listOf(
                        WordToken("结婚", "jiéhūn", "menikah", "Kosakata HSK 3: 结婚"),
                        WordToken("原来", "yuánlái", "ternyata", "Kosakata HSK 4: 原来")
                    )
                ),
                Sentence(
                    id = "s_h3_85_2",
                    hanzi = "那一年，叶先生第一次去青岛旅游，薛女士也和生病的妈妈去青岛旅游。两个人同时在青岛很有名的广场上拍照，妻子的照片无意中拍下了丈夫的身影。",
                    pinyin = "Nà yī nián, Yè xiānsheng dì yī cì qù Qīngdǎo lǚyóu, Xuē nǚshì yě hé shēngbìng de māma qù Qīngdǎo lǚyóu. Liǎng gè rén tóngshí zài Qīngdǎo hěn yǒumíng de guǎngchǎng shàng pāizhào, qīzi de zhàopiàn wúyìzhōng pāixià le zhàngfu de shēnyǐng.",
                    translation = "Tahun itu keduanya sama-sama berwisata ke Qingdao dan berfoto di alun-alun terkenal di waktu bersamaan; foto sang istri tanpa sengaja menangkap sosok suaminya di latar belakang.",
                    tokens = listOf(
                        WordToken("拍照", "pāizhào", "berfoto", "Kosakata HSK 3: 照相"),
                        WordToken("丈夫", "zhàngfu", "suami", "Kosakata HSK 2: 丈夫")
                    )
                ),
                Sentence(
                    id = "s_h3_85_3",
                    hanzi = "十一年以后，他们才在成都认识并且开始谈恋爱，后来结婚生子。他们决定等孩子长大一些，一家人一起再去一次青岛。",
                    pinyin = "Shíyī nián yǐhòu, tāmen cái zài Chéngdū rènshi bìngqiě kāishǐ tán liàn'ài, hòulái jiéhūn shēngzǐ. Tāmen juédìng děng háizi zhǎngdà yīxiē, yī jiā rén yīqǐ zài qù yī cì Qīngdǎo.",
                    translation = "Sebelas tahun kemudian barulah mereka berkenalan di Chengdu, berpacaran, lalu menikah dan memiliki anak. Mereka berencana mengajak keluarga kembali ke Qingdao saat anak mereka sedikit lebih besar.",
                    tokens = listOf(
                        WordToken("认识", "rènshi", "mengenal", "Kosakata HSK 1: 认识"),
                        WordToken("决定", "juédìng", "memutuskan", "Kosakata HSK 3: 决定")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_85_1",
                    questionText = "18年前，他们在哪里无意中拍下了合影？ (Di mana 18 tahun lalu mereka tanpa sengaja terekam dalam satu foto?)",
                    options = listOf("成都 (Chengdu)", "青岛 (Qingdao)", "北京 (Beijing)", "上海 (Shanghai)"),
                    correctAnswerIndex = 1,
                    explanation = "Keduanya tanpa sengaja berfoto di alun-alun terkenal di Qingdao pada tahun 2000."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #86: Is beer liquor? (Apakah Bir Itu Miras?)
        Story(
            id = "story_hsk3_is_beer_liquor",
            titleHanzi = "啤酒是酒吗？",
            titlePinyin = "Píjiǔ Shì Jiǔ ma?",
            titleTranslation = "Is Beer Liquor? (Apakah Bir Itu Miras?)",
            level = "HSK 3",
            category = "Humor & Permainan Kata",
            description = "Dialog kocak antara polisi lalu lintas dan sopir yang mencoba berkelit dari tilang minum bir menggunakan logika permainan kata bahasa Mandarin.",
            coverEmoji = "🍺",
            coverImageRes = R.drawable.cover_story_hsk3_is_beer_liquor,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_86_1",
                    hanzi = "警察：喝酒了？司机：没有！警察：为什么有酒味？司机：喝了杯啤酒。警察：啤酒也是酒。",
                    pinyin = "Jǐngchá: Hējiǔ le? Sījī: Méiyǒu! Jǐngchá: Wèishénme yǒu jiǔwèi? Sījī: Hē le bēi píjiǔ. Jǐngchá: Píjiǔ yě shì jiǔ.",
                    translation = "Polisi: Minum alkohol? Sopir: Tidak! Polisi: Kenapa bau alkohol? Sopir: Cuma minum segelas bir. Polisi: Bir juga minuman beralkohol.",
                    tokens = listOf(
                        WordToken("司机", "sījī", "sopir", "Kosakata HSK 3: 司机"),
                        WordToken("啤酒", "píjiǔ", "bir", "Kosakata HSK 3: 啤酒")
                    )
                ),
                Sentence(
                    id = "s_h3_86_2",
                    hanzi = "司机：请问蜗牛是牛吗？警察：不是。司机：请问酱油是油吗？警察：不是。司机：姑娘是娘吗？警察：不是。",
                    pinyin = "Sījī: Qǐngwèn wōniú shì niú ma? Jǐngchá: Bù shì. Sījī: Qǐngwèn jiàngyóu shì yóu ma? Jǐngchá: Bù shì. Sījī: Gūniang shì niáng ma? Jǐngchá: Bù shì.",
                    translation = "Sopir: Apakah siput (wōniú) itu sapi (niú)? Polisi: Bukan. Sopir: Apakah kecap (jiàngyóu) itu minyak (yóu)? Polisi: Bukan. Sopir: Apakah gadis (gūniang) itu ibu (niáng)? Polisi: Bukan.",
                    tokens = listOf(
                        WordToken("酱油", "jiàngyóu", "kecap asin", "Bumbu dapur Tiongkok"),
                        WordToken("姑娘", "gūniang", "gadis / nona", "Kosakata HSK 4: 姑娘")
                    )
                ),
                Sentence(
                    id = "s_h3_86_3",
                    hanzi = "司机：啤酒是酒吗？警察：不是。司机：那我喝的不是酒，可以走了。警察：……",
                    pinyin = "Sījī: Píjiǔ shì jiǔ ma? Jǐngchá: Bù shì. Sījī: Nà wǒ hē de bù shì jiǔ, kěyǐ zǒu le. Jǐngchá: ...",
                    translation = "Sopir: Jadi apakah bir (píjiǔ) itu alkohol (jiǔ)? Polisi (keceplosan): Bukan. Sopir: Kalau begitu yang kuminum bukan alkohol, aku boleh jalan. Polisi: ...",
                    tokens = listOf(
                        WordToken("警察", "jǐngchá", "polisi", "Kosakata HSK 4: 警察"),
                        WordToken("可以", "kěyǐ", "boleh / bisa", "Kosakata HSK 2: 可以")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_86_1",
                    questionText = "司机用蜗牛、酱油、姑娘的例子想做什么？ (Untuk apa sopir memakai contoh siput, kecap, dan gadis?)",
                    options = listOf("教警察做菜 (Mengajari polisi memasak)", "绕晕警察，狡辩说啤酒不是酒 (Membuat polisi terkecoh agar ikut menjawab bir bukan alkohol)", "介绍动物知识 (Menjelaskan pengetahuan hewan)", "请警察喝酒 (Mengajak polisi minum)"),
                    correctAnswerIndex = 1,
                    explanation = "Sopir menjebak polisi dengan pola pertanyaan 'Bukan' berturut-turut hingga polisi keceplosan menjawab 'Bukan'."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #87: Effort Matters (Usaha Itu Penting / Tiechu Mocheng Zhen)
        Story(
            id = "story_hsk3_effort_matters",
            titleHanzi = "努力很重要",
            titlePinyin = "Nǔlì Hěn Zhòngyào",
            titleTranslation = "Effort Matters (Usaha Itu Penting)",
            level = "HSK 3",
            category = "Sejarah & Motivasi",
            description = "Kisah masa kecil penyair besar Dinasti Tang, Li Bai, yang terinspirasi oleh seorang nenek pengasah batang besi menjadi jarum hingga melahirkan pepatah 'Asal tekun, batang besi pun bisa diasah jadi jarum'.",
            coverEmoji = "🪡",
            coverImageRes = R.drawable.cover_story_hsk3_effort_matters,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_87_1",
                    hanzi = "唐朝大诗人李白小时候不喜欢学习，常常不去上课，到街上玩。一天，李白又没有去上学，在街上东看看、西看看，温暖的阳光、快乐的小鸟、美丽的花草，天气太好了！",
                    pinyin = "Tángcháo dà shīrén Lǐ Bái xiǎoshíhou bù xǐhuan xuéxí, chángcháng bù qù shàngkè, dào jiēshàng wán. Yī tiān, Lǐ Bái yòu méiyǒu qù shàngxué, zài jiēshàng dōng kànkan, xī kànkan, wēnnuǎn de yángguāng, kuàilè de xiǎoniǎo, měilì de huācǎo, tiānqì tài hǎo le!",
                    translation = "Penyair besar Dinasti Tang, Li Bai, saat kecil tidak suka belajar dan sering membolos untuk bermain di jalan. Suatu hari yang cerah ia kembali membolos sambil menikmati pemandangan.",
                    tokens = listOf(
                        WordToken("温暖", "wēnnuǎn", "hangat", "Kosakata HSK 4: 温暖"),
                        WordToken("美丽", "měilì", "indah / cantik", "Kosakata HSK 4: 美丽")
                    )
                ),
                Sentence(
                    id = "s_h3_87_2",
                    hanzi = "在一个小房子门口，坐着一个老婆婆，正在磨非常粗的铁棒。李白走过去问：“老婆婆，您在做什么？”“我要把这个铁棒磨成一根针。”老婆婆问李白：“水滴可以穿透石头，铁棒为什么不能呢？只要我比别人努力，就会成功。”",
                    pinyin = "Zài yī gè xiǎo fángzi ménkǒu, zuò zhe yī gè lǎopópo, zhèngzài mó fēicháng cū de tiěbàng. Lǐ Bái zǒu guòqù wèn: \"Lǎopópo, nín zài zuò shénme?\" \"Wǒ yào bǎ zhège tiěbàng móchéng yī gēn zhēn.\" Lǎopópo wèn Lǐ Bái: \"Shuǐdī kěyǐ chuāntòu shítou, tiěbàng wèishénme bù néng ne? Zhǐyào wǒ bǐ biérén nǔlì, jiù huì chénggōng.\"",
                    translation = "Di depan sebuah rumah kecil, seorang nenek sedang mengasah batang besi tebal menjadi jarum. Sang nenek berkata: \"Tetesan air saja bisa melubangi batu, mengapa batang besi tidak bisa? Asal lebih tekun, pasti berhasil.\"",
                    tokens = listOf(
                        WordToken("努力", "nǔlì", "berusaha keras / tekun", "Kosakata HSK 3: 努力"),
                        WordToken("成功", "chénggōng", "berhasil / sukses", "Kosakata HSK 4: 成功")
                    )
                ),
                Sentence(
                    id = "s_h3_87_3",
                    hanzi = "老婆婆的话，让李白很不好意思，回去以后，再也没有不去学校，学习也特别努力，成了非常有名的大诗人。“只要功夫深，铁杵磨成针。”千年过去，中国人还是非常喜爱这句话。",
                    pinyin = "Lǎopópo de huà, ràng Lǐ Bái hěn bù hǎoyìsi, huíqù yǐhòu, zài yě méiyǒu bù qù xuéxiào, xuéxí yě tèbié nǔlì, chéng le fēicháng yǒumíng de dà shīrén. \"Zhǐyào gōngfu shēn, tiěchǔ móchéng zhēn.\" Qiān nián guòqù, Zhōngguórén háishì fēicháng xǐ'ài zhè jù huà.",
                    translation = "Kata-kata sang nenek membuat Li Bai malu; sejak itu ia rajin belajar hingga menjadi penyair tersohor. Pepatah 'Asal tekun, alu besi pun bisa diasah jadi jarum' tetap dicintai hingga ribuan tahun kemudian.",
                    tokens = listOf(
                        WordToken("有名", "yǒumíng", "terkenal", "Kosakata HSK 3: 有名"),
                        WordToken("喜爱", "xǐ'ài", "menyukai / mencintai", "Kosakata HSK 4: 喜爱")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_87_1",
                    questionText = "老婆婆要把粗铁棒磨成什么？ (Ingin dijadikan apakah batang besi tebal yang diasah sang nenek?)",
                    options = listOf("一把刀 (Sebilah pisau)", "一根针 (Sebatang jarum)", "一个碗 (Sebuah mangkuk)", "一块石头 (Sebongkah batu)"),
                    correctAnswerIndex = 1,
                    explanation = "Sang nenek mengasah batang besi tebal untuk dijadikan jarum jahit."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #88: the unwise choice (Pilihan Tidak Bijak / Maidu Huanzhu)
        Story(
            id = "story_hsk3_unwise_choice",
            titleHanzi = "不聪明的选择",
            titlePinyin = "Bù Cōngmíng de Xuǎnzé",
            titleTranslation = "The Unwise Choice (Pilihan Tidak Bijak)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah peribahasa 'Maidu Huanzhu' (Membeli Kotak, Mengembalikan Mutiara) yang menyindir orang yang hanya menilai penampilan luar dan mengabaikan nilai sejatinya.",
            coverEmoji = "💎",
            coverImageRes = R.drawable.cover_story_hsk3_unwise_choice,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_88_1",
                    hanzi = "春秋的时候，有一个卖珠宝的商人。他用很贵的材料，做成很多漂亮的小盒子，使盒子有香味，然后把珠宝放在盒子里面。",
                    pinyin = "Chūnqiū de shíhou, yǒu yī gè mài zhūbǎo de shāngrén. Tā yòng hěn guì de cáiliào, zuòchéng hěn duō piàoliang de xiǎo hézi, shǐ hézi yǒu xiāngwèi, ránhòu bǎ zhūbǎo fàng zài hézi lǐmiàn.",
                    translation = "Pada zaman Musim Semi dan Gugur, seorang pedagang perhiasan membuat kotak-kotak kecil yang indah dan harum dari bahan mahal untuk menyimpan mutiaranya.",
                    tokens = listOf(
                        WordToken("材料", "cáiliào", "bahan", "Kosakata HSK 4: 材料"),
                        WordToken("盒子", "hézi", "kotak", "Kosakata HSK 4: 盒子")
                    )
                ),
                Sentence(
                    id = "s_h3_88_2",
                    hanzi = "有一次他去卖珠宝。有一个人，看见珠宝盒子特别漂亮，问了多少钱以后，就买了一个。这个人打开盒子，把里面的珠宝拿出来，还给珠宝商人，带走了盒子。",
                    pinyin = "Yǒu yī cì tā qù mài zhūbǎo. Yǒu yī gè rén, kànjiàn zhūbǎo hézi tèbié piàoliang, wèn le duōshao qián yǐhòu, jiù mǎi le yī gè. Zhège rén dǎkāi hézi, bǎ lǐmiàn de zhūbǎo náchūlái, huán gěi zhūbǎo shāngrén, dàizǒu le hézi.",
                    translation = "Suatu kali seorang pembeli terpikat pada kotak perhiasan yang sangat indah itu, membelinya, lalu mengeluarkan mutiaranya untuk dikembalikan pada pedagang dan hanya membawa pulang kotaknya.",
                    tokens = listOf(
                        WordToken("漂亮", "piàoliang", "indah / cantik", "Kosakata HSK 1: 漂亮"),
                        WordToken("还", "huán", "mengembalikan", "Kosakata HSK 3: 还")
                    )
                ),
                Sentence(
                    id = "s_h3_88_3",
                    hanzi = "现在人们说“买椟还珠”，意思是表面重要而不看内容，不要重要的东西而选择不重要的东西，这不聪明。",
                    pinyin = "Xiànzài rénmen shuō \"mǎidúhuánzhū\", yìsi shì yǒude rén zhǐ juéde wàibiǎo zhòngyào ér bù kàn nèiróng, bù yào zhòngyào de dōngxi ér xuǎnzé bù zhòngyào de dōngxi, zhè bù cōngmíng.",
                    translation = "Kini peribahasa 'Maidu Huanzhu' dipakai untuk menyindir orang yang hanya mementingkan penampilan luar dan mengabaikan isi sejatinya.",
                    tokens = listOf(
                        WordToken("内容", "nèiróng", "isi / konten", "Kosakata HSK 4: 内容"),
                        WordToken("选择", "xuǎnzé", "memilih / pilihan", "Kosakata HSK 3: 选择")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_88_1",
                    questionText = "买东西的人最后带走了什么？ (Apa yang akhirnya dibawa pulang oleh si pembeli?)",
                    options = listOf("珠宝 (Perhiasan / mutiara)", "漂亮的盒子 (Kotaknya yang indah saja)", "珠宝和盒子 (Perhiasan dan kotak)", "商人的钱 (Uang pedagang)"),
                    correctAnswerIndex = 1,
                    explanation = "Pembeli itu mengembalikan mutiaranya dan hanya membawa pulang kotak cantiknya."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #89: Learning wisely (Belajar dengan Cerdas / Juyi Fansan)
        Story(
            id = "story_hsk3_learning_wisely",
            titleHanzi = "聪明地学习",
            titlePinyin = "Cōngmíng de Xuéxí",
            titleTranslation = "Learning Wisely (Belajar dengan Cerdas)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Ajaran Konfusius dalam kitab Lunyu yang melahirkan peribahasa 'Juyi Fansan': belajar satu konsep dengan cerdas dan mampu menerapkannya ke berbagai situasi lain.",
            coverEmoji = "📚",
            coverImageRes = R.drawable.cover_story_hsk3_learning_wisely,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_89_1",
                    hanzi = "在《论语》中，孔子对他的学生说，我教你们一个做事情的方法，你们应该聪明地想到别的方法，如果不能，我不会再教你们了。",
                    pinyin = "Zài Lúnyǔ zhōng, Kǒngzǐ duì tā de xuésheng shuō, wǒ jiāo nǐmen yī gè zuò shìqing de fāngfǎ, nǐmen yīnggāi cōngmíng de xiǎngdào biéde fāngfǎ, rúguǒ bù néng, wǒ bù huì zài jiāo nǐmen le.",
                    translation = "Dalam kitab Lunyu, Konfusius berkata kepada murid-muridnya bahwa ketika diajarkan satu cara melakukan sesuatu, mereka harus mampu memikirkan cara-cara lainnya dengan cerdas.",
                    tokens = listOf(
                        WordToken("方法", "fāngfǎ", "metode / cara", "Kosakata HSK 4: 方法"),
                        WordToken("应该", "yīnggāi", "seharusnya", "Kosakata HSK 3: 应该")
                    )
                ),
                Sentence(
                    id = "s_h3_89_2",
                    hanzi = "大家就把孔子的话变成了“举一反三”这个成语，意思是说，学东西，应该聪明地用到很多别的事情上。",
                    pinyin = "Dàjiā jiù bǎ Kǒngzǐ de huà biànchéng le \"jǔyīfǎnsān\" zhège chéngyǔ, yìsi shì shuō, xué dōngxi, yīnggāi cōngmíng de yòngdào hěn duō biéde shìqing shàng.",
                    translation = "Ucapan Konfusius itu melahirkan peribahasa 'Juyi Fansan', yang berarti saat mempelajari sesuatu, kita harus mampu menerapkannya secara cerdas ke banyak hal lain.",
                    tokens = listOf(
                        WordToken("成语", "chéngyǔ", "peribahasa (chengyu)", "Idiom 4 karakter Tiongkok"),
                        WordToken("意思", "yìsi", "arti / makna", "Kosakata HSK 2: 意思")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_89_1",
                    questionText = "“举一反三”是什么意思？ (Apa arti peribahasa 'Juyi Fansan'?)",
                    options = listOf("反复背诵三遍 (Menghafal tiga kali)", "学东西应该聪明地用到很多别的事情上 (Menerapkan apa yang dipelajari secara cerdas ke banyak hal lain)", "只学一件事 (Hanya belajar satu hal)", "不要问老师问题 (Jangan bertanya pada guru)"),
                    correctAnswerIndex = 1,
                    explanation = "Juyi Fansan berarti menarik kesimpulan luas dan menerapkan satu pelajaran ke berbagai situasi lain."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #90: A snake in the drinking cup (Bayangan Busur di Cangkir / Beigong Sheying)
        Story(
            id = "story_hsk3_snake_in_cup",
            titleHanzi = "杯子里的蛇",
            titlePinyin = "Bēizi Lǐ de Shé",
            titleTranslation = "A Snake in the Drinking Cup (Bayangan Busur di Cangkir)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah peribahasa 'Beigong Sheying': sahabat Yue Guang jatuh sakit parah karena mengira bayangan busur di dinding adalah ular di dalam cangkir minumannya.",
            coverEmoji = "🐍",
            coverImageRes = R.drawable.cover_story_hsk3_snake_in_cup,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_90_1",
                    hanzi = "乐广有一个好朋友，很长时间不来看乐广。乐广问他为什么，朋友回答：“以前在你家，你请我喝酒，喝酒的时候，我看见杯里边有一条蛇，心里很害怕，喝了以后，就生了重病。”",
                    pinyin = "Yuè Guǎng yǒu yī gè hǎo péngyou, hěn cháng shíjiān bù lái kàn Yuè Guǎng. Yuè Guǎng wèn tā wèishénme, péngyou huídá: \"Yǐqián zài nǐ jiā, nǐ qǐng wǒ hējiǔ, hējiǔ de shíhou, wǒ kànjiàn bēi lǐbian yǒu yī tiáo shé, xīnlǐ hěn hàipà, hē le yǐhòu, jiù shēng le zhòngbìng.\"",
                    translation = "Sahabat Yue Guang lama tidak berkunjung. Saat ditanya, ia mengaku dulu melihat seekor ular di dalam cangkirnya ketika dijamu di rumah Yue Guang hingga jatuh sakit parah karena ketakutan.",
                    tokens = listOf(
                        WordToken("杯子", "bēizi", "cangkir / gelas", "Kosakata HSK 1: 杯子"),
                        WordToken("害怕", "hàipà", "takut", "Kosakata HSK 3: 害怕")
                    )
                ),
                Sentence(
                    id = "s_h3_90_2",
                    hanzi = "乐广家的墙上有弓，弓上画着一条蛇。乐广猜杯中的蛇就是弓的影子。他在一样的地方又请那位朋友喝酒，对朋友说：“杯中是否又看见了什么东西？”朋友回答：“我看见的跟上次一样。”乐广就告诉他为什么，客人听了心情好了，重病也好了。",
                    pinyin = "Yuè Guǎng jiā de qiáng shàng yǒu gōng, gōng shàng huà zhe yī tiáo shé. Yuè Guǎng cāi bēi zhōng de shé jiùshì gōng de yǐngzi. Tā zài yīyàng de dìfang yòu qǐng nà wèi péngyou hējiǔ, duì péngyou shuō: \"Bēi zhōng shìfǒu yòu kànjiàn le shénme dōngxi?\" Péngyou huídá: \"Wǒ kànjiàn de gēn shàngcì yīyàng.\" Yuè Guǎng jiù gàosu tā wèishénme, kèrén tīng le xīnqíng hǎo le, zhòngbìng yě hǎo le.",
                    translation = "Yue Guang menyadari di dinding tergantung busur bergambar ular dan bayangannya terpantul di cangkir. Ia mengundang sahabatnya duduk di tempat sama lalu menjelaskan kenyataannya, sehingga sang sahabat lega dan sembuh seketika.",
                    tokens = listOf(
                        WordToken("心情", "xīnqíng", "suasana hati", "Kosakata HSK 4: 心情"),
                        WordToken("客人", "kèrén", "tamu", "Kosakata HSK 3: 客人")
                    )
                ),
                Sentence(
                    id = "s_h3_90_3",
                    hanzi = "现在人们用“杯弓蛇影”说一些人因为一点儿事情就怀疑，这是不对的。",
                    pinyin = "Xiànzài rénmen yòng \"bēigōngshéyǐng\" shuō yīxiē rén yīnwèi yīdiǎnr shìqing jiù huáiyí, zhè shì bù duì de.",
                    translation = "Kini orang memakai peribahasa 'Beigong Sheying' untuk menggambarkan sikap mudah curiga atau ketakutan berlebihan karena hal sepele.",
                    tokens = listOf(
                        WordToken("怀疑", "huáiyí", "curiga / ragu", "Kosakata HSK 4: 怀疑"),
                        WordToken("一样", "yīyàng", "sama", "Kosakata HSK 3: 一样")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_90_1",
                    questionText = "朋友在杯子里看到的“蛇”其实是什么？ (Sebenarnya apakah 'ular' yang dilihat sang teman di dalam cangkir?)",
                    options = listOf("一条真蛇 (Ular sungguhan)", "墙上画着蛇的弓的影子 (Bayangan busur bergambar ular di dinding)", "一根树枝 (Ranting pohon)", "茶叶 (Daun teh)"),
                    correctAnswerIndex = 1,
                    explanation = "Sosok ular di dalam cangkir ternyata hanyalah pantulan bayangan busur yang tergantung di dinding."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #91: Waiting for the hare (Menunggu Kelinci / Shouzhu Daitu)
        Story(
            id = "story_hsk3_waiting_for_hare",
            titleHanzi = "等兔子",
            titlePinyin = "Děng Tùzi",
            titleTranslation = "Waiting for the Hare (Menunggu Kelinci)",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah klasik dari Han Feizi tentang petani yang berhenti bekerja dan terus menunggu di samping pohon berharap kelinci lain menabrak batang pohon lagi.",
            coverEmoji = "🐇",
            coverImageRes = R.drawable.cover_story_hsk3_waiting_for_hare,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_91_1",
                    hanzi = "战国时候的一个农民，他的田中有一棵树。一天，他看见一只跑得很快的兔子。兔子撞到了树上，死了。所以，农民就每天在树边等，等啊等，希望能再等到一只兔子。",
                    pinyin = "Zhànguó shíhou de yī gè nóngmín, tā de tiánzhōng yǒu yī kē shù. Yī tiān, tā kànjiàn yī zhī pǎo de hěn kuài de tùzi. Tùzi zhuàngdào le shù shàng, sǐ le. Suǒyǐ, nóngmín jiù měitiān zài shùbiān děng, děng a děng, xīwàng néng zài děngdào yī zhī tùzi.",
                    translation = "Pada zaman Negara-Negara Berperang, seorang petani melihat seekor kelinci berlari kencang lalu menabrak pohon di ladangnya hingga mati. Sejak itu ia menunggu di tepi pohon setiap hari berharap mendapat kelinci lagi.",
                    tokens = listOf(
                        WordToken("兔子", "tùzi", "kelinci", "Hewan bertelinga panjang"),
                        WordToken("希望", "xīwàng", "berharap", "Kosakata HSK 2: 希望")
                    )
                ),
                Sentence(
                    id = "s_h3_91_2",
                    hanzi = "当然不可能等到第二只兔子！他被大家笑话。“守株待兔”意思是不努力就想成功，也是说总是用一个方法，不想新的方法。这是《韩非子》里的故事。",
                    pinyin = "Dāngrán bù kěnéng děngdào dì èr zhī tùzi! Tā bèi dàjiā xiàohua. \"Shǒuzhūdàitù\" yìsi shì bù nǔlì jiù xiǎng chénggōng, yě shì shuō zǒngshì yòng yī gè fāngfǎ, bù xiǎng xīn de fāngfǎ. Zhè shì Hánfēizǐ lǐ de gùshi.",
                    translation = "Tentu saja kelinci kedua tak pernah datang dan ia menjadi bahan tertawaan. Peribahasa 'Shouzhu Daitu' dari Han Feizi menyindir orang yang ingin sukses tanpa berusaha atau terpaku pada satu cara lama.",
                    tokens = listOf(
                        WordToken("笑话", "xiàohua", "menertawakan / lelucon", "Kosakata HSK 4: 笑话"),
                        WordToken("总是", "zǒngshì", "selalu", "Kosakata HSK 3: 总是")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_91_1",
                    questionText = "“守株待兔”比喻什么？ (Apa yang dikiaskan oleh peribahasa 'Shouzhu Daitu'?)",
                    options = listOf("爱护小动物 (Menyayangi hewan kecil)", "不努力就想成功，或总用老方法不思变通 (Ingin sukses tanpa berusaha atau terpaku pada satu cara lama)", "种树很重要 (Menanam pohon itu penting)", "跑步要小心 (Berhati-hati saat berlari)"),
                    correctAnswerIndex = 1,
                    explanation = "Shouzhu Daitu menyindir orang yang hanya menunggu keberuntungan tanpa berusaha."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #92: 88-year-old lady opts to travel the world (Nenek 88 Tahun Jual Rumah untuk Keliling Dunia)
        Story(
            id = "story_hsk3_88yo_travel_world",
            titleHanzi = "88岁老人卖房旅游",
            titlePinyin = "Bāshíbā Suì Lǎorén Màifáng Lǚyóu",
            titleTranslation = "88-Year-Old Lady Travels the World (Nenek 88 Tahun Keliling Dunia)",
            level = "HSK 3",
            category = "Berita & Inspirasi",
            description = "Kisah inspiratif seorang nenek 88 tahun di Hangzhou yang menjual rumahnya untuk berpetualang keliling dunia—dari naik helikopter di pegunungan salju hingga arung jeram gletser di Selandia Baru.",
            coverEmoji = "✈️",
            coverImageRes = R.drawable.cover_story_hsk3_88yo_travel_world,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_92_1",
                    hanzi = "杭州有一位老奶奶已经88岁了，和一般的中国老人不一样，她卖了自己的房子，去全世界旅游。",
                    pinyin = "Hángzhōu yǒu yī wèi lǎonǎinai yǐjīng bāshíbā suì le, hé yībān de Zhōngguó lǎorén bù yīyàng, tā mài le zìjǐ de fángzi, qù quán shìjiè lǚyóu.",
                    translation = "Di Hangzhou ada seorang nenek berusia 88 tahun; berbeda dari kebanyakan lansia lainnya, ia menjual rumahnya untuk berwisata keliling dunia.",
                    tokens = listOf(
                        WordToken("奶奶", "nǎinai", "nenek", "Kosakata HSK 3: 奶奶"),
                        WordToken("旅游", "lǚyóu", "berwisata", "Kosakata HSK 2: 旅游")
                    )
                ),
                Sentence(
                    id = "s_h3_92_2",
                    hanzi = "她从2009年开始出国旅游，在美国、瑞士坐直升飞机上雪山，在新西兰的冰河漂流探险……10年时间，她已经去了十多个国家。今年，她准备去日本。",
                    pinyin = "Tā cóng èrlínglíngjiǔ nián kāishǐ chūguó lǚyóu, zài Měiguó, Ruìshì zuò zhíshēngfēijī shàng xuěshān, zài Xīnxīlán de bīnghé piāoliú tànxiǎn... Shí nián shíjiān, tā yǐjīng qù le shí duō gè guójiā. Jīnnián, tā zhǔnbèi qù Rìběn.",
                    translation = "Sejak 2009 ia berkelana ke luar negeri: naik helikopter ke gunung salju di AS dan Swiss, serta berpetualang di gletser Selandia Baru. Dalam 10 tahun ia telah mengunjungi lebih dari sepuluh negara, dan tahun ini bersiap ke Jepang.",
                    tokens = listOf(
                        WordToken("出国", "chūguó", "ke luar negeri", "Kosakata HSK 4: 出国"),
                        WordToken("国家", "guójiā", "negara", "Kosakata HSK 3: 国家")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_92_1",
                    questionText = "这位88岁的老奶奶今年准备去哪个国家旅游？ (Ke negara mana nenek 88 tahun ini berencana berwisata tahun ini?)",
                    options = listOf("美国 (Amerika Serikat)", "瑞士 (Swiss)", "新西兰 (Selandia Baru)", "日本 (Jepang)"),
                    correctAnswerIndex = 3,
                    explanation = "Teks menutup dengan kalimat: '今年，她准备去日本'."
                )
            )
        )
    )
}
