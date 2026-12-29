package v5;

import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import com.flask.colorpicker.ColorPickerView;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ColorPickerView f9169a;

    public c(ColorPickerView colorPickerView) {
        this.f9169a = colorPickerView;
    }
    public final void afterTextChanged(Editable editable) {
    }
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        try {
            int color = Color.parseColor(charSequence.toString());
            ColorPickerView colorPickerView = this.f9169a;
            colorPickerView.d(color, false);
            colorPickerView.e();
            colorPickerView.invalidate();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
