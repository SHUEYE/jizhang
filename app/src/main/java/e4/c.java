package e4;

import com.alicloud.databox.opensdk.i;
import com.hjq.toast.Toaster;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f6210a;
    public final void accept(Object obj) {
        switch (this.f6210a) {
            case 0:
                w.t("AliyunpanHelper", "login success");
                com.cxincx.jz.core.state.d.A(Boolean.TRUE, "backup_tip_need_show_web");
                break;
            default:
                Toaster.show((CharSequence) ("发起授权失败：" + ((Exception) obj)));
                break;
        }
    }
}
