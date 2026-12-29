package com.cxincx.jz.detail;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.cxincx.jz.detail.vm.DetailPhotoAutoDeleter$Item;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity f1395a;

    public m0(DetailPhotoActivity detailPhotoActivity) {
        this.f1395a = detailPhotoActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        DetailPhotoActivity detailPhotoActivity = this.f1395a;
        String str = (String) detailPhotoActivity.mList.remove(detailPhotoActivity.mBinding.viewpager.getCurrentItem());
        com.cxincx.jz.detail.vm.j jVar = detailPhotoActivity.mAutoDeleter;
        if (jVar.f1600a != null && !TextUtils.isEmpty(str)) {
            Iterator it = jVar.f1600a.iterator();
            while (it.hasNext()) {
                DetailPhotoAutoDeleter$Item detailPhotoAutoDeleter$Item = (DetailPhotoAutoDeleter$Item) it.next();
                if (str.equals(detailPhotoAutoDeleter$Item.f1542b)) {
                    j7.c.a("DetailPhotoAutoDeleter remove " + detailPhotoAutoDeleter$Item.f1541a);
                    it.remove();
                    break;
                }
            }
        }
        if (detailPhotoActivity.mList.isEmpty()) {
            detailPhotoActivity.performBackPressed();
        } else {
            detailPhotoActivity.mAdapter.notifyDataSetChanged();
        }
    }
}
