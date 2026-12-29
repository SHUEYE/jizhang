package com.ledger.jz.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/** Reserve the header and actions before measuring the scrollable form, including with the IME open. */
public final class UiCardLayout extends LinearLayout {
 public UiCardLayout(Context c){super(c);}
 public UiCardLayout(Context c,AttributeSet attrs){super(c,attrs);}
 public UiCardLayout(Context c,AttributeSet attrs,int style){super(c,attrs,style);}
 @Override protected void onMeasure(int widthSpec,int heightSpec){
  UiCardScroll form=null;
  for(int i=0;i<getChildCount();i++)if(getChildAt(i) instanceof UiCardScroll)form=(UiCardScroll)getChildAt(i);
  if(form!=null){
   int max=MeasureSpec.getMode(heightSpec)==MeasureSpec.UNSPECIFIED?getResources().getDisplayMetrics().heightPixels:MeasureSpec.getSize(heightSpec);
   int reserved=getPaddingTop()+getPaddingBottom();
   for(int i=0;i<getChildCount();i++){
    View child=getChildAt(i);if(child==form||child.getVisibility()==GONE)continue;
    measureChildWithMargins(child,widthSpec,0,MeasureSpec.makeMeasureSpec(max,MeasureSpec.AT_MOST),0);
    LayoutParams lp=(LayoutParams)child.getLayoutParams();reserved+=child.getMeasuredHeight()+lp.topMargin+lp.bottomMargin;
   }
   LayoutParams lp=(LayoutParams)form.getLayoutParams();form.setAvailableHeight(Math.max(0,max-reserved-lp.topMargin-lp.bottomMargin));
  }
  super.onMeasure(widthSpec,heightSpec);
 }
}
