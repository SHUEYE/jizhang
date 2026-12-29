package g1;

import android.text.TextUtils;
import androidx.core.provider.FontsContractCompat;
import com.alicloud.databox.opensdk.h;
import f1.b;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6285b;
    public final String c;

    public a(int i10, String str, String fileId) {
        this.f6284a = i10;
        switch (i10) {
            case 1:
                k.e(fileId, "fileId");
                this.f6285b = str;
                this.c = fileId;
                break;
            default:
                this.f6285b = str;
                this.c = fileId;
                break;
        }
    }
    public Map a() {
        return z.k(new Pair("drive_id", this.f6285b), new Pair(FontsContractCompat.Columns.FILE_ID, this.c), new Pair("video_thumbnail_time", null), new Pair("video_thumbnail_width", null), new Pair("image_thumbnail_width", null));
    }

    public JSONObject b() {
        String str = this.c;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e2) {
            b.d(e2);
            return null;
        }
    }
    public String d() {
        return "adrive/v1.0/openFile/get";
    }

    public String toString() {
        switch (this.f6284a) {
            case 0:
                return "<Letter envelop=" + this.f6285b + " body=" + this.c + ">";
            default:
                return super.toString();
        }
    }
}
