package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart35: List<Story> by lazy {
    listOf(
        // Cerita HSK 3 #29: Chang'e to the Moon (嫦娥奔月)
        Story(
            id = "story_change_to_the_moon_hsk3",
            titleHanzi = "嫦娥奔月",
            titlePinyin = "Cháng'é Bēnyuè",
            titleTranslation = "Chang'e Terbang ke Bulan",
            level = "HSK 3",
            category = "Budaya & Mitologi",
            description = "Legenda Tiongkok klasik tentang Dewi Chang'e, istri pahlawan Hou Yi, yang karena kesepian meminum ramuan keabadian hingga melayang ke bulan bersama kelinci putih kecilnya.",
            coverEmoji = "🌕",
            coverImageRes = R.drawable.cover_story_change_to_the_moon_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_change_1",
                    hanzi = "嫦娥是中国神话里住在月亮上的仙女，她原来是英雄后羿的妻子。因为后羿经常不能回家，嫦娥每天都很孤单，只有一只小白兔陪着她。有一天，后羿得到一瓶神药，回家以后就把药给了妻子，还告诉她吃了这个药可以长生不老，等他回来以后一起吃。",
                    pinyin = "Cháng é shì Zhōng guó shén huà lǐ zhù zài yuè liang shàng de xiān nǚ, tā yuán lái shì yīng xióng Hòu Yì de qī zi. yīn wèi Hòu Yì jīng cháng bù néng huí jiā, Cháng é měi tiān dōu hěn gū dān, zhǐ yǒu yī zhī xiǎo bái tù péi zhe tā. yǒu yī tiān, Hòu Yì dé dào yī píng shén yào, huí jiā yǐ hòu jiù bǎ yào gěi le qī zi, hái gào su tā chī le zhè gè yào kě yǐ cháng shēng bù lǎo, děng tā huí lái yǐ hòu yī qǐ chī.",
                    translation = "Chang'e adalah bidadari dalam mitologi Tiongkok yang tinggal di bulan; dulunya ia istri pahlawan Hou Yi. Karena Hou Yi sering tidak bisa pulang, Chang'e setiap hari kesepian dan hanya ditemani seekor kelinci putih kecil. Suatu hari, Hou Yi memperoleh sebotol ramuan ajaib dan menitipkannya pada istrinya, berpesan bahwa obat itu memberi hidup abadi dan akan mereka minum bersama setelah ia kembali.",
                    tokens = listOf(
                        WordToken("神话", "shén huà", "mitologi", "Kosakata budaya"),
                        WordToken("孤单", "gū dān", "kesepian", "Kosakata HSK 3"),
                        WordToken("长生不老", "cháng shēng bù lǎo", "hidup abadi awet muda", "Chengyu populer")
                    )
                ),
                Sentence(
                    id = "s_change_2",
                    hanzi = "嫦娥太寂寞了，就偷偷地尝了这个神药，不知不觉把一瓶药都吃了。她觉得自己渐渐变轻了，连忙抱起小白兔，一直飞到了月亮上。后羿回家以后发现妻子和药都不见了，难过极了。月圆的时候，我们还能看到月亮上她和小白兔孤单的影子。",
                    pinyin = "Cháng é tài jì mò le, jiù tōu tōu de cháng le zhè gè shén yào, bù zhī bù jué bǎ yī píng yào dōu chī le. tā jué de zì jǐ jiàn jiàn biàn qīng le, lián máng bào qǐ xiǎo bái tù, yī zhí fēi dào le yuè liang shàng. Hòu Yì huí jiā yǐ hòu fā xiàn qī zi hé yào dōu bù jiàn le, nán guò jí le. yuè yuán de shí hou, wǒ men hái néng kàn dào yuè liang shàng tā hé xiǎo bái tù gū dān de yǐng zi.",
                    translation = "Chang'e terlalu kesepian lalu diam-diam mencicipi ramuan itu hingga tanpa sadar menghabiskan sebotol penuh. Ia merasa tubuhnya perlahan menjadi ringan, buru-buru memeluk kelinci putihnya, dan terbang terus hingga ke bulan. Ketika Hou Yi pulang dan mendapati istri serta obatnya lenyap, ia sangat berduka. Saat bulan purnama, kita masih bisa melihat bayangan kesepian dirinya dan kelinci putih di bulan.",
                    tokens = listOf(
                        WordToken("寂寞", "jì mò", "kesepian / sunyi", "Kosakata HSK 3"),
                        WordToken("渐渐", "jiàn jiàn", "perlahan-lahan", "Kosakata HSK 3"),
                        WordToken("影子", "yǐng zi", "bayangan", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_change_1",
                    questionText = "嫦娥飞到月亮上时，怀里抱着什么动物？ (Hewan apa yang dipeluk Chang'e saat terbang ke bulan?)",
                    options = listOf("小黑猫 (Kucing hitam kecil)", "小白兔 (Kelinci putih kecil)", "小黄狗 (Anjing kuning kecil)", "小猴子 (Monyet kecil)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyebutkan: '她觉得自己渐渐变轻了，连忙抱起小白兔，一直飞到了月亮上'."
                )
            )
        ),

        // Cerita HSK 3 #30: The dispute between southerners and northerners (南北之争)
        Story(
            id = "story_dispute_south_north_hsk3",
            titleHanzi = "南北之争",
            titlePinyin = "Nánběi zhī Zhēng",
            titleTranslation = "Perbedaan Selera Selatan dan Utara Tiongkok",
            level = "HSK 3",
            category = "Budaya Tiongkok",
            description = "Perbedaan selera kuliner yang unik antara penduduk Tiongkok Selatan dan Utara—mulai dari kembang tahu manis vs asin, tumis tomat telur, hingga bakcang asin vs manis.",
            coverEmoji = "🍙",
            coverImageRes = R.drawable.cover_story_dispute_south_north_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_sn_1",
                    hanzi = "你可能经常听中国人介绍自己是南方人或者北方人，在生活中，中国的南方和北方有不少不同。比如，南方人大多数喜欢吃甜的东西，所以豆腐脑在南方是甜的，西红柿炒蛋也会放一点糖，但是这两种吃的在北方都是咸的。",
                    pinyin = "nǐ kě néng jīng cháng tīng Zhōng guó rén jiè shào zì jǐ shì nán fāng rén huò zhě běi fāng rén, zài shēng huó zhōng, Zhōng guó de nán fāng hé běi fāng yǒu bù shǎo bù tóng. bǐ rú, nán fāng rén dà duō shù xǐ huan chī tián de dōng xi, suǒ yǐ dòu fu nǎo zài nán fāng shì tián de, xī hóng shì chǎo dàn yě huì fàng yī diǎn táng, dàn shì zhè liǎng zhǒng chī de zài běi fāng dōu shì xián de.",
                    translation = "Kamu mungkin sering mendengar orang Tiongkok memperkenalkan diri sebagai orang Selatan atau orang Utara; dalam keseharian, Selatan dan Utara Tiongkok punya banyak perbedaan. Misalnya, mayoritas orang Selatan suka makanan manis, sehingga kembang tahu di Selatan manis dan tumis tomat telur diberi sedikit gula, sedangkan di Utara keduanya gurih/asin.",
                    tokens = listOf(
                        WordToken("南方", "nán fāng", "bagian selatan", "Kosakata HSK 3"),
                        WordToken("北方", "běi fāng", "bagian utara", "Kosakata HSK 3"),
                        WordToken("咸", "xián", "asin / gurih", "Kosakata rasa")
                    )
                ),
                Sentence(
                    id = "s_sn_2",
                    hanzi = "但有意思的是，吃粽子的时候，南方人喜欢吃咸粽子，北方人却喜欢有枣子加糖的甜粽子。如果你到中国来，一定要试一试南方和北方不同的味道。",
                    pinyin = "dàn yǒu yì si de shì, chī zòng zi de shí hou, nán fāng rén xǐ huan chī xián zòng zi, běi fāng rén què xǐ huan yǒu zǎo zi jiā táng de tián zòng zi. rú guǒ nǐ dào Zhōng guó lái, yī dìng yào shì yī shì nán fāng hé běi fāng bù tóng de wèi dào.",
                    translation = "Namun menariknya, saat makan bakcang (zongzi), orang Selatan justru suka bakcang asin, sedangkan orang Utara menyukai bakcang manis berisi kurma merah dan gula. Jika kamu datang ke Tiongkok, pastikan mencoba cita rasa berbeda dari Selatan dan Utara.",
                    tokens = listOf(
                        WordToken("粽子", "zòng zi", "bakcang", "Makanan tradisional Tiongkok"),
                        WordToken("味道", "wèi dào", "rasa / cita rasa", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_sn_1",
                    questionText = "吃粽子的时候，中国北方人一般喜欢哪种口味？ (Saat makan bakcang, rasa apa yang umumnya disukai orang Tiongkok Utara?)",
                    options = listOf("咸粽子 (Bakcang asin)", "甜粽子（枣子加糖） (Bakcang manis dengan kurma dan gula)", "辣粽子 (Bakcang pedas)", "酸粽子 (Bakcang asam)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menjelaskan: '北方人却喜欢有枣子加糖的甜粽子'."
                )
            )
        ),

        // Cerita HSK 3 #31: Yu Gong moves the mountains (愚公移山)
        Story(
            id = "story_yu_gong_moves_mountains_hsk3",
            titleHanzi = "愚公移山",
            titlePinyin = "Yúgōng Yíshān",
            titleTranslation = "Kakek Yugong Memindahkan Gunung",
            level = "HSK 3",
            category = "Sejarah & Peribahasa (Chengyu)",
            description = "Kisah legendaris Kakek Yugong berusia 90 tahun yang bertekad menggali dua gunung besar di depan rumahnya turun-temurun bersama keluarganya hingga menggugah hati Kaisar Langit.",
            coverEmoji = "⛰️",
            coverImageRes = R.drawable.cover_story_yu_gong_moves_mountains_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_yugong_1",
                    hanzi = "很久以前，有一个叫愚公的老人，他家门口有两座大山，挡住了他们一家的路，很不方便。于是，90多岁的愚公决定带领全家一起把这两座大山搬走，把土和石头运到东边的大海里去。他们不停地工作着，一天也没休息过。",
                    pinyin = "hěn jiǔ yǐ qián, yǒu yī gè jiào Yú gōng de lǎo rén, tā jiā mén kǒu yǒu liǎng zuò dà shān, dǎng zhù le tā men yī jiā de lù, hěn bù fāng biàn. yú shì, 90 duō suì de Yú gōng jué dìng dài lǐng quán jiā yī qǐ bǎ zhè liǎng zuò dà shān bān zǒu, bǎ tǔ hé shí tou yùn dào dōng biān de dà hǎi lǐ qù. tā men bù tíng de gōng zuò zhe, yī tiān yě méi xiū xi guo.",
                    translation = "Dahulu kala ada seorang kakek bernama Yugong; di depan rumahnya berdiri dua gunung besar yang menghalangi jalan keluarganya sehingga sangat merepotkan. Maka Yugong yang berusia 90-an tahun memutuskan mengajak seluruh keluarganya memindahkan kedua gunung itu dan mengangkut tanah serta batunya ke laut timur. Mereka bekerja tanpa henti tanpa libur sehari pun.",
                    tokens = listOf(
                        WordToken("搬", "bān", "memindahkan", "Kosakata HSK 3: 搬 (bān)"),
                        WordToken("决定", "jué dìng", "memutuskan", "Kosakata HSK 3"),
                        WordToken("大海", "dà hǎi", "lautan luas", "Kosakata alam")
                    )
                ),
                Sentence(
                    id = "s_yugong_2",
                    hanzi = "有一个聪明的老人嘲笑愚公说他不可能搬走大山。愚公说即使自己死了，还有儿子，儿子死了还有孙子，可以永远挖下去，当然可以成功。后来，天上的玉帝被愚公家不怕困难的精神感动了，就派两个神仙把两座大山移动到别的地方了。现在我们用“愚公移山”来形容不管多么困难，只要有毅力坚持下去，最后就一定能成功。",
                    pinyin = "yǒu yī gè cōng ming de lǎo rén cháo xiào Yú gōng shuō tā bù kě néng bān zǒu dà shān. Yú gōng shuō jí shǐ zì jǐ sǐ le, hái yǒu ér zi, ér zi sǐ le hái yǒu sūn zi, kě yǐ yǒng yuǎn wā xià qù, dāng rán kě yǐ chéng gōng. hòu lái, tiān shàng de Yù dì bèi Yú gōng jiā bù pà kùn nan de jīng shén gǎn dòng le, jiù pài liǎng gè shén xiān bǎ liǎng zuò dà shān yí dòng dào bié de dì fang le. xiàn zài wǒ men yòng \"yú gōng yí shān\" lái xíng róng bù guǎn duō me kùn nan, zhǐ yào yǒu yì lì jiān chí xià qù, zuì hòu jiù yī dìng néng chéng gōng.",
                    translation = "Seorang kakek cerdik menertawakan Yugong dan berkata ia mustahil memindahkan gunung. Yugong menjawab bahwa meski ia tiada masih ada anaknya, dan setelah anaknya masih ada cucunya yang bisa terus menggali selamanya sehingga pasti berhasil. Akhirnya Kaisar Langit terharu oleh semangat pantang menyerah mereka dan mengutus dua dewa memindahkan kedua gunung itu. Kini peribahasa 'Yúgōng Yíshān' menggambarkan ketekunan: seberat apa pun rintangan, dengan kegigihan pasti akan berhasil.",
                    tokens = listOf(
                        WordToken("困难", "kùn nan", "kesulitan / rintangan", "Kosakata HSK 3"),
                        WordToken("精神", "jīng shén", "semangat / jiwa", "Kosakata HSK 3"),
                        WordToken("毅力", "yì lì", "ketekunan / kegigihan", "Kosakata inspiratif")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_yugong_1",
                    questionText = "成语“愚公移山”告诉我们什么精神？ (Semangat apa yang diajarkan peribahasa 'Yúgōng Yíshān'?)",
                    options = listOf("遇到困难就放弃 (Menyerah saat sulit)", "不管多么困难，只要有毅力坚持就能成功 (Seberat apa pun rintangan, dengan kegigihan pasti berhasil)", "搬家比挖山容易 (Pindah rumah lebih mudah)", "只有年轻人能成功 (Hanya anak muda yang bisa sukses)"),
                    correctAnswerIndex = 1,
                    explanation = "Peribahasa ini memuji kegigihan dan tekad pantang menyerah dalam menghadapi tantangan besar."
                )
            )
        ),

        // Cerita HSK 3 #32: Stupid thief (愚蠢的小偷)
        Story(
            id = "story_stupid_thief_hsk3",
            titleHanzi = "愚蠢的小偷",
            titlePinyin = "Yúchǔn de Xiǎotōu",
            titleTranslation = "Pencuri yang Ceroboh",
            level = "HSK 3",
            category = "Berita Unik",
            description = "Berita unik dari Provinsi Jiangsu tentang seorang pencuri yang ceroboh meninggalkan ponsel dan kartu bank miliknya sendiri di rumah korban, lalu menelepon memohon agar dikembalikan.",
            coverEmoji = "🕵️",
            coverImageRes = R.drawable.cover_story_stupid_thief_hsk3,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_stthief_1",
                    hanzi = "最近，江苏省发生了一件偷东西的案件。警察在被偷的房间检查时，发现了陌生的手机和银行卡，这些都不是房间主人的。后来，一个男人打电话来求被偷的人把他的手机和银行卡还给他。原来，这个男人就是小偷，偷东西的时候不小心把自己的东西忘在了房间里。目前，这个小偷被警察带回了警察局。",
                    pinyin = "zuì jìn, Jiāng sū shěng fā shēng le yī jiàn tōu dōng xi de àn jiàn. jǐng chá zài bèi tōu de fáng jiān jiǎn chá shí, fā xiàn le mò shēng de shǒu jī hé yín háng kǎ, zhè xiē dōu bù shì fáng jiān zhǔ rén de. hòu lái, yī gè nán rén dǎ diàn huà lái qiú bèi tōu de rén bǎ tā de shǒu jī hé yín háng kǎ huán gěi tā. yuán lái, zhè gè nán rén jiù shì xiǎo tōu, tōu dōng xi de shí hou bù xiǎo xīn bǎ zì jǐ de dōng xi wàng zài le fáng jiān lǐ. mù qián, zhè gè xiǎo tōu bèi jǐng chá dài huí le jǐng chá jú.",
                    translation = "Baru-baru ini di Provinsi Jiangsu terjadi kasus pencurian. Saat polisi memeriksa kamar yang kemalingan, mereka menemukan ponsel dan kartu bank asing yang bukan milik penghuni kamar. Belakangan, seorang pria menelepon memohon kepada korban agar mengembalikan ponsel dan kartu banknya. Ternyata pria itu adalah pencurinya sendiri yang tak sengaja meninggalkan barangnya saat mencuri. Saat ini pencuri tersebut telah dibawa ke kantor polisi.",
                    tokens = listOf(
                        WordToken("案件", "àn jiàn", "kasus hukum", "Kosakata berita"),
                        WordToken("陌生", "mò shēng", "asing / tidak dikenal", "Kosakata HSK 3"),
                        WordToken("原来", "yuán lái", "ternyata", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_stthief_1",
                    questionText = "这个小偷是怎么被发现身份的？ (Bagaimana identitas pencuri itu terungkap?)",
                    options = listOf("监控拍到了他的脸 (Terekam CCTV)", "他把自己的手机和银行卡忘在房间里并打电话要回来 (Ia meninggalkan ponsel dan kartu banknya lalu menelepon minta dikembalikan)", "邻居认出了他 (Tetangga mengenalinya)", "他自己走进警察局 (Ia menyerahkan diri)"),
                    correctAnswerIndex = 1,
                    explanation = "Pencuri itu lupa mengambil ponsel dan kartu banknya sendiri lalu menelepon korban untuk memintanya kembali."
                )
            )
        ),

        // Cerita HSK 3 #33: Say goodbye to shyness (告别害羞)
        Story(
            id = "story_say_goodbye_to_shyness_hsk3",
            titleHanzi = "告别害羞",
            titlePinyin = "Gàobié Hàixiū",
            titleTranslation = "Mengucapkan Selamat Tinggal pada Rasa Malu",
            level = "HSK 3",
            category = "Gaya Hidup & Pengembangan Diri",
            description = "Cara mengatasi rasa malu dan membangun rasa percaya diri: pahami sumber rasa tidak aman, latih keterampilan secara tekun, kenali kelebihan diri, dan jangan terlalu memikirkan penilaian orang lain.",
            coverEmoji = "✨",
            coverImageRes = R.drawable.cover_story_say_goodbye_to_shyness_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_shy3_1",
                    hanzi = "你是一个容易害羞的人吗？其实，害羞的原因是不安全感，很多时候是因为不自信。比如，也许你在做演讲的时候会害羞，那么就花一万个小时提升你的演讲技能吧！当你花了一万个小时在一件事上，你就可以成为专家，你会对这件事充满自信。",
                    pinyin = "nǐ shì yī gè róng yì hài xiū de rén ma? qí shí, hài xiū de yuán yīn shì bù ān quán gǎn, hěn duō shí hou shì yīn wèi bù zì xìn. bǐ rú, yě xǔ nǐ zài zuò yǎn jiǎng de shí hou huì hài xiū, nà me jiù huā yī wàn gè xiǎo shí tí shēng nǐ de yǎn jiǎng jì néng ba! dāng nǐ huā le yī wàn gè xiǎo shí zài yī jiàn shì shàng, nǐ jiù kě yǐ chéng wéi zhuān jiā, nǐ huì duì zhè jiàn shì chōng mǎn zì xìn.",
                    translation = "Apakah kamu orang yang mudah malu? Sebenarnya penyebab rasa malu adalah rasa tidak aman, dan sering kali karena kurang percaya diri. Misalnya jika kamu malu saat berpidato, luangkan sepuluh ribu jam untuk mengasah kemampuan pidatomu! Ketika kamu mencurahkan sepuluh ribu jam pada satu hal, kamu bisa menjadi ahli dan merasa penuh percaya diri.",
                    tokens = listOf(
                        WordToken("害羞", "hài xiū", "malu / pemalu", "Kosakata HSK 3"),
                        WordToken("演讲", "yǎn jiǎng", "berpidato / presentasi", "Kosakata HSK 3"),
                        WordToken("专家", "zhuān jiā", "ahli / pakar", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_shy3_2",
                    hanzi = "你也应该知道自己的优势和劣势，问问你自己：我擅长做什么？我有过哪些成就？这样也能让自己开始自信。当然，也不要太在乎别人怎么看自己，因为实际上大部分人都很忙，没有时间注意你做了什么或者没做什么。",
                    pinyin = "nǐ yě yīng gāi zhī dào zì jǐ de yōu shì hé liè shì, wèn wen nǐ zì jǐ: wǒ shàn cháng zuò shén me? wǒ yǒu guo nǎ xiē chéng jiù? zhè yàng yě néng ràng zì jǐ kāi shǐ zì xìn. dāng rán, yě bù yào tài zài hu bié rén zěn me kàn zì jǐ, yīn wèi shí jì shàng dà bù fen rén dōu hěn máng, méi yǒu shí jiān zhù yì nǐ zuò le shén me huò zhě méi zuò shén me.",
                    translation = "Kamu juga perlu mengenali kelebihan dan kekurangan diri sendiri, tanyakan pada dirimu: apa yang aku kuasai? Pencapaian apa yang pernah kuraih? Ini juga membantu menumbuhkan rasa percaya diri. Tentu saja, jangan terlalu memikirkan pandangan orang lain, karena kenyataannya sebagian besar orang sangat sibuk dan tidak sempat memperhatikan apa yang kamu lakukan.",
                    tokens = listOf(
                        WordToken("擅长", "shàn cháng", "mahir / pandai dalam", "Kosakata HSK 3"),
                        WordToken("成就", "chéng jiù", "pencapaian / prestasi", "Kosakata HSK 3"),
                        WordToken("在乎", "zài hu", "memedulikan / ambil pusing", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_shy3_1",
                    questionText = "文章为什么说不要太在乎别人怎么看自己？ (Mengapa artikel ini mengatakan jangan terlalu memikirkan pandangan orang lain?)",
                    options = listOf("因为别人都不喜欢说话 (Karena orang lain tidak suka bicara)", "因为实际上大部分人都很忙，没时间注意你 (Karena kenyataannya sebagian besar orang sibuk dan tidak sempat memperhatikanmu)", "因为别人看不见你 (Karena orang lain tidak melihatmu)", "因为你不需要朋友 (Karena kamu tidak butuh teman)"),
                    correctAnswerIndex = 1,
                    explanation = "Artikel menjelaskan bahwa kebanyakan orang terlalu sibuk dengan urusan sendiri untuk memperhatikan gerak-gerik kita."
                )
            )
        ),

        // Cerita HSK 3 #35: Enjoy the holidays (享受假期)
        Story(
            id = "story_enjoy_the_holidays_hsk3",
            titleHanzi = "享受假期",
            titlePinyin = "Xiǎngshòu Jiàqī",
            titleTranslation = "Menikmati Hari Libur",
            level = "HSK 3",
            category = "Gaya Hidup & Kesehatan",
            description = "Cara mengisi hari libur dengan bermakna bagi pekerja kota besar: lakukan hal yang disukai, rapikan rumah, hubungi teman lama dan keluarga, buat daftar keinginan, dan hindari begadang.",
            coverEmoji = "🏖️",
            coverImageRes = R.drawable.cover_story_enjoy_the_holidays_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_hol3_1",
                    hanzi = "现在人们越来越忙，很多在大城市工作的人已经不知道怎么享受假期了。放假的时候，你可以花时间做你想做的事情：看电影、睡觉、运动……任何事情都可以！如果我们在假期利用时间收拾屋子和衣服，假期结束的时候，你也会感到度过了有意义的时光。",
                    pinyin = "xiàn zài rén men yuè lái yuè máng, hěn duō zài dà chéng shì gōng zuò de rén yǐ jīng bù zhī dào zěn me xiǎng shòu jià qī le. fàng jià de shí hou, nǐ kě yǐ huā shí jiān zuò nǐ xiǎng zuò de shì qing: kàn diàn yǐng, shuì jiào, yùn dòng... rèn hé shì qing dōu kě yǐ! rú guǒ wǒ men zài jià qī lì yòng shí jiān shōu shi wū zi hé yī fu, jià qī jié shù de shí hou, nǐ yě huì gǎn dào dù guò le yǒu yì yì de shí guāng.",
                    translation = "Sekarang orang-orang semakin sibuk, banyak pekerja di kota besar sudah lupa cara menikmati liburan. Saat libur, kamu bisa meluangkan waktu melakukan hal yang kamu inginkan: menonton film, tidur, berolahraga... apa saja boleh! Jika kita memanfaatkan liburan untuk merapikan rumah dan pakaian, di akhir liburan kamu juga akan merasa telah melewati waktu yang bermakna.",
                    tokens = listOf(
                        WordToken("享受", "xiǎng shòu", "menikmati", "Kosakata HSK 3"),
                        WordToken("假期", "jià qī", "masa liburan", "Kosakata HSK 3"),
                        WordToken("收拾", "shōu shi", "merapikan / membereskan", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_hol3_2",
                    hanzi = "这也是你联系老朋友和家人的好机会。你还可以做一张愿望清单，把想做的事情都写下来，完成一件划掉一件，你会越来越有成就感。如果第二天你就要工作了，记得不要熬夜，早睡早起。假期是我们身体和心理放松的时间，我们都应该好好珍惜。",
                    pinyin = "zhè yě shì nǐ lián xì lǎo péng you hé jiā rén de hǎo jī huì. nǐ hái kě yǐ zuò yī zhāng yuàn wàng qīng dān, bǎ xiǎng zuò de shì qing dōu xiě xià lái, wán chéng yī jiàn huà diào yī jiàn, nǐ huì yuè lái yuè yǒu chéng jiù gǎn. rú guǒ dì èr tiān nǐ jiù yào gōng zuò le, jì de bù yào áo yè, zǎo shuì zǎo qǐ. jià qī shì wǒ men shēn tǐ hé xīn lǐ fàng sōng de shí jiān, wǒ men dōu yīng gāi hǎo hǎo zhēn xī.",
                    translation = "Ini juga kesempatan bagus untuk menghubungi teman lama dan keluarga. Kamu bisa membuat daftar keinginan, menuliskan semua hal yang ingin dilakukan, lalu mencoretnya satu per satu saat selesai agar semakin merasa puas. Jika keesokan harinya sudah harus bekerja, ingat jangan begadang dan tidurlah lebih awal. Liburan adalah waktu relaksasi fisik dan mental yang harus kita hargai baik-baik.",
                    tokens = listOf(
                        WordToken("熬夜", "áo yè", "begadang", "Kosakata sehari-hari"),
                        WordToken("放松", "fàng sōng", "santai / relaksasi", "Kosakata HSK 3"),
                        WordToken("珍惜", "zhēn xī", "menghargai / menyayangi", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_hol3_1",
                    questionText = "如果第二天就要工作了，文章提醒我们应该注意什么？ (Jika besok sudah harus bekerja, apa yang diingatkan artikel ini?)",
                    options = listOf("继续通宵看电影 (Begadang nonton film)", "不要熬夜，早睡早起 (Jangan begadang, tidur dan bangun awal)", "不要收拾屋子 (Jangan merapikan rumah)", "不要联系家人 (Jangan hubungi keluarga)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks mengingatkan: '如果第二天你就要工作了，记得不要熬夜，早睡早起'."
                )
            )
        ),

        // Cerita HSK 3 #36: Crazy Driver (疯狂的司机)
        Story(
            id = "story_crazy_driver_hsk3",
            titleHanzi = "疯狂的司机",
            titlePinyin = "Fēngkuáng de Sījī",
            titleTranslation = "Pengemudi yang Nekat",
            level = "HSK 3",
            category = "Humor & Cerita Pendek",
            description = "Lelucon singkat tentang seorang kakek yang ditelepon istrinya agar berhati-hati karena ada satu orang gila menyetir melawan arah di jalan tol, namun si kakek malah menjawab bukan satu, melainkan ratusan!",
            coverEmoji = "🚗",
            coverImageRes = R.drawable.cover_story_crazy_driver_hsk3,
            estimatedReadMinutes = 1,
            sentences = listOf(
                Sentence(
                    id = "s_cdriv_1",
                    hanzi = "一位高龄老人在高速公路上驾驶时，接到了妻子打来的电话，妻子焦急地告诉他说：老公，小心！我刚从新闻上看到报道说，在280号公路上有一个疯子正在开车逆行！开车的老人说：我知道，可是不是一个，而是成百上千个！",
                    pinyin = "yī wèi gāo líng lǎo rén zài gāo sù gōng lù shàng jià shǐ shí, jiē dào le qī zi dǎ lái de diàn huà, qī zi jiāo jí de gào su tā shuō: lǎo gōng, xiǎo xīn! wǒ gāng cóng xīn wén shàng kàn dào bào dào shuō, zài 280 hào gōng lù shàng yǒu yī gè fēng zi zhèng zài kāi chē nì xíng! kāi chē de lǎo rén shuō: wǒ zhī dào, kě shì bù shì yī gè, ér shì chéng bǎi shàng qiān gè!",
                    translation = "Seorang kakek lanjut usia sedang menyetir di jalan tol ketika menerima telepon dari istrinya yang berkata dengan cemas: 'Suamiku, hati-hati! Aku baru lihat berita, katanya di Jalan Tol 280 ada satu orang gila yang menyetir melawan arah!' Kakek yang menyetir itu menjawab: 'Aku tahu, tapi bukan cuma satu, melainkan ratusan bahkan ribuan!'",
                    tokens = listOf(
                        WordToken("高速公路", "gāo sù gōng lù", "jalan tol", "Kosakata transportasi"),
                        WordToken("逆行", "nì xíng", "melawan arah", "Istilah lalu lintas"),
                        WordToken("成百上千", "chéng bǎi shàng qiān", "ratusan hingga ribuan", "Ungkapan jumlah")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_cdriv_1",
                    questionText = "这个笑话里，真正开车逆行的人是谁？ (Dalam lelucon ini, siapa sebenarnya yang menyetir melawan arah?)",
                    options = listOf("他的妻子 (Istrinya)", "这位开车的老人自己 (Kakek yang menyetir itu sendiri)", "新闻记者 (Wartawan berita)", "成百上千个其他司机 (Ratusan pengemudi lain)"),
                    correctAnswerIndex = 1,
                    explanation = "Si kakek sendiri yang sedang melawan arah sehingga semua mobil lain terlihat datang dari arah berlawanan."
                )
            )
        ),

        // Cerita HSK 3 #37: Inertial Thinking (惯性思维)
        Story(
            id = "story_inertial_thinking_hsk3",
            titleHanzi = "惯性思维",
            titlePinyin = "Guànxìng Sīwéi",
            titleTranslation = "Pola Pikir Kebiasaan",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Seorang pemilik hotel menguji tiga manajer dengan pertanyaan klasik 'lebih dulu ayam atau telur?'—jawaban cerdas manajer ketiga membuktikan pentingnya keluar dari pola pikir kaku.",
            coverEmoji = "🐣",
            coverImageRes = R.drawable.cover_story_inertial_thinking_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_inert_1",
                    hanzi = "一家酒店经营得很好，老板打算在三个部门经理中选出一位总经理。老板问第一位部门经理：“是先有鸡还是先有蛋？”第一位立刻回答：“先有鸡。”第二位肯定地回答：“先有蛋。”",
                    pinyin = "yī jiā jiǔ diàn jīng yíng de hěn hǎo, lǎo bǎn dǎ suàn zài sān gè bù mén jīng lǐ zhōng xuǎn chū yī wèi zǒng jīng lǐ. lǎo bǎn wèn dì yī wèi bù mén jīng lǐ: \"shì xiān yǒu jī hái shì xiān yǒu dàn?\" dì yī wèi lì kè huí dá: \"xiān yǒu jī.\" dì èr wèi kěn dìng de huí dá: \"xiān yǒu dàn.\"",
                    translation = "Sebuah hotel berjalan sangat baik, dan sang pemilik berencana memilih seorang manajer umum dari tiga manajer departemen. Sang bos bertanya pada manajer pertama: 'Lebih dulu ayam atau lebih dulu telur?' Manajer pertama langsung menjawab: 'Lebih dulu ayam.' Manajer kedua menjawab dengan yakin: 'Lebih dulu telur.'",
                    tokens = listOf(
                        WordToken("经营", "jīng yíng", "mengelola usaha", "Kosakata bisnis"),
                        WordToken("总经理", "zǒng jīng lǐ", "manajer umum", "Jabatan perusahaan"),
                        WordToken("立刻", "lì kè", "segera / langsung", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_inert_2",
                    hanzi = "第三位部门经理认真地回答：“客人先点鸡，就先有鸡；客人先点蛋，就先有蛋。”老板笑了，他决定选第三位部门经理做这家酒店的总经理。当我们换个角度，跳出惯性思维的限制时，我们就走上了一条新路。",
                    pinyin = "dì sān wèi bù mén jīng lǐ rèn zhēn de huí dá: \"kè rén xiān diǎn jī, jiù xiān yǒu jī; kè rén xiān diǎn dàn, jiù xiān yǒu dàn.\" lǎo bǎn xiào le, tā jué dìng xuǎn dì sān wèi bù mén jīng lǐ zuò zhè jiā jiǔ diàn de zǒng jīng lǐ. dāng wǒ men huàn gè jiǎo dù, tiào chū guàn xìng sī wéi de xiàn zhì shí, wǒ men jiù zǒu shàng le yī tiáo xīn lù.",
                    translation = "Manajer ketiga menjawab dengan sungguh-sungguh: 'Kalau tamu pesan ayam dulu, ya ada ayam dulu; kalau tamu pesan telur dulu, ya ada telur dulu.' Sang bos tersenyum dan memutuskan memilih manajer ketiga menjadi manajer umum hotel. Saat kita mengubah sudut pandang dan keluar dari batasan pola pikir kebiasaan, kita akan menemukan jalan baru.",
                    tokens = listOf(
                        WordToken("角度", "jiǎo dù", "sudut pandang", "Kosakata HSK 3"),
                        WordToken("限制", "xiàn zhì", "batasan", "Kosakata HSK 3"),
                        WordToken("思维", "sī wéi", "pola pikir", "Kosakata abstrak")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_inert_1",
                    questionText = "老板为什么选择第三位部门经理做总经理？ (Mengapa pemilik hotel memilih manajer ketiga sebagai manajer umum?)",
                    options = listOf("因为他回答先有鸡 (Karena ia menjawab ayam dulu)", "因为他站在酒店服务客人的角度思考，跳出了惯性思维 (Karena ia berpikir dari sudut pandang pelayanan tamu hotel, keluar dari pola pikir kaku)", "因为他年纪最大 (Karena ia paling tua)", "因为他最先回答 (Karena ia menjawab paling cepat)"),
                    correctAnswerIndex = 1,
                    explanation = "Manajer ketiga menjawab sesuai konteks bisnis hotel: mengikuti pesanan tamu terlebih dahulu."
                )
            )
        )
    )
}
