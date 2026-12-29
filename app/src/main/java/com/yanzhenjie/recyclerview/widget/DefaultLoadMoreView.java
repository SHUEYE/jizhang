package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.yanzhenjie.recyclerview.o;
import n2.d;
import n2.e;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultLoadMoreView extends LinearLayout implements o, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProgressBar f6085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f6086b;

    public DefaultLoadMoreView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(17);
        setVisibility(8);
        setMinimumHeight((int) (((double) (getResources().getDisplayMetrics().density * 60.0f)) + 0.5d));
        View.inflate(getContext(), e.x_recycler_view_load_more, this);
        this.f6085a = (ProgressBar) findViewById(d.progress_bar);
        this.f6086b = (TextView) findViewById(d.tv_load_more_message);
        setOnClickListener(this);
    }
    public final void onClick(View view) {
    }
}
