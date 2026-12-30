package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage7Part1Exercises = listOf(
    Exercise(
        id = "u219_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园草坪请爱护千万不要随便踩",
        targetPinyin = "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi",
        targetTranslation = "Harap jaga rumput taman, jangan diinjak sembarangan.",
        dialogueSpeakerText = "吃饺子时蘸一点醋味道更香",
        dialogueSpeakerPinyin = "Chī jiǎozi shí zhàn yìdiǎn cù wèidào gèng xiāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("随便:suíbiàn", "不要:búyào", "草坪:cǎopíng", "千万:qiānwàn", "公园:Gōngyuán", "请:qǐng", "爱护:àihù", "踩:cǎi"),
        correctAnswer = "公园,草坪,请,爱护,千万,不要,随便,踩",
        audioToSpeak = "公园草坪请爱护千万不要随便踩"
    ),
    Exercise(
        id = "u219_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃饺子时蘸一点醋味道更香",
        targetPinyin = "Chī jiǎozi shí zhàn yìdiǎn cù wèidào gèng xiāng",
        targetTranslation = "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
        dialogueSpeakerText = "公园草坪请爱护千万不要随便踩",
        dialogueSpeakerPinyin = "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("更:gèng", "蘸:zhàn", "醋:cù", "一点:yìdiǎn", "香:xiāng", "饺子:jiǎozi", "吃:Chī", "味道:wèidào", "时:shí"),
        correctAnswer = "吃,饺子,时,蘸,一点,醋,味道,更,香",
        audioToSpeak = "吃饺子时蘸一点醋味道更香"
    ),
    Exercise(
        id = "u219_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园草坪请爱护千万不要随便踩",
        targetPinyin = "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi",
        targetTranslation = "Harap jaga rumput taman, jangan diinjak sembarangan.",
        sentenceWithBlank = "____ 草坪 请 爱护 千万 不要 随便 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "踩:cǎi", "随便:suíbiàn", "不要:búyào"),
        correctAnswer = "公园,踩",
        audioToSpeak = "公园草坪请爱护千万不要随便踩"
    ),
    Exercise(
        id = "u219_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃饺子时蘸一点醋味道更香",
        targetPinyin = "Chī jiǎozi shí zhàn yìdiǎn cù wèidào gèng xiāng",
        targetTranslation = "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
        sentenceWithBlank = "____ 饺子 时 蘸 一点 醋 味道 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "香:xiāng", "更:gèng", "蘸:zhàn"),
        correctAnswer = "吃,香",
        audioToSpeak = "吃饺子时蘸一点醋味道更香"
    ),
    Exercise(
        id = "u219_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踩",
        targetPinyin = "cǎi",
        targetTranslation = "menginjak",
        correctAnswer = "menginjak",
        audioToSpeak = "踩",
        pictureOptions = listOf(
            PictureOption("u219_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u219_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s7_p1_opt1_1", "menginjak", "", R.drawable.art_cloth_shoes, true)
        )
    ),

    Exercise(
        id = "u219_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醋",
        targetPinyin = "cù",
        targetTranslation = "cuka",
        correctAnswer = "cuka",
        audioToSpeak = "醋",
        pictureOptions = listOf(
            PictureOption("u219_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u219_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u219_s7_p1_opt2_1", "cuka", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u219_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s7_p1_m3_1", "踩", "cǎi", "menginjak"),
            MatchPairItem("u219_s7_p1_m3_2", "醋", "cù", "cuka")
        )
    ),

    Exercise(
        id = "u219_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menginjak",
        sentenceWithBlank = "踩 (________)",
        targetHanzi = "踩",
        targetPinyin = "cǎi",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "踩"
    ),

    Exercise(
        id = "u219_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuka",
        sentenceWithBlank = "醋 (________)",
        targetHanzi = "醋",
        targetPinyin = "cù",
        correctAnswer = "cu",
        keyboardKeys = listOf("c", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "醋"
    ),

    Exercise(
        id = "u219_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 草坪 请 爱护 千万 不要 随便 踩",
        targetPinyin = "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi",
        targetTranslation = "Harap jaga rumput taman, jangan diinjak sembarangan.",
        correctAnswer = "Harap jaga rumput taman, jangan diinjak sembarangan.",
        audioToSpeak = "公园草坪请爱护千万不要随便踩",
        options = listOf(
            "Harap jaga rumput taman, jangan diinjak sembarangan.",
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
            "Kakak rajin belajar, dia panutan baik di mata saya.",
            "Belajar harus aktif berpikir, jangan selalu pasif menerima."
        )
    ),

    Exercise(
        id = "u219_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃 饺子 时 蘸 一点 醋 味道 更 香",
        targetPinyin = "Chī jiǎozi shí zhàn yìdiǎn cù wèidào gèng xiāng",
        targetTranslation = "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
        correctAnswer = "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
        illustrationRes = 0,
        audioToSpeak = "吃饺子时蘸一点醋味道更香",
        options = listOf(
            "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
            "Saya baru ganti paket ponsel dengan kuota lebih besar.",
            "Harap jaga rumput taman, jangan diinjak sembarangan.",
            "Hujan jalan licin, saat bersepeda jangan mendadak injak rem."
        )
    ),

    Exercise(
        id = "u219_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap jaga rumput taman, jangan diinjak sembarangan.",
        targetHanzi = "公园 草坪 请 爱护 千万 不要 随便 踩",
        targetPinyin = "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi",
        wordChips = listOf("随便:suíbiàn", "不要:búyào", "草坪:cǎopíng", "千万:qiānwàn", "公园:Gōngyuán", "请:qǐng", "爱护:àihù", "踩:cǎi"),
        correctAnswer = "公园,草坪,请,爱护,千万,不要,随便,踩",
        illustrationRes = 0,
        audioToSpeak = "公园草坪请爱护千万不要随便踩"
    ),

    Exercise(
        id = "u219_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
        targetHanzi = "吃 饺子 时 蘸 一点 醋 味道 更 香",
        targetPinyin = "Chī jiǎozi shí zhàn yìdiǎn cù wèidào gèng xiāng",
        wordChips = listOf("更:gèng", "蘸:zhàn", "醋:cù", "一点:yìdiǎn", "香:xiāng", "饺子:jiǎozi", "吃:Chī", "味道:wèidào", "时:shí"),
        correctAnswer = "吃,饺子,时,蘸,一点,醋,味道,更,香",
        audioToSpeak = "吃饺子时蘸一点醋味道更香"
    )
)

val bab219Stage7Part2Exercises = listOf(
    Exercise(
        id = "u219_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醋",
        targetPinyin = "cù",
        targetTranslation = "cuka",
        correctAnswer = "cuka",
        audioToSpeak = "醋",
        pictureOptions = listOf(
            PictureOption("u219_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u219_s7_p2_opt1_1", "cuka", "", R.drawable.art_food_restaurant, true),
            PictureOption("u219_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u219_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u219_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踩",
        targetPinyin = "cǎi",
        targetTranslation = "menginjak",
        correctAnswer = "menginjak",
        audioToSpeak = "踩",
        pictureOptions = listOf(
            PictureOption("u219_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s7_p2_q2_pc1_opt1", "menginjak", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u219_s7_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u219_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s7_p2_m2_1", "踩", "cǎi", "menginjak"),
            MatchPairItem("u219_s7_p2_m2_2", "醋", "cù", "cuka")
        )
    ),

    Exercise(
        id = "u219_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuka",
        sentenceWithBlank = "醋 (________)",
        targetHanzi = "醋",
        targetPinyin = "cù",
        correctAnswer = "cu",
        keyboardKeys = listOf("c", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "醋"
    ),

    Exercise(
        id = "u219_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨 路滑 骑车 时 别 急着 踩 刹车",
        targetPinyin = "Xiàyǔ lùhuá qíchē shí bié jízhe cǎi shāchē",
        targetTranslation = "Hujan jalan licin, saat bersepeda jangan mendadak injak rem.",
        correctAnswer = "Hujan jalan licin, saat bersepeda jangan mendadak injak rem.",
        audioToSpeak = "下雨路滑骑车时别急着踩刹车",
        options = listOf(
            "Hujan jalan licin, saat bersepeda jangan mendadak injak rem.",
            "Kakak rajin belajar, dia panutan baik di mata saya.",
            "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
            "Saat berbelanja harus rasional, jangan belanja impulsif."
        )
    ),

    Exercise(
        id = "u219_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "山西 老陈 醋 在 全国 都 非常 有名",
        targetPinyin = "Shānxī lǎochén cù zài quánguó dōu fēicháng yǒumíng",
        targetTranslation = "Cuka tua Shanxi sangat terkenal di seluruh negeri.",
        correctAnswer = "Cuka tua Shanxi sangat terkenal di seluruh negeri.",
        illustrationRes = 0,
        audioToSpeak = "山西老陈醋在全国都非常有名",
        options = listOf(
            "Cuka tua Shanxi sangat terkenal di seluruh negeri.",
            "Harap jaga rumput taman, jangan diinjak sembarangan.",
            "Makan pangsit dicocol sedikit cuka rasanya lebih nikmat.",
            "Hujan jalan licin, saat bersepeda jangan mendadak injak rem."
        )
    ),

    Exercise(
        id = "u219_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan jalan licin, saat bersepeda jangan mendadak injak rem.",
        targetHanzi = "下雨 路滑 骑车 时 别 急着 踩 刹车",
        targetPinyin = "Xiàyǔ lùhuá qíchē shí bié jízhe cǎi shāchē",
        wordChips = listOf("骑车:qíchē", "刹车:shāchē", "路滑:lùhuá", "急着:jízhe", "时:shí", "下雨:Xiàyǔ", "别:bié", "踩:cǎi"),
        correctAnswer = "下雨,路滑,骑车,时,别,急着,踩,刹车",
        illustrationRes = 0,
        audioToSpeak = "下雨路滑骑车时别急着踩刹车"
    ),

    Exercise(
        id = "u219_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuka tua Shanxi sangat terkenal di seluruh negeri.",
        targetHanzi = "山西 老陈 醋 在 全国 都 非常 有名",
        targetPinyin = "Shānxī lǎochén cù zài quánguó dōu fēicháng yǒumíng",
        wordChips = listOf("全国:quánguó", "有名:yǒumíng", "在:zài", "醋:cù", "山西:Shānxī", "老陈:lǎochén", "非常:fēicháng", "都:dōu"),
        correctAnswer = "山西,老陈,醋,在,全国,都,非常,有名",
        audioToSpeak = "山西老陈醋在全国都非常有名"
    )
)
