package com.ledger.jz.ui;

import android.content.Context;
import android.graphics.*;
import android.view.*;
import java.util.*;
import com.ledger.jz.chart.ChartStyleConfig;

/** Small native plots; tables remain real text views for accessibility and drill-down. */
final class StatisticsPlot extends View {
    static final int[] COLORS={0xff2e343d,0xff899b90,0xffb2bdad,0xffc5a68c,0xff9ba6ba,0xffc1bbc9,0xff9aacae};
    final UiThemes.Palette p; final Paint paint=new Paint(3);final boolean ring,rail;
    final double[] values,second;final String[] labels; int style;interface PointSelection {void select(int index);}PointSelection select;
    StatisticsPlot(Context c,double[] v,double[] s,String[] labels,boolean ring,String layout,int style){super(c);p=UiThemes.palette(c);values=v;second=s;this.labels=labels;this.ring=ring;rail="rail".equals(layout);this.style=style;setLayerType(View.LAYER_TYPE_SOFTWARE,null);setContentDescription(ring?"分类占比图，右侧表格可查看明细":"趋势图，点击日期查看明细");}
    float dp(float n){return n*getResources().getDisplayMetrics().density;}
    void color(int c){paint.setColor(c);paint.setShader(null);paint.setStyle(Paint.Style.FILL);paint.setPathEffect(null);}
    void text(Canvas c,String s,float x,float y,int color,float size,Paint.Align align){color(color);paint.setTextSize(dp(size));paint.setTextAlign(align);c.drawText(s,x,y,paint);}
    @Override protected void onDraw(Canvas c){super.onDraw(c);if(ring){drawRing(c);return;}drawTrend(c);}
    void drawRing(Canvas c){float w=getWidth(),h=getHeight(),cx=w/2,cy=h/2,r=Math.min(w,h)*.39f,stroke=dp(11);double total=0;for(double v:values)total+=Math.max(0,v);
        RectF box=new RectF(cx-r,cy-r,cx+r,cy+r);color(p.edge);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(stroke);
        Path square=new Path();if(rail){square.addRoundRect(box,dp(4),dp(4),Path.Direction.CW);if(style==0)c.drawPath(square,paint);}else if(style==0)c.drawOval(box,paint);
        float angle=-90;PathMeasure measure=new PathMeasure(square,true);float pos=0;
        for(int i=0;i<values.length&&total>0;i++){float sweep=(float)(Math.max(0,values[i])/total*360);color(i==0?p.accent:COLORS[i%COLORS.length]);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(stroke);
            if(style==ChartStyleConfig.BREAKDOWN_BAR){float row=dp(10),y=dp(8)+i*dp(16);paint.setStyle(Paint.Style.FILL);c.drawRoundRect(dp(5),y,dp(5)+(w-dp(10))*(float)(Math.max(0,values[i])/total),y+row,dp(3),dp(3),paint);}
            else if(style==ChartStyleConfig.BREAKDOWN_BUBBLE){paint.setStyle(Paint.Style.FILL);float rr=(float)Math.sqrt(Math.max(0,values[i])/total)*r*.75f;double a=i*2.39996;c.drawCircle(cx+(float)Math.cos(a)*r*.5f,cy+(float)Math.sin(a)*r*.5f,Math.max(dp(3),rr),paint);}
            else if(rail){Path part=new Path();float len=(float)(Math.max(0,values[i])/total)*measure.getLength();measure.getSegment(pos,pos+Math.max(0,len-dp(2)),part,true);c.drawPath(part,paint);pos+=len;}
            else c.drawArc(box,angle+1,Math.max(0,sweep-2),false,paint);angle+=sweep;
        }
        if(style==0){text(c,"收支构成",cx,cy-dp(5),p.muted,9,Paint.Align.CENTER);text(c,values.length+"项",cx,cy+dp(15),p.ink,14,Paint.Align.CENTER);}
    }
    void drawTrend(Canvas c){float w=getWidth(),h=getHeight(),left=dp(8),right=w-dp(8),top=dp(19),bottom=h-dp(21);double max=0;int peak=0;
        for(int i=0;i<values.length;i++)if(values[i]>max){max=values[i];peak=i;}if(second!=null)for(double v:second)max=Math.max(max,v);max=Math.max(1,max);
        for(int i=0;i<3;i++){color(p.edge);paint.setStrokeWidth(dp(.5f));c.drawLine(left,top+(bottom-top)*i/2,right,top+(bottom-top)*i/2,paint);}
        boolean bars=style==1||style==2;Path line=new Path();float lastX=0,lastY=0;int n=values.length;
        for(int i=0;i<n;i++){float x=left+(right-left)*(i+.5f)/Math.max(1,n),y=bottom-(float)(Math.max(0,values[i])/max)*(bottom-top);if(bars){color(p.accent);float bw=Math.min(dp(14),(right-left)/Math.max(1,n)*.52f);c.drawRoundRect(x-bw/2,y,x+bw/2,bottom,dp(2),dp(2),paint);}if(i==0)line.moveTo(x,y);else if(style==0){float mid=(lastX+x)/2;line.cubicTo(mid,lastY,mid,y,x,y);}else line.lineTo(x,y);lastX=x;lastY=y;}
        if(!bars||style==2){Path fill=new Path(line);fill.lineTo(lastX,bottom);fill.lineTo(left+(right-left)*.5f/Math.max(1,n),bottom);fill.close();if(style!=2){color(p.soft);c.drawPath(fill,paint);}color(p.accent);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(dp(1.6f));c.drawPath(line,paint);}
        if(second!=null){Path path=new Path();for(int i=0;i<second.length;i++){float x=left+(right-left)*(i+.5f)/Math.max(1,second.length),y=bottom-(float)(Math.max(0,second[i])/max)*(bottom-top);if(i==0)path.moveTo(x,y);else path.lineTo(x,y);}color(0xff899b90);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(dp(1.5f));c.drawPath(path,paint);}
        if(n>0){int step=Math.max(1,(n-1)/4);for(int i=0;i<n;i++)if(i==0||i==n-1||i%step==0&&i<n-2){float x=left+(right-left)*(i+.5f)/n;text(c,labels[i],x,h-dp(5),p.muted,9,Paint.Align.CENTER);}if(max>1){String value=String.format(Locale.CHINA,"最高 %.2f",values[peak]);float x=left+(right-left)*(peak+.5f)/n;x=Math.max(dp(45),Math.min(w-dp(45),x));text(c,value,x,dp(11),p.muted,9,Paint.Align.CENTER);}}
    }
    @Override public boolean onTouchEvent(android.view.MotionEvent e){if(select==null||values.length==0)return super.onTouchEvent(e);if(e.getAction()==MotionEvent.ACTION_UP){int index=Math.max(0,Math.min(values.length-1,(int)((e.getX()-dp(8))/(getWidth()-dp(16))*values.length)));select.select(index);performClick();return true;}return true;}
    @Override public boolean performClick(){super.performClick();return true;}
}
