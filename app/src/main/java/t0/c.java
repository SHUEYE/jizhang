// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package t0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagGroupEntity;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.hjq.toast.Toaster;
import com.thegrizzlylabs.sardineandroid.impl.SardineException;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import o1.h;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements h8.a {

    public static void b() {
        h1.a.y(BaseApplication.f1092a, "wx_user", "id");
        h1.a.y(BaseApplication.f1092a, "wx_user", "name");
        h1.a.y(BaseApplication.f1092a, "wx_user", "url");
        h1.a.y(BaseApplication.f1092a, "wx_user", "time");
    }

    public static File c(File file, int i10, int i11, Bitmap.CompressFormat compressFormat, String str) throws Throwable {
        File parentFile = new File(str).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(str);
            try {
                h(file, i10, i11).compress(compressFormat, 80, fileOutputStream2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
                return new File(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            Throwable th = th2;
        }
        return null;
    }

    public static void d(Collection collection, long j3, boolean z4) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            MemberEntity memberEntity = (MemberEntity) it.next();
            MemberEntity memberEntityW = q.w(j3, memberEntity.name);
            if (memberEntityW == null || z4) {
                MemberEntity memberEntityF = memberEntity.clone();
                memberEntityF.isDefault = false;
                if (memberEntityW != null) {
                    memberEntityF.id = memberEntityW.id;
                    memberEntityF.isDefault = memberEntityW.isDefault;
                }
                memberEntityF.bookId = j3;
                arrayList.add(memberEntityF);
            }
        }
        com.cxincx.jz.core.db.h.n(MemberEntity.class).k(arrayList);
    }

    public static void e(Collection collection, long j3, boolean z4) {
        HashSet<ShopGroupEntity> hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(((ShopEntity) it.next()).group.getTarget());
        }
        j7.c.a("copyToOtherBook group size:" + hashSet.size());
        ArrayList arrayList = new ArrayList();
        for (ShopGroupEntity shopGroupEntity : hashSet) {
            ShopGroupEntity shopGroupEntityE = q.q(j3);
            if (shopGroupEntityE == null || z4) {
                ShopGroupEntity shopGroupEntity2 = new ShopGroupEntity();
                shopGroupEntity2.name = shopGroupEntity.name;
                shopGroupEntity2.isDelete = shopGroupEntity.isDelete;
                shopGroupEntity2.order = shopGroupEntity.order;
                shopGroupEntity2.bookId = shopGroupEntity.bookId;
                if (shopGroupEntityE != null) {
                    shopGroupEntity2.id = shopGroupEntityE.id;
                }
                shopGroupEntity2.bookId = j3;
                arrayList.add(shopGroupEntity2);
            }
        }
        com.cxincx.jz.core.db.h.n(ShopGroupEntity.class).k(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ShopEntity shopEntity = (ShopEntity) it2.next();
            ShopEntity shopEntityD = q.D(j3, shopEntity.name);
            if (shopEntityD == null || z4) {
                ShopEntity shopEntityF = shopEntity.clone();
                if (shopEntityD != null) {
                    shopEntityF.id = shopEntityD.id;
                }
                shopEntityF.bookId = j3;
                shopEntityF.group.setTarget(q.q(j3));
                arrayList2.add(shopEntityF);
            }
        }
        com.cxincx.jz.core.db.h.n(ShopEntity.class).k(arrayList2);
    }

    public static void f(Collection collection, long j3, boolean z4) {
        HashSet<TagGroupEntity> hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(((TagEntity) it.next()).group.getTarget());
        }
        j7.c.a("copyToOtherBook group size:" + hashSet.size());
        ArrayList arrayList = new ArrayList();
        for (TagGroupEntity tagGroupEntity : hashSet) {
            TagGroupEntity tagGroupEntityI = q.I(j3, tagGroupEntity.name, false);
            if (tagGroupEntityI == null || z4) {
                TagGroupEntity tagGroupEntity2 = new TagGroupEntity();
                tagGroupEntity2.name = tagGroupEntity.name;
                tagGroupEntity2.isDelete = tagGroupEntity.isDelete;
                tagGroupEntity2.order = tagGroupEntity.order;
                tagGroupEntity2.bookId = tagGroupEntity.bookId;
                if (tagGroupEntityI != null) {
                    tagGroupEntity2.id = tagGroupEntityI.id;
                }
                tagGroupEntity2.bookId = j3;
                arrayList.add(tagGroupEntity2);
            }
        }
        com.cxincx.jz.core.db.h.n(TagGroupEntity.class).k(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            TagEntity tagEntity = (TagEntity) it2.next();
            TagEntity tagEntityH = q.J(j3, -1L, tagEntity.name);
            if (tagEntityH == null || z4) {
                TagEntity tagEntityF = tagEntity.clone();
                if (tagEntityH != null) {
                    tagEntityF.id = tagEntityH.id;
                }
                tagEntityF.bookId = j3;
                tagEntityF.group.setTarget(q.I(j3, tagEntity.group.getTarget().name, true));
                arrayList2.add(tagEntityF);
            }
        }
        com.cxincx.jz.core.db.h.n(TagEntity.class).k(arrayList2);
    }


    public static Bitmap h(File file, int i10, int i11) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i12 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int iMax = Math.max(options.outHeight, options.outWidth);
        int iMin = Math.min(options.outHeight, options.outWidth);
        int iMax2 = Math.max(i10, i11);
        int iMin2 = Math.min(i10, i11);
        if (iMin2 <= 0) {
            iMin2 = 4000;
        }
        if (iMax2 <= 0) {
            iMax2 = iMin > 0 ? (int) Math.ceil((((float) iMax) / ((float) iMin)) * iMin2) : 6000;
        }
        if (iMax > iMax2 || iMin > iMin2) {
            int i13 = iMax / 2;
            int i14 = iMin / 2;
            while (i13 / i12 >= iMax2 && i14 / i12 >= iMin2) {
                i12 *= 2;
            }
        }
        options.inSampleSize = i12;
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int attributeInt;
        try {
            attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
        } catch (Exception _e) {
            attributeInt = 0;
        }
        Matrix matrix = new Matrix();
        if (attributeInt == 6) {
            matrix.postRotate(90.0f);
        } else if (attributeInt == 3) {
            matrix.postRotate(180.0f);
        } else if (attributeInt == 8) {
            matrix.postRotate(270.0f);
        }
        return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
    }

    public static int i(int i10) {
        return (int) TypedValue.applyDimension(1, i10, Resources.getSystem().getDisplayMetrics());
    }

    public static String k() {
        String str = (String) h1.a.q(BaseApplication.f1092a, "wx_user", "id", "");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("wait".equals(str)) {
            return "wait";
        }
        String strL = l.l();
        j7.c.a("android id:" + strL);
        return c0.b.e(str, strL);
    }

    public static String l() {
        String str = (String) h1.a.q(BaseApplication.f1092a, "wx_user", "name", "");
        return TextUtils.isEmpty(str) ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.user_name_empty) : str;
    }


    public static String n() {
        return (String) h1.a.q(BaseApplication.f1092a, "wx_user", "type", "wx");
    }

    public static boolean o() {
        return p(k());
    }

    public static boolean p(String str) {
        return (TextUtils.isEmpty(str) || "wait".equals(str)) ? false : true;
    }

    public static void q(String str, String str2) {
        d.o(DeviceConfig.getAndroidId(BaseApplication.f1092a), "id");
        h1.a.x(BaseApplication.f1092a, "wx_user", "id", c0.b.f(str, l.l()));
        h1.a.x(BaseApplication.f1092a, "wx_user", "time", Long.valueOf(System.currentTimeMillis()));
        h1.a.x(BaseApplication.f1092a, "wx_user", "type", str2);
    }

    public static void r(String str, String str2) {
        h1.a.x(BaseApplication.f1092a, "wx_user", "name", str);
        h1.a.x(BaseApplication.f1092a, "wx_user", "url", str2);
        ;
        Toaster.show(com.cxincx.jz.R.string.vip_login_wx_success);
        da.e.b().e(new o5.b());
        da.e.b().e(new n5.a(1));
    }

    public static void s(ViewGroup viewGroup, float f3) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).setElevation(f3);
        }
    }

    public static void t(View view, MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.isElevationOverlayEnabled()) {
            float elevation = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                elevation += ((View) parent).getElevation();
            }
            materialShapeDrawable.setParentAbsoluteElevation(elevation);
        }
    }

    public static void u(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            t(viewGroup, (MaterialShapeDrawable) background);
        }
    }

}
