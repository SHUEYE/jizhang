package v2;

import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements View.OnClickListener {
    public abstract void a();
    public final void onClick(View view) {
        if (com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION)) {
            return;
        }
        a();
    }
}
