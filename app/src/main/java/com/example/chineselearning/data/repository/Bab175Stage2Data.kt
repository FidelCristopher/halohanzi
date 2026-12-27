package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage2Part1Exercises = listOf(
    Exercise(
        id = "u175_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        targetTranslation = "mengabaikan",
        correctAnswer = "mengabaikan",
        audioToSpeak = "忽视",
        pictureOptions = listOf(
            PictureOption("u175_s2_p1_opt1_1", "mengabaikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u175_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u175_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        targetTranslation = "luar ruangan / alam terbuka",
        correctAnswer = "luar ruangan / alam terbuka",
        audioToSpeak = "户外",
        pictureOptions = listOf(
            PictureOption("u175_s2_p1_opt2_1", "luar ruangan / alam terbuka", "", R.drawable.art_nature_bird, true),
            PictureOption("u175_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u175_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s2_p1_m3_1", "忽视", "hūshì", "mengabaikan"),
            MatchPairItem("u175_s2_p1_m3_2", "户外", "hùwài", "luar ruangan / alam terbuka"),
            MatchPairItem("u175_s2_p1_m3_3", "汇率", "huìlǜ", "nilai tukar / kurs"),
            MatchPairItem("u175_s2_p1_m3_4", "交换", "jiāohuàn", "bertukar")
        )
    ),

    Exercise(
        id = "u175_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengabaikan",
        sentenceWithBlank = "忽视 (________)",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        correctAnswer = "hushi",
        keyboardKeys = listOf("h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "忽视"
    ),

    Exercise(
        id = "u175_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar ruangan / alam terbuka",
        sentenceWithBlank = "户外 (________)",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        correctAnswer = "huwai",
        keyboardKeys = listOf("h", "u", "w", "a", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "户外"
    ),

    Exercise(
        id = "u175_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 旅游 时 ， 千万 不要 忽视 安全 问题 。",
        targetPinyin = "Chūmén lǚyóu shí , qiānwàn búyào hūshì ānquán wèntí .",
        targetTranslation = "Saat bepergian berwisata, jangan sekali-kali mengabaikan masalah keamanan.",
        correctAnswer = "Saat bepergian berwisata, jangan sekali-kali mengabaikan masalah keamanan.",
        audioToSpeak = "出门旅游时，千万不要忽视安全问题。",
        options = listOf(
            "Saat bepergian berwisata, jangan sekali-kali mengabaikan masalah keamanan.",
            "Akhir pekan kami suka melakukan kegiatan luar ruangan di pegunungan.",
            "Sebelum menukar uang, cek dulu nilai tukar hari ini.",
            "Kedua siswa itu bertukar kontak setelah acara selesai."
        )
    ),

    Exercise(
        id = "u175_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 天气 很好 ， 非常 适合 进行 户外 活动 。",
        targetPinyin = "Zhōumò tiānqì hěnhǎo , fēicháng shìhé jìnxíng hùwài huódòng .",
        targetTranslation = "Cuaca akhir pekan sangat bagus, sangat cocok untuk kegiatan luar ruangan.",
        correctAnswer = "Cuaca akhir pekan sangat bagus, sangat cocok untuk kegiatan luar ruangan.",
        illustrationRes = 0,
        audioToSpeak = "周末天气很好，非常适合进行户外活动。",
        options = listOf(
            "Cuaca akhir pekan sangat bagus, sangat cocok untuk kegiatan luar ruangan.",
            "Jangan mengabaikan detail kecil saat menyiapkan dokumen perjalanan.",
            "Nilai tukar mata uang minggu ini cukup stabil.",
            "Mereka bertukar pandangan tentang budaya masing-masing."
        )
    ),

    Exercise(
        id = "u175_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sesibuk apa pun bekerja, tidak boleh mengabaikan kesehatan tubuh.",
        targetHanzi = "工作 再 忙 ， 也 不能 忽视 身体 健康 。",
        targetPinyin = "Gōngzuò zài máng , yě bùnéng hūshì shēntǐ jiànkāng .",
        wordChips = listOf("工作:Gōngzuò", "再:zài", "忙:máng", "，:,", "也:yě", "不能:bùnéng", "忽视:hūshì", "身体:shēntǐ", "健康:jiànkāng", "。:."),
        correctAnswer = "工作,再,忙,，,也,不能,忽视,身体,健康,。",
        illustrationRes = 0,
        audioToSpeak = "工作再忙，也不能忽视身体健康。"
    ),

    Exercise(
        id = "u175_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia biasanya suka olahraga luar ruangan seperti mendaki dan berkemah.",
        targetHanzi = "他 平时 喜欢 徒步 和 露营 等 户外 运动 。",
        targetPinyin = "Tā píngshí xǐhuan túbù hé lùyíng děng hùwài yùndòng .",
        wordChips = listOf("他:Tā", "平时:píngshí", "喜欢:xǐhuan", "徒步:túbù", "和:hé", "露营:lùyíng", "等:děng", "户外:hùwài", "运动:yùndòng", "。:."),
        correctAnswer = "他,平时,喜欢,徒步,和,露营,等,户外,运动,。",
        audioToSpeak = "他平时喜欢徒步和露营等户外运动。"
    ),

    Exercise(
        id = "u175_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Detail ini sangat mudah diabaikan oleh semua orang.",
        targetHanzi = "这 个 细节 很 容易 被 大家 忽视 。",
        targetPinyin = "Zhè ge xìjié hěn róngyì bèi dàjiā hūshì .",
        wordChips = listOf("这:Zhè", "个:ge", "细节:xìjié", "很:hěn", "容易:róngyì", "被:bèi", "大家:dàjiā", "忽视:hūshì", "。:."),
        correctAnswer = "这,个,细节,很,容易,被,大家,忽视,。",
        audioToSpeak = "这个细节很容易被大家忽视。"
    )
)

val bab175Stage2Part2Exercises = listOf(
    Exercise(
        id = "u175_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇率",
        targetPinyin = "huìlǜ",
        targetTranslation = "nilai tukar / kurs",
        correctAnswer = "nilai tukar / kurs",
        audioToSpeak = "汇率",
        pictureOptions = listOf(
            PictureOption("u175_s2_p2_opt1_1", "nilai tukar / kurs", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u175_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u175_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        targetTranslation = "bertukar",
        correctAnswer = "bertukar",
        audioToSpeak = "交换",
        pictureOptions = listOf(
            PictureOption("u175_s2_p2_opt2_1", "bertukar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u175_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u175_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s2_p2_m3_1", "忽视", "hūshì", "mengabaikan"),
            MatchPairItem("u175_s2_p2_m3_2", "户外", "hùwài", "luar ruangan / alam terbuka"),
            MatchPairItem("u175_s2_p2_m3_3", "汇率", "huìlǜ", "nilai tukar / kurs"),
            MatchPairItem("u175_s2_p2_m3_4", "交换", "jiāohuàn", "bertukar")
        )
    ),

    Exercise(
        id = "u175_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai tukar / kurs",
        sentenceWithBlank = "汇率 (________)",
        targetHanzi = "汇率",
        targetPinyin = "huìlǜ",
        correctAnswer = "huilv",
        keyboardKeys = listOf("h", "u", "i", "l", "v", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "汇率"
    ),

    Exercise(
        id = "u175_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertukar",
        sentenceWithBlank = "交换 (________)",
        targetHanzi = "交换",
        targetPinyin = "jiāohuàn",
        correctAnswer = "jiaohuan",
        keyboardKeys = listOf("j", "i", "a", "o", "h", "u", "n", "e", "g", "s", "t", "l"),
        audioToSpeak = "交换"
    ),

    Exercise(
        id = "u175_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 汇率 波动 比较 大 ， 换钱 前 先 查 一下 。",
        targetPinyin = "Zuìjìn huìlǜ bōdòng bǐjiào dà , huànqián qián xiān chá yíxià .",
        targetTranslation = "Akhir-akhir ini kurs berfluktuasi cukup besar, cek dulu sebelum menukar uang.",
        correctAnswer = "Akhir-akhir ini kurs berfluktuasi cukup besar, cek dulu sebelum menukar uang.",
        audioToSpeak = "最近汇率波动比较大，换钱前先查一下。",
        options = listOf(
            "Akhir-akhir ini kurs berfluktuasi cukup besar, cek dulu sebelum menukar uang.",
            "Kami saling bertukar hadiah sebagai kenang-kenangan.",
            "Jangan abaikan peringatan cuaca di kawasan wisata.",
            "Anak-anak senang bermain di luar ruangan."
        )
    ),

    Exercise(
        id = "u175_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会议 结束 后 ， 大家 互相 交换 了 联系 方式 。",
        targetPinyin = "Huìyì jiéshù hòu , dàjiā hùxiāng jiāohuàn le liánxì fāngshì .",
        targetTranslation = "Setelah rapat selesai, semua orang saling bertukar informasi kontak.",
        correctAnswer = "Setelah rapat selesai, semua orang saling bertukar informasi kontak.",
        illustrationRes = 0,
        audioToSpeak = "会议结束后，大家互相交换了联系方式。",
        options = listOf(
            "Setelah rapat selesai, semua orang saling bertukar informasi kontak.",
            "Kurs di bank biasanya lebih bagus daripada di bandara.",
            "Faktor budaya tidak boleh diabaikan dalam bisnis global.",
            "Perlengkapan luar ruangan ini ringan dan tahan air."
        )
    ),

    Exercise(
        id = "u175_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, berapa kurs dolar AS ke RMB hari ini?",
        targetHanzi = "请问 今天 美元 换 人民币 的 汇率 是 多少 ？",
        targetPinyin = "Qǐngwèn jīntiān Měiyuán huàn rénmínbì de huìlǜ shì duōshao ?",
        wordChips = listOf("请问:Qǐngwèn", "今天:jīntiān", "美元:Měiyuán", "换:huàn", "人民币:rénmínbì", "的:de", "汇率:huìlǜ", "是:shì", "多少:duōshao", "？:?"),
        correctAnswer = "请问,今天,美元,换,人民币,的,汇率,是,多少,？",
        illustrationRes = 0,
        audioToSpeak = "请问今天美元换人民币的汇率是多少？"
    ),

    Exercise(
        id = "u175_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semester depan saya ingin mendaftar menjadi mahasiswa pertukaran ke luar negeri.",
        targetHanzi = "下学期 我 想 申请 去 国外 做 交换 生 。",
        targetPinyin = "Xiàxuéqī wǒ xiǎng shēnqǐng qù guówài zuò jiāohuàn shēng .",
        wordChips = listOf("下学期:Xiàxuéqī", "我:wǒ", "想:xiǎng", "申请:shēnqǐng", "去:qù", "国外:guówài", "做:zuò", "交换:jiāohuàn", "生:shēng", "。:."),
        correctAnswer = "下学期,我,想,申请,去,国外,做,交换,生,。",
        audioToSpeak = "下学期我想申请去国外做交换生。"
    ),

    Exercise(
        id = "u175_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami saling bertukar pandangan tentang buku ini.",
        targetHanzi = "我们 交换 了 一下 彼此 对 这 本 书 的 看法 。",
        targetPinyin = "Wǒmen jiāohuàn le yíxià bǐcǐ duì zhè běn shū de kànfǎ .",
        wordChips = listOf("我们:Wǒmen", "交换:jiāohuàn", "了:le", "一下:yíxià", "彼此:bǐcǐ", "对:duì", "这:zhè", "本:běn", "书:shū", "的:de", "看法:kànfǎ", "。:."),
        correctAnswer = "我们,交换,了,一下,彼此,对,这,本,书,的,看法,。",
        audioToSpeak = "我们交换了一下彼此对这本书的看法。"
    )
)
