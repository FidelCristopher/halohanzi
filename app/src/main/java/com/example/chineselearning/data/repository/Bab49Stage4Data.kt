package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab49Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (差不多 -> hampir sama / mirip)
    Exercise(
        id = "u49_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        targetTranslation = "hampir sama",
        correctAnswer = "hampir sama",
        audioToSpeak = "差不多",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_opt1", "hampir sama", "", R.drawable.art_child_boy, true),
            PictureOption("u49_s4_p1_opt2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u49_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u49_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Suhu tertinggi hampir sama 30 derajat.)
    Exercise(
        id = "u49_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu tertinggi kira-kira hampir sama di kisaran tiga puluh derajat.",
        targetHanzi = "最高 气温 差不多 都 在 三十 度 。",
        targetPinyin = "Zuìgāo qìwēn chàbuduō dōu zài sānshí dù .",
        wordChips = listOf("最高:Zuìgāo", "气温:qìwēn", "差不多:chàbuduō", "都:dōu", "在:zài", "三十:sānshí", "度:dù", "。:."),
        correctAnswer = "最高,气温,差不多,都,在,三十,度,。",
        audioToSpeak = "这两天测量的最高室外气温差不多都在三十度左右。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mirip & Berubah)
    Exercise(
        id = "u49_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p1_m1", "差不多", "chàbuduō", "hampir mirip"),
            MatchPairItem("u49_s4_p1_m2", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s4_p1_m3", "气温", "qìwēn", "suhu temperatur"),
            MatchPairItem("u49_s4_p1_m4", "迅速", "xùnsù", "sangat cepat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (hampir sama -> chàbuduō)
    Exercise(
        id = "u49_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir sama / mirip",
        sentenceWithBlank = "差不多 (________)",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        correctAnswer = "chabuduo",
        keyboardKeys = listOf("c", "h", "a", "b", "u", "d", "o", "e", "i", "g", "j", "l"),
        audioToSpeak = "差不多"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca di atas pegunungan tinggi berubah amat cepat.",
        targetHanzi = "高山 上 的 天气 变化 极为 迅速 。",
        targetPinyin = "Gāoshān shang de tiānqì biànhuà jíwéi xùnsù .",
        wordChips = listOf("高山:Gāoshān", "上:shang", "的:de", "天气:tiānqì", "变化:biànhuà", "极为:jíwéi", "迅速:xùnsù", "。:."),
        correctAnswer = "高山,上,的,天气,变化,极为,迅速,。",
        illustrationRes = 0,
        audioToSpeak = "高山上的天气变化多端，常常是上午晴朗下午大雪。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 季节 昼夜 温差 变化 非常 明显 。",
        targetPinyin = "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .",
        targetTranslation = "Musim ini selisih suhu siang malam berubah nyata.",
        correctAnswer = "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .\n这个 季节 昼夜 温差 变化 非常 明显 。",
        options = listOf(
            "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .\n这个 季节 昼夜 温差 变化 非常 明显 。",
            "Nàge dìqū sìjì jiàngshuǐ bōdòng xiāngduì jùliè .\n那个 地区 四季 降水 波动 相对 剧烈 。",
            "Zhètiáo shānmài dōngxī zhíbèi fēnbù jíqí xuánshū .\n这条 山脉 东西 植被 分布 极其 悬殊 。"
        ),
        audioToSpeak = "这个季节昼夜温差变化非常明显。"
    ),

    // 7. Soal 7: Pilihan Gambar (变化 -> perubahan iklim)
    Exercise(
        id = "u49_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        targetTranslation = "perubahan",
        correctAnswer = "perubahan",
        audioToSpeak = "变化",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_opt7_1", "perubahan", "", R.drawable.ic_weather_forecast, true),
            PictureOption("u49_s4_p1_opt7_2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (perubahan -> biànhuà)
    Exercise(
        id = "u49_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perubahan",
        sentenceWithBlank = "变化 (________)",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        correctAnswer = "bianhua",
        keyboardKeys = listOf("b", "i", "a", "n", "h", "u", "e", "o", "d", "g", "j", "l"),
        audioToSpeak = "变化"
    ),

    // 9. Soal 9: Susun Kalimat (Waktu berangkat kita kira-kira sama dengan mereka.)
    Exercise(
        id = "u49_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu berangkat kami kira-kira hampir sama dengan mereka.",
        targetHanzi = "我们 的 出发 时间 和 他们 差不多 。",
        targetPinyin = "Wǒmen de chūfā shíjiān hé tāmen chàbuduō .",
        wordChips = listOf("我们:Wǒmen", "的:de", "出发:chūfā", "时间:shíjiān", "和:hé", "他们:tāmen", "差不多:chàbuduō", "。:."),
        correctAnswer = "我们,的,出发,时间,和,他们,差不多,。",
        audioToSpeak = "我们的出发时间和他们差不多。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mirip & Perubahan)
    Exercise(
        id = "u49_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p1_m10_1", "差不多", "chàbuduō", "hampir mirip"),
            MatchPairItem("u49_s4_p1_m10_2", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s4_p1_m3", "温差", "wēnchā", "selisih suhu"),
            MatchPairItem("u49_s4_p1_m4", "明显", "míngxiǎn", "nyata jelas")
        )
    )
)

val bab49Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (变 -> berubah wujud)
    Exercise(
        id = "u49_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变",
        targetPinyin = "biàn",
        targetTranslation = "berubah",
        correctAnswer = "berubah",
        audioToSpeak = "变",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_opt1", "berubah", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s4_p2_opt2", "hangat", "", R.drawable.ic_sun_morning, false),
            PictureOption("u49_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Langit mendadak berubah gelap mau hujan.)
    Exercise(
        id = "u49_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna langit mendadak berubah gelap, segera mau turun hujan.",
        targetHanzi = "天色 突然 变 暗 ， 马上 要 下雨 。",
        targetPinyin = "Tiānsè tūrán biàn àn , mǎshàng yào xiàyǔ .",
        wordChips = listOf("天色:Tiānsè", "突然:tūrán", "变:biàn", "暗:àn", "，:,", "马上:mǎshàng", "要:yào", "下雨:xiàyǔ", "。:."),
        correctAnswer = "天色,突然,变,暗,，,马上,要,下雨,。",
        audioToSpeak = "天色突然变暗了，看起来马上就要下一场暴风雨。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berubah & Amat Sangat)
    Exercise(
        id = "u49_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p2_m1", "变", "biàn", "berubah / menjadi"),
            MatchPairItem("u49_s4_p2_m2", "极", "jí", "amat sangat"),
            MatchPairItem("u49_s4_p2_m3_1", "暖和", "nuǎnhuo", "hangat nyaman"),
            MatchPairItem("u49_s4_p2_m4", "严寒", "yánhán", "dingin beku")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berubah -> biàn)
    Exercise(
        id = "u49_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah / menjadi",
        sentenceWithBlank = "变 (________)",
        targetHanzi = "变",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "变"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum semangkuk sup panas terasa hangat sekali.",
        targetHanzi = "喝 一 碗 热 汤 感觉 暖和 极了 。",
        targetPinyin = "Hē yì wǎn rè tāng gǎnjué nuǎnhuo jíle .",
        wordChips = listOf("喝:Hē", "一:yì", "碗:wǎn", "热:rè", "汤:tāng", "感觉:gǎnjué", "暖和:nuǎnhuo", "极了:jíle", "。:."),
        correctAnswer = "喝,一,碗,热,汤,感觉,暖和,极了,。",
        illustrationRes = 0,
        audioToSpeak = "在冰雪天地里吃一碗热腾腾的汤面，感觉暖和极了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
        targetPinyin = "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .",
        targetTranslation = "Di luar angin menderu, suhu benar-benar amat dingin.",
        correctAnswer = "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .\n外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
        options = listOf(
            "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .\n外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
            "Shìnèi lúhuǒ xióngxióng , mǎnwū zhēnshì nuǎn jíle .\n室内 炉火 熊熊 ， 满屋 真是 暖 极了 。",
            "Jiētóu luógǔ xuāntiān , jiérì zhēnshì nào jíle .\n街头 锣鼓 喧天 ， 节日 真是 闹 极了 。"
        ),
        audioToSpeak = "外面寒风呼啸，气温真是冷极了。"
    ),

    // 7. Soal 7: Pilihan Gambar (极 -> amat sangat)
    Exercise(
        id = "u49_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极",
        targetPinyin = "jí",
        targetTranslation = "amat sangat",
        correctAnswer = "amat sangat",
        audioToSpeak = "极",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_opt7_1", "amat sangat", "", R.drawable.art_weather_cold, true),
            PictureOption("u49_s4_p2_opt7_2", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u49_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u49_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (amat sangat -> jí)
    Exercise(
        id = "u49_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "amat sangat",
        sentenceWithBlank = "极 (________)",
        targetHanzi = "极",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "极"
    ),

    // 9. Soal 9: Susun Kalimat (Hidup makin indah, bahagia sekali.)
    Exercise(
        id = "u49_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidup menjadi makin indah, bahagia amat sangat.",
        targetHanzi = "生活 变得 越来越 美好 ， 幸福 极了 。",
        targetPinyin = "Shēnghuó biànde yuèláiyuè měihǎo , xìngfú jíle .",
        wordChips = listOf("生活:Shēnghuó", "变得:biànde", "越来越:yuèláiyuè", "美好:měihǎo", "，:,", "幸福:xìngfú", "极了:jíle", "。:."),
        correctAnswer = "生活,变得,越来越,美好,，,幸福,极了,。",
        audioToSpeak = "生活变得越来越美好，幸福极了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berubah & Amat Sangat)
    Exercise(
        id = "u49_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p2_m10_1", "变", "biàn", "berubah wujud"),
            MatchPairItem("u49_s4_p2_m10_2", "极", "jí", "amat sangat"),
            MatchPairItem("u49_s4_p2_m3", "天色", "tiānsè", "warna langit"),
            MatchPairItem("u49_s4_p2_m4", "呼啸", "hūxiào", "menderu")
        )
    )
)
