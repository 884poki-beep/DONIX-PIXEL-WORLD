package com.donix.pixelworld;
import android.graphics.*;import android.media.*;
class CombatFx {
 ToneGenerator tone; int flash;float x,y;
 CombatFx(){try{tone=new ToneGenerator(AudioManager.STREAM_MUSIC,65);}catch(Exception e){}}
 void sound(int type){if(tone==null)return;try{int[] tones={ToneGenerator.TONE_PROP_BEEP,ToneGenerator.TONE_DTMF_2,ToneGenerator.TONE_DTMF_9,ToneGenerator.TONE_PROP_NACK,ToneGenerator.TONE_PROP_ACK,ToneGenerator.TONE_DTMF_0};tone.startTone(tones[type],type==4?180:90);}catch(Exception e){}}
 void hit(float x,float y){this.x=x;this.y=y;flash=7;sound(2);}
 void draw(Canvas c,Paint p,float cam){if(flash<=0)return;float r=4+(7-flash)*2; p.setColor(0xffffdf75);p.setStrokeWidth(2);for(int i=0;i<8;i++){double a=i*Math.PI/4;c.drawLine(x-cam+(float)Math.cos(a)*r,y+(float)Math.sin(a)*r,x-cam+(float)Math.cos(a)*(r+7),y+(float)Math.sin(a)*(r+7),p);}flash--;}
 static RectF body(float x,float y,float w,float h){return new RectF(x-w/2,y-h,x+w/2,y);}
 static RectF attack(float x,float y,int dir,float reach,float top,float bottom){return new RectF(dir>0?x:x-reach,y-top,dir>0?x+reach:x,y-bottom);}
 void release(){if(tone!=null){tone.release();tone=null;}}
}
