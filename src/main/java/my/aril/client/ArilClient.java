package my.aril.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ArilClient implements ClientModInitializer {
 public static boolean showKeys=true, showFps=true, showCoords=true;
 public static int keysX=14, keysY=44, fpsX=14, fpsY=14, coordsX=14, coordsY=148;
 public static int accent=0xFF8B5CF6;
 private static KeyBinding menu, editor;
 private static String toast="Welcome to A_RIL Client";
 private static long toastAt=System.currentTimeMillis();
 public static void toast(String s){toast=s;toastAt=System.currentTimeMillis();}
 @Override public void onInitializeClient(){
  KeyBinding.Category category=KeyBinding.Category.create(Identifier.of("arilclient","general"));
  menu=KeyBindingHelper.registerKeyBinding(new KeyBinding("A_RIL Dashboard",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,category));
  editor=KeyBindingHelper.registerKeyBinding(new KeyBinding("A_RIL HUD Editor",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_CONTROL,category));
  ClientTickEvents.END_CLIENT_TICK.register(mc->{while(menu.wasPressed()) mc.setScreen(new DashboardScreen());while(editor.wasPressed()) mc.setScreen(new HudEditorScreen());});
  HudElementRegistry.addLast(Identifier.of("arilclient", "hud"), (ctx,tick)->renderHud(ctx));
 }
 public static void panel(DrawContext c,int x,int y,int w,int h){
  c.fill(x+4,y+5,x+w+4,y+h+5,0x55000000);
  c.fill(x,y,x+w,y+h,0xD91A2034);
  c.fill(x,y,x+w,y+2,accent);
  c.fill(x+1,y+2,x+w-1,y+3,0x55FFFFFF);
  c.fill(x,y+3,x+1,y+h,0x55FFFFFF);
  c.fill(x+w-1,y+3,x+w,y+h,0x33000000);
 }
 public static void label(DrawContext c,String s,int x,int y,int color){c.drawTextWithShadow(MinecraftClient.getInstance().textRenderer,Text.literal(s),x,y,color);}
 public static void renderHud(DrawContext c){
  MinecraftClient mc=MinecraftClient.getInstance();
  if(mc.player==null || mc.options.hudHidden || mc.currentScreen instanceof DashboardScreen || mc.currentScreen instanceof HudEditorScreen)return;
  if(showFps){panel(c,fpsX,fpsY,115,25);label(c,"✦ A_RIL  |  "+mc.getCurrentFps()+" FPS",fpsX+9,fpsY+9,0xFFFFFFFF);}
  if(showKeys){drawKeys(c,keysX,keysY);}
  if(showCoords){panel(c,coordsX,coordsY,155,27);label(c,String.format("XYZ  %d / %d / %d",mc.player.getBlockX(),mc.player.getBlockY(),mc.player.getBlockZ()),coordsX+8,coordsY+9,0xFFEDE9FE);}
  long age=System.currentTimeMillis()-toastAt;
  if(age<3300){int width=mc.getWindow().getScaledWidth();int tw=Math.max(160,mc.textRenderer.getWidth(toast)+24);int x=width-tw-15;int y=15;panel(c,x,y,tw,32);label(c,toast,x+12,y+12,0xFFFFFFFF);}
 }
 public static void drawKeys(DrawContext c,int x,int y){
  MinecraftClient mc=MinecraftClient.getInstance();
  key(c,"W",x+33,y,mc.options.forwardKey.isPressed());
  key(c,"A",x,y+34,mc.options.leftKey.isPressed());key(c,"S",x+33,y+34,mc.options.backKey.isPressed());key(c,"D",x+66,y+34,mc.options.rightKey.isPressed());
  keyWide(c,"SPACE",x,y+68,99,mc.options.jumpKey.isPressed());
  keyWide(c,"LMB",x,y+94,48,mc.options.attackKey.isPressed());keyWide(c,"RMB",x+51,y+94,48,mc.options.useKey.isPressed());
 }
 private static void key(DrawContext c,String t,int x,int y,boolean down){keyWide(c,t,x,y,31,down);}
 private static void keyWide(DrawContext c,String t,int x,int y,int w,boolean down){
  c.fill(x+2,y+3,x+w+2,y+32,0x55000000);c.fill(x,y,x+w,y+29,down?accent:0xD9222B43);
  c.fill(x,y,x+w,y+1,down?0xFFFFFFFF:0x777C90B2);
  label(c,t,x+(w-MinecraftClient.getInstance().textRenderer.getWidth(t))/2,y+10,0xFFFFFFFF);
 }
}
