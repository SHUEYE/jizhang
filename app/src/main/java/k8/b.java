package k8;

import com.cxincx.jz.setting.auto.billparser.f;
import com.cxincx.jz.setting.auto.billparser.i;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import d0.c;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {
    public static b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7198b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Looper looper) {
        super(looper);
        this.f7197a = 0;
        this.f7198b = new ArrayDeque();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Looper looper, int i10) {
        super(looper);
        this.f7197a = i10;
        this.f7198b = obj;
    }
    public void dispatchMessage(Message message) {
        switch (this.f7197a) {
            case 2:
                c cVar = (c) this.f7198b;
                Activity activity = cVar.f6093b;
                if (activity != null) {
                    activity.runOnUiThread(new d0.a(cVar, 1));
                }
                break;
            default:
                super.dispatchMessage(message);
                break;
        }
    }
    public void handleMessage(Message message) {
        AccessibilityNodeInfo source;
        boolean z4;
        switch (this.f7197a) {
            case 1:
                int i10 = message.what;
                AccessibilityEvent accessibilityEvent = (AccessibilityEvent) message.obj;
                boolean z7 = AutoService.f2064r;
                AutoService autoService = (AutoService) this.f7198b;
                String string = accessibilityEvent.getPackageName() != null ? accessibilityEvent.getPackageName().toString() : "";
                String string2 = accessibilityEvent.getClassName() != null ? accessibilityEvent.getClassName().toString() : "";
                if (!f.E(string) || (!"android.widget.FrameLayout".equals(string2) && !"android.widget.SeekBar".equals(string2) && !"android.widget.LinearLayout".equals(string2) && !"androidx.recyclerview.widget.RecyclerView".equals(string2) && !"android.view.ViewGroup".equals(string2) && !"android.widget.Button".equals(string2) && !"android.widget.ProgressBar".equals(string2) && !"android.widget.EditText".equals(string2) && !"androidx.viewpager.widget.ViewPager".equals(string2) && !"android.widget.RelativeLayout".equals(string2) && !"android.widget.ImageView".equals(string2) && !"com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout".equals(string2) && !"com.ss.android.ugc.aweme.live.LivePlayActivity".equals(string2) && !"com.ss.android.ugc.aweme.search.activity.SearchResultActivity".equals(string2) && !"com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity".equals(string2) && !"X.1CWX".equals(string2))) {
                    if ("com.eg.android.AlipayGphone".equals(string) || f.D(string)) {
                        autoService.f2078n = 300;
                    } else if (f.E(string)) {
                        autoService.f2078n = CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION;
                    } else {
                        autoService.f2078n = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
                    }
                    if ("com.unionpay".equals(string)) {
                        autoService.f2079o = 2000;
                    } else {
                        autoService.f2079o = 200;
                    }
                    if (i.C(string)) {
                        try {
                            source = accessibilityEvent.getSource();
                            z4 = true;
                        } catch (Throwable th) {
                            d3.b.f(th);
                            autoService.m();
                            return;
                        }
                    } else {
                        source = null;
                        z4 = false;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = source;
                    boolean z10 = z4;
                    ExecutorService executorService = autoService.d;
                    if (executorService != null) {
                        executorService.execute(new com.cxincx.jz.setting.auto.accessibility.c(autoService, z10, accessibilityNodeInfo, string, i10, string2));
                        break;
                    }
                }
                break;
            default:
                super.handleMessage(message);
                break;
        }
    }
}
