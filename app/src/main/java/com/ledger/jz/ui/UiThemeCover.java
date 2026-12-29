package com.ledger.jz.ui;

import android.content.Context;
import android.graphics.*;
import android.view.View;

/** Explicitly illustrative cover from authored tokens; tap opens the real native preview. */
final class UiThemeCover extends View {
    private final ThemePackage theme;
    private final boolean statistics;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    UiThemeCover(Context context,ThemePackage theme,boolean statistics){
        super(context);this.theme=theme;this.statistics=statistics;
        setContentDescription(theme.name+(statistics?"统计":"首页")+"布局示意，点击查看原生预览");
        setFocusable(true);
    }
    private void color(String key){paint.setColor(theme.color(false,key));}
    private void box(Canvas c,float l,float t,float r,float b,float radius){c.drawRoundRect(l,t,r,b,radius,radius,paint);}
    @Override protected void onDraw(Canvas canvas){
        super.onDraw(canvas);int save=canvas.save();canvas.scale(getWidth()/160f,getHeight()/180f);
        color("background");canvas.drawRect(0,0,160,180,paint);color("text");paint.setTextSize(10);paint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText(statistics?"统计":"首页",12,20,paint);paint.setTypeface(Typeface.DEFAULT);color("muted");paint.setTextSize(7);canvas.drawText("布局示意 · 点击预览",12,34,paint);
        if(statistics){
            color("soft");box(canvas,10,45,150,66,4);color("muted");canvas.drawText("分组",17,58,paint);canvas.drawText("金额",118,58,paint);
            for(int i=0;i<3;i++){color("line");canvas.drawLine(10,88+i*23,150,88+i*23,paint);color("muted");canvas.drawText("—",17,81+i*23,paint);color("accent");box(canvas,61,74+i*23,137-i*20,80+i*23,2);}
            color("soft");box(canvas,10,148,150,169,4);
        }else{
            color("soft");box(canvas,10,45,150,85,6);color("muted");canvas.drawText("本月收支",18,59,paint);color("text");paint.setTextSize(13);canvas.drawText("—",18,75,paint);paint.setTextSize(7);
            for(int i=0;i<3;i++){color("surface");box(canvas,10,94+i*22,150,112+i*22,4);color("accent");canvas.drawCircle(20,103+i*22,4,paint);color("muted");canvas.drawText("—",34,106+i*22,paint);canvas.drawText("—",129,106+i*22,paint);}
            color("accent");box(canvas,102,162,150,176,4);
        }
        canvas.restoreToCount(save);
    }
}
