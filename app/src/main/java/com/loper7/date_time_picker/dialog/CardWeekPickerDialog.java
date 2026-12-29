package com.loper7.date_time_picker.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import b9.c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.loper7.date_time_picker.R;
import com.loper7.date_time_picker.ext.CalendarExtKt;
import com.loper7.date_time_picker.ext.ListExtKt;
import com.loper7.date_time_picker.number_picker.NumberPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.k;
import o1.h;

/* JADX INFO: loaded from: classes4.dex */
public class CardWeekPickerDialog extends BottomSheetDialog implements View.OnClickListener {
    public static final int CARD = 0;
    public static final int CUBE = 1;
    public static final Companion Companion = new Companion(null);
    public static final int STACK = 2;
    private static final class LazyHolder {
        private final b9.a init;
        private Object value;
        private boolean initialized;

        LazyHolder(b9.a init) {
            this.init = init;
        }

        Object getValue() {
            if (!this.initialized) {
                this.value = this.init.mo91invoke();
                this.initialized = true;
            }
            return this.value;
        }
    }

    private Builder builder;
    private final LazyHolder calendar$delegate;
    private final LazyHolder divider_bottom$delegate;
    private final LazyHolder divider_line$delegate;
    private final LazyHolder linear_bg$delegate;
    private BottomSheetBehavior<FrameLayout> mBehavior;
    private final LazyHolder np_week$delegate;
    private final LazyHolder tv_cancel$delegate;
    private final LazyHolder tv_submit$delegate;
    private final LazyHolder tv_title$delegate;
    private List<List<Long>> weeksData;

    public static final class Builder {
        public int assistColor;
        public String cancelText;
        public String chooseText;
        private Context context;
        public long defaultMillisecond;
        public int dividerColor;
        public boolean endContain;
        public long endMillisecond;
        public b9.b formatter;
        public int model;
        public b9.a onCancelListener;
        public c onChooseListener;
        public boolean startContain;
        public long startMillisecond;
        public int themeColor;
        public String titleValue;
        public boolean wrapSelectorWheel;

        public Builder(Context context) {
            k.e(context, "context");
            this.context = context;
            this.cancelText = "取消";
            this.chooseText = "确定";
            this.wrapSelectorWheel = true;
            this.startContain = true;
            this.endContain = true;
        }

        public static /* synthetic */ Builder setEndMillisecond$default(Builder builder, long j3, boolean z4, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z4 = true;
            }
            return builder.setEndMillisecond(j3, z4);
        }

        public static /* synthetic */ Builder setOnCancel$default(Builder builder, String str, b9.a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "取消";
            }
            if ((i10 & 2) != 0) {
                aVar = null;
            }
            return builder.setOnCancel(str, aVar);
        }

        public static /* synthetic */ Builder setOnChoose$default(Builder builder, String str, c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "确定";
            }
            if ((i10 & 2) != 0) {
                cVar = null;
            }
            return builder.setOnChoose(str, cVar);
        }

        public static /* synthetic */ Builder setStartMillisecond$default(Builder builder, long j3, boolean z4, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z4 = true;
            }
            return builder.setStartMillisecond(j3, z4);
        }

        public final CardWeekPickerDialog build() {
            return new CardWeekPickerDialog(this.context, this);
        }

        public final Builder setAssistColor(@ColorInt int i10) {
            this.assistColor = i10;
            return this;
        }

        public final Builder setBackGroundModel(int i10) {
            this.model = i10;
            return this;
        }

        public final Builder setDefaultMillisecond(long j3) {
            this.defaultMillisecond = j3;
            return this;
        }

        public final Builder setDividerColor(@ColorInt int i10) {
            this.dividerColor = i10;
            return this;
        }

        public final Builder setEndMillisecond(long j3, boolean z4) {
            this.endMillisecond = j3;
            this.endContain = z4;
            return this;
        }

        public final Builder setFormatter(b9.b formatter) {
            k.e(formatter, "formatter");
            this.formatter = formatter;
            return this;
        }

        public final Builder setOnCancel(String text, b9.a aVar) {
            k.e(text, "text");
            this.onCancelListener = aVar;
            this.cancelText = text;
            return this;
        }

        public final Builder setOnChoose(String text, c cVar) {
            k.e(text, "text");
            this.onChooseListener = cVar;
            this.chooseText = text;
            return this;
        }

        public final Builder setStartMillisecond(long j3, boolean z4) {
            this.startMillisecond = j3;
            this.startContain = z4;
            return this;
        }

        public final Builder setThemeColor(@ColorInt int i10) {
            this.themeColor = i10;
            return this;
        }

        public final Builder setTitle(String value) {
            k.e(value, "value");
            this.titleValue = value;
            return this;
        }

        public final Builder setWrapSelectorWheel(boolean z4) {
            this.wrapSelectorWheel = z4;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] call: com.loper7.date_time_picker.dialog.CardWeekPickerDialog.Companion.<init>():void type: THIS */
        public /* synthetic */ Companion(Object gVar) {
            this();
        }

        public final Builder builder(final Context context) {
            k.e(context, "context");
            return new CardWeekPickerDialog.Builder(context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardWeekPickerDialog(Context context) {
        super(context);
        k.e(context, "context");
        this.np_week$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$np_week$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final NumberPicker mo91invoke() {
                return (NumberPicker) CardWeekPickerDialog.this.getDelegate().findViewById(R.id.np_week);
            }
        });
        this.tv_cancel$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$tv_cancel$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final TextView mo91invoke() {
                return (TextView) CardWeekPickerDialog.this.getDelegate().findViewById(R.id.dialog_cancel);
            }
        });
        this.tv_submit$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$tv_submit$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final TextView mo91invoke() {
                return (TextView) CardWeekPickerDialog.this.getDelegate().findViewById(R.id.dialog_submit);
            }
        });
        this.tv_title$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$tv_title$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final TextView mo91invoke() {
                return (TextView) CardWeekPickerDialog.this.getDelegate().findViewById(R.id.tv_title);
            }
        });
        this.linear_bg$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$linear_bg$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final LinearLayout mo91invoke() {
                return (LinearLayout) CardWeekPickerDialog.this.getDelegate().findViewById(R.id.linear_bg);
            }
        });
        this.divider_bottom$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$divider_bottom$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final View mo91invoke() {
                return CardWeekPickerDialog.this.getDelegate().findViewById(R.id.divider_bottom);
            }
        });
        this.divider_line$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$divider_line$2
            {
            }

            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final View mo91invoke() {
                return CardWeekPickerDialog.this.getDelegate().findViewById(R.id.dialog_select_border);
            }
        });
        this.calendar$delegate = new LazyHolder(new b9.a() { // from class: com.loper7.date_time_picker.dialog.CardWeekPickerDialog$calendar$2
            /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke */
            public final Calendar mo91invoke() {
                return Calendar.getInstance();
            }
        });
        this.weeksData = new ArrayList();
        this.builder = Companion.builder(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardWeekPickerDialog(Context context, Builder builder) {
        this(context);
        k.e(context, "context");
        k.e(builder, "builder");
        this.builder = builder;
    }

    private final Calendar getCalendar() {
        return (Calendar) this.calendar$delegate.getValue();
    }

    private final View getDivider_bottom() {
        return (View) this.divider_bottom$delegate.getValue();
    }

    private final View getDivider_line() {
        return (View) this.divider_line$delegate.getValue();
    }

    private final LinearLayout getLinear_bg() {
        return (LinearLayout) this.linear_bg$delegate.getValue();
    }

    private final NumberPicker getNp_week() {
        return (NumberPicker) this.np_week$delegate.getValue();
    }

    private final TextView getTv_cancel() {
        return (TextView) this.tv_cancel$delegate.getValue();
    }

    private final TextView getTv_submit() {
        return (TextView) this.tv_submit$delegate.getValue();
    }

    private final TextView getTv_title() {
        return (TextView) this.tv_title$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-2$lambda-1, reason: not valid java name */
    public static final String m88onCreate$lambda2$lambda1(CardWeekPickerDialog this$0, int i10) {
        k.e(this$0, "this$0");
        List<String> formatList = ListExtKt.toFormatList(this$0.weeksData.get(i10 - 1), "yyyy/MM/dd");
        return formatList.get(0) + "  -  " + formatList.get(formatList.size() - 1);
    }
    public void onClick(View v) {
        Builder builder;
        b9.a aVar;
        Builder builder2;
        c cVar;
        k.e(v, "v");
        dismiss();
        int id = v.getId();
        if (id == R.id.dialog_submit) {
            NumberPicker np_week = getNp_week();
            if (np_week != null && (builder2 = this.builder) != null && (cVar = builder2.onChooseListener) != null) {
                List<Long> list = this.weeksData.get(np_week.getValue() - 1);
                String str = np_week.getFormatter().format(np_week.getValue());
                k.d(str, "formatter.format(value)");
                cVar.invoke(list, str);
            }
        } else if (id == R.id.dialog_cancel && (builder = this.builder) != null && (aVar = builder.onCancelListener) != null) {
            aVar.mo91invoke();
        }
        dismiss();
    }
    public void onCreate(Bundle bundle) {
        b9.b bVar;
        setContentView(R.layout.dt_dialog_week_picker);
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) getDelegate().findViewById(R.id.design_bottom_sheet);
        k.b(frameLayout);
        frameLayout.setBackgroundColor(0);
        this.mBehavior = BottomSheetBehavior.from(frameLayout);
        Calendar calendar = getCalendar();
        k.d(calendar, "calendar");
        this.weeksData = CalendarExtKt.getWeeks$default(calendar, 0L, 0L, false, false, 15, null);
        Builder builder = this.builder;
        if (builder != null) {
            Calendar calendar2 = getCalendar();
            k.d(calendar2, "calendar");
            this.weeksData = CalendarExtKt.getWeeks(calendar2, builder.startMillisecond, builder.endMillisecond, builder.startContain, builder.endContain);
            if (builder.model != 0) {
                LinearLayout linear_bg = getLinear_bg();
                k.b(linear_bg);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(linear_bg.getLayoutParams());
                int i10 = builder.model;
                if (i10 == 0) {
                    Context context = getContext();
                    k.d(context, "context");
                    int iG = h.g(context, 12.0f);
                    Context context2 = getContext();
                    k.d(context2, "context");
                    int iG2 = h.g(context2, 12.0f);
                    Context context3 = getContext();
                    k.d(context3, "context");
                    int iG3 = h.g(context3, 12.0f);
                    Context context4 = getContext();
                    k.d(context4, "context");
                    layoutParams.setMargins(iG, iG2, iG3, h.g(context4, 12.0f));
                    LinearLayout linear_bg2 = getLinear_bg();
                    k.b(linear_bg2);
                    linear_bg2.setLayoutParams(layoutParams);
                    LinearLayout linear_bg3 = getLinear_bg();
                    k.b(linear_bg3);
                    linear_bg3.setBackgroundResource(R.drawable.shape_bg_round_white_5);
                } else if (i10 == 1) {
                    layoutParams.setMargins(0, 0, 0, 0);
                    LinearLayout linear_bg4 = getLinear_bg();
                    k.b(linear_bg4);
                    linear_bg4.setLayoutParams(layoutParams);
                    LinearLayout linear_bg5 = getLinear_bg();
                    k.b(linear_bg5);
                    linear_bg5.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.colorTextWhite));
                } else if (i10 != 2) {
                    layoutParams.setMargins(0, 0, 0, 0);
                    LinearLayout linear_bg6 = getLinear_bg();
                    k.b(linear_bg6);
                    linear_bg6.setLayoutParams(layoutParams);
                    LinearLayout linear_bg7 = getLinear_bg();
                    k.b(linear_bg7);
                    linear_bg7.setBackgroundResource(builder.model);
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                    LinearLayout linear_bg8 = getLinear_bg();
                    k.b(linear_bg8);
                    linear_bg8.setLayoutParams(layoutParams);
                    LinearLayout linear_bg9 = getLinear_bg();
                    k.b(linear_bg9);
                    linear_bg9.setBackgroundResource(R.drawable.shape_bg_top_round_white_15);
                }
            }
            String str = builder.titleValue;
            if (str == null || str.length() == 0) {
                TextView tv_title = getTv_title();
                k.b(tv_title);
                tv_title.setVisibility(8);
            } else {
                TextView tv_title2 = getTv_title();
                if (tv_title2 != null) {
                    tv_title2.setText(builder.titleValue);
                }
                TextView tv_title3 = getTv_title();
                if (tv_title3 != null) {
                    tv_title3.setVisibility(0);
                }
            }
            TextView tv_cancel = getTv_cancel();
            if (tv_cancel != null) {
                tv_cancel.setText(builder.cancelText);
            }
            TextView tv_submit = getTv_submit();
            if (tv_submit != null) {
                tv_submit.setText(builder.chooseText);
            }
            if (builder.themeColor != 0) {
                TextView tv_submit2 = getTv_submit();
                k.b(tv_submit2);
                tv_submit2.setTextColor(builder.themeColor);
                NumberPicker np_week = getNp_week();
                k.b(np_week);
                np_week.setSelectedTextColor(builder.themeColor);
            }
            Builder builder2 = this.builder;
            k.b(builder2);
            if (builder2.assistColor != 0) {
                TextView tv_title4 = getTv_title();
                if (tv_title4 != null) {
                    Builder builder3 = this.builder;
                    k.b(builder3);
                    tv_title4.setTextColor(builder3.assistColor);
                }
                TextView tv_cancel2 = getTv_cancel();
                if (tv_cancel2 != null) {
                    Builder builder4 = this.builder;
                    k.b(builder4);
                    tv_cancel2.setTextColor(builder4.assistColor);
                }
                NumberPicker np_week2 = getNp_week();
                k.b(np_week2);
                Builder builder5 = this.builder;
                k.b(builder5);
                np_week2.setTextColor(builder5.assistColor);
            }
            Builder builder6 = this.builder;
            k.b(builder6);
            if (builder6.dividerColor != 0) {
                View divider_bottom = getDivider_bottom();
                if (divider_bottom != null) {
                    Builder builder7 = this.builder;
                    k.b(builder7);
                    divider_bottom.setBackgroundColor(builder7.dividerColor);
                }
                View divider_line = getDivider_line();
                if (divider_line != null) {
                    Builder builder8 = this.builder;
                    k.b(builder8);
                    divider_line.setBackgroundColor(builder8.dividerColor);
                }
                NumberPicker np_week3 = getNp_week();
                k.b(np_week3);
                Builder builder9 = this.builder;
                k.b(builder9);
                np_week3.setDividerColor(builder9.dividerColor);
            }
        }
        NumberPicker np_week4 = getNp_week();
        if (np_week4 != null) {
            List<List<Long>> list = this.weeksData;
            if (list == null || list.isEmpty()) {
                return;
            }
            np_week4.setMinValue(1);
            np_week4.setMaxValue(this.weeksData.size());
            List<List<Long>> list2 = this.weeksData;
            Builder builder10 = this.builder;
            NumberPicker.Formatter formatter = null;
            np_week4.setValue(ListExtKt.index(list2, builder10 == null ? null : Long.valueOf(builder10.defaultMillisecond)) + 1);
            np_week4.setFocusable(true);
            np_week4.setFocusableInTouchMode(true);
            np_week4.setDescendantFocusability(393216);
            Builder builder11 = this.builder;
            np_week4.setWrapSelectorWheel(builder11 != null ? builder11.wrapSelectorWheel : true);
            Builder builder12 = this.builder;
            if (builder12 != null && (bVar = builder12.formatter) != null) {
                formatter = (NumberPicker.Formatter) bVar.invoke(this.weeksData);
            }
            if (formatter == null) {
                formatter = new NumberPicker.Formatter() { // from class: com.loper7.date_time_picker.dialog.a
                    public final String format(int i11) {
                        return CardWeekPickerDialog.m88onCreate$lambda2$lambda1(CardWeekPickerDialog.this, i11);
                    }
                };
            }
            np_week4.setFormatter(formatter);
        }
        TextView tv_cancel3 = getTv_cancel();
        k.b(tv_cancel3);
        tv_cancel3.setOnClickListener(this);
        TextView tv_submit3 = getTv_submit();
        k.b(tv_submit3);
        tv_submit3.setOnClickListener(this);
    }
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.setState(3);
    }
}
