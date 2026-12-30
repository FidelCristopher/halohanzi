package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 5: Akurat, Lensa & Kamera
 * Kosakata: 精准 (jīngzhǔn), 镜头 (jìngtóu), 摄像头 (shèxiàngtóu)
 */

val bab268Stage5Part1Exercises = listOf(
    Exercise(
        id = "u268_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地图软件的路线导航非常精准好用",
        targetPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        targetTranslation = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        dialogueSpeakerText = "大家看着镜头微笑一二三拍合照啦",
        dialogueSpeakerPinyin = "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好用:hǎoyòng", "地图:Dìtú", "导航:dǎoháng", "非常:fēicháng", "软件:ruǎnjiàn", "的:de", "精准:jīngzhǔn", "路线:lùxiàn"),
        correctAnswer = "地图,软件,的,路线,导航,非常,精准,好用",
        audioToSpeak = "地图软件的路线导航非常精准好用。"
    ),
    Exercise(
        id = "u268_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家看着镜头微笑一二三拍合照啦",
        targetPinyin = "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la",
        targetTranslation = "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
        dialogueSpeakerText = "地图软件的路线导航非常精准好用",
        dialogueSpeakerPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("合照:hézhào", "镜头:jìngtóu", "微笑:wēixiào", "拍:pāi", "看着:kànzhe", "一二三:yī'èrsān", "啦:la", "大家:Dàjiā"),
        correctAnswer = "大家,看着,镜头,微笑,一二三,拍,合照,啦",
        audioToSpeak = "大家看着镜头微笑一二三拍合照啦。"
    ),
    Exercise(
        id = "u268_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地图软件的路线导航非常精准好用",
        targetPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        targetTranslation = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        sentenceWithBlank = "____ 软件 的 路线 导航 非常 精准 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地图:Dìtú", "好用:hǎoyòng", "导航:dǎoháng", "非常:fēicháng"),
        correctAnswer = "地图,好用",
        audioToSpeak = "地图软件的路线导航非常精准好用。"
    ),
    Exercise(
        id = "u268_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家看着镜头微笑一二三拍合照啦",
        targetPinyin = "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la",
        targetTranslation = "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
        sentenceWithBlank = "____ 看着 镜头 微笑 一二三 拍 合照 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "啦:la", "合照:hézhào", "镜头:jìngtóu"),
        correctAnswer = "大家,啦",
        audioToSpeak = "大家看着镜头微笑一二三拍合照啦。"
    ),
    Exercise(
        id = "u268_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精准",
        targetPinyin = "jīngzhǔn",
        targetTranslation = "akurat / presisi",
        correctAnswer = "akurat / presisi",
        audioToSpeak = "精准",
        pictureOptions = listOf(
            PictureOption("u268_s5_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u268_s5_p1_p1_1", "akurat / presisi", "", R.drawable.art_target_goal, true),
            PictureOption("u268_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u268_s5_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u268_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镜头",
        targetPinyin = "jìngtóu",
        targetTranslation = "lensa kamera / adegan",
        correctAnswer = "lensa kamera / adegan",
        audioToSpeak = "镜头",
        pictureOptions = listOf(
            PictureOption("u268_s5_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s5_p1_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u268_s5_p1_p2_1", "lensa kamera / adegan", "", R.drawable.art_digi_camera, true),
            PictureOption("u268_s5_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u268_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s5_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u268_s5_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u268_s5_p1_q3_pc1_opt3", "sangat amat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u268_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s5_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u268_s5_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s5_p1_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u268_s5_p1_q3_pc2_opt1", "ekstrem", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u268_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s5_p1_q3_1", "精准", "jīngzhǔn", "akurat / presisi"),
            MatchPairItem("u268_s5_p1_q3_2", "镜头", "jìngtóu", "lensa kamera / adegan"),
            MatchPairItem("u268_s5_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s5_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akurat / presisi",
        sentenceWithBlank = "精准 (________)",
        targetHanzi = "精准",
        targetPinyin = "jīngzhǔn",
        correctAnswer = "jingzhun",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "精准"
    ),
    Exercise(
        id = "u268_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lensa kamera / adegan",
        sentenceWithBlank = "镜头 (________)",
        targetHanzi = "镜头",
        targetPinyin = "jìngtóu",
        correctAnswer = "jingtou",
        keyboardKeys = listOf("j", "i", "n", "g", "t", "o", "u", "a", "e", "b", "d", "h"),
        audioToSpeak = "镜头"
    ),
    Exercise(
        id = "u268_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地图 软件 的 路线 导航 非常 精准 好用",
        targetPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        targetTranslation = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        options = listOf(
            "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        audioToSpeak = "地图软件的路线导航非常精准好用。"
    ),
    Exercise(
        id = "u268_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 看着 镜头 微笑 一二三 拍 合照 啦",
        targetPinyin = "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la",
        targetTranslation = "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
        options = listOf(
            "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
        audioToSpeak = "大家看着镜头微笑一二三拍合照啦。"
    ),
    Exercise(
        id = "u268_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "地图 软件 的 路线 导航 非常 精准 好用",
        targetPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        targetTranslation = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        sentenceWithBlank = "Navigasi rute di aplikasi peta sangat ________ dan mudah dipakai.",
        options = listOf("ekstrem", "akurat", "hebat", "sangat amat"),
        correctAnswer = "akurat",
        audioToSpeak = "地图软件的路线导航非常精准好用。"
    ),
    Exercise(
        id = "u268_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.",
        targetHanzi = "地图 软件 的 路线 导航 非常 精准 好用",
        targetPinyin = "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng",
        wordChips = listOf("好用:hǎoyòng", "地图:Dìtú", "导航:dǎoháng", "非常:fēicháng", "软件:ruǎnjiàn", "的:de", "精准:jīngzhǔn", "路线:lùxiàn"),
        correctAnswer = "地图,软件,的,路线,导航,非常,精准,好用",
        illustrationRes = 0,
        audioToSpeak = "地图软件的路线导航非常精准好用。"
    ),
    Exercise(
        id = "u268_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua lihat ke lensa dan tersenyum, satu dua tiga, foto bersama!",
        targetHanzi = "大家 看着 镜头 微笑 一二三 拍 合照 啦",
        targetPinyin = "Dàjiā kànzhe jìngtóu wēixiào yī'èrsān pāi hézhào la",
        wordChips = listOf("合照:hézhào", "镜头:jìngtóu", "微笑:wēixiào", "拍:pāi", "看着:kànzhe", "一二三:yī'èrsān", "啦:la", "大家:Dàjiā"),
        correctAnswer = "大家,看着,镜头,微笑,一二三,拍,合照,啦",
        audioToSpeak = "大家看着镜头微笑一二三拍合照啦。"
    )
)

val bab268Stage5Part2Exercises = listOf(
    Exercise(
        id = "u268_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镜头",
        targetPinyin = "jìngtóu",
        targetTranslation = "lensa kamera / adegan",
        correctAnswer = "lensa kamera / adegan",
        audioToSpeak = "镜头",
        pictureOptions = listOf(
            PictureOption("u268_s5_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s5_p2_p1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u268_s5_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u268_s5_p2_p1_1", "lensa kamera / adegan", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u268_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄像头",
        targetPinyin = "shèxiàngtóu",
        targetTranslation = "kamera pengawas / webcam",
        correctAnswer = "kamera pengawas / webcam",
        audioToSpeak = "摄像头",
        pictureOptions = listOf(
            PictureOption("u268_s5_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u268_s5_p2_p2_1", "kamera pengawas / webcam", "", R.drawable.art_digi_camera, true),
            PictureOption("u268_s5_p2_p2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u268_s5_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u268_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s5_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u268_s5_p2_q3_pc1_opt2", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s5_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s5_p2_q3_pc1_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u268_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s5_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u268_s5_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s5_p2_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u268_s5_p2_q3_pc2_opt4", "ekstrem", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u268_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s5_p2_q3_1", "镜头", "jìngtóu", "lensa kamera / adegan"),
            MatchPairItem("u268_s5_p2_q3_2", "摄像头", "shèxiàngtóu", "kamera pengawas / webcam"),
            MatchPairItem("u268_s5_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s5_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lensa kamera / adegan",
        sentenceWithBlank = "镜头 (________)",
        targetHanzi = "镜头",
        targetPinyin = "jìngtóu",
        correctAnswer = "jingtou",
        keyboardKeys = listOf("j", "i", "n", "g", "t", "o", "u", "a", "e", "b", "d", "h"),
        audioToSpeak = "镜头"
    ),
    Exercise(
        id = "u268_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamera pengawas / webcam",
        sentenceWithBlank = "摄像头 (________)",
        targetHanzi = "摄像头",
        targetPinyin = "shèxiàngtóu",
        correctAnswer = "shexiangtou",
        keyboardKeys = listOf("s", "h", "e", "x", "i", "a", "n", "g", "t", "o", "u", "b"),
        audioToSpeak = "摄像头"
    ),
    Exercise(
        id = "u268_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "视频 会议 开始 前请 先 打开 电脑 摄像头",
        targetPinyin = "Shìpín huìyì kāishǐ qiánqǐng xiān dǎkāi diànnǎo shèxiàngtóu",
        targetTranslation = "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu.",
        options = listOf(
            "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu.",
        audioToSpeak = "视频会议开始前请先打开电脑摄像头。"
    ),
    Exercise(
        id = "u268_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "摄影师 换了 一个 长焦 镜头 拍 远处 飞鸟",
        targetPinyin = "Shèyǐngshī huànle yígè chángjiāo jìngtóu pāi yuǎnchù fēiniǎo",
        targetTranslation = "Fotografer mengganti lensa tele untuk memotret burung di kejauhan.",
        options = listOf(
            "Fotografer mengganti lensa tele untuk memotret burung di kejauhan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Fotografer mengganti lensa tele untuk memotret burung di kejauhan.",
        audioToSpeak = "摄影师换了一个长焦镜头拍远处飞鸟。"
    ),
    Exercise(
        id = "u268_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "视频 会议 开始 前请 先 打开 电脑 摄像头",
        targetPinyin = "Shìpín huìyì kāishǐ qiánqǐng xiān dǎkāi diànnǎo shèxiàngtóu",
        targetTranslation = "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu.",
        sentenceWithBlank = "Arti dari 「镜头」 adalah ________.",
        options = listOf("sangat amat", "hebat", "lensa kamera", "ekstrem"),
        correctAnswer = "lensa kamera",
        audioToSpeak = "视频会议开始前请先打开电脑摄像头。"
    ),
    Exercise(
        id = "u268_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum rapat video dimulai, nyalakan kamera komputer terlebih dahulu.",
        targetHanzi = "视频 会议 开始 前请 先 打开 电脑 摄像头",
        targetPinyin = "Shìpín huìyì kāishǐ qiánqǐng xiān dǎkāi diànnǎo shèxiàngtóu",
        wordChips = listOf("先:xiān", "摄像头:shèxiàngtóu", "电脑:diànnǎo", "前请:qiánqǐng", "视频:Shìpín", "开始:kāishǐ", "打开:dǎkāi", "会议:huìyì"),
        correctAnswer = "视频,会议,开始,前请,先,打开,电脑,摄像头",
        illustrationRes = 0,
        audioToSpeak = "视频会议开始前请先打开电脑摄像头。"
    ),
    Exercise(
        id = "u268_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Fotografer mengganti lensa tele untuk memotret burung di kejauhan.",
        targetHanzi = "摄影师 换了 一个 长焦 镜头 拍 远处 飞鸟",
        targetPinyin = "Shèyǐngshī huànle yígè chángjiāo jìngtóu pāi yuǎnchù fēiniǎo",
        wordChips = listOf("换了:huànle", "一个:yígè", "飞鸟:fēiniǎo", "镜头:jìngtóu", "远处:yuǎnchù", "摄影师:Shèyǐngshī", "长焦:chángjiāo", "拍:pāi"),
        correctAnswer = "摄影师,换了,一个,长焦,镜头,拍,远处,飞鸟",
        audioToSpeak = "摄影师换了一个长焦镜头拍远处飞鸟。"
    )
)
