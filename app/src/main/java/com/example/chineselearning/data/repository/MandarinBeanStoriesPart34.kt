package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart34: List<Story> by lazy {
    listOf(
        // Cerita HSK 3 #20: Going to the mall for shopping? (去商场购物吗？)
        Story(
            id = "story_going_to_mall_shopping_hsk3",
            titleHanzi = "去商场购物吗？",
            titlePinyin = "Qù Shāngchǎng Gòuwù ma?",
            titleTranslation = "Pergi Belanja ke Mal?",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Lingmei dan Wu Xiaomi berdiskusi apakah akan membeli baju musim gugur di pasar grosir pakaian atau di mal baru yang kualitasnya lebih terjamin sekaligus makan malam di sana.",
            coverEmoji = "🛍️",
            coverImageRes = R.drawable.cover_story_going_to_mall_shopping_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_mall3_1",
                    hanzi = "铃美：小咪，下了课有空吗？我想买些秋天的衣服。吴小咪：好啊，我正好也想买两件新衣服。你想去商场还是服装批发市场？铃美：我听说服装批发市场的衣服又便宜又新颖。吴小咪：服装市场的衣服便宜是便宜，但是质量不太好。",
                    pinyin = "Líng měi: Xiǎo mī, xià le kè yǒu kòng ma? wǒ xiǎng mǎi xiē qiū tiān de yī fu. Wú Xiǎo mī: hǎo a, wǒ zhèng hǎo yě xiǎng mǎi liǎng jiàn xīn yī fu. nǐ xiǎng qù shāng chǎng hái shì fú zhuāng pī fā shì chǎng? Líng měi: wǒ tīng shuō fú zhuāng pī fā shì chǎng de yī fu yòu pián yi yòu xīn yǐng. Wú Xiǎo mī: fú zhuāng shì chǎng de yī fu pián yi shì pián yi, dàn shì zhì liàng bù tài hǎo.",
                    translation = "Lingmei: Xiaomi, selesai kelas ada waktu? Aku mau beli beberapa baju musim gugur. Wu Xiaomi: Boleh, kebetulan aku juga mau beli dua baju baru. Kamu mau ke mal atau pasar grosir pakaian? Lingmei: Kudengar baju di pasar grosir murah dan modelnya baru. Wu Xiaomi: Memang murah sih, tapi kualitasnya kurang bagus.",
                    tokens = listOf(
                        WordToken("商场", "shāng chǎng", "mal / pusat perbelanjaan", "Kosakata HSK 3"),
                        WordToken("质量", "zhì liàng", "kualitas", "Kosakata HSK 3"),
                        WordToken("新颖", "xīn yǐng", "baru / unik", "Kosakata mode")
                    )
                ),
                Sentence(
                    id = "s_mall3_2",
                    hanzi = "铃美：那我们去商场吧？贵是贵了点儿，但是质量有保证。吴小咪：换季的时候，商场有很多新款式，有时候也会打折。铃美：那我们去新开的那家商场吧，听说很大，还有很多新餐厅，我们可以顺便在那儿吃个晚餐。吴小咪：没问题，今天我是开车来的，晚上送你回家。",
                    pinyin = "Líng měi: nà wǒ men qù shāng chǎng ba? guì shì guì le diǎnr, dàn shì zhì liàng yǒu bǎo zhèng. Wú Xiǎo mī: huàn jì de shí hou, shāng chǎng yǒu hěn duō xīn kuǎn shì, yǒu shí hou yě huì dǎ zhé. Líng měi: nà wǒ men qù xīn kāi de nà jiā shāng chǎng ba, tīng shuō hěn dà, hái yǒu hěn duō xīn cān tīng, wǒ men kě yǐ shùn biàn zài nàr chī gè wǎn cān. Wú Xiǎo mī: méi wèn tí, jīn tiān wǒ shì kāi chē lái de, wǎn shang sòng nǐ huí jiā.",
                    translation = "Lingmei: Kalau begitu kita ke mal saja? Memang agak mahal, tapi kualitasnya terjamin. Wu Xiaomi: Saat pergantian musim, mal punya banyak model baru dan kadang diskon. Lingmei: Ayo ke mal yang baru buka itu, katanya besar dan banyak restoran baru, sekalian kita makan malam di sana. Wu Xiaomi: Tidak masalah, hari ini aku bawa mobil, nanti malam aku antar kamu pulang.",
                    tokens = listOf(
                        WordToken("保证", "bǎo zhèng", "jaminan / menjamin", "Kosakata HSK 3"),
                        WordToken("打折", "dǎ zhé", "memberi diskon", "Kosakata belanja"),
                        WordToken("顺便", "shùn biàn", "sekalian", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_mall3_1",
                    questionText = "她们最后为什么决定去商场买衣服？ (Mengapa mereka akhirnya memutuskan membeli baju di mal?)",
                    options = listOf(
                        "因为商场比批发市场便宜 (Karena mal lebih murah dari pasar grosir)",
                        "因为商场衣服质量有保证，还可以顺便吃晚餐 (Karena kualitas baju di mal terjamin dan bisa sekalian makan malam)",
                        "因为批发市场关门了 (Karena pasar grosir tutup)",
                        "因为商场离学校最近 (Karena mal paling dekat kampus)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Lingmei dan Wu Xiaomi memilih mal karena kualitasnya terjamin dan ada banyak restoran baru untuk makan malam."
                )
            )
        ),

        // Cerita HSK 3 #21: Can you cook? (你会做饭吗？)
        Story(
            id = "story_can_you_cook_hsk3",
            titleHanzi = "你会做饭吗？",
            titlePinyin = "Nǐ Huì Zuòfàn ma?",
            titleTranslation = "Bisakah Kamu Memasak?",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Lingmei, Sunan, dan Dalong membahas kebiasaan makan malam mereka, lalu Dalong mengajarkan langkah-langkah mudah memasak tumis tomat telur (Fanqie Chaodan).",
            coverEmoji = "🍳",
            coverImageRes = R.drawable.cover_story_can_you_cook_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_cook3_1",
                    hanzi = "铃美：终于下课了，我打算买份寿司带回家。你们晚上吃什么？苏南：我一般中午点外卖，晚上自己做，今天晚上做冬阴功汤吧。铃美：平时我在公司食堂吃饭，周末我就点外卖或者下馆子。大龙：我工作日经常点外卖，周末就自己做饭。今天我也自己做饭，上次小咪教我做番茄炒蛋和麻婆豆腐，我想试一试。",
                    pinyin = "Líng měi: zhōng yú xià kè le, wǒ dǎ suàn mǎi fèn shòu sī dài huí jiā. nǐ men wǎn shang chī shén me? Sūn án: wǒ yī bān zhōng wǔ diǎn wài mài, wǎn shang zì jǐ zuò, jīn tiān wǎn shang zuò dōng yīn gōng tāng ba. Líng měi: píng shí wǒ zài gōng sī shí táng chī fàn, zhōu mò wǒ jiù diǎn wài mài huò zhě xià guǎn zi. Dà lóng: wǒ gōng zuò rì jīng cháng diǎn wài mài, zhōu mò jiù zì jǐ zuò fàn. jīn tiān wǒ yě zì jǐ zuò fàn, shàng cì Xiǎo mī jiāo wǒ zuò fān qié chǎo dàn hé má pó dòu fu, wǒ xiǎng shì yī shì.",
                    translation = "Lingmei: Akhirnya kelas selesai, aku rencana beli seporsi sushi bawa pulang. Kalian makan apa malam ini? Sunan: Aku biasanya siang pesan antar, malam masak sendiri; malam ini mau bikin sup Tom Yum. Lingmei: Hari biasa aku makan di kantin kantor, akhir pekan pesan antar atau makan di luar. Dalong: Hari kerja aku sering pesan antar, akhir pekan masak sendiri. Hari ini aku mau coba masak tumis tomat telur dan tahu Mapo yang kemarin diajarkan Xiaomi.",
                    tokens = listOf(
                        WordToken("番茄炒蛋", "fān qié chǎo dàn", "tumis tomat telur", "Masakan rumahan khas Tiongkok"),
                        WordToken("麻婆豆腐", "má pó dòu fu", "tahu Mapo", "Masakan khas Sichuan"),
                        WordToken("下馆子", "xià guǎn zi", "makan di restoran", "Ungkapan sehari-hari")
                    )
                ),
                Sentence(
                    id = "s_cook3_2",
                    hanzi = "大龙：我先教你番茄炒蛋吧。你买三个番茄和五个鸡蛋。首先打鸡蛋，鸡蛋液里放点盐搅一搅，番茄也切成小块；然后先炒鸡蛋盛出来，再炒番茄；最后把鸡蛋和番茄一块儿炒一炒，再放点糖。要是喜欢的话还可以放一点葱花，让你的番茄炒蛋看起来更漂亮。铃美：听起来很容易，周末我也试试！",
                    pinyin = "Dà lóng: wǒ xiān jiāo nǐ fān qié chǎo dàn ba. nǐ mǎi sān gè fān qié hé wǔ gè jī dàn. shǒu xiān dǎ jī dàn, jī dàn yè lǐ fàng diǎn yán jiǎo yī jiǎo, fān qié yě qiē chéng xiǎo kuài; rán hòu xiān chǎo jī dàn chéng chū lái, zài chǎo fān qié; zuì hòu bǎ jī dàn hé fān qié yī kuàir chǎo yī chǎo, zài fàng diǎn táng. yào shì xǐ huan de huà hái kě yǐ fàng yī diǎn cōng huā, ràng nǐ de fān qié chǎo dàn kàn qǐ lái gèng piào liang. Líng měi: tīng qǐ lái hěn róng yì, zhōu mò wǒ yě shì shi!",
                    translation = "Dalong: Aku ajari tumis tomat telur dulu ya. Beli tiga tomat dan lima telur. Pertama kocok telur dengan sedikit garam, potong tomat menjadi potongan kecil; lalu tumis telur dulu dan angkat, baru tumis tomat; terakhir tumis telur dan tomat bersama lalu tambahkan sedikit gula. Kalau suka boleh taburi daun bawang agar terlihat lebih cantik. Lingmei: Kedengarannya mudah sekali, akhir pekan aku juga mau coba!",
                    tokens = listOf(
                        WordToken("首先……然后……最后……", "shǒu xiān ... rán hòu ... zuì hòu ...", "pertama... lalu... terakhir...", "Kata penghubung urutan"),
                        WordToken("切", "qiē", "memotong", "Kosakata memasak"),
                        WordToken("葱花", "cōng huā", "irisan daun bawang", "Bumbu masakan")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_cook3_1",
                    questionText = "大龙教大家做番茄炒蛋时，需要先炒什么？ (Saat Dalong mengajari memasak tumis tomat telur, apa yang harus ditumis terlebih dahulu?)",
                    options = listOf("先炒番茄 (Tumis tomat dulu)", "先炒鸡蛋 (Tumis telur dulu)", "先炒葱花 (Tumis daun bawang dulu)", "一起倒进锅里煮 (Rebus semua bersamaan)"),
                    correctAnswerIndex = 1,
                    explanation = "Dalong menjelaskan: '然后，你先炒鸡蛋，盛出来，再炒番茄'."
                )
            )
        ),

        // Cerita HSK 3 #22: What do you want to eat? (2) (你想吃什么 2)
        Story(
            id = "story_what_do_you_want_to_eat_2_hsk3",
            titleHanzi = "你想吃什么(2)",
            titlePinyin = "Nǐ Xiǎng Chī Shénme (Èr)",
            titleTranslation = "Kamu Ingin Makan Apa? (2)",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Setelah kenyang makan bersama di restoran, Wu Xiaomi mengusulkan patungan (AA), tetapi Dalong menepati janjinya untuk mentraktir dan membayar lewat Alipay dengan memindai QR.",
            coverEmoji = "🍽️",
            coverImageRes = R.drawable.cover_story_what_do_you_want_to_eat_2_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_eat2_1",
                    hanzi = "铃美：今天吃得太饱了，我会长胖的。大龙：这家店的菜真不错，服务也好。吴小咪：大家都吃完了吧，结账吧？我们AA怎么样？大龙：说好我请客的，别跟我客气。服务员，结账！苏南：那下次我们请客。吴小咪：也可以去我家，我做菜给你们吃。",
                    pinyin = "Líng měi: jīn tiān chī de tài bǎo le, wǒ huì zhǎng pàng de. Dà lóng: zhè jiā diàn de cài zhēn bù cuò, fú wù yě hǎo. Wú Xiǎo mī: dà jiā dōu chī wán le ba, jié zhàng ba? wǒ men AA zěn me yàng? Dà lóng: shuō hǎo wǒ qǐng kè de, bié gēn wǒ kè qi. fú wù yuán, jié zhàng! Sūn án: nà xià cì wǒ men qǐng kè. Wú Xiǎo mī: yě kě yǐ qù wǒ jiā, wǒ zuò cài gěi nǐ men chī.",
                    translation = "Lingmei: Hari ini makannya kenyang sekali, aku bakal naik berat badan nih. Dalong: Masakan restoran ini enak sekali, pelayanannya juga bagus. Wu Xiaomi: Semua sudah selesai makan kan, ayo bayar? Bagaimana kalau kita patungan (AA)? Dalong: Sudah janji aku yang traktir, jangan sungkan. Pelayan, minta tagihan! Sunan: Kalau begitu lain kali kami yang traktir. Wu Xiaomi: Boleh juga ke rumahku, nanti aku masak untuk kalian.",
                    tokens = listOf(
                        WordToken("饱", "bǎo", "kenyang", "Kosakata HSK 3: 饱 (bǎo)"),
                        WordToken("结账", "jié zhàng", "membayar tagihan", "Kosakata restoran"),
                        WordToken("请客", "qǐng kè", "mentraktir", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_eat2_2",
                    hanzi = "服务员：您好，您是支付宝还是微信？现金或者信用卡也可以。大龙：支付宝吧，谢谢。服务员：好的，您扫一下这个二维码就行。",
                    pinyin = "fú wù yuán: nín hǎo, nín shì Zhī fù bǎo hái shì Wēi xìn? xiàn jīn huò zhě xìn yòng kǎ yě kě yǐ. Dà lóng: Zhī fù bǎo ba, xiè xie. fú wù yuán: hǎo de, nín sǎo yī xià zhè gè èr wéi mǎ jiù xíng.",
                    translation = "Pelayan: Halo, Bapak mau bayar pakai Alipay atau WeChat Pay? Tunai atau kartu kredit juga bisa. Dalong: Pakai Alipay saja, terima kasih. Pelayan: Baik, silakan pindai kode QR ini saja.",
                    tokens = listOf(
                        WordToken("微信", "Wēi xìn", "WeChat", "Aplikasi populer Tiongkok"),
                        WordToken("现金", "xiàn jīn", "uang tunai", "Kosakata pembayaran"),
                        WordToken("二维码", "èr wéi mǎ", "kode QR", "Kosakata modern")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_eat2_1",
                    questionText = "最后谁付了这顿饭的钱？用什么方式付的？ (Siapa yang akhirnya membayar makanan dan pakai metode apa?)",
                    options = listOf("大家AA，用现金 (Patungan pakai tunai)", "大龙请客，用支付宝 (Dalong traktir pakai Alipay)", "吴小咪请客，用微信 (Wu Xiaomi traktir pakai WeChat)", "苏南请客，用信用卡 (Sunan traktir pakai kartu kredit)"),
                    correctAnswerIndex = 1,
                    explanation = "Dalong menepati janjinya untuk mentraktir dan membayar menggunakan Alipay."
                )
            )
        ),

        // Cerita HSK 3 #23: The Tortoise and the Hare (龟兔赛跑)
        Story(
            id = "story_tortoise_and_hare_hsk3",
            titleHanzi = "龟兔赛跑",
            titlePinyin = "Guītù Sàipǎo",
            titleTranslation = "Kura-Kura dan Kelinci Berlomba Lari",
            level = "HSK 3",
            category = "Fabel & Hikmah",
            description = "Fabel klasik tentang lomba lari antara kelinci yang sombong dan tertidur di bawah pohon melawan kura-kura yang berjalan lambat namun tekun tanpa pernah berhenti hingga garis finis.",
            coverEmoji = "🐢",
            coverImageRes = R.drawable.cover_story_tortoise_and_hare_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_torth_1",
                    hanzi = "从前，一个美丽的村子里有一只乌龟和一只兔子，它们决定举行一场跑步比赛。比赛开始后，乌龟一步一步地往前爬，非常有耐心。它知道自己爬得慢，但它也相信，只要坚持，一定会成功。",
                    pinyin = "cóng qián, yī gè měi lì de cūn zi lǐ yǒu yī zhī wū guī hé yī zhī tù zi, tā men jué dìng jǔ xíng yī chǎng pǎo bù bǐ sài. bǐ sài kāi shǐ hòu, wū guī yī bù yī bù de wǎng qián pá, fēi cháng yǒu nài xīn. tā zhī dào zì jǐ pá de màn, dàn tā yě xiāng xìn, zhǐ yào jiān chí, yī dìng huì chéng gōng.",
                    translation = "Dahulu kala, di sebuah desa yang indah ada seekor kura-kura dan seekor kelinci yang memutuskan mengadakan lomba lari. Setelah lomba dimulai, kura-kura merangkak maju selangkah demi selangkah dengan penuh kesabaran. Ia tahu dirinya lambat, tapi ia percaya selama gigih pasti akan berhasil.",
                    tokens = listOf(
                        WordToken("乌龟", "wū guī", "kura-kura", "Nama hewan"),
                        WordToken("兔子", "tù zi", "kelinci", "Nama hewan"),
                        WordToken("坚持", "jiān chí", "gigih / bertahan", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_torth_2",
                    hanzi = "兔子很快地跑起来，好像很容易赢得比赛。它看到乌龟离自己很远，觉得自己肯定赢了，于是决定在路边的树下休息一会儿。虽然乌龟爬得很慢，但它一步一步地接近终点，一直没有停。当兔子醒来时，发现乌龟已经快到终点线了。无论兔子多努力，还是输了比赛。这场比赛告诉我们，只要我们努力、不骄傲、坚持到最后，就能取得成功。",
                    pinyin = "tù zi hěn kuài de pǎo qǐ lái, hǎo xiàng hěn róng yì yíng dé bǐ sài. tā kàn dào wū guī lí zì jǐ hěn yuǎn, jué de zì jǐ kěn dìng yíng le, yú shì jué dìng zài lù biān de shù xià xiū xi yī huìr. suī rán wū guī pá de hěn màn, dàn tā yī bù yī bù de jiē jìn zhōng diǎn, yī zhí méi yǒu tíng. dāng tù zi xǐng lái shí, fā xiàn wū guī yǐ jīng kuài dào zhōng diǎn xiàn le. wú lùn tù zi duō nǔ lì, hái shì shū le bǐ sài. zhè chǎng bǐ sài gào su wǒ men, zhǐ yào wǒ men nǔ lì, bù jiāo ào, jiān chí dào zuì hòu, jiù néng qǔ dé chéng gōng.",
                    translation = "Kelinci berlari sangat cepat seolah mudah memenangkan lomba. Melihat kura-kura tertinggal jauh, ia merasa pasti menang, lalu memutuskan istirahat sejenak di bawah pohon pinggir jalan. Meski lambat, kura-kura terus mendekati garis finis tanpa pernah berhenti. Saat kelinci terbangun, kura-kura sudah hampir mencapai garis finis. Seberapa keras pun kelinci mengejar, ia tetap kalah. Lomba ini mengajarkan kita: selama kita berusaha, tidak sombong, dan gigih sampai akhir, kita pasti meraih keberhasilan.",
                    tokens = listOf(
                        WordToken("终点", "zhōng diǎn", "garis finis / titik akhir", "Kosakata olahraga"),
                        WordToken("骄傲", "jiāo ào", "sombong / bangga", "Kosakata HSK 3"),
                        WordToken("成功", "chéng gōng", "berhasil / sukses", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_torth_1",
                    questionText = "兔子为什么输掉了比赛？ (Mengapa kelinci kalah dalam lomba lari?)",
                    options = listOf(
                        "因为兔子迷路了 (Karena kelinci tersesat)",
                        "因为兔子骄傲并在路边树下睡着了 (Karena kelinci sombong dan tertidur di bawah pohon pinggir jalan)",
                        "因为兔子脚受伤了 (Karena kaki kelinci terluka)",
                        "因为乌龟坐了汽车 (Karena kura-kura naik mobil)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Kelinci merasa pasti menang lalu beristirahat dan tertidur di bawah pohon, sementara kura-kura terus berjalan tanpa henti."
                )
            )
        ),

        // Cerita HSK 3 #24: Buy milk tea (买奶茶)
        Story(
            id = "story_buy_milk_tea_hsk3",
            titleHanzi = "买奶茶",
            titlePinyin = "Mǎi Nǎichá",
            titleTranslation = "Membeli Teh Susu (Boba)",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Percakapan praktis memesan segelas teh susu original di kedai minuman: memilih suhu (es tanpa batu es), tingkat kemanisan (sedikit gula), serta membayar via WeChat Pay.",
            coverEmoji = "🧋",
            coverImageRes = R.drawable.cover_story_buy_milk_tea_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_bmt3_1",
                    hanzi = "服务员：你好，请问你想喝点什么？这是菜单。顾客：我要一杯原味奶茶，冰的，去冰。服务员：甜度有特别要求吗？我们有全糖、半糖、少糖、无糖。顾客：少糖，不用加别的东西了。服务员：请问您有我们的会员卡吗？会员每周三第一杯奶茶享半价优惠哦。",
                    pinyin = "fú wù yuán: nǐ hǎo, qǐng wèn nǐ xiǎng hē diǎn shén me? zhè shì cài dān. gù kè: wǒ yào yī bēi yuán wèi nǎi chá, bīng de, qù bīng. fú wù yuán: tián dù yǒu tè bié yāo qiú ma? wǒ men yǒu quán táng, bàn táng, shǎo táng, wú táng. gù kè: shǎo táng, bù yòng jiā bié de dōng xi le. fú wù yuán: qǐng wèn nín yǒu wǒ men de huì yuán kǎ ma? huì yuán měi Zhōu sān dì yī bēi nǎi chá xiǎng bàn jià yōu huì o.",
                    translation = "Pelayan: Halo, mau pesan minum apa? Ini menunya. Pelanggan: Saya pesan segelas teh susu rasa original, dingin, tanpa es batu. Pelayan: Ada permintaan khusus untuk tingkat kemanisan? Kami ada gula penuh, setengah gula, sedikit gula, dan tanpa gula. Pelanggan: Sedikit gula saja, tidak perlu tambah topping lain. Pelayan: Apakah punya kartu anggota? Anggota dapat diskon setengah harga untuk gelas pertama setiap Rabu.",
                    tokens = listOf(
                        WordToken("奶茶", "nǎi chá", "teh susu / milk tea", "Minuman populer"),
                        WordToken("去冰", "qù bīng", "tanpa es batu", "Istilah pesan minuman"),
                        WordToken("少糖", "shǎo táng", "sedikit gula", "Istilah tingkat kemanisan")
                    )
                ),
                Sentence(
                    id = "s_bmt3_2",
                    hanzi = "顾客：不用了，谢谢。服务员：好的，没关系。一杯原味冰奶茶，去冰、少糖，一共十元。顾客：微信付款可以吗？服务员：可以的，这是二维码，请扫这里。好的，这是收据，请稍等。（一分钟以后）23号原味奶茶好了。请拿好，慢走。顾客：谢谢，再见。",
                    pinyin = "gù kè: bù yòng le, xiè xie. fú wù yuán: hǎo de, méi guān xi. yī bēi yuán wèi bīng nǎi chá, qù bīng, shǎo táng, yī gòng shí yuán. gù kè: Wēi xìn fù kuǎn kě yǐ ma? fú wù yuán: kě yǐ de, zhè shì èr wéi mǎ, qǐng sǎo zhè lǐ. hǎo de, zhè shì shōu jù, qǐng shāo děng. (yī fēn zhōng yǐ hòu) 23 hào yuán wèi nǎi chá hǎo le. qǐng ná hǎo, màn zǒu. gù kè: xiè xie, zài jiàn.",
                    translation = "Pelanggan: Tidak usah, terima kasih. Pelayan: Baik, tidak apa-apa. Segelas teh susu dingin original, tanpa es, sedikit gula, total sepuluh yuan. Pelanggan: Bisa bayar pakai WeChat? Pelayan: Bisa, ini kode QR-nya, silakan pindai. Baik, ini struknya, mohon tunggu sebentar. (Satu menit kemudian) Nomor 23 teh susu original sudah siap. Silakan diterima, hati-hati di jalan. Pelanggan: Terima kasih, sampai jumpa.",
                    tokens = listOf(
                        WordToken("收据", "shōu jù", "struk / kuitansi", "Kosakata belanja"),
                        WordToken("稍等", "shāo děng", "tunggu sebentar", "Ungkapan sopan"),
                        WordToken("慢走", "màn zǒu", "hati-hati di jalan", "Salam perpisahan")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_bmt3_1",
                    questionText = "顾客点的原味奶茶要求什么样的甜度？ (Tingkat kemanisan apa yang diminta pelanggan untuk teh susunya?)",
                    options = listOf("全糖 (Gula penuh)", "半糖 (Setengah gula)", "少糖 (Sedikit gula)", "无糖 (Tanpa gula)"),
                    correctAnswerIndex = 2,
                    explanation = "Pelanggan memesan: '冰的，去冰' dan '少糖' (sedikit gula)."
                )
            )
        ),

        // Cerita HSK 3 #25: Kè Zhōu Qiú Jiàn (刻舟求剑)
        Story(
            id = "story_ke_zhou_qiu_jian_hsk3",
            titleHanzi = "刻舟求剑",
            titlePinyin = "Kè Zhōu Qiú Jiàn",
            titleTranslation = "Mengukir Perahu untuk Mencari Pedang",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah peribahasa terkenal tentang orang Negeri Chu yang pedangnya jatuh ke sungai, lalu ia malah membuat tanda di sisi perahu yang terus melaju untuk mencarinya saat tiba di tepi.",
            coverEmoji = "⛵",
            coverImageRes = R.drawable.cover_story_ke_zhou_qiu_jian_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_kzqj_1",
                    hanzi = "战国时，有一个楚国人坐船过江。船到江中间时，这个人不小心把身上的一把剑掉进了江里。他赶紧用手去抓，但是已经来不及了。船上的人都觉得很可惜，但是这个人却很自信地拿出一把小刀，在船舷上刻了一个标记，并对大家说：这是我的剑落水的地方。",
                    pinyin = "Zhàn guó shí, yǒu yī gè Chǔ guó rén zuò chuán guò jiāng. chuán dào jiāng zhōng jiān shí, zhè gè rén bù xiǎo xīn bǎ shēn shang de yī bǎ jiàn diào jìn le jiāng lǐ. tā gǎn jǐn yòng shǒu qù zhuā, dàn shì yǐ jīng lái bù jí le. chuán shàng de rén dōu jué de hěn kě xī, dàn shì zhè gè rén què hěn zì xìn de ná chū yī bǎ xiǎo dāo, zài chuán xián shàng kè le yī gè biāo jì, bìng duì dà jiā shuō: zhè shì wǒ de jiàn luò shuǐ de dì fang.",
                    translation = "Pada zaman Negara-Negara Berperang, ada seorang warga Negeri Chu menyeberangi sungai naik perahu. Di tengah sungai, ia tak sengaja menjatuhkan pedangnya ke sungai. Ia buru-buru meraihnya namun sudah terlambat. Semua penumpang merasa sayang, tetapi pria itu dengan percaya diri mengeluarkan pisau kecil, mengukir tanda di sisi perahu, lalu berkata: 'Di sinilah tempat pedangku jatuh ke air.'",
                    tokens = listOf(
                        WordToken("来不及", "lái bù jí", "terlambat / tidak sempat", "Kosakata HSK 3"),
                        WordToken("标记", "biāo jì", "tanda / penanda", "Kosakata cerita"),
                        WordToken("自信", "zì xìn", "percaya diri", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_kzqj_2",
                    hanzi = "船到了岸边以后，这个人立刻从船舷上有标记的地方跳进水里，想把自己的剑找回来，但是找了半天也没找到。大家听了以后大笑起来：剑掉进了江中，不再移动，而船一直在前进，你又怎么可能在这里找到呢？从此以后，我们用“刻舟求剑”这个成语来形容一些人不懂事情在发展变化，只能静止地看问题。",
                    pinyin = "chuán dào le àn biān yǐ hòu, zhè gè rén lì kè cóng chuán xián shàng yǒu biāo jì de dì fang tiào jìn shuǐ lǐ, xiǎng bǎ zì jǐ de jiàn zhǎo huí lái, dàn shì zhǎo le bàn tiān yě méi zhǎo dào. dà jiā tīng le yǐ hòu dà xiào qǐ lái: jiàn diào jìn le jiāng zhōng, bù zài yí dòng, ér chuán yī zhí zài qián jìn, nǐ yòu zěn me kě néng zài zhè lǐ zhǎo dào ne? cóng cǐ yǐ hòu, wǒ men yòng \"kè zhōu qiú jiàn\" zhè gè chéng yǔ lái xíng róng yī xiē rén bù dǒng shì qing zài fā zhǎn biàn huà, zhǐ néng jìng zhǐ de kàn wèn tí.",
                    translation = "Setelah perahu merapat ke tepi, pria itu segera melompat ke air tepat di bawah tanda ukirannya untuk mencari pedangnya, namun lama mencari tetap tak ketemu. Semua orang tertawa terbahak-bahak: 'Pedangnya jatuh di sungai dan tidak bergerak, sedangkan perahunya terus melaju, mana mungkin ketemu di sini?' Sejak itu, peribahasa 'Kè Zhōu Qiú Jiàn' dipakai untuk menyindir orang yang kaku dan tidak memahami bahwa keadaan selalu berubah.",
                    tokens = listOf(
                        WordToken("移动", "yí dòng", "bergerak / berpindah", "Kosakata HSK 3"),
                        WordToken("成语", "chéng yǔ", "peribahasa / idiom", "Istilah budaya"),
                        WordToken("变化", "biàn huà", "berubah / perubahan", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_kzqj_1",
                    questionText = "成语“刻舟求剑”用来形容什么样的人？ (Peribahasa 'Kè Zhōu Qiú Jiàn' digunakan untuk menggambarkan orang seperti apa?)",
                    options = listOf(
                        "擅长雕刻木头的人 (Orang yang pandai mengukir kayu)",
                        "不懂事情在发展变化、只用静止眼光看问题的人 (Orang yang kaku dan tidak paham bahwa situasi terus berubah)",
                        "游泳技术很好的人 (Orang yang pandai berenang)",
                        "非常勇敢的武士 (Prajurit yang sangat berani)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Peribahasa ini menyindir orang yang berpikiran statis dan tidak menyesuaikan diri dengan perubahan keadaan."
                )
            )
        ),

        // Cerita HSK 3 #26: Yǎn'ěr dào líng (掩耳盗铃)
        Story(
            id = "story_yan_er_dao_ling_hsk3",
            titleHanzi = "掩耳盗铃",
            titlePinyin = "Yǎn'ěr Dàolíng",
            titleTranslation = "Menutup Telinga Saat Mencuri Lonceng",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah jenaka tentang pencuri yang ingin menghancurkan lonceng besar dengan palu besi sambil menutup telinganya sendiri karena mengira jika ia tidak mendengar suaranya, orang lain pun tidak akan mendengar.",
            coverEmoji = "🔔",
            coverImageRes = R.drawable.cover_story_yan_er_dao_ling_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_yedl_1",
                    hanzi = "从前有一个人，看见别人家门口有一个大钟，就想把它偷走。可是钟又大又重，他就拿来一个铁锤，想把钟敲碎，然后一块一块地偷走。但是铁锤敲钟会有很大的声音，所有人都能听见，他肯定会被发现。",
                    pinyin = "cóng qián yǒu yī gè rén, kàn jiàn bié rén jiā mén kǒu yǒu yī gè dà zhōng, jiù xiǎng bǎ tā tōu zǒu. kě shì zhōng yòu dà yòu zhòng, tā jiù ná lái yī gè tiě chuí, xiǎng bǎ zhōng qiāo suì, rán hòu yī kuài yī kuài de tōu zǒu. dàn shì tiě chuí qiāo zhōng huì yǒu hěn dà de shēng yīn, suǒ yǒu rén dōu néng tīng jiàn, tā kěn dìng huì bèi fā xiàn.",
                    translation = "Dahulu ada seseorang melihat lonceng besar di depan rumah orang lain dan ingin mencurinya. Namun lonceng itu besar dan berat, jadi ia mengambil palu besi untuk memecahkannya lalu mencurinya potongan demi potongan. Tetapi memukul lonceng dengan palu akan menimbulkan suara sangat keras hingga semua orang mendengarnya dan ia pasti ketahuan.",
                    tokens = listOf(
                        WordToken("偷", "tōu", "mencuri", "Kosakata HSK 3"),
                        WordToken("声音", "shēng yīn", "suara / bunyi", "Kosakata HSK 3: 声音"),
                        WordToken("发现", "fā xiàn", "menemukan / ketahuan", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_yedl_2",
                    hanzi = "他又想了想：如果敲钟的时候把自己的耳朵捂起来，就什么都听不到了！他觉得自己听不到声音，别人也一定听不到。然后他一边捂耳朵，一边用铁锤敲钟。很多人都听到了钟声，赶来把这个小偷抓住了。这个成语就是“掩耳盗铃”，用来比喻自己骗自己的行为。",
                    pinyin = "tā yòu xiǎng le xiǎng: rú guǒ qiāo zhōng de shí hou bǎ zì jǐ de ěr duo wǔ qǐ lái, jiù shén me dōu tīng bù dào le! tā jué de zì jǐ tīng bù dào shēng yīn, bié rén yě yī dìng tīng bù dào. rán hòu tā yī biān wǔ ěr duo, yī biān yòng tiě chuí qiāo zhōng. hěn duō rén dōu tīng dào le zhōng shēng, gǎn lái bǎ zhè gè xiǎo tōu zhuā zhù le. zhè gè chéng yǔ jiù shì \"yǎn ěr dào líng\", yòng lái bǐ yù zì jǐ piàn zì jǐ de xíng wéi.",
                    translation = "Ia berpikir lagi: jika saat memukul lonceng ia menutup telinganya sendiri, ia tidak akan mendengar apa-apa! Ia mengira jika dirinya tidak mendengar, orang lain pun pasti tidak mendengar. Lalu ia memukul lonceng sambil menutup telinga. Banyak orang mendengar bunyi lonceng dan segera datang menangkap pencuri itu. Peribahasa ini adalah 'Yǎn'ěr Dàolíng', yang mengibaratkan perilaku menipu diri sendiri.",
                    tokens = listOf(
                        WordToken("耳朵", "ěr duo", "telinga", "Kosakata HSK 3: 耳朵"),
                        WordToken("小偷", "xiǎo tōu", "pencuri", "Kosakata HSK 3"),
                        WordToken("骗", "piàn", "menipu", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_yedl_1",
                    questionText = "成语“掩耳盗铃”主要用来比喻什么行为？ (Peribahasa 'Yǎn'ěr Dàolíng' terutama dipakai untuk mengibaratkan perilaku apa?)",
                    options = listOf("非常聪明的办法 (Cara yang sangat cerdas)", "自己骗自己的行为 (Perilaku menipu diri sendiri)", "保护耳朵的方法 (Cara melindungi telinga)", "乐于助人的精神 (Semangat suka menolong)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menegaskan: '我们经常用这个成语来比喻自己骗自己的行为'."
                )
            )
        ),

        // Cerita HSK 3 #27: Send a gift (2) (送礼物 二)
        Story(
            id = "story_send_a_gift_2_hsk3",
            titleHanzi = "送礼物(二)",
            titlePinyin = "Sòng Lǐwù (Èr)",
            titleTranslation = "Memberi Hadiah di Tiongkok (2)",
            level = "HSK 3",
            category = "Budaya Tiongkok",
            description = "Panduan etika budaya Tiongkok tentang hadiah-hadiah yang sebaiknya dihindari saat memberi kado kepada teman Tiongkok, seperti jam dinding, topi hijau, bunga krisan, payung, dan buah pir.",
            coverEmoji = "🎁",
            coverImageRes = R.drawable.cover_story_send_a_gift_2_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_gift2_1",
                    hanzi = "在中国，送礼物给朋友需要特别小心，有些礼物可能会让你的中国朋友不太开心。一般情况下，我们不会送钟给朋友，因为“送钟”听起来和“送终”一样，只有老人去世时才会这么说。如果你想送帽子，别送绿色的帽子，因为“绿帽子”在汉语中表示这个人被自己的爱人背叛了。",
                    pinyin = "zài Zhōng guó, sòng lǐ wù gěi péng you xū yào tè bié xiǎo xīn, yǒu xiē lǐ wù kě néng huì ràng nǐ de Zhōng guó péng you bù tài kāi xīn. yī bān qíng kuàng xià, wǒ men bù huì sòng zhōng gěi péng you, yīn wèi \"sòng zhōng\" tīng qǐ lái hé \"sòng zhōng\" yī yàng, zhǐ yǒu lǎo rén qù shì shí cái huì zhè me shuō. rú guǒ nǐ xiǎng sòng mào zi, bié sòng lǜ sè de mào zi, yīn wèi \"lǜ mào zi\" zài Hàn yǔ zhōng biǎo shì zhè gè rén bèi zì jǐ de ài ren bèi pàn le.",
                    translation = "Di Tiongkok, memberi hadiah kepada teman perlu sangat berhati-hati karena beberapa barang bisa membuat teman Tiongkok kurang senang. Umumnya kita tidak memberi jam dinding, karena 'sòng zhōng' (memberi jam) bunyinya sama dengan 'sòng zhōng' (mengantar kepergian/pemakaman). Jika ingin memberi topi, jangan beri topi hijau karena 'topi hijau' dalam bahasa Mandarin berarti seseorang dikhianati pasangannya.",
                    tokens = listOf(
                        WordToken("礼物", "lǐ wù", "hadiah / kado", "Kosakata HSK 3: 礼物"),
                        WordToken("小心", "xiǎo xīn", "berhati-hati", "Kosakata HSK 3: 小心"),
                        WordToken("帽子", "mào zi", "topi", "Kosakata HSK 3: 帽子")
                    )
                ),
                Sentence(
                    id = "s_gift2_2",
                    hanzi = "如果你想送花，菊花不是一个好的选择，因为这是给死人的花。伞和梨子也最好不要送，因为“伞”听起来像“散”，“梨”听起来像“离”，都有分离、分手的意思，不太吉利。你觉得送什么礼物给中国朋友好呢？",
                    pinyin = "rú guǒ nǐ xiǎng sòng huā, jú huā bù shì yī gè hǎo de xuǎn zé, yīn wèi zhè shì gěi sǐ rén de huā. sǎn hé lí zi yě zuì hǎo bù yào sòng, yīn wèi \"sǎn\" tīng qǐ lái xiàng \"sàn\", \"lí\" tīng qǐ lái xiàng \"lí\", dōu yǒu fēn lí, fēn shǒu de yì si, bù tài jí lì. nǐ jué de sòng shén me lǐ wù gěi Zhōng guó péng you hǎo ne?",
                    translation = "Jika ingin memberi bunga, bunga krisan bukan pilihan yang baik karena itu bunga untuk orang meninggal. Payung dan buah pir juga sebaiknya tidak diberikan, karena 'sǎn' (payung) terdengar seperti 'sàn' (bubar) dan 'lí' (pir) terdengar seperti 'lí' (berpisah), keduanya bermakna perpisahan dan kurang membawa keberuntungan. Menurutmu hadiah apa yang bagus diberikan kepada teman Tiongkok?",
                    tokens = listOf(
                        WordToken("伞", "sǎn", "payung", "Kosakata HSK 3: 伞"),
                        WordToken("分离", "fēn lí", "berpisah", "Kosakata budaya"),
                        WordToken("吉利", "jí lì", "membawa keberuntungan", "Kosakata budaya")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_gift2_1",
                    questionText = "在中国，为什么最好不要送伞和梨子给朋友？ (Di Tiongkok, mengapa sebaiknya tidak memberi payung dan buah pir kepada teman?)",
                    options = listOf(
                        "因为太便宜了 (Karena terlalu murah)",
                        "因为发音像“散”和“离”，有分离、分手的意思 (Karena pelafalannya mirip 'bubar' dan 'berpisah')",
                        "因为太重不好拿 (Karena terlalu berat dibawa)",
                        "因为只有春节才送 (Karena hanya diberikan saat Imlek)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Kata '伞' mirip '散' dan '梨' mirip '离', yang bermakna perpisahan sehingga dianggap kurang baik."
                )
            )
        ),

        // Cerita HSK 3 #28: Fill the bottle (把瓶子装满)
        Story(
            id = "story_fill_the_bottle_hsk3",
            titleHanzi = "把瓶子装满",
            titlePinyin = "Bǎ Píngzi Zhuāngmǎn",
            titleTranslation = "Mengisi Penuh Botol Kaca",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang ibu mengajari anak-anaknya pelajaran berharga tentang prioritas hidup melalui eksperimen memasukkan batu besar, pecahan kaca, dan pasir ke dalam botol kaca besar.",
            coverEmoji = "🫙",
            coverImageRes = R.drawable.cover_story_fill_the_bottle_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_fillb_1",
                    hanzi = "孩子们因为琐事打了起来。妈妈就把一个大玻璃瓶子拿出来，瓶子里装着满满的石头、玻璃碎片和沙子。之后，妈妈让孩子们把瓶子里的东西都倒出来，然后再装进去，先从沙子开始。每个孩子都试了试，最后都发现没有足够的空间装所有的石头。",
                    pinyin = "hái zi men yīn wèi suǒ shì dǎ le qǐ lái. mā ma jiù bǎ yī gè dà bō li píng zi ná chū lái, píng zi lǐ zhuāng zhe mǎn mǎn de shí tou, bō li suì piàn hé shā zi. zhī hòu, mā ma ràng hái zi men bǎ píng zi lǐ de dōng xi dōu dào chū lái, rán hòu zài zhuāng jìn qù, xiān cóng shā zi kāi shǐ. měi gè hái zi dōu shì le shì, zuì hòu dōu fā xiàn méi yǒu zú gòu de kōng jiān zhuāng suǒ yǒu de shí tou.",
                    translation = "Anak-anak bertengkar karena masalah sepele. Ibu lalu mengeluarkan sebuah botol kaca besar yang terisi penuh batu, pecahan kaca, dan pasir. Setelah itu, Ibu menyuruh anak-anak menuangkan seluruh isinya lalu memasukkannya kembali dimulai dari pasir. Setiap anak mencoba, dan akhirnya semua sadar tidak ada cukup ruang untuk memuat semua batu.",
                    tokens = listOf(
                        WordToken("瓶子", "píng zi", "botol", "Kosakata HSK 3: 瓶子"),
                        WordToken("石头", "shí tou", "batu", "Kosakata alam"),
                        WordToken("空间", "kōng jiān", "ruang", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_fillb_2",
                    hanzi = "妈妈指导孩子们重新装这个瓶子，这次先从石头开始，最后再装沙子。石头装进去后，沙子就沉积在石头的周围，最后所有东西都装进瓶子里了。妈妈说：“如果我们先从小东西开始装进去，大的石头就放不进去了。生活也是如此，如果你的生活先被不重要的事挤满了，那你就无法再装进更大、更重要的事了。”",
                    pinyin = "mā ma zhǐ dǎo hái zi men chóng xīn zhuāng zhè gè píng zi, zhè cì xiān cóng shí tou kāi shǐ, zuì hòu zài zhuāng shā zi. shí tou zhuāng jìn qù hòu, shā zi jiù chén jī zài shí tou de zhōu wéi, zuì hòu suǒ yǒu dōng xi dōu zhuāng jìn píng zi lǐ le. mā ma shuō: \"rú guǒ wǒ men xiān cóng xiǎo dōng xi kāi shǐ zhuāng jìn qù, dà de shí tou jiù fàng bù jìn qù le. shēng huó yě shì rú cǐ, rú guǒ nǐ de shēng huó xiān bèi bù zhòng yào de shì jǐ mǎn le, nà nǐ jiù wú fǎ zài zhuāng jìn gèng dà, gèng zhòng yào de shì le.\"",
                    translation = "Ibu membimbing anak-anak mengisi ulang botol itu, kali ini mulai dari batu dulu dan terakhir pasir. Setelah batu masuk, pasir mengisi celah di sekeliling batu, hingga semuanya muat masuk ke botol. Ibu berkata: 'Jika kita memulai dari benda kecil, batu besar tidak akan muat. Hidup pun demikian; jika hidupmu lebih dulu dipenuhi hal-hal tak penting, kamu tidak akan punya ruang lagi untuk hal-hal yang lebih besar dan lebih penting.'",
                    tokens = listOf(
                        WordToken("重要", "zhòng yào", "penting", "Kosakata HSK 3: 重要"),
                        WordToken("周围", "zhōu wéi", "sekeliling / sekitar", "Kosakata HSK 3"),
                        WordToken("生活", "shēng huó", "kehidupan", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_fillb_1",
                    questionText = "妈妈通过装瓶子的实验想告诉孩子们什么道理？ (Pelajaran apa yang ingin disampaikan Ibu lewat eksperimen mengisi botol?)",
                    options = listOf(
                        "沙子比石头更贵重 (Pasir lebih berharga dari batu)",
                        "生活中要先安排重要的事，不要先被琐事挤满 (Dalam hidup harus mendahulukan hal penting, bukan dipenuhi hal sepele)",
                        "玻璃瓶子很容易碎 (Botol kaca mudah pecah)",
                        "孩子们应该多收集石头 (Anak-anak harus rajin mengumpulkan batu)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Ibu berpesan agar hidup tidak lebih dulu dipenuhi hal-hal tak penting sehingga hal yang lebih penting tidak lagi mendapat tempat."
                )
            )
        )
    )
}
