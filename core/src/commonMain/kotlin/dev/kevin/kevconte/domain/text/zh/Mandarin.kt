package dev.kevin.kevconte.domain.text.zh

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.text.Act
import dev.kevin.kevconte.domain.text.Lexicon
import dev.kevin.kevconte.domain.text.Name
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.ThingWords
import dev.kevin.kevconte.domain.text.at
import dev.kevin.kevconte.domain.text.by
import dev.kevin.kevconte.domain.text.capitalized
import dev.kevin.kevconte.domain.text.line

/** Le mandarin (chinois simplifié). */
object Mandarin : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("阿娃", true),
            ActorKind.KOFI to Name("科菲", false),
            ActorKind.MAMIE to Name("阿乔阿奶奶", true),
            ActorKind.MOUSSA to Name("穆萨叔叔", false),
            ActorKind.CHEVRE to Name("山羊", true),
            ActorKind.POULE to Name("母鸡", true),
            ActorKind.CHIEN to Name("小狗", false),
            ActorKind.SINGE to Name("猴子", false),
            ActorKind.CHAT to Name("小猫", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "太阳",
                    "它",
                    listOf(
                        "刚升起",
                        "高挂天空",
                        "正在落下",
                        "落山",
                    ),
                    "太阳先升起，再升高，然后落下。",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "陶罐",
                    "它",
                    listOf(
                        "完好",
                        "有裂缝",
                        "碎掉",
                    ),
                    "碎掉的陶罐不会自己粘好。",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "鸡蛋",
                    "它",
                    listOf(
                        "完好",
                        "有裂缝",
                        "孵开",
                    ),
                    "孵开的蛋壳不会再合上。",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "芒果",
                    "它",
                    listOf(
                        "完整",
                        "被咬过",
                        "吃光",
                    ),
                    "咬过的芒果不会长回去。",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "芒果树",
                    "它",
                    listOf(
                        "挂着三个芒果",
                        "挂着两个芒果",
                        "挂着一个芒果",
                        "一个芒果也没有",
                    ),
                    "摘下的芒果不会回到树上。",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "篮子",
                    "它",
                    listOf(
                        "空着",
                        "装了一半",
                        "装满",
                    ),
                    "采摘的时候，篮子会越装越满。",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "植物",
                    "它",
                    listOf(
                        "刚播种",
                        "发芽",
                        "开花",
                    ),
                    "植物只会长大，不会变小。",
                ),
            ThingKind.FEU to
                ThingWords(
                    "火堆",
                    "它",
                    listOf(
                        "没点燃",
                        "熊熊燃烧",
                        "只剩余烬",
                    ),
                    "先有火焰，后有余烬。",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "盘子",
                    "它",
                    listOf(
                        "装满",
                        "吃了一些",
                        "见底",
                    ),
                    "吃掉的东西不会回到盘子里。",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "风筝",
                    "它",
                    listOf(
                        "是一堆零件",
                        "装好",
                        "飞上天",
                    ),
                    "风筝要先装好，才能放飞。",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "礼物",
                    "它",
                    listOf(
                        "包着",
                        "拆开",
                    ),
                    "拆开的礼物不会自己包回去。",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "球",
                    "它",
                    listOf(
                        "鼓鼓的",
                        "破掉",
                    ),
                    "破了的球不会自己鼓起来。",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "冰淇淋",
                    "它",
                    listOf(
                        "完整",
                        "正在融化",
                        "化掉",
                    ),
                    "冰淇淋在太阳下会融化，不会重新冻上。",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "布料",
                    "它",
                    listOf(
                        "整块",
                        "裁好",
                        "缝好",
                    ),
                    "裁缝先裁布，再缝制。",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "蜡烛",
                    "它",
                    listOf(
                        "崭新",
                        "烧了一半",
                        "烧完",
                    ),
                    "蜡烛越烧越短。",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "院子里",
            Backdrop.MARCHE to "集市上",
            Backdrop.CHAMP to "田野里",
            Backdrop.RIVIERE to "河边",
            Backdrop.BROUSSE to "草原上",
            Backdrop.ECOLE to "学校里",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "${it}的有趣一天" },
            { "${it}的故事" },
            { "${it}的今日故事" },
            { "${it}的冒险" },
        )

    override val endings: List<String> =
        listOf(
            "说书人最后说：“克里克！”——“克拉克！”",
            "故事就这样结束了，谁也没有说谎。",
            "直到今天，大家说起来还会笑。",
            "故事讲完了：现在轮到你讲一个了！",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("太阳高高升上天空。"),
                    line("太阳开始落山了。"),
                    at { "夜幕降临在$it。" },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()}撞到了陶罐：罐子裂了。" },
                    line("咔嚓！陶罐碎了。"),
                ),
            ThingKind.OEUF to
                listOf(
                    line("笃笃：蛋裂开了。"),
                    line("一只小鸡从蛋里钻出来了！"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()}咬了一口芒果。" },
                    by { "${it.name.capitalized()}把芒果吃得只剩下核。" },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()}摘下第一个芒果。" },
                    by { "${it.name.capitalized()}又摘了第二个。" },
                    by { "${it.name.capitalized()}摘下最后一个芒果。" },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()}往篮子里放水果。" },
                    line("篮子装满了！"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("一棵嫩芽钻出了地面。"),
                    line("植物开花了。"),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()}点燃了火堆。" },
                    line("火堆只剩下余烬了。"),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()}尝了尝盘子里的菜。" },
                    by { "${it.name.capitalized()}把盘子吃得精光。" },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()}把风筝装好了。" },
                    line("风筝飞起来了！"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()}拆开了礼物。" },
                ),
            ThingKind.BALLON to
                listOf(
                    line("噗嗤！球瘪了。"),
                ),
            ThingKind.GLACE to
                listOf(
                    line("冰淇淋开始融化了。"),
                    line("冰淇淋化掉了。"),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()}裁好了布料。" },
                    by { "${it.name.capitalized()}缝好了布料。" },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("蜡烛慢慢融化。"),
                    line("蜡烛熄灭了。"),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()}站着" },
            Pose.MARCHE to { "${it.name.capitalized()}在走路" },
            Pose.COURT to { "${it.name.capitalized()}在奔跑" },
            Pose.ASSIS to { "${it.name.capitalized()}坐着" },
            Pose.DORT to { "${it.name.capitalized()}在睡觉" },
            Pose.SAUTE to { "${it.name.capitalized()}在跳" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_ZH_A + TALES_ZH_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "从前，在$place，有${hero.name}和${friend.name}。"

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun}：第${early}张图里$high，第${late}张图里$low。所以第${late}张图在前。"

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "第${late}张图里，${thing.noun}还$low，可第${early}张图里，${thing.pronoun}已经${high}了！"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun}$state"

    override fun sentences(parts: List<String>): String = parts.joinToString("。", postfix = "。")

    override fun ending(
        text: String,
        ending: String,
    ): String = "$text$ending"
}
