package com.donix.pixelworld;
import android.graphics.*;
class SafeMotion {
 static void draw(MainActivity a,Canvas c,Paint p,Bitmap b,RectF area,int action,long tick){
 float w=area.width(),h=area.height(),cx=area.centerX(),bottom=area.bottom;
 float phase=(float)Math.sin((tick%12)*Math.PI/12);
 RectF body=new RectF(cx-w*.30f,area.top+h*.12f,cx+w*.30f,bottom-h*.08f);
 if(action==1||action==6){body.offset(0,-h*.025f*phase);}
 if(action==4){body.offset(-w*.04f*phase,0);}
 a.drawWhole(c,p,b,body);
 float x=cx+w*.22f,y=area.top+h*.47f,r=w*.10f;
 p.setStyle(Paint.Style.FILL);
 if(action==2||action==5){if(action==5)y+=h*.22f;x+=w*.12f*phase;p.setColor(0xffffc98e);c.drawRect(x-r,y-r*.45f,x+r,y+r*.45f,p);p.setColor(0xfff7a54c);c.drawRect(x+r*.45f,y-r*.65f,x+r*1.1f,y+r*.65f,p);p.setColor(0xffffefb5);c.drawRect(x-r,y-r,x+r,y-r*.8f,p);}
 if(action==7||action==8||action==9){p.setColor(action==9?0xff77ccff:0xffffdd77);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(2,w*.025f));if(action==9)c.drawOval(new RectF(cx-w*.35f,area.top+h*.08f,cx+w*.35f,bottom-h*.03f),p);else c.drawArc(new RectF(cx-w*.12f,area.top+h*.22f,cx+w*.48f,bottom-h*.15f),-80,150,false,p);p.setStyle(Paint.Style.FILL);}
 }
}
