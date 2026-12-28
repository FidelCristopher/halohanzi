package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart33: List<Story> by lazy {
    listOf(
        // Cerita HSK 3 #11: How is the weather (天气怎么样)
        Story(
            id = "story_how_is_the_weather_hsk3",
            titleHanzi = "天气怎么样",
            titlePinyin = "Tiānqì Zěnmeyàng",
            titleTranslation = "Bagaimana Cuacanya?",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Dalong dan Lingmei membandingkan cuaca musim panas dan musim dingin di Xi'an, Jepang, serta Amerika Serikat, lalu berencana melihat bunga sakura di Tiongkok saat musim semi.",
            coverEmoji = "🌸",
            coverImageRes = R.drawable.cover_story_how_is_the_weather_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_weath3_1",
                    hanzi = "大龙：今天真热啊！铃美：是啊！我看天气预报说今天最高温度是38度。大龙：你家乡的夏天也这么热吗？铃美：我家乡在日本中部，那儿的夏天比西安的夏天更热，一般都是40度左右。大龙：那太热了！我家在美国东北部，那儿比日本中部凉快，一般是28度左右。听说日本的冬天很冷，是吗？铃美：不是的，日本中部没有西安冷，大概5度，但是西安的最低气温是零下3度。",
                    pinyin = "Dà lóng: jīn tiān zhēn rè a! Líng měi: shì a! wǒ kàn tiān qì yù bào shuō jīn tiān zuì gāo wēn dù shì 38 dù. Dà lóng: nǐ jiā xiāng de xià tiān yě zhè me rè ma? Líng měi: wǒ jiā xiāng zài Rì běn zhōng bù, nàr de xià tiān bǐ Xī ān de xià tiān gèng rè, yī bān dōu shì 40 dù zuǒ yòu. Dà lóng: nà tài rè le! wǒ jiā zài Měi guó dōng běi bù, nàr bǐ Rì běn zhōng bù liáng kuai, yī bān shì 28 dù zuǒ yòu. tīng shuō Rì běn de dōng tiān hěn lěng, shì ma? Líng měi: bù shì de, Rì běn zhōng bù méi yǒu Xī ān lěng, dà gài 5 dù, dàn shì Xī ān de zuì dī qì wēn shì líng xià 3 dù.",
                    translation = "Dalong: Hari ini panas sekali! Lingmei: Iya! Aku lihat ramalan cuaca katanya suhu tertinggi hari ini 38 derajat. Dalong: Musim panas di kampung halamanmu juga sepanas ini? Lingmei: Kampung halamanku di Jepang bagian tengah, musim panas di sana lebih panas daripada Xi'an, biasanya sekitar 40 derajat. Dalong: Panas sekali! Rumahku di timur laut Amerika, lebih sejuk daripada Jepang tengah, biasanya sekitar 28 derajat. Kudengar musim dingin di Jepang sangat dingin, benar? Lingmei: Tidak, Jepang tengah tidak sedingin Xi'an, sekitar 5 derajat, sedangkan suhu terendah Xi'an minus 3 derajat.",
                    tokens = listOf(
                        WordToken("温度", "wēn dù", "suhu / temperatur", "Kosakata HSK 3"),
                        WordToken("凉快", "liáng kuai", "sejuk", "Kosakata HSK 3"),
                        WordToken("零下", "líng xià", "di bawah nol / minus", "Istilah suhu")
                    )
                ),
                Sentence(
                    id = "s_weath3_2",
                    hanzi = "大龙：我家的冬天冷极了！最低温度零下26度，风很大，雪也很大。不过我不怕冷，冬天的时候，我和朋友会去郊区滑雪，特别好玩儿。我最喜欢的还是夏天，虽然天气很热，但是可以去海边冲浪、游泳、晒太阳，也不用穿很多的衣服。铃美：我最喜欢春天。春天天气很暖和，不冷也不热。在日本，春天还可以去赏樱花，每年三月和四月，都是赏樱花的好时候。",
                    pinyin = "Dà lóng: wǒ jiā de dōng tiān lěng jí le! zuì dī wēn dù líng xià 26 dù, fēng hěn dà, xuě yě hěn dà. bù guò wǒ bù pà lěng, dōng tiān de shí hou, wǒ hé péng you huì qù jiāo qū huá xuě, tè bié hǎo wánr. wǒ zuì xǐ huan de hái shì xià tiān, suī rán tiān qì hěn rè, dàn shì kě yǐ qù hǎi biān chōng làng, yóu yǒng, shài tài yáng, yě bù yòng chuān hěn duō de yī fu. Líng měi: wǒ zuì xǐ huan chūn tiān. chūn tiān tiān qì hěn nuǎn huo, bù lěng yě bù rè. zài Rì běn, chūn tiān hái kě yǐ qù shǎng yīng huā, měi nián Sān yuè hé Sì yuè, dōu shì shǎng yīng huā de hǎo shí hou.",
                    translation = "Dalong: Musim dingin di rumahku dingin sekali! Suhu terendahnya minus 26 derajat, angin kencang, salju juga tebal. Tapi aku tidak takut dingin, saat musim dingin aku dan teman-teman pergi ke pinggiran kota bermain ski, sangat seru. Tetap saja favoritku adalah musim panas, meski panas, bisa ke pantai berselancar, berenang, berjemur, dan tidak perlu memakai banyak baju. Lingmei: Aku paling suka musim semi. Cuacanya hangat, tidak dingin dan tidak panas. Di Jepang, musim semi juga bisa melihat bunga sakura; setiap Maret dan April adalah waktu terbaik menikmati sakura.",
                    tokens = listOf(
                        WordToken("滑雪", "huá xuě", "bermain ski", "Olahraga musim dingin"),
                        WordToken("赏花", "shǎng huā", "menikmati bunga", "Aktivitas musim semi"),
                        WordToken("樱花", "yīng huā", "bunga sakura", "Nama bunga")
                    )
                ),
                Sentence(
                    id = "s_weath3_3",
                    hanzi = "大龙：听起来很有意思，那你明年春天回日本赏花吗？铃美：不用回日本，在中国也可以。中国那么大，每个地方气候也不一样。现在西北很热，可是东北和西南的城市就很凉快；冬天的时候，南方的很多城市就很暖和。我知道中国有个城市每年春天都有漂亮的樱花，到时候我们一起去赏花。大龙：好啊！",
                    pinyin = "Dà lóng: tīng qǐ lái hěn yǒu yì si, nà nǐ míng nián chūn tiān huí Rì běn shǎng huā ma? Líng měi: bù yòng huí Rì běn, zài Zhōng guó yě kě yǐ. Zhōng guó nà me dà, měi gè dì fang qì hòu yě bù yī yàng. xiàn zài Xī běi hěn rè, kě shì Dōng běi hé Xī nán de chéng shì jiù hěn liáng kuai; dōng tiān de shí hou, nán fāng de hěn duō chéng shì jiù hěn nuǎn huo. wǒ zhī dào Zhōng guó yǒu gè chéng shì měi nián chūn tiān dōu yǒu piào liang de yīng huā, dào shí hou wǒ men yī qǐ qù shǎng huā. Dà lóng: hǎo a!",
                    translation = "Dalong: Kedengarannya sangat menarik, jadi musim semi tahun depan kamu pulang ke Jepang melihat bunga? Lingmei: Tidak perlu pulang ke Jepang, di Tiongkok juga bisa. Tiongkok begitu luas, iklim tiap daerah berbeda. Sekarang barat laut sangat panas, tetapi kota-kota di timur laut dan barat daya sejuk; saat musim dingin, banyak kota di selatan hangat. Aku tahu ada kota di Tiongkok yang setiap musim semi punya bunga sakura indah, nanti kita pergi melihatnya bersama. Dalong: Oke!",
                    tokens = listOf(
                        WordToken("气候", "qì hòu", "iklim", "Kosakata HSK 3"),
                        WordToken("暖和", "nuǎn huo", "hangat", "Kosakata HSK 3"),
                        WordToken("城市", "chéng shì", "kota", "Kosakata HSK 3: 城市")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_weath3_1",
                    questionText = "大龙最喜欢哪个季节？ (Musim apa yang paling disukai Dalong?)",
                    options = listOf("春天 (Musim semi)", "夏天 (Musim panas)", "秋天 (Musim gugur)", "冬天 (Musim dingin)"),
                    correctAnswerIndex = 1,
                    explanation = "Dalong berkata: '我最喜欢的还是夏天……可以去海边冲浪、游泳、晒太阳'."
                )
            )
        ),

        // Cerita HSK 3 #12: Catch a train (赶火车)
        Story(
            id = "story_catch_a_train_hsk3",
            titleHanzi = "赶火车",
            titlePinyin = "Gǎn Huǒchē",
            titleTranslation = "Mengejar Kereta Api",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Wu Xiaomi mengajari ayahnya, Wu Dawei, cara mengambil tiket di mesin cetak otomatis dan melewati gerbang tiket otomatis cukup dengan memindai KTP di stasiun kereta.",
            coverEmoji = "🚄",
            coverImageRes = R.drawable.cover_story_catch_a_train_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_ctrain_1",
                    hanzi = "吴大伟：我们去窗口排队取票吧。吴小咪：爸爸，不用去。我们在自助取票机上取。您先把身份证放到取票机上，然后在屏幕上点击“取票”，您买的票就会在屏幕上显示出来，最后点右下角“打印车票”就可以了。吴大伟：现在真是方便啊！不但可以在手机上买票，还可以在机器上取票，连排队都不用了。那我们在几号检票口？吴小咪：车票上有，32A，九点半，在三楼，往这边走。",
                    pinyin = "Wú Dà wěi: wǒ men qù chuāng kǒu pái duì qǔ piào ba. Wú Xiǎo mī: bà ba, bù yòng qù. wǒ men zài zì zhù qǔ piào jī shàng qǔ. nín xiān bǎ shēn fèn zhèng fàng dào qǔ piào jī shàng, rán hòu zài píng mù shàng diǎn jī \"qǔ piào\", nín mǎi de piào jiù huì zài píng mù shàng xiǎn shì chū lái, zuì hòu diǎn yòu xià jiǎo \"dǎ yìn chē piào\" jiù kě yǐ le. Wú Dà wěi: xiàn zài zhēn shì fāng biàn a! bù dàn kě yǐ zài shǒu jī shàng mǎi piào, hái kě yǐ zài jī qì shàng qǔ piào, lián pái duì dōu bù yòng le. nà wǒ men zài jǐ hào jiǎn piào kǒu? Wú Xiǎo mī: chē piào shàng yǒu, 32A, jiǔ diǎn bàn, zài sān lóu, wǎng zhè biān zǒu.",
                    translation = "Wu Dawei: Ayo kita antre di loket untuk mengambil tiket. Wu Xiaomi: Ayah, tidak perlu ke loket. Kita ambil di mesin tiket mandiri saja. Ayah letakkan dulu KTP di mesin, lalu klik 'Ambil Tiket' di layar, tiket yang Ayah beli akan muncul, terakhir klik 'Cetak Tiket' di pojok kanan bawah. Wu Dawei: Sekarang praktis sekali ya! Bukan cuma bisa beli tiket di ponsel, ambil tiket pun di mesin tanpa perlu antre. Kita di gerbang tiket nomor berapa? Wu Xiaomi: Ada di tiket, 32A, jam setengah sepuluh, di lantai tiga, lewat sini.",
                    tokens = listOf(
                        WordToken("自助取票机", "zì zhù qǔ piào jī", "mesin tiket mandiri", "Fasilitas stasiun"),
                        WordToken("身份证", "shēn fèn zhèng", "KTP / kartu identitas", "Dokumen penting"),
                        WordToken("检票口", "jiǎn piào kǒu", "gerbang pemeriksaan tiket", "Kosakata stasiun")
                    )
                ),
                Sentence(
                    id = "s_ctrain_2",
                    hanzi = "吴大伟：一会儿我们把票拿给检票员就可以上车了，是吧？吴小咪：现在都是自动检票机检票了。把票放进检票机，检票完成后，票会从上面的出口出来，门打开后拿了票直接过去就可以了。您也可以直接用身份证在检票机上检票，不用取票，这样既简单又方便。吴大伟：这个好，也很环保。我们从上海回来的时候也不取车票了，刷身份证上车。",
                    pinyin = "Wú Dà wěi: yī huìr wǒ men bǎ piào ná gěi jiǎn piào yuán jiù kě yǐ shàng chē le, shì ba? Wú Xiǎo mī: xiàn zài dōu shì zì dòng jiǎn piào jī jiǎn piào le. bǎ piào fàng jìn jiǎn piào jī, jiǎn piào wán chéng hòu, piào huì cóng shàng miàn de chū kǒu chū lái, mén dǎ kāi hòu ná le piào zhí jiē guò qù jiù kě yǐ le. nín yě kě yǐ zhí jiē yòng shēn fèn zhèng zài jiǎn piào jī shàng jiǎn piào, bù yòng qǔ piào, zhè yàng jì jiǎn dān yòu fāng biàn. Wú Dà wěi: zhè gè hǎo, yě hěn huán bǎo. wǒ men cóng Shàng hǎi huí lái de shí hou yě bù qǔ chē piào le, shuā shēn fèn zhèng shàng chē.",
                    translation = "Wu Dawei: Nanti kita tinggal berikan tiket ke petugas untuk naik kereta, ya? Wu Xiaomi: Sekarang semuanya pakai mesin gerbang tiket otomatis. Masukkan tiket ke mesin, setelah selesai tiket keluar dari lubang atas, pintu terbuka lalu ambil tiket dan langsung lewat. Ayah juga bisa langsung pakai KTP di mesin gerbang tanpa mencetak tiket, sederhana dan praktis. Wu Dawei: Bagus sekali, ramah lingkungan juga. Nanti saat pulang dari Shanghai kita tidak usah cetak tiket, cukup tempel KTP untuk naik kereta.",
                    tokens = listOf(
                        WordToken("自动", "zì dòng", "otomatis", "Kosakata HSK 3"),
                        WordToken("环保", "huán bǎo", "ramah lingkungan", "Kosakata HSK 3"),
                        WordToken("刷身份证", "shuā shēn fèn zhèng", "memindai KTP", "Kebiasaan modern")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_ctrain_1",
                    questionText = "吴大伟决定从上海回来的时候怎么检票上车？ (Bagaimana cara Wu Dawei memutuskan naik kereta saat pulang dari Shanghai?)",
                    options = listOf(
                        "去窗口排队买票 (Antre di loket)",
                        "不取车票，直接刷身份证上车 (Tidak mencetak tiket, langsung memindai KTP)",
                        "请检票员帮忙打印 (Minta petugas mencetakkan)",
                        "改坐飞机回去 (Ganti naik pesawat)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Wu Dawei berkata: '我们从上海回来的时候也不取车票了，刷身份证上车'."
                )
            )
        ),

        // Cerita HSK 3 #13: Hotel check out (酒店退房)
        Story(
            id = "story_hotel_check_out_hsk3",
            titleHanzi = "酒店退房",
            titlePinyin = "Jiǔdiàn Tuìfáng",
            titleTranslation = "Check-Out Hotel",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Dalong menanyakan batas waktu check-out hotel, sempat panik karena kartu kamarnya tertinggal di kamar, membayar biaya tambahan, lalu menitipkan kopernya sebelum penerbangan sore.",
            coverEmoji = "🏨",
            coverImageRes = R.drawable.cover_story_hotel_check_out_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_hcout_1",
                    hanzi = "前台：喂，您好，酒店前台。大龙：喂，你好。请问退房时间是什么时候？前台：中午12点。最晚不能超过下午两点，如果两点以后退房，我们要加收半天房费。先生，您需要延迟退房吗？大龙：不用，我一会儿就退房。",
                    pinyin = "qián tái: wèi, nín hǎo, jiǔ diàn qián tái. Dà lóng: wéi, nǐ hǎo. qǐng wèn tuì fáng shí jiān shì shén me shí hou? qián tái: zhōng wǔ 12 diǎn. zuì wǎn bù néng chāo guò xià wǔ liǎng diǎn, rú guǒ liǎng diǎn yǐ hòu tuì fáng, wǒ men yào jiā shōu bàn tiān fáng fèi. xiān sheng, nín xū yào yán chí tuì fáng ma? Dà lóng: bù yòng, wǒ yī huìr jiù tuì fáng.",
                    translation = "Resepsionis: Halo, resepsionis hotel. Dalong: Halo, permisi, jam berapa waktu check-out? Resepsionis: Jam 12 siang. Paling lambat tidak boleh lewat jam 2 sore; jika check-out setelah jam 2, kami kenakan biaya tambahan setengah hari. Pak, apakah Bapak perlu menunda check-out? Dalong: Tidak perlu, sebentar lagi saya check-out.",
                    tokens = listOf(
                        WordToken("前台", "qián tái", "resepsionis", "Kosakata hotel"),
                        WordToken("退房", "tuì fáng", "check-out kamar", "Kosakata hotel"),
                        WordToken("延迟", "yán chí", "menunda / memperpanjang", "Kosakata perjalanan")
                    )
                ),
                Sentence(
                    id = "s_hcout_2",
                    hanzi = "大龙：你好！我要退房，房间号是1513。等等，我的房卡找不到了！前台：您是不是把房卡忘在房间里了？您稍等……先生，您的房卡我们在房间里找到了。您需要额外支付送餐费和洗衣费，一共500元。大龙：信用卡可以吗？前台：可以，请输入密码。",
                    pinyin = "Dà lóng: nǐ hǎo! wǒ yào tuì fáng, fáng jiān hào shì 1513. děng deng, wǒ de fáng kǎ zhǎo bù dào le! qián tái: nín shì bù shì bǎ fáng kǎ wàng zài fáng jiān lǐ le? nín shāo děng... xiān sheng, nín de fáng kǎ wǒ men zài fáng jiān lǐ zhǎo dào le. nín xū yào é wài zhī fù sòng cān fèi hé xǐ yī fèi, yī gòng 500 yuán. Dà lóng: xìn yòng kǎ kě yǐ ma? qián tái: kě yǐ, qǐng shū rù mì mǎ.",
                    translation = "Dalong: Halo! Saya mau check-out, nomor kamar 1513. Tunggu, kartu kamar saya tidak ketemu! Resepsionis: Apakah Bapak lupa meninggalkannya di kamar? Mohon tunggu sebentar... Pak, kartu kamar Bapak sudah kami temukan di kamar. Bapak perlu membayar biaya tambahan layanan antar makanan dan laundry, total 500 yuan. Dalong: Bisa pakai kartu kredit? Resepsionis: Bisa, silakan masukkan PIN.",
                    tokens = listOf(
                        WordToken("房卡", "fáng kǎ", "kartu kamar", "Kosakata hotel"),
                        WordToken("信用卡", "xìn yòng kǎ", "kartu kredit", "Kosakata HSK 3"),
                        WordToken("密码", "mì mǎ", "kata sandi / PIN", "Kosakata sehari-hari")
                    )
                ),
                Sentence(
                    id = "s_hcout_3",
                    hanzi = "大龙：好了。我的航班是今天下午的，但是我现在得去别的地方，我想把行李箱寄存在这里，可以吗？前台：可以的，请您填写一下寄存单。您到时候拿寄存单来取行李就可以了。大龙：谢谢！前台：不客气。",
                    pinyin = "Dà lóng: hǎo le. wǒ de háng bān shì jīn tiān xià wǔ de, dàn shì wǒ xiàn zài děi qù bié de dì fang, wǒ xiǎng bǎ xíng li xiāng jì cún zài zhè lǐ, kě yǐ ma? qián tái: kě yǐ de, qǐng nín tián xiě yī xià jì cún dān. nín dào shí hou ná jì cún dān lái qǔ xíng li jiù kě yǐ le. Dà lóng: xiè xie! qián tái: bù kè qi.",
                    translation = "Dalong: Selesai. Penerbangan saya sore ini, tapi sekarang saya harus pergi ke tempat lain; bolehkah saya menitipkan koper di sini? Resepsionis: Boleh, silakan isi formulir penitipan. Nanti Bapak tinggal membawa slip penitipan untuk mengambil koper. Dalong: Terima kasih! Resepsionis: Sama-sama.",
                    tokens = listOf(
                        WordToken("航班", "háng bān", "penerbangan", "Kosakata perjalanan"),
                        WordToken("行李箱", "xíng li xiāng", "koper", "Kosakata HSK 3"),
                        WordToken("寄存", "jì cún", "menitipkan", "Layanan hotel")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_hcout_1",
                    questionText = "大龙退房时为什么还需要额外支付500元？ (Mengapa Dalong harus membayar biaya tambahan 500 yuan saat check-out?)",
                    options = listOf(
                        "因为延迟退房 (Karena telat check-out)",
                        "因为房卡丢了 (Karena kartu kamar hilang)",
                        "因为有送餐费和洗衣费 (Karena ada biaya layanan makan dan laundry)",
                        "因为寄存行李要收费 (Karena penitipan koper berbayar)"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "Resepsionis menjelaskan: '您需要额外支付送餐费和洗衣费，一共500元'."
                )
            )
        ),

        // Cerita HSK 3 #14: Book train tickets (订火车票)
        Story(
            id = "story_book_train_tickets_hsk3",
            titleHanzi = "订火车票",
            titlePinyin = "Dìng Huǒchēpiào",
            titleTranslation = "Memesan Tiket Kereta Api",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Keluarga Wu merencanakan liburan musim panas ke Shanghai dan membandingkan harga serta durasi pesawat, kereta biasa, dan kereta cepat (Gaotie) sebelum memesan tiket kelas dua.",
            coverEmoji = "🎫",
            coverImageRes = R.drawable.cover_story_book_train_tickets_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_btrain_1",
                    hanzi = "吴小咪：爸爸，我和小宇下周考完试就放暑假了。吴小宇：我们想去上海玩儿，再说我们家都还没去过上海呢！吴大伟：好吧，那我们就下周去吧。你们看机票了吗？吴小咪：我看了下周五的航班，票价是930元一个人，有点儿贵。坐普通火车要18个小时，硬卧523块，软卧814块。",
                    pinyin = "Wú Xiǎo mī: bà ba, wǒ hé Xiǎo yǔ xià zhōu kǎo wán shì jiù fàng shǔ jià le. Wú Xiǎo yǔ: wǒ men xiǎng qù Shàng hǎi wánr, zài shuō wǒ men jiā dōu hái méi qù guo Shàng hǎi ne! Wú Dà wěi: hǎo ba, nà wǒ men jiù xià zhōu qù ba. nǐ men kàn jī piào le ma? Wú Xiǎo mī: wǒ kàn le xià Zhōu wǔ de háng bān, piào jià shì 930 yuán yī gè rén, yǒu diǎnr guì. zuò pǔ tōng huǒ chē yào 18 gè xiǎo shí, yìng wò 523 kuài, ruǎn wò 814 kuài.",
                    translation = "Wu Xiaomi: Ayah, aku dan Xiaoyu selesai ujian minggu depan lalu libur musim panas. Wu Xiaoyu: Kami ingin berlibur ke Shanghai, lagipula keluarga kita belum pernah ke Shanghai! Wu Dawei: Baiklah, kita pergi minggu depan. Sudah cek tiket pesawat? Wu Xiaomi: Sudah cek penerbangan Jumat depan, harganya 930 yuan per orang, agak mahal. Naik kereta biasa butuh 18 jam, ranjang keras 523 yuan, ranjang empuk 814 yuan.",
                    tokens = listOf(
                        WordToken("暑假", "shǔ jià", "liburan musim panas", "Kosakata sekolah"),
                        WordToken("硬卧", "yìng wò", "kereta ranjang keras", "Kelas kereta Tiongkok"),
                        WordToken("软卧", "ruǎn wò", "kereta ranjang empuk", "Kelas kereta Tiongkok")
                    )
                ),
                Sentence(
                    id = "s_btrain_2",
                    hanzi = "吴小宇：我们再看看高铁票吧，高铁比普通火车快，只要8个小时，早上9点半出发，下午5点半就能到。二等座612块，一等座825块，商务座1020块。马芳：商务座和一等座比二等座贵多了，买二等座就可以了。我们带点儿东西在高铁上吃，下午到了上海再去饭馆吃。",
                    pinyin = "Wú Xiǎo yǔ: wǒ men zài kàn kan gāo tiě piào ba, gāo tiě bǐ pǔ tōng huǒ chē kuài, zhǐ yào 8 gè xiǎo shí, zǎo shang 9 diǎn bàn chū fā, xià wǔ 5 diǎn bàn jiù néng dào. èr děng zuò 612 kuài, yī děng zuò 825 kuài, shāng wù zuò 1020 kuài. Mǎ Fāng: shāng wù zuò hé yī děng zuò bǐ èr děng zuò guì duō le, mǎi èr děng zuò jiù kě yǐ le. wǒ men dài diǎnr dōng xi zài gāo tiě shàng chī, xià wǔ dào le Shàng hǎi zài qù fàn guǎn chī.",
                    translation = "Wu Xiaoyu: Ayo kita cek tiket kereta cepat (Gaotie), lebih cepat dari kereta biasa, hanya 8 jam, berangkat jam 9.30 pagi sampai jam 5.30 sore. Kelas dua 612 yuan, kelas satu 825 yuan, kelas bisnis 1.020 yuan. Ma Fang: Kelas bisnis dan kelas satu jauh lebih mahal, beli kelas dua saja sudah cukup. Kita bawa camilan untuk dimakan di kereta, sore tiba di Shanghai baru makan di restoran.",
                    tokens = listOf(
                        WordToken("高铁", "gāo tiě", "kereta cepat", "Transportasi Tiongkok"),
                        WordToken("二等座", "èr děng zuò", "kursi kelas dua", "Kelas kereta cepat"),
                        WordToken("出发", "chū fā", "berangkat", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_btrain_3",
                    hanzi = "吴大伟：我们下周五去，在上海玩八天够了吧？可以买下下个周六的票回来。吴小宇：好，你们把身份证号告诉我，我马上订票。哥哥要上班去不了，那就买我们四个人的票。我在“去哪儿”上买，我刚好有“去哪儿”的50元优惠券。",
                    pinyin = "Wú Dà wěi: wǒ men xià Zhōu wǔ qù, zài Shàng hǎi wán bā tiān gòu le ba? kě yǐ mǎi xià xià gè Zhōu liù de piào huí lái. Wú Xiǎo yǔ: hǎo, nǐ men bǎ shēn fèn zhèng hào gào su wǒ, wǒ mǎ shàng dìng piào. gē ge yào shàng bān qù bù liǎo, nà jiù mǎi wǒ men sì gè rén de piào. wǒ zài \"Qù nǎr\" shàng mǎi, wǒ gāng hǎo yǒu \"Qù nǎr\" de 50 yuán yōu huì quàn.",
                    translation = "Wu Dawei: Kita berangkat Jumat depan, main delapan hari di Shanghai cukup kan? Bisa beli tiket pulang untuk hari Sabtu dua minggu lagi. Wu Xiaoyu: Oke, kasih tahu nomor KTP kalian, aku langsung pesan tiket. Kakak harus kerja jadi tidak bisa ikut, berarti pesan untuk kita berempat. Aku beli di aplikasi Qunar, kebetulan aku punya kupon diskon 50 yuan.",
                    tokens = listOf(
                        WordToken("回程", "huí chéng", "perjalanan pulang", "Kosakata perjalanan"),
                        WordToken("订票", "dìng piào", "memesan tiket", "Kosakata HSK 3"),
                        WordToken("优惠券", "yōu huì quàn", "kupon diskon", "Kosakata belanja")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_btrain_1",
                    questionText = "吴小宇一家最后决定买哪种票去上海？ (Tiket jenis apa yang akhirnya diputuskan dibeli oleh keluarga Wu?)",
                    options = listOf("机票 (Tiket pesawat)", "普通火车硬卧 (Kereta biasa ranjang keras)", "高铁二等座 (Kereta cepat kelas dua)", "高铁商务座 (Kereta cepat kelas bisnis)"),
                    correctAnswerIndex = 2,
                    explanation = "Ma Fang menyarankan membeli tiket kereta cepat kelas dua (612 yuan) yang lebih cepat dari kereta biasa dan lebih hemat."
                )
            )
        ),

        // Cerita HSK 3 #15: Online shopping returns (网购退货)
        Story(
            id = "story_online_shopping_returns_hsk3",
            titleHanzi = "网购退货",
            titlePinyin = "Wǎnggòu Tuìhuò",
            titleTranslation = "Pengembalian Barang Belanja Online",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Dalong menghubungi layanan pelanggan toko online karena baju yang dibelinya terlalu besar dan sepatunya terlalu kecil, lalu belajar proses retur gratis berkat asuransi ongkir.",
            coverEmoji = "📦",
            coverImageRes = R.drawable.cover_story_online_shopping_returns_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_ret3_1",
                    hanzi = "大龙：你好，我在你们店买的东西有问题，衣服太大，鞋子太小。售后：我们是七天无理由退换货的。您想退货还是换货呢？您买了运费险吗？大龙：我买了。售后：您已经买了运费险，那就不需要付运费。您先选择退货，再把要退的东西寄回来给我们，邮费选择“到付”就行了。",
                    pinyin = "Dà lóng: nǐ hǎo, wǒ zài nǐ men diàn mǎi de dōng xi yǒu wèn tí, yī fu tài dà, xié zi tài xiǎo. shòu hòu: wǒ men shì qī tiān wú lǐ yóu tuì huàn huò de. nín xiǎng tuì huò hái shì huàn huò ne? nín mǎi le yùn fèi xiǎn ma? Dà lóng: wǒ mǎi le. shòu hòu: nín yǐ jīng mǎi le yùn fèi xiǎn, nà jiù bù xū yào fù yùn fèi. nín xiān xuǎn zé tuì huò, zài bǎ yào tuì de dōng xi jì huí lái gěi wǒ men, yóu fèi xuǎn zé \"dào fù\" jiù xíng le.",
                    translation = "Dalong: Halo, barang yang saya beli di toko Anda bermasalah, bajunya terlalu besar dan sepatunya terlalu kecil. Layanan purnajual: Toko kami melayani retur atau tukar barang tanpa alasan dalam 7 hari. Bapak ingin retur atau tukar barang? Apakah Bapak membeli asuransi ongkos kirim? Dalong: Saya beli. Layanan purnajual: Kalau sudah beli asuransi ongkir, tidak perlu bayar ongkir. Pilih retur dulu, kirim balik barangnya ke kami, dan pilih ongkir bayar di tujuan.",
                    tokens = listOf(
                        WordToken("退货", "tuì huò", "mengembalikan barang / retur", "Istilah e-commerce"),
                        WordToken("运费险", "yùn fèi xiǎn", "asuransi ongkos kirim", "Istilah e-commerce"),
                        WordToken("选择", "xuǎn zé", "memilih", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_ret3_2",
                    hanzi = "大龙：我可以先退了再买吗？售后：可以。那您选择退货吧！七天之内把东西寄回来，如果不影响二次销售的话，我们就给您退款。大龙：我先选择退货，再把东西寄回去，然后重新下单，就行了？我不需要付运费？售后：是的。大龙：好的，谢谢。",
                    pinyin = "Dà lóng: wǒ kě yǐ xiān tuì le zài mǎi ma? shòu hòu: kě yǐ. nà nín xuǎn zé tuì huò ba! qī tiān zhī nèi bǎ dōng xi jì huí lái, rú guǒ bù yǐng xiǎng èr cì xiāo shòu de huà, wǒ men jiù gěi nín tuì kuǎn. Dà lóng: wǒ xiān xuǎn zé tuì huò, zài bǎ dōng xi jì huí qù, rán hòu chóng xīn xià dān, jiù xíng le? wǒ bù xū yào fù yùn fèi? shòu hòu: shì de. Dà lóng: hǎo de, xiè xie.",
                    translation = "Dalong: Boleh saya retur dulu baru beli lagi? Layanan purnajual: Boleh. Pilih retur saja! Kirim barang kembali dalam 7 hari; selama tidak mengganggu penjualan kembali, kami akan mengembalikan dana Anda. Dalong: Jadi saya pilih retur, kirim barang balik, lalu pesan ulang? Dan saya tidak perlu bayar ongkir? Layanan purnajual: Benar. Dalong: Baik, terima kasih.",
                    tokens = listOf(
                        WordToken("退款", "tuì kuǎn", "pengembalian dana / refund", "Istilah e-commerce"),
                        WordToken("重新", "chóng xīn", "mengulang kembali", "Kosakata HSK 3"),
                        WordToken("下单", "xià dān", "membuat pesanan", "Istilah e-commerce")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_ret3_1",
                    questionText = "大龙为什么退货不需要付运费？ (Mengapa Dalong tidak perlu membayar ongkos kirim saat retur?)",
                    options = listOf(
                        "因为他是VIP会员 (Karena ia anggota VIP)",
                        "因为他买了运费险 (Karena ia membeli asuransi ongkos kirim)",
                        "因为卖家离他家很近 (Karena toko dekat rumahnya)",
                        "因为鞋子很便宜 (Karena sepatunya murah)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Layanan purnajual menjelaskan: '您已经买了运费险，那就不需要付运费'."
                )
            )
        ),

        // Cerita HSK 3 #16: Online shopping is cheap and convenient (网购又便宜又方便)
        Story(
            id = "story_online_shopping_convenient_hsk3",
            titleHanzi = "网购又便宜又方便",
            titlePinyin = "Wǎnggòu Yòu Piányi Yòu Fāngbiàn",
            titleTranslation = "Belanja Online Murah dan Praktis",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Wu Xiaomi mengajari Dalong cara menghubungkan kartu bank ke Alipay, berbelanja di Taobao, mengecek reputasi toko dan ulasan pembeli, serta memilih barang yang siap kirim.",
            coverEmoji = "🛒",
            coverImageRes = R.drawable.cover_story_online_shopping_convenient_hsk3,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_onsh_1",
                    hanzi = "大龙：小咪，我刚才拿到了银行卡，你能教我网购吗？吴小咪：当然可以。你先在手机上下载“支付宝”，注册一个新账号，然后绑定你的银行卡。现在你可以下载“淘宝”，然后登录。先搜索想买的东西，再点进去看看具体的内容和评价，最后点“购买”或“加入购物车”付钱，不要忘了填写你的地址。",
                    pinyin = "Dà lóng: Xiǎo mī, wǒ gāng cái ná dào le yín háng kǎ, nǐ néng jiāo wǒ wǎng gòu ma? Wú Xiǎo mī: dāng rán kě yǐ. nǐ xiān zài shǒu jī shàng xià zài \"Zhī fù bǎo\", zhù cè yī gè xīn zhàng hào, rán hòu bǎng dìng nǐ de yín háng kǎ. xiàn zài nǐ kě yǐ xià zài \"Táo bǎo\", rán hòu dēng lù. xiān sōu suǒ xiǎng mǎi de dōng xi, zài diǎn jìn qù kàn kan jù tǐ de nèi róng hé píng jià, zuì hòu diǎn \"gòu mǎi\" huò \"jiā rù gòu wù chē\" fù qián, bù yào wàng le tián xiě nǐ de dì zhǐ.",
                    translation = "Dalong: Xiaomi, aku baru saja dapat kartu bank, bisakah kamu mengajariku belanja online? Wu Xiaomi: Tentu saja. Pertama unduh 'Alipay' di ponsel, daftar akun baru, lalu tautkan kartu bankmu. Sekarang unduh 'Taobao' lalu masuk. Cari barang yang ingin dibeli, klik untuk melihat detail dan ulasan, lalu klik 'Beli' atau 'Tambah ke Keranjang' untuk membayar, jangan lupa isi alamatmu.",
                    tokens = listOf(
                        WordToken("网购", "wǎng gòu", "belanja online", "Kosakata modern"),
                        WordToken("支付宝", "Zhī fù bǎo", "Alipay", "Aplikasi pembayaran Tiongkok"),
                        WordToken("评价", "píng jià", "ulasan / penilaian", "Kosakata belanja")
                    )
                ),
                Sentence(
                    id = "s_onsh_2",
                    hanzi = "大龙：我先搜“电动拖把”，按照信用排序，评价看起来都还不错。我就买这个？吴小咪：哎呀，大龙，你看这是“预售”，发货时间要半个月以后呢！你换另外一个，看这家有现货，36小时内发货，而且发货地离我们很近。大龙：快递几天可以到呢？吴小咪：一般来说三天左右，现在快递比较快，经常一两天就到了。大龙：网购真是又便宜又方便啊！",
                    pinyin = "Dà lóng: wǒ xiān sōu \"diàn dòng tuō bǎ\", àn zhào xìn yòng pái xù, píng jià kàn qǐ lái dōu hái bù cuò. wǒ jiù mǎi zhè gè? Wú Xiǎo mī: āi yā, Dà lóng, nǐ kàn zhè shì \"yù shòu\", fā huò shí jiān yào bàn gè yuè yǐ hòu ne! nǐ huàn lìng wài yī gè, kàn zhè jiā yǒu xiàn huò, 36 xiǎo shí nèi fā huò, ér qiě fā huò dì lí wǒ men hěn jìn. Dà lóng: kuài dì jǐ tiān kě yǐ dào ne? Wú Xiǎo mī: yī bān lái shuō sān tiān zuǒ yòu, xiàn zài kuài dì bǐ jiào kuài, jīng cháng yī liǎng tiān jiù dào le. Dà lóng: wǎng gòu zhēn shì yòu pián yi yòu fāng biàn a!",
                    translation = "Dalong: Aku cari 'pel elektrik' dulu, urutkan berdasarkan reputasi, ulasannya bagus semua. Aku beli yang ini saja? Wu Xiaomi: Aduh Dalong, lihat ini statusnya 'pre-order', pengirimannya setengah bulan lagi! Ganti yang lain saja, lihat toko ini ada stok siap kirim dalam 36 jam, lokasinya juga dekat dari kita. Dalong: Ekspedisi sampai berapa hari? Wu Xiaomi: Biasanya sekitar tiga hari, sekarang kurir cepat, sering satu-dua hari sudah sampai. Dalong: Belanja online sungguh murah dan praktis!",
                    tokens = listOf(
                        WordToken("预售", "yù shòu", "pre-order", "Istilah e-commerce"),
                        WordToken("现货", "xiàn huò", "stok siap kirim", "Istilah e-commerce"),
                        WordToken("快递", "kuài dì", "kurir / pengiriman ekspres", "Kosakata sehari-hari")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_onsh_1",
                    questionText = "吴小咪为什么劝大龙换另外一家店买电动拖把？ (Mengapa Wu Xiaomi menyarankan Dalong mengganti toko saat membeli pel elektrik?)",
                    options = listOf(
                        "因为第一家店价格太贵 (Karena toko pertama terlalu mahal)",
                        "因为第一家店是预售，要半个月后才发货 (Karena toko pertama pre-order dan baru dikirim setengah bulan lagi)",
                        "因为第一家店没有评价 (Karena toko pertama tidak ada ulasan)",
                        "因为第一家店不能用支付宝 (Karena toko pertama tidak menerima Alipay)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Wu Xiaomi melihat barang pertama berstatus '预售' (pre-order) yang baru dikirim setengah bulan kemudian."
                )
            )
        ),

        // Cerita HSK 3 #17: Buying clothes (2) (买衣服 2)
        Story(
            id = "story_buying_clothes_2_hsk3",
            titleHanzi = "买衣服 (2)",
            titlePinyin = "Mǎi Yīfu (Èr)",
            titleTranslation = "Membeli Baju (2)",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Wu Xiaomi dan Lingmei mencoba baju di toko pakaian; Lingmei akhirnya memilih mantel merah yang cocok untuk musim gugur, lalu mereka membuat kartu anggota untuk mendapat diskon 20%.",
            coverEmoji = "🧥",
            coverImageRes = R.drawable.cover_story_buying_clothes_2_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_bclo2_1",
                    hanzi = "铃美：小咪，你试好了吗？吴小咪：我觉得还不错，我打算买，还试了一条黄色的连衣裙。铃美：我想试试那件黑色的毛衣，你觉得怎么样？吴小咪：虽然款式还不错，但是秋天穿黑色的有点闷。你试试那件红色的风衣，怎么样？我觉得红色的比黑色的好看得多，不仅适合你的肤色，而且秋天穿红色会让你看起来更精神。铃美：那我买这件红色风衣吧！",
                    pinyin = "Líng měi: Xiǎo mī, nǐ shì hǎo le ma? Wú Xiǎo mī: wǒ jué de hái bù cuò, wǒ dǎ suàn mǎi, hái shì le yī tiáo huáng sè de lián yī qún. Líng měi: wǒ xiǎng shì shi nà jiàn hēi sè de máo yī, nǐ jué de zěn me yàng? Wú Xiǎo mī: suī rán kuǎn shì hái bù cuò, dàn shì qiū tiān chuān hēi sè de yǒu diǎn mēn. nǐ shì shi nà jiàn hóng sè de fēng yī, zěn me yàng? wǒ jué de hóng sè de bǐ hēi sè de hǎo kàn de duō, bù jǐn shì hé nǐ de fū sè, ér qiě qiū tiān chuān hóng sè huì ràng nǐ kàn qǐ lái gèng jīng shen. Líng měi: nà wǒ mǎi zhè jiàn hóng sè fēng yī ba!",
                    translation = "Lingmei: Xiaomi, sudah selesai mencoba? Wu Xiaomi: Menurutku lumayan bagus, aku mau beli, tadi juga coba gaun kuning. Lingmei: Aku mau coba sweter hitam itu, menurutmu bagaimana? Wu Xiaomi: Meski modelnya lumayan, memakai warna hitam di musim gugur terasa agak suram. Coba mantel panjang merah itu deh! Menurutku merah jauh lebih bagus dari hitam, bukan cuma cocok dengan warna kulitmu tapi juga membuatmu terlihat lebih segar. Lingmei: Kalau begitu aku beli mantel merah ini saja!",
                    tokens = listOf(
                        WordToken("风衣", "fēng yī", "mantel penahan angin / trench coat", "Jenis pakaian"),
                        WordToken("款式", "kuǎn shì", "model / gaya", "Kosakata belanja"),
                        WordToken("精神", "jīng shen", "segar / bersemangat", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_bclo2_2",
                    hanzi = "服务员：两位女士，您有会员卡吗？有会员卡今天打八折。两位的消费金额已经够办会员卡了，可以为您办理一下。您在这里填写一下姓名和电话就行了，今天办会员卡不仅可以打折，还可以享受双倍积分，生日的时候积分可以换礼物。吴小咪和铃美：太好了！",
                    pinyin = "fú wù yuán: liǎng wèi nǚ shì, nín yǒu huì yuán kǎ ma? yǒu huì yuán kǎ jīn tiān dǎ bā zhé. liǎng wèi de xiāo fèi jīn é yǐ jīng gòu bàn huì yuán kǎ le, kě yǐ wèi nín bàn lǐ yī xià. nín zài zhè lǐ tián xiě yī xià xìng míng hé diàn huà jiù xíng le, jīn tiān bàn huì yuán kǎ bù jǐn kě yǐ dǎ zhé, hái kě yǐ xiǎng shòu shuāng bèi jī fēn, shēng rì de shí hou jī fēn kě yǐ huàn lǐ wù. Wú Xiǎo mī hé Líng měi: tài hǎo le!",
                    translation = "Pelayan: Ibu-ibu, apakah punya kartu anggota? Dengan kartu anggota hari ini diskon 20% (bayar 80%). Total belanja kalian sudah cukup untuk membuat kartu anggota, saya bisa bantu buatkan. Cukup isi nama dan nomor telepon di sini; bikin hari ini bukan cuma dapat diskon tapi juga poin ganda yang bisa ditukar hadiah saat ulang tahun. Wu Xiaomi & Lingmei: Wah, bagus sekali!",
                    tokens = listOf(
                        WordToken("会员卡", "huì yuán kǎ", "kartu anggota", "Kosakata belanja"),
                        WordToken("打八折", "dǎ bā zhé", "diskon 20% (bayar 80%)", "Sistem diskon Tiongkok"),
                        WordToken("积分", "jī fēn", "poin belanja", "Kosakata belanja")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_bclo2_1",
                    questionText = "铃美最后决定买哪件衣服？ (Baju mana yang akhirnya dibeli Lingmei?)",
                    options = listOf("黑色的毛衣 (Sweter hitam)", "黄色的连衣裙 (Gaun kuning)", "红色的风衣 (Mantel panjang merah)", "蓝色的外套 (Jaket biru)"),
                    correctAnswerIndex = 2,
                    explanation = "Lingmei berkata: '那我买这件红色风衣吧！'."
                )
            )
        ),

        // Cerita HSK 3 #18: Buy clothes (1) (买衣服 1)
        Story(
            id = "story_buying_clothes_1_hsk3",
            titleHanzi = "买衣服 (1)",
            titlePinyin = "Mǎi Yīfu (Yī)",
            titleTranslation = "Membeli Baju (1)",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Wu Xiaomi mencoba rok di toko pakaian dan menanyakan ukuran lebih kecil, sementara pelayan menawarkan jaket padanan dengan diskon 5%, dan Lingmei menanyakan arah toilet.",
            coverEmoji = "👗",
            coverImageRes = R.drawable.cover_story_buying_clothes_1_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_bclo1_1",
                    hanzi = "吴小咪：铃美，你觉得这条红色的裙子怎么样？铃美：颜色还不错，就是有点大。吴小咪：麻烦给我换小一号的。售货员：不好意思女士，这是上周新到的，红色的只有这一件了。绿色的有小码，您要试一下吗？吴小咪：我不喜欢绿色。算了，我试试那条蓝色的吧。",
                    pinyin = "Wú Xiǎo mī: Líng měi, nǐ jué de zhè tiáo hóng sè de qún zi zěn me yàng? Líng měi: yán sè hái bù cuò, jiù shì yǒu diǎn dà. Wú Xiǎo mī: má fan gěi wǒ huàn xiǎo yī hào de. shòu huò yuán: bù hǎo yì si nǚ shì, zhè shì shàng zhōu xīn dào de, hóng sè de zhǐ yǒu zhè yī jiàn le. lǜ sè de yǒu xiǎo mǎ, nín yào shì yī xià ma? Wú Xiǎo mī: wǒ bù xǐ huan lǜ sè. suàn le, wǒ shì shi nà tiáo lán sè de ba.",
                    translation = "Wu Xiaomi: Lingmei, menurutmu rok merah ini bagaimana? Lingmei: Warnanya lumayan, cuma agak kebesaran. Wu Xiaomi: Tolong tukarkan ukuran satu tingkat lebih kecil. Pramuniaga: Maaf Bu, ini barang baru datang minggu lalu, yang merah tinggal satu ini. Yang hijau ada ukuran kecil, mau coba? Wu Xiaomi: Aku tidak suka hijau. Sudahlah, aku coba yang biru saja.",
                    tokens = listOf(
                        WordToken("裙子", "qún zi", "rok / gaun", "Kosakata HSK 3: 裙子"),
                        WordToken("小码", "xiǎo mǎ", "ukuran kecil (S)", "Ukuran pakaian"),
                        WordToken("算了", "suàn le", "sudahlah / lupakan saja", "Ungkapan percakapan")
                    )
                ),
                Sentence(
                    id = "s_bclo1_2",
                    hanzi = "铃美：这条很适合你。吴小咪：会不会有点薄？秋天穿冷不冷？服务员：我们还有一款外套，跟这条裙子搭配，保暖又时尚，两件一起买还可以打九五折。铃美：小咪，你先试试，我奶茶喝多了，想上厕所。你们这里有卫生间吗？服务员：女士，店里没有卫生间。您出门往左，然后一直走到头，有一个卫生间。铃美：谢谢，我马上回来。",
                    pinyin = "Líng měi: zhè tiáo hěn shì hé nǐ. Wú Xiǎo mī: huì bù huì yǒu diǎn báo? qiū tiān chuān lěng bù lěng? fú wù yuán: wǒ men hái yǒu yī kuǎn wài tào, gēn zhè tiáo qún zi dā pèi, bǎo nuǎn yòu shí shàng, liǎng jiàn yī qǐ mǎi hái kě yǐ dǎ jiǔ wǔ zhé. Líng měi: Xiǎo mī, nǐ xiān shì shi, wǒ nǎi chá hē duō le, xiǎng shàng cè suǒ. nǐ men zhè lǐ yǒu wèi shēng jiān ma? fú wù yuán: nǚ shì, diàn lǐ méi yǒu wèi shēng jiān. nín chū mén wǎng zuǒ, rán hòu yī zhí zǒu dào tóu, yǒu yī gè wèi shēng jiān. Líng měi: xiè xie, wǒ mǎ shàng huí lái.",
                    translation = "Lingmei: Yang ini sangat cocok untukmu. Wu Xiaomi: Apa tidak agak tipis? Dipakai musim gugur dingin tidak? Pelayan: Kami juga ada satu model jaket yang cocok dipadukan dengan rok ini, hangat sekaligus modis; beli dua sekaligus dapat diskon 5% (bayar 95%). Lingmei: Xiaomi, kamu coba dulu ya, aku kebanyakan minum teh susu jadi mau ke toilet. Di sini ada kamar kecil? Pelayan: Di dalam toko tidak ada, Bu. Keluar pintu belok kiri, jalan lurus sampai ujung, ada kamar kecil. Lingmei: Terima kasih, aku segera kembali.",
                    tokens = listOf(
                        WordToken("搭配", "dā pèi", "memadukan / cocok dipasangkan", "Kosakata mode"),
                        WordToken("打九五折", "dǎ jiǔ wǔ zhé", "diskon 5% (bayar 95%)", "Sistem diskon Tiongkok"),
                        WordToken("卫生间", "wèi shēng jiān", "kamar kecil / toilet", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_bclo1_1",
                    questionText = "卫生间在哪里？ (Di mana letak kamar kecil?)",
                    options = listOf(
                        "在试衣间旁边 (Di sebelah ruang pas)",
                        "出门往左，一直走到头 (Keluar pintu belok kiri, jalan lurus sampai ujung)",
                        "出门往右，在二楼 (Keluar pintu belok kanan, di lantai dua)",
                        "就在店里 (Di dalam toko)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Pelayan menjelaskan: '您出门往左，然后一直走到头，有一个卫生间'."
                )
            )
        ),

        // Cerita HSK 3 #19: Parking (停车)
        Story(
            id = "story_parking_hsk3",
            titleHanzi = "停车",
            titlePinyin = "Tíngchē",
            titleTranslation = "Parkir Mobil",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Wu Xiaomi dan Lingmei mencari tempat parkir di area bawah tanah, bertanya arah pada satpam, lalu menggunakan sistem parkir otomatis dengan memindai kode QR.",
            coverEmoji = "🅿️",
            coverImageRes = R.drawable.cover_story_parking_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_park3_1",
                    hanzi = "吴小咪：师傅您好，地面停车场还有空位吗？保安：现在没空位了，你们去地下停车场吧！铃美：请问地下停车场怎么走？保安：你从这条路一直往前，然后往左开，就能看到入口。吴小咪：好的，谢谢您！",
                    pinyin = "Wú Xiǎo mī: shī fu nín hǎo, dì miàn tíng chē chǎng hái yǒu kòng wèi ma? bǎo ān: xiàn zài méi kòng wèi le, nǐ men qù dì xià tíng chē chǎng ba! Líng měi: qǐng wèn dì xià tíng chē chǎng zěn me zǒu? bǎo ān: nǐ cóng zhè tiáo lù yī zhí wǎng qián, rán hòu wǎng zuǒ kāi, jiù néng kàn dào rù kǒu. Wú Xiǎo mī: hǎo de, xiè xie nín!",
                    translation = "Wu Xiaomi: Permisi Pak, apakah parkiran permukaan masih ada tempat kosong? Satpam: Sekarang sudah penuh, kalian ke parkiran bawah tanah saja! Lingmei: Permisi, bagaimana jalan ke parkiran bawah tanah? Satpam: Lurus terus lewat jalan ini, lalu belok kiri, nanti terlihat pintu masuknya. Wu Xiaomi: Baik, terima kasih!",
                    tokens = listOf(
                        WordToken("停车场", "tíng chē chǎng", "tempat parkir", "Kosakata transportasi"),
                        WordToken("空位", "kòng wèi", "tempat kosong", "Kosakata sehari-hari"),
                        WordToken("入口", "rù kǒu", "pintu masuk", "Kosakata arah")
                    )
                ),
                Sentence(
                    id = "s_park3_2",
                    hanzi = "机器：您好！请扫码，本停车场每小时2.5元。吴小咪：比地面的贵一点儿。铃美：怎么没人？到时候我们怎么付钱？吴小咪：走的时候在出口扫码就行了。好了，我们坐电梯上去吧。",
                    pinyin = "jī qì: nín hǎo! qǐng sǎo mǎ, běn tíng chē chǎng měi xiǎo shí 2.5 yuán. Wú Xiǎo mī: bǐ dì miàn de guì yī diǎnr. Líng měi: zěn me méi rén? dào shí hou wǒ men zěn me fù qián? Wú Xiǎo mī: zǒu de shí hou zài chū kǒu sǎo mǎ jiù xíng le. hǎo le, wǒ men zuò diàn tī shàng qù ba.",
                    translation = "Mesin: Halo! Silakan pindai kode, tarif parkiran ini 2,5 yuan per jam. Wu Xiaomi: Sedikit lebih mahal daripada parkiran permukaan. Lingmei: Kok tidak ada petugas? Nanti kita bayarnya bagaimana? Wu Xiaomi: Saat keluar nanti tinggal pindai kode QR di pintu keluar saja. Oke, ayo kita naik lift ke atas.",
                    tokens = listOf(
                        WordToken("扫码", "sǎo mǎ", "memindai kode QR", "Kebiasaan modern"),
                        WordToken("出口", "chū kǒu", "pintu keluar", "Kosakata arah"),
                        WordToken("电梯", "diàn tī", "lift / elevator", "Kosakata HSK 3: 电梯")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_park3_1",
                    questionText = "地下停车场怎么付停车费？ (Bagaimana cara membayar biaya parkir di parkiran bawah tanah?)",
                    options = listOf(
                        "给保安现金 (Bayar tunai ke satpam)",
                        "走的时候在出口扫码支付 (Memindai kode QR di pintu keluar saat pergi)",
                        "提前在网上预约 (Reservasi online sebelumnya)",
                        "免费停车 (Gratis)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Wu Xiaomi menjelaskan: '走的时候在出口扫码就行了'."
                )
            )
        )
    )
}
