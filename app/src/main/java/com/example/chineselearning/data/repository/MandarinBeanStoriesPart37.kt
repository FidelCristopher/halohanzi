package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart37: List<Story> by lazy {
    listOf(
        // Cerita HaloHanzi HSK3 #50: Two Letters (Dua Surat)
        Story(
            id = "story_hsk3_two_letters",
            titleHanzi = "两封信",
            titlePinyin = "Liǎng Fēng Xìn",
            titleTranslation = "Two Letters (Dua Surat)",
            level = "HSK 3",
            category = "Humor & Kehidupan",
            description = "Ayah Xiaoming memintanya membeli dua prangko untuk mengirim dua surat, namun Xiaoming pulang dengan bangga karena berhasil menghemat setengah uang dengan cara yang kocak.",
            coverEmoji = "✉️",
            coverImageRes = R.drawable.cover_story_hsk3_two_letters,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_50_1",
                    hanzi = "有一天，小明的爸爸给了小明两封信，还给了他一些钱，让他买两张邮票把信寄出去。",
                    pinyin = "Yǒu yī tiān, Xiǎomíng de bàba gěi le Xiǎomíng liǎng fēng xìn, hái gěi le tā yīxiē qián, ràng tā mǎi liǎng zhāng yóupiào bǎ xìn jì chūqù.",
                    translation = "Suatu hari, ayah Xiaoming memberinya dua pucuk surat dan sejumlah uang, memintanya membeli dua prangko untuk mengirim surat-surat tersebut.",
                    tokens = listOf(
                        WordToken("封", "fēng", "kata satuan untuk surat", "Kata satuan: 两封信"),
                        WordToken("邮票", "yóupiào", "prangko", "Kosakata HSK 3: 邮票"),
                        WordToken("寄", "jì", "mengirim (surat/paket)", "Kosakata HSK 3: 寄")
                    )
                ),
                Sentence(
                    id = "s_h3_50_2",
                    hanzi = "过了十分钟，小明回来了。他高兴地对爸爸说：“爸爸，我把你给我的两封信寄出去了，而且只花了一半的钱！”",
                    pinyin = "Guò le shí fēnzhōng, Xiǎomíng huílái le. Tā gāoxìng de duì bàba shuō: \"Bàba, wǒ bǎ nǐ gěi wǒ de liǎng fēng xìn jì chūqù le, érqiě zhǐ huā le yībàn de qián!\"",
                    translation = "Sepuluh menit kemudian, Xiaoming pulang. Ia berkata dengan gembira kepada ayahnya: \"Ayah, aku sudah mengirim dua surat yang Ayah berikan, dan hanya menghabiskan setengah uangnya!\"",
                    tokens = listOf(
                        WordToken("而且", "érqiě", "lagipula / dan juga", "Kosakata HSK 3: 而且"),
                        WordToken("一半", "yībàn", "setengah", "Kosakata HSK 3: 一半")
                    )
                ),
                Sentence(
                    id = "s_h3_50_3",
                    hanzi = "爸爸很惊讶地问小明：“你是怎么用一半的钱把两封信寄出去的呢？”",
                    pinyin = "Bàba hěn jīngyà de wèn Xiǎomíng: \"Nǐ shì zěnme yòng yībàn de qián bǎ liǎng fēng xìn jì chūqù de ne?\"",
                    translation = "Ayah bertanya dengan sangat terkejut kepada Xiaoming: \"Bagaimana caramu mengirim dua surat hanya dengan setengah uang?\"",
                    tokens = listOf(
                        WordToken("惊讶", "jīngyà", "terkejut / heran", "Kosakata HSK 3: 惊讶")
                    )
                ),
                Sentence(
                    id = "s_h3_50_4",
                    hanzi = "小明得意地说：“我把一封信放在另一封信里面，这样只需要一张邮票就可以寄两封信了。爸爸，我既完成了你给我的任务，又帮你省下了一半的钱，是不是很聪明？”",
                    pinyin = "Xiǎomíng déyì de shuō: \"Wǒ bǎ yī fēng xìn fàng zài lìng yī fēng xìn lǐmiàn, zhèyàng zhǐ xūyào yī zhāng yóupiào jiù kěyǐ jì liǎng fēng xìn le. Bàba, wǒ jì wánchéng le nǐ gěi wǒ de rènwu, yòu bāng nǐ shěng xià le yībàn de qián, shì bù shì hěn cōngmíng?\"",
                    translation = "Xiaoming berkata dengan bangga: \"Aku memasukkan satu surat ke dalam surat lainnya, jadi hanya perlu satu prangko untuk mengirim dua surat. Ayah, aku sudah menyelesaikan tugasmu sekaligus menghemat setengah uangmu, bukankah aku sangat pintar?\"",
                    tokens = listOf(
                        WordToken("得意", "déyì", "bangga / puas diri", "Kosakata HSK 3: 得意"),
                        WordToken("任务", "rènwu", "tugas", "Kosakata HSK 3: 任务"),
                        WordToken("聪明", "cōngmíng", "pintar / cerdas", "Kosakata HSK 3: 聪明")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_50_1",
                    questionText = "小明是怎么用一张邮票寄出两封信的？ (Bagaimana cara Xiaoming mengirim dua surat dengan satu prangko?)",
                    options = listOf("把一封信放在另一封信里面 (Memasukkan satu surat ke dalam surat lainnya)", "自己走去送给收信人 (Mengantarnya sendiri)", "只寄了一封信 (Hanya mengirim satu surat)", "向邮局借了一张邮票 (Meminjam prangko dari kantor pos)"),
                    correctAnswerIndex = 0,
                    explanation = "Xiaoming memasukkan satu surat ke dalam surat yang lain agar hanya membutuhkan satu prangko."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #51: Gold Egg (Telur Emas)
        Story(
            id = "story_hsk3_gold_egg",
            titleHanzi = "金蛋",
            titlePinyin = "Jīn Dàn",
            titleTranslation = "Gold Egg (Telur Emas)",
            level = "HSK 3",
            category = "Fabel & Moral",
            description = "Seorang petani yang ayamnya bertelur emas setiap pagi menjadi serakah dan membunuh ayamnya demi mengambil semua telur emas sekaligus, namun akhirnya kembali miskin.",
            coverEmoji = "🥚",
            coverImageRes = R.drawable.cover_story_hsk3_gold_egg,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_51_1",
                    hanzi = "一天早上，一个农民发现自己的鸡生了一个金蛋。他非常高兴地把蛋带回家。",
                    pinyin = "Yī tiān zǎoshang, yī gè nóngmín fāxiàn zìjǐ de jī shēng le yī gè jīndàn. Tā fēicháng gāoxìng de bǎ dàn dài huíjiā.",
                    translation = "Suatu pagi, seorang petani mendapati ayamnya bertelur emas. Ia membawa pulang telur itu dengan sangat gembira.",
                    tokens = listOf(
                        WordToken("农民", "nóngmín", "petani", "Kosakata HSK 3: 农民"),
                        WordToken("发现", "fāxiàn", "menemukan / menyadari", "Kosakata HSK 3: 发现"),
                        WordToken("金蛋", "jīndàn", "telur emas", "Telur dari emas")
                    )
                ),
                Sentence(
                    id = "s_h3_51_2",
                    hanzi = "从那以后，他每天早上都能得到一个金蛋，所以，他的钱变得越来越多。",
                    pinyin = "Cóng nà yǐhòu, tā měitiān zǎoshang dōu néng dédào yī gè jīndàn, suǒyǐ, tā de qián biàn de yuèláiyuè duō.",
                    translation = "Sejak saat itu, setiap pagi ia selalu mendapatkan sebutir telur emas, sehingga uangnya menjadi semakin banyak.",
                    tokens = listOf(
                        WordToken("得到", "dédào", "mendapatkan", "Kosakata HSK 3: 得到"),
                        WordToken("越来越", "yuèláiyuè", "semakin", "Kosakata HSK 3: 越来越")
                    )
                ),
                Sentence(
                    id = "s_h3_51_3",
                    hanzi = "但是这个农民也变得越来越贪心，他觉得每天一个金蛋太慢了，他想得到鸡肚子里所有的金蛋，就把鸡杀死了。",
                    pinyin = "Dànshì zhège nóngmín yě biàn de yuèláiyuè tānxīn, tā juéde měitiān yī gè jīndàn tài màn le, tā xiǎng dédào jī dùzi lǐ suǒyǒu de jīndàn, jiù bǎ jī shāsǐ le.",
                    translation = "Namun petani itu juga menjadi semakin serakah; ia merasa satu telur emas sehari terlalu lambat, lalu ia membunuh ayamnya karena ingin mengambil semua telur emas di dalam perutnya.",
                    tokens = listOf(
                        WordToken("贪心", "tānxīn", "serakah / tamak", "Kosakata HSK 3: 贪心"),
                        WordToken("肚子", "dùzi", "perut", "Kosakata HSK 3: 肚子")
                    )
                ),
                Sentence(
                    id = "s_h3_51_4",
                    hanzi = "但是，鸡肚子里什么也没有，他又变成了穷人。",
                    pinyin = "Dànshì, jī dùzi lǐ shénme yě méiyǒu, tā yòu biànchéng le qióngrén.",
                    translation = "Akan tetapi, tidak ada apa-apa di dalam perut ayam itu, dan ia pun kembali menjadi orang miskin.",
                    tokens = listOf(
                        WordToken("变成", "biànchéng", "berubah menjadi", "Kosakata HSK 3: 变成"),
                        WordToken("穷人", "qióngrén", "orang miskin", "Kosakata HSK 3: 穷人")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_51_1",
                    questionText = "农民为什么把鸡杀死了？ (Mengapa petani itu membunuh ayamnya?)",
                    options = listOf("因为鸡生病了 (Karena ayamnya sakit)", "因为他太贪心，想一次得到鸡肚子里所有的金蛋 (Karena terlalu serakah dan ingin mengambil semua telur emas sekaligus)", "因为鸡不再下蛋了 (Karena ayamnya tidak bertelur lagi)", "因为家里没有吃的了 (Karena tidak ada makanan di rumah)"),
                    correctAnswerIndex = 1,
                    explanation = "Petani itu serakah dan mengira ada banyak telur emas di dalam perut ayamnya."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #52: Two Daughters (Dua Anak Perempuan)
        Story(
            id = "story_hsk3_two_daughters",
            titleHanzi = "两个女儿",
            titlePinyin = "Liǎng Gè Nǚ'ér",
            titleTranslation = "Two Daughters (Dua Anak Perempuan)",
            level = "HSK 3",
            category = "Inspirasi & Kehidupan",
            description = "Seorang nenek selalu cemas memikirkan dagangan kedua putrinya yang menjual topi jerami dan payung, hingga seorang tetangga mengubah cara pandangnya menjadi lebih optimis.",
            coverEmoji = "☂️",
            coverImageRes = R.drawable.cover_story_hsk3_two_daughters,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_52_1",
                    hanzi = "一位老太太有两个女儿，大女儿卖草帽，二女儿卖雨伞，老太太每天愁眉苦脸的。",
                    pinyin = "Yī wèi lǎotàitai yǒu liǎng gè nǚ'ér, dà nǚ'ér mài cǎomào, èr nǚ'ér mài yǔsǎn, lǎotàitai měitiān chóuméikǔliǎn de.",
                    translation = "Seorang nenek memiliki dua anak perempuan: putri sulungnya menjual topi jerami, putri keduanya menjual payung, dan sang nenek bermuram durja setiap hari.",
                    tokens = listOf(
                        WordToken("草帽", "cǎomào", "topi jerami", "Topi peneduh matahari"),
                        WordToken("雨伞", "yǔsǎn", "payung", "Kosakata HSK 3: 伞"),
                        WordToken("愁眉苦脸", "chóuméikǔliǎn", "bermuram durja / cemas", "Idiom wajah penuh kekhawatiran")
                    )
                ),
                Sentence(
                    id = "s_h3_52_2",
                    hanzi = "一位邻居问她为什么。老太太说：“下雨天，我担心大女儿的遮阳草帽卖不出去；可是等天晴了吧，我又担心二女儿的雨伞卖不出去，你说我能不发愁吗？”",
                    pinyin = "Yī wèi línjū wèn tā wèishénme. Lǎotàitai shuō: \"Xiàyǔtiān, wǒ dānxīn dà nǚ'ér de zhēyáng cǎomào mài bù chūqù; kěshì děng tiānqíng le ba, wǒ yòu dānxīn èr nǚ'ér de yǔsǎn mài bù chūqù, nǐ shuō wǒ néng bù fāchóu ma?\"",
                    translation = "Seorang tetangga menanyakan alasannya. Sang nenek menjawab: \"Saat hujan, aku khawatir topi jerami putri sulungku tidak laku; tetapi saat hari cerah, aku khawatir payung putri keduaku tidak laku. Bagaimana mungkin aku tidak cemas?\"",
                    tokens = listOf(
                        WordToken("邻居", "línjū", "tetangga", "Kosakata HSK 3: 邻居"),
                        WordToken("担心", "dānxīn", "khawatir", "Kosakata HSK 3: 担心")
                    )
                ),
                Sentence(
                    id = "s_h3_52_3",
                    hanzi = "邻居听完笑着说：“一到下雨天，您二女儿的雨伞就卖得特别好；天一晴，您大女儿的店里顾客就会变多。无论天晴还是下雨都好，真让人羡慕呀！”",
                    pinyin = "Línjū tīng wán xiào zhe shuō: \"Yī dào xiàyǔtiān, nín èr nǚ'ér de yǔsǎn jiù mài de tèbié hǎo; tiān yī qíng, nín dà nǚ'ér de diàn lǐ gùkè jiù huì biàn duō. Wúlùn tiānqíng háishì xiàyǔ dōu hǎo, zhēn ràng rén xiànmù ya!\"",
                    translation = "Tetangga itu tersenyum dan berkata: \"Begitu hujan turun, payung putri kedua Anda laku keras; begitu cerah, toko putri sulung Anda ramai pembeli. Baik cerah maupun hujan semuanya bagus, sungguh membuat orang iri!\"",
                    tokens = listOf(
                        WordToken("顾客", "gùkè", "pelanggan / pembeli", "Kosakata HSK 3: 顾客"),
                        WordToken("羡慕", "xiànmù", "iri / kagum", "Kosakata HSK 3: 羡慕")
                    )
                ),
                Sentence(
                    id = "s_h3_52_4",
                    hanzi = "看事情的方式决定了你的生活质量，积极乐观的生活态度才是最重要的。",
                    pinyin = "Kàn shìqing de fāngshì juédìng le nǐ de shēnghuó zhìliàng, jījí lèguān de shēnghuó tàidù cái shì zuì zhòngyào de.",
                    translation = "Cara memandang sesuatu menentukan kualitas hidupmu; sikap hidup yang positif dan optimis adalah hal yang paling penting.",
                    tokens = listOf(
                        WordToken("决定", "juédìng", "menentukan", "Kosakata HSK 3: 决定"),
                        WordToken("态度", "tàidù", "sikap", "Kosakata HSK 3: 态度")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_52_1",
                    questionText = "这个故事告诉我们什么道理？ (Pelajaran apa yang disampaikan cerita ini?)",
                    options = listOf("不要卖草帽和雨伞 (Jangan menjual topi dan payung)", "积极乐观的生活态度非常重要 (Sikap hidup yang positif dan optimis sangatlah penting)", "下雨天不应该出门 (Jangan keluar rumah saat hujan)", "邻居总是比自己聪明 (Tetangga selalu lebih pintar)"),
                    correctAnswerIndex = 1,
                    explanation = "Cerita ini menekankan bahwa cara pandang yang positif dan optimis menentukan kualitas hidup kita."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #53: Throw away the child's toys (Membuang Mainan Anak)
        Story(
            id = "story_hsk3_throw_away_toys",
            titleHanzi = "扔掉孩子的玩具",
            titlePinyin = "Rēngdiào Háizi de Wánjù",
            titleTranslation = "Throw Away the Child's Toys (Membuang Mainan Anak)",
            level = "HSK 3",
            category = "Gaya Hidup & Parenting",
            description = "Seorang ibu di Amerika membuang semua mainan anak-anaknya yang terus merengek minta mainan baru, dan hasilnya justru membuat mereka lebih menikmati waktu bersama keluarga.",
            coverEmoji = "🧸",
            coverImageRes = R.drawable.cover_story_hsk3_throw_away_toys,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_53_1",
                    hanzi = "孩子都喜欢有更多的玩具。虽然家里已经有很多玩具了，他们还是想要买更多更新的。这也是很多爸爸妈妈的烦恼。",
                    pinyin = "Háizi dōu xǐhuan yǒu gèng duō de wánjù. Suīrán jiālǐ yǐjīng yǒu hěn duō wánjù le, tāmen háishì xiǎngyào mǎi gèng duō gèng xīn de. Zhè yě shì hěn duō bàba māma de fánnǎo.",
                    translation = "Anak-anak selalu suka memiliki lebih banyak mainan. Meski di rumah sudah banyak mainan, mereka tetap ingin membeli yang lebih banyak dan lebih baru. Ini juga menjadi kekhawatiran banyak orang tua.",
                    tokens = listOf(
                        WordToken("玩具", "wánjù", "mainan", "Kosakata HSK 3: 玩具"),
                        WordToken("烦恼", "fánnǎo", "kekhawatiran / masalah", "Kosakata HSK 3: 烦恼")
                    )
                ),
                Sentence(
                    id = "s_h3_53_2",
                    hanzi = "有一位美国妈妈分享了她的经验。她有一个6岁的大女儿和一个3岁的小女儿，因为大女儿想买一个新玩具，但是妈妈觉得已经有很多玩具了，就拒绝了她。结果，女儿一直不开心。",
                    pinyin = "Yǒu yī wèi Měiguó māma fēnxiǎng le tā de jīngyàn. Tā yǒu yī gè 6 suì de dà nǚ'ér hé yī gè 3 suì de xiǎo nǚ'ér, yīnwèi dà nǚ'ér xiǎng mǎi yī gè xīn wánjù, dànshì māma juéde yǐjīng yǒu hěn duō wánjù le, jiù jùjué le tā. Jiéguǒ, nǚ'ér yīzhí bù kāixīn.",
                    translation = "Seorang ibu di Amerika membagikan pengalamannya. Ia memiliki putri sulung berusia 6 tahun dan putri bungsu 3 tahun. Karena sang kakak ingin membeli mainan baru sementara ibunya merasa mainan sudah terlalu banyak, ia menolaknya. Akibatnya, putrinya terus merasa tidak senang.",
                    tokens = listOf(
                        WordToken("分享", "fēnxiǎng", "berbagi", "Kosakata HSK 3: 分享"),
                        WordToken("拒绝", "jùjué", "menolak", "Kosakata HSK 3: 拒绝")
                    )
                ),
                Sentence(
                    id = "s_h3_53_3",
                    hanzi = "回家后，这个妈妈用了两天时间收拾女儿们的房间，然后把所有的玩具都扔了。",
                    pinyin = "Huíjiā hòu, zhège māma yòng le liǎng tiān shíjiān shōushi nǚ'érmen de fángjiān, ránhòu bǎ suǒyǒu de wánjù dōu rēng le.",
                    translation = "Setelah pulang ke rumah, ibu itu menghabiskan waktu dua hari untuk membereskan kamar anak-anaknya, lalu membuang semua mainannya.",
                    tokens = listOf(
                        WordToken("收拾", "shōushi", "membereskan / merapikan", "Kosakata HSK 3: 收拾"),
                        WordToken("扔", "rēng", "membuang", "Kosakata HSK 3: 扔")
                    )
                ),
                Sentence(
                    id = "s_h3_53_4",
                    hanzi = "开始，这个妈妈还有点儿担心，但是一个月以后，她发现孩子们不再想要新的玩具了，也能享受和家人旅行的时间了。很多爸爸妈妈都同意这个方法，但是也有一些人不同意。你觉得呢？",
                    pinyin = "Kāishǐ, zhège māma hái yǒudiǎnr dānxīn, dànshì yī gè yuè yǐhòu, tā fāxiàn háizimen bùzài xiǎngyào xīn de wánjù le, yě néng xiǎngshòu hé jiārén lǚxíng de shíjiān le. Hěn duō bàba māma dōu tóngyì zhège fāngfǎ, dànshì yě yǒu yīxiē rén bù tóngyì. Nǐ juéde ne?",
                    translation = "Awalnya ibu itu agak khawatir, namun sebulan kemudian ia mendapati anak-anaknya tidak lagi menginginkan mainan baru dan bisa menikmati waktu berwisata bersama keluarga. Banyak orang tua setuju dengan cara ini, tetapi sebagian lainnya tidak setuju. Bagaimana menurutmu?",
                    tokens = listOf(
                        WordToken("享受", "xiǎngshòu", "menikmati", "Kosakata HSK 3: 享受"),
                        WordToken("同意", "tóngyì", "setuju", "Kosakata HSK 3: 同意")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_53_1",
                    questionText = "一个月以后，孩子们发生了什么变化？ (Perubahan apa yang terjadi pada anak-anak setelah satu bulan?)",
                    options = listOf("他们每天哭着要玩具 (Mereka menangis meminta mainan setiap hari)", "不再想要新玩具，也能享受和家人旅行的时间 (Tidak lagi menginginkan mainan baru dan bisa menikmati waktu berwisata bersama keluarga)", "自己去买了很多玩具 (Membeli sendiri banyak mainan)", "不愿意和妈妈说话 (Tidak mau berbicara dengan ibu)"),
                    correctAnswerIndex = 1,
                    explanation = "Setelah sebulan, anak-anak tidak lagi merengek minta mainan baru dan menikmati waktu liburan bersama keluarga."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #54: Respect (Menghormati Sesama)
        Story(
            id = "story_hsk3_respect",
            titleHanzi = "尊重",
            titlePinyin = "Zūnzhòng",
            titleTranslation = "Respect (Menghormati Sesama)",
            level = "HSK 3",
            category = "Inspirasi & Kehidupan",
            description = "Seorang pria meminta maaf karena mengira pedagang penyandang disabilitas sebagai pengemis; rasa hormat tulus itu justru mengubah hidup sang pedagang menjadi pemilik toko sukses.",
            coverEmoji = "🤝",
            coverImageRes = R.drawable.cover_story_hsk3_respect,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_54_1",
                    hanzi = "有一个人经过热闹的火车站，看到一个残疾人在卖东西，他随手丢下了一百元。但是不久，这个人又回来了，他抱歉地对这个残疾人说：“不好意思，你是一个生意人，我竟然把你当成一个乞丐。”",
                    pinyin = "Yǒu yī gè rén jīngguò rènao de huǒchēzhàn, kàndào yī gè cánjírén zài mài dōngxi, tā suíshǒu diū xià le yībǎi yuán. Dànshì bùjiǔ, zhège rén yòu huílái le, tā bàoqiàn de duì zhège cánjírén shuō: \"Bù hǎoyìsi, nǐ shì yī gè shēngyìrén, wǒ jìngrán bǎ nǐ dàngchéng yī gè qǐgài.\"",
                    translation = "Seseorang melewati stasiun kereta yang ramai dan melihat seorang penyandang disabilitas sedang berjualan, lalu ia begitu saja meletakkan seratus yuan. Namun tak lama kemudian ia kembali dan berkata dengan penuh sesal: \"Maaf, Anda adalah seorang pedagang, tetapi saya malah menganggap Anda pengemis.\"",
                    tokens = listOf(
                        WordToken("经过", "jīngguò", "melewati", "Kosakata HSK 3: 经过"),
                        WordToken("热闹", "rènao", "ramai / meriah", "Kosakata HSK 3: 热闹"),
                        WordToken("抱歉", "bàoqiàn", "merasa bersalah / minta maaf", "Kosakata HSK 3: 抱歉")
                    )
                ),
                Sentence(
                    id = "s_h3_54_2",
                    hanzi = "过了一段时间，他再次经过火车站，一个商店的老板在门口笑着叫住他。“我一直期待你的出现。”那个残疾人说，“你是第一个把我当成生意人的人，你看，我现在是一个真正的生意人了。”",
                    pinyin = "Guò le yī duàn shíjiān, tā zàicì jīngguò huǒchēzhàn, yī gè shāngdiàn de lǎobǎn zài ménkǒu xiào zhe jiào zhù tā. \"Wǒ yīzhí qīdài nǐ de chūxiàn.\" Nàge cánjírén shuō, \"Nǐ shì dì yī gè bǎ wǒ dàngchéng shēngyìrén de rén, nǐ kàn, wǒ xiànzài shì yī gè zhēnzhèng de shēngyìrén le.\"",
                    translation = "Beberapa waktu kemudian, ia kembali melewati stasiun itu, dan seorang pemilik toko memanggilnya sambil tersenyum di depan pintu. \"Saya selalu menantikan kehadiran Anda,\" kata penyandang disabilitas itu, \"Anda adalah orang pertama yang menganggap saya seorang pedagang; lihatlah, sekarang saya benar-benar seorang pengusaha.\"",
                    tokens = listOf(
                        WordToken("老板", "lǎobǎn", "bos / pemilik toko", "Kosakata HSK 3: 老板"),
                        WordToken("期待", "qīdài", "menantikan", "Kosakata HSK 3: 期待"),
                        WordToken("真正", "zhēnzhèng", "sejati / sungguhan", "Kosakata HSK 3: 真正")
                    )
                ),
                Sentence(
                    id = "s_h3_54_3",
                    hanzi = "用心地去尊重每一个人，你的尊重可能会给别人很好的影响。",
                    pinyin = "Yòngxīn de qù zūnzhòng měi yī gè rén, nǐ de zūnzhòng kěnéng huì gěi biérén hěn hǎo de yǐngxiǎng.",
                    translation = "Hormatilah setiap orang dengan sepenuh hati, karena rasa hormatmu mungkin membawa pengaruh yang sangat baik bagi orang lain.",
                    tokens = listOf(
                        WordToken("尊重", "zūnzhòng", "menghormati", "Kosakata HSK 3: 尊重"),
                        WordToken("影响", "yǐngxiǎng", "pengaruh", "Kosakata HSK 3: 影响")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_54_1",
                    questionText = "那个残疾人为什么一直期待那个人出现？ (Mengapa penyandang disabilitas itu selalu menantikan kedatangan pria tersebut?)",
                    options = listOf("想把一百元还给他 (Ingin mengembalikan seratus yuan)", "因为那个人是第一个把他当成生意人尊重他的人 (Karena pria itu adalah orang pertama yang menghormatinya sebagai pedagang)", "想请他帮忙看店 (Ingin memintanya menjaga toko)", "想向他借钱开店 (Ingin meminjam uang untuk membuka toko)"),
                    correctAnswerIndex = 1,
                    explanation = "Rasa hormat pria itu yang memperlakukannya sebagai pedagang sejati menginspirasinya hingga sukses membuka toko."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #55: Autumn (Musim Gugur)
        Story(
            id = "story_hsk3_autumn",
            titleHanzi = "秋天",
            titlePinyin = "Qiūtiān",
            titleTranslation = "Autumn (Musim Gugur)",
            level = "HSK 3",
            category = "Alam & Budaya",
            description = "Mengenal musim gugur di Tiongkok dari September hingga November, peribahasa hujan musim gugur, kuliner buah kesemek dan kepiting, serta indahnya dedaunan kuning dan merah.",
            coverEmoji = "🍂",
            coverImageRes = R.drawable.cover_story_hsk3_autumn,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_h3_55_1",
                    hanzi = "秋天，又叫秋季，是一年中的第三个季节。每年的9月到11月是中国的秋天。",
                    pinyin = "Qiūtiān, yòu jiào qiūjì, shì yī nián zhōng de dì sān gè jìjié. Měinián de jiǔ yuè dào shíyī yuè shì Zhōngguó de qiūtiān.",
                    translation = "Musim gugur, disebut juga qiūjì, adalah musim ketiga dalam setahun. Setiap tahun dari bulan September hingga November adalah musim gugur di Tiongkok.",
                    tokens = listOf(
                        WordToken("秋天", "qiūtiān", "musim gugur", "Kosakata HSK 3: 秋天"),
                        WordToken("季节", "jìjié", "musim", "Kosakata HSK 3: 季节")
                    )
                ),
                Sentence(
                    id = "s_h3_55_2",
                    hanzi = "如果五天的平均气温都在22度以下就进入了秋季，低于10度的时候，秋季就结束了。天气会越来越冷，有“一场秋雨一场凉”的说法。",
                    pinyin = "Rúguǒ wǔ tiān de píngjūn qìwēn dōu zài èrshí'èr dù yǐxià jiù jìnrù le qiūjì, dī yú shí dù de shíhou, qiūjì jiù jiéshù le. Tiānqì huì yuèláiyuè lěng, yǒu \"yī cháng qiūyǔ yī cháng liáng\" de shuōfa.",
                    translation = "Jika suhu rata-rata selama lima hari di bawah 22 derajat maka musim gugur dimulai, dan saat di bawah 10 derajat musim gugur berakhir. Cuaca akan semakin dingin, seperti pepatah 'setiap kali hujan musim gugur turun, udara semakin sejuk'.",
                    tokens = listOf(
                        WordToken("气温", "qìwēn", "suhu udara", "Kosakata HSK 3: 气温"),
                        WordToken("结束", "jiéshù", "berakhir", "Kosakata HSK 3: 结束")
                    )
                ),
                Sentence(
                    id = "s_h3_55_3",
                    hanzi = "这也是吃红柿子和大闸蟹的季节。北方的植物开始变黄，变红，也是旅游的好时候。",
                    pinyin = "Zhè yě shì chī hóng shìzi hé dàzháxiè de jìjié. Běifāng de zhíwù kāishǐ biàn huáng, biàn hóng, yě shì lǚyóu de hǎo shíhou.",
                    translation = "Ini juga merupakan musim menyantap buah kesemek merah dan kepiting berbulu. Tanaman di wilayah utara mulai menguning dan memerah, menjadikannya waktu yang indah untuk berwisata.",
                    tokens = listOf(
                        WordToken("北方", "běifāng", "wilayah utara", "Kosakata HSK 3: 北方"),
                        WordToken("植物", "zhíwù", "tanaman / tumbuhan", "Kosakata HSK 3: 植物"),
                        WordToken("旅游", "lǚyóu", "berwisata", "Kosakata HSK 2: 旅游")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_55_1",
                    questionText = "中国的秋天一般是哪几个月？ (Bulan apa saja biasanya musim gugur di Tiongkok?)",
                    options = listOf("3月到5月 (Maret–Mei)", "6月到8月 (Juni–Agustus)", "9月到11月 (September–November)", "12月到2月 (Desember–Februari)"),
                    correctAnswerIndex = 2,
                    explanation = "Teks menyebutkan bahwa bulan September hingga November setiap tahunnya adalah musim gugur di Tiongkok."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #56: Lion and Antelope (Singa dan Antelop)
        Story(
            id = "story_hsk3_lion_and_antelope",
            titleHanzi = "狮子和羚羊",
            titlePinyin = "Shīzi hé Língyáng",
            titleTranslation = "Lion and Antelope (Singa dan Antelop)",
            level = "HSK 3",
            category = "Fabel & Motivasi",
            description = "Di padang rumput Afrika, induk singa dan induk antelop sama-sama mengajari anaknya untuk berlari lebih cepat agar bertahan hidup—sebuah pengingat untuk terus meningkatkan diri.",
            coverEmoji = "🦁",
            coverImageRes = R.drawable.cover_story_hsk3_lion_and_antelope,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_56_1",
                    hanzi = "每天，当太阳升起来的时候，非洲大草原上的动物们就开始奔跑了。",
                    pinyin = "Měitiān, dāng tàiyáng shēng qǐlái de shíhou, Fēizhōu dà cǎoyuán shàng de dòngwùmen jiù kāishǐ bēnpǎo le.",
                    translation = "Setiap hari, saat matahari terbit, hewan-hewan di padang rumput luas Afrika mulai berlari.",
                    tokens = listOf(
                        WordToken("太阳", "tàiyáng", "matahari", "Kosakata HSK 3: 太阳"),
                        WordToken("动物", "dòngwù", "hewan", "Kosakata HSK 3: 动物"),
                        WordToken("奔跑", "bēnpǎo", "berlari kencang", "Kosakata HSK 3: 奔跑")
                    )
                ),
                Sentence(
                    id = "s_h3_56_2",
                    hanzi = "狮子妈妈在教育自己的孩子：“孩子，你必须跑得再快一点，再快一点，你要是跑不过最慢的羚羊，你就会被饿死。”",
                    pinyin = "Shīzi māma zài jiàoyù zìjǐ de háizi: \"Háizi, nǐ bìxū pǎo de zài kuài yīdiǎn, zài kuài yīdiǎn, nǐ yàoshi pǎo bù guò zuì màn de língyáng, nǐ jiù huì bèi èsǐ.\"",
                    translation = "Induk singa mendidik anaknya: \"Nak, kamu harus berlari lebih cepat lagi, lebih cepat lagi; jika kamu tidak bisa mengejar antelop yang paling lambat, kamu akan mati kelaparan.\"",
                    tokens = listOf(
                        WordToken("教育", "jiàoyù", "mendidik", "Kosakata HSK 3: 教育"),
                        WordToken("必须", "bìxū", "harus / wajib", "Kosakata HSK 3: 必须")
                    )
                ),
                Sentence(
                    id = "s_h3_56_3",
                    hanzi = "在另外一个地方，羚羊妈妈也在教育自己的孩子：“孩子，你必须跑得再快一点，再快一点，如果你不能比跑得最快的狮子还快，那你就肯定会被他们吃掉，成为他们的食物。”",
                    pinyin = "Zài lìngwài yī gè dìfang, língyáng māma yě zài jiàoyù zìjǐ de háizi: \"Háizi, nǐ bìxū pǎo de zài kuài yīdiǎn, zài kuài yīdiǎn, rúguǒ nǐ bù néng bǐ pǎo de zuì kuài de shīzi hái kuài, nà nǐ jiù kěndìng huì bèi tāmen chīdiào, chéngwéi tāmen de shíwù.\"",
                    translation = "Di tempat lain, induk antelop juga mendidik anaknya: \"Nak, kamu harus berlari lebih cepat lagi, lebih cepat lagi; jika kamu tidak bisa berlari lebih cepat daripada singa tercepat, kamu pasti akan dimangsa dan menjadi makanan mereka.\"",
                    tokens = listOf(
                        WordToken("肯定", "kěndìng", "pasti", "Kosakata HSK 3: 肯定"),
                        WordToken("食物", "shíwù", "makanan", "Kosakata HSK 3: 食物")
                    )
                ),
                Sentence(
                    id = "s_h3_56_4",
                    hanzi = "请记住：你跑得快，别人跑得更快，所以我们要不断地提高自己。",
                    pinyin = "Qǐng jìzhu: nǐ pǎo de kuài, biérén pǎo de gèng kuài, suǒyǐ wǒmen yào bùduàn de tígāo zìjǐ.",
                    translation = "Ingatlah: secepat apa pun kamu berlari, orang lain berlari lebih cepat, maka kita harus terus-menerus meningkatkan diri sendiri.",
                    tokens = listOf(
                        WordToken("记住", "jìzhu", "ingat / hafal", "Kosakata HSK 3: 记住"),
                        WordToken("提高", "tígāo", "meningkatkan", "Kosakata HSK 3: 提高")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_56_1",
                    questionText = "这个故事想告诉我们什么？ (Apa pesan utama cerita ini?)",
                    options = listOf("非洲的动物都喜欢晒太阳 (Hewan Afrika suka berjemur)", "我们要不断地提高自己 (Kita harus terus-menerus meningkatkan diri)", "狮子比羚羊跑得慢 (Singa lebih lambat dari antelop)", "动物不需要妈妈教育 (Hewan tidak perlu dididik)"),
                    correctAnswerIndex = 1,
                    explanation = "Pesan utamanya adalah kita tidak boleh cepat puas dan harus terus meningkatkan kemampuan diri."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #57: Chu People Learn the Language of Qi State (Orang Chu Belajar Bahasa Negeri Qi)
        Story(
            id = "story_hsk3_chu_learn_qi",
            titleHanzi = "楚人学齐语",
            titlePinyin = "Chǔrén Xué Qíyǔ",
            titleTranslation = "Chu People Learn the Language of Qi State (Orang Chu Belajar Bahasa Negeri Qi)",
            level = "HSK 3",
            category = "Sejarah & Budaya",
            description = "Kisah klasik tentang pentingnya lingkungan dalam belajar bahasa: seorang anak dari Negeri Chu baru benar-benar fasih berbahasa Qi setelah tinggal langsung di Negeri Qi.",
            coverEmoji = "🏛️",
            coverImageRes = R.drawable.cover_story_hsk3_chu_learn_qi,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_57_1",
                    hanzi = "从前，楚国有个人想让儿子学说齐国话，可是请齐国人教他好呢，还是请楚国人教他好呢？这个楚国人觉得：“当然是请齐国人教他好啊！”于是便请了一个齐国人来教儿子。",
                    pinyin = "Cóngqián, Chǔguó yǒu gè rén xiǎng ràng érzi xué shuō Qíguó huà, kěshì qǐng Qíguórén jiāo tā hǎo ne, háishì qǐng Chǔguórén jiāo tā hǎo ne? Zhège Chǔguórén juéde: \"Dāngrán shì qǐng Qíguórén jiāo tā hǎo a!\" Yúshì biàn qǐng le yī gè Qíguórén lái jiāo érzi.",
                    translation = "Dahulu kala, ada seorang pria dari Negeri Chu yang ingin putranya belajar berbicara bahasa Negeri Qi. Lebih baik mengundang orang Qi atau orang Chu untuk mengajarinya? Ia berpikir: \"Tentu saja lebih baik mengundang orang Qi!\" Maka ia pun mengundang seorang guru dari Negeri Qi.",
                    tokens = listOf(
                        WordToken("从前", "cóngqián", "dahulu kala", "Kosakata HSK 3: 从前"),
                        WordToken("当然", "dāngrán", "tentu saja", "Kosakata HSK 3: 当然")
                    )
                ),
                Sentence(
                    id = "s_h3_57_2",
                    hanzi = "但是周围一直有许多楚国人在说话，所以虽然请了齐国人教他，并且每天学习，他的儿子最终还是没有学会说齐国话。",
                    pinyin = "Dànshì zhōuwéi yīzhí yǒu xǔduō Chǔguórén zài shuōhuà, suǒyǐ suīrán qǐng le Qíguórén jiāo tā, bìngqiě měitiān xuéxí, tā de érzi zuìzhōng háishì méiyǒu xuéhuì shuō Qíguó huà.",
                    translation = "Namun di sekitarnya selalu ada banyak orang Chu yang berbicara, sehingga meski sudah diajari orang Qi dan belajar setiap hari, putranya tetap tidak berhasil menguasai bahasa Qi.",
                    tokens = listOf(
                        WordToken("周围", "zhōuwéi", "sekitar / lingkungan", "Kosakata HSK 3: 周围"),
                        WordToken("最终", "zuìzhōng", "pada akhirnya", "Kosakata HSK 3: 最终")
                    )
                ),
                Sentence(
                    id = "s_h3_57_3",
                    hanzi = "后来，这个人把儿子带到齐国住了几年，结果他的儿子很快就会说齐国话了。相反，你再让他说楚国话，尽管每天打他，他也不会说了。",
                    pinyin = "Hòulái, zhège rén bǎ érzi dài dào Qíguó zhù le jǐ nián, jiéguǒ tā de érzi hěn kuài jiù huì shuō Qíguó huà le. Xiāngfǎn, nǐ zài ràng tā shuō Chǔguó huà, jǐnguǎn měitiān dǎ tā, tā yě bù huì shuō le.",
                    translation = "Belakangan, pria itu membawa putranya tinggal di Negeri Qi selama beberapa tahun, dan hasilnya sang anak cepat sekali fasih berbahasa Qi. Sebaliknya, jika disuruh berbicara bahasa Chu lagi, ia pun sudah lupa.",
                    tokens = listOf(
                        WordToken("相反", "xiāngfǎn", "sebaliknya", "Kosakata HSK 3: 相反"),
                        WordToken("尽管", "jǐnguǎn", "meskipun", "Kosakata HSK 3: 尽管")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_57_1",
                    questionText = "儿子后来为什么很快就会说齐国话了？ (Mengapa sang anak kemudian cepat sekali bisa berbicara bahasa Qi?)",
                    options = listOf("因为他换了课本 (Karena ganti buku pelajaran)", "因为爸爸把他带到齐国住了几年，有了语言环境 (Karena ayahnya membawanya tinggal di Negeri Qi sehingga memiliki lingkungan bahasa)", "因为齐国老师更严厉 (Karena guru Qi lebih galak)", "因为他不再每天学习 (Karena tidak belajar setiap hari)"),
                    correctAnswerIndex = 1,
                    explanation = "Tinggal langsung di lingkungan bahasa Negeri Qi membuatnya cepat fasih berbicara bahasa Qi."
                )
            )
        ),

        // Cerita HaloHanzi HSK3 #58: Kangaroo and Cage (Kanguru dan Kandang)
        Story(
            id = "story_hsk3_kangaroo_and_cage",
            titleHanzi = "袋鼠与笼子",
            titlePinyin = "Dàishǔ yǔ Lóngzi",
            titleTranslation = "Kangaroo and Cage (Kanguru dan Kandang)",
            level = "HSK 3",
            category = "Humor & Fabel",
            description = "Para penjaga terus meninggikan tembok kandang hingga 100 meter karena kanguru selalu kabur, tanpa menyadari bahwa mereka lupa mengunci pintu kandangnya.",
            coverEmoji = "🦘",
            coverImageRes = R.drawable.cover_story_hsk3_kangaroo_and_cage,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_h3_58_1",
                    hanzi = "一天，有人发现袋鼠从笼子里跑出来了。大家经过讨论认为，是因为笼子太低了，所以他们决定把笼子的高度从10米加高到20米。",
                    pinyin = "Yī tiān, yǒurén fāxiàn dàishǔ cóng lóngzi lǐ pǎo chūlái le. Dàjiā jīngguò tǎolùn rènwéi, shì yīnwèi lóngzi tài dī le, suǒyǐ tāmen juédìng bǎ lóngzi de gāodù cóng shí mǐ jiāgāo dào èrshí mǐ.",
                    translation = "Suatu hari, seseorang mendapati kanguru kabur dari kandangnya. Setelah berdiskusi, semua orang mengira kandangnya terlalu rendah, sehingga mereka memutuskan meninggikan kandang dari 10 meter menjadi 20 meter.",
                    tokens = listOf(
                        WordToken("袋鼠", "dàishǔ", "kanguru", "Hewan berkantung"),
                        WordToken("讨论", "tǎolùn", "berdiskusi", "Kosakata HSK 3: 讨论"),
                        WordToken("决定", "juédìng", "memutuskan", "Kosakata HSK 3: 决定")
                    )
                ),
                Sentence(
                    id = "s_h3_58_2",
                    hanzi = "结果第二天，他们发现袋鼠还是跑到了外面，所以他们又决定把高度加高到30米。但是加高后，他们居然又看到袋鼠跑到了外面，于是他们决定把笼子的高度加高到100米，他们觉得这样袋鼠一定跑不出去了。",
                    pinyin = "Jiéguǒ dì èr tiān, tāmen fāxiàn dàishǔ háishì pǎo dào le wàimiàn, suǒyǐ tāmen yòu juédìng bǎ gāodù jiāgāo dào sānshí mǐ. Dànshì jiāgāo hòu, tāmen jūrán yòu kàndào dàishǔ pǎo dào le wàimiàn, yúshì tāmen juédìng bǎ lóngzi de gāodù jiāgāo dào yībǎi mǐ, tāmen juéde zhèyàng dàishǔ yīdìng pǎo bù chūqù le.",
                    translation = "Ternyata keesokan harinya kanguru masih saja keluar, maka mereka meninggikannya lagi menjadi 30 meter. Namun kanguru tetap keluar, sehingga mereka akhirnya meninggikan kandang hingga 100 meter dan yakin kali ini kanguru tidak akan bisa kabur.",
                    tokens = listOf(
                        WordToken("居然", "jūrán", "ternyata / tak disangka", "Kosakata HSK 3: 居然"),
                        WordToken("一定", "yīdìng", "pasti", "Kosakata HSK 3: 一定")
                    )
                ),
                Sentence(
                    id = "s_h3_58_3",
                    hanzi = "长颈鹿看到了，问袋鼠：“你们觉得这些人会不会继续加高你们的笼子？”袋鼠说：“很难说，如果他们再继续忘记关门，我们还是会跑出去，他们可能就会继续加高笼子！”",
                    pinyin = "Chángjǐnglù kàndào le, wèn dàishǔ: \"Nǐmen juéde zhèxiē rén huì bù huì jìxù jiāgāo nǐmen de lóngzi?\" Dàishǔ shuō: \"Hěn nán shuō, rúguǒ tāmen zài jìxù wàngjì guānmén, wǒmen háishì huì pǎo chūqù, tāmen kěnéng jiù huì jìxù jiāgāo lóngzi!\"",
                    translation = "Jerapah yang melihatnya bertanya pada kanguru: \"Menurutmu apakah orang-orang itu akan terus meninggikan kandang kalian?\" Kanguru menjawab: \"Sulit dikatakan, jika mereka terus lupa menutup pintu, kami tetap akan keluar dan mereka mungkin akan terus meninggikan kandangnya!\"",
                    tokens = listOf(
                        WordToken("继续", "jìxù", "melanjutkan", "Kosakata HSK 3: 继续"),
                        WordToken("忘记", "wàngjì", "lupa", "Kosakata HSK 3: 忘记")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_h3_58_1",
                    questionText = "袋鼠为什么总是能从笼子里跑出来？ (Mengapa kanguru selalu bisa keluar dari kandang?)",
                    options = listOf("因为袋鼠能跳100米高 (Karena kanguru bisa melompat 100 meter)", "因为那些人忘记关门了 (Karena orang-orang itu lupa menutup pintu kandang)", "因为长颈鹿帮了它们 (Karena jerapah menolong mereka)", "因为笼子下面有洞 (Karena ada lubang di bawah kandang)"),
                    correctAnswerIndex = 1,
                    explanation = "Kanguru keluar bukan karena melompati tembok, melainkan karena para penjaga lupa menutup pintu kandang."
                )
            )
        )
    )
}
