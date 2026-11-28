package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab31Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (阿姨 -> bibi / tante)
    Exercise(
        id = "u31_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "阿姨",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_opt1", "bibi / tante", "", R.drawable.ic_fam_mother, true),
            PictureOption("u31_s2_p1_opt2", "paman", "", R.drawable.ic_fam_father, false),
            PictureOption("u31_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bibi memasak sangat enak.)
    Exercise(
        id = "u31_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bibi memasak sangat enak.",
        targetHanzi = "阿姨 做饭 非常 好吃。",
        targetPinyin = "Āyí zuòfàn fēicháng hǎochī.",
        wordChips = listOf("阿姨:āyí", "做饭:zuòfàn", "非常:fēicháng", "好吃。:hǎochī.", "叔叔:shūshu"),
        correctAnswer = "阿姨,做饭,非常,好吃。",
        audioToSpeak = "阿姨做饭非常好吃。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bibi & Paman)
    Exercise(
        id = "u31_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p1_m1", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p1_m2", "叔叔", "shūshu", "paman"),
            MatchPairItem("u31_s2_p1_m3", "做饭", "zuòfàn", "memasak"),
            MatchPairItem("u31_s2_p1_m4", "好吃", "hǎochī", "enak")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bibi -> āyí)
    Exercise(
        id = "u31_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "阿姨 (________)",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        correctAnswer = "ayi",
        keyboardKeys = listOf("a", "y", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "阿姨"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman datang dari luar negeri menjenguk kami.",
        targetHanzi = "叔叔 从 国外 回来 看 我们。",
        targetPinyin = "Shūshu cóng guówài huílái kàn wǒmen.",
        wordChips = listOf("叔叔:shūshu", "从:cóng", "国外:guówài", "回来:huílái", "看:kàn", "我们。:wǒmen.", "阿姨:āyí"),
        correctAnswer = "叔叔,从,国外,回来,看,我们。",
        illustrationRes = 0,
        audioToSpeak = "叔叔从国外回来看我们。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阿姨 您好 ， 最近 身体 好 吗 ？",
        targetPinyin = "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?",
        targetTranslation = "Halo Bibi, bagaimana kesehatan Anda akhir-akhir ini?",
        correctAnswer = "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?\n阿姨 您好 ， 最近 身体 好 吗 ？",
        options = listOf(
            "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?\n阿姨 您好 ， 最近 身体 好 吗 ？",
            "Shūshu nínhǎo , zuìjìn gōngzuò máng ma ?\n叔叔 您好 ， 最近 工作 忙 吗 ？",
            "Āyí nínhǎo , jīntiān shēntǐ hǎo ma ?\n阿姨 您好 ， 今天 身体 好 吗 ？"
        ),
        audioToSpeak = "阿姨您好，最近身体好吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (叔叔 -> paman)
    Exercise(
        id = "u31_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        targetTranslation = "paman",
        correctAnswer = "paman",
        audioToSpeak = "叔叔",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_opt7_1", "paman", "", R.drawable.ic_fam_father, true),
            PictureOption("u31_s2_p1_opt7_2", "bibi", "", R.drawable.ic_fam_mother, false),
            PictureOption("u31_s2_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u31_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (paman -> shūshu)
    Exercise(
        id = "u31_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paman",
        sentenceWithBlank = "叔叔 (________)",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        correctAnswer = "shushu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "叔叔"
    ),

    // 9. Soal 9: Susun Kalimat (Paman saya bekerja di perusahaan itu.)
    Exercise(
        id = "u31_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paman saya bekerja di perusahaan itu.",
        targetHanzi = "我 叔叔 在 那 家 公司 工作。",
        targetPinyin = "Wǒ shūshu zài nà jiā gōngsī gōngzuò.",
        wordChips = listOf("我:wǒ", "叔叔:shūshu", "在:zài", "那:nà", "家:jiā", "公司:gōngsī", "工作。:gōngzuò.", "医院:yīyuàn"),
        correctAnswer = "我,叔叔,在,那,家,公司,工作。",
        audioToSpeak = "我叔叔在那家公司工作。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bibi & Paman)
    Exercise(
        id = "u31_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p1_m10_1", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p1_m10_2", "叔叔", "shūshu", "paman"),
            MatchPairItem("u31_s2_p1_m10_3", "国外", "guówài", "luar negeri"),
            MatchPairItem("u31_s2_p1_m10_4", "公司", "gōngsī", "perusahaan")
        )
    )
)

val bab31Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (大人 -> orang dewasa)
    Exercise(
        id = "u31_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "大人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_opt1", "orang dewasa", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u31_s2_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s2_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Masalah ini bahkan orang dewasa pun merasa sulit.)
    Exercise(
        id = "u31_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah ini bahkan orang dewasa pun merasa sulit.",
        targetHanzi = "这个 问题 连 大人 都 觉得 难。",
        targetPinyin = "Zhège wèntí lián dàren dōu juéde nán.",
        wordChips = listOf("这个:zhège", "问题:wèntí", "连:lián", "大人:dàren", "都:dōu", "觉得:juéde", "难。:nán.", "老人:lǎorén"),
        correctAnswer = "这个,问题,连,大人,都,觉得,难。",
        audioToSpeak = "这个问题连大人都觉得难。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dewasa & Lansia)
    Exercise(
        id = "u31_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p2_m1", "大人", "dàren", "orang dewasa"),
            MatchPairItem("u31_s2_p2_m2", "老人", "lǎorén", "orang tua / lansia"),
            MatchPairItem("u31_s2_p2_m3", "问题", "wèntí", "masalah"),
            MatchPairItem("u31_s2_p2_m4", "觉得", "juéde", "merasa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (orang dewasa -> dàren)
    Exercise(
        id = "u31_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang dewasa",
        sentenceWithBlank = "大人 (________)",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        correctAnswer = "daren",
        keyboardKeys = listOf("d", "a", "r", "e", "n", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "大人"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghormati orang tua di sekitar kita.",
        targetHanzi = "我们 应该 尊敬 身边 的 老人。",
        targetPinyin = "Wǒmen yīnggāi zūnjìng shēnbiān de lǎorén.",
        wordChips = listOf("我们:wǒmen", "应该:yīnggāi", "尊敬:zūnjìng", "身边:shēnbiān", "的:de", "老人。:lǎorén.", "大人:dàren"),
        correctAnswer = "我们,应该,尊敬,身边,的,老人。",
        illustrationRes = 0,
        audioToSpeak = "我们应该尊敬身边的老人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公交车 上 要 给 老人 让座。",
        targetPinyin = "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.",
        targetTranslation = "Di dalam bus kita harus memberi tempat duduk untuk lansia.",
        correctAnswer = "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.\n在 公交车 上 要 给 老人 让座。",
        options = listOf(
            "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.\n在 公交车 上 要 给 老人 让座。",
            "Zài dìtiě shang yào gěi lǎorén ràngzuò.\n在 地铁 上 要 给 老人 让座。",
            "Zài fángjiān lǐ yào gěi lǎorén ràngzuò.\n在 房间 里 要 给 老人 让座。"
        ),
        audioToSpeak = "在公交车上要给老人让座。"
    ),

    // 7. Soal 7: Pilihan Gambar (老人 -> orang tua / lansia)
    Exercise(
        id = "u31_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        targetTranslation = "orang tua / lansia",
        correctAnswer = "orang tua / lansia",
        audioToSpeak = "老人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_opt7_1", "orang tua / lansia", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u31_s2_p2_opt7_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lansia -> lǎorén)
    Exercise(
        id = "u31_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang tua / lansia",
        sentenceWithBlank = "老人 (________)",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        correctAnswer = "laoren",
        keyboardKeys = listOf("l", "a", "o", "r", "e", "n", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "老人"
    ),

    // 9. Soal 9: Susun Kalimat (Bocah itu berbicara seperti orang dewasa.)
    Exercise(
        id = "u31_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bocah itu berbicara seperti orang dewasa.",
        targetHanzi = "那个 小孩儿 像 大人 一样 说话。",
        targetPinyin = "Nàge xiǎoháiér xiàng dàren yíyàng shuōhuà.",
        wordChips = listOf("那个:nàge", "小孩儿:xiǎoháiér", "像:xiàng", "大人:dàren", "一样:yíyàng", "说话。:shuōhuà.", "老人:lǎorén"),
        correctAnswer = "那个,小孩儿,像,大人,一样,说话。",
        audioToSpeak = "那个小孩儿像大人一样说话。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dewasa & Lansia)
    Exercise(
        id = "u31_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p2_m10_1", "大人", "dàren", "orang dewasa"),
            MatchPairItem("u31_s2_p2_m10_2", "老人", "lǎorén", "orang tua / lansia"),
            MatchPairItem("u31_s2_p2_m10_3", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u31_s2_p2_m10_4", "说话", "shuōhuà", "berbicara")
        )
    )
)
