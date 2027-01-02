package com.donix.pixelworld;
import android.graphics.*;
class SafeMotion {
 static final java.util.WeakHashMap<Bitmap,Rect> bounds=new java.util.WeakHashMap<>();
 static Rect bounds(Bitmap b){Rect q=bounds.get(b);if(q!=null)return q;int l=b.getWidth(),t=b.getHeight(),r=0,d=0;for(int y=0;y<b.getHeight();y++)for(int x=0;x<b.getWidth();x++)if(Color.alpha(b.getPixel(x,y))>24){l=Math.min(l,x);t=Math.min(t,y);r=Math.max(r,x+1);d=Math.max(d,y+1);}q=r>l&&d>t?new Rect(l,t,r,d):new Rect(0,0,b.getWidth(),b.getHeight());bounds.put(b,q);return q;}
 static void sprite(Canvas c,Paint p,Bitmap frame,Bitmap base,RectF area){Rect q=bounds(frame),ref=bounds(base);float w=area.width(),h=area.height();float target=Math.min(w*.60f/ref.width(),h*.80f/ref.height())*ref.height();float scale=Math.min(target/q.height(),w*.94f/q.width());float fw=q.width()*scale,fh=q.height()*scale,bottom=area.bottom-h*.08f;p.setFilterBitmap(false);c.drawBitmap(frame,q,new RectF(area.centerX()-fw/2,bottom-fh,area.centerX()+fw/2,bottom),p);}
 static void sequence(Canvas c,Paint p,Bitmap frame,Bitmap base,RectF area,java.util.List<Bitmap> frames){Rect q=bounds(frame),ref=bounds(base);float w=area.width(),h=area.height();float target=Math.min(w*.60f/ref.width(),h*.80f/ref.height())*ref.height();int maxH=1,maxW=1;for(Bitmap b:frames){Rect z=bounds(b);maxH=Math.max(maxH,z.height());maxW=Math.max(maxW,z.width());}float scale=Math.min(target/maxH,w*.94f/maxW);float fw=q.width()*scale,fh=q.height()*scale,bottom=area.bottom-h*.08f;p.setFilterBitmap(false);c.drawBitmap(frame,q,new RectF(area.centerX()-fw/2,bottom-fh,area.centerX()+fw/2,bottom),p);}
 static void draw(MainActivity a,Canvas c,Paint p,Bitmap b,RectF area,int action,long tick){
 float w=area.width(),h=area.height(),cx=area.centerX(),bottom=area.bottom;
 float phase=(float)Math.sin((tick%12)*Math.PI/12);
 RectF body=new RectF(cx-w*.30f,area.top+h*.12f,cx+w*.30f,bottom-h*.08f);
 if(action==1||action==6){body.offset(0,-h*.025f*phase);}
 if(action==4){body.offset(-w*.04f*phase,0);}
 sprite(c,p,b,b,area);
 float x=cx+w*.22f,y=area.top+h*.47f,r=w*.10f;
 p.setStyle(Paint.Style.FILL);
 if(action==2||action==5){if(action==5)y+=h*.22f;x+=w*.12f*phase;p.setColor(0xffffc98e);c.drawRect(x-r,y-r*.45f,x+r,y+r*.45f,p);p.setColor(0xfff7a54c);c.drawRect(x+r*.45f,y-r*.65f,x+r*1.1f,y+r*.65f,p);p.setColor(0xffffefb5);c.drawRect(x-r,y-r,x+r,y-r*.8f,p);}
 if(action==7||action==8||action==9){p.setColor(action==9?0xff77ccff:0xffffdd77);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(2,w*.025f));if(action==9)c.drawOval(new RectF(cx-w*.35f,area.top+h*.08f,cx+w*.35f,bottom-h*.03f),p);else c.drawArc(new RectF(cx-w*.12f,area.top+h*.22f,cx+w*.48f,bottom-h*.15f),-80,150,false,p);p.setStyle(Paint.Style.FILL);}
 }
}
