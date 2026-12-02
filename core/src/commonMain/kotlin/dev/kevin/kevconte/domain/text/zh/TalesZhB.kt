package dev.kevin.kevconte.domain.text.zh

import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TaleId.AWA_GOURMANDE
import dev.kevin.kevconte.domain.model.TaleId.BALLON_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.BATAILLE_EAU
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_AUBE
import dev.kevin.kevconte.domain.model.TaleId.CADEAU_MARIES
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_NUIT
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_INNOCENTE
import dev.kevin.kevconte.domain.model.TaleId.DERNIER_CONTE
import dev.kevin.kevconte.domain.model.TaleId.DESSERT_TONTON
import dev.kevin.kevconte.domain.model.TaleId.FETE_VILLAGE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_GRILLEE
import dev.kevin.kevconte.domain.model.TaleId.GLACE_SEAU
import dev.kevin.kevconte.domain.model.TaleId.GRANDE_JOURNEE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GRAND_GOUTER
import dev.kevin.kevconte.domain.model.TaleId.GRAND_MATCH
import dev.kevin.kevconte.domain.model.TaleId.LONGUE_JOURNEE_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.MAMAN_KOFI
import dev.kevin.kevconte.domain.model.TaleId.MAMIE_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.NOYAU_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.NUIT_POULE
import dev.kevin.kevconte.domain.model.TaleId.PAGNE_MOUILLE
import dev.kevin.kevconte.domain.model.TaleId.PIOU_NOIR
import dev.kevin.kevconte.domain.model.TaleId.POMPE_INUTILE
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_ASTRONOME
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_CHIEN
import dev.kevin.kevconte.domain.model.TaleId.RONFLEUR_BROUSSE
import dev.kevin.kevconte.domain.model.TaleId.SINGE_VOLEUR
import dev.kevin.kevconte.domain.model.TaleId.TAMBOUR_NUIT
import dev.kevin.kevconte.domain.model.TaleId.VEILLEE_TAMBOUR
import dev.kevin.kevconte.domain.model.TaleId.VENT_MIDI
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.tale

/** Les contes des veillées 4 à 6, en mandarin. */
internal val TALES_ZH_B: Map<TaleId, TaleText> =
    mapOf(
        CHEVRE_INNOCENTE to
            tale(
                "无辜的山羊",
                "天刚亮，阿娃去草原上摘芒果。",
                "第一个芒果放进了篮子。",
                "中午很热：阿娃在树荫下歇一歇。",
                "山羊摇了摇树：一个芒果掉下来……正好掉进它嘴里。",
                "阿娃摘下最后一个：篮子满了。",
                "傍晚，山羊一路跟着她回家，一脸无辜。",
            ),
        RONFLEUR_BROUSSE to
            tale(
                "草原上的打呼噜声",
                "傍晚，穆萨叔叔搭好营地，点上一根新蜡烛。",
                "篝火噼啪作响。",
                "夜幕笼罩了草原。",
                "蜡烛慢慢融化。",
                "火堆只剩下余烬了。",
                "蜡烛灭了：听，有狮子在打呼噜……不对，是叔叔！",
            ),
        POUSSIN_CHIEN to
            tale(
                "小狗的小鸡",
                "天刚亮，母鸡把蛋藏在高高的草丛里。",
                "中午，小狗到处嗅来嗅去。",
                "笃！蛋裂开了。",
                "太阳落山了，母鸡还在孵蛋。",
                "一只小鸡钻了出来，毛乱蓬蓬的。",
                "夜里，小狗守在一旁：现在这也算是它的小鸡了。",
            ),
        VENT_MIDI to
            tale(
                "中午的风",
                "天刚亮，科菲带上一只没装好的风筝和一个芒果。",
                "他在猴面包树下把风筝装好。",
                "歇一会儿：咬一口芒果。",
                "中午：终于起风了！",
                "风筝飞得好高好高。",
                "就在这时，猴子把芒果吃完了。",
            ),
        GRAND_GOUTER to
            tale(
                "丰盛的点心",
                "奶奶带着点心来到草原上。",
                "冰淇淋开始融化了。",
                "惊喜：给科菲的礼物，一支竹笛！",
                "大家开始吃甜甜圈。",
                "冰淇淋化掉了，算了吧。",
                "盘子空了：猴子抓着礼物的包装纸跑了。",
            ),
        POMPE_INUTILE to
            tale(
                "没用的打气筒",
                "早上，阿娃有一个球，科菲有一份礼物。",
                "科菲拆开礼物：一个自行车打气筒！",
                "中午：草原上的大比赛。",
                "球扎在了一根金合欢的刺上。",
                "傍晚，科菲得意地拿出了打气筒。",
                "可是打气筒补不了破掉的球！到了夜里他们还在笑。",
            ),
        NOYAU_MAMIE to
            tale(
                "奶奶的芒果核",
                "奶奶把一个芒果藏在陶罐上面。",
                "猴子拍了拍罐子：陶罐裂了！",
                "傍晚，它拿着一块石头回来了。",
                "咔嚓！陶罐碎了。",
                "猴子得意洋洋地咬着芒果。",
                "只剩下果核：奶奶把它种了下去。总有一天，会长出一棵芒果树！",
            ),
        TAMBOUR_NUIT to
            tale(
                "夜里的鼓声",
                "夜里，穆萨叔叔拿出他的鼓和一根新蜡烛。",
                "大家分着吃花生。",
                "咚咚：蜡烛慢慢融化。",
                "一颗花生也不剩了！",
                "蜡烛烧完了。",
                "于是大家生起一堆火，鼓声一直响到天亮！",
            ),
        GLACE_SEAU to
            tale(
                "桶底下的冰淇淋",
                "早上，科菲把一支冰淇淋藏起来，留着待会儿吃。",
                "中午：天非常热。",
                "冰淇淋偷偷地开始融化。",
                "为了打发时间，科菲去玩……把球弄破了。",
                "傍晚到了：科菲去拿他的冰淇淋。",
                "只剩一摊粉红色的水：小猫舔着胡子。",
            ),
        LONGUE_JOURNEE_MAMIE to
            tale(
                "奶奶忙碌的一天",
                "奶奶今天有三件事要做。",
                "首先，裁好花布裙。",
                "小猫跳到陶罐上：罐子裂了。",
                "科菲偷偷尝了尝盘子里的菜。",
                "奶奶缝完了。",
                "盘子空了：科菲吃得饱饱的，裹着新花布裙睡着了！",
            ),
        MAMAN_KOFI to
            tale(
                "科菲妈妈",
                "天刚亮，母鸡的蛋一路滚到了河边。",
                "中午，母鸡咯咯叫着到处找。",
                "科菲在芦苇丛里找到了它：已经裂开了！",
                "傍晚，他一路跑着把蛋送回去。",
                "小鸡钻了出来……就在科菲的手里。",
                "从那天夜里起，小鸡就认定科菲是它的妈妈。",
            ),
        DESSERT_TONTON to
            tale(
                "叔叔的甜点",
                "穆萨叔叔在准备一场盛宴。",
                "他生起了火。",
                "他尝了尝当甜点的芒果，就尝一点点。",
                "客人们开始大吃起来。",
                "火堆只剩下余烬了。",
                "盘子空了，该吃甜点了……可叔叔已经把芒果尝到只剩核了！",
            ),
        CERF_VOLANT_NUIT to
            tale(
                "夜里的风筝",
                "傍晚，阿娃想在星空下放风筝。",
                "她和科菲一起把风筝装好。",
                "天黑了。",
                "他们检查绳结的时候，蜡烛在慢慢融化。",
                "风筝飞进了黑夜。",
                "蜡烛烧完了：什么也看不见，但能听到风筝啪啪作响！",
            ),
        BEIGNETS_AUBE to
            tale(
                "清晨的甜甜圈",
                "天刚亮，奶奶把一盘甜甜圈放在灶台边。",
                "她生火煮茶。",
                "中午：邻居们来了。",
                "每人拿了一个甜甜圈。",
                "火慢慢熄了。",
                "盘子空了：奶奶自己一个都没吃上！可她还是笑呵呵的。",
            ),
        BATAILLE_EAU to
            tale(
                "水仗",
                "河边过节的日子。",
                "球被芦苇扎破了。",
                "冰淇淋在阿娃手里化了。",
                "科菲的船桨撞到了陶罐。",
                "冰淇淋化掉了。",
                "陶罐碎了：节日变成了一场大水仗！",
            ),
        AWA_GOURMANDE to
            tale(
                "贪吃的阿娃",
                "奶奶有一棵芒果树；阿娃还偷偷留着一个芒果。",
                "科菲摘下一个芒果放进篮子。",
                "阿娃咬了一口她留着的芒果。",
                "猴子摘下了下一个。",
                "最后一个放进篮子：满了！",
                "阿娃吃完了自己的……又馋馋地盯着篮子。",
            ),
        VEILLEE_TAMBOUR to
            tale(
                "鼓声之夜",
                "傍晚，奶奶点上一根新蜡烛：村里的人都聚过来了。",
                "大篝火点起来了。",
                "天已经漆黑一片。",
                "奶奶的蜡烛烧掉了一半。",
                "火堆只剩下余烬了。",
                "蜡烛烧完了，可鼓声一直响到天亮。",
            ),
        BALLON_MANGUES to
            tale(
                "球和芒果",
                "科菲在芒果树下玩球。",
                "球打下来一个芒果！",
                "又打下来第二个！",
                "傍晚，科菲故意瞄准。",
                "可是球被树枝扎破了。",
                "于是科菲爬上树：最后一个芒果归他了。",
            ),
        CADEAU_MARIES to
            tale(
                "新人的礼物",
                "天刚亮，奶奶要给新娘缝一条裙子。",
                "她把布裁好。",
                "中午，阿娃看着送给新人的礼物。",
                "裙子缝好了。",
                "傍晚，婚礼开始了。",
                "新娘拆开礼物：针和线，以防万一！",
            ),
        PIOU_NOIR to
            tale(
                "黑暗里的叽叽声",
                "一天夜里，奶奶守着母鸡的蛋。",
                "她嚼着几颗花生。",
                "蜡烛在融化。",
                "笃……蛋裂开了！",
                "花生吃完了：奶奶紧张得直咬指甲。",
                "蜡烛熄灭的那一刻，小鸡钻了出来：黑暗里传来一声“叽！”",
            ),
        GRANDE_JOURNEE_KOFI to
            tale(
                "科菲的大日子",
                "科菲一起床就有个计划：放风筝。",
                "他连早饭都没吃，就先把风筝装好了。",
                "早饭：咬一口芒果。",
                "中午，还是没有风。",
                "他一边等，一边把芒果吃完了。",
                "傍晚，吹来一阵微风！",
                "风筝飞起来了……科菲却手握着线睡着了。",
            ),
        MAMIE_MARCHE to
            tale(
                "奶奶赶集",
                "天刚亮，奶奶出门去卖她的陶罐。",
                "路上她买了些西红柿。",
                "中午：集市上人山人海。",
                "小狗撞到了摊子：陶罐裂了。",
                "她买了满满一篮洋葱。",
                "傍晚，她累坏了，往家走。",
                "她一屁股坐下……坐在了陶罐上。咔嚓！她笑出了眼泪。",
            ),
        POUSSIN_ASTRONOME to
            tale(
                "爱看天的小鸡",
                "阿娃守着一个蛋；科菲要装一只风筝。",
                "风筝装好了。",
                "蛋裂开了！",
                "科菲往后一退……踩到了球。噗嗤。",
                "风筝飞起来了。",
                "小鸡从蛋里钻了出来……",
                "……整个晚上都仰着小嘴，看着风筝。",
            ),
        FETE_VILLAGE to
            tale(
                "村里的节日",
                "节日那天傍晚，一切都准备好了。",
                "奶奶拆开全村送的礼物：一面崭新的鼓！",
                "天黑了：大家跳起了舞。",
                "大家吃起了饭。",
                "蜡烛慢慢融化。",
                "盘子空了。",
                "蜡烛烧完了：奶奶还在跳舞呢！",
            ),
        SINGE_VOLEUR to
            tale(
                "偷东西的猴子",
                "猴子盯上了阿娃的芒果树。",
                "阿娃摘下一个芒果放进篮子。",
                "猴子咬了一口阿娃放在墙上的芒果。",
                "它又偷偷摘下了下一个。",
                "它把墙上那个芒果吃得只剩下核。",
                "阿娃摘下最后一个：篮子满了。",
                "傍晚，猴子的肚子圆得再也爬不上树了！",
            ),
        GLACE_GRILLEE to
            tale(
                "烤冰淇淋",
                "早上，科菲带回一支冰淇淋；叔叔在准备生火。",
                "火噼啪作响。",
                "科菲凑得太近：冰淇淋开始往下流。",
                "中午：天越来越热。",
                "冰淇淋一点也不剩了。",
                "火慢慢变成了余烬。",
                "傍晚，科菲请叔叔给他做一支冰淇淋……烤的！",
            ),
        PAGNE_MOUILLE to
            tale(
                "湿透的花布裙",
                "天刚亮，奶奶和阿娃去河边做针线活。",
                "布裁好了。",
                "装水的陶罐磕在石头上，裂了。",
                "中午：在树荫下歇一歇。",
                "花布裙缝好了。",
                "陶罐碎了：东西全湿透了。",
                "傍晚，阿娃穿上花布裙……湿漉漉的，但美极了。",
            ),
        NUIT_POULE to
            tale(
                "母鸡的夜晚",
                "今晚，母鸡没睡：她的蛋快要孵出来了。",
                "叔叔生起一堆火给她取暖。",
                "奶奶守在一根慢慢融化的蜡烛旁。",
                "蛋裂开了。",
                "火渐渐小了。",
                "蜡烛熄灭了。",
                "小鸡在黑暗中钻了出来……唯一醒着的，只有母鸡！",
            ),
        GRAND_MATCH to
            tale(
                "大比赛",
                "大比赛：院子队对田野队！",
                "奶奶给球员们发甜甜圈。",
                "裁判的冰淇淋开始融化了。",
                "球撞在门柱上，破了。",
                "傍晚，大家去找另一个球。",
                "冰淇淋化掉了。",
                "甜甜圈吃光了：明天再赛一场，用葫芦当球。",
            ),
        DERNIER_CONTE to
            tale(
                "最后一个故事",
                "最后一个故事：讲的是整个院子。",
                "科菲种的植物钻出了地面。",
                "阿娃拆开了礼物。",
                "山羊撞了一下陶罐。",
                "奶奶咬了一口芒果。",
                "植物开花了。",
                "陶罐碎了，芒果吃光了……说书人喊“克里克！”：现在轮到你回答“克拉克！”",
            ),
    )
