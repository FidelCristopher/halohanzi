package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart39: List<Story> by lazy {
    listOf(
        // Cerita HaloHanzi HSK3 #68: Please Give Polar Bear A Home (Beri Beruang Kutub Rumah)
        Story(
            id = "story_hsk3_polar_bear_home",
            titleHanzi = "请给北极熊一个家",
            titlePinyin = "Qǐng Gěi Běijíxióng Yī Gè Jiā",
            titleTranslation = "Please Give Polar Bear a Home (Beri Beruang Kutub Rumah)",
            level = "HSK 3",
            category = "Berita & Lingkungan",
            description = "Pemanasan global membuat es di Kutub Utara terus mencair hingga induk dan anak beruang kutub kehilangan rumah serta makanan—seruan untuk menjaga lingkungan.",
            coverEmoji = "🐻‍❄️",
            coverImageRes = R.drawable.cover_story_hsk3_polar_bear_home,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_68_1",
                    hanzi = "这张照片里，北极熊妈妈抱着自己的孩子，小心地站在很小的一块冰上，这是它们能找到的最大的冰了。极冷的北极，在这个夏天温度甚至达到了32°C。",
                    pinyin = "Zhè zhāng zhàopiàn lǐ, běijíxióng māma bào zhe zìjǐ de háizi, xiǎoxīn de zhàn zài hěn xiǎo de yī kuài bīng shàng, zhè shì tāmen néng zhǎodào de zuì dà de bīng le. Jílěng de Běijí, zài zhège xiàtiān wēndù shènzhì dádào le sānshí'èr dù.",
                    translation = "Di foto ini, induk beruang kutub memeluk anaknya sambil berdiri hati-hati di atas bongkahan es kecil. Kutub Utara yang biasanya sangat dingin bahkan mencapai suhu 32°C pada musim panas ini.",
                    tokens = listOf(
                        WordToken("照片", "zhàopiàn", "foto", "Kosakata HSK 3: 照片"),
                        WordToken("温度", "wēndù", "suhu", "Kosakata HSK 4: 温度")
                    )
                ),
                Sentence(
                    id = "s_h3_68_2",
                    hanzi = "气温越来越高，冰越来越少。它们没有其他地方可以去，只能在这里暂时休息一下。但是，冰还在不断地融化。不久后，它们就要去找一块新的冰。",
                    pinyin = "Qìwēn yuèláiyuè gāo, bīng yuèláiyuè shǎo. Tāmen méiyǒu qítā dìfang kěyǐ qù, zhǐ néng zài zhèlǐ zànshí xiūxi yīxià. Dànshì, bīng hái zài bùduàn de rónghuà. Bùjiǔ hòu, tāmen jiù yào qù zhǎo yī kuài xīn de bīng.",
                    translation = "Suhu udara kian tinggi dan es kian sedikit. Mereka tak punya tempat lain dan hanya bisa beristirahat sementara di sana, padahal es terus mencair.",
                    tokens = listOf(
                        WordToken("休息", "xiūxi", "beristirahat", "Kosakata HSK 2: 休息"),
                        WordToken("融化", "rónghuà", "mencair", "Kosakata lingkungan: 融化")
                    )
                ),
                Sentence(
                    id = "s_h3_68_3",
                    hanzi = "没有冰就没有家，但是比没有家更让北极熊害怕的是没有食物。冰越来越少，冰上的动物也越来越少。北极熊根本找不到食物，它们又累又饿。北极熊瘦得让人心疼！请保护环境，还北极熊一个家！",
                    pinyin = "Méiyǒu bīng jiù méiyǒu jiā, dànshì bǐ méiyǒu jiā gèng ràng běijíxióng hàipà de shì méiyǒu shíwù. Bīng yuèláiyuè shǎo, bīng shàng de dòngwù yě yuèláiyuè shǎo. Běijíxióng gēnběn zhǎobudào shíwù, tāmen yòu lèi yòu è. Běijíxióng shòu de ràng rén xīnténg! Qǐng bǎohù huánjìng, huán běijíxióng yī gè jiā!",
                    translation = "Tanpa es tidak ada rumah, namun yang lebih menakutkan bagi beruang kutub adalah ketiadaan makanan. Mereka kelelahan, kelaparan, dan kurus hingga menyayat hati. Mari lindungi lingkungan dan kembalikan rumah beruang kutub!",
                    tokens = listOf(
                        WordToken("保护", "bǎohù", "melindungi", "Kosakata HSK 4: 保护"),
                        WordToken("环境", "huánjìng", "lingkungan", "Kosakata HSK 3: 环境")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_68_1",
                    questionText = "比没有家更让北极熊害怕的是什么？ (Apa yang lebih menakutkan bagi beruang kutub daripada tidak punya rumah?)",
                    options = listOf("天气太冷 (Cuaca terlalu dingin)", "没有食物 (Tidak ada makanan)", "游客拍照 (Turis mengambil foto)", "游泳太累 (Berenang terlalu lelah)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyatakan: '比没有家更让北极熊害怕的是没有食物'."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #69: "Beehive" Building (Gedung Sarang Lebah)
        Story(
            id = "story_hsk3_beehive_building",
            titleHanzi = "“蜂巢”大楼",
            titlePinyin = "\"Fēngcháo\" Dàlóu",
            titleTranslation = "\"Beehive\" Building (Gedung \"Sarang Lebah\")",
            level = "HSK 3",
            category = "Gaya Hidup & Kota",
            description = "Sebuah gedung 32 lantai dengan lebih dari 700 unit kecil di Chongqing viral karena tampak seperti sarang lebah—cerminan tingginya biaya hunian bagi anak muda di kota besar.",
            coverEmoji = "🏢",
            coverImageRes = R.drawable.cover_story_hsk3_beehive_building,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_69_1",
                    hanzi = "重庆最近有一栋大楼“火”了。这栋大楼一共有32层，每一层有23户，每户只有20平方米左右，一共住了700多户。",
                    pinyin = "Chóngqìng zuìjìn yǒu yī dòng dàlóu \"huǒ\" le. Zhè dòng dàlóu yīgòng yǒu sānshí'èr céng, měi yī céng yǒu èrshísān hù, měi hù zhǐyǒu èrshí píngfāngmǐ zuǒyòu, yīgòng zhù le qībǎi duō hù.",
                    translation = "Baru-baru ini sebuah gedung di Chongqing menjadi viral. Gedung ini memiliki 32 lantai dengan 23 unit per lantai, masing-masing hanya sekitar 20 meter persegi, dihuni lebih dari 700 keluarga.",
                    tokens = listOf(
                        WordToken("最近", "zuìjìn", "baru-baru ini", "Kosakata HSK 3: 最近"),
                        WordToken("一共", "yīgòng", "total / seluruhnya", "Kosakata HSK 3: 一共")
                    )
                ),
                Sentence(
                    id = "s_h3_69_2",
                    hanzi = "远看，这栋楼的窗户密密麻麻，像蜂巢一样，所以被称为“蜂巢”大楼。在这里住的人大多数是附近的大学生和年轻的上班族。",
                    pinyin = "Yuǎn kàn, zhè dòng lóu de chuānghu mìmìmámá, xiàng fēngcháo yīyàng, suǒyǐ bèi chēngwéi \"fēngcháo\" dàlóu. Zài zhèlǐ zhù de rén dàduōshù shì fùjìn de dàxuéshēng hé niánqīng de shàngbānzú.",
                    translation = "Dari jauh jendela-jendelanya tampak rapat seperti sarang lebah sehingga dijuluki gedung 'Sarang Lebah'. Mayoritas penghuninya adalah mahasiswa sekitar dan pekerja kantoran muda.",
                    tokens = listOf(
                        WordToken("附近", "fùjìn", "sekitar / dekat", "Kosakata HSK 3: 附近"),
                        WordToken("年轻", "niánqīng", "muda", "Kosakata HSK 3: 年轻")
                    )
                ),
                Sentence(
                    id = "s_h3_69_3",
                    hanzi = "这样的大楼以前在香港比较多，现在很多内地大城市也越来越多了。因为城市发展快，房子也开始越来越贵，在大城市工作和上学的人不能负担，只能选择这种小房子居住。",
                    pinyin = "Zhèyàng de dàlóu yǐqián zài Xiānggǎng bǐjiào duō, xiànzài hěn duō Nèidì dà chéngshì yě yuèláiyuè duō le. Yīnwèi chéngshì fāzhǎn kuài, fángzi yě kāishǐ yuèláiyuè guì, zài dà chéngshì gōngzuò hé shàngxué de rén bù néng fùdān, zhǐ néng xuǎnzé zhè zhǒng xiǎo fángzi jūzhù.",
                    translation = "Gedung semacam ini dulunya banyak di Hong Kong, kini juga kian banyak di kota besar daratan Tiongkok karena harga hunian makin mahal sehingga pekerja dan pelajar hanya mampu memilih unit kecil.",
                    tokens = listOf(
                        WordToken("城市", "chéngshì", "kota", "Kosakata HSK 3: 城市"),
                        WordToken("发展", "fāzhǎn", "berkembang", "Kosakata HSK 4: 发展")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_69_1",
                    questionText = "住在这栋“蜂巢”大楼里的大多数是什么人？ (Siapa mayoritas penghuni gedung 'Sarang Lebah' ini?)",
                    options = listOf("退休老人 (Lansia pensiunan)", "附近的大学生和年轻的上班族 (Mahasiswa sekitar dan pekerja muda)", "外国游客 (Turis asing)", "小学生 (Anak SD)"),
                    correctAnswerIndex = 1,
                    explanation = "Mayoritas penghuninya adalah mahasiswa sekitar dan pekerja kantoran muda yang mencari hunian terjangkau."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #70: The warmth of a delivery man (Kehangatan Seorang Kurir)
        Story(
            id = "story_hsk3_delivery_warmth",
            titleHanzi = "外卖员的温暖",
            titlePinyin = "Wàimàiyuán de Wēnnuǎn",
            titleTranslation = "The Warmth of a Delivery Man (Kehangatan Seorang Kurir)",
            level = "HSK 3",
            category = "Berita & Kemanusiaan",
            description = "Saat seorang gadis di Chengdu demam tinggi tengah malam dan semua apotek tutup, seorang kurir langsung mengantarnya ke rumah sakit, menemaninya berobat, lalu mengantarnya pulang.",
            coverEmoji = "🛵",
            coverImageRes = R.drawable.cover_story_hsk3_delivery_warmth,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_70_1",
                    hanzi = "住在成都的一个女孩半夜突然发高烧，就在手机上点外卖，请外卖员帮忙买退烧药。",
                    pinyin = "Zhù zài Chéngdū de yī gè nǚhái bànyè tūrán fā gāoshāo, jiù zài shǒujī shàng diǎn wàimài, qǐng wàimàiyuán bāngmáng mǎi tuìshāoyào.",
                    translation = "Seorang gadis di Chengdu tiba-tiba demam tinggi tengah malam, lalu memesan lewat aplikasi meminta kurir membelikan obat penurun panas.",
                    tokens = listOf(
                        WordToken("发烧", "fāshāo", "demam", "Kosakata HSK 3: 发烧"),
                        WordToken("帮忙", "bāngmáng", "membantu", "Kosakata HSK 3: 帮忙")
                    )
                ),
                Sentence(
                    id = "s_h3_70_2",
                    hanzi = "收到订单的外卖员马上开始找药店买药，但是附近的药店都已经关门了，外卖员直接把女孩送去了医院，并且一直在女孩身边陪伴。",
                    pinyin = "Shōudào dìngdān de wàimàiyuán mǎshàng kāishǐ zhǎo yàodiàn mǎi yào, dànshì fùjìn de yàodiàn dōu yǐjīng guānmén le, wàimàiyuán zhíjiē bǎ nǚhái sòng qù le yīyuàn, bìngqiě yīzhí zài nǚhái shēnbiān péibàn.",
                    translation = "Kurir yang menerima pesanan segera mencari apotek, tetapi semua apotek sekitar sudah tutup. Ia langsung mengantar gadis itu ke rumah sakit dan terus menemaninya.",
                    tokens = listOf(
                        WordToken("马上", "mǎshàng", "segera", "Kosakata HSK 3: 马上"),
                        WordToken("医院", "yīyuàn", "rumah sakit", "Kosakata HSK 1: 医院")
                    )
                ),
                Sentence(
                    id = "s_h3_70_3",
                    hanzi = "女孩看完病之后，外卖员又把她送回了家。大家都称赞这个外卖员，他说这只是举手之劳罢了。",
                    pinyin = "Nǚhái kànwán bìng zhīhòu, wàimàiyuán yòu bǎ tā sòng huí le jiā. Dàjiā dōu chēngzàn zhège wàimàiyuán, tā shuō zhè zhǐshì jǔshǒuzhīláo bàle.",
                    translation = "Setelah gadis itu selesai berobat, sang kurir mengantarnya pulang ke rumah. Semua orang memujinya, namun ia rendah hati menyebutnya sekadar bantuan kecil.",
                    tokens = listOf(
                        WordToken("称赞", "chēngzàn", "memuji", "Kosakata HSK 5: 称赞"),
                        WordToken("举手之劳", "jǔshǒuzhīláo", "bantuan kecil / hal sepele", "Idiom kerendahan hati")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_70_1",
                    questionText = "药店都关门以后，外卖员做了什么？ (Apa yang dilakukan kurir setelah semua apotek tutup?)",
                    options = listOf("取消了订单 (Membatalkan pesanan)", "直接把女孩送去医院并陪伴她，看完病再送回家 (Langsung mengantar gadis itu ke rumah sakit, menemaninya, lalu mengantarnya pulang)", "让女孩自己去医院 (Menyuruh gadis itu pergi sendiri)", "等到天亮再买药 (Menunggu sampai pagi)"),
                    correctAnswerIndex = 1,
                    explanation = "Kurir berhati mulia itu langsung mengantar gadis tersebut ke rumah sakit, menemaninya, lalu mengantarnya pulang."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #71: Beginning of Autumn (Liqiu / Awal Musim Gugur)
        Story(
            id = "story_hsk3_beginning_autumn",
            titleHanzi = "立秋",
            titlePinyin = "Lìqiū",
            titleTranslation = "Beginning of Autumn (Liqiu / Awal Musim Gugur)",
            level = "HSK 3",
            category = "Budaya & Tradisi",
            description = "Mengenal Liqiu, istilah matahari ke-13 dalam kalender tradisional Tiongkok yang menandai pergantian dari cuaca panas menuju sejuk.",
            coverEmoji = "🍁",
            coverImageRes = R.drawable.cover_story_hsk3_beginning_autumn,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_71_1",
                    hanzi = "立秋是农历二十四节气中的第十三个节气，也是秋天的第一个节气。",
                    pinyin = "Lìqiū shì nónglì èrshísì jiéqì zhōng de dì shísān gè jiéqì, yě shì qiūtiān de dì yī gè jiéqì.",
                    translation = "Liqiu adalah istilah matahari ke-13 dari 24 istilah matahari dalam kalender lunar, sekaligus yang pertama di musim gugur.",
                    tokens = listOf(
                        WordToken("立秋", "Lìqiū", "Awal Musim Gugur", "Salah satu dari 24 Jieqi"),
                        WordToken("节气", "jiéqì", "istilah matahari (kalender tradisional)", "Penanda musim tradisional Tiongkok")
                    )
                ),
                Sentence(
                    id = "s_h3_71_2",
                    hanzi = "“秋”的意思是热的天气过去，凉快的天气到来。立秋以后，天气依然很热，但是还是有变化，中午热，早上和晚上凉快。",
                    pinyin = "\"Qiū\" de yìsi shì rè de tiānqì guòqù, liángkuai de tiānqì dàolái. Lìqiū yǐhòu, tiānqì yīrán hěn rè, dànshì háishì yǒu biànhuà, zhōngwǔ rè, zǎoshang hé wǎnshang liángkuai.",
                    translation = "'Qiu' berarti cuaca panas berlalu dan udara sejuk datang. Setelah Liqiu cuaca memang masih panas di siang hari, tetapi pagi dan malam mulai terasa sejuk.",
                    tokens = listOf(
                        WordToken("凉快", "liángkuai", "sejuk", "Kosakata HSK 4: 凉快"),
                        WordToken("变化", "biànhuà", "perubahan", "Kosakata HSK 3: 变化")
                    )
                ),
                Sentence(
                    id = "s_h3_71_3",
                    hanzi = "这个时候，人们也开始想吃更多东西来补充营养，为寒冷的天气做准备。",
                    pinyin = "Zhège shíhou, rénmen yě kāishǐ xiǎng chī gèng duō dōngxi lái bǔchōng yíngyǎng, wèi hánlěng de tiānqì zuò zhǔnbèi.",
                    translation = "Pada saat ini orang-orang mulai ingin makan lebih banyak untuk menambah nutrisi sebagai persiapan menghadapi cuaca dingin.",
                    tokens = listOf(
                        WordToken("营养", "yíngyǎng", "nutrisi / gizi", "Kosakata HSK 4: 营养"),
                        WordToken("准备", "zhǔnbèi", "persiapan", "Kosakata HSK 2: 准备")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_71_1",
                    questionText = "立秋以后，天气有什么变化？ (Bagaimana perubahan cuaca setelah Liqiu?)",
                    options = listOf("马上开始下雪 (Langsung turun salju)", "中午热，早上和晚上凉快 (Siang hari panas, pagi dan malam sejuk)", "全天都非常冷 (Dingin sepanjang hari)", "每天都下大雨 (Hujan deras setiap hari)"),
                    correctAnswerIndex = 1,
                    explanation = "Setelah Liqiu, siang hari tetap panas tetapi pagi dan malam mulai sejuk."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #72: Protect from the sun (Perlindungan dari Sinar Matahari)
        Story(
            id = "story_hsk3_sun_protection",
            titleHanzi = "防晒",
            titlePinyin = "Fángshài",
            titleTranslation = "Protect from the Sun (Perlindungan dari Sinar Matahari)",
            level = "HSK 3",
            category = "Kesehatan & Gaya Hidup",
            description = "Panduan melindungi kulit di puncak musim panas bulan Juli–Agustus: penggunaan tabir surya SPF 30–50, menghindari terik jam 11–15, minum air, dan memakai pelindung.",
            coverEmoji = "☀️",
            coverImageRes = R.drawable.cover_story_hsk3_sun_protection,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_72_1",
                    hanzi = "七月八月，北半球的国家都进入最热的时候。大家需要非常注意的一个问题就是“防晒”。",
                    pinyin = "Qīyuè Bāyuè, běibànqiú de guójiā dōu jìnrù zuì rè de shíhou. Dàjiā xūyào fēicháng zhùyì de yī gè wèntí jiù shì \"fángshài\".",
                    translation = "Pada bulan Juli dan Agustus, negara-negara belahan bumi utara memasuki masa terpanas, sehingga satu hal yang sangat perlu diperhatikan adalah perlindungan dari matahari.",
                    tokens = listOf(
                        WordToken("国家", "guójiā", "negara", "Kosakata HSK 3: 国家"),
                        WordToken("防晒", "fángshài", "melindungi dari matahari", "Kosakata kesehatan: 防晒")
                    )
                ),
                Sentence(
                    id = "s_h3_72_2",
                    hanzi = "防晒霜是我们的第一选择，最好用防晒指数30或者50的防晒霜。在外出前20分钟就应该涂好防晒霜，外出后最好两个小时就补涂一次。最好不要在上午11点到下午3点期间在阳光下活动。",
                    pinyin = "Fángshàishuāng shì wǒmen de dì yī xuǎnzé, zuìhǎo yòng fángshài zhǐshù sānshí huòzhě wǔshí de fángshàishuāng. Zài wàichū qián èrshí fēnzhōng jiù yīnggāi tú hǎo fángshàishuāng, wàichū hòu zuìhǎo liǎng gè xiǎoshí jiù bǔtú yī cì. Zuìhǎo bù yào zài shàngwǔ shíyī diǎn dào xiàwǔ sān diǎn qījiān zài yángguāng xià huódòng.",
                    translation = "Tabir surya SPF 30 atau 50 adalah pilihan utama; oleskan 20 menit sebelum keluar dan ulangi tiap dua jam. Sebaiknya hindari beraktivitas di bawah sinar matahari antara pukul 11 pagi hingga 3 sore.",
                    tokens = listOf(
                        WordToken("或者", "huòzhě", "atau", "Kosakata HSK 3: 或者"),
                        WordToken("活动", "huódòng", "aktivitas / kegiatan", "Kosakata HSK 4: 活动")
                    )
                ),
                Sentence(
                    id = "s_h3_72_3",
                    hanzi = "除了防晒霜，大家应该避开阳光，呆在室内或者阴凉的地方。当然，多喝水也是很重要的。戴帽子、打伞、穿长袖衣服和长裤，都是很好的防晒方法。",
                    pinyin = "Chúle fángshàishuāng, dàjiā yīnggāi bìkāi yángguāng, dāi zài shìnèi huòzhě yīnliáng de dìfang. Dāngrán, duō hē shuǐ yě shì hěn zhòngyào de. Dài màozi, dǎ sǎn, chuān chángxiù yīfu hé chángkù, dōu shì hěn hǎo de fángshài fāngfǎ.",
                    translation = "Selain tabir surya, berteduhlah di dalam ruangan atau tempat sejuk, perbanyak minum air, serta kenakan topi, payung, dan pakaian lengan panjang.",
                    tokens = listOf(
                        WordToken("除了", "chúle", "selain", "Kosakata HSK 3: 除了"),
                        WordToken("帽子", "màozi", "topi", "Kosakata HSK 3: 帽子")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_72_1",
                    questionText = "外出前多长时间应该涂好防晒霜？ (Berapa lama sebelum keluar rumah sebaiknya mengoleskan tabir surya?)",
                    options = listOf("5分钟 (5 menit)", "20分钟 (20 menit)", "2小时 (2 jam)", "外出后再涂 (Setelah keluar rumah)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyarankan mengoleskan tabir surya 20 menit sebelum keluar rumah."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #73: Buy car (Membeli Mobil)
        Story(
            id = "story_hsk3_buy_car",
            titleHanzi = "买车",
            titlePinyin = "Mǎi Chē",
            titleTranslation = "Buy Car (Membeli Mobil)",
            level = "HSK 3",
            category = "Humor & Kehidupan",
            description = "Seorang pria kekurangan 2 yuan untuk membeli mobil seharga 100.000 yuan dan memintanya pada pengemis—lalu si pengemis malah memberinya 4 yuan sambil menitip dibelikan satu juga!",
            coverEmoji = "🚗",
            coverImageRes = R.drawable.cover_story_hsk3_buy_car,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_73_1",
                    hanzi = "一个男人去买车，需要10万元，可这个人只带了现金99998元，就差2元钱！",
                    pinyin = "Yī gè nánrén qù mǎi chē, xūyào shí wàn yuán, kě zhège rén zhǐ dài le xiànjīn jiǔwàn jiǔqiān jiǔbǎi jiǔshíbā yuán, jiù chà liǎng yuán qián!",
                    translation = "Seorang pria pergi membeli mobil seharga 100.000 yuan, tetapi ia hanya membawa uang tunai 99.998 yuan—kurang 2 yuan saja!",
                    tokens = listOf(
                        WordToken("现金", "xiànjīn", "uang tunai", "Kosakata HSK 4: 现金"),
                        WordToken("差", "chà", "kurang", "Kosakata HSK 3: 差")
                    )
                ),
                Sentence(
                    id = "s_h3_73_2",
                    hanzi = "突然，他发现门口有一个乞丐，就过去对乞丐说：“求你了，给我2元钱吧，我要买车！”",
                    pinyin = "Tūrán, tā fāxiàn ménkǒu yǒu yī gè qǐgài, jiù guòqù duì qǐgài shuō: \"Qiú nǐ le, gěi wǒ liǎng yuán qián ba, wǒ yào mǎi chē!\"",
                    translation = "Tiba-tiba ia melihat seorang pengemis di depan pintu, lalu menghampirinya dan berkata: \"Kumohon, berilah aku 2 yuan, aku mau membeli mobil!\"",
                    tokens = listOf(
                        WordToken("乞丐", "qǐgài", "pengemis", "Kosakata cerita: 乞丐"),
                        WordToken("求", "qiú", "memohon", "Kosakata HSK 4: 求")
                    )
                ),
                Sentence(
                    id = "s_h3_73_3",
                    hanzi = "乞丐听后，大方地拿出4元钱递给他，说：“帮我也买一辆。”",
                    pinyin = "Qǐgài tīng hòu, dàfang de náchū sì yuán qián dì gěi tā, shuō: \"Bāng wǒ yě mǎi yī liàng.\"",
                    translation = "Mendengar itu, si pengemis dengan murah hati mengeluarkan 4 yuan dan memberikannya sambil berkata: \"Tolong belikan aku satu unit juga.\"",
                    tokens = listOf(
                        WordToken("大方", "dàfang", "murah hati / dermawan", "Kosakata HSK 4: 大方"),
                        WordToken("辆", "liàng", "kata satuan untuk kendaraan", "Kosakata HSK 3: 辆")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_73_1",
                    questionText = "乞丐为什么给了男人4元钱？ (Mengapa pengemis itu memberi pria tersebut 4 yuan?)",
                    options = listOf("他以为一辆车只要2元，想让男人帮他也买一辆 (Ia mengira satu mobil hanya 2 yuan dan menitip dibelikan satu juga)", "他没有2元零钱 (Ia tidak punya uang pas)", "他是男人的朋友 (Ia teman pria itu)", "他想借钱给男人 (Ia ingin meminjamkan uang)"),
                    correctAnswerIndex = 0,
                    explanation = "Pengemis itu salah paham mengira harga mobil hanya 2 yuan, jadi ia memberi 4 yuan agar dibelikan satu juga."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #74: Minor Heat (Xiaoshu / Panas Kecil)
        Story(
            id = "story_hsk3_minor_heat",
            titleHanzi = "小暑",
            titlePinyin = "Xiǎoshǔ",
            titleTranslation = "Minor Heat (Xiaoshu / Panas Kecil)",
            level = "HSK 3",
            category = "Budaya & Tradisi",
            description = "Mengenal Xiaoshu, istilah matahari ke-11 pada 6–8 Juli yang menandai awal resmi musim panas, tradisi makan pangsit (jiaozi), dan musim hujan lebat di selatan Tiongkok.",
            coverEmoji = "🥟",
            coverImageRes = R.drawable.cover_story_hsk3_minor_heat,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_74_1",
                    hanzi = "小暑是农历二十四节气的第十一个节气，也是夏天的第五个节气。小暑的到来也表示夏季的正式开始。",
                    pinyin = "Xiǎoshǔ shì nónglì èrshísì jiéqì de dì shíyī gè jiéqì, yě shì xiàtiān de dì wǔ gè jiéqì. Xiǎoshǔ de dàolái yě biǎoshì xiàjì de zhèngshì kāishǐ.",
                    translation = "Xiaoshu adalah istilah matahari ke-11 dalam kalender lunar sekaligus yang kelima di musim panas, yang menandai dimulainya musim panas secara resmi.",
                    tokens = listOf(
                        WordToken("表示", "biǎoshì", "menunjukkan / menandakan", "Kosakata HSK 3: 表示"),
                        WordToken("正式", "zhèngshì", "resmi", "Kosakata HSK 4: 正式")
                    )
                ),
                Sentence(
                    id = "s_h3_74_2",
                    hanzi = "暑，表示炎热的意思，小暑就是小热，还没有特别热。小暑一般是每年的7月6日、7月7日或者7月8日。",
                    pinyin = "Shǔ, biǎoshì yánrè de yìsi, Xiǎoshǔ jiùshì xiǎorè, hái méiyǒu tèbié rè. Xiǎoshǔ yībān shì měinián de qīyuè liù rì, qīyuè qī rì huòzhě qīyuè bā rì.",
                    translation = "'Shu' berarti panas terik, sehingga Xiaoshu berarti panas kecil yang belum terlalu menyengat. Xiaoshu biasanya jatuh pada 6, 7, atau 8 Juli setiap tahun.",
                    tokens = listOf(
                        WordToken("一般", "yībān", "biasanya / umumnya", "Kosakata HSK 3: 一般"),
                        WordToken("特别", "tèbié", "sangat / khusus", "Kosakata HSK 3: 特别")
                    )
                ),
                Sentence(
                    id = "s_h3_74_3",
                    hanzi = "这个节气人们习惯吃饺子。中国南方在这段时间也进入暴雨的季节。",
                    pinyin = "Zhège jiéqì rénmen xíguàn chī jiǎozi. Zhōngguó nánfāng zài zhè duàn shíjiān yě jìnrù bàoyǔ de jìjié.",
                    translation = "Pada masa ini orang-orang terbiasa makan pangsit (jiaozi), sementara Tiongkok bagian selatan memasuki musim hujan lebat.",
                    tokens = listOf(
                        WordToken("习惯", "xíguàn", "terbiasa / kebiasaan", "Kosakata HSK 3: 习惯"),
                        WordToken("南方", "nánfāng", "wilayah selatan", "Kosakata HSK 3: 南方")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_74_1",
                    questionText = "小暑节气人们习惯吃什么？ (Apa makanan yang biasa disantap saat Xiaoshu?)",
                    options = listOf("月饼 (Kue bulan)", "饺子 (Pangsit / Jiaozi)", "汤圆 (Onde-onde)", "粽子 (Bacang)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyebutkan bahwa pada masa Xiaoshu orang-orang terbiasa makan jiaozi (pangsit)."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #75: City or school? (Pilih Kota atau Kampus?)
        Story(
            id = "story_hsk3_city_or_school",
            titleHanzi = "选城市还是选学校？",
            titlePinyin = "Xuǎn Chéngshì Háishì Xuǎn Xuéxiào?",
            titleTranslation = "City or School? (Pilih Kota atau Kampus?)",
            level = "HSK 3",
            category = "Pendidikan & Karier",
            description = "Diskusi hangat calon mahasiswa Tiongkok setelah ujian Gaokao: mana yang lebih penting dalam memilih universitas—reputasi kampus, jurusan, atau kota tempat tinggal?",
            coverEmoji = "🎓",
            coverImageRes = R.drawable.cover_story_hsk3_city_or_school,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_75_1",
                    hanzi = "高考是中国最重要的大学入学考试。最近，一个有名的企业家在演讲的时候说，选学校不是最重要的，他高考的时候只填了北京和上海的学校，就是为了让自己在大城市，可以站得更高，看得更远。",
                    pinyin = "Gāokǎo shì Zhōngguó zuì zhòngyào de dàxué rùxué kǎoshì. Zuìjìn, yī gè yǒumíng de qǐyèjiā zài yǎnjiǎng de shíhou shuō, xuǎn xuéxiào bù shì zuì zhòngyào de, tā gāokǎo de shíhou zhǐ tián le Běijīng hé Shànghǎi de xuéxiào, jiùshì wèile ràng zìjǐ zài dà chéngshì, kěyǐ zhàn de gèng gāo, kàn de gèng yuǎn.",
                    translation = "Gaokao adalah ujian masuk universitas terpenting di Tiongkok. Baru-baru ini seorang pengusaha terkenal bercerita bahwa dulu ia hanya memilih kampus di Beijing dan Shanghai agar bisa berdiri lebih tinggi dan melihat lebih jauh di kota besar.",
                    tokens = listOf(
                        WordToken("重要", "zhòngyào", "penting", "Kosakata HSK 3: 重要"),
                        WordToken("演讲", "yǎnjiǎng", "pidato / ceramah", "Kosakata HSK 5: 演讲")
                    )
                ),
                Sentence(
                    id = "s_h3_75_2",
                    hanzi = "网友们都在讨论，考大学的时候，应该是学校更重要，专业更重要，还是城市更重要。有的人觉得学校更重要，因为好的学校有很好的老师和资源，可以帮助你学到更多的东西。",
                    pinyin = "Wǎngyǒumen dōu zài tǎolùn, kǎo dàxué de shíhou, yīnggāi shì xuéxiào gèng zhòngyào, zhuānyè gèng zhòngyào, háishì chéngshì gèng zhòngyào. Yǒude rén juéde xuéxiào gèng zhòngyào, yīnwèi hǎo de xuéxiào yǒu hěn hǎo de lǎoshī hé zīyuán, kěyǐ bāngzhù nǐ xuédào gèng duō de dōngxi.",
                    translation = "Warganet ramai berdiskusi mana yang lebih penting: kampus, jurusan, atau kota. Sebagian menilai kampus lebih penting karena memiliki dosen dan sumber daya yang unggul.",
                    tokens = listOf(
                        WordToken("专业", "zhuānyè", "jurusan / bidang keahlian", "Kosakata HSK 4: 专业"),
                        WordToken("帮助", "bāngzhù", "membantu", "Kosakata HSK 2: 帮助")
                    )
                ),
                Sentence(
                    id = "s_h3_75_3",
                    hanzi = "有的人觉得专业更重要，如果选自己喜欢的专业，学习过程会非常开心；如果选很好的专业，毕业以后可以找到很好的工作。还有的人觉得城市更重要，因为大城市可以让你看到更大的世界，认识更多更有趣的人，让自己的生活和思想都更丰富。你觉得哪个最重要？",
                    pinyin = "Yǒude rén juéde zhuānyè gèng zhòngyào, rúguǒ xuǎn zìjǐ xǐhuan de zhuānyè, xuéxí guòchéng huì fēicháng kāixīn; rúguǒ xuǎn hěn hǎo de zhuānyè, bìyè yǐhòu kěyǐ zhǎodào hěn hǎo de gōngzuò. Hái yǒude rén juéde chéngshì gèng zhòngyào, yīnwèi dà chéngshì kěyǐ ràng nǐ kàndào gèng dà de shìjiè, rènshi gèng duō gèng yǒuqù de rén, ràng zìjǐ de shēnghuó hé sīxiǎng dōu gèng fēngfù. Nǐ juéde něi gè zuì zhòngyào?",
                    translation = "Sebagian lain menganggap jurusan lebih penting demi kenyamanan belajar dan karier setelah lulus. Ada pula yang memilih kota besar agar wawasan lebih luas dan mengenal banyak orang menarik. Menurutmu mana yang terpenting?",
                    tokens = listOf(
                        WordToken("毕业", "bìyè", "lulus", "Kosakata HSK 4: 毕业"),
                        WordToken("丰富", "fēngfù", "kaya / beragam", "Kosakata HSK 4: 丰富")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_75_1",
                    questionText = "文章讨论了考大学时哪三个重要选择？ (Tiga pilihan penting apa yang dibahas dalam artikel saat masuk universitas?)",
                    options = listOf("学费、宿舍和食堂 (SPP, asrama, kantin)", "学校、专业和城市 (Kampus, jurusan, dan kota)", "老师、同学和书本 (Dosen, teman, buku)", "时间、天气和交通 (Waktu, cuaca, transportasi)"),
                    correctAnswerIndex = 1,
                    explanation = "Artikel membahas perdebatan antara memilih kampus (学校), jurusan (专业), atau kota (城市)."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #76: Pressure (Mengatasi Tekanan)
        Story(
            id = "story_hsk3_pressure",
            titleHanzi = "压力",
            titlePinyin = "Yālì",
            titleTranslation = "Pressure (Mengatasi Tekanan)",
            level = "HSK 3",
            category = "Kesehatan & Pengalaman",
            description = "Seorang pelajar asing di Tiongkok merasa tertekan menghadapi ujian bahasa Mandarin setiap bulan, hingga menemukan yoga sebagai cara efektif meredakan stres dan mendapat banyak teman baru.",
            coverEmoji = "🧘",
            coverImageRes = R.drawable.cover_story_hsk3_pressure,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_76_1",
                    hanzi = "我今年来中国学习汉语，这是我第一次出国。陌生的环境让我很紧张，因为我哪儿都不熟悉。学汉语不容易，每个月都要准备考试，这让我压力很大，状态也很差，经常丢三落四。",
                    pinyin = "Wǒ jīnnián lái Zhōngguó xuéxí Hànyǔ, zhè shì wǒ dì yī cì chūguó. Mòshēng de huánjìng ràng wǒ hěn jǐnzhāng, yīnwèi wǒ nǎr dōu bù shúxī. Xué Hànyǔ bù róngyì, měi gè yuè dōu yào zhǔnbèi kǎoshì, zhè ràng wǒ yālì hěn dà, zhuàngtài yě hěn chà, jīngcháng diūsānlàsì.",
                    translation = "Tahun ini aku datang ke Tiongkok belajar bahasa Mandarin untuk pertama kalinya. Lingkungan asing membuatku gugup, dan ujian tiap bulan membuatku sangat tertekan hingga sering pelupa.",
                    tokens = listOf(
                        WordToken("紧张", "jǐnzhāng", "gugup / tegang", "Kosakata HSK 4: 紧张"),
                        WordToken("压力", "yālì", "tekanan / stres", "Kosakata HSK 4: 压力")
                    )
                ),
                Sentence(
                    id = "s_h3_76_2",
                    hanzi = "后来，我的同学和老师一起帮助我，他们建议我要劳逸结合。我选择了练瑜伽。运动真的可以减压，出汗让我觉得非常舒服。",
                    pinyin = "Hòulái, wǒ de tóngxué hé lǎoshī yīqǐ bāngzhù wǒ, tāmen jiànyì wǒ yào láoyìjiéhé. Wǒ xuǎnzé le liàn yújiā. Yùndòng zhēn de kěyǐ jiǎnyā, chūhàn ràng wǒ juéde fēicháng shūfu.",
                    translation = "Belakangan teman dan guru menyarankanku menyeimbangkan belajar dan istirahat. Aku memilih berlatih yoga—berolahraga benar-benar meredakan stres dan berkeringat membuat tubuh sangat nyaman.",
                    tokens = listOf(
                        WordToken("建议", "jiànyì", "menyarankan", "Kosakata HSK 4: 建议"),
                        WordToken("舒服", "shūfu", "nyaman", "Kosakata HSK 3: 舒服")
                    )
                ),
                Sentence(
                    id = "s_h3_76_3",
                    hanzi = "我还因为运动，结识了很多朋友。我还把这些新朋友逐一介绍给我的同学。我要把我的方法告诉大家，或许可以帮助更多的人。",
                    pinyin = "Wǒ hái yīnwèi yùndòng, jiéshí le hěn duō péngyou. Wǒ hái bǎ zhèxiē xīn péngyou zhúyī jièshào gěi wǒ de tóngxué. Wǒ yào bǎ wǒ de fāngfǎ gàosu dàjiā, huòxǔ kěyǐ bāngzhù gèng duō de rén.",
                    translation = "Lewat olahraga aku juga berkenalan dengan banyak teman baru dan memperkenalkannya pada teman sekelas. Aku ingin membagikan cara ini agar dapat membantu lebih banyak orang.",
                    tokens = listOf(
                        WordToken("运动", "yùndòng", "olahraga", "Kosakata HSK 2: 运动"),
                        WordToken("介绍", "jièshào", "memperkenalkan", "Kosakata HSK 2: 介绍")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_76_1",
                    questionText = "作者最后选择了什么运动来减压？ (Olahraga apa yang dipilih penulis untuk meredakan stres?)",
                    options = listOf("踢足球 (Sepak bola)", "练瑜伽 (Berlatih yoga)", "打篮球 (Basket)", "游泳 (Berenang)"),
                    correctAnswerIndex = 1,
                    explanation = "Penulis memilih berlatih yoga (练瑜伽) yang terbukti meredakan stres dan menambah teman."
                )
            )
        )
    )
}
