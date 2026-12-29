package com.ledger.jz.ui;
import android.content.Context;
import androidx.core.widget.NestedScrollView;
/** Content hugs its intrinsic height; only long/expanded forms scroll. */
final class UiCardScroll extends NestedScrollView {
 private int limit;
 private int available=-1;
 UiCardScroll(Context c){super(c);setFillViewport(false);setVerticalScrollBarEnabled(false);}
 void setLimit(int pixels){limit=pixels;requestLayout();}
 void setAvailableHeight(int pixels){available=pixels;}
 @Override protected void onMeasure(int widthSpec,int heightSpec){if(limit>0){int proposed=MeasureSpec.getSize(heightSpec);int max=MeasureSpec.getMode(heightSpec)==MeasureSpec.UNSPECIFIED?limit:Math.min(limit,proposed);if(available>=0)max=Math.min(max,available);heightSpec=MeasureSpec.makeMeasureSpec(max,MeasureSpec.AT_MOST);}super.onMeasure(widthSpec,heightSpec);}
}
