// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package l3;

import a6.c;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import f6.e;
import java.util.LinkedHashMap;
import com.cxincx.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedHashMap f7593a;

    public static LinkedHashMap a(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ("餐饮".equals(str)) {
            linkedHashMap.put("早餐", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_zaocan));
            linkedHashMap.put("午餐", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_wucan));
            linkedHashMap.put("晚餐", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_wancan));
            linkedHashMap.put("夜宵", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_yexiao));
            linkedHashMap.put("饮料", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_yingliao));
            linkedHashMap.put("水果", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_tingtao));
            linkedHashMap.put("买菜原料", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_maicai));
            linkedHashMap.put("饮料水果", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_shuiguo));
            linkedHashMap.put("下午茶", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_xwc));
            linkedHashMap.put("零食", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_linshi));
            linkedHashMap.put("油盐酱醋", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_youyanjiangcu));
            linkedHashMap.put("餐卡充值", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_ckcz));
            linkedHashMap.put("伙食费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_hsf));
            linkedHashMap.put("外卖会员", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_wmhy));
            linkedHashMap.put("小吃", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_xiaochi));
            linkedHashMap.put("酒水", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_jiushui));
            linkedHashMap.put("餐饮其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_wucan));
            return linkedHashMap;
        }
        if ("交通".equals(str)) {
            linkedHashMap.put("公交", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_car));
            linkedHashMap.put("打车", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_chuzuche));
            linkedHashMap.put("加油", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_jiayou));
            linkedHashMap.put("充电", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_chongdian));
            linkedHashMap.put("停车费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_tingchefei));
            linkedHashMap.put("地铁", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_ditie));
            linkedHashMap.put("火车", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_huoche));
            linkedHashMap.put("长途汽车", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_changtuqiche));
            linkedHashMap.put("飞机", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_feiji));
            linkedHashMap.put("自行车", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_zxc));
            linkedHashMap.put("船舶", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_cb));
            linkedHashMap.put("保养维修", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_bywx));
            linkedHashMap.put("过路过桥", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_glgq));
            linkedHashMap.put("罚款赔偿", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("车款车贷", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_ckcd));
            linkedHashMap.put("车险", Integer.valueOf(com.cxincx.jz.R.drawable.ic_jt_chexian));
            linkedHashMap.put("洗车", Integer.valueOf(com.cxincx.jz.R.drawable.ic_jt_xiche));
            linkedHashMap.put("公交卡充值", Integer.valueOf(com.cxincx.jz.R.drawable.ic_car_gjkcz));
            linkedHashMap.put("交通其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_car));
            return linkedHashMap;
        }
        if ("购物".equals(str)) {
            linkedHashMap.put("服饰鞋包", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_fsxb));
            linkedHashMap.put("家居百货", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_jjbh));
            linkedHashMap.put("电器", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_dq));
            linkedHashMap.put("生活用品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_shyp));
            linkedHashMap.put("宝宝用品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_bbyp));
            linkedHashMap.put("化妆护肤", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_hzhf));
            linkedHashMap.put("烟酒", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_yj));
            linkedHashMap.put("电子数码", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_dzsm));
            linkedHashMap.put("软件会员", Integer.valueOf(com.cxincx.jz.R.drawable.ic_action_eco));
            linkedHashMap.put("虚拟充值", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_xncz));
            linkedHashMap.put("文具玩具", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_wjwj));
            linkedHashMap.put("报刊书籍", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_bksj));
            linkedHashMap.put("珠宝首饰", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_zbss));
            linkedHashMap.put("家具家纺", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_jjjf));
            linkedHashMap.put("保健用品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_bjyp));
            linkedHashMap.put("摄影文印", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_sywy));
            linkedHashMap.put("配眼镜", Integer.valueOf(com.cxincx.jz.R.drawable.ic_shop_pyj));
            linkedHashMap.put("购物其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_shopping));
            return linkedHashMap;
        }
        if ("娱乐".equals(str)) {
            linkedHashMap.put("电影", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_dy));
            linkedHashMap.put("旅游度假", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_lydj));
            linkedHashMap.put("网游电玩", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_wydw));
            linkedHashMap.put("影视会员", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_yshy));
            linkedHashMap.put("麻将棋牌", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_mjqp));
            linkedHashMap.put("洗浴足浴", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_myzy));
            linkedHashMap.put("运动健身", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_ydjs));
            linkedHashMap.put("花鸟宠物", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_hncw));
            linkedHashMap.put("聚会玩乐", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_jhwl));
            linkedHashMap.put("茶酒咖啡", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_xiawucha));
            linkedHashMap.put("卡拉OK", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_ktv));
            linkedHashMap.put("歌舞演出", Integer.valueOf(com.cxincx.jz.R.drawable.ic_play_gwyc));
            linkedHashMap.put("亲子活动", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yl_qzhd));
            linkedHashMap.put("娱乐其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_play));
            return linkedHashMap;
        }
        if ("医教".equals(str)) {
            linkedHashMap.put("医疗药品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_ylyp));
            linkedHashMap.put("挂号门诊", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_ghmz));
            linkedHashMap.put("养身保健", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_ysbj));
            linkedHashMap.put("疫苗费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_ymf));
            linkedHashMap.put("住院费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_zyf));
            linkedHashMap.put("体检费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_tjf));
            linkedHashMap.put("产检费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_cjf));
            linkedHashMap.put("养老院", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_yly));
            linkedHashMap.put("洗牙补牙", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_xyby));
            linkedHashMap.put("学杂教材", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_yzjc));
            linkedHashMap.put("学费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_yf));
            linkedHashMap.put("培训考试", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_pxks));
            linkedHashMap.put("幼儿教育", Integer.valueOf(com.cxincx.jz.R.drawable.ic_theme));
            linkedHashMap.put("家教补习", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_jjbx));
            linkedHashMap.put("出国留学", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_cglx));
            linkedHashMap.put("助学贷款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("医教其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_medical));
            return linkedHashMap;
        }
        if ("居家".equals(str)) {
            linkedHashMap.put("水电燃气", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_sdrq));
            linkedHashMap.put("住宿房租", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_zsfz));
            linkedHashMap.put("话费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_hf));
            linkedHashMap.put("美发美容", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_mfmr));
            linkedHashMap.put("材料建材", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_cljc));
            linkedHashMap.put("房款房贷", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_fkfd));
            linkedHashMap.put("快递邮政", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_kdyz));
            linkedHashMap.put("电脑宽带", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_dnkd));
            linkedHashMap.put("家政服务", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_zjfw));
            linkedHashMap.put("物业费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_wyf));
            linkedHashMap.put("婚纱摄影", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_hssy));
            linkedHashMap.put("运货搬家", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_yhbj));
            linkedHashMap.put("手续费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("漏记款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_income_ljk));
            linkedHashMap.put("生活其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_home));
            return linkedHashMap;
        }
        if ("投资".equals(str)) {
            linkedHashMap.put("利息支出", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("保险", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_bx));
            linkedHashMap.put("出资", Integer.valueOf(com.cxincx.jz.R.drawable.ic_cash_100));
            linkedHashMap.put("基金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_jj));
            linkedHashMap.put("股票", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_gp));
            linkedHashMap.put("P2P", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_p2p));
            linkedHashMap.put("数字货币", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_szhb));
            linkedHashMap.put("不动产", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_wyf));
            linkedHashMap.put("理财产品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_lccp));
            linkedHashMap.put("投资贷款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_tzdk));
            linkedHashMap.put("银行存款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_yhck));
            linkedHashMap.put("证券期货", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_zqqh));
            linkedHashMap.put("外汇", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_wh));
            linkedHashMap.put("贵金属", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_gjs));
            linkedHashMap.put("收藏品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_scp));
            linkedHashMap.put("投资其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_tz_gp));
            return linkedHashMap;
        }
        if ("人情".equals(str)) {
            linkedHashMap.put("礼金红包", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_rqhb));
            linkedHashMap.put("物品", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_wp));
            linkedHashMap.put("孝敬", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_xj));
            linkedHashMap.put("请客", Integer.valueOf(com.cxincx.jz.R.drawable.ic_food_wucan));
            linkedHashMap.put("给予", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_gy));
            linkedHashMap.put("代付款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("慈善捐款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_csjk));
            linkedHashMap.put("人情其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_wp));
            return linkedHashMap;
        }
        if ("生意".equals(str)) {
            linkedHashMap.put("进货采购", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_shopping));
            linkedHashMap.put("人工支出", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_rgzc));
            linkedHashMap.put("材料辅助", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_cljc));
            linkedHashMap.put("办公费用", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_bgfy));
            linkedHashMap.put("交通运输", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_yhbj));
            linkedHashMap.put("工程付款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_gcfk));
            linkedHashMap.put("运营费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_yyf));
            linkedHashMap.put("会务费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_hwf));
            linkedHashMap.put("营销广告", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_yxgg));
            linkedHashMap.put("店面租金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_dmzj));
            linkedHashMap.put("注册登记", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_zcdj));
            linkedHashMap.put("生意其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_dmzj));
            return linkedHashMap;
        }
        if ("收入".equals(str)) {
            linkedHashMap.put("工资薪水", Integer.valueOf(com.cxincx.jz.R.drawable.ic_income_gzsl));
            linkedHashMap.put("兼职外快", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_jzwk));
            linkedHashMap.put("营业收入", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_dmzj));
            linkedHashMap.put("红包", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_rqhb));
            linkedHashMap.put("利息", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("销售款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_yyf));
            linkedHashMap.put("退款返款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_tkfk));
            linkedHashMap.put("报销款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_bxk));
            linkedHashMap.put("福利补贴", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_wp));
            linkedHashMap.put("应收款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_ysk));
            linkedHashMap.put("生活费", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_shf));
            linkedHashMap.put("奖金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yj_jj));
            linkedHashMap.put("礼金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_rq_wp));
            linkedHashMap.put("租金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_home_wyf));
            linkedHashMap.put("工程款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_sy_gcfk));
            linkedHashMap.put("赔付款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_borrow));
            linkedHashMap.put("漏记款", Integer.valueOf(com.cxincx.jz.R.drawable.ic_income_ljk));
            linkedHashMap.put("其它", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_card));
            return linkedHashMap;
        }
        if ("自定义".equals(str)) {
            linkedHashMap.put("iw7c_1", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom1));
            linkedHashMap.put("iw7c_2", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom2));
            linkedHashMap.put("iw7c_3", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom3));
            linkedHashMap.put("iw7c_4", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom4));
            linkedHashMap.put("iw7c_5", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom5));
            linkedHashMap.put("iw7c_6", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom6));
            linkedHashMap.put("iw7c_7", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom7));
            linkedHashMap.put("iw7c_8", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom8));
            linkedHashMap.put("iw7c_9", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom9));
            linkedHashMap.put("iw7c_10", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom10));
            linkedHashMap.put("iw7c_11", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom11));
            linkedHashMap.put("iw7c_12", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom12));
            linkedHashMap.put("iw7c_13", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom13));
            linkedHashMap.put("iw7c_14", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom14));
            linkedHashMap.put("iw7c_15", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom15));
            linkedHashMap.put("iw7c_16", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom16));
            linkedHashMap.put("iw7c_17", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom17));
            linkedHashMap.put("iw7c_18", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom18));
            linkedHashMap.put("iw7c_19", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom19));
            linkedHashMap.put("iw7c_20", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom20));
            linkedHashMap.put("iw7c_21", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom21));
            linkedHashMap.put("iw7c_22", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom22));
            linkedHashMap.put("iw7c_23", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom23));
            linkedHashMap.put("iw7c_24", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom24));
            linkedHashMap.put("iw7c_25", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom25));
            linkedHashMap.put("iw7c_26", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom26));
            linkedHashMap.put("iw7c_27", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom27));
            linkedHashMap.put("iw7c_28", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom28));
            linkedHashMap.put("iw7c_29", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom29));
            linkedHashMap.put("iw7c_30", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom30));
            linkedHashMap.put("iw7c_31", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom31));
            linkedHashMap.put("iw7c_32", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom32));
            linkedHashMap.put("iw7c_33", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom33));
            linkedHashMap.put("iw7c_34", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom34));
            linkedHashMap.put("iw7c_35", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom35));
            linkedHashMap.put("iw7c_36", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom36));
            linkedHashMap.put("iw7c_37", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom37));
            linkedHashMap.put("iw7c_38", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom38));
            linkedHashMap.put("iw7c_39", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom39));
            linkedHashMap.put("iw7c_40", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom40));
            linkedHashMap.put("iw7c_41", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom41));
            linkedHashMap.put("iw7c_42", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom42));
            linkedHashMap.put("iw7c_43", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom43));
            linkedHashMap.put("iw7c_44", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom44));
            linkedHashMap.put("iw7c_45", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom45));
            linkedHashMap.put("iw7c_46", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom46));
            linkedHashMap.put("iw7c_47", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom47));
            linkedHashMap.put("iw7c_48", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom48));
            linkedHashMap.put("iw7c_49", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom49));
            linkedHashMap.put("iw7c_50", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom50));
            linkedHashMap.put("iw7c_51", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom51));
            linkedHashMap.put("iw7c_52", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom52));
            linkedHashMap.put("iw7c_53", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom53));
            linkedHashMap.put("iw7c_54", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom54));
            linkedHashMap.put("iw7c_55", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom55));
            linkedHashMap.put("iw7c_56", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom56));
            linkedHashMap.put("iw7c_57", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom57));
            linkedHashMap.put("iw7c_58", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom58));
            linkedHashMap.put("iw7c_59", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom59));
            linkedHashMap.put("iw7c_60", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom60));
            linkedHashMap.put("iw7c_61", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom61));
            linkedHashMap.put("iw7c_62", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom62));
            linkedHashMap.put("iw7c_63", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom63));
            linkedHashMap.put("iw7c_64", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom64));
            linkedHashMap.put("iw7c_65", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom65));
            linkedHashMap.put("iw7c_66", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom66));
            linkedHashMap.put("iw7c_67", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom67));
            linkedHashMap.put("iw7c_68", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom68));
            linkedHashMap.put("iw7c_69", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom69));
            linkedHashMap.put("iw7c_70", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom70));
            linkedHashMap.put("iw7c_71", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom71));
            linkedHashMap.put("iw7c_72", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom72));
            linkedHashMap.put("iw7c_73", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom73));
            linkedHashMap.put("iw7c_74", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom74));
            linkedHashMap.put("iw7c_75", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom75));
            linkedHashMap.put("iw7c_76", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom76));
            linkedHashMap.put("iw7c_77", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom77));
            linkedHashMap.put("iw7c_78", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom78));
            linkedHashMap.put("iw7c_79", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom79));
            linkedHashMap.put("iw7c_80", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom80));
            linkedHashMap.put("iw7c_81", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom81));
            linkedHashMap.put("iw7c_82", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom82));
            linkedHashMap.put("iw7c_83", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom83));
            linkedHashMap.put("iw7c_84", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom84));
            linkedHashMap.put("iw7c_85", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom85));
            linkedHashMap.put("iw7c_86", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom86));
            linkedHashMap.put("iw7c_87", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom87));
            linkedHashMap.put("iw7c_88", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom88));
            linkedHashMap.put("iw7c_89", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom89));
            linkedHashMap.put("iw7c_90", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom90));
            linkedHashMap.put("iw7c_91", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom91));
            linkedHashMap.put("iw7c_92", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom92));
            linkedHashMap.put("iw7c_93", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom93));
            linkedHashMap.put("iw7c_94", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom94));
            linkedHashMap.put("iw7c_95", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom95));
            linkedHashMap.put("iw7c_96", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom96));
            linkedHashMap.put("iw7c_97", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom97));
            linkedHashMap.put("iw7c_98", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom98));
            linkedHashMap.put("iw7c_99", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom99));
            linkedHashMap.put("iw7c_100", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom100));
            linkedHashMap.put("iw7c_101", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom101));
            linkedHashMap.put("iw7c_102", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom102));
            linkedHashMap.put("iw7c_103", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom103));
            linkedHashMap.put("iw7c_104", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom104));
            linkedHashMap.put("iw7c_105", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom105));
            linkedHashMap.put("iw7c_106", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom106));
            linkedHashMap.put("iw7c_107", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom107));
            linkedHashMap.put("iw7c_108", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom108));
            linkedHashMap.put("iw7c_109", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom109));
            linkedHashMap.put("iw7c_110", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom110));
            linkedHashMap.put("iw7c_111", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom111));
            linkedHashMap.put("iw7c_112", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom112));
            linkedHashMap.put("iw7c_113", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom113));
            linkedHashMap.put("iw7c_114", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom114));
            linkedHashMap.put("iw7c_115", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom115));
            linkedHashMap.put("iw7c_116", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom116));
            linkedHashMap.put("iw7c_117", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom117));
            linkedHashMap.put("iw7c_118", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom118));
            linkedHashMap.put("iw7c_119", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom119));
            linkedHashMap.put("iw7c_120", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom120));
            linkedHashMap.put("iw7c_121", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom121));
            linkedHashMap.put("iw7c_122", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom122));
            linkedHashMap.put("iw7c_123", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom123));
            linkedHashMap.put("iw7c_124", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom124));
            linkedHashMap.put("iw7c_125", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom125));
            linkedHashMap.put("iw7c_126", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom126));
            linkedHashMap.put("iw7c_127", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom127));
            linkedHashMap.put("iw7c_128", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom128));
            linkedHashMap.put("iw7c_129", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom129));
            linkedHashMap.put("iw7c_130", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom130));
            linkedHashMap.put("iw7c_131", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom131));
            linkedHashMap.put("iw7c_132", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom132));
            linkedHashMap.put("iw7c_133", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom133));
            linkedHashMap.put("iw7c_134", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom134));
            linkedHashMap.put("iw7c_135", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom135));
            linkedHashMap.put("iw7c_136", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom136));
            linkedHashMap.put("iw7c_137", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom137));
            linkedHashMap.put("iw7c_138", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom138));
            linkedHashMap.put("iw7c_139", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom139));
            linkedHashMap.put("iw7c_140", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom140));
            linkedHashMap.put("iw7c_141", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom141));
            linkedHashMap.put("iw7c_142", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom142));
            linkedHashMap.put("iw7c_143", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom143));
            linkedHashMap.put("iw7c_144", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom144));
            linkedHashMap.put("iw7c_145", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom145));
            linkedHashMap.put("iw7c_146", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom146));
            linkedHashMap.put("iw7c_147", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom147));
            linkedHashMap.put("iw7c_148", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom148));
            linkedHashMap.put("iw7c_149", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom149));
            linkedHashMap.put("iw7c_150", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom150));
            linkedHashMap.put("iw7c_151", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom151));
            linkedHashMap.put("iw7c_152", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom152));
            linkedHashMap.put("iw7c_153", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom153));
            linkedHashMap.put("iw7c_154", Integer.valueOf(com.cxincx.jz.R.drawable.ic_type_custom154));
            linkedHashMap.put("iw7c_155", Integer.valueOf(com.cxincx.jz.R.drawable.ic_default_budget));
        }
        return linkedHashMap;
    }

    public static LinkedHashMap b() {
        if (f7593a == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            f7593a = linkedHashMap;
            linkedHashMap.putAll(a("餐饮"));
            f7593a.putAll(a("交通"));
            f7593a.putAll(a("购物"));
            f7593a.putAll(a("娱乐"));
            f7593a.putAll(a("医教"));
            f7593a.putAll(a("居家"));
            f7593a.putAll(a("投资"));
            f7593a.putAll(a("人情"));
            f7593a.putAll(a("生意"));
            f7593a.putAll(a("收入"));
            f7593a.putAll(a("自定义"));
        }
        return f7593a;
    }

    public static int c(Context context, int i10, int i11, boolean z4, int i12) {
        if (i11 == 0 && !z4) {
            switch (i12) {
                case 1:
                    return context.getColor(com.cxincx.jz.R.color.type_1);
                case 2:
                    return context.getColor(com.cxincx.jz.R.color.type_2);
                case 3:
                    return context.getColor(com.cxincx.jz.R.color.type_3);
                case 4:
                    return context.getColor(com.cxincx.jz.R.color.type_4);
                case 5:
                    return context.getColor(com.cxincx.jz.R.color.type_5);
                case 6:
                    return context.getColor(com.cxincx.jz.R.color.type_6);
                case 7:
                    return context.getColor(com.cxincx.jz.R.color.type_7);
                case 8:
                    return context.getColor(com.cxincx.jz.R.color.type_8);
                case 9:
                    return context.getColor(com.cxincx.jz.R.color.type_9);
                case 10:
                    return context.getColor(com.cxincx.jz.R.color.type_10);
                case 11:
                    return context.getColor(com.cxincx.jz.R.color.type_11);
                case 12:
                    return context.getColor(com.cxincx.jz.R.color.type_12);
                case 13:
                    return context.getColor(com.cxincx.jz.R.color.type_13);
                case 14:
                    return context.getColor(com.cxincx.jz.R.color.type_14);
                default:
                    if (i10 == 0) {
                        return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.icon_bg_red) : context.getColor(com.cxincx.jz.R.color.icon_bg_green);
                    }
                    if (i10 == 1) {
                        return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.icon_bg_green) : context.getColor(com.cxincx.jz.R.color.icon_bg_red);
                    }
                    break;
            }
        }
        return e.b(context, c.colorSurfaceVariant, ViewCompat.MEASURED_STATE_MASK);
    }

    public static int d(Context context, int i10, int i11, boolean z4, int i12) {
        if (i11 == 0 && !z4) {
            switch (i12) {
                case 1:
                    return context.getColor(com.cxincx.jz.R.color.on_type_1);
                case 2:
                    return context.getColor(com.cxincx.jz.R.color.on_type_2);
                case 3:
                    return context.getColor(com.cxincx.jz.R.color.on_type_3);
                case 4:
                    return context.getColor(com.cxincx.jz.R.color.on_type_4);
                case 5:
                    return context.getColor(com.cxincx.jz.R.color.on_type_5);
                case 6:
                    return context.getColor(com.cxincx.jz.R.color.on_type_6);
                case 7:
                    return context.getColor(com.cxincx.jz.R.color.on_type_7);
                case 8:
                    return context.getColor(com.cxincx.jz.R.color.on_type_8);
                case 9:
                    return context.getColor(com.cxincx.jz.R.color.on_type_9);
                case 10:
                    return context.getColor(com.cxincx.jz.R.color.on_type_10);
                case 11:
                    return context.getColor(com.cxincx.jz.R.color.on_type_11);
                case 12:
                    return context.getColor(com.cxincx.jz.R.color.on_type_12);
                case 13:
                    return context.getColor(com.cxincx.jz.R.color.on_type_13);
                case 14:
                    return context.getColor(com.cxincx.jz.R.color.on_type_14);
                default:
                    if (i10 == 0) {
                        return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.icon_type_red) : context.getColor(com.cxincx.jz.R.color.icon_type_green);
                    }
                    if (i10 == 1) {
                        return com.cxincx.jz.core.state.d.f9447e ? context.getColor(com.cxincx.jz.R.color.icon_type_green) : context.getColor(com.cxincx.jz.R.color.icon_type_red);
                    }
                    break;
            }
        }
        return com.cxincx.jz.core.util.c.e(context);
    }

    public static int e(String str) {
        TypeEntity.ICON iconValueOf;
        if (str == null || f(str)) {
            return com.cxincx.jz.R.drawable.ic_type_speeding;
        }
        Integer num = (Integer) b().get(str);
        if (num != null) {
            return num.intValue();
        }
        try {
            iconValueOf = TypeEntity.ICON.valueOf(str);
        } catch (Exception unused) {
            iconValueOf = TypeEntity.ICON.Speeding;
        }
        switch (a.f7592a[iconValueOf.ordinal()]) {
            case 1:
                return com.cxincx.jz.R.drawable.ic_food_wucan;
            case 2:
                return com.cxincx.jz.R.drawable.ic_type_car;
            case 3:
                return com.cxincx.jz.R.drawable.ic_type_home;
            case 4:
                return com.cxincx.jz.R.drawable.ic_tz_jj;
            case 5:
                return com.cxincx.jz.R.drawable.ic_type_medical;
            case 6:
                return com.cxincx.jz.R.drawable.ic_rq_wp;
            case 7:
                return com.cxincx.jz.R.drawable.ic_type_play;
            case 8:
                return com.cxincx.jz.R.drawable.ic_type_shopping;
            case 9:
                return com.cxincx.jz.R.drawable.ic_type_baby;
            case 10:
                return com.cxincx.jz.R.drawable.ic_sy_dmzj;
            case 11:
                return com.cxincx.jz.R.drawable.ic_type_borrow;
            case 12:
                return com.cxincx.jz.R.drawable.ic_type_card;
            case 13:
                return com.cxincx.jz.R.drawable.ic_type_transfer;
            case 14:
                return com.cxincx.jz.R.drawable.ic_yj_yf;
            default:
                return com.cxincx.jz.R.drawable.ic_type_speeding;
        }
    }

    public static boolean f(String str) {
        if (str != null) {
            return str.endsWith(".jpg") || str.endsWith(".png");
        }
        return false;
    }

    public static void g(String str, int i10, ImageView imageView) {
        int iC;
        int color;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (f(str)) {
            imageView.setBackground(null);
            imageView.setPadding(0, 0, 0, 0);
            com.cxincx.jz.utils.b.o(str, imageView, com.cxincx.jz.core.state.d.f0);
            return;
        }
        com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
        int dimensionPixelOffset = imageView.getContext().getResources().getDimensionPixelOffset(com.cxincx.jz.R.dimen.icon_padding);
        imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        if (i10 == 0 || i10 == 1) {
            int iD = d(imageView.getContext(), i10, 0, false, 0);
            iC = c(imageView.getContext(), i10, 0, false, 0);
            color = iD;
        } else {
            color = imageView.getContext().getColor(com.cxincx.jz.R.color.budget_balance_icon);
            iC = imageView.getContext().getColor(com.cxincx.jz.R.color.budget_balance_bg);
        }
        imageView.setImageDrawable(j.a(imageView.getContext(), ((Integer) b().get(str)).intValue(), color));
        imageView.setBackground(j.a(imageView.getContext(), com.cxincx.jz.R.drawable.bg_circle, iC));
    }

    public static void h(ImageView imageView, int i10, int i11, boolean z4) {
        int dimensionPixelOffset = imageView.getContext().getResources().getDimensionPixelOffset(com.cxincx.jz.R.dimen.icon_padding);
        imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        Context context = imageView.getContext();
        imageView.setImageDrawable(j.a(context, i10 == 1 ? com.cxincx.jz.R.drawable.ic_type_card : com.cxincx.jz.R.drawable.ic_type_speeding, d(context, i10, i11, z4, 0)));
        imageView.setBackground(j.a(imageView.getContext(), com.cxincx.jz.R.drawable.bg_circle, c(imageView.getContext(), i10, i11, z4, 0)));
    }

    public static void i(ItemTypeEntity itemTypeEntity, ImageView imageView, int i10, boolean z4) {
        int iIntValue;
        if (f(itemTypeEntity.icon)) {
            imageView.setBackground(null);
            imageView.setPadding(0, 0, 0, 0);
            com.cxincx.jz.utils.b.o(itemTypeEntity.icon, imageView, com.cxincx.jz.core.state.d.f0);
            return;
        }
        com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
        int dimensionPixelOffset = imageView.getContext().getResources().getDimensionPixelOffset(com.cxincx.jz.R.dimen.icon_padding);
        imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        Context context = imageView.getContext();
        String str = itemTypeEntity.icon;
        if (str == null) {
            str = itemTypeEntity.name;
        }
        Integer numValueOf = (Integer) b().get(str);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int i11 = itemTypeEntity.detailType;
            if (i11 == 2) {
                iIntValue = com.cxincx.jz.R.drawable.ic_type_transfer;
            } else if (i11 == 3) {
                iIntValue = com.cxincx.jz.R.drawable.ic_type_borrow;
            } else if (i11 != 4) {
                numValueOf = Integer.valueOf(e(itemTypeEntity.type.getTarget().icon));
                iIntValue = numValueOf.intValue();
            } else if ("退款".equals(itemTypeEntity.name)) {
                iIntValue = com.cxincx.jz.R.drawable.ic_yj_tkfk;
            } else {
                iIntValue = "账单分期".equals(itemTypeEntity.name) ? com.cxincx.jz.R.drawable.ic_account_card2 : com.cxincx.jz.R.drawable.ic_system_yybg;
            }
        }
        imageView.setImageDrawable(j.a(context, iIntValue, d(context, itemTypeEntity.detailType, i10, z4, itemTypeEntity.tint)));
        imageView.setBackground(j.a(imageView.getContext(), com.cxincx.jz.R.drawable.bg_circle, c(imageView.getContext(), itemTypeEntity.detailType, i10, z4, itemTypeEntity.tint)));
    }

    public static void j(TypeEntity typeEntity, ImageView imageView) {
        if (f(typeEntity.icon)) {
            imageView.setBackground(null);
            imageView.setPadding(0, 0, 0, 0);
            com.cxincx.jz.utils.b.o(typeEntity.icon, imageView, com.cxincx.jz.core.state.d.f0);
        } else {
            com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
            int dimensionPixelOffset = imageView.getContext().getResources().getDimensionPixelOffset(com.cxincx.jz.R.dimen.icon_padding);
            imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            Context context = imageView.getContext();
            imageView.setImageDrawable(j.a(context, e(typeEntity.icon), d(context, typeEntity.detailType, 0, false, typeEntity.tint)));
            imageView.setBackground(j.a(imageView.getContext(), com.cxincx.jz.R.drawable.bg_circle, c(imageView.getContext(), typeEntity.detailType, 0, false, typeEntity.tint)));
        }
    }
}
