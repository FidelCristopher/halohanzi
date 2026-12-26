package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 127 (New HSK 5) — Stage 1: 抽, 促使, 动人, 挥
val bab127Stage1Part1Exercises = listOf(
    Exercise(
        id = "u127_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽",
        targetPinyin = "chōu",
        targetTranslation = "menarik / menyisihkan",
        correctAnswer = "menarik / menyisihkan",
        audioToSpeak = "抽",
        pictureOptions = listOf(
            PictureOption("u127_s1_p1_q1_o_1", "menarik / menyisihkan", "", R.drawable.art_time_clock, true),
            PictureOption("u127_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u127_s1_p1_q1_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u127_s1_p1_q1_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u127_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        targetTranslation = "mendorong / memicu",
        correctAnswer = "mendorong / memicu",
        audioToSpeak = "促使",
        pictureOptions = listOf(
            PictureOption("u127_s1_p1_q2_o_1", "mendorong / memicu", "", R.drawable.art_gram_future, true),
            PictureOption("u127_s1_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u127_s1_p1_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u127_s1_p1_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u127_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s1_p1_q3_1", "抽", "chōu", "menarik / menyisihkan"),
            MatchPairItem("u127_s1_p1_q3_2", "促使", "cùshǐ", "mendorong / memicu"),
            MatchPairItem("u127_s1_p1_q3_3", "抽空", "chōukòng", "meluangkan waktu"),
            MatchPairItem("u127_s1_p1_q3_4", "进步", "jìnbù", "kemajuan")
        )
    ),

    Exercise(
        id = "u127_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik / menyisihkan",
        sentenceWithBlank = "抽 (________)",
        targetHanzi = "抽",
        targetPinyin = "chōu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "抽"
    ),

    Exercise(
        id = "u127_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong / memicu",
        sentenceWithBlank = "促使 (________)",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        correctAnswer = "cushi",
        keyboardKeys = listOf("c", "u", "s", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "促使"
    ),

    Exercise(
        id = "u127_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 再 忙 我 每天 也 会 抽 半 小时 锻炼 身体",
        targetPinyin = "Gōngzuò zài máng wǒ měitiān yě huì chōu bàn xiǎoshí duànliàn shēntǐ",
        targetTranslation = "Sesibuk apa pun kerja, setiap hari saya tetap menyisihkan setengah jam untuk berolahraga.",
        options = listOf(
            "Sesibuk apa pun kerja, setiap hari saya tetap menyisihkan setengah jam untuk berolahraga.",
            "Sejauh apa pun perjalanan, setiap akhir pekan saya tetap menelepon orang tua di rumah.",
            "Sedingin apa pun pagi ini, para pelari tetap berkumpul di pintu gerbang taman.",
            "Sebanyak apa pun tugas kuliah, ia tetap menyelesaikannya dengan rapi tepat waktu."
        ),
        correctAnswer = "Sesibuk apa pun kerja, setiap hari saya tetap menyisihkan setengah jam untuk berolahraga.",
        audioToSpeak = "工作再忙我每天也会抽半小时锻炼身体。"
    ),

    Exercise(
        id = "u127_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "良性 的 团队 竞争 促使 每 位 队员 不断 突破 自我",
        targetPinyin = "Liángxìng de tuánduì jìngzhēng cùshǐ měi wèi duìyuán búduàn tūpò zìwǒ",
        targetTranslation = "Persaingan tim yang sehat mendorong setiap anggota terus melampaui batas diri.",
        options = listOf(
            "Persaingan tim yang sehat mendorong setiap anggota terus melampaui batas diri.",
            "Pelatihan fisik yang teratur membantu atlet menjaga daya tahan saat bertanding.",
            "Dukungan penonton di stadion menambah semangat para pemain di lapangan.",
            "Istirahat cukup setelah lomba mempercepat pemulihan tenaga seluruh atlet."
        ),
        correctAnswer = "Persaingan tim yang sehat mendorong setiap anggota terus melampaui batas diri.",
        audioToSpeak = "良性的团队竞争促使每位队员不断突破自我。"
    ),

    Exercise(
        id = "u127_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "对 体育 的 热爱 促使 他 坚持 晨跑 了 整整 五 年",
        targetPinyin = "Duì tǐyù de rè'ài cùshǐ tā jiānchí chénpǎo le zhěngzhěng wǔ nián",
        targetTranslation = "Kecintaan pada olahraga mendorongnya tekun lari pagi selama lima tahun penuh.",
        sentenceWithBlank = "Kecintaan pada olahraga ________ tekun lari pagi selama lima tahun penuh.",
        options = listOf("mendorongnya", "menggelengnya", "membungkuknya", "menabraknya"),
        correctAnswer = "mendorongnya",
        audioToSpeak = "对体育的热爱促使他坚持晨跑了整整五年。"
    ),

    Exercise(
        id = "u127_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia mengambil selembar tisu dari dalam kotak untuk menyeka keringat.",
        targetHanzi = "他 从 盒 里 抽 出 一 张 纸巾",
        targetPinyin = "Tā cóng hé lǐ chōu chū yì zhāng zhǐjīn",
        wordChips = listOf("他:Tā", "从:cóng", "盒:hé", "里:lǐ", "抽:chōu", "出:chū", "一:yì", "张:zhāng", "纸巾:zhǐjīn"),
        correctAnswer = "他,从,盒,里,抽,出,一,张,纸巾",
        illustrationRes = 0,
        audioToSpeak = "他从盒里抽出一张纸巾。"
    ),

    Exercise(
        id = "u127_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman berharga ini mendorong saya mengubah gaya hidup menjadi lebih sehat.",
        targetHanzi = "这次 经历 促使 我 坚持 运动",
        targetPinyin = "Zhècì jīnglì cùshǐ wǒ jiānchí yùndòng",
        wordChips = listOf("这次:Zhècì", "经历:jīnglì", "促使:cùshǐ", "我:wǒ", "坚持:jiānchí", "运动:yùndòng"),
        correctAnswer = "这次,经历,促使,我,坚持,运动",
        audioToSpeak = "这次经历促使我坚持运动。"
    )
)

val bab127Stage1Part2Exercises = listOf(
    Exercise(
        id = "u127_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        targetTranslation = "menyentuh hati",
        correctAnswer = "menyentuh hati",
        audioToSpeak = "动人",
        pictureOptions = listOf(
            PictureOption("u127_s1_p2_q1_o_1", "menyentuh hati", "", R.drawable.art_rel_care, true),
            PictureOption("u127_s1_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u127_s1_p2_q1_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u127_s1_p2_q1_o_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),

    Exercise(
        id = "u127_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挥",
        targetPinyin = "huī",
        targetTranslation = "melambaikan",
        correctAnswer = "melambaikan",
        audioToSpeak = "挥",
        pictureOptions = listOf(
            PictureOption("u127_s1_p2_q2_o_1", "melambaikan", "", R.drawable.art_two_friends, true),
            PictureOption("u127_s1_p2_q2_o_2", "membungkuk", "", R.drawable.art_etq_bow, false),
            PictureOption("u127_s1_p2_q2_o_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u127_s1_p2_q2_o_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u127_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s1_p2_q3_1", "动人", "dòngrén", "menyentuh hati"),
            MatchPairItem("u127_s1_p2_q3_2", "挥", "huī", "melambaikan"),
            MatchPairItem("u127_s1_p2_q3_3", "旋律", "xuánlǜ", "melodi"),
            MatchPairItem("u127_s1_p2_q3_4", "挥手", "huīshǒu", "melambaikan tangan")
        )
    ),

    Exercise(
        id = "u127_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh hati",
        sentenceWithBlank = "动人 (________)",
        targetHanzi = "动人",
        targetPinyin = "dòngrén",
        correctAnswer = "dongren",
        keyboardKeys = listOf("d", "o", "n", "g", "r", "e", "a", "i", "u", "b", "h", "j"),
        audioToSpeak = "动人"
    ),

    Exercise(
        id = "u127_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambaikan",
        sentenceWithBlank = "挥 (________)",
        targetHanzi = "挥",
        targetPinyin = "huī",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "挥"
    ),

    Exercise(
        id = "u127_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动场 上 队员 们 互相 扶持 的 画面 十分 动人",
        targetPinyin = "Yùndòngchǎng shang duìyuán men hùxiāng fúchí de huàmiàn shífēn dòngrén",
        targetTranslation = "Pemandangan para anggota tim saling menopang di lapangan olahraga sungguh menyentuh hati.",
        options = listOf(
            "Pemandangan para anggota tim saling menopang di lapangan olahraga sungguh menyentuh hati.",
            "Suasana pembukaan festival olahraga di stadion utama sungguh meriah sekali.",
            "Jadwal latihan mingguan di pusat kebugaran kota sungguh padat dan teratur.",
            "Fasilitas lintasan lari baru di kampus selatan sungguh nyaman digunakan."
        ),
        correctAnswer = "Pemandangan para anggota tim saling menopang di lapangan olahraga sungguh menyentuh hati.",
        audioToSpeak = "运动场上队员们互相扶持的画面十分动人。"
    ),

    Exercise(
        id = "u127_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冲过 终点线 那 一 刻 她 激动 地 向 观众 挥 手 致意",
        targetPinyin = "Chōngguò zhōngdiǎnxiàn nà yí kè tā jīdòng de xiàng guānzhòng huī shǒu zhìyì",
        targetTranslation = "Saat melintasi garis finis, ia dengan penuh haru melambaikan tangan menyapa penonton.",
        options = listOf(
            "Saat melintasi garis finis, ia dengan penuh haru melambaikan tangan menyapa penonton.",
            "Saat peluit mulai ditiup, seluruh pelari segera melesat meninggalkan garis start.",
            "Saat upacara penyerahan medali, lagu kebangsaan berkumandang di seluruh stadion.",
            "Saat sesi pemanasan pagi, pelatih mencontohkan gerakan peregangan lengan dan kaki."
        ),
        correctAnswer = "Saat melintasi garis finis, ia dengan penuh haru melambaikan tangan menyapa penonton.",
        audioToSpeak = "冲过终点线那一刻她激动地向观众挥手致意。"
    ),

    Exercise(
        id = "u127_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "列车 缓缓 启动 站台 上 的 亲友 们 挥 着 手 告别",
        targetPinyin = "Lièchē huǎnhuǎn qǐdòng zhàntái shang de qīnyǒu men huī zhe shǒu gàobié",
        targetTranslation = "Kereta perlahan berangkat, kerabat di peron melambaikan tangan berpamitan.",
        sentenceWithBlank = "Kereta perlahan berangkat, kerabat di peron ________ tangan berpamitan.",
        options = listOf("melambaikan", "menggelengkan", "menabrakkan", "menggulingkan"),
        correctAnswer = "melambaikan",
        audioToSpeak = "列车缓缓启动站台上的亲友们挥着手告别。"
    ),

    Exercise(
        id = "u127_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah perjuangan atlet muda yang pantang menyerah itu sangat menyentuh hati.",
        targetHanzi = "这个 励志 故事 非常 动人",
        targetPinyin = "Zhège lìzhì gùshi fēicháng dòngrén",
        wordChips = listOf("这个:Zhège", "励志:lìzhì", "故事:gùshi", "非常:fēicháng", "动人:dòngrén"),
        correctAnswer = "这个,励志,故事,非常,动人",
        illustrationRes = 0,
        audioToSpeak = "这个励志故事非常动人。"
    ),

    Exercise(
        id = "u127_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penonton di tribun melambaikan bendera kecil memberi semangat.",
        targetHanzi = "观众 挥 着 彩旗 为 队员 加油",
        targetPinyin = "Guānzhòng huī zhe cǎiqí wèi duìyuán jiāyóu",
        wordChips = listOf("观众:Guānzhòng", "挥:huī", "着:zhe", "彩旗:cǎiqí", "为:wèi", "队员:duìyuán", "加油:jiāyóu"),
        correctAnswer = "观众,挥,着,彩旗,为,队员,加油",
        audioToSpeak = "观众挥着彩旗为队员加油。"
    )
)
