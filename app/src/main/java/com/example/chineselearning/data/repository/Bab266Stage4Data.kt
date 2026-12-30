package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 4: Membuka Kelas, Tautan & Mengekstrak
 * Kosakata: 开设 (kāishè), 链接 (liànjiē), 提取 (tíqǔ)
 */

val bab266Stage4Part1Exercises = listOf(
    Exercise(
        id = "u266_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校这学期新开设了人工智能兴趣课",
        targetPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        targetTranslation = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        dialogueSpeakerText = "请把报名网页的链接发到群里吧",
        dialogueSpeakerPinyin = "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("人工智能:réngōngzhìnéng", "新:xīn", "开设:kāishè", "这学期:zhèxuéqī", "了:le", "兴趣课:xìngqùkè", "学校:Xuéxiào"),
        correctAnswer = "学校,这学期,新,开设,了,人工智能,兴趣课",
        audioToSpeak = "学校这学期新开设了人工智能兴趣课。"
    ),
    Exercise(
        id = "u266_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把报名网页的链接发到群里吧",
        targetPinyin = "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba",
        targetTranslation = "Tolong kirim tautan halaman pendaftaran ke grup.",
        dialogueSpeakerText = "学校这学期新开设了人工智能兴趣课",
        dialogueSpeakerPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("链接:liànjiē", "网页:wǎngyè", "请把:Qǐngbǎ", "的:de", "报名:bàomíng", "发到:fādào", "吧:ba", "群里:qúnlǐ"),
        correctAnswer = "请把,报名,网页,的,链接,发到,群里,吧",
        audioToSpeak = "请把报名网页的链接发到群里吧。"
    ),
    Exercise(
        id = "u266_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校这学期新开设了人工智能兴趣课",
        targetPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        targetTranslation = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        sentenceWithBlank = "____ 这学期 新 开设 了 人工智能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "兴趣课:xìngqùkè", "人工智能:réngōngzhìnéng", "新:xīn"),
        correctAnswer = "学校,兴趣课",
        audioToSpeak = "学校这学期新开设了人工智能兴趣课。"
    ),
    Exercise(
        id = "u266_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把报名网页的链接发到群里吧",
        targetPinyin = "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba",
        targetTranslation = "Tolong kirim tautan halaman pendaftaran ke grup.",
        sentenceWithBlank = "____ 报名 网页 的 链接 发到 群里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请把:Qǐngbǎ", "吧:ba", "链接:liànjiē", "网页:wǎngyè"),
        correctAnswer = "请把,吧",
        audioToSpeak = "请把报名网页的链接发到群里吧。"
    ),
    Exercise(
        id = "u266_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开设",
        targetPinyin = "kāishè",
        targetTranslation = "membuka kelas/cabang",
        correctAnswer = "membuka kelas/cabang",
        audioToSpeak = "开设",
        pictureOptions = listOf(
            PictureOption("u266_s4_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s4_p1_p1_1", "membuka kelas/cabang", "", R.drawable.art_edu_classroom, true),
            PictureOption("u266_s4_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u266_s4_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u266_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "链接",
        targetPinyin = "liànjiē",
        targetTranslation = "tautan / link",
        correctAnswer = "tautan / link",
        audioToSpeak = "链接",
        pictureOptions = listOf(
            PictureOption("u266_s4_p1_p2_1", "tautan / link", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u266_s4_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s4_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u266_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u266_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s4_p1_q3_pc1_opt2", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s4_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u266_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s4_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u266_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s4_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u266_s4_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u266_s4_p1_q3_pc2_opt2", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s4_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u266_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s4_p1_q3_1", "开设", "kāishè", "membuka kelas/cabang"),
            MatchPairItem("u266_s4_p1_q3_2", "链接", "liànjiē", "tautan / link"),
            MatchPairItem("u266_s4_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s4_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka kelas/cabang",
        sentenceWithBlank = "开设 (________)",
        targetHanzi = "开设",
        targetPinyin = "kāishè",
        correctAnswer = "kaishe",
        keyboardKeys = listOf("k", "a", "i", "s", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "开设"
    ),
    Exercise(
        id = "u266_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tautan / link",
        sentenceWithBlank = "链接 (________)",
        targetHanzi = "链接",
        targetPinyin = "liànjiē",
        correctAnswer = "lianjie",
        keyboardKeys = listOf("l", "i", "a", "n", "j", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "链接"
    ),
    Exercise(
        id = "u266_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 这学期 新 开设 了 人工智能 兴趣课",
        targetPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        targetTranslation = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        options = listOf(
            "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        audioToSpeak = "学校这学期新开设了人工智能兴趣课。"
    ),
    Exercise(
        id = "u266_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 报名 网页 的 链接 发到 群里 吧",
        targetPinyin = "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba",
        targetTranslation = "Tolong kirim tautan halaman pendaftaran ke grup.",
        options = listOf(
            "Tolong kirim tautan halaman pendaftaran ke grup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong kirim tautan halaman pendaftaran ke grup.",
        audioToSpeak = "请把报名网页的链接发到群里吧。"
    ),
    Exercise(
        id = "u266_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 这学期 新 开设 了 人工智能 兴趣课",
        targetPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        targetTranslation = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        sentenceWithBlank = "Sekolah semester ini ________ minat kecerdasan buatan.",
        options = listOf("andaikan", "makna", "membuka kelas", "syarat utama"),
        correctAnswer = "membuka kelas",
        audioToSpeak = "学校这学期新开设了人工智能兴趣课。"
    ),
    Exercise(
        id = "u266_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah semester ini membuka kelas minat kecerdasan buatan.",
        targetHanzi = "学校 这学期 新 开设 了 人工智能 兴趣课",
        targetPinyin = "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè",
        wordChips = listOf("人工智能:réngōngzhìnéng", "新:xīn", "开设:kāishè", "这学期:zhèxuéqī", "了:le", "兴趣课:xìngqùkè", "学校:Xuéxiào"),
        correctAnswer = "学校,这学期,新,开设,了,人工智能,兴趣课",
        illustrationRes = 0,
        audioToSpeak = "学校这学期新开设了人工智能兴趣课。"
    ),
    Exercise(
        id = "u266_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong kirim tautan halaman pendaftaran ke grup.",
        targetHanzi = "请把 报名 网页 的 链接 发到 群里 吧",
        targetPinyin = "Qǐngbǎ bàomíng wǎngyè de liànjiē fādào qúnlǐ ba",
        wordChips = listOf("链接:liànjiē", "网页:wǎngyè", "请把:Qǐngbǎ", "的:de", "报名:bàomíng", "发到:fādào", "吧:ba", "群里:qúnlǐ"),
        correctAnswer = "请把,报名,网页,的,链接,发到,群里,吧",
        audioToSpeak = "请把报名网页的链接发到群里吧。"
    )
)

val bab266Stage4Part2Exercises = listOf(
    Exercise(
        id = "u266_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "链接",
        targetPinyin = "liànjiē",
        targetTranslation = "tautan / link",
        correctAnswer = "tautan / link",
        audioToSpeak = "链接",
        pictureOptions = listOf(
            PictureOption("u266_s4_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u266_s4_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u266_s4_p2_p1_1", "tautan / link", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u266_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提取",
        targetPinyin = "tíqǔ",
        targetTranslation = "mengambil / mengekstrak",
        correctAnswer = "mengambil / mengekstrak",
        audioToSpeak = "提取",
        pictureOptions = listOf(
            PictureOption("u266_s4_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s4_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u266_s4_p2_p2_1", "mengambil / mengekstrak", "", R.drawable.art_edu_study, true),
            PictureOption("u266_s4_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u266_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s4_p2_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u266_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u266_s4_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u266_s4_p2_q3_pc1_opt2", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u266_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s4_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u266_s4_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u266_s4_p2_q3_pc2_opt1", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s4_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u266_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s4_p2_q3_1", "链接", "liànjiē", "tautan / link"),
            MatchPairItem("u266_s4_p2_q3_2", "提取", "tíqǔ", "mengambil / mengekstrak"),
            MatchPairItem("u266_s4_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s4_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tautan / link",
        sentenceWithBlank = "链接 (________)",
        targetHanzi = "链接",
        targetPinyin = "liànjiē",
        correctAnswer = "lianjie",
        keyboardKeys = listOf("l", "i", "a", "n", "j", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "链接"
    ),
    Exercise(
        id = "u266_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil / mengekstrak",
        sentenceWithBlank = "提取 (________)",
        targetHanzi = "提取",
        targetPinyin = "tíqǔ",
        correctAnswer = "tiqu",
        keyboardKeys = listOf("t", "i", "q", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "提取"
    ),
    Exercise(
        id = "u266_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "带着 身份证 可以 去 银行 柜台 提取 现金",
        targetPinyin = "Dàizhe shēnfènzhèng kěyǐ qù yínháng guìtái tíqǔ xiànjīn",
        targetTranslation = "Membawa kartu identitas bisa mengambil uang tunai di loket bank.",
        options = listOf(
            "Membawa kartu identitas bisa mengambil uang tunai di loket bank.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membawa kartu identitas bisa mengambil uang tunai di loket bank.",
        audioToSpeak = "带着身份证可以去银行柜台提取现金。"
    ),
    Exercise(
        id = "u266_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 咖啡 品牌在 市中心 新 开设 了 门店",
        targetPinyin = "Zhèjiā kāfēi pǐnpáizài shìzhōngxīn xīn kāishè le méndiàn",
        targetTranslation = "Merek kopi ini membuka gerai baru di pusat kota.",
        options = listOf(
            "Merek kopi ini membuka gerai baru di pusat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Merek kopi ini membuka gerai baru di pusat kota.",
        audioToSpeak = "这家咖啡品牌在市中心新开设了门店。"
    ),
    Exercise(
        id = "u266_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "带着 身份证 可以 去 银行 柜台 提取 现金",
        targetPinyin = "Dàizhe shēnfènzhèng kěyǐ qù yínháng guìtái tíqǔ xiànjīn",
        targetTranslation = "Membawa kartu identitas bisa mengambil uang tunai di loket bank.",
        sentenceWithBlank = "Arti dari 「链接」 adalah ________.",
        options = listOf("andaikan", "makna", "tautan", "syarat utama"),
        correctAnswer = "tautan",
        audioToSpeak = "带着身份证可以去银行柜台提取现金。"
    ),
    Exercise(
        id = "u266_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membawa kartu identitas bisa mengambil uang tunai di loket bank.",
        targetHanzi = "带着 身份证 可以 去 银行 柜台 提取 现金",
        targetPinyin = "Dàizhe shēnfènzhèng kěyǐ qù yínháng guìtái tíqǔ xiànjīn",
        wordChips = listOf("柜台:guìtái", "身份证:shēnfènzhèng", "去:qù", "可以:kěyǐ", "现金:xiànjīn", "带着:Dàizhe", "提取:tíqǔ", "银行:yínháng"),
        correctAnswer = "带着,身份证,可以,去,银行,柜台,提取,现金",
        illustrationRes = 0,
        audioToSpeak = "带着身份证可以去银行柜台提取现金。"
    ),
    Exercise(
        id = "u266_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Merek kopi ini membuka gerai baru di pusat kota.",
        targetHanzi = "这家 咖啡 品牌在 市中心 新 开设 了 门店",
        targetPinyin = "Zhèjiā kāfēi pǐnpáizài shìzhōngxīn xīn kāishè le méndiàn",
        wordChips = listOf("门店:méndiàn", "品牌在:pǐnpáizài", "新:xīn", "市中心:shìzhōngxīn", "开设:kāishè", "咖啡:kāfēi", "了:le", "这家:Zhèjiā"),
        correctAnswer = "这家,咖啡,品牌在,市中心,新,开设,了,门店",
        audioToSpeak = "这家咖啡品牌在市中心新开设了门店。"
    )
)
