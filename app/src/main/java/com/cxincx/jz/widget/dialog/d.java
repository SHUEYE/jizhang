package com.cxincx.jz.widget.dialog;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import com.cxincx.base.activity.BaseActivity;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.setting.export.p;
import com.cxincx.jz.setting.type.g;
import com.cxincx.jz.widget.CommonDatePickerDialog;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static MaterialAlertDialogBuilder a(Context context) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setCancelable(true);
        return materialAlertDialogBuilder;
    }

    public static void b(Context context, int i10, double d, int i11, b bVar) {
        View viewInflate = LayoutInflater.from(context).inflate(com.cxincx.jz.R.layout.widget_edit_amount_dialog, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt);
        if (d != 0.0d) {
            editText.setText(com.cxincx.jz.utils.b.i(d));
            editText.setSelection(editText.getText().length());
        }
        editText.setHint(i11);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        editText.setSelectAllOnFocus(true);
        z.p(editText, context, 200, false);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setView(viewInflate);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(23, editText, context));
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        if (context instanceof Activity) {
            alertDialogCreate.show();
        } else {
            k0.a.F(alertDialogCreate);
        }
        alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.setting.auto.b(editText, context, bVar, alertDialogCreate));
    }

    public static void c(XXBaseActivity xXBaseActivity, Calendar calendar, DatePickerDialog.OnDateSetListener onDateSetListener) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        MaterialDatePicker.Builder<Long> builder = MaterialDatePicker.Builder.datePicker();
        builder.setSelection(Long.valueOf(calendar2.getTimeInMillis()));
        builder.setPositiveButtonText(com.cxincx.jz.R.string.action_confirm);
        builder.setNegativeButtonText(com.cxincx.jz.R.string.action_today);
        MaterialDatePicker<Long> materialDatePickerA = builder.build();
        materialDatePickerA.addOnPositiveButtonClickListener(new a(onDateSetListener));
        materialDatePickerA.addOnNegativeButtonClickListener(new g(4, onDateSetListener));
        try {
            materialDatePickerA.show(xXBaseActivity.getSupportFragmentManager(), "common_date_picker");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void d(BaseActivity baseActivity, int i10, Date date, c cVar) {
        boolean zX;
        String string = baseActivity.getString(i10);
        synchronized (com.cxincx.jz.core.util.d.class) {
            zX = com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION);
        }
        if (zX) {
            return;
        }
        CommonDatePickerDialog.show(baseActivity, string, date != null ? date.getTime() : System.currentTimeMillis(), 0, new p(13, cVar));
    }

    public static void e(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.action_delete);
        materialAlertDialogBuilder.setMessage((CharSequence) str);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, onClickListener);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    public static AlertDialog f(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle((CharSequence) str);
        materialAlertDialogBuilder.setMessage((CharSequence) str2);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) str3, onClickListener);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        return materialAlertDialogBuilder.show();
    }

    public static void g(Context context, int i10, int i11, int i12, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setMessage(i11);
        materialAlertDialogBuilder.setPositiveButton(i12, onClickListener);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    public static void h(XXBaseActivity xXBaseActivity, int i10, int i11, int i12, DialogInterface.OnClickListener onClickListener, int i13, DialogInterface.OnClickListener onClickListener2) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xXBaseActivity);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setMessage(i11);
        materialAlertDialogBuilder.setPositiveButton(i12, onClickListener);
        materialAlertDialogBuilder.setNegativeButton(i13, onClickListener2);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    public static void i(XxActivity xxActivity, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xxActivity);
        materialAlertDialogBuilder.setTitle((CharSequence) str);
        materialAlertDialogBuilder.setMessage((CharSequence) str2);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) str3, onClickListener);
        materialAlertDialogBuilder.setNegativeButton((CharSequence) str4, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    public static void j(XXBaseActivity xXBaseActivity, int i10, String str, int i11, int i12, b bVar) {
        int i13 = com.cxincx.jz.R.string.action_confirm;
        int i14 = com.cxincx.jz.R.string.action_cancel;
        View viewInflate = LayoutInflater.from(xXBaseActivity).inflate(com.cxincx.jz.R.layout.widget_edit_dialog, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt);
        editText.setText(str);
        editText.setHint(i11);
        if (i12 > 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i12)});
        }
        editText.setSelectAllOnFocus(true);
        z.p(editText, xXBaseActivity, 200, false);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xXBaseActivity);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setView(viewInflate);
        if (i13 > 0) {
            materialAlertDialogBuilder.setPositiveButton(i13, (DialogInterface.OnClickListener) null);
        }
        if (i14 > 0) {
            materialAlertDialogBuilder.setNegativeButton(i14, (DialogInterface.OnClickListener) null);
        }
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        alertDialogCreate.show();
        if (i13 > 0) {
            alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.detail.widget.i(bVar, alertDialogCreate, editText));
        }
    }

    public static void k(Activity activity, int i10, DialogInterface.OnClickListener onClickListener) {
        try {
            new MaterialAlertDialogBuilder(activity).setItems(i10, onClickListener).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void l(Context context, String[] strArr, DialogInterface.OnClickListener onClickListener) {
        try {
            new MaterialAlertDialogBuilder(context).setItems((CharSequence[]) strArr, onClickListener).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void m(XXBaseActivity xXBaseActivity, int i10, String[] strArr, boolean z4, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder items = new MaterialAlertDialogBuilder(xXBaseActivity).setItems((CharSequence[]) strArr, onClickListener);
        items.setTitle(i10);
        if (z4) {
            items.setPositiveButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        }
        try {
            items.show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void n(XXBaseActivity xXBaseActivity, String str, int i10, DialogInterface.OnClickListener onClickListener) {
        try {
            new MaterialAlertDialogBuilder(xXBaseActivity).setTitle((CharSequence) str).setItems(i10, onClickListener).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void o(XXBaseActivity xXBaseActivity, String[] strArr, boolean z4, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder items = new MaterialAlertDialogBuilder(xXBaseActivity).setItems((CharSequence[]) strArr, onClickListener);
        if (z4) {
            items.setPositiveButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        }
        try {
            items.show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void p(XXBaseActivity xXBaseActivity, int i10, int i11, int i12, int i13, b bVar) {
        View viewInflate = LayoutInflater.from(xXBaseActivity).inflate(com.cxincx.jz.R.layout.widget_edit_number_dialog, (ViewGroup) null);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.cxincx.jz.R.id.layout);
        if (i11 != -1) {
            textInputEditText.setText(String.valueOf(i11));
        }
        textInputLayout.setHint(i12);
        if (i13 > 0) {
            textInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i13)});
        }
        textInputEditText.setSelectAllOnFocus(true);
        z.p(textInputEditText, xXBaseActivity, 200, false);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xXBaseActivity);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setView(viewInflate);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(22, textInputEditText, xXBaseActivity));
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.setting.auto.b(textInputEditText, xXBaseActivity, bVar, alertDialogCreate));
    }

    public static void q(View view, String[] strArr, int i10, final DialogInterface.OnClickListener onClickListener) {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view, i10);
        Menu menu = popupMenu.getMenu();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            menu.add(0, i11 + 1000, i11, strArr[i11]);
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.cxincx.jz.widget.dialog.CommonDialog$14
            public boolean onMenuItemClick(MenuItem menuItem) {
                onClickListener.onClick(null, menuItem.getOrder());
                return true;
            }
        });
        popupMenu.show();
    }

    public static void r(XXBaseActivity xXBaseActivity, Calendar calendar, TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        MaterialTimePicker.Builder jVar = new MaterialTimePicker.Builder();
        jVar.setTimeFormat(TimeFormat.CLOCK_24H);
        jVar.setHour(calendar.get(11));
        jVar.setMinute(calendar.get(12));
        jVar.setPositiveButtonText(com.cxincx.jz.R.string.action_confirm);
        jVar.setNegativeButtonText(com.cxincx.jz.R.string.action_current);
        jVar.setInputMode(MaterialTimePicker.INPUT_MODE_CLOCK);
        MaterialTimePicker materialTimePickerNewInstance = jVar.build();
        materialTimePickerNewInstance.addOnPositiveButtonClickListener(new c4.a(22, onTimeSetListener, materialTimePickerNewInstance, false));
        materialTimePickerNewInstance.addOnNegativeButtonClickListener(new g(3, onTimeSetListener));
        try {
            materialTimePickerNewInstance.show(xXBaseActivity.getSupportFragmentManager(), "common_time_picker");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static AlertDialog s(Context context, String str) {
        return t(context, context.getString(com.cxincx.jz.R.string.tip), str);
    }

    public static AlertDialog t(Context context, String str, String str2) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle((CharSequence) str);
        materialAlertDialogBuilder.setMessage((CharSequence) str2);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.tip_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        return materialAlertDialogBuilder.show();
    }

    public static void u(XXBaseActivity xXBaseActivity, int i10) {
        t(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.tip), xXBaseActivity.getString(i10));
    }

    public static void v(XXBaseActivity xXBaseActivity, int i10, int i11, boolean z4) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xXBaseActivity);
        materialAlertDialogBuilder.setTitle(i10);
        materialAlertDialogBuilder.setMessage(i11);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.tip_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(z4);
        materialAlertDialogBuilder.show();
    }
}
