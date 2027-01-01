package my.aril.client;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
public class DashboardScreen extends Screen {
 private float animation=0,velocity=0;
 public DashboardScreen(){super(Text.literal("A_RIL Client"));}
 @Override public void render(DrawContext c,int mx,int my,float delta){
  renderBackground(c,mx,my,delta);
  float force=(1-animation)*0.14f;velocity=(velocity+force)*0.76f;animation=Math.min(1.12f,animation+velocity);
  int w=Math.min(470,width-30),h=Math.min(290,height-30),x=(width-w)/2,y=(height-h)/2+(int)((1-animation)*36);
  c.fill(0,0,width,height,0x88080917);ArilClient.panel(c,x,y,w,h);
  ArilClient.label(c,"A_RIL  /  CLIENT",x+18,y+17,0xFFFFFFFF);
  ArilClient.label(c,"CONTROL CENTER  •  1.0",x+18,y+32,0xFFA5B4FC);
  int cw=(w-54)/2, ch=73;
  card(c,x+18,y+57,cw,ch,"KEYSTROKES",ArilClient.showKeys,"WASD + MOUSE",0);
  card(c,x+36+cw,y+57,cw,ch,"FPS COUNTER",ArilClient.showFps,"LIVE PERFORMANCE",1);
  card(c,x+18,y+142,cw,ch,"COORDINATES",ArilClient.showCoords,"XYZ POSITION",2);
  card(c,x+36+cw,y+142,cw,ch,"HUD EDITOR",true,"DRAG & DROP",3);
  ArilClient.label(c,"RIGHT SHIFT  •  DASHBOARD",x+18,y+h-29,0xFFB4B7C9);
  ArilClient.label(c,"RIGHT CTRL  •  EDIT HUD",x+18,y+h-16,0xFFB4B7C9);
  super.render(c,mx,my,delta);
 }
 private void card(DrawContext c,int x,int y,int w,int h,String title,boolean enabled,String sub,int id){
  c.fill(x+3,y+4,x+w+3,y+h+4,0x66000000);c.fill(x,y,x+w,y+h,0xDD29314C);
  c.fill(x,y,x+3,y+h,enabled?ArilClient.accent:0xFF667085);
  ArilClient.label(c,title,x+13,y+13,0xFFFFFFFF);ArilClient.label(c,sub,x+13,y+31,0xFFA9B4D2);
  ArilClient.label(c,id==3?"OPEN  >":enabled?"ON  ●":"OFF  ○",x+13,y+53,enabled?0xFFC4B5FD:0xFF94A3B8);
 }
 @Override public boolean mouseClicked(Click click,boolean doubled){
  double mx=click.x(),my=click.y();
  int w=Math.min(470,width-30),h=Math.min(290,height-30),x=(width-w)/2,y=(height-h)/2+(int)((1-animation)*36),cw=(w-54)/2;
  int col=(int)mx>=x+36+cw?1:0,row=(int)my>=y+142?1:0;
  int cx=x+18+col*(cw+18),cy=y+57+row*85;
  if(mx>=cx&&mx<cx+cw&&my>=cy&&my<cy+73){int id=row*2+col;
   if(id==0)ArilClient.showKeys=!ArilClient.showKeys;
   if(id==1)ArilClient.showFps=!ArilClient.showFps;
   if(id==2)ArilClient.showCoords=!ArilClient.showCoords;
   if(id==3){client.setScreen(new HudEditorScreen());return true;}
   ArilClient.toast("Setting updated");return true;
  }return super.mouseClicked(click,doubled);
 }
}
