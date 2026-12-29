package x3;

import a8.f;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.MainHomeVoiceLayoutBinding;
import com.cxincx.jz.detail.i;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.j0;
import com.cxincx.jz.main.voice.VoiceCounter$Data;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import com.tencent.cloud.qcloudasrsdk.onesentence.common.QCloudAudioFrequence;
import com.tencent.cloud.qcloudasrsdk.onesentence.recorder.QCloudRecorder$InnerException;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f9424h = Arrays.asList("收", "入", "到");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List f9425i = Arrays.asList("转", "收", "还", "存", "取", "借", "入", "给", "出", "提现");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AccountEntity f9426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f9427b;
    public f c;
    public XXBaseActivity d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MainHomeVoiceLayoutBinding f9428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertDialog f9429f;
    public boolean g = false;

    public static boolean a(d dVar) {
        XXBaseActivity xXBaseActivity;
        return dVar.f9428e == null || (xXBaseActivity = dVar.d) == null || xXBaseActivity.isFinishingOrDestroyed();
    }

    public final void b(boolean z4) {
        if (o1.a.f7875i || h.r(1) >= s5.a.q(10, -10)) {
            o1.a.w(this.d, 1, () -> g(z4), null, true);
        } else {
            g(z4);
        }
    }

    public final void c() {
        AlertDialog alertDialog = this.f9429f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f9429f.dismiss();
        j7.c.a("hideVoiceOverlay");
    }

    public final void d(XXBaseActivity xXBaseActivity, View view) {
        j7.c.a("voice onCreate");
        this.d = xXBaseActivity;
        view.setOnLongClickListener(new com.cxincx.jz.setting.d(3, this));
        view.setOnTouchListener(new b(this));
    }

    public final void e() {
        j7.c.a("voice onDestroy");
        this.f9428e = null;
        this.d = null;
        this.f9427b = null;
        this.f9426a = null;
        this.c = null;
        this.f9429f = null;
    }

    public final void f() {
        j7.c.a("voice onStop");
        c();
        if (this.g) {
            try {
                h();
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
        }
    }

    public final void g(boolean z4) {
        int i10 = 23;
        int i11 = 2;
        boolean z7 = false;
        XXBaseActivity xXBaseActivity = this.d;
        if (xXBaseActivity == null || xXBaseActivity.isFinishingOrDestroyed()) {
            return;
        }
        int iG = com.bumptech.glide.c.g();
        String strV = o1.h.v(System.currentTimeMillis());
        VoiceCounter$Data voiceCounter$Data = (VoiceCounter$Data) com.cxincx.jz.utils.a.b(VoiceCounter$Data.class, AppConfigEntity.c("voice_data", null));
        if (((voiceCounter$Data == null || !strV.equals(voiceCounter$Data.date)) ? 0 : voiceCounter$Data.count) >= iG) {
            Toaster.show((CharSequence) this.d.getString(com.cxincx.jz.R.string.home_voice_limit, Integer.valueOf(com.bumptech.glide.c.g())));
            d3.b.a("voice_limit");
            return;
        }
        if (this.f9429f == null) {
            j7.c.a("initVoiceDialog");
            this.f9428e = MainHomeVoiceLayoutBinding.inflate(LayoutInflater.from(this.d));
            MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.d);
            materialAlertDialogBuilder.setCancelable(false);
            materialAlertDialogBuilder.setView((View) this.f9428e.getRoot());
            AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
            this.f9429f = alertDialogCreate;
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags |= 8;
                attributes.gravity = 17;
                attributes.width = -1;
                attributes.height = -2;
                window.setAttributes(attributes);
            }
        }
        if (this.c == null) {
            j7.c.a("initVoiceRecognizer");
            XXBaseActivity xXBaseActivity2 = this.d;
            String appId = "";
            String secretId = "";
            String str = com.cxincx.jz.core.state.l.u(23);
            if (j0.f(appId) || j0.f(secretId) || j0.f(str)) {
                return;
            }
            f fVar = new f();
            fVar.c = xXBaseActivity2;
            fVar.f44a = secretId;
            fVar.f45b = str;
            fVar.f54e = new j0(17);
            c4.b bVar = new c4.b(9, z7);
            bVar.f333b = null;
            HandlerThread handlerThread = new HandlerThread("co");
            HandlerThread handlerThread2 = new HandlerThread("worker");
            handlerThread.start();
            handlerThread2.start();
            bVar.c = new Handler(handlerThread.getLooper());
            bVar.d = new Handler(handlerThread2.getLooper());
            fVar.f55f = bVar;
            c8.a aVar = new c8.a();
            aVar.f348l = QCloudAudioFrequence.QCloudAudioFrequence16k.getFrequence();
            aVar.f352p = 1;
            aVar.f340a = "SentenceRecognition";
            aVar.g = "2019-06-14";
            aVar.f341b = "ap-shanghai";
            aVar.c = System.currentTimeMillis() / 1000;
            aVar.d = (long) (Math.random() * 10000.0d);
            Random random = new Random();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i12 = 0; i12 < 16; i12++) {
                stringBuffer.append("zxcvbnmlkjhgfdsaqwertyuiopQWERTYUIOPASDFGHJKLZXCVBNM1234567890".charAt(random.nextInt(62)));
            }
            aVar.f351o = stringBuffer.toString();
            aVar.f347k = 2;
            aVar.f346j = 0;
            aVar.f345i = "asr.tencentcloudapi.com";
            aVar.f344h = "asr";
            fVar.f56h = aVar;
            fVar.f57i = -1L;
            fVar.f58j = "";
            a2.a aVar2 = new a2.a(2);
            new Thread(new a8.c(10, aVar2)).start();
            aVar2.f9b = new a8.d(fVar);
            this.c = fVar;
            aVar.f353q = 1;
            aVar.f352p = 0;
            fVar.g = null;
            fVar.d = new l5.a(i10, this);
        }
        if (!XXPermissions.isGranted(this.d, Permission.RECORD_AUDIO)) {
            com.cxincx.jz.widget.dialog.d.g(this.d, com.cxincx.jz.R.string.home_voice_permission_title, com.cxincx.jz.R.string.home_voice_permission_tip, com.cxincx.jz.R.string.tip_confirm, new c(this, i11));
            return;
        }
        if (z4) {
            Toaster.show(com.cxincx.jz.R.string.home_voice_permission_success);
            return;
        }
        try {
            this.c.h();
            j7.c.a("start voice record");
            d3.b.a("voice_start");
        } catch (Exception e2) {
            e2.printStackTrace();
            Toaster.show(com.cxincx.jz.R.string.home_voice_start_error);
            d3.b.a("voice_error");
        }
    }

    public final void h() throws Throwable {
        j7.c.a("stop voice record");
        f fVar = this.c;
        if (fVar == null) {
            return;
        }
        try {
            c4.b bVar = fVar.f55f;
            ((Handler) bVar.c).post(new com.tencent.cloud.qcloudasrsdk.onesentence.recorder.b(1, bVar));
            com.tencent.cloud.qcloudasrsdk.onesentence.recorder.d dVar = (com.tencent.cloud.qcloudasrsdk.onesentence.recorder.d) bVar.f333b;
            dVar.f4650e.await();
            Exception exc = dVar.d;
            if (exc != null) {
                throw exc;
            }
            fVar.g();
            if (fVar.d != null) {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    a8.b.a().post(new a8.c(1, fVar));
                    return;
                }
                l5.a aVar = fVar.d;
                aVar.getClass();
                j7.c.a("voice mRecording = false");
                d dVar2 = (d) aVar.f7596b;
                dVar2.g = false;
                if (a(dVar2)) {
                    return;
                }
                dVar2.f9428e.tvState.setText(com.cxincx.jz.R.string.home_voice_complete);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (e2 instanceof QCloudRecorder$InnerException) {
                QCloudRecorder$InnerException qCloudRecorder$InnerException = (QCloudRecorder$InnerException) e2;
                fVar.c("录音发生错误", new Exception(o1.a.c(qCloudRecorder$InnerException.code, qCloudRecorder$InnerException.message)));
            }
        }
    }
}
