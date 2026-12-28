package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.StoryQuestion
import com.example.chineselearning.data.model.WordToken

val mandarinBeanStoriesPart32: List<Story> by lazy {
    listOf(
        // Cerita HSK 3 #1: Xiao Wang's Healthy Life (小王的健康生活)
        Story(
            id = "story_xiao_wang_healthy_life",
            titleHanzi = "小王的健康生活",
            titlePinyin = "Xiǎo Wáng de Jiànkāng Shēnghuó",
            titleTranslation = "Kehidupan Sehat Xiao Wang",
            level = "HSK 3",
            category = "Gaya Hidup & Kesehatan",
            description = "Xiao Wang dulu gemar memesan makanan pesan-antar dan minum minuman manis hingga kesehatannya menurun. Setelah dinasihati dokter, ia mengubah pola makan dan rutin berolahraga hingga menginspirasi seluruh kantornya.",
            coverEmoji = "🥗",
            coverImageRes = R.drawable.cover_story_xiao_wang_healthy_life,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_xwhl_1",
                    hanzi = "现在，人们的生活变得越来越快。很多人因为每天工作很忙，没有时间自己做饭，经常点外卖或者去外面的饭馆吃东西。虽然这样很方便，但是长时间在外面吃饭，对身体健康有很大的影响。",
                    pinyin = "xiàn zài, rén men de shēng huó biàn de yuè lái yuè kuài. hěn duō rén yīn wèi měi tiān gōng zuò hěn máng, méi yǒu shí jiān zì jǐ zuò fàn, jīng cháng diǎn wài mài huò zhě qù wài miàn de fàn guǎn chī dōng xi. suī rán zhè yàng hěn fāng biàn, dàn shì cháng shí jiān zài wài miàn chī fàn, duì shēn tǐ jiàn kāng yǒu hěn dà de yǐng xiǎng.",
                    translation = "Sekarang, ritme hidup orang-orang semakin cepat. Banyak orang karena setiap hari sibuk bekerja, tidak punya waktu memasak sendiri, sehingga sering memesan makanan antar atau makan di restoran luar. Meskipun sangat praktis, makan di luar dalam jangka panjang berdampak besar bagi kesehatan tubuh.",
                    tokens = listOf(
                        WordToken("点外卖", "diǎn wài mài", "pesan makanan antar", "Kosakata sehari-hari: 点外卖"),
                        WordToken("方便", "fāng biàn", "praktis / nyaman", "Kosakata HSK 3: 方便 (fāng biàn)"),
                        WordToken("健康", "jiàn kāng", "sehat / kesehatan", "Kosakata HSK 3: 健康 (jiàn kāng)"),
                        WordToken("影响", "yǐng xiǎng", "pengaruh / dampak", "Kosakata HSK 3: 影响 (yǐng xiǎng)")
                    )
                ),
                Sentence(
                    id = "s_xwhl_2",
                    hanzi = "我的同事小王以前就是一个非常喜欢吃外卖的人。他每天中午都在公司吃面包、蛋糕，还要喝一大杯甜饮料。晚上在办公室工作的时候，他也会点外卖。刚开始的时候，他觉得这样很好，不仅节省时间，而且很好吃。可是，几个月以后，他发现自己变胖了，总是觉得很累，还经常感冒、生病。去医院检查以后，医生告诉他，他的身体出现了一些问题，必须改变现在的饮食习惯。",
                    pinyin = "wǒ de tóng shì xiǎo wáng yǐ qián jiù shì yī gè fēi cháng xǐ huan chī wài mài de rén. tā měi tiān zhōng wǔ dōu zài gōng sī chī miàn bāo, dàn gāo, hái yào hē yī dà bēi tián yǐn liào. wǎn shang zài bàn gōng shì gōng zuò de shí hou, tā yě huì diǎn wài mài. gāng kāi shǐ de shí hou, tā jué de zhè yàng hěn hǎo, bù jǐn jié shěng shí jiān, ér qiě hěn hǎo chī. kě shì, jǐ gè yuè yǐ hòu, tā fā xiàn zì jǐ biàn pàng le, zǒng shì jué de hěn lèi, hái jīng cháng gǎn mào, shēng bìng. qù yī yuàn jiǎn chá yǐ hòu, yī shēng gào su tā, tā de shēn tǐ chū xiàn le yī xiē wèn tí, bì xū gǎi biàn xiàn zài de yǐn shí xí guàn.",
                    translation = "Rekan kerjaku, Xiao Wang, dulunya adalah orang yang sangat suka makan makanan pesan-antar. Setiap siang di kantor ia makan roti, kue, dan masih minum segelas besar minuman manis. Saat bekerja lembur malam di kantor, ia juga memesan makanan antar. Awalnya ia merasa itu bagus, bukan hanya hemat waktu tetapi juga enak. Namun beberapa bulan kemudian, ia sadar berat badannya naik, selalu merasa lelah, dan sering flu serta jatuh sakit. Setelah periksa ke rumah sakit, dokter memberitahunya bahwa tubuhnya mengalami beberapa masalah dan ia harus mengubah kebiasaan makannya sekarang.",
                    tokens = listOf(
                        WordToken("同事", "tóng shì", "rekan kerja", "Kosakata HSK 3: 同事 (tóng shì)"),
                        WordToken("不仅……而且……", "bù jǐn ... ér qiě ...", "bukan hanya... tetapi juga...", "Pola kalimat HSK 3"),
                        WordToken("检查", "jiǎn chá", "memeriksa", "Kosakata HSK 3: 检查 (jiǎn chá)"),
                        WordToken("饮食习惯", "yǐn shí xí guàn", "kebiasaan makan", "Pola makan sehari-hari")
                    )
                ),
                Sentence(
                    id = "s_xwhl_3",
                    hanzi = "听了医生的话，小王决定开始健康的生活。他把以前喜欢的甜饮料换成了绿茶和水。每天下班后，他都会去超市买一些新鲜的菜、水果和肉，自己回家做饭。除了自己做饭，他还开始锻炼身体，每个周末都去公园跑步、骑自行车。",
                    pinyin = "tīng le yī shēng de huà, xiǎo wáng jué dìng kāi shǐ jiàn kāng de shēng huó. tā bǎ yǐ qián xǐ huan de tián yǐn liào huàn chéng le lǜ chá hé shuǐ. měi tiān xià bān hòu, tā dōu huì qù chāo shì mǎi yī xiē xīn xiān de cài, shuǐ guǒ hé ròu, zì jǐ huí jiā zuò fàn. chú le zì jǐ zuò fàn, tā hái kāi shǐ duàn liàn shēn tǐ, měi gè zhōu mò dōu qù gōng yuán pǎo bù, qí zì xíng chē.",
                    translation = "Mendengar nasihat dokter, Xiao Wang memutuskan memulai hidup sehat. Ia mengganti minuman manis kesukaannya dulu dengan teh hijau dan air putih. Setiap pulang kerja, ia pergi ke supermarket membeli sayur segar, buah, dan daging untuk dimasak sendiri di rumah. Selain memasak sendiri, ia juga mulai berolahraga, setiap akhir pekan pergi ke taman untuk berlari dan bersepeda.",
                    tokens = listOf(
                        WordToken("决定", "jué dìng", "memutuskan", "Kosakata HSK 3: 决定 (jué dìng)"),
                        WordToken("新鲜", "xīn xiān", "segar", "Kosakata HSK 3: 新鲜 (xīn xiān)"),
                        WordToken("锻炼", "duàn liàn", "berolahraga", "Kosakata HSK 3: 锻炼 (duàn liàn)"),
                        WordToken("骑自行车", "qí zì xíng chē", "bersepeda", "Kosakata HSK 3: 骑 (qí)")
                    )
                ),
                Sentence(
                    id = "s_xwhl_4",
                    hanzi = "半年过去了，小王的身体发生了很大的变化。他不仅变瘦了，而且每天看起来都很高兴，工作也做得更好了。他常常对我们说：“健康是最重要的。我们每天都要好好吃饭，多注意自己的身体。如果身体生病了，有再多的钱也没有用。”",
                    pinyin = "bàn nián guò qù le, xiǎo wáng de shēn tǐ fā shēng le hěn dà de biàn huà. tā bù jǐn biàn shòu le, ér qiě měi tiān kàn qǐ lái dōu hěn gāo xìng, gōng zuò yě zuò de gèng hǎo le. tā cháng cháng duì wǒ men shuō: \"jiàn kāng shì zuì zhòng yào de. wǒ men měi tiān dōu yào hǎo hǎo chī fàn, duō zhù yì zì jǐ de shēn tǐ. rú guǒ shēn tǐ shēng bìng le, yǒu zài duō de qián yě méi yǒu yòng.\"",
                    translation = "Setengah tahun berlalu, tubuh Xiao Wang mengalami perubahan besar. Ia bukan hanya menjadi lebih kurus, tetapi setiap hari terlihat sangat ceria dan pekerjaannya pun jauh lebih baik. Ia sering berkata kepada kami: 'Kesehatan adalah yang terpenting. Setiap hari kita harus makan dengan baik dan lebih menjaga tubuh sendiri. Jika tubuh sakit, punya uang sebanyak apa pun tidak ada gunanya.'",
                    tokens = listOf(
                        WordToken("变化", "biàn huà", "perubahan", "Kosakata HSK 3: 变化 (biàn huà)"),
                        WordToken("瘦", "shòu", "kurus", "Kosakata HSK 3: 瘦 (shòu)"),
                        WordToken("注意", "zhù yì", "memperhatikan", "Kosakata HSK 3: 注意 (zhù yì)")
                    )
                ),
                Sentence(
                    id = "s_xwhl_5",
                    hanzi = "现在，受到小王的影响，我们办公室的很多人也开始注意饮食了。中午休息的时候，大家常常一边吃自己做的午饭，一边聊天。好的生活习惯不但可以带给自己好处，还可以帮助别人。",
                    pinyin = "xiàn zài, shòu dào xiǎo wáng de yǐng xiǎng, wǒ men bàn gōng shì de hěn duō rén yě kāi shǐ zhù yì yǐn shí le. zhōng wǔ xiū xi de shí hou, dà jiā cháng cháng yī biān chī zì jǐ zuò de wǔ fàn, yī biān liáo tiān. hǎo de shēng huó xí guàn bù dàn kě yǐ dài gěi zì jǐ hǎo chù, hái kě yǐ bāng zhù bié rén.",
                    translation = "Sekarang, karena terpengaruh oleh Xiao Wang, banyak orang di kantor kami juga mulai memperhatikan pola makan. Saat istirahat siang, semua orang sering mengobrol sambil menyantap makan siang buatan sendiri. Kebiasaan hidup yang baik bukan hanya membawa manfaat bagi diri sendiri, tetapi juga dapat membantu orang lain.",
                    tokens = listOf(
                        WordToken("一边……一边……", "yī biān ... yī biān ...", "sambil...", "Pola kalimat HSK 3"),
                        WordToken("习惯", "xí guàn", "kebiasaan", "Kosakata HSK 3: 习惯 (xí guàn)"),
                        WordToken("好处", "hǎo chù", "manfaat / kebaikan", "Kosakata HSK 3: 好处")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_xwhl_1",
                    questionText = "小王为什么决定改变自己的饮食习惯？ (Mengapa Xiao Wang memutuskan mengubah kebiasaan makannya?)",
                    options = listOf(
                        "因为外卖太贵了 (Karena makanan antar terlalu mahal)",
                        "因为变胖、经常生病，医生说他身体出了问题 (Karena bertambah gemuk, sering sakit, dan dokter bilang tubuhnya bermasalah)",
                        "因为公司禁止点外卖 (Karena kantor melarang pesan antar)",
                        "因为他想当厨师 (Karena ia ingin menjadi koki)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Xiao Wang merasa berat badannya naik, mudah lelah, sering sakit, dan dokter menyarankan untuk mengubah pola makan."
                ),
                StoryQuestion(
                    id = "q_xwhl_2",
                    questionText = "小王开始健康生活后，周末常常做什么？ (Apa yang sering dilakukan Xiao Wang di akhir pekan setelah hidup sehat?)",
                    options = listOf(
                        "在办公室加班 (Lembur di kantor)",
                        "在家睡觉看电视 (Tidur dan menonton TV di rumah)",
                        "去公园跑步和骑自行车 (Pergi ke taman berlari dan bersepeda)",
                        "去饭馆吃大餐 (Makan besar di restoran)"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "Teks menyebutkan: '每个周末都去公园跑步、骑自行车'."
                )
            )
        ),

        // Cerita HSK 3 #2: Punch the Little Monkey (小猴子Punch)
        Story(
            id = "story_punch_little_monkey",
            titleHanzi = "小猴子Punch",
            titlePinyin = "Xiǎo Hóuzi Punch",
            titleTranslation = "Punch si Monyet Kecil",
            level = "HSK 3",
            category = "Kisah & Inspirasi",
            description = "Kisah mengharukan Punch, monyet kecil di sebuah kebun binatang Jepang yang tumbuh tanpa ibu dan memeluk boneka orangutan untuk merasa tenang, hingga akhirnya berhasil berteman dan beradaptasi.",
            coverEmoji = "🐒",
            coverImageRes = R.drawable.cover_story_punch_little_monkey,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_punch_1",
                    hanzi = "Punch是一只日本的小猴子，出生在2025年7月26日。它住在日本的一个动物园。因为它的一些视频在网上很火，所以很多人都认识了这只小猴子。",
                    pinyin = "Punch shì yī zhī Rì běn de xiǎo hóu zi, chū shēng zài 2025 nián 7 yuè 26 rì. tā zhù zài Rì běn de yī gè dòng wù yuán. yīn wèi tā de yī xiē shì pín zài wǎng shàng hěn huǒ, suǒ yǐ hěn duō rén dōu rèn shi le zhè zhī xiǎo hóu zi.",
                    translation = "Punch adalah seekor monyet kecil dari Jepang yang lahir pada 26 Juli 2025. Ia tinggal di sebuah kebun binatang di Jepang. Karena beberapa videonya sangat viral di internet, banyak orang mengenal monyet kecil ini.",
                    tokens = listOf(
                        WordToken("猴子", "hóu zi", "monyet", "Nama hewan: 猴子"),
                        WordToken("动物园", "dòng wù yuán", "kebun binatang", "Kosakata HSK 3: 动物园"),
                        WordToken("视频", "shì pín", "video", "Kosakata modern: 视频")
                    )
                ),
                Sentence(
                    id = "s_punch_2",
                    hanzi = "Punch小的时候没有妈妈，所以动物园给了它一个毛绒玩具。这个玩具像一只小猩猩。Punch常常抱着它，就像抱着妈妈一样，这样它会觉得安心一点。",
                    pinyin = "Punch xiǎo de shí hou méi yǒu mā ma, suǒ yǐ dòng wù yuán gěi le tā yī gè máo róng wán jù. zhè gè wán jù xiàng yī zhī xiǎo xīng xing. Punch cháng cháng bào zhe tā, jiù xiàng bào zhe mā ma yī yàng, zhè yàng tā huì jué de ān xīn yī diǎn.",
                    translation = "Saat kecil Punch tidak memiliki ibu, sehingga kebun binatang memberinya sebuah boneka berbulu lembut. Boneka ini mirip seekor orangutan kecil. Punch sering memeluknya seperti memeluk ibunya sendiri, sehingga ia merasa sedikit lebih tenang.",
                    tokens = listOf(
                        WordToken("玩具", "wán jù", "mainan / boneka", "Kosakata HSK 3: 玩具"),
                        WordToken("抱", "bào", "memeluk", "Kosakata HSK 3: 抱 (bào)"),
                        WordToken("安心", "ān xīn", "tenang / lega", "Perasaan tenang")
                    )
                ),
                Sentence(
                    id = "s_punch_3",
                    hanzi = "一开始，Punch在猴子群里生活得不太容易。有时候别的猴子会追它、推它，或者把它赶走。Punch有点害怕，就会抱着它的玩具跑到一边。很多人在网上看到这些视频，都很心疼这只小猴子。",
                    pinyin = "yī kāi shǐ, Punch zài hóu zi qún lǐ shēng huó de bù tài róng yì. yǒu shí hou bié de hóu zi huì zhuī tā, tuī tā, huò zhě bǎ tā gǎn zǒu. Punch yǒu diǎn hài pà, jiù huì bào zhe tā de wán jù pǎo dào yī biān. hěn duō rén zài wǎng shàng kàn dào zhè xiē shì pín, dōu hěn xīn téng zhè zhī xiǎo hóu zi.",
                    translation = "Awalnya, Punch tidak mudah hidup di dalam kelompok monyet. Terkadang monyet lain mengejarnya, mendorongnya, atau mengusirnya. Punch agak ketakutan, lalu memeluk bonekanya dan berlari ke pinggir. Banyak orang yang melihat video-video itu di internet merasa sangat iba pada monyet kecil ini.",
                    tokens = listOf(
                        WordToken("容易", "róng yì", "mudah", "Kosakata HSK 3: 容易 (róng yì)"),
                        WordToken("害怕", "hài pà", "takut", "Kosakata HSK 3: 害怕 (hài pà)"),
                        WordToken("心疼", "xīn téng", "merasa iba / kasihan", "Ungkapan simpati")
                    )
                ),
                Sentence(
                    id = "s_punch_4",
                    hanzi = "但是动物园的工作人员说，这种情况在猴子的世界里其实很常见。猴子没有语言，所以它们常常使用身体动作来交流，比如推、拉或者追。这也是它们学习群体规则的一种方式。",
                    pinyin = "dàn shì dòng wù yuán de gōng zuò rén yuán shuō, zhè zhǒng qíng kuàng zài hóu zi de shì jiè lǐ qí shí hěn cháng jiàn. hóu zi méi yǒu yǔ yán, suǒ yǐ tā men cháng cháng yòng shēn tǐ dòng zuò lái jiāo liú, bǐ rú tuī, lā huò zhě zhuī. zhè yě shì tā men xué xí qún tǐ guī zé de yī zhǒng fāng shì.",
                    translation = "Namun staf kebun binatang menjelaskan bahwa situasi seperti ini sebenarnya sangat umum di dunia monyet. Monyet tidak punya bahasa, sehingga mereka sering berkomunikasi dengan gerakan tubuh, seperti mendorong, menarik, atau mengejar. Itu juga merupakan salah satu cara mereka belajar aturan kelompok.",
                    tokens = listOf(
                        WordToken("工作人员", "gōng zuò rén yuán", "staf / petugas", "Kosakata HSK 3"),
                        WordToken("情况", "qíng kuàng", "situasi / keadaan", "Kosakata HSK 3: 情况"),
                        WordToken("交流", "jiāo liú", "berkomunikasi", "Kosakata HSK 3: 交流")
                    )
                ),
                Sentence(
                    id = "s_punch_5",
                    hanzi = "现在Punch已经慢慢长大，也开始交朋友了。它会和别的小猴子一起玩，有时候还会抱在一起。工作人员说，Punch现在越来越习惯这里的生活，也越来越少抱着玩具了。不过有时候，如果Punch被别的猴子批评或者心情不好，它还是会去找那个玩具。",
                    pinyin = "xiàn zài Punch yǐ jīng màn màn zhǎng dà, yě kāi shǐ jiāo péng you le. tā huì hé bié de xiǎo hóu zi yī qǐ wán, yǒu shí hou hái huì bào zài yī qǐ. gōng zuò rén yuán shuō, Punch xiàn zài yuè lái yuè xí guàn zhè lǐ de shēng huó, yě yuè lái yuè shǎo bào zhe wán jù le. bù guò yǒu shí hou, rú guǒ Punch bèi bié de hóu zi pī píng huò zhě xīn qíng bù hǎo, tā hái shì huì qù zhǎo nà gè wán jù.",
                    translation = "Sekarang Punch perlahan sudah tumbuh besar dan mulai punya teman. Ia bermain bersama monyet kecil lainnya, dan kadang saling berpelukan. Petugas mengatakan Punch kini semakin terbiasa dengan kehidupan di sana dan semakin jarang memeluk bonekanya. Namun terkadang, jika Punch dimarahi monyet lain atau suasana hatinya buruk, ia tetap mencari boneka itu.",
                    tokens = listOf(
                        WordToken("长大", "zhǎng dà", "tumbuh besar", "Kosakata HSK 3: 长大"),
                        WordToken("越来越", "yuè lái yuè", "semakin", "Pola kalimat HSK 3"),
                        WordToken("心情", "xīn qíng", "suasana hati", "Kosakata HSK 3: 心情")
                    )
                ),
                Sentence(
                    id = "s_punch_6",
                    hanzi = "Punch的故事让很多人很感动。很多游客从世界各地来到这个动物园，就是想看看这只小猴子。有人说，Punch让他们想到自己：当我们到了一个新的环境，也会不认识别人，也会有一点害怕，但慢慢地，我们会找到朋友，也会越来越习惯新的生活。所以，Punch不只是一个可爱的小猴子，它也给很多人带来了希望和温暖。",
                    pinyin = "Punch de gù shi ràng hěn duō rén hěn gǎn dòng. hěn duō yóu kè cóng shì jiè gè dì lái dào zhè gè dòng wù yuán, jiù shì xiǎng kàn kan zhè zhī xiǎo hóu zi. yǒu rén shuō, Punch ràng tā men xiǎng dào zì jǐ: dāng wǒ men dào le yī gè xīn de huán jìng, yě huì bù rèn shi bié rén, yě huì yǒu yī diǎn hài pà, dàn màn màn de, wǒ men huì zhǎo dào péng you, yě huì yuè lái yuè xí guàn xīn de shēng huó. suǒ yǐ, Punch bù zhǐ shì yī gè kě ài de xiǎo hóu zi, tā yě gěi hěn duō rén dài lái le xī wàng hé wēn nuǎn.",
                    translation = "Kisah Punch menyentuh hati banyak orang. Banyak wisatawan dari seluruh dunia datang ke kebun binatang ini hanya untuk melihat monyet kecil itu. Ada yang berkata Punch mengingatkan mereka pada diri sendiri: saat kita tiba di lingkungan baru, kita juga belum mengenal siapa pun dan merasa sedikit takut, tetapi perlahan kita akan menemukan teman dan semakin terbiasa dengan hidup baru. Jadi, Punch bukan sekadar monyet kecil yang lucu, ia juga membawa harapan dan kehangatan bagi banyak orang.",
                    tokens = listOf(
                        WordToken("感动", "gǎn dòng", "terharu / tersentuh", "Kosakata HSK 3: 感动"),
                        WordToken("环境", "huán jìng", "lingkungan", "Kosakata HSK 3: 环境"),
                        WordToken("温暖", "wēn nuǎn", "kehangatan / hangat", "Kosakata HSK 3: 温暖")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_punch_1",
                    questionText = "动物园为什么给Punch一个毛绒玩具？ (Mengapa kebun binatang memberi Punch sebuah boneka berbulu?)",
                    options = listOf(
                        "因为Punch喜欢卖玩具 (Karena Punch suka menjual mainan)",
                        "因为Punch小的时候没有妈妈，抱着玩具会让它安心 (Karena saat kecil Punch tidak punya ibu, memeluk boneka membuatnya merasa tenang)",
                        "因为别的猴子抢走了它的食物 (Karena monyet lain merebut makanannya)",
                        "因为天气太冷了 (Karena cuaca terlalu dingin)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyebutkan: 'Punch小的时候没有妈妈，所以动物园给了它一个毛绒玩具……这样它会觉得安心一点'."
                ),
                StoryQuestion(
                    id = "q_punch_2",
                    questionText = "为什么Punch的故事让很多人感动？ (Mengapa kisah Punch membuat banyak orang terharu?)",
                    options = listOf(
                        "因为Punch会说日语 (Karena Punch bisa berbahasa Jepang)",
                        "因为它让人想到自己在陌生环境从害怕到适应的过程 (Karena mengingatkan orang pada proses diri sendiri dari takut hingga beradaptasi di lingkungan baru)",
                        "因为它是最贵的猴子 (Karena ia monyet termahal)",
                        "因为它每天表演节目 (Karena ia tampil di pertunjukan setiap hari)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Pengunjung merasa terhubung dengan perjalanan Punch saat beradaptasi di lingkungan baru dan perlahan menemukan teman."
                )
            )
        ),

        // Cerita HSK 3 #3: How to Stay Healthy in Winter (冬季如何保持健康)
        Story(
            id = "story_stay_healthy_in_winter",
            titleHanzi = "冬季如何保持健康",
            titlePinyin = "Dōngjì Rúhé Bǎochí Jiànkāng",
            titleTranslation = "Cara Menjaga Kesehatan di Musim Dingin",
            level = "HSK 3",
            category = "Gaya Hidup & Kesehatan",
            description = "Tips praktis menjaga kesehatan saat musim dingin: rajin mencuci tangan, memakai masker di keramaian, membilas hidung dengan air garam, olahraga, tidur cukup, dan vaksinasi.",
            coverEmoji = "❄️",
            coverImageRes = R.drawable.cover_story_stay_healthy_in_winter,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_winterh_1",
                    hanzi = "冬天容易生病，我们要学会保护自己。第一，用肥皂或洗手液多洗手，每天洗十次以上，可以少生病。",
                    pinyin = "dōng tiān róng yì shēng bìng, wǒ men yào xué huì bǎo hù zì jǐ. dì yī, yòng féi zào huò xǐ shǒu yè duō xǐ shǒu, měi tiān xǐ shí cì yǐ shàng, kě yǐ shǎo shēng bìng.",
                    translation = "Di musim dingin kita mudah jatuh sakit, jadi kita harus belajar melindungi diri sendiri. Pertama, seringlah mencuci tangan dengan sabun atau sabun cuci tangan cair, cuci lebih dari sepuluh kali sehari agar lebih jarang sakit.",
                    tokens = listOf(
                        WordToken("保护", "bǎo hù", "melindungi", "Kosakata HSK 3: 保护"),
                        WordToken("肥皂", "féi zào", "sabun batang", "Perlengkapan kebersihan"),
                        WordToken("洗手液", "xǐ shǒu yè", "sabun cuci tangan cair", "Perlengkapan kebersihan")
                    )
                ),
                Sentence(
                    id = "s_winterh_2",
                    hanzi = "第二，在人多的地方要戴口罩，这样病毒不容易进入身体。第三，每天用盐水洗鼻子两次，可以帮助鼻子更健康。",
                    pinyin = "dì èr, zài rén duō de dì fang yào dài kǒu zhào, zhè yàng bìng dú bù róng yì jìn rù shēn tǐ. dì sān, měi tiān yòng yán shuǐ xǐ bí zi liǎng cì, kě yǐ bāng zhù bí zi gèng jiàn kāng.",
                    translation = "Kedua, di tempat ramai harus memakai masker, agar virus tidak mudah masuk ke tubuh. Ketiga, bilas hidung dengan air garam dua kali sehari untuk membantu hidung tetap lebih sehat.",
                    tokens = listOf(
                        WordToken("口罩", "kǒu zhào", "masker", "Kosakata kesehatan: 口罩"),
                        WordToken("病毒", "bìng dú", "virus", "Kosakata kesehatan: 病毒"),
                        WordToken("鼻子", "bí zi", "hidung", "Kosakata HSK 3: 鼻子 (bí zi)")
                    )
                ),
                Sentence(
                    id = "s_winterh_3",
                    hanzi = "还要多运动，早睡早起，每天睡八小时左右。家里要保持温暖，还可以用空气净化器。经常泡热水澡对身体也很好。最后，打预防针很重要，特别是老人和有基础病的人。记住这些方法，这个冬天你就能更健康！",
                    pinyin = "hái yào duō yùn dòng, zǎo shuì zǎo qǐ, měi tiān shuì bā xiǎo shí zuǒ yòu. jiā lǐ yào bǎo chí wēn nuǎn, hái kě yǐ yòng kōng qì jìng huà qì. jīng cháng pào rè shuǐ zǎo duì shēn tǐ yě hěn hǎo. zuì hòu, dǎ yù fáng zhēn hěn zhòng yào, tè bié shì lǎo rén hé yǒu jī chǔ bìng de rén. jì zhu zhè xiē fāng fǎ, zhè gè dōng tiān nǐ jiù néng gèng jiàn kāng!",
                    translation = "Selain itu, perbanyak olahraga, tidur dan bangun lebih awal, tidur sekitar delapan jam sehari. Jaga rumah tetap hangat, dan bisa juga menggunakan pembersih udara. Sering berendam air hangat juga sangat baik untuk tubuh. Terakhir, vaksinasi sangat penting, terutama bagi lansia dan orang dengan penyakit bawaan. Ingat cara-cara ini, dan musim dingin ini kamu bisa tetap lebih sehat!",
                    tokens = listOf(
                        WordToken("早睡早起", "zǎo shuì zǎo qǐ", "tidur awal bangun awal", "Kebiasaan sehat"),
                        WordToken("保持", "bǎo chí", "menjaga / mempertahankan", "Kosakata HSK 3: 保持"),
                        WordToken("预防针", "yù fáng zhēn", "suntik vaksin", "Istilah medis")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_winterh_1",
                    questionText = "文章建议每天用盐水洗鼻子几次？ (Berapa kali sehari artikel ini menyarankan membilas hidung dengan air garam?)",
                    options = listOf("一次 (1 kali)", "两次 (2 kali)", "五次 (5 kali)", "十次 (10 kali)"),
                    correctAnswerIndex = 1,
                    explanation = "Teks menyebutkan: '每天用盐水洗鼻子两次，可以帮助鼻子更健康'."
                )
            )
        ),

        // Cerita HSK 3 #4: Looking for Mother (找妈妈)
        Story(
            id = "story_looking_for_mother",
            titleHanzi = "找妈妈",
            titlePinyin = "Zhǎo Māma",
            titleTranslation = "Mencari Ibu",
            level = "HSK 3",
            category = "Berita & Kemanusiaan",
            description = "Di malam hujan yang dingin, seorang nenek berusia 83 tahun pengidap Alzheimer tersesat di halte bus. Ketika ditanya polisi hendak pergi ke mana, jawabannya membuat hati siapa pun terenyuh: 'Aku mau mencari ibuku.'",
            coverEmoji = "🌧️",
            coverImageRes = R.drawable.cover_story_looking_for_mother,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_lookmom_1",
                    hanzi = "年纪大了以后，记性慢慢变差，那时候心里最想念的会是谁？深夜，一位80多岁的老人在街上慢慢地走，她想去什么地方？最近，刚下夜班的王先生看到一位老人一个人坐在公交车站，因为担心她，就马上请警察来帮助。",
                    pinyin = "nián jì dà le yǐ hòu, jì xìng màn màn biàn chà, nà shí hou xīn lǐ zuì xiǎng niàn de huì shì shéi? shēn yè, yī wèi 80 duō suì de lǎo rén zài jiē shàng màn màn de zǒu, tā xiǎng qù shén me dì fang? zuì jìn, gāng xià yè bān de Wáng xiān sheng kàn dào yī wèi lǎo rén yī gè rén zuò zài gōng jiāo chē zhàn, yīn wèi dān xīn tā, jiù mǎ shàng qǐng jǐng chá lái bāng zhù.",
                    translation = "Setelah usia bertambah tua dan daya ingat perlahan memudar, siapakah yang paling dirindukan di dalam hati? Larut malam, seorang lansia berusia 80-an berjalan pelan di jalanan, ke mana ia hendak pergi? Baru-baru ini, Pak Wang yang baru pulang sif malam melihat seorang nenek duduk sendirian di halte bus; karena khawatir, ia segera meminta bantuan polisi.",
                    tokens = listOf(
                        WordToken("记性", "jì xìng", "daya ingat", "Kosakata HSK 3"),
                        WordToken("想念", "xiǎng niàn", "merindukan", "Kosakata HSK 3"),
                        WordToken("担心", "dān xīn", "khawatir", "Kosakata HSK 3: 担心 (dān xīn)")
                    )
                ),
                Sentence(
                    id = "s_lookmom_2",
                    hanzi = "警察耐心地问老人住在哪里，“金营的……”老人只是不停地重复这个地方的名字。警察听了觉得奇怪，因为这个村子很多年前就已经拆掉了。老人好像听不到别人说话，一直小声说着“我是金营的……”。",
                    pinyin = "jǐng chá nài xīn de wèn lǎo rén zhù zài nǎ lǐ, \"Jīn Yíng de...\" lǎo rén zhǐ shì bù tíng de chóng fù zhè gè dì fang de míng zi. jǐng chá tīng le jué de qí guài, yīn wèi zhè gè cūn zi hěn duō nián qián jiù yǐ jīng chāi diào le. lǎo rén hǎo xiàng tīng bù dào bié rén shuō huà, yī zhí xiǎo shēng shuō zhe \"wǒ shì Jīn Yíng de...\".",
                    translation = "Polisi bertanya dengan sabar di mana nenek itu tinggal, 'Dari Jinying...' sang nenek hanya terus-menerus mengulang nama tempat itu. Polisi merasa heran, karena desa tersebut sudah dibongkar bertahun-tahun lalu. Nenek itu seolah tidak mendengar orang lain berbicara, terus bergumam pelan, 'Aku orang Jinying...'.",
                    tokens = listOf(
                        WordToken("耐心", "nài xīn", "sabar", "Kosakata HSK 3: 耐心"),
                        WordToken("重复", "chóng fù", "mengulang", "Kosakata HSK 3"),
                        WordToken("奇怪", "qí guài", "aneh / heran", "Kosakata HSK 3: 奇怪")
                    )
                ),
                Sentence(
                    id = "s_lookmom_3",
                    hanzi = "雨下得越来越大，警察决定先带老人回派出所。值班的人给老人倒了一杯热水，让她暖和一下。休息了一会儿，警察又继续耐心地问她：“您打算去做什么呢？”“我要去找妈妈……”这个意料之外的回答，让警察一下子不知道接下来该问什么。他停了一下，努力让自己的心情平静下来，用温和的声音对她说：“等一下我们送您回家。”",
                    pinyin = "yǔ xià de yuè lái yuè dà, jǐng chá jué dìng xiān dài lǎo rén huí pài chū suǒ. zhí bān de rén gěi lǎo rén dào le yī bēi rè shuǐ, ràng tā nuǎn huo yī xià. xiū xi le yī huìr, jǐng chá yòu jì xù nài xīn de wèn tā: \"nín dǎ suàn qù zuò shén me ne?\" \"wǒ yào qù zhǎo mā ma...\" zhè gè yì liào zhī wài de huí dá, ràng jǐng chá yī xià zi bù zhī dào jiē xià lái gāi wèn shén me. tā tíng le yī xià, nǔ lì ràng zì jǐ de xīn qíng píng jìng xià lái, yòng wēn hé de shēng yīn duì tā shuō: \"děng yī xià wǒ men sòng nín huí jiā.\"",
                    translation = "Hujan turun semakin deras, polisi memutuskan membawa nenek itu ke kantor polisi terlebih dahulu. Petugas jaga menuangkan segelas air hangat untuk menghangatkannya. Setelah beristirahat sejenak, polisi kembali bertanya dengan sabar: 'Nenek berencana mau pergi melakukan apa?' 'Aku mau mencari ibuku...' Jawaban tak terduga ini membuat polisi seketika terdiam. Ia berhenti sejenak, berusaha menenangkan hatinya, lalu berkata dengan suara lembut: 'Sebentar lagi kami antar Nenek pulang.'",
                    tokens = listOf(
                        WordToken("派出所", "pài chū suǒ", "kantor polisi", "Instansi publik"),
                        WordToken("打算", "dǎ suàn", "berencana", "Kosakata HSK 3: 打算 (dǎ suàn)"),
                        WordToken("平静", "píng jìng", "tenang", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_lookmom_4",
                    hanzi = "后来，警察通过老人说的名字，确认了她的身份，找到了她家的地址。警察一边联系她的家人，一边开车送她回去。看到妈妈安全回来，她的儿子也很激动。警察了解到，老人今年83岁，有阿尔茨海默病，所以晚上出去后找不到回家的路了。在这个下雨的夜晚，老人寻找的是记忆里永远温暖的地方。希望每一位在时间里迷路的老人，都能被这个世界温柔地对待。",
                    pinyin = "hòu lái, jǐng chá tōng guò lǎo rén shuō de míng zi, què rèn le tā de shēn fèn, zhǎo dào le tā jiā de dì zhǐ. jǐng chá yī biān lián xì tā de jiā rén, yī biān kāi chē sòng tā huí qù. kàn dào mā ma ān quán huí lái, tā de ér zi yě hěn jī dòng. jǐng chá liǎo jiě dào, lǎo rén jīn nián 83 suì, yǒu ā ěr cí hǎi mò bìng, suǒ yǐ wǎn shang chū qù hòu zhǎo bù dào huí jiā de lù le. zài zhè gè xià yǔ de yè wǎn, lǎo rén xún zhǎo de shì jì yì lǐ yǒng yuǎn wēn nuǎn de dì fang. xī wàng měi yī wèi zài shí jiān lǐ mí lù de lǎo rén, dōu néng bèi zhè gè shì jiè wēn róu de duì dài.",
                    translation = "Kemudian polisi memastikan identitas nenek itu melalui nama yang ia sebutkan dan menemukan alamat rumahnya. Sambil menghubungi keluarganya, polisi mengantarnya pulang dengan mobil. Melihat ibunya kembali dengan selamat, putranya sangat terharu. Polisi mengetahui bahwa nenek itu berusia 83 tahun dan mengidap Alzheimer, sehingga tersesat saat keluar malam. Di malam hujan ini, yang dicari sang nenek adalah tempat yang selalu hangat dalam ingatannya. Semoga setiap lansia yang tersesat dalam waktu dapat diperlakukan dengan lembut oleh dunia ini.",
                    tokens = listOf(
                        WordToken("安全", "ān quán", "aman / selamat", "Kosakata HSK 3: 安全"),
                        WordToken("激动", "jī dòng", "terharu / bersemangat", "Kosakata HSK 3"),
                        WordToken("迷路", "mí lù", "tersesat", "Kosakata HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_lookmom_1",
                    questionText = "83岁的老人为什么晚上出去后找不到回家的路？ (Mengapa nenek berusia 83 tahun itu tersesat saat keluar malam?)",
                    options = listOf(
                        "因为天太黑没有路灯 (Karena gelap tidak ada lampu jalan)",
                        "因为她患有阿尔茨海默病，记性变差 (Karena ia mengidap Alzheimer dan daya ingatnya menurun)",
                        "因为她刚搬到新城市 (Karena ia baru pindah ke kota baru)",
                        "因为公交车停运了 (Karena bus berhenti beroperasi)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Teks menjelaskan: '老人今年83岁，有阿尔茨海默病，所以晚上出去后找不到回家的路了'."
                )
            )
        ),

        // Cerita HSK 3 #5: An Email – Commuting Suggestions (一封电子邮件——关于通勤方式的建议)
        Story(
            id = "story_email_commuting_suggestions",
            titleHanzi = "一封电子邮件——关于通勤方式的建议",
            titlePinyin = "Yī Fēng Diànzǐ Yóujiàn — Guānyú Tōngqín Fāngshì de Jiànyì",
            titleTranslation = "Sebuah Email: Saran Cara Berangkat Kerja",
            level = "HSK 3",
            category = "Gaya Hidup & Pekerjaan",
            description = "Lin Dan membalas email temannya Wang Yang yang bimbang apakah harus membeli mobil untuk bekerja, lalu membandingkan berjalan kaki, naik taksi, dan bersepeda.",
            coverEmoji = "🚲",
            coverImageRes = R.drawable.cover_story_email_commuting_suggestions,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_commute_1",
                    hanzi = "亲爱的王阳：你还好吗？你的邮件我上个星期就收到了，但是我最近很忙，现在才有空回复你，真不好意思。你说你不知道应不应该买车，我非常理解你的犹豫。有自己的车确实既方便又舒服，能节省不少时间，但是开车对环境不友好，并且现在的修理费和停车费都很贵。你现在刚开始工作，钱不多，买车可能不太合适。",
                    pinyin = "qīn ài de Wáng Yáng: nǐ hái hǎo ma? nǐ de yóu jiàn wǒ shàng gè xīng qī jiù shōu dào le, dàn shì wǒ zuì jìn hěn máng, xiàn zài cái yǒu kòng huí fù nǐ, zhēn bù hǎo yì si. nǐ shuō nǐ bù zhī dào yīng bù yīng gāi mǎi chē, wǒ fēi cháng lǐ jiě nǐ de yóu yù. yǒu zì jǐ de chē què shí jì fāng biàn yòu shū fu, néng jié shěng bù shǎo shí jiān, dàn shì kāi chē duì huán jìng bù yǒu hǎo, bìng qiě xiàn zài de xiū lǐ fèi hé tíng chē fèi dōu hěn guì. nǐ xiàn zài gāng kāi shǐ gōng zuò, qián bù duō, mǎi chē kě néng bù tài hé shì.",
                    translation = "Wang Yang yang terkasih: Apa kabar? Emailmu sudah kuterima minggu lalu, tapi belakangan aku sangat sibuk sehingga baru sempat membalas sekarang, sungguh maaf. Kamu bilang bingung apakah sebaiknya membeli mobil, aku sangat memahami keraguanmu. Punya mobil sendiri memang praktis dan nyaman serta hemat waktu, tapi menyetir kurang ramah lingkungan, ditambah biaya servis dan parkir sekarang sangat mahal. Kamu baru mulai bekerja dan tabungan belum banyak, membeli mobil mungkin kurang cocok.",
                    tokens = listOf(
                        WordToken("邮件", "yóu jiàn", "email / surat elektronik", "Kosakata HSK 3"),
                        WordToken("理解", "lǐ jiě", "memahami", "Kosakata HSK 3: 理解"),
                        WordToken("合适", "hé shì", "cocok / sesuai", "Kosakata HSK 3: 合适")
                    )
                ),
                Sentence(
                    id = "s_commute_2",
                    hanzi = "我查了一下你家到公司的路线，公司附近没有公交站和地铁站，只能走路或者打车。如果走路，单程就需要50分钟，太累了。如果打车，单程只需要20分钟，但是价钱比较贵，而且上下班的高峰期还不容易打到车。所以，我认为骑自行车可能更适合你。",
                    pinyin = "wǒ chá le yī xià nǐ jiā dào gōng sī de lù xiàn, gōng sī fù jìn méi yǒu gōng jiāo zhàn hé dì tiě zhàn, zhǐ néng zǒu lù huò zhě dǎ chē. rú guǒ zǒu lù, dān chéng jiù xū yào 50 fēn zhōng, tài lèi le. rú guǒ dǎ chē, dān chéng zhǐ xū yào 20 fēn zhōng, dàn shì jià qián bǐ jiào guì, ér qiě shàng xià bān de gāo fēng qī hái bù róng yì dǎ dào chē. suǒ yǐ, wǒ rèn wéi qí zì xíng chē kě néng gèng shì hé nǐ.",
                    translation = "Aku sudah mengecek rute dari rumahmu ke kantor; di dekat kantor tidak ada halte bus maupun stasiun kereta bawah tanah, hanya bisa jalan kaki atau naik taksi. Kalau jalan kaki, sekali jalan butuh 50 menit, terlalu melelahkan. Kalau naik taksi, sekali jalan cuma 20 menit, tapi ongkosnya agak mahal dan saat jam sibuk pergi-pulang kerja susah dapat taksi. Jadi menurutku, naik sepeda mungkin lebih cocok untukmu.",
                    tokens = listOf(
                        WordToken("附近", "fù jìn", "di sekitar / dekat", "Kosakata HSK 3: 附近"),
                        WordToken("打车", "dǎ chē", "naik taksi", "Kosakata sehari-hari"),
                        WordToken("认为", "rèn wéi", "berpendapat", "Kosakata HSK 3: 认为")
                    )
                ),
                Sentence(
                    id = "s_commute_3",
                    hanzi = "如果骑自行车，你单程只需要半个小时，不但便宜还能锻炼身体。而且，现在到处都是共享单车，方便极了。我知道你还不会骑自行车，不过骑自行车非常简单。如果经常练习，你会发现，学会骑自行车就是小菜一碟。再说，你的运动能力那么强，我相信你用一个周末就能学会。我建议你试一试。希望我的建议对你有帮助。祝好！林丹",
                    pinyin = "rú guǒ qí zì xíng chē, nǐ dān chéng zhǐ xū yào bàn gè xiǎo shí, bù dàn pián yi hái néng duàn liàn shēn tǐ. ér qiě, xiàn zài dào chù dōu shì gòng xiǎng dān chē, fāng biàn jí le. wǒ zhī dào nǐ hái bù huì qí zì xíng chē, bù guò qí zì xíng chē fēi cháng jiǎn dān. rú guǒ jīng cháng liàn xí, nǐ huì fā xiàn, xué huì qí zì xíng chē jiù shì xiǎo cài yī dié. zài shuō, nǐ de yùn dòng néng lì nà me qiáng, wǒ xiāng xìn nǐ yòng yī gè zhōu mò jiù néng xué huì. wǒ jiàn yì nǐ shì yī shì. xī wàng wǒ de jiàn yì duì nǐ yǒu bāng zhù. zhù hǎo! Lín Dān",
                    translation = "Kalau naik sepeda, sekali jalan kamu hanya butuh setengah jam, bukan hanya murah tapi juga bisa berolahraga. Lagipula sekarang di mana-mana ada sepeda berbagi, sangat praktis. Aku tahu kamu belum bisa naik sepeda, tapi naik sepeda sangat mudah. Jika sering berlatih, kamu akan sadar belajar naik sepeda itu perkara sepele. Apalagi kemampuan olahragamu begitu bagus, aku yakin kamu bisa menguasainya dalam satu akhir pekan. Aku sarankan kamu mencobanya. Semoga saranku bermanfaat. Salam hangat! Lin Dan",
                    tokens = listOf(
                        WordToken("共享单车", "gòng xiǎng dān chē", "sepeda berbagi", "Transportasi modern Tiongkok"),
                        WordToken("小菜一碟", "xiǎo cài yī dié", "sangat mudah / perkara sepele", "Ungkapan idiomatik"),
                        WordToken("建议", "jiàn yì", "saran / menyarankan", "Kosakata HSK 3: 建议")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_commute_1",
                    questionText = "林丹最后建议王阳怎么去上班？ (Pada akhirnya, Lin Dan menyarankan Wang Yang berangkat kerja naik apa?)",
                    options = listOf(
                        "买一辆新车 (Membeli mobil baru)",
                        "坐地铁 (Naik kereta bawah tanah)",
                        "骑自行车 (Naik sepeda)",
                        "每天走路50分钟 (Jalan kaki 50 menit setiap hari)"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "Lin Dan menyarankan bersepeda karena hanya butuh 30 menit, murah, sehat, dan banyak sepeda berbagi."
                )
            )
        ),

        // Cerita HSK 3 #6: My Hometown (我的家乡)
        Story(
            id = "story_my_hometown_village",
            titleHanzi = "我的家乡",
            titlePinyin = "Wǒ de Jiāxiāng",
            titleTranslation = "Kampung Halamanku",
            level = "HSK 3",
            category = "Kehidupan & Alam",
            description = "Kenangan indah tentang kampung halaman di pedesaan yang penuh hewan ternak, kolam ikan, serta halaman luas yang ditanami bunga warna-warni dan sayuran segar sepanjang empat musim.",
            coverEmoji = "🌻",
            coverImageRes = R.drawable.cover_story_my_hometown_village,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_homev_1",
                    hanzi = "我的家乡在农村，那里有很多动物和植物。我家养了一群羊、两匹马、三头牛，还有四只鸡和六只鸭，鱼塘里也有很多条鱼。我的弟弟还养了一条蛇，我一直很害怕。",
                    pinyin = "wǒ de jiā xiāng zài nóng cūn, nà lǐ yǒu hěn duō dòng wù hé zhí wù. wǒ jiā yǎng le yī qún yáng, liǎng pǐ mǎ, sān tóu niú, hái yǒu sì zhī jī hé liù zhī yā, yú táng lǐ yě yǒu hěn duō tiáo yú. wǒ de dì di hái yǎng le yī tiáo shé, wǒ yī zhí hěn hài pà.",
                    translation = "Kampung halamanku berada di pedesaan, di sana ada banyak hewan dan tumbuhan. Keluargaku memelihara sekawanan domba, dua ekor kuda, tiga ekor sapi, serta empat ekor ayam dan enam ekor bebek; di kolam ikan juga ada banyak ikan. Adik laki-lakiku bahkan memelihara seekor ular, dan aku selalu takut padanya.",
                    tokens = listOf(
                        WordToken("家乡", "jiā xiāng", "kampung halaman", "Kosakata HSK 3: 家乡"),
                        WordToken("农村", "nóng cūn", "pedesaan", "Kosakata HSK 3: 农村"),
                        WordToken("养", "yǎng", "memelihara", "Kosakata HSK 3: 养 (yǎng)")
                    )
                ),
                Sentence(
                    id = "s_homev_2",
                    hanzi = "我家的院子很大，一半种花，一半种菜。每到春天，花全开了，五颜六色，每一朵都又香又美。如果去朋友家吃饭，我们总会送给朋友们一束花。我家的院子一年四季都种不同的菜，如果有客人来家里，总能吃到最新鲜的蔬菜。我又开始想念我的家乡和家人了！",
                    pinyin = "wǒ jiā de yuàn zi hěn dà, yī bàn zhòng huā, yī bàn zhòng cài. měi dào chūn tiān, huā quán kāi le, wǔ yán liù sè, měi yī duǒ dōu yòu xiāng yòu měi. rú guǒ qù péng you jiā chī fàn, wǒ men zǒng huì sòng gěi péng you men yī shù huā. wǒ jiā de yuàn zi yī nián sì jì dōu zhòng bù tóng de cài, rú guǒ yǒu kè rén lái jiā lǐ, zǒng néng chī dào zuì xīn xiān de shū cài. wǒ yòu kāi shǐ xiǎng niàn wǒ de jiā xiāng hé jiā rén le!",
                    translation = "Halaman rumahku sangat luas, setengahnya ditanami bunga dan setengahnya ditanami sayur. Setiap musim semi, semua bunga bermekaran warna-warni, setiap kuntumnya harum dan indah. Jika berkunjung makan ke rumah teman, kami selalu membawakan seikat bunga. Halaman rumahku menanam sayuran berbeda sepanjang empat musim, jadi jika ada tamu datang, mereka selalu bisa menikmati sayuran paling segar. Aku mulai merindukan kampung halaman dan keluargaku lagi!",
                    tokens = listOf(
                        WordToken("院子", "yuàn zi", "halaman rumah", "Kosakata sehari-hari"),
                        WordToken("五颜六色", "wǔ yán liù sè", "berwarna-warni", "Chengyu populer"),
                        WordToken("蔬菜", "shū cài", "sayuran", "Kosakata HSK 3: 蔬菜")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_homev_1",
                    questionText = "弟弟养的什么动物让“我”一直很害怕？ (Hewan apa yang dipelihara adik hingga membuat 'aku' selalu takut?)",
                    options = listOf("羊 (Domba)", "马 (Kuda)", "蛇 (Ular)", "鸭 (Bebek)"),
                    correctAnswerIndex = 2,
                    explanation = "Teks menyebutkan: '我的弟弟还养了一条蛇，我一直很害怕'."
                )
            )
        ),

        // Cerita HSK 3 #7: I want to treat you to dinner (我想请你吃饭)
        Story(
            id = "story_treat_you_to_dinner",
            titleHanzi = "我想请你吃饭",
            titlePinyin = "Wǒ Xiǎng Qǐng Nǐ Chīfàn",
            titleTranslation = "Aku Ingin Mengundangmu Makan",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Guru Wang mengundang beberapa muridnya—Lingmei, Dalong, dan Sunan—untuk merayakan Festival Pertengahan Musim Gugur di rumahnya sambil minum teh dan makan kue bulan.",
            coverEmoji = "🥮",
            coverImageRes = R.drawable.cover_story_treat_you_to_dinner,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_treatd_1",
                    hanzi = "铃美：王老师，您好。王老师：铃美，身体好些了吗？铃美：好多了，谢谢您。这是上周的作业。王老师：好的。对了，你这周六有时间吗？铃美：周六……我上午要去图书馆借书，下午没事。怎么了王老师？王老师：这周六是中秋节，我想请你们几个留学生和中国学生去我家里吃饭，一起庆祝中秋节。铃美：那太好了！我一定会去，这还是我第一次在中国过中秋节呢！",
                    pinyin = "Líng měi: Wáng lǎo shī, nín hǎo. Wáng lǎo shī: Líng měi, shēn tǐ hǎo xiē le ma? Líng měi: hǎo duō le, xiè xie nín. zhè shì shàng zhōu de zuò yè. Wáng lǎo shī: hǎo de. duì le, nǐ zhè Zhōu liù yǒu shí jiān ma? Líng měi: Zhōu liù... wǒ shàng wǔ yào qù tú shū guǎn jiè shū, xià wǔ méi shì. zěn me le Wáng lǎo shī? Wáng lǎo shī: zhè Zhōu liù shì Zhōng qiū jié, wǒ xiǎng qǐng nǐ men jǐ gè liú xué shēng hé Zhōng guó xué shēng qù wǒ jiā lǐ chī fàn, yī qǐ qìng zhù Zhōng qiū jié. Líng měi: nà tài hǎo le! wǒ yī dìng huì qù, zhè hái shì wǒ dì yī cì zài Zhōng guó guò Zhōng qiū jié ne!",
                    translation = "Lingmei: Halo, Guru Wang. Guru Wang: Lingmei, apakah badanmu sudah membaik? Lingmei: Sudah jauh lebih baik, terima kasih. Ini PR minggu lalu. Guru Wang: Baik. Oh ya, Sabtu ini kamu ada waktu? Lingmei: Sabtu... pagi aku mau ke perpustakaan meminjam buku, sore tidak ada acara. Ada apa, Guru Wang? Guru Wang: Sabtu ini adalah Festival Pertengahan Musim Gugur, aku ingin mengundang beberapa mahasiswa asing dan mahasiswa Tiongkok makan di rumahku untuk merayakannya bersama. Lingmei: Wah bagus sekali! Aku pasti datang, ini pertama kalinya aku merayakan Festival Pertengahan Musim Gugur di Tiongkok!",
                    tokens = listOf(
                        WordToken("中秋节", "Zhōng qiū jié", "Festival Pertengahan Musim Gugur", "Hari raya tradisional Tiongkok"),
                        WordToken("留学生", "liú xué shēng", "mahasiswa asing", "Kosakata HSK 3"),
                        WordToken("庆祝", "qìng zhù", "merayakan", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_treatd_2",
                    hanzi = "王老师：大龙，这周六是中秋节，我想请你们几个学生去我家里一起吃饭庆祝。铃美已经答应要来了，你呢？有时间吗？大龙：哎呀！王老师，真不好意思，我已经跟朋友约好了。周六上午一起打篮球，下午去看电影，晚上我们一起吃饭。真是不巧。王老师：这样啊，你已经跟朋友约好了，那就没办法了。大龙：下次吧。下次我请大家去我家里，顺便也让大伙尝尝我的手艺。",
                    pinyin = "Wáng lǎo shī: Dà lóng, zhè Zhōu liù shì Zhōng qiū jié, wǒ xiǎng qǐng nǐ men jǐ gè xué shēng qù wǒ jiā lǐ yī qǐ chī fàn qìng zhù. Líng měi yǐ jīng dā ying yào lái le, nǐ ne? yǒu shí jiān ma? Dà lóng: āi yā! Wáng lǎo shī, zhēn bù hǎo yì si, wǒ yǐ jīng gēn péng you yuē hǎo le. Zhōu liù shàng wǔ yī qǐ dǎ lán qiú, xià wǔ qù kàn diàn yǐng, wǎn shang wǒ men yī qǐ chī fàn. zhēn shì bù qiǎo. Wáng lǎo shī: zhè yàng a, nǐ yǐ jīng gēn péng you yuē hǎo le, nà jiù méi bàn fǎ le. Dà lóng: xià cì ba. xià cì wǒ qǐng dà jiā qù wǒ jiā lǐ, shùn biàn yě ràng dà jiā cháng chang wǒ de shǒu yì.",
                    translation = "Guru Wang: Dalong, Sabtu ini Festival Pertengahan Musim Gugur, aku ingin mengundang beberapa murid makan bersama di rumahku. Lingmei sudah setuju datang, bagaimana denganmu? Ada waktu? Dalong: Aduh! Maaf sekali, Guru Wang, aku sudah terlanjur janji dengan teman. Sabtu pagi main basket bersama, sore nonton film, malamnya makan bersama. Sungguh tidak kebetulan. Guru Wang: Begitu ya, karena sudah janji dengan teman, ya tidak apa-apa. Dalong: Lain kali ya. Lain kali aku undang semua ke rumahku, sekalian mencicipi masakanku.",
                    tokens = listOf(
                        WordToken("答应", "dā ying", "menyetujui / berjanji", "Kosakata HSK 3"),
                        WordToken("不巧", "bù qiǎo", "tidak kebetulan / sayang sekali", "Ungkapan percakapan"),
                        WordToken("手艺", "shǒu yì", "keahlian memasak / kerajinan", "Kosakata budaya")
                    )
                ),
                Sentence(
                    id = "s_treatd_3",
                    hanzi = "苏南：王老师好……大龙，铃美，你们也在啊。王老师：苏南，你能来吗？苏南：当然！我一定会去！谢谢您邀请我。铃美：王老师，我周六下午两点半去您家可以吗？王老师：好啊！早点儿来，大家一起喝喝茶，聊聊天。晚上吃了饭我们就吃月饼。铃美：苏南，你打算几点去？苏南：我跟你一样吧，两点半去。",
                    pinyin = "Sūn án: Wáng lǎo shī hǎo... Dà lóng, Líng měi, nǐ men yě zài a. Wáng lǎo shī: Sūn án, nǐ néng lái ma? Sūn án: dāng rán! wǒ yī dìng huì qù! xiè xie nín yāo qǐng wǒ. Líng měi: Wáng lǎo shī, wǒ Zhōu liù xià wǔ liǎng diǎn bàn qù nín jiā kě yǐ ma? Wáng lǎo shī: hǎo a! zǎo diǎnr lái, dà jiā yī qǐ hē he chá, liáo liao tiān. wǎn shang chī le fàn wǒ men jiù chī yuè bǐng. Líng měi: Sūn án, nǐ dǎ suàn jǐ diǎn qù? Sūn án: wǒ gēn nǐ yī yàng ba, liǎng diǎn bàn qù.",
                    translation = "Sunan: Halo Guru Wang... Dalong, Lingmei, kalian juga di sini. Guru Wang: Sunan, kamu bisa datang? Sunan: Tentu saja! Aku pasti datang! Terima kasih sudah mengundangku. Lingmei: Guru Wang, bolehkah aku datang Sabtu jam setengah tiga sore? Guru Wang: Boleh! Datang lebih awal ya, kita minum teh dan mengobrol bersama. Setelah makan malam kita makan kue bulan. Lingmei: Sunan, kamu rencana pergi jam berapa? Sunan: Sama sepertimu saja, jam setengah tiga.",
                    tokens = listOf(
                        WordToken("邀请", "yāo qǐng", "mengundang", "Kosakata HSK 3: 邀请"),
                        WordToken("聊天", "liáo tiān", "mengobrol", "Kosakata HSK 3: 聊天"),
                        WordToken("月饼", "yuè bǐng", "kue bulan", "Makanan khas Mid-Autumn")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_treatd_1",
                    questionText = "谁因为跟朋友先约好了，周六不能去王老师家？ (Siapa yang tidak bisa datang ke rumah Guru Wang hari Sabtu karena sudah janji dengan teman?)",
                    options = listOf("铃美 (Lingmei)", "大龙 (Dalong)", "苏南 (Sunan)", "王老师 (Guru Wang)"),
                    correctAnswerIndex = 1,
                    explanation = "Dalong sudah punya janji main basket, menonton film, dan makan bersama temannya pada hari Sabtu."
                )
            )
        ),

        // Cerita HSK 3 #8: Long time no see (好久不见)
        Story(
            id = "story_long_time_no_see_hsk3",
            titleHanzi = "好久不见",
            titlePinyin = "Hǎojiǔ Bùjiàn",
            titleTranslation = "Lama Tidak Berjumpa",
            level = "HSK 3",
            category = "Kehidupan di Tiongkok",
            description = "Setelah liburan musim dingin berakhir, Lingmei bertemu kembali dengan Dalong dan Wu Xiaomi di kampus, saling menanyakan kabar liburan, cuaca, dan janjian makan hotpot.",
            coverEmoji = "👋",
            coverImageRes = R.drawable.cover_story_long_time_no_see_hsk3,
            estimatedReadMinutes = 2,
            sentences = listOf(
                Sentence(
                    id = "s_ltns_1",
                    hanzi = "铃美：大龙，真巧，你也在这儿啊！你寒假过得怎么样？大龙：挺好的。听说你回日本过寒假了？铃美：是啊，回去看看我爸妈。大龙：你爸妈身体怎么样？铃美：他们身体都很好，谢谢。对了，你去哪儿啊？大龙：我正要去食堂吃饭呢。你吃了吗？铃美：吃了，刚吃完。食堂新开了家炒菜馆，味道还不错。你吃过吗？大龙：还没呢，那我也去试试。行，走了。改天再聊。",
                    pinyin = "Líng měi: Dà lóng, zhēn qiǎo, nǐ yě zài zhèr a! nǐ hán jià guò de zěn me yàng? Dà lóng: tǐng hǎo de. tīng shuō nǐ huí Rì běn guò hán jià le? Líng měi: shì a, huí qù kàn kan wǒ bà mā. Dà lóng: nǐ bà mā shēn tǐ zěn me yàng? Líng měi: tā men shēn tǐ dōu hěn hǎo, xiè xie. duì le, nǐ qù nǎr a? Dà lóng: wǒ zhèng yào qù shí táng chī fàn ne. nǐ chī le ma? Líng měi: chī le, gāng chī wán. shí táng xīn kāi le jiā chǎo cài guǎn, wèi dào hái bù cuò. nǐ chī guò ma? Dà lóng: hái méi ne, nà wǒ yě qù shì shi. xíng, zǒu le. gǎi tiān zài liáo.",
                    translation = "Lingmei: Dalong, kebetulan sekali kamu juga di sini! Bagaimana liburan musim dinginmu? Dalong: Lumayan bagus. Kudengar kamu pulang ke Jepang untuk liburan musim dingin? Lingmei: Iya, pulang menjenguk ayah dan ibuku. Dalong: Bagaimana kesehatan mereka? Lingmei: Mereka sehat semua, terima kasih. Oh ya, kamu mau ke mana? Dalong: Aku baru mau ke kantin makan. Kamu sudah makan? Lingmei: Sudah, baru selesai. Di kantin baru buka kedai tumisan, rasanya lumayan enak. Sudah coba? Dalong: Belum, kalau begitu aku coba juga. Oke, aku jalan dulu. Kapan-kapan ngobrol lagi.",
                    tokens = listOf(
                        WordToken("寒假", "hán jià", "liburan musim dingin", "Kosakata sekolah"),
                        WordToken("食堂", "shí táng", "kantin", "Kosakata kampus"),
                        WordToken("改天", "gǎi tiān", "lain hari / kapan-kapan", "Ungkapan percakapan")
                    )
                ),
                Sentence(
                    id = "s_ltns_2",
                    hanzi = "吴小咪：铃美，好久不见啊。铃美：是啊，小咪，好久不见了。你寒假去哪儿了？吴小咪：我们一直在家，哪儿也没去，天气太冷了。我看天气预报说后天还要下雨呢，会更冷。铃美：你吃午饭了吗？没吃的话你就先去吃饭吧。吴小咪：我吃了。对了，你晚上有事吗？铃美：没有，怎么了？吴小咪：那来我们家吃火锅吧。铃美：好啊，那我先去上课，我们晚上见。",
                    pinyin = "Wú Xiǎo mī: Líng měi, hǎo jiǔ bù jiàn a. Líng měi: shì a, Xiǎo mī, hǎo jiǔ bù jiàn le. nǐ hán jià qù nǎr le? Wú Xiǎo mī: wǒ men yī zhí zài jiā, nǎr yě méi qù, tiān qì tài lěng le. wǒ kàn tiān qì yù bào shuō hòu tiān hái yào xià yǔ ne, huì gèng lěng. Líng měi: nǐ chī wǔ fàn le ma? méi chī de huà nǐ jiù xiān qù chī fàn ba. Wú Xiǎo mī: wǒ chī le. duì le, nǐ wǎn shang yǒu shì ma? Líng měi: méi yǒu, zěn me le? Wú Xiǎo mī: nà lái wǒ men jiā chī huǒ guō ba. Líng měi: hǎo a, nà wǒ xiān qù shàng kè, wǒ men wǎn shang jiàn.",
                    translation = "Wu Xiaomi: Lingmei, lama tidak bertemu! Lingmei: Iya, Xiaomi, lama sekali tidak jumpa. Liburan musim dingin kamu pergi ke mana? Wu Xiaomi: Kami di rumah terus, tidak ke mana-mana, cuacanya terlalu dingin. Aku lihat ramalan cuaca katanya lusa bakal hujan lagi, jadi makin dingin. Lingmei: Kamu sudah makan siang? Kalau belum, makan dulu sana. Wu Xiaomi: Sudah. Oh ya, malam ini kamu ada acara? Lingmei: Tidak ada, kenapa? Wu Xiaomi: Kalau begitu datang ke rumah kami makan hotpot yuk. Lingmei: Oke! Aku masuk kelas dulu ya, sampai jumpa nanti malam.",
                    tokens = listOf(
                        WordToken("天气预报", "tiān qì yù bào", "ramalan cuaca", "Kosakata HSK 3"),
                        WordToken("火锅", "huǒ guō", "hotpot", "Kuliner Tiongkok"),
                        WordToken("如果……的话", "rú guǒ ... de huà", "jika / kalau", "Pola kalimat HSK 3")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_ltns_1",
                    questionText = "吴小咪邀请铃美晚上做什么？ (Wu Xiaomi mengajak Lingmei melakukan apa malam ini?)",
                    options = listOf(
                        "去食堂吃炒菜 (Makan tumisan di kantin)",
                        "去她家吃火锅 (Makan hotpot di rumahnya)",
                        "去日本旅游 (Berwisata ke Jepang)",
                        "一起去上课 (Masuk kelas bersama)"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Wu Xiaomi berkata: '那来我们家吃火锅吧'."
                )
            )
        ),

        // Cerita HSK 3 #9: How was yesterday's game? (昨天的比赛怎么样？)
        Story(
            id = "story_how_was_yesterdays_game",
            titleHanzi = "昨天的比赛怎么样？",
            titlePinyin = "Zuótiān de Bǐsài Zěnmeyàng?",
            titleTranslation = "Bagaimana Pertandingan Kemarin?",
            level = "HSK 3",
            category = "Olahraga & Percakapan",
            description = "Dalong yang ketiduran di tengah pertandingan sepak bola bertanya pada Wu Xiaoyu soal jalannya laga seru Brasil melawan Argentina, lalu janjian menonton semifinal Italia vs Jerman di bar.",
            coverEmoji = "⚽",
            coverImageRes = R.drawable.cover_story_how_was_yesterdays_game,
            estimatedReadMinutes = 3,
            sentences = listOf(
                Sentence(
                    id = "s_yestgame_1",
                    hanzi = "大龙：昨天的足球比赛你看了吗？吴小宇：看了。昨天晚上我和我哥哥一起看到凌晨两点才睡。大龙：哪个队赢了？吴小宇：你没看吗？大龙：别提了，我昨天太累了，看到一半就睡着了。吴小宇：那太可惜了。下半场精彩得不得了，你猜猜谁赢了？",
                    pinyin = "Dà lóng: zuó tiān de zú qiú bǐ sài nǐ kàn le ma? Wú Xiǎo yǔ: kàn le. zuó tiān wǎn shang wǒ hé wǒ gē ge yī qǐ kàn dào líng chén liǎng diǎn cái shuì. Dà lóng: nǎ gè duì yíng le? Wú Xiǎo yǔ: nǐ méi kàn ma? Dà lóng: bié tí le, wǒ zuó tiān tài lèi le, kàn dào yī bàn jiù shuì zháo le. Wú Xiǎo yǔ: nà tài kě xī le. xià bàn chǎng jīng cǎi de bù dé liǎo, nǐ cāi cai shéi yíng le?",
                    translation = "Dalong: Kamu nonton pertandingan sepak bola kemarin? Wu Xiaoyu: Nonton. Semalam aku dan kakakku menonton sampai jam dua dini hari baru tidur. Dalong: Tim mana yang menang? Wu Xiaoyu: Kamu tidak nonton? Dalong: Jangan ditanya, kemarin aku terlalu lelah, baru nonton setengah sudah ketiduran. Wu Xiaoyu: Sayang sekali. Babak kedua seru luar biasa, coba tebak siapa yang menang?",
                    tokens = listOf(
                        WordToken("比赛", "bǐ sài", "pertandingan", "Kosakata HSK 3: 比赛 (bǐ sài)"),
                        WordToken("睡着", "shuì zháo", "tertidur", "Komplemen hasil"),
                        WordToken("精彩", "jīng cǎi", "seru / memukau", "Kosakata HSK 3")
                    )
                ),
                Sentence(
                    id = "s_yestgame_2",
                    hanzi = "吴小宇：下半场的时候，阿根廷队踢进了一个球，比分变成了1比1。巴西队后来犯规了，阿根廷队得到一次点球的机会。大龙：踢进了吗？吴小宇：当然没进。在比赛还有三分钟就要结束的时候，巴西队又进了一球。最后2比1巴西队有惊无险地赢了。大龙：巴西队最后那一球是谁踢进的？吴小宇：是你喜欢的那个巴西球星。大龙：内马尔？没看到真是太可惜了。吴小宇：没关系，一会儿下午有重播。",
                    pinyin = "Wú Xiǎo yǔ: xià bàn chǎng de shí hou, Ā gēn tíng duì tī jìn le yī gè qiú, bǐ fēn biàn chéng le 1 bǐ 1. Bā xī duì hòu lái fàn guī le, Ā gēn tíng duì dé dào yī cì diǎn qiú de jī huì. Dà lóng: tī jìn le ma? Wú Xiǎo yǔ: dāng rán méi jìn. zài bǐ sài hái yǒu sān fēn zhōng jiù yào jié shù de shí hou, Bā xī duì yòu jìn le yī qiú. zuì hòu 2 bǐ 1 Bā xī duì yǒu jīng wú xiǎn de yíng le. Dà lóng: Bā xī duì zuì hòu nà yī qiú shì shéi tī jìn de? Wú Xiǎo yǔ: shì nǐ xǐ huan de nà gè Bā xī qiú xīng. Dà lóng: Nèi mǎ ěr? méi kàn dào zhēn shì tài kě xī le. Wú Xiǎo yǔ: méi guān xi, yī huìr xià wǔ yǒu chóng bō.",
                    translation = "Wu Xiaoyu: Di babak kedua, tim Argentina mencetak satu gol sehingga skor menjadi 1-1. Tim Brasil kemudian melakukan pelanggaran, dan Argentina mendapat peluang penalti. Dalong: Masuk tidak? Wu Xiaoyu: Tentu saja tidak masuk. Saat pertandingan tinggal tiga menit lagi berakhir, tim Brasil mencetak satu gol lagi. Akhirnya Brasil menang tipis 2-1 dengan penuh ketegangan. Dalong: Siapa yang mencetak gol terakhir Brasil? Wu Xiaoyu: Bintang sepak bola Brasil favoritmu. Dalong: Neymar? Sayang sekali aku tidak melihatnya. Wu Xiaoyu: Tidak apa-apa, nanti sore ada siaran ulangnya.",
                    tokens = listOf(
                        WordToken("点球", "diǎn qiú", "tendangan penalti", "Istilah sepak bola"),
                        WordToken("结束", "jié shù", "berakhir / selesai", "Kosakata HSK 3: 结束"),
                        WordToken("重播", "chóng bō", "siaran ulang", "Istilah televisi")
                    )
                ),
                Sentence(
                    id = "s_yestgame_3",
                    hanzi = "大龙：对了，今天晚上是哪个队对哪个队？吴小宇：今天晚上是意大利对德国，半决赛。大龙：你要在哪儿看比赛？家里吗？吴小宇：我和苏南说好了去酒吧看，我姐姐也一起去。你要来吗？大龙：好啊，我们一边喝啤酒一边看比赛。",
                    pinyin = "Dà lóng: duì le, jīn tiān wǎn shang shì nǎ gè duì duì nǎ gè duì? Wú Xiǎo yǔ: jīn tiān wǎn shang shì Yì dà lì duì Dé guó, bàn jué sài. Dà lóng: nǐ yào zài nǎr kàn bǐ sài? jiā lǐ ma? Wú Xiǎo yǔ: wǒ hé Sūn án shuō hǎo le qù jiǔ bā kàn, wǒ jiě jie yě yī qǐ qù. nǐ yào lái ma? Dà lóng: hǎo a, wǒ men yī biān hē pí jiǔ yī biān kàn bǐ sài.",
                    translation = "Dalong: Oh ya, malam ini tim mana melawan tim mana? Wu Xiaoyu: Malam ini Italia melawan Jerman, babak semifinal. Dalong: Kamu mau nonton di mana? Di rumah? Wu Xiaoyu: Aku dan Sunan sudah sepakat nonton di bar, kakak perempuanku juga ikut. Kamu mau ikut? Dalong: Oke deh, kita nonton pertandingan sambil minum bir.",
                    tokens = listOf(
                        WordToken("半决赛", "bàn jué sài", "semifinal", "Istilah olahraga"),
                        WordToken("酒吧", "jiǔ bā", "bar", "Tempat hiburan"),
                        WordToken("啤酒", "pí jiǔ", "bir", "Kosakata HSK 3: 啤酒")
                    )
                )
            ),
            questions = listOf(
                StoryQuestion(
                    id = "q_yestgame_1",
                    questionText = "昨天巴西队和阿根廷队的比赛，最后比分是多少？ (Berapa skor akhir pertandingan Brasil vs Argentina kemarin?)",
                    options = listOf("1比1", "2比1，巴西队赢了 (2-1, Brasil menang)", "2比1，阿根廷队赢了 (2-1, Argentina menang)", "0比0"),
                    correctAnswerIndex = 1,
                    explanation = "Wu Xiaoyu berkata: '最后2比1巴西队有惊无险地赢了'."
                )
            )
        )
    )
}
