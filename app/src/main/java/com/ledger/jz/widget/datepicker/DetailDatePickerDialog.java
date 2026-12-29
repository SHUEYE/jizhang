package com.ledger.jz.widget.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.DatePickerCustomFragmentBinding;
import com.ledger.jz.databinding.DatePickerFragmentBinding;
import com.google.android.material.chip.Chip;
import com.ogaclejapan.smarttablayout.utils.ViewPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.ViewPagerItems;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class DetailDatePickerDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public static final int TYPE_CUSTOM = 2;
    public static final int TYPE_MONTH = 0;
    public static final int TYPE_YEAR = 1;
    public DatePickerFragmentBinding mBinding;
    public b mCustomPage;
    public g mMonthPage;
    public j mYearPage;

    public DetailDatePickerDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    public static void show(Context context, int i10, Date date, Date date2) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", i10);
        if (date == null) {
            date = new Date();
        }
        bundle.putString("init2", o1.h.r(date.getTime()));
        if (i10 == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            bundle.putString("init3", BaseApplication.f1092a.getString(com.ledger.jz.R.string.date_picker_item_month, String.valueOf(calendar.get(2) + 1)));
        }
        bundle.putLong("init4", date.getTime());
        if (date2 != null) {
            bundle.putLong("init5", date2.getTime());
        }
        new DetailDatePickerDialog(context, bundle).show();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        DatePickerFragmentBinding datePickerFragmentBindingInflate = DatePickerFragmentBinding.inflate(layoutInflater);
        this.mBinding = datePickerFragmentBindingInflate;
        return datePickerFragmentBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        Bundle arguments = getArguments();
        this.mMonthPage = new g(this, arguments);
        this.mYearPage = new j(this, arguments);
        this.mCustomPage = new b(this, (XXBaseActivity) getRealContext(), arguments);
        h7.b bVarWith = ViewPagerItems.with(getContext());
        bVarWith.a(com.ledger.jz.R.string.date_picker_month, com.ledger.jz.R.layout.date_picker_month_fragment);
        bVarWith.a(com.ledger.jz.R.string.date_picker_year, com.ledger.jz.R.layout.date_picker_month_fragment);
        bVarWith.a(com.ledger.jz.R.string.date_picker_custom, com.ledger.jz.R.layout.date_picker_custom_fragment);
        ViewPagerItems viewPagerItems = bVarWith.f6340a;
        ViewPagerItemAdapter viewPagerItemAdapter = new ViewPagerItemAdapter(viewPagerItems) { // from class: com.ledger.jz.widget.datepicker.DetailDatePickerDialog.1
            @NonNull
            public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
                int i11 = 4;
                int i12 = 5;
                int i13 = 2;
                int i14 = 0;
                View view2 = (View) super.instantiateItem(viewGroup, i10);
                int i15 = 1;
                if (i10 == 0) {
                    g gVar = DetailDatePickerDialog.this.mMonthPage;
                    gVar.getClass();
                    Calendar calendar = Calendar.getInstance();
                    Bundle bundle = gVar.f2465b;
                    gVar.d = bundle.getString("init2");
                    gVar.f2466e = calendar.get(1);
                    GridView gridView = (GridView) view2.findViewById(com.ledger.jz.R.id.gv_list);
                    TextView textView = (TextView) view2.findViewById(com.ledger.jz.R.id.tv_year);
                    gVar.c = textView;
                    textView.setText(view2.getContext().getString(com.ledger.jz.R.string.date_picker_item_year, String.valueOf(calendar.get(1))));
                    ArrayList arrayList = new ArrayList(12);
                    for (int i16 = 1; i16 <= 12; i16++) {
                        arrayList.add(view2.getContext().getString(com.ledger.jz.R.string.date_picker_item_month, String.valueOf(i16)));
                    }
                    e eVar = new e(view2.getContext(), arrayList, new j7.d(11, gVar, calendar));
                    eVar.d = bundle.getString("init3");
                    eVar.f2460f = String.valueOf(calendar.get(1)).equals(gVar.d);
                    eVar.notifyDataSetChanged();
                    eVar.g = calendar.get(1) == gVar.f2466e;
                    eVar.f2459e = view2.getContext().getString(com.ledger.jz.R.string.date_picker_item_month, String.valueOf(Calendar.getInstance().get(2) + 1));
                    gridView.setAdapter((ListAdapter) eVar);
                    view2.findViewById(com.ledger.jz.R.id.img_left).setOnClickListener(new f(gVar, calendar, view2, eVar, 0));
                    view2.findViewById(com.ledger.jz.R.id.img_right).setOnClickListener(new f(gVar, calendar, view2, eVar, 1));
                    view2.findViewById(com.ledger.jz.R.id.btn_current).setOnClickListener(new c4.a(21, gVar, calendar));
                    return view2;
                }
                if (i10 == 1) {
                    j jVar = DetailDatePickerDialog.this.mYearPage;
                    jVar.getClass();
                    GridView gridView2 = (GridView) view2.findViewById(com.ledger.jz.R.id.gv_list);
                    jVar.c = gridView2;
                    gridView2.setNumColumns(5);
                    view2.findViewById(com.ledger.jz.R.id.tv_year).setVisibility(4);
                    jVar.a(view2.getContext(), jVar.f2474e.get(1));
                    view2.findViewById(com.ledger.jz.R.id.img_left).setOnClickListener(new i(jVar, view2, i14));
                    view2.findViewById(com.ledger.jz.R.id.img_right).setOnClickListener(new i(jVar, view2, i15));
                    Chip chip = (Chip) view2.findViewById(com.ledger.jz.R.id.btn_current);
                    chip.setText(com.ledger.jz.R.string.setting_export_current_year);
                    chip.setOnClickListener(new com.ledger.jz.setting.type.g(i13, jVar));
                    return view2;
                }
                b bVar = DetailDatePickerDialog.this.mCustomPage;
                bVar.getClass();
                bVar.d = DatePickerCustomFragmentBinding.bind(view2);
                Bundle bundle2 = bVar.f2452b;
                long j3 = bundle2.getLong("init4", -1L);
                long j4 = bundle2.getLong("init5", -1L);
                XXBaseActivity xXBaseActivity = bVar.c;
                if (j3 > 0) {
                    bVar.d.tvDateStart.setText(o1.h.v(j3));
                    bVar.d.tvDateStart.setTextColor(com.ledger.jz.core.util.c.d(xXBaseActivity));
                    bVar.f2453e = new Date(j3);
                }
                if (j4 > 0) {
                    bVar.d.tvDateEnd.setText(o1.h.v(j4));
                    bVar.d.tvDateEnd.setTextColor(com.ledger.jz.core.util.c.d(xXBaseActivity));
                    bVar.f2454f = new Date(j4);
                }
                bVar.d.tv1.setOnClickListener(new a(bVar, i13));
                bVar.d.tv7.setOnClickListener(new a(bVar, 3));
                bVar.d.tv30.setOnClickListener(new a(bVar, i11));
                bVar.d.tv90.setOnClickListener(new a(bVar, i12));
                bVar.d.tv180.setOnClickListener(new a(bVar, 6));
                bVar.d.tv365.setOnClickListener(new a(bVar, 7));
                bVar.d.tvAll.setOnClickListener(new a(bVar, 8));
                bVar.d.tvWeek.setOnClickListener(new a(bVar, 9));
                bVar.d.tvDateStart.setOnClickListener(new a(bVar, 10));
                bVar.d.tvDateEnd.setOnClickListener(new a(bVar, i14));
                bVar.d.btnConfirm.setOnClickListener(new a(bVar, i15));
                return view2;
            }
        };
        this.mBinding.viewpager.setOffscreenPageLimit(viewPagerItems.size());
        this.mBinding.viewpager.setAdapter(viewPagerItemAdapter);
        if (arguments != null) {
            this.mBinding.viewpager.setCurrentItem(arguments.getInt("init", 0));
        }
        DatePickerFragmentBinding datePickerFragmentBinding = this.mBinding;
        datePickerFragmentBinding.tabLayout.setupWithViewPager(datePickerFragmentBinding.viewpager);
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
