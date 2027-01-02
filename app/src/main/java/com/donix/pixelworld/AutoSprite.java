package com.donix.pixelworld;
import android.graphics.*;import java.util.*;
final class AutoSprite {
 static ArrayList<Bitmap> generate(Bitmap original,int action){ArrayList<Bitmap> result=new ArrayList<>();int l=original.getWidth(),r=-1,t=original.getHeight(),b=-1;for(int y=0;y<original.getHeight();y++)for(int x=0;x<original.getWidth();x++)if(Color.alpha(original.getPixel(x,y))>24){l=Math.min(l,x);r=Math.max(r,x);t=Math.min(t,y);b=Math.max(b,y);}Bitmap src=r>=l?Bitmap.createBitmap(original,l,t,r-l+1,b-t+1):original;if(action==2||action==5)return limbFrames(src,action);float base=Math.min(78f/src.getWidth(),78f/src.getHeight());Paint p=new Paint();p.setFilterBitmap(false);for(int i=0;i<8;i++){Bitmap frame=Bitmap.createBitmap(128,128,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(frame);float wave=(float)Math.sin(i*Math.PI/4),arc=(float)Math.sin(i*Math.PI/7),dx=0,dy=0,rot=0,sx=1,sy=1;switch(action){case 0:sy=1+wave*.025f;break;case 1:dy=-Math.abs(wave)*3;rot=wave*5;break;case 2:dx=arc*13;rot=arc*12;sx=1+arc*.12f;break;case 3:dy=-arc*22;sy=1-.08f*(1-arc);break;case 4:dx=-arc*8;rot=-arc*15;break;case 5:dx=arc*9;rot=-arc*18;break;case 6:dy=-Math.abs(wave)*6;rot=10+wave*5;break;case 7:rot=arc*18;dx=arc*8;break;case 8:dx=arc*6;sy=1+arc*.05f;break;case 9:sy=1-arc*.12f;rot=-arc*6;break;case 10:rot=i*90f/7;dy=0;break;case 11:dy=-arc*12;rot=wave*5;break;}float pivotY=action==10?82:103; c.save();c.translate(64+dx,pivotY+dy);c.rotate(rot);c.scale(sx*base,sy*base);p.setAlpha(action==4&&i%2==1?150:255);float bottom=action==10?src.getHeight()*.25f:0;c.drawBitmap(src,-src.getWidth()/2f,bottom-src.getHeight(),p);c.restore();p.setAlpha(255);if(action==8||action==7||action==9){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2);p.setColor(action==9?0xaa83eaff:0xcc4dbdff);float rad=8+arc*15;float ex=action==9?64:91,ey=68;c.drawCircle(ex,ey,rad,p);p.setColor(0xccd8faff);c.drawArc(ex-rad-4,ey-rad-4,ex+rad+4,ey+rad+4,i*45,100,false,p);p.setStyle(Paint.Style.FILL);}result.add(frame);}return result;}
 static ArrayList<Bitmap> limbFrames(Bitmap src,int action){
  ArrayList<Bitmap> out=new ArrayList<>();
  int w=src.getWidth(),h=src.getHeight();
  boolean kick=action==5;
  int x0=Math.min(w-1,Math.max(0,Math.round(w*(kick?.50f:.60f))));
  int y0=Math.min(h-1,Math.max(0,Math.round(h*(kick?.66f:.34f))));
  int y1=Math.max(y0+1,Math.min(h,Math.round(h*(kick?1f:.67f))));
  Bitmap limb=Bitmap.createBitmap(src,x0,y0,w-x0,y1-y0);
  Bitmap body=src.copy(Bitmap.Config.ARGB_8888,true);
  for(int y=y0;y<y1;y++)for(int x=x0;x<w;x++)body.setPixel(x,y,0);
  Paint p=new Paint();p.setFilterBitmap(false);
  float scale=Math.min(72f/w,78f/h);
  for(int i=0;i<8;i++){
   Bitmap frame=Bitmap.createBitmap(128,128,Bitmap.Config.ARGB_8888);
   Canvas c=new Canvas(frame);
   float a=(float)Math.sin(i*Math.PI/7);
   c.translate(64-w*scale/2,103-h*scale);c.scale(scale,scale);
   c.drawBitmap(body,0,0,p);
   c.save();c.translate(x0,y0);
   c.rotate(-a*(kick?78:65));
   c.drawBitmap(limb,0,0,p);c.restore();
   out.add(frame);
  }
  return out;
 }
}
