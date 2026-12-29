package h7;

import android.content.Context;
import com.ogaclejapan.smarttablayout.utils.ViewPagerItems;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPagerItems f6340a;

    public b(Context context) {
        this.f6340a = new ViewPagerItems(context);
    }

    public final void a(int i10, int i11) {
        ViewPagerItems viewPagerItems = this.f6340a;
        viewPagerItems.add(new a(viewPagerItems.getContext().getString(i10), i11));
    }
}
