package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage2Part1Exercises = listOf(
    Exercise(
        id = "u170_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在看直播。",
        targetPinyin = "Wǒ zài kàn zhíbō.",
        targetTranslation = "Saya sedang menonton siaran langsung.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "直播。:zhíbō.", "看:kàn", "在:zài"),
        correctAnswer = "我,在,看,直播。",
        audioToSpeak = "我在看直播。"
    ),
    Exercise(
        id = "u170_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气预报说下雨。",
        targetPinyin = "Tiānqì yùbào shuō xiàyǔ.",
        targetTranslation = "Prakiraan cuaca mengatakan akan hujan.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("天气:Tiānqì", "下雨。:xiàyǔ.", "说:shuō", "预报:yùbào"),
        correctAnswer = "天气,预报,说,下雨。",
        audioToSpeak = "天气预报说下雨。"
    ),
    Exercise(
        id = "u170_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在看直播。",
        targetPinyin = "Wǒ zài kàn zhíbō.",
        targetTranslation = "Saya sedang menonton siaran langsung.",
        sentenceWithBlank = "____ 在 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "直播。:zhíbō.", "看:kàn", "在:zài"),
        correctAnswer = "我,直播。",
        audioToSpeak = "我在看直播。"
    ),
    Exercise(
        id = "u170_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气预报说下雨。",
        targetPinyin = "Tiānqì yùbào shuō xiàyǔ.",
        targetTranslation = "Prakiraan cuaca mengatakan akan hujan.",
        sentenceWithBlank = "____ 预报 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "下雨。:xiàyǔ.", "说:shuō", "预报:yùbào"),
        correctAnswer = "天气,下雨。",
        audioToSpeak = "天气预报说下雨。"
    ),
    Exercise(
        id = "u170_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "媒体",
        targetPinyin = "méitǐ",
        targetTranslation = "Media",
        correctAnswer = "Media",
        audioToSpeak = "媒体",
        pictureOptions = listOf(
            PictureOption("u170_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u170_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s2_p1_opt1_1", "Media", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u170_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        targetTranslation = "Siaran langsung",
        correctAnswer = "Siaran langsung",
        audioToSpeak = "直播",
        pictureOptions = listOf(
            PictureOption("u170_s2_p1_opt2_1", "Siaran langsung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u170_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u170_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u170_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预报",
        targetPinyin = "yùbào",
        targetTranslation = "Meramalkan / prakiraan",
        correctAnswer = "Meramalkan / prakiraan",
        audioToSpeak = "预报",
        pictureOptions = listOf(
            PictureOption("u170_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s2_p1_q3_pc1_opt2", "Meramalkan / prakiraan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u170_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s2_p1_m3_1", "媒体", "méitǐ", "Media"),
            MatchPairItem("u170_s2_p1_m3_2", "直播", "zhíbō", "Siaran langsung"),
            MatchPairItem("u170_s2_p1_m3_3", "预报", "yùbào", "Meramalkan / prakiraan")
        )
    ),

    Exercise(
        id = "u170_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Media",
        sentenceWithBlank = "媒体 (________)",
        targetHanzi = "媒体",
        targetPinyin = "méitǐ",
        correctAnswer = "meiti",
        keyboardKeys = listOf("m", "e", "i", "t", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "媒体"
    ),

    Exercise(
        id = "u170_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Siaran langsung",
        sentenceWithBlank = "直播 (________)",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        correctAnswer = "zhibo",
        keyboardKeys = listOf("z", "h", "i", "b", "o", "a", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "直播"
    ),

    Exercise(
        id = "u170_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 看 直播。",
        targetPinyin = "Wǒ zài kàn zhíbō.",
        targetTranslation = "Saya sedang menonton siaran langsung.",
        correctAnswer = "Saya sedang menonton siaran langsung.",
        audioToSpeak = "我在看直播。",
        options = listOf(
            "Saya sedang menonton siaran langsung.",
            "Banyak media datang meliput peristiwa ini.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Saya sudah mengunggah foto."
        )
    ),

    Exercise(
        id = "u170_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 预报 说 下雨。",
        targetPinyin = "Tiānqì yùbào shuō xiàyǔ.",
        targetTranslation = "Prakiraan cuaca mengatakan akan hujan.",
        correctAnswer = "Prakiraan cuaca mengatakan akan hujan.",
        illustrationRes = 0,
        audioToSpeak = "天气预报说下雨。",
        options = listOf(
            "Prakiraan cuaca mengatakan akan hujan.",
            "Kabar menyebar dengan sangat cepat.",
            "Kami ingin menyebarkan budaya yang indah.",
            "Silakan unggah pekerjaan rumah ke internet."
        )
    ),

    Exercise(
        id = "u170_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang menonton siaran langsung.",
        targetHanzi = "我 在 看 直播。",
        targetPinyin = "Wǒ zài kàn zhíbō.",
        wordChips = listOf("我:Wǒ", "直播。:zhíbō.", "看:kàn", "在:zài"),
        correctAnswer = "我,在,看,直播。",
        illustrationRes = 0,
        audioToSpeak = "我在看直播。"
    ),

    Exercise(
        id = "u170_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Prakiraan cuaca mengatakan akan hujan.",
        targetHanzi = "天气 预报 说 下雨。",
        targetPinyin = "Tiānqì yùbào shuō xiàyǔ.",
        wordChips = listOf("天气:Tiānqì", "下雨。:xiàyǔ.", "说:shuō", "预报:yùbào"),
        correctAnswer = "天气,预报,说,下雨。",
        audioToSpeak = "天气预报说下雨。"
    )
)

val bab170Stage2Part2Exercises = listOf(
    Exercise(
        id = "u170_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        targetTranslation = "Siaran langsung",
        correctAnswer = "Siaran langsung",
        audioToSpeak = "直播",
        pictureOptions = listOf(
            PictureOption("u170_s2_p2_opt1_1", "Siaran langsung", "", R.drawable.art_etq_gift, true),
            PictureOption("u170_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u170_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预报",
        targetPinyin = "yùbào",
        targetTranslation = "Meramalkan / prakiraan",
        correctAnswer = "Meramalkan / prakiraan",
        audioToSpeak = "预报",
        pictureOptions = listOf(
            PictureOption("u170_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s2_p2_opt2_1", "Meramalkan / prakiraan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u170_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "媒体",
        targetPinyin = "méitǐ",
        targetTranslation = "Media",
        correctAnswer = "Media",
        audioToSpeak = "媒体",
        pictureOptions = listOf(
            PictureOption("u170_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s2_p2_q3_pc1_opt1", "Media", "", R.drawable.art_med_healthy, true),
            PictureOption("u170_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u170_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s2_p2_m3_1", "媒体", "méitǐ", "Media"),
            MatchPairItem("u170_s2_p2_m3_2", "直播", "zhíbō", "Siaran langsung"),
            MatchPairItem("u170_s2_p2_m3_3", "预报", "yùbào", "Meramalkan / prakiraan")
        )
    ),

    Exercise(
        id = "u170_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Siaran langsung",
        sentenceWithBlank = "直播 (________)",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        correctAnswer = "zhibo",
        keyboardKeys = listOf("z", "h", "i", "b", "o", "a", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "直播"
    ),

    Exercise(
        id = "u170_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meramalkan / prakiraan",
        sentenceWithBlank = "预报 (________)",
        targetHanzi = "预报",
        targetPinyin = "yùbào",
        correctAnswer = "yubao",
        keyboardKeys = listOf("y", "u", "b", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "预报"
    ),

    Exercise(
        id = "u170_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 媒体 都 来 报道 这件事。",
        targetPinyin = "Hěnduō méitǐ dōu lái bàodào zhèjiànshì.",
        targetTranslation = "Banyak media datang meliput peristiwa ini.",
        correctAnswer = "Banyak media datang meliput peristiwa ini.",
        audioToSpeak = "很多媒体都来报道这件事。",
        options = listOf(
            "Banyak media datang meliput peristiwa ini.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Saya sudah mengunggah foto.",
            "Kabar menyebar dengan sangat cepat."
        )
    ),

    Exercise(
        id = "u170_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 八点 我们 有 汉语 直播。",
        targetPinyin = "Wǎnshang bādiǎn wǒmen yǒu Hànyǔ zhíbō.",
        targetTranslation = "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
        correctAnswer = "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
        illustrationRes = 0,
        audioToSpeak = "晚上八点我们有汉语直播。",
        options = listOf(
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Kami ingin menyebarkan budaya yang indah.",
            "Silakan unggah pekerjaan rumah ke internet.",
            "Prestasinya sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak media datang meliput peristiwa ini.",
        targetHanzi = "很多 媒体 都 来 报道 这件事。",
        targetPinyin = "Hěnduō méitǐ dōu lái bàodào zhèjiànshì.",
        wordChips = listOf("这件事。:zhèjiànshì.", "媒体:méitǐ", "报道:bàodào", "很多:Hěnduō", "都:dōu", "来:lái"),
        correctAnswer = "很多,媒体,都,来,报道,这件事。",
        illustrationRes = 0,
        audioToSpeak = "很多媒体都来报道这件事。"
    ),

    Exercise(
        id = "u170_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
        targetHanzi = "晚上 八点 我们 有 汉语 直播。",
        targetPinyin = "Wǎnshang bādiǎn wǒmen yǒu Hànyǔ zhíbō.",
        wordChips = listOf("直播。:zhíbō.", "汉语:Hànyǔ", "晚上:Wǎnshang", "有:yǒu", "八点:bādiǎn", "我们:wǒmen"),
        correctAnswer = "晚上,八点,我们,有,汉语,直播。",
        audioToSpeak = "晚上八点我们有汉语直播。"
    )
)
