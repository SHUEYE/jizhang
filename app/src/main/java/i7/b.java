package i7;

import android.content.Context;
import android.os.Bundle;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentPagerItems f6501a;

    public b(Context context) {
        this.f6501a = new FragmentPagerItems(context);
    }

    public final void a(int i10, Class cls, Bundle bundle) {
        FragmentPagerItems fragmentPagerItems = this.f6501a;
        fragmentPagerItems.add(new a(fragmentPagerItems.getContext().getString(i10), cls.getName(), bundle));
    }

    public final void b(Class cls, int i10) {
        FragmentPagerItems fragmentPagerItems = this.f6501a;
        fragmentPagerItems.add(new a(fragmentPagerItems.getContext().getString(i10), cls.getName(), new Bundle()));
    }
}
