package my.aril.client;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
public class HudEditorScreen extends Screen {
 private int dragging=-1,offsetX,offsetY;
 public HudEditorScreen(){super(Text.literal("A_RIL HUD Editor"));}
 @Override public void render(DrawContext c,int mx,int my,float delta){
  renderBackground(c,mx,my,delta);c.fill(0,0,width,height,0x8808101D);
  ArilClient.panel(c,width/2-125,8,250,37);
  ArilClient.label(c,"HUD EDITOR  |  DRAG TO MOVE",width/2-111,21,0xFFFFFFFF);
  if(ArilClient.showFps){ArilClient.panel(c,ArilClient.fpsX,ArilClient.fpsY,115,25);ArilClient.label(c,"A_RIL  |  FPS",ArilClient.fpsX+8,ArilClient.fpsY+9,0xFFFFFFFF);}
  if(ArilClient.showKeys)ArilClient.drawKeys(c,ArilClient.keysX,ArilClient.keysY);
  if(ArilClient.showCoords){ArilClient.panel(c,ArilClient.coordsX,ArilClient.coordsY,155,27);ArilClient.label(c,"XYZ  |  POSITION",ArilClient.coordsX+8,ArilClient.coordsY+9,0xFFFFFFFF);}
  ArilClient.label(c,"ESC = SAVE POSITION  •  RIGHT SHIFT = MENU",12,height-18,0xFFFFFFFF);
  super.render(c,mx,my,delta);
 }
 @Override public boolean mouseClicked(double mx,double my,int button){
  int[] xs={ArilClient.fpsX,ArilClient.keysX,ArilClient.coordsX};int[] ys={ArilClient.fpsY,ArilClient.keysY,ArilClient.coordsY};int[] ws={115,99,155};int[] hs={25,123,27};boolean[] on={ArilClient.showFps,ArilClient.showKeys,ArilClient.showCoords};
  for(int i=2;i>=0;i--)if(on[i]&&mx>=xs[i]&&mx<xs[i]+ws[i]&&my>=ys[i]&&my<ys[i]+hs[i]){dragging=i;offsetX=(int)mx-xs[i];offsetY=(int)my-ys[i];return true;}
  return super.mouseClicked(mx,my,button);
 }
 @Override public boolean mouseDragged(double mx,double my,int button,double dx,double dy){
  if(dragging>=0){int w=dragging==0?115:dragging==1?99:155,h=dragging==1?123:27;
   int x=Math.max(0,Math.min(width-w,(int)mx-offsetX)),y=Math.max(0,Math.min(height-h,(int)my-offsetY));
   if(dragging==0){ArilClient.fpsX=x;ArilClient.fpsY=y;}else if(dragging==1){ArilClient.keysX=x;ArilClient.keysY=y;}else{ArilClient.coordsX=x;ArilClient.coordsY=y;}return true;
  }return super.mouseDragged(mx,my,button,dx,dy);
 }
 @Override public boolean mouseReleased(double mx,double my,int button){dragging=-1;return super.mouseReleased(mx,my,button);}
 @Override public void close(){ArilClient.toast("HUD layout updated");super.close();}
}
