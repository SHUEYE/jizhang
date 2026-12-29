package com.cxincx.jz.setting.member;

import android.view.View;
import com.cxincx.jz.widget.q;
import com.yanzhenjie.recyclerview.e;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemberIconActivity f2300a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.member.MemberIconActivity.initView(com.cxincx.base.activity.BaseViewModel):void, com.cxincx.jz.setting.member.MemberIconActivity.onActivityResult(int, int, android.content.Intent):void] */
    public /* synthetic */ a(MemberIconActivity memberIconActivity) {
        this.f2300a = memberIconActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.member.MemberIconActivity.i(com.cxincx.jz.setting.member.MemberIconActivity, java.lang.String):void */
    public void b(String str) {
        this.f2300a.save(str);
    }
    public void d(List list) {
    }
    public void e(int i10, View view) {
        view.performHapticFeedback(3);
        MemberIconActivity memberIconActivity = this.f2300a;
        memberIconActivity.save((String) memberIconActivity.mData.get(i10));
    }
}
