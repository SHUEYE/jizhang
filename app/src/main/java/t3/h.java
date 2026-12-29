package t3;

import android.content.Context;
import android.content.Intent;
import com.cxincx.jz.setting.SettingHomeActivity;
import com.cxincx.jz.setting.currency.CurrencyManageActivity;
import com.cxincx.jz.setting.member.MemberManageActivity;
import com.cxincx.jz.setting.shop.ShopManageActivity;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.cxincx.jz.setting.type.TypeManageActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Context context, int i10) {
        super(context, 2);
        this.c = i10;
    }

    private final void i() {
    }
    public final int c() {
        switch (this.c) {
            case 0:
                return com.cxincx.jz.R.drawable.ic_action_voice;
            case 1:
                return com.cxincx.jz.R.drawable.ic_currency_usd;
            case 2:
                return com.cxincx.jz.R.drawable.ic_menu_setting;
            case 3:
                return com.cxincx.jz.R.drawable.ic_credit_card_outline;
            case 4:
                return com.cxincx.jz.R.drawable.ic_member_outline;
            case 5:
                return com.cxincx.jz.R.drawable.ic_storefront_outline;
            case 6:
                return com.cxincx.jz.R.drawable.ic_food_wucan;
            default:
                return com.cxincx.jz.R.drawable.ic_tag_outline;
        }
    }
    public final int d() {
        switch (this.c) {
            case 0:
                return 8;
            case 1:
                return 206;
            case 2:
                return 200;
            case 3:
                return 202;
            case 4:
                return 204;
            case 5:
                return 205;
            case 6:
                return 201;
            default:
                return 203;
        }
    }
    public final String e() {
        switch (this.c) {
            case 0:
                return this.f9028a.getString(com.cxincx.jz.R.string.home_voice);
            case 1:
                return this.f9028a.getString(com.cxincx.jz.R.string.detail_filter_currency);
            case 2:
                return this.f9028a.getString(com.cxincx.jz.R.string.menu_setting);
            case 3:
                return this.f9028a.getString(com.cxincx.jz.R.string.detail_select_type_title_income);
            case 4:
                return this.f9028a.getString(com.cxincx.jz.R.string.auto_widget_member);
            case 5:
                return this.f9028a.getString(com.cxincx.jz.R.string.detail_shop_title);
            case 6:
                return this.f9028a.getString(com.cxincx.jz.R.string.detail_select_type_title_speeding);
            default:
                return this.f9028a.getString(com.cxincx.jz.R.string.detail_tag);
        }
    }
    public final void g() {
        switch (this.c) {
            case 0:
                break;
            case 1:
                h(new Intent(this.f9028a, (Class<?>) CurrencyManageActivity.class));
                break;
            case 2:
                h(new Intent(this.f9028a, (Class<?>) SettingHomeActivity.class));
                break;
            case 3:
                h(TypeManageActivity.create(this.f9028a, 1, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 4:
                h(MemberManageActivity.create(this.f9028a, com.cxincx.jz.core.state.d.c()));
                break;
            case 5:
                h(new Intent(this.f9028a, (Class<?>) ShopManageActivity.class));
                break;
            case 6:
                h(TypeManageActivity.create(this.f9028a, 0, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            default:
                h(new Intent(this.f9028a, (Class<?>) TagManageActivity.class));
                break;
        }
    }
}
