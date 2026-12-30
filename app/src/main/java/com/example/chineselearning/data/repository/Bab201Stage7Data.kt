package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage7Part1Exercises = listOf(
    Exercise(
        id = "u201_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做账的时候千万不能马虎",
        targetPinyin = "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu",
        targetTranslation = "Saat membuat pembukuan jangan sampai ceroboh.",
        dialogueSpeakerText = "他把烦恼都抛到了脑后",
        dialogueSpeakerPinyin = "Tā bǎ fánnǎo dōu pāo dào le nǎohòu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "千万:qiānwàn", "马虎:mǎhu", "做:Zuò", "账:zhàng", "不能:bùnéng", "时候:shíhou"),
        correctAnswer = "做,账,的,时候,千万,不能,马虎",
        audioToSpeak = "做账的时候千万不能马虎"
    ),
    Exercise(
        id = "u201_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他把烦恼都抛到了脑后",
        targetPinyin = "Tā bǎ fánnǎo dōu pāo dào le nǎohòu",
        targetTranslation = "Dia membuang semua kekhawatiran ke belakang kepala.",
        dialogueSpeakerText = "做账的时候千万不能马虎",
        dialogueSpeakerPinyin = "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("烦恼:fánnǎo", "都:dōu", "他:Tā", "了:le", "脑后:nǎohòu", "把:bǎ", "到:dào", "抛:pāo"),
        correctAnswer = "他,把,烦恼,都,抛,到,了,脑后",
        audioToSpeak = "他把烦恼都抛到了脑后"
    ),
    Exercise(
        id = "u201_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做账的时候千万不能马虎",
        targetPinyin = "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu",
        targetTranslation = "Saat membuat pembukuan jangan sampai ceroboh.",
        sentenceWithBlank = "____ 账 的 时候 千万 不能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做:Zuò", "马虎:mǎhu", "的:de", "千万:qiānwàn"),
        correctAnswer = "做,马虎",
        audioToSpeak = "做账的时候千万不能马虎"
    ),
    Exercise(
        id = "u201_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他把烦恼都抛到了脑后",
        targetPinyin = "Tā bǎ fánnǎo dōu pāo dào le nǎohòu",
        targetTranslation = "Dia membuang semua kekhawatiran ke belakang kepala.",
        sentenceWithBlank = "____ 把 烦恼 都 抛 到 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "脑后:nǎohòu", "烦恼:fánnǎo", "都:dōu"),
        correctAnswer = "他,脑后",
        audioToSpeak = "他把烦恼都抛到了脑后"
    ),
    Exercise(
        id = "u201_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马虎",
        targetPinyin = "mǎhu",
        targetTranslation = "ceroboh / asal-asalan",
        correctAnswer = "ceroboh / asal-asalan",
        audioToSpeak = "马虎",
        pictureOptions = listOf(
            PictureOption("u201_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s7_p1_opt1_1", "ceroboh / asal-asalan", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u201_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u201_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抛",
        targetPinyin = "pāo",
        targetTranslation = "melempar / meninggalkan",
        correctAnswer = "melempar / meninggalkan",
        audioToSpeak = "抛",
        pictureOptions = listOf(
            PictureOption("u201_s7_p1_opt2_1", "melempar / meninggalkan", "", R.drawable.art_pos_out, true),
            PictureOption("u201_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u201_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s7_p1_m3_1", "马虎", "mǎhu", "ceroboh / asal-asalan"),
            MatchPairItem("u201_s7_p1_m3_2", "抛", "pāo", "melempar / meninggalkan")
        )
    ),

    Exercise(
        id = "u201_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ceroboh / asal-asalan",
        sentenceWithBlank = "马虎 (________)",
        targetHanzi = "马虎",
        targetPinyin = "mǎhu",
        correctAnswer = "mahu",
        keyboardKeys = listOf("m", "a", "h", "u", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "马虎"
    ),

    Exercise(
        id = "u201_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melempar / meninggalkan",
        sentenceWithBlank = "抛 (________)",
        targetHanzi = "抛",
        targetPinyin = "pāo",
        correctAnswer = "pao",
        keyboardKeys = listOf("p", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "抛"
    ),

    Exercise(
        id = "u201_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 账 的 时候 千万 不能 马虎",
        targetPinyin = "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu",
        targetTranslation = "Saat membuat pembukuan jangan sampai ceroboh.",
        correctAnswer = "Saat membuat pembukuan jangan sampai ceroboh.",
        audioToSpeak = "做账的时候千万不能马虎",
        options = listOf(
            "Saat membuat pembukuan jangan sampai ceroboh.",
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
            "Dia sekarang menjabat asisten administrasi direktur utama.",
            "Xiao Wang teliti dan cakap, dia asisten andalanku."
        )
    ),

    Exercise(
        id = "u201_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 把 烦恼 都 抛 到 了 脑后",
        targetPinyin = "Tā bǎ fánnǎo dōu pāo dào le nǎohòu",
        targetTranslation = "Dia membuang semua kekhawatiran ke belakang kepala.",
        correctAnswer = "Dia membuang semua kekhawatiran ke belakang kepala.",
        illustrationRes = 0,
        audioToSpeak = "他把烦恼都抛到了脑后",
        options = listOf(
            "Dia membuang semua kekhawatiran ke belakang kepala.",
            "Profesor Sabtu ini akan mengadakan kuliah umum terbuka.",
            "Saat membuat pembukuan jangan sampai ceroboh.",
            "Adik karena terlalu ceroboh salah menjawab soal mudah."
        )
    ),

    Exercise(
        id = "u201_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membuat pembukuan jangan sampai ceroboh.",
        targetHanzi = "做 账 的 时候 千万 不能 马虎",
        targetPinyin = "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu",
        wordChips = listOf("的:de", "千万:qiānwàn", "马虎:mǎhu", "做:Zuò", "账:zhàng", "不能:bùnéng", "时候:shíhou"),
        correctAnswer = "做,账,的,时候,千万,不能,马虎",
        illustrationRes = 0,
        audioToSpeak = "做账的时候千万不能马虎"
    ),

    Exercise(
        id = "u201_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membuang semua kekhawatiran ke belakang kepala.",
        targetHanzi = "他 把 烦恼 都 抛 到 了 脑后",
        targetPinyin = "Tā bǎ fánnǎo dōu pāo dào le nǎohòu",
        wordChips = listOf("烦恼:fánnǎo", "都:dōu", "他:Tā", "了:le", "脑后:nǎohòu", "把:bǎ", "到:dào", "抛:pāo"),
        correctAnswer = "他,把,烦恼,都,抛,到,了,脑后",
        audioToSpeak = "他把烦恼都抛到了脑后"
    )
)

val bab201Stage7Part2Exercises = listOf(
    Exercise(
        id = "u201_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抛",
        targetPinyin = "pāo",
        targetTranslation = "melempar / meninggalkan",
        correctAnswer = "melempar / meninggalkan",
        audioToSpeak = "抛",
        pictureOptions = listOf(
            PictureOption("u201_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u201_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s7_p2_opt1_1", "melempar / meninggalkan", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u201_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马虎",
        targetPinyin = "mǎhu",
        targetTranslation = "ceroboh / asal-asalan",
        correctAnswer = "ceroboh / asal-asalan",
        audioToSpeak = "马虎",
        pictureOptions = listOf(
            PictureOption("u201_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u201_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s7_p2_q2_pc1_opt3", "ceroboh / asal-asalan", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u201_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s7_p2_m2_1", "马虎", "mǎhu", "ceroboh / asal-asalan"),
            MatchPairItem("u201_s7_p2_m2_2", "抛", "pāo", "melempar / meninggalkan")
        )
    ),

    Exercise(
        id = "u201_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melempar / meninggalkan",
        sentenceWithBlank = "抛 (________)",
        targetHanzi = "抛",
        targetPinyin = "pāo",
        correctAnswer = "pao",
        keyboardKeys = listOf("p", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "抛"
    ),

    Exercise(
        id = "u201_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 因为 太 马虎 写 错 了 一 道 简单 题",
        targetPinyin = "Dìdi yīnwèi tài mǎhu xiě cuò le yí dào jiǎndān tí",
        targetTranslation = "Adik karena terlalu ceroboh salah menjawab soal mudah.",
        correctAnswer = "Adik karena terlalu ceroboh salah menjawab soal mudah.",
        audioToSpeak = "弟弟因为太马虎写错了一道简单题",
        options = listOf(
            "Adik karena terlalu ceroboh salah menjawab soal mudah.",
            "Dia sekarang menjabat asisten administrasi direktur utama.",
            "Xiao Wang teliti dan cakap, dia asisten andalanku.",
            "Saya tulus mendoakan kalian selalu bahagia."
        )
    ),

    Exercise(
        id = "u201_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "裁判 往 空中 抛 起 了 一 枚 硬币",
        targetPinyin = "Cáipàn wǎng kōngzhōng pāo qǐ le yì méi yìngbì",
        targetTranslation = "Wasit melempar sekeping koin ke udara.",
        correctAnswer = "Wasit melempar sekeping koin ke udara.",
        illustrationRes = 0,
        audioToSpeak = "裁判往空中抛起了一枚硬币",
        options = listOf(
            "Wasit melempar sekeping koin ke udara.",
            "Saat membuat pembukuan jangan sampai ceroboh.",
            "Dia membuang semua kekhawatiran ke belakang kepala.",
            "Adik karena terlalu ceroboh salah menjawab soal mudah."
        )
    ),

    Exercise(
        id = "u201_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik karena terlalu ceroboh salah menjawab soal mudah.",
        targetHanzi = "弟弟 因为 太 马虎 写 错 了 一 道 简单 题",
        targetPinyin = "Dìdi yīnwèi tài mǎhu xiě cuò le yí dào jiǎndān tí",
        wordChips = listOf("弟弟:Dìdi", "写:xiě", "题:tí", "了:le", "因为:yīnwèi", "道:dào", "简单:jiǎndān", "太:tài", "错:cuò", "马虎:mǎhu", "一:yí"),
        correctAnswer = "弟弟,因为,太,马虎,写,错,了,一,道,简单,题",
        illustrationRes = 0,
        audioToSpeak = "弟弟因为太马虎写错了一道简单题"
    ),

    Exercise(
        id = "u201_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wasit melempar sekeping koin ke udara.",
        targetHanzi = "裁判 往 空中 抛 起 了 一 枚 硬币",
        targetPinyin = "Cáipàn wǎng kōngzhōng pāo qǐ le yì méi yìngbì",
        wordChips = listOf("裁判:Cáipàn", "起:qǐ", "抛:pāo", "硬币:yìngbì", "枚:méi", "空中:kōngzhōng", "往:wǎng", "了:le", "一:yì"),
        correctAnswer = "裁判,往,空中,抛,起,了,一,枚,硬币",
        audioToSpeak = "裁判往空中抛起了一枚硬币"
    )
)
