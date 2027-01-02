package com.donix.pixelworld;
import android.graphics.*;import java.util.*;
class GamePad{
 static float height(boolean portrait){return portrait?480:350;}
 static float cy(boolean portrait){return portrait?375:308;}
 static float radius(boolean portrait){return portrait?29:18;}
 static float[][] centers(boolean portrait){float y=cy(portrait),d=portrait?45:22;return new float[][]{{65,y},{155,y},{365,y+d},{365+d,y},{365,y-d},{365-d,y}};}
 static int hit(float x,float y,boolean portrait){float[][] a=centers(portrait);float best=radius(portrait)+10;int k=0;for(int i=0;i<a.length;i++){float d=(float)Math.hypot(x-a[i][0],y-a[i][1]);if(d<best){best=d;k=i+1;}}return k;}
 static void draw(Canvas c,Paint p,boolean portrait,boolean arena,HashMap<Integer,Integer> keys){float y=cy(portrait),r=radius(portrait);p.setStyle(Paint.Style.FILL);p.setColor(0xff172234);c.drawRect(0,270,480,height(portrait),p);p.setColor(0xff26374b);c.drawRoundRect(new RectF(30,y-r-8,190,y+r+8),20,20,p);String[] names={"◀","▶",arena?"PUNCH":"JUMP",arena?"KICK":"HIT","SKILL","GUARD"};int[] colors={0xff435a75,0xff435a75,0xff388963,0xffb84e55,0xff8754b5,0xff397ba7};float[][] a=centers(portrait);for(int i=0;i<6;i++){p.setColor(keys.containsValue(i+1)?0xffb5d9ed:colors[i]);c.drawCircle(a[i][0],a[i][1],r,p);p.setColor(-1);p.setTextAlign(Paint.Align.CENTER);p.setTextSize(i<2?20:portrait?12:9);c.drawText(names[i],a[i][0],a[i][1]+4,p);}p.setTextAlign(Paint.Align.LEFT);}
}
