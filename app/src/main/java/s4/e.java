package s4;

import androidx.appcompat.app.AppCompatDelegate;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final HashSet c = new HashSet(Arrays.asList(14, 15, 16, 17, 18, 19, 20, 21, 22, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, Integer.valueOf(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR), Integer.valueOf(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY), Integer.valueOf(UMErrorCode.E_UM_BE_JSON_FAILED), Integer.valueOf(UMErrorCode.E_UM_BE_CREATE_FAILED), Integer.valueOf(UMErrorCode.E_UM_BE_DEFLATE_FAILED), Integer.valueOf(UMErrorCode.E_UM_BE_RAW_OVERSIZE), Integer.valueOf(UMErrorCode.E_UM_BE_FILE_OVERSIZE), 115, 116, 117, 118, 119, Integer.valueOf(UMErrorCode.E_UM_BE_NOT_MAINPROCESS), Integer.valueOf(UMErrorCode.E_UM_BE_EMPTY_URL_PATH), Integer.valueOf(UMErrorCode.E_UM_BE_ERROR_WORK_MODE), 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149, 150, 151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8972a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f8973b = new HashMap();

    public final boolean a(int i10) {
        if (i10 < 164) {
            return c.contains(Integer.valueOf(i10));
        }
        String str = (String) this.f8973b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("y") || lowerCase.contains("m") || lowerCase.contains("d") || lowerCase.contains(bv.aE) || lowerCase.contains(bv.az) || lowerCase.contains("am/pm");
    }
}
