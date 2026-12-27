package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage5Part1Exercises = listOf(
    Exercise(
        id = "u170_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预报",
        targetPinyin = "yùbào",
        targetTranslation = "prakiraan / ramalan",
        correctAnswer = "prakiraan / ramalan",
        audioToSpeak = "预报",
        pictureOptions = listOf(
            PictureOption("u170_s5_p1_opt1_1", "prakiraan / ramalan", "", R.drawable.art_gram_future, true),
            PictureOption("u170_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u170_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        targetTranslation = "memamerkan",
        correctAnswer = "memamerkan",
        audioToSpeak = "展出",
        pictureOptions = listOf(
            PictureOption("u170_s5_p1_opt2_1", "memamerkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u170_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u170_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s5_p1_m3_1", "预报", "yùbào", "prakiraan / ramalan"),
            MatchPairItem("u170_s5_p1_m3_2", "展出", "zhǎnchū", "memamerkan"),
            MatchPairItem("u170_s5_p1_m3_3", "直播", "zhíbō", "siaran langsung"),
            MatchPairItem("u170_s5_p1_m3_4", "志愿者", "zhìyuànzhě", "sukarelawan")
        )
    ),

    Exercise(
        id = "u170_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prakiraan / ramalan",
        sentenceWithBlank = "预报 (________)",
        targetHanzi = "预报",
        targetPinyin = "yùbào",
        correctAnswer = "yubao",
        keyboardKeys = listOf("y", "u", "b", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "预报"
    ),

    Exercise(
        id = "u170_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memamerkan",
        sentenceWithBlank = "展出 (________)",
        targetHanzi = "展出",
        targetPinyin = "zhǎnchū",
        correctAnswer = "zhanchu",
        keyboardKeys = listOf("z", "h", "a", "n", "c", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "展出"
    ),

    Exercise(
        id = "u170_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 预报 说 明天 下午 可能 会 下 大雨 。",
        targetPinyin = "Tiānqì yùbào shuō míngtiān xiàwǔ kěnéng huì xià dàyǔ .",
        targetTranslation = "Prakiraan cuaca bilang besok sore mungkin akan turun hujan deras.",
        correctAnswer = "Prakiraan cuaca bilang besok sore mungkin akan turun hujan deras.",
        audioToSpeak = "天气预报说明天下午可能会下大雨。",
        options = listOf(
            "Prakiraan cuaca bilang besok sore mungkin akan turun hujan deras.",
            "Museum ini memamerkan ratusan foto sejarah kota.",
            "Malam ini ada siaran langsung konser amal di internet.",
            "Banyak mahasiswa mendaftar menjadi sukarelawan pameran."
        )
    ),

    Exercise(
        id = "u170_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "博物馆 下周 将 展出 一 批 珍贵 的 历史 照片 。",
        targetPinyin = "Bówùguǎn xiàzhōu jiāng zhǎnchū yì pī zhēnguì de lìshǐ zhàopiàn .",
        targetTranslation = "Museum minggu depan akan memamerkan sejumlah foto sejarah yang berharga.",
        correctAnswer = "Museum minggu depan akan memamerkan sejumlah foto sejarah yang berharga.",
        illustrationRes = 0,
        audioToSpeak = "博物馆下周将展出一批珍贵的历史照片。",
        options = listOf(
            "Museum minggu depan akan memamerkan sejumlah foto sejarah yang berharga.",
            "Jangan lupa cek prakiraan cuaca sebelum berangkat.",
            "Ia sering menonton siaran langsung berita pagi.",
            "Para sukarelawan membantu mengarahkan pengunjung."
        )
    ),

    Exercise(
        id = "u170_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar rumah saya terbiasa melihat prakiraan cuaca dulu.",
        targetHanzi = "出门 前 我 习惯 先 看 一下 天气 预报 。",
        targetPinyin = "Chūmén qián wǒ xíguàn xiān kàn yíxià tiānqì yùbào .",
        wordChips = listOf("出门:Chūmén", "前:qián", "我:wǒ", "习惯:xíguàn", "先:xiān", "看:kàn", "一下:yíxià", "天气:tiānqì", "预报:yùbào", "。:."),
        correctAnswer = "出门,前,我,习惯,先,看,一下,天气,预报,。",
        illustrationRes = 0,
        audioToSpeak = "出门前我习惯先看一下天气预报。"
    ),

    Exercise(
        id = "u170_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran fotografi kali ini memamerkan lebih dari dua ratus karya.",
        targetHanzi = "这 次 摄影 展 展出 了 两百 多 幅 作品 。",
        targetPinyin = "Zhè cì shèyǐng zhǎn zhǎnchū le liǎngbǎi duō fú zuòpǐn .",
        wordChips = listOf("这:Zhè", "次:cì", "摄影:shèyǐng", "展:zhǎn", "展出:zhǎnchū", "了:le", "两百:liǎngbǎi", "多:duō", "幅:fú", "作品:zuòpǐn", "。:."),
        correctAnswer = "这,次,摄影,展,展出,了,两百,多,幅,作品,。",
        audioToSpeak = "这次摄影展展出了两百多幅作品。"
    ),

    Exercise(
        id = "u170_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabarnya prakiraan cuaca hari ini sangat akurat.",
        targetHanzi = "听说 今天 的 预报 非常 准确 。",
        targetPinyin = "Tīngshuō jīntiān de yùbào fēicháng zhǔnquè .",
        wordChips = listOf("听说:Tīngshuō", "今天:jīntiān", "的:de", "预报:yùbào", "非常:fēicháng", "准确:zhǔnquè", "。:."),
        correctAnswer = "听说,今天,的,预报,非常,准确,。",
        audioToSpeak = "听说今天的预报非常准确。"
    )
)

val bab170Stage5Part2Exercises = listOf(
    Exercise(
        id = "u170_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        targetTranslation = "siaran langsung",
        correctAnswer = "siaran langsung",
        audioToSpeak = "直播",
        pictureOptions = listOf(
            PictureOption("u170_s5_p2_opt1_1", "siaran langsung", "", R.drawable.art_digi_camera, true),
            PictureOption("u170_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "志愿者",
        targetPinyin = "zhìyuànzhě",
        targetTranslation = "sukarelawan",
        correctAnswer = "sukarelawan",
        audioToSpeak = "志愿者",
        pictureOptions = listOf(
            PictureOption("u170_s5_p2_opt2_1", "sukarelawan", "", R.drawable.art_person_murid, true),
            PictureOption("u170_s5_p2_opt2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u170_s5_p2_opt2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u170_s5_p2_opt2_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u170_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s5_p2_m3_1", "预报", "yùbào", "prakiraan / ramalan"),
            MatchPairItem("u170_s5_p2_m3_2", "展出", "zhǎnchū", "memamerkan"),
            MatchPairItem("u170_s5_p2_m3_3", "直播", "zhíbō", "siaran langsung"),
            MatchPairItem("u170_s5_p2_m3_4", "志愿者", "zhìyuànzhě", "sukarelawan")
        )
    ),

    Exercise(
        id = "u170_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siaran langsung",
        sentenceWithBlank = "直播 (________)",
        targetHanzi = "直播",
        targetPinyin = "zhíbō",
        correctAnswer = "zhibo",
        keyboardKeys = listOf("z", "h", "i", "b", "o", "a", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "直播"
    ),

    Exercise(
        id = "u170_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sukarelawan",
        sentenceWithBlank = "志愿者 (________)",
        targetHanzi = "志愿者",
        targetPinyin = "zhìyuànzhě",
        correctAnswer = "zhiyuanzhe",
        keyboardKeys = listOf("z", "h", "i", "y", "u", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "志愿者"
    ),

    Exercise(
        id = "u170_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 八点 电视台 会 直播 这 场 篮球 比赛 。",
        targetPinyin = "Jīnwǎn bādiǎn diànshìtái huì zhíbō zhè chǎng lánqiú bǐsài .",
        targetTranslation = "Malam ini pukul delapan stasiun TV akan menyiarkan langsung pertandingan basket ini.",
        correctAnswer = "Malam ini pukul delapan stasiun TV akan menyiarkan langsung pertandingan basket ini.",
        audioToSpeak = "今晚八点电视台会直播这场篮球比赛。",
        options = listOf(
            "Malam ini pukul delapan stasiun TV akan menyiarkan langsung pertandingan basket ini.",
            "Para sukarelawan membagikan brosur di pintu masuk.",
            "Prakiraan cuaca besok cerah sepanjang hari.",
            "Lukisan anak-anak itu dipamerkan di balai kota."
        )
    ),

    Exercise(
        id = "u170_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "许多 大学生 利用 假期 当 社区 志愿者 。",
        targetPinyin = "Xǔduō dàxuéshēng lìyòng jiàqī dāng shèqū zhìyuànzhě .",
        targetTranslation = "Banyak mahasiswa memanfaatkan liburan untuk menjadi sukarelawan komunitas.",
        correctAnswer = "Banyak mahasiswa memanfaatkan liburan untuk menjadi sukarelawan komunitas.",
        illustrationRes = 0,
        audioToSpeak = "许多大学生利用假期当社区志愿者。",
        options = listOf(
            "Banyak mahasiswa memanfaatkan liburan untuk menjadi sukarelawan komunitas.",
            "Siaran langsung peluncuran buku itu ditonton ribuan orang.",
            "Prakiraan cuaca menyebutkan suhu akan turun malam ini.",
            "Barang antik tersebut baru pertama kali dipamerkan."
        )
    ),

    Exercise(
        id = "u170_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang menonton siaran langsung berita di ponsel.",
        targetHanzi = "我 正在 手机 上 看 一 场 新闻 直播 。",
        targetPinyin = "Wǒ zhèngzài shǒujī shàng kàn yì chǎng xīnwén zhíbō .",
        wordChips = listOf("我:Wǒ", "正在:zhèngzài", "手机:shǒujī", "上:shàng", "看:kàn", "一:yì", "场:chǎng", "新闻:xīnwén", "直播:zhíbō", "。:."),
        correctAnswer = "我,正在,手机,上,看,一,场,新闻,直播,。",
        illustrationRes = 0,
        audioToSpeak = "我正在手机上看一场新闻直播。"
    ),

    Exercise(
        id = "u170_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para sukarelawan yang ramah memberikan banyak bantuan kepada semua orang.",
        targetHanzi = "热情 的 志愿者 为 大家 提供 了 很 多 帮助 。",
        targetPinyin = "Rèqíng de zhìyuànzhě wèi dàjiā tígōng le hěn duō bāngzhù .",
        wordChips = listOf("热情:Rèqíng", "的:de", "志愿者:zhìyuànzhě", "为:wèi", "大家:dàjiā", "提供:tígōng", "了:le", "很:hěn", "多:duō", "帮助:bāngzhù", "。:."),
        correctAnswer = "热情,的,志愿者,为,大家,提供,了,很,多,帮助,。",
        audioToSpeak = "热情的志愿者为大家提供了很多帮助。"
    ),

    Exercise(
        id = "u170_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau kamu punya waktu, boleh mendaftar menjadi sukarelawan.",
        targetHanzi = "如果 你 有 时间 ， 可以 来 报名 当 志愿者 。",
        targetPinyin = "Rúguǒ nǐ yǒu shíjiān , kěyǐ lái bàomíng dāng zhìyuànzhě .",
        wordChips = listOf("如果:Rúguǒ", "你:nǐ", "有:yǒu", "时间:shíjiān", "，:,", "可以:kěyǐ", "来:lái", "报名:bàomíng", "当:dāng", "志愿者:zhìyuànzhě", "。:."),
        correctAnswer = "如果,你,有,时间,，,可以,来,报名,当,志愿者,。",
        audioToSpeak = "如果你有时间，可以来报名当志愿者。"
    )
)
