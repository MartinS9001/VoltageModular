package ws.glitcher;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

//[/user-imports]


public class Glitcher extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public Glitcher( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Glitcher", ModuleType.ModuleType_Effect, 7.6 );


   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( true );
   rectangle0.SetPosition( 115, 71 );
   rectangle0.SetSize( 231, 231 );
   rectangle0.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   rectangle0.SetBorderColor( new Color( 3, 53, 85, 255 ) );
   rectangle0.SetBorderSize( 3 );
   rectangle0.SetCornerSize( 0 );

   outputSignalL = new VoltageAudioJack( "outputSignalL", "Left Output Signal", this, JackType.JackType_AudioOutput );
   AddComponent( outputSignalL );
   outputSignalL.SetWantsMouseNotifications( false );
   outputSignalL.SetPosition( 501, 156 );
   outputSignalL.SetSize( 25, 25 );
   outputSignalL.SetSkin( "Jack Round 25px" );

   outputSignalR = new VoltageAudioJack( "outputSignalR", "Right Output Signal", this, JackType.JackType_AudioOutput );
   AddComponent( outputSignalR );
   outputSignalR.SetWantsMouseNotifications( false );
   outputSignalR.SetPosition( 501, 184 );
   outputSignalR.SetSize( 25, 25 );
   outputSignalR.SetSkin( "Jack Round 25px" );

   inputSignalR = new VoltageAudioJack( "inputSignalR", "Right Input Signal", this, JackType.JackType_AudioInput );
   AddComponent( inputSignalR );
   inputSignalR.SetWantsMouseNotifications( false );
   inputSignalR.SetPosition( 23, 184 );
   inputSignalR.SetSize( 25, 25 );
   inputSignalR.SetSkin( "Jack Round 25px" );

   inputSignalL = new VoltageAudioJack( "inputSignalL", "Left Input Signal", this, JackType.JackType_AudioInput );
   AddComponent( inputSignalL );
   inputSignalL.SetWantsMouseNotifications( false );
   inputSignalL.SetPosition( 23, 156 );
   inputSignalL.SetSize( 25, 25 );
   inputSignalL.SetSkin( "Jack Round 25px" );

   xyPointer = new VoltageEllipse( "ellipse2", "ellipse2", this );
   AddComponent( xyPointer );
   xyPointer.SetWantsMouseNotifications( true );
   xyPointer.SetPosition( 225, 167 );
   xyPointer.SetSize( 15, 15 );
   xyPointer.SetEllipseColor( new Color( 3, 53, 85, 255 ) );
   xyPointer.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   xyPointer.SetBorderSize( 0 );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "WIERD SH*T" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 40, 20 );
   textLabel1.SetSize( 98, 30 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 167, 164, 164, 255 ) );
   textLabel1.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel1.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel1.SetBorderSize( 1 );
   textLabel1.SetMultiLineEdit( false );
   textLabel1.SetIsNumberEditor( false );
   textLabel1.SetNumberEditorRange( 0, 100 );
   textLabel1.SetNumberEditorInterval( 1 );
   textLabel1.SetNumberEditorUsesMouseWheel( false );
   textLabel1.SetHasCustomTextHoverColor( false );
   textLabel1.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel1.SetFont( "Arial", 16, false, false );

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "JoltPad" );
   AddComponent( textLabel2 );
   textLabel2.SetWantsMouseNotifications( false );
   textLabel2.SetPosition( 157, 20 );
   textLabel2.SetSize( 141, 30 );
   textLabel2.SetEditable( false, false );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel2.SetColor( new Color( 167, 164, 164, 255 ) );
   textLabel2.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel2.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel2.SetBorderSize( 1 );
   textLabel2.SetMultiLineEdit( false );
   textLabel2.SetIsNumberEditor( false );
   textLabel2.SetNumberEditorRange( 0, 100 );
   textLabel2.SetNumberEditorInterval( 1 );
   textLabel2.SetNumberEditorUsesMouseWheel( false );
   textLabel2.SetHasCustomTextHoverColor( false );
   textLabel2.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel2.SetFont( "Arial", 20, false, false );

   inputXCV = new VoltageAudioJack( "inputXCV", "CV Input for X", this, JackType.JackType_AudioInput );
   AddComponent( inputXCV );
   inputXCV.SetWantsMouseNotifications( false );
   inputXCV.SetPosition( 87, 184 );
   inputXCV.SetSize( 25, 25 );
   inputXCV.SetSkin( "Jack Round 25px" );

   mKnobYCvScale = new VoltageKnob( "mKnobYCvScale", "Y CV Depth", this, 0.1, 5, 1 );
   AddComponent( mKnobYCvScale );
   mKnobYCvScale.SetWantsMouseNotifications( false );
   mKnobYCvScale.SetPosition( 217, 307 );
   mKnobYCvScale.SetSize( 27, 27 );
   mKnobYCvScale.SetSkin( "Plastic Black" );
   mKnobYCvScale.SetRange( 0.1, 5, 1, false, 0 );
   mKnobYCvScale.SetKnobParams( 215, 145 );
   mKnobYCvScale.DisplayValueInPercent( true );
   mKnobYCvScale.SetKnobAdjustsRing( true );

   inputYCV = new VoltageAudioJack( "inputYCV", "CV Input for Y", this, JackType.JackType_AudioInput );
   AddComponent( inputYCV );
   inputYCV.SetWantsMouseNotifications( false );
   inputYCV.SetPosition( 217, 333 );
   inputYCV.SetSize( 25, 25 );
   inputYCV.SetSkin( "Jack Round 25px" );

   mKnobXCvScale = new VoltageKnob( "mKnobXCvScale", "X CV Depth", this, 0.1, 5, 1 );
   AddComponent( mKnobXCvScale );
   mKnobXCvScale.SetWantsMouseNotifications( false );
   mKnobXCvScale.SetPosition( 87, 156 );
   mKnobXCvScale.SetSize( 27, 27 );
   mKnobXCvScale.SetSkin( "Plastic Black" );
   mKnobXCvScale.SetRange( 0.1, 5, 1, false, 0 );
   mKnobXCvScale.SetKnobParams( 215, 145 );
   mKnobXCvScale.DisplayValueInPercent( true );
   mKnobXCvScale.SetKnobAdjustsRing( true );

   mSaveX = new VoltageKnob( "knob16", "knob16", this, 0.0, 5, 1 );
   AddComponent( mSaveX );
   mSaveX.SetWantsMouseNotifications( false );
   mSaveX.SetPosition( 17, 292 );
   mSaveX.SetSize( 27, 27 );
   mSaveX.SetSkin( "Plastic White" );
   mSaveX.SetRange( 0.0, 5, 1, false, 0 );
   mSaveX.SetKnobParams( 215, 145 );
   mSaveX.DisplayValueInPercent( false );
   mSaveX.SetKnobAdjustsRing( true );

   mSaveY = new VoltageKnob( "knob17", "knob17", this, 0.0, 5, 3 );
   AddComponent( mSaveY );
   mSaveY.SetWantsMouseNotifications( false );
   mSaveY.SetPosition( 42, 323 );
   mSaveY.SetSize( 27, 27 );
   mSaveY.SetSkin( "Plastic White" );
   mSaveY.SetRange( 0.0, 5, 3, false, 0 );
   mSaveY.SetKnobParams( 215, 145 );
   mSaveY.DisplayValueInPercent( false );
   mSaveY.SetKnobAdjustsRing( true );

   mSwitchGlitcher = new VoltageSwitch( "switch1", "switch1", this, 0 );
   AddComponent( mSwitchGlitcher );
   mSwitchGlitcher.SetWantsMouseNotifications( false );
   mSwitchGlitcher.SetPosition( 363, 75 );
   mSwitchGlitcher.SetSize( 35, 35 );
   mSwitchGlitcher.SetSkin( "2-State Bar Horizontal" );

   mSwitchLadder = new VoltageSwitch( "switch2", "switch2", this, 0 );
   AddComponent( mSwitchLadder );
   mSwitchLadder.SetWantsMouseNotifications( false );
   mSwitchLadder.SetPosition( 364, 117 );
   mSwitchLadder.SetSize( 35, 35 );
   mSwitchLadder.SetSkin( "2-State Bar Horizontal" );

   mSwitchCrusher = new VoltageSwitch( "switch3", "switch3", this, 0 );
   AddComponent( mSwitchCrusher );
   mSwitchCrusher.SetWantsMouseNotifications( false );
   mSwitchCrusher.SetPosition( 363, 159 );
   mSwitchCrusher.SetSize( 35, 35 );
   mSwitchCrusher.SetSkin( "2-State Bar Horizontal" );



   canBeBypassed = false;
   SetSkin( "141208770ff442ea8be964e1177565cd" );
}

//-------------------------------------------------------------------------------
//  public void Initialize()

//  Initialize will get called shortly after your module's constructor runs. You can use it to
//  do any initialization that the auto-generated code doesn't handle.
//-------------------------------------------------------------------------------
@Override
public void Initialize()
{
   //[user-Initialize]   Add your own initialization code here
   //nX = xyPointer.GetX();
   //nY = xyPointer.GetY();
   

   ballR = (xyPointer.GetWidth())/2;
   
   padXStart = rectangle0.GetX();
   padYStart = rectangle0.GetY();

   padXEnd = padXStart + rectangle0.GetWidth();
   padYEnd = padYStart + rectangle0.GetHeight();
   
   padW = rectangle0.GetWidth();
   padH = rectangle0.GetHeight();
   
   //mVolX.SetValue(mSaveX.GetValue());
   //mVolY.SetValue(mSaveY.GetValue());
   
   mVolX.SetGlideTime(10);
   mVolY.SetGlideTime(10);
   
   mSaveX.SetVisible(false);
   mSaveY.SetVisible(false);
   
   i = 0.f;
   
   //cVolX = mSaveX.GetValue();
   //cVolY = mSaveY.GetValue();
   
   
   mSDrive.setSampleRate(Values.SampleRate);
   mStutter.setSampleRate(Values.SampleRate);
   mLadder.setSampleRate(Values.SampleRate);
   
   if(mSwitchGlitcher.GetValue() == 0.f) mIsGlitcherOn = false;
   else mIsGlitcherOn = true;
   if(mSwitchLadder.GetValue() == 0.f) mIsLadderOn = false;
   else mIsLadderOn = true;
   if(mSwitchCrusher.GetValue() == 0.f) mIsCrusherOn = false;
   else mIsCrusherOn = true;

       
      
   outputLimiter.SetThresholdDecibels(-3.f);
   outputLimiter.SetAttackTime(3.f);
   outputLimiter.SetReleaseTime(15.f);
   
   StartGuiUpdateTimer(30);
   
   

   
   //volValues.setProperty("1.0", "volx");
   //volValues.setProperty("1.0", "voly");


   //[/user-Initialize]
}


//-------------------------------------------------------------------------------
//  public void Destroy()

//  Destroy will get called just before your module gets deleted. You can use it to perform any
//  cleanup that's not handled automatically by Java.
//-------------------------------------------------------------------------------
@Override
public void Destroy()
{
   super.Destroy();
   //[user-Destroy]   Add your own module-getting-deleted code here



   //[/user-Destroy]
}


//-------------------------------------------------------------------------------
//  public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )

//  Notify will get called when various events occur - control values changing, timers firing, etc.
//-------------------------------------------------------------------------------
@Override
public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )
{
   //[user-Notify]   Add your own notification handling code between this line and the notify-close comment
   switch( notification )
   {
      case Knob_Changed:   // doubleValue is the new VoltageKnob value
      {
         if(component == mKnobXCvScale)
         {
            modXScale = doubleValue;            
         }
         
         if(component == mKnobYCvScale)
         {
            modYScale = doubleValue;            
         }
         
         if(component == mSaveX)
         {
            if(xyMousePressed == false && inXYRect == false)
            {
               nX = (int)((doubleValue * padW) / 5.f);
               xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            }
            
            
         }
         
         if(component == mSaveY)
         {
            if(xyMousePressed == false && inXYRect == false)
            {
               nY = (int)((doubleValue * padH) / 5.f);
               xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            }
            
         }
         
      }
      break;
   
      case Slider_Changed:   // doubleValue is the new slider value
      {
      }
      break;
   
      case Button_Changed:   // doubleValue is the new button/toggle button value
      {
      }
      break;
   
      case Switch_Changed:   // doubleValue is the new switch value
      {
         if(component == mSwitchGlitcher)
         {
            if(mSwitchGlitcher.GetValue() == 0) mIsGlitcherOn = false;
            if(mSwitchGlitcher.GetValue() == 1) mIsGlitcherOn = true;
         }
         
         if(component == mSwitchLadder)
         {
            if(mSwitchLadder.GetValue() == 0) mIsGlitcherOn = false;
            if(mSwitchLadder.GetValue() == 1) mIsGlitcherOn = true;
         }
         
         if(component == mSwitchCrusher)
         {
            if(mSwitchCrusher.GetValue() == 0) mIsGlitcherOn = false;
            if(mSwitchCrusher.GetValue() == 1) mIsGlitcherOn = true;
         }
      }
      break;
   
      case Jack_Connected:   // longValue is the new cable ID
      {
         /*
         if(component == inputXCV)
         {
            modX = true;
            
            
            nX = xyPointer.GetX() - padXStart + ballR + (int)(inputXCV.GetValue() * 10.f);
            nY = xyPointer.GetY() - padYStart + ballR;
            
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            
            
            
         }
         
         if(component == inputYCV)
         {
            modY = true;
            
            
            nX = xyPointer.GetX() - padXStart + ballR;
            nY = xyPointer.GetY() - padYStart + ballR + (int)(inputYCV.GetValue() * 10.f);
            
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            
            
         }*/
      }
      break;
   
      case Jack_Disconnected:   // All cables have been disconnected from this jack
      {
         
         if(component == inputXCV)
         {
            modX = false;
         }
         
         if(component == inputYCV)
         {
            modY = false;
         }
      }
      break;
   
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         /*
         if(modX == true)
         {                                            
            int pY = xyPointer.GetY();
            xyPointer.SetPosition(nX + padXStart - ballR, pY);                       
         }
         
         if(modY == true)
         {               
            int pX = xyPointer.GetX();
            xyPointer.SetPosition(pX, nY + padYStart - ballR);           
         } */                       
         
         
      }
      break;
   
      case Object_MouseMove:   // called when mouse is over an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         if(component == rectangle0)
         {
            inXYRect = true;
         }
         
         if(component == xyPointer)
         {
            inPointer = true;
         }
         
         if(modX == true || modY == true)
         {
            modCV = true;
         }
         
         if(modX == false && modY == false)
         {
            modCV = false;
         }
         
         
         if(xyMousePressed == true && inXYRect == true && modCV == false)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            cVolX = mVolX.GetValue();
            cVolY = mVolY.GetValue();
            
            mSaveX.SetValue(mVolX.GetValue());
            mSaveY.SetValue(mVolY.GetValue());
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
            
            
         }
         
         if(xyMousePressed == true && inXYRect == true && modCV == true)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            //xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            cVolX = ((double)nX / (double)padW) * 5.f;
            cVolY = ((double)nY / (double)padH) * 5.f;
            
            mSaveX.SetValue(cVolX);
            mSaveY.SetValue(cVolY);
            
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
            
            
         }
         
         
         if(xyMousePressed == true && inPointer == true && modCV == false)
         {
            nX = xyPointer.GetX() - padXStart + x;
            nY = xyPointer.GetY() - padYStart + y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
         
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            cVolX = mVolX.GetValue();
            cVolY = mVolY.GetValue();
            
            mSaveX.SetValue(mVolX.GetValue());
            mSaveY.SetValue(mVolY.GetValue());
            
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
         }
         
         
         
      }
      break;
   
      case Object_MouseLeave:  // called when mouse leaves an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      
         if(component == rectangle0) 
         {
            inXYRect = false;
            xyMousePressed = false;
           
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
         }
         
         if(component == xyPointer)
         {
            inPointer = false;
            xyMousePressed = false;
            
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            
         }
         
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         if(component == rectangle0 && modCV == false)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            
            cVolX = mVolX.GetValue();
            cVolY = mVolY.GetValue();
            
            mSaveX.SetValue(mVolX.GetValue());
            mSaveY.SetValue(mVolY.GetValue());
            
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
            xyMousePressed = true;
            
         }
         
         if(component == xyPointer && modCV == false)
         {
            nX = xyPointer.GetX() - padXStart + x;
            nY = xyPointer.GetY() - padYStart + y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
      
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            
            cVolX = mVolX.GetValue();
            cVolY = mVolY.GetValue();
            
            mSaveX.SetValue(mVolX.GetValue());
            mSaveY.SetValue(mVolY.GetValue());
            
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
            xyMousePressed = true;
            
         }
         
         //while modulating
         if(component == rectangle0 && modCV == true)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= padW) nX = padW;
            if(nY >= padH) nY = padH;
            
            xyPointer.SetPosition(nX + padXStart - ballR, nY + padYStart - ballR);
            cVolX = ((double)nX / (double)padW) * 5.f;
            cVolY = ((double)nY / (double)padH) * 5.f;
            
            mSaveX.SetValue(cVolX);
            mSaveY.SetValue(cVolY);
            
            //mVolX.SetValue(((double)nX / (double)padW) * 5.f);
            //mVolY.SetValue(((double)nY / (double)padH) * 5.f);
            
            xyMousePressed = true;
            
         }
         
         
      
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         xyMousePressed = false; 
      }
      break;
   
      case Object_RightButtonDown:   // called when user releases right mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_RightButtonUp:   // called when user right-clicks on an object that receives mouse notifications
      {
      }
      break;
   
      // Less common notifications:
   
      case Named_Timer:   // object contains a String with the name of the timer that has fired
      {
      }
      break;
   
      case Canvas_Painting:   // About to paint canvas.  object is a java.awt.Rectangle with painting boundaries
      {
      }
      break;
   
      case Canvas_Painted:   // Canvas painting is complete
      {
      }
      break;
   
      case Control_DragStart:    // A user has started dragging on a control that has been marked as draggable
      {
      }
      break;
   
      case Control_DragOn:       // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragOff:      // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragEnd:      // A user has ended their drag on a control that has been marked as draggable
      {
      }
      break;
   
      case Label_Changed:        // The text of an editable text control has changed
      {
      }
      break;
   
      case SoundPlayback_Start:   // A sound has begun playback
      {
      }
      break;
   
      case SoundPlayback_End:     // A sound has ended playback
      {
      }
      break;
   
      case Scrollbar_Position:    // longValue is the new scrollbar position
      {
      }
      break;
   
      case PolyVoices_Changed:    // longValue is the new number of poly voices
      {
      }
      break;
   
      case File_Dropped:     // 'object' is a String containing the file path
      {
      }
      break;
   
      case Preset_Loading_Start:   // called when preset loading begins
      {
      }
      break;
   
      case Preset_Loading_Finish:  // called when preset loading finishes
      {
      }
      break;
   
      case Tempo_Changed:     // doubleValue is the new tempo
      {
      }
      break;
   
      case Randomized:     // called when the module's controls get randomized
      {
      }
      break;
   
      case VariationListChanged:
      {
      }
      break;
   
      case Key_Press:     // called when module has keyboard focus and a key is pressed; object is a VoltageKeyPressInfo object
      {
      }
      break;
   }



   return false;
   //[/user-Notify]
}


//-------------------------------------------------------------------------------
//  public void ProcessSample()

//  ProcessSample is called once per sample. Usually it's where you read
//  from input jacks, process audio, and write it to your output jacks.
//  Since ProcesssSample gets called 48,000 times per second, offload CPU-intensive operations
//  to other threads when possible and avoid calling native functions.
//-------------------------------------------------------------------------------
@Override
public void ProcessSample()
{
   //[user-ProcessSample]   Add your own process-sampling code here
   double inputL = inputSignalL.GetValue();
   double inputR = inputSignalR.GetValue();
   double outputL = 0.f;
   double outputR = 0.f;
   

   
   
   if(inputXCV.IsConnected())
   {
      modX = true;
                 
      double modSignal = (inputXCV.GetValue() / 5.f);
                    
      mVolX.SetValue(cVolX + modXScale * modSignal); // add modulation scaler
   
      int pY = xyPointer.GetY();
      
      nX = (int)((mVolX.GetValue() * padW) / 5.f);
      
      
      
      if(nX <= 0) nX = 0;
      if(nY <= 0) nY = 0;
      if(nX >= padW) nX = padW;
      if(nY >= padH) nY = padH;
         
      xyPointer.SetPosition(nX + padXStart - ballR, pY);
      
      //mSaveX.SetValue(mVolX.GetValue());
      //mSaveY.SetValue(mVolY.GetValue());
      
     
            
   }
         
   if(inputYCV.IsConnected())
   {
      modY = true;
            
      double modSignal = (inputYCV.GetValue() / 5.f);
                    
      mVolY.SetValue(cVolY + modYScale * modSignal); // add modulation scaler
   
      int pX = xyPointer.GetX();
      
      nY = (int)((mVolY.GetValue() * padH) / 5.f);
      
      
      
      if(nX <= 0) nX = 0;
      if(nY <= 0) nY = 0;
      if(nX >= padW) nX = padW;
      if(nY >= padH) nY = padH;
         
      xyPointer.SetPosition(pX, nY + padYStart - ballR);
      
      //mSaveX.SetValue(mVolX.GetValue());
      //mSaveY.SetValue(mVolY.GetValue());
            
            
   }
   
   if(!inputXCV.IsConnected())
   {
      mVolX.SetValue(((double)nX / (double)padW) * 5.f);
   
   }
   
   if(!inputYCV.IsConnected())
   {
      mVolY.SetValue(((double)nY / (double)padH) * 5.f);
   
   }
   
   if(modX == true || modY == true)
   {
      modCV = true;
   }
         
   if(modX == false && modY == false)
   {
      modCV = false;
   }
   
   
   
   //saving state on the knobs
   
   //mSaveX.SetValue(mVolX.GetValue());
   //mSaveY.SetValue(mVolY.GetValue());
   
   //volValues.setProperty(String.valueOf(mVolX.GetValue()), "volx");
   //volValues.setProperty(String.valueOf(mVolY.GetValue()), "voly");
   
   
   if(xyMousePressed == true || modX == true || modY == true)
   {
      
      
      //series combfilter pass
      
      if(mIsGlitcherOn == true)
      {
         double mHowM = mDelaySingleMax / 5;
      
         mDelay = (int)(mVolX.GetValue() * mHowM);
         int mY2 = (int)(mVolY.GetValue() / 2.5);
         int mY3 = (int)(mVolY.GetValue() - 1);
         outputL = mLComb3.process(mLComb2.process(mLComb1.process(inputL, (int)mDelay), (int)mDelay * mY2), (int)mDelay * mY3);
         outputR = mRComb3.process(mRComb2.process(mRComb1.process(inputR, (int)mDelay), (int)mDelay * mY2), (int)mDelay * mY3);
         
      }
      
      
      //ladder filter
      
      
      if(mIsLadderOn == true)
      {
         double[] mLadderOut = mLadder.processStereo(outputL, outputR, mVolX.GetValue() * 100.f, 0.6);
         outputL = mLadderOut[0] * 2.5;
         outputR = mLadderOut[1] * 2.5;
      
      }
      
      
      //bitcrusher pass
      if(mIsCrusherOn == true)
      {
         
         outputL = mLCrush.process(outputL, 20000.0 * (mVolX.GetValue() / 5.0), 10.0 * (mVolY.GetValue() / 5.0));
         outputR = mRCrush.process(outputR, 20000.0 * (mVolX.GetValue() / 5.0), 12.0 * (mVolX.GetValue() / 5.0));         
      
      }
      
      
      
      
      
      
      
      
      //germanium saturation pass
      /*
      double[] mGerOut = mSDrive.processStereo(outputL, outputR, 1.0 * (mVolX.GetValue() / 5.0), 1.0 * (mVolY.GetValue() / 5.0));
      outputL = mGerOut[0];
      outputR = mGerOut[1]; */
      
      //statter pass
      
      /*
      double[] mStutOut = mStutter.processAuto(outputL, outputR, 500.0 * (mVolX.GetValue() / 5.0), true);
      outputL = mStutOut[0];
      outputR = mStutOut[1]; */
      
      /*
      outputL = outputL * Math.sin(i);
      outputR = outputR * Math.sin(i);
      
      i = i + Math.PI/512;
      if(i == Math.PI) i = 0;*/
   }
   else
   {
      outputL = inputL;
      outputR = inputR;
   }
   outputSignalL.SetValue(outputL);
   outputSignalR.SetValue(outputR);

   
   
   
  


   //[/user-ProcessSample]
}


//-------------------------------------------------------------------------------
//  public String GetTooltipText( VoltageComponent component )

//  Gets called when a tooltip is about to display for a control. Override it if
//  you want to change what the tooltip displays - if you want a knob to work in logarithmic fashion,
//  for instance, you can translate the knob's current value to a log-based string and display it here.
//-------------------------------------------------------------------------------
@Override
public String GetTooltipText( VoltageComponent component )
{
   //[user-GetTooltipText]   Add your own code here



   return super.GetTooltipText( component );
   //[/user-GetTooltipText]
}


//-------------------------------------------------------------------------------
//  public void EditComponentValue( VoltageComponent component, double newValue, String newText )

//  Gets called after a user clicks on a tooltip and types in a new value for a control. Override this if
//  you've changed the default tooltip display (translating a linear value to logarithmic, for instance)
//  in GetTooltipText().
//-------------------------------------------------------------------------------
@Override
public void EditComponentValue( VoltageComponent component, double newValue, String newText )
{
   //[user-EditComponentValue]   Add your own code here



   //[/user-EditComponentValue]
   super.EditComponentValue( component, newValue, newText );
}


//-------------------------------------------------------------------------------
//  public void OnUndoRedo( String undoType, double newValue, Object optionalObject )

//  If you've created custom undo events via calls to CreateUndoEvent, you'll need to
//  process them in this function when they get triggered by undo/redo actions.
//-------------------------------------------------------------------------------
@Override
public void OnUndoRedo( String undoType, double newValue, Object optionalObject )
{
   //[user-OnUndoRedo]   Add your own code here



   //[/user-OnUndoRedo]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformation()

//  Gets called when the module's state gets saved, typically when the user saves a preset with
//  this module in it. Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformation()
{
   //[user-GetStateInformation]   Add your own code here
   
   
   



   return null;
   //[/user-GetStateInformation]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformation(byte[] stateInfo)

//  Gets called when this module's state is getting restored, typically when a user opens a preset with
//  this module in it. The stateInfo parameter will contain whatever custom data you stored in GetStateInformation().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformation(byte[] stateInfo)
{
   //[user-SetStateInformation]   Add your own code here



   //[/user-SetStateInformation]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformationForVariations()

//  Gets called when a user saves a variation with this module in it.
//  Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformationForVariations()
{
   //[user-GetStateInformationForVariations]   Add your own code here



   return GetStateInformation();
   //[/user-GetStateInformationForVariations]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformationForVariations(byte[] stateInfo)

//  Gets called when a user loads a variation with this module in it.
//  The stateInfo parameter will contain whatever custom data you stored in GetStateInformationForVariations().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformationForVariations(byte[] stateInfo)
{
   //[user-SetStateInformationForVariations]   Add your own code here
   SetStateInformation(stateInfo);



   //[/user-SetStateInformationForVariations]
}


// Auto-generated variables
private VoltageSwitch mSwitchCrusher;
private VoltageSwitch mSwitchLadder;
private VoltageSwitch mSwitchGlitcher;
private VoltageKnob mSaveY;
private VoltageKnob mSaveX;
private VoltageKnob mKnobXCvScale;
private VoltageAudioJack inputYCV;
private VoltageKnob mKnobYCvScale;
private VoltageAudioJack inputXCV;
private VoltageLabel textLabel2;
private VoltageLabel textLabel1;
private VoltageEllipse xyPointer;
private VoltageAudioJack inputSignalL;
private VoltageAudioJack inputSignalR;
private VoltageAudioJack outputSignalR;
private VoltageAudioJack outputSignalL;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here
final int mDelayMax = 10000; //maxinmum delay for all combs combined
final int mDelaySingleMax = 2000; //max delay for single comb filter

Combfilter mLComb1 = new Combfilter(mDelayMax);
Combfilter mLComb2 = new Combfilter(mDelayMax);
Combfilter mLComb3 = new Combfilter(mDelayMax);

Combfilter mRComb1 = new Combfilter(mDelayMax);
Combfilter mRComb2 = new Combfilter(mDelayMax);
Combfilter mRComb3 = new Combfilter(mDelayMax);

BitCrusher mLCrush = new BitCrusher();
BitCrusher mRCrush = new BitCrusher();

GermaniumSaturation mSDrive = new GermaniumSaturation();

LadderFilter mLadder = new LadderFilter();

Stutter mStutter = new Stutter(5000.0);

double mDelay = 1.f;

boolean mIsGlitcherOn;
boolean mIsLadderOn;
boolean mIsCrusherOn;

boolean xyMousePressed = false;
boolean inXYRect = false;
boolean inPointer = false;

double cVolX = 0.0f;
double cVolY = 0.f;

int nX;
int nY;

int ballR;

double modXScale = 1.f;
double modYScale = 1.f;


int padXStart;
int padYStart;

int padXEnd;
int padYEnd;

int padW;
int padH;

SmoothValue mVolX = new SmoothValue();
SmoothValue mVolY = new SmoothValue();

boolean modX = false;
boolean modY = false;
boolean modCV = false;

double i;


Limiter outputLimiter = new Limiter();

Properties volValues = new Properties();
/*
public class Combfilter
{
   float a = 0.4f;
   float b = 0.4f;
   float c = 0.4f;
   
   int rIndex = 0;   
   int maxDelay;

   double bX0[];
   double bY0[];
   
   SmoothValue output = new SmoothValue();

   
   public Combfilter(int maxD)
   {
      maxDelay = maxD;
      
      bX0 = new double[maxDelay];
      bY0 = new double[maxDelay];
      
      for (int i = 0; i < maxDelay; i++)
      {
         bX0[i] = 0.0;
         bY0[i] = 0.0;
      }
   }
   
   public void reset()
   {
      for (int i = 0; i < maxDelay; i++)
      {
         bX0[i] = 0.0;
         bY0[i] = 0.0;
      }
      
   }
   
   public double process(double signal, int delay)
   {
      if (rIndex >= (delay -1)) rIndex = 0;

      double y0 = a*signal + b*bX0[rIndex] + c*bY0[rIndex];
      output.SetValue(y0);

      bX0[rIndex] = signal;
      bY0[rIndex] = y0;
      
      rIndex = rIndex+1;
      
      //return output.GetValue();
      return y0;
   
   }
   
}*/

public class Combfilter {

    // Feedback/feedforward coefficients
    float a = 0.4f;
    float b = 0.4f;
    float c = 0.4f;

    int maxDelay;
    int writeIndex = 0;

    double[] xBuf;   // input buffer
    double[] yBuf;   // output buffer

    // Smooth the delay value to avoid clicks
    SmoothValue smoothDelay = new SmoothValue();

    public Combfilter(int maxD) {
        maxDelay = maxD;

        xBuf = new double[maxDelay];
        yBuf = new double[maxDelay];

        reset();
    }

    public void reset() {
        for (int i = 0; i < maxDelay; i++) {
            xBuf[i] = 0.0;
            yBuf[i] = 0.0;
        }
        writeIndex = 0;
        smoothDelay.ResetValue(0);
    }

    // --------------------------------------------
    // PROCESS: signal = input audio
    //          delay  = desired delay (samples)
    // --------------------------------------------
    public double process(double signal, int targetDelaySamples) {

        // Smooth delay parameter
        smoothDelay.SetValue(targetDelaySamples);
        double delay = smoothDelay.GetValue();

        if (delay < 1.0) delay = 1.0;
        if (delay > maxDelay - 2) delay = maxDelay - 2;

        // Compute fractional read index
        double readPos = writeIndex - delay;
        while (readPos < 0) readPos += maxDelay;

        int index0 = (int) readPos;
        int index1 = (index0 + 1) % maxDelay;

        double frac = readPos - index0;

        // Linear interpolation (for smooth pitch glide)
        double xDelayed = xBuf[index0] * (1.0 - frac) + xBuf[index1] * frac;
        double yDelayed = yBuf[index0] * (1.0 - frac) + yBuf[index1] * frac;

        // Comb filter structure identical to original
        double y = a * signal + b * xDelayed + c * yDelayed;

        // Write to buffers
        xBuf[writeIndex] = signal;
        yBuf[writeIndex] = y;

        // Advance circular index
        writeIndex++;
        if (writeIndex >= maxDelay) writeIndex = 0;

        return y;
    }
}





public class BitCrusher {
    private SmoothValue smoothDownsample = new SmoothValue();
    private SmoothValue smoothBitDepth = new SmoothValue();
    
    private double heldSample = 0.0;
    private double sampleAccumulator = 0.0;
    
    public BitCrusher() {
        smoothDownsample.ResetValue(1.0);
        smoothBitDepth.ResetValue(16.0);
    }
    
    public void reset() {
        heldSample = 0.0;
        sampleAccumulator = 0.0;
        smoothDownsample.ResetValue(1.0);
        smoothBitDepth.ResetValue(16.0);
    }
    
    /**
     * Process audio with bitcrushing effect
     * @param input Audio sample (expected range: -1.0 to 1.0)
     * @param downsampleFactor How much to reduce sample rate (1.0 = normal, higher = more reduction)
     * @param bitDepth Target bit depth (1 to 16 recommended)
     * @return Processed audio sample
     */
    public double process(double input, double downsampleFactor, double bitDepth) {
        // Update smooth values
        smoothDownsample.SetValue(downsampleFactor);
        smoothBitDepth.SetValue(bitDepth);
        
        double ds = smoothDownsample.GetValue();
        double bits = smoothBitDepth.GetValue();
        
        // Clamp parameters to safe ranges
        ds = Math.max(1.0, Math.min(ds, 100.0));
        bits = Math.max(1.0, Math.min(bits, 24.0));
        
        // ==================
        // SAMPLE RATE REDUCTION
        // ==================
        sampleAccumulator += 1.0;
        
        if (sampleAccumulator >= ds) {
            sampleAccumulator -= ds;
            heldSample = input;
        }
        
        double output = heldSample;
        
        // ==================
        // BIT DEPTH REDUCTION
        // ==================
        // Calculate quantization steps
        double levels = Math.pow(2.0, bits);
        
        // Normalize input from [-1, 1] to [0, 1] for easier quantization
        double normalized = (output + 1.0) * 0.5;
        
        // Quantize
        double quantized = Math.floor(normalized * levels) / levels;
        
        // Convert back to [-1, 1]
        output = (quantized * 2.0) - 1.0;
        
        // Safety clamp
        output = Math.max(-1.0, Math.min(1.0, output));
        
        return output;
    }
    
    /**
     * Overload with dithering support
     */
    public double process(double input, double downsampleFactor, double bitDepth, double ditherAmount) {
        // Update smooth values
        smoothDownsample.SetValue(downsampleFactor);
        smoothBitDepth.SetValue(bitDepth);
        
        double ds = smoothDownsample.GetValue();
        double bits = smoothBitDepth.GetValue();
        
        // Clamp parameters
        ds = Math.max(1.0, Math.min(ds, 100.0));
        bits = Math.max(1.0, Math.min(bits, 24.0));
        ditherAmount = Math.max(0.0, Math.min(1.0, ditherAmount));
        
        // Sample rate reduction
        sampleAccumulator += 1.0;
        
        if (sampleAccumulator >= ds) {
            sampleAccumulator -= ds;
            heldSample = input;
        }
        
        double output = heldSample;
        
        // Bit depth reduction with dithering
        double levels = Math.pow(2.0, bits);
        double stepSize = 1.0 / levels;
        
        // Add triangular dither (TPDF)
        if (ditherAmount > 0.0) {
            double dither = (Math.random() - Math.random()) * stepSize * ditherAmount;
            output += dither;
        }
        
        // Normalize to [0, 1]
        double normalized = (output + 1.0) * 0.5;
        
        // Quantize
        double quantized = Math.floor(normalized * levels) / levels;
        
        // Back to [-1, 1]
        output = (quantized * 2.0) - 1.0;
        
        // Clamp
        output = Math.max(-1.0, Math.min(1.0, output));
        
        return output;
    }
}

public class GermaniumSaturation {
    private SmoothValue smoothDrive = new SmoothValue();
    private SmoothValue smoothBias = new SmoothValue();
    
    // DC blocking filter states
    private double dcBlockX1L = 0.0;
    private double dcBlockY1L = 0.0;
    private double dcBlockX1R = 0.0;
    private double dcBlockY1R = 0.0;
    
    // Highpass for transformer coupling
    private double hpStateL = 0.0;
    private double hpStateR = 0.0;
    
    // Output lowpass for smoothing
    private double lpStateL = 0.0;
    private double lpStateR = 0.0;
    
    private double sampleRate = 44100.0;
    
    public GermaniumSaturation() {
        smoothDrive.ResetValue(0.5);
        smoothBias.ResetValue(0.5);
    }
    
    public void setSampleRate(double sr) {
        this.sampleRate = sr;
    }
    
    public void reset() {
        dcBlockX1L = dcBlockY1L = 0.0;
        dcBlockX1R = dcBlockY1R = 0.0;
        hpStateL = hpStateR = 0.0;
        lpStateL = lpStateR = 0.0;
        smoothDrive.ResetValue(0.5);
        smoothBias.ResetValue(0.5);
    }
    
    /**
     * Germanium transistor saturation curve
     * Asymmetric clipping with even-order harmonics
     */
    private double germaniumCurve(double x, double drive, double bias) {
        // Apply bias (shifts the signal up/down for asymmetry)
        x = x + bias * 0.3;
        
        // Scale by drive
        double scaled = x * (1.0 + drive * 3.0);
        
        // Asymmetric soft clipping (germanium compresses negative more)
        double output;
        if (scaled > 0.0) {
            // Positive side - softer clipping
            output = scaled / (1.0 + Math.abs(scaled) * drive * 0.8);
        } else {
            // Negative side - harder clipping (germanium characteristic)
            output = scaled / (1.0 + Math.abs(scaled) * drive * 1.3);
        }
        
        // Add even-order harmonics (germanium warmth)
        double harmonic2 = 0.15 * drive * x * Math.abs(x);
        output += harmonic2;
        
        // Soft clipping at output stage
        output = Math.tanh(output * 0.9);
        
        return output;
    }
    
    /**
     * Process single channel
     * @param input Audio sample (-1.0 to 1.0)
     * @param drive Saturation amount (0.0 to 1.0)
     * @param bias Asymmetry/bias control (0.0 to 1.0, 0.5 = centered)
     * @return Processed sample
     */
    public double process(double input, double drive, double bias) {
        // Update smooth parameters
        smoothDrive.SetValue(drive);
        smoothBias.SetValue(bias);
        
        double drv = smoothDrive.GetValue();
        double bias_val = smoothBias.GetValue();
        
        // Clamp to safe ranges
        drv = Math.max(0.0, Math.min(1.0, drv));
        bias_val = Math.max(0.0, Math.min(1.0, bias_val));
        
        // Center bias around 0
        bias_val = (bias_val - 0.5) * 2.0; // Map 0-1 to -1 to 1
        
        // Input highpass (AC coupling / transformer)
        double hpCoef = Math.exp(-2.0 * Math.PI * 20.0 / sampleRate);
        hpStateL = input * (1.0 - hpCoef) + hpStateL * hpCoef;
        double hpOut = input - hpStateL;
        
        // Apply germanium saturation
        double saturated = germaniumCurve(hpOut, drv, bias_val);
        
        // Output lowpass (smooths out harsh edges)
        double lpCoef = Math.exp(-2.0 * Math.PI * 8000.0 / sampleRate);
        lpStateL = saturated * (1.0 - lpCoef) + lpStateL * lpCoef;
        
        // DC blocker (removes any DC offset from asymmetry)
        double dcCoef = 0.995;
        double dcOut = lpStateL - dcBlockX1L + dcCoef * dcBlockY1L;
        dcBlockX1L = lpStateL;
        dcBlockY1L = dcOut;
        
        // Makeup gain (compensate for saturation loss)
        double makeup = 1.0 + drv * 0.5;
        dcOut *= makeup;
        
        // Final safety clamp
        dcOut = Math.max(-1.0, Math.min(1.0, dcOut));
        
        return dcOut;
    }
    
    /**
     * Process stereo
     * @param inputL Left channel
     * @param inputR Right channel  
     * @param drive Saturation amount (0.0 to 1.0)
     * @param bias Asymmetry control (0.0 to 1.0)
     * @return double[2] array with [left, right] processed samples
     */
    public double[] processStereo(double inputL, double inputR, double drive, double bias) {
        // Update smooth parameters
        smoothDrive.SetValue(drive);
        smoothBias.SetValue(bias);
        
        double drv = smoothDrive.GetValue();
        double bias_val = smoothBias.GetValue();
        
        // Clamp
        drv = Math.max(0.0, Math.min(1.0, drv));
        bias_val = Math.max(0.0, Math.min(1.0, bias_val));
        bias_val = (bias_val - 0.5) * 2.0;
        
        // LEFT CHANNEL
        double hpCoef = Math.exp(-2.0 * Math.PI * 20.0 / sampleRate);
        hpStateL = inputL * (1.0 - hpCoef) + hpStateL * hpCoef;
        double hpOutL = inputL - hpStateL;
        
        double satL = germaniumCurve(hpOutL, drv, bias_val);
        
        double lpCoef = Math.exp(-2.0 * Math.PI * 8000.0 / sampleRate);
        lpStateL = satL * (1.0 - lpCoef) + lpStateL * lpCoef;
        
        double dcCoef = 0.995;
        double outL = lpStateL - dcBlockX1L + dcCoef * dcBlockY1L;
        dcBlockX1L = lpStateL;
        dcBlockY1L = outL;
        
        double makeup = 1.0 + drv * 0.5;
        outL *= makeup;
        outL = Math.max(-1.0, Math.min(1.0, outL));
        
        // RIGHT CHANNEL
        hpStateR = inputR * (1.0 - hpCoef) + hpStateR * hpCoef;
        double hpOutR = inputR - hpStateR;
        
        double satR = germaniumCurve(hpOutR, drv, bias_val);
        
        lpStateR = satR * (1.0 - lpCoef) + lpStateR * lpCoef;
        
        double outR = lpStateR - dcBlockX1R + dcCoef * dcBlockY1R;
        dcBlockX1R = lpStateR;
        dcBlockY1R = outR;
        
        outR *= makeup;
        outR = Math.max(-1.0, Math.min(1.0, outR));
        
        return new double[]{outL, outR};
    }
}

public class Stutter {
    private SmoothValue smoothStutterLength = new SmoothValue();
    
    private double[] bufferL;
    private double[] bufferR;
    private int bufferSize;
    private int writePos = 0;
    private int readPos = 0;
    
    private boolean isRecording = false;
    private boolean isStuttering = false;
    private int stutterSamples = 0;
    private int stutterCounter = 0;
    
    private double sampleRate = 44100.0;
    
    /**
     * @param maxStutterMs Maximum stutter length in milliseconds
     */
    public Stutter(double maxStutterMs) {
        setSampleRate(44100.0);
        setMaxStutterLength(maxStutterMs);
        smoothStutterLength.ResetValue(100.0); // Default 100ms
    }
    
    public void setSampleRate(double sr) {
        this.sampleRate = sr;
        // Reallocate buffer if sample rate changes
        if (bufferL != null) {
            double maxMs = (bufferSize / sampleRate) * 1000.0;
            setMaxStutterLength(maxMs);
        }
    }
    
    public void setMaxStutterLength(double maxMs) {
        bufferSize = (int)((maxMs / 1000.0) * sampleRate);
        bufferL = new double[bufferSize];
        bufferR = new double[bufferSize];
        reset();
    }
    
    public void reset() {
        writePos = 0;
        readPos = 0;
        stutterCounter = 0;
        isRecording = false;
        isStuttering = false;
        
        // Clear buffers
        for (int i = 0; i < bufferSize; i++) {
            bufferL[i] = 0.0;
            bufferR[i] = 0.0;
        }
    }
    
    /**
     * Trigger stutter effect
     * Call this when you want to capture and repeat audio
     * @param lengthMs Length of stutter in milliseconds
     */
    public void trigger(double lengthMs) {
        smoothStutterLength.SetValue(lengthMs);
        double length = smoothStutterLength.GetValue();
        
        // Calculate stutter length in samples
        stutterSamples = (int)((length / 1000.0) * sampleRate);
        stutterSamples = Math.max(1, Math.min(stutterSamples, bufferSize));
        
        // Start recording
        isRecording = true;
        isStuttering = false;
        writePos = 0;
        readPos = 0;
        stutterCounter = 0;
    }
    
    /**
     * Stop stuttering and return to passthrough
     */
    public void stop() {
        isStuttering = false;
        isRecording = false;
    }
    
    /**
     * Check if currently stuttering
     */
    public boolean isActive() {
        return isStuttering;
    }
    
    /**
     * Process audio with stutter effect
     * @param inputL Left channel input
     * @param inputR Right channel input
     * @param active If true, stutter is active; if false, passthrough
     * @return double[2] with [left, right] output
     */
    public double[] process(double inputL, double inputR, boolean active) {
        double outL = inputL;
        double outR = inputR;
        
        if (!active) {
            isStuttering = false;
            isRecording = false;
            return new double[]{inputL, inputR};
        }
        
        // Recording phase - capture audio into buffer
        if (isRecording) {
            bufferL[writePos] = inputL;
            bufferR[writePos] = inputR;
            writePos++;
            
            // Once we've recorded enough, switch to playback
            if (writePos >= stutterSamples) {
                isRecording = false;
                isStuttering = true;
                readPos = 0;
            }
            
            // During recording, pass through input
            return new double[]{inputL, inputR};
        }
        
        // Stuttering phase - loop the captured buffer
        if (isStuttering) {
            outL = bufferL[readPos];
            outR = bufferR[readPos];
            
            readPos++;
            
            // Loop back to start of captured audio
            if (readPos >= stutterSamples) {
                readPos = 0;
            }
        }
        
        return new double[]{outL, outR};
    }
    
    /**
     * Process with automatic re-triggering (creates continuous stutter)
     * @param inputL Left channel
     * @param inputR Right channel  
     * @param stutterLengthMs Length of each stutter loop
     * @param active Enable/disable effect
     * @return double[2] with [left, right] output
     */
    public double[] processAuto(double inputL, double inputR, 
                                 double stutterLengthMs, boolean active) {
        if (!active) {
            stop();
            return new double[]{inputL, inputR};
        }
        
        smoothStutterLength.SetValue(stutterLengthMs);
        double length = smoothStutterLength.GetValue();
        stutterSamples = (int)((length / 1000.0) * sampleRate);
        stutterSamples = Math.max(1, Math.min(stutterSamples, bufferSize));
        
        double outL = inputL;
        double outR = inputR;
        
        // Recording phase
        if (isRecording) {
            bufferL[writePos] = inputL;
            bufferR[writePos] = inputR;
            writePos++;
            
            if (writePos >= stutterSamples) {
                isRecording = false;
                isStuttering = true;
                readPos = 0;
            }
            
            return new double[]{inputL, inputR};
        }
        
        // Stuttering phase
        if (isStuttering) {
            outL = bufferL[readPos];
            outR = bufferR[readPos];
            
            readPos++;
            stutterCounter++;
            
            // Loop the stutter
            if (readPos >= stutterSamples) {
                readPos = 0;
            }
            
            // Optional: Re-capture after N loops (for evolving stutter)
            // Uncomment to enable auto-refresh:
            /*
            if (stutterCounter >= stutterSamples * 4) {
                isRecording = true;
                isStuttering = false;
                writePos = 0;
                stutterCounter = 0;
            }
            */
        } else {
            // Start recording if not already
            isRecording = true;
            writePos = 0;
        }
        
        return new double[]{outL, outR};
    }
    
    /**
     * Get current position in stutter buffer (0.0 to 1.0)
     * Useful for visualization
     */
    public double getPlaybackPosition() {
        if (stutterSamples > 0) {
            return (double)readPos / (double)stutterSamples;
        }
        return 0.0;
    }
    
    /**
     * Check if currently recording
     */
    public boolean isRecording() {
        return isRecording;
    }
}

public class LadderFilter {
    private SmoothValue smoothFrequency = new SmoothValue();
    private SmoothValue smoothResonance = new SmoothValue();
    
    // 4 filter stages (poles)
    private double stage1 = 0.0;
    private double stage2 = 0.0;
    private double stage3 = 0.0;
    private double stage4 = 0.0;
    
    private double sampleRate = 44100.0;
    
    public LadderFilter() {
        smoothFrequency.ResetValue(1000.0);
        smoothResonance.ResetValue(0.0);
    }
    
    public void setSampleRate(double sr) {
        this.sampleRate = sr;
    }
    
    public void reset() {
        stage1 = stage2 = stage3 = stage4 = 0.0;
        smoothFrequency.ResetValue(1000.0);
        smoothResonance.ResetValue(0.0);
    }
    
    /**
     * Process single sample through ladder filter (clean, no saturation)
     * @param input Input sample (-1.0 to 1.0)
     * @param frequency Cutoff frequency in Hz (20 to 20000)
     * @param resonance Resonance amount (0.0 to 0.99)
     * @return Filtered output
     */
    public double process(double input, double frequency, double resonance) {
        // Update smooth parameters
        smoothFrequency.SetValue(frequency);
        smoothResonance.SetValue(resonance);
        
        double freq = smoothFrequency.GetValue();
        double reso = smoothResonance.GetValue();
        
        // Clamp to safe ranges
        freq = Math.max(20.0, Math.min(freq, sampleRate * 0.45));
        reso = Math.max(0.0, Math.min(reso, 0.99)); // Cap below 1.0 for stability
        
        // Calculate filter coefficient (normalized frequency)
        double f = 2.0 * Math.sin(Math.PI * freq / sampleRate);
        
        // Clamp coefficient for stability
        f = Math.min(f, 1.0);
        
        // Calculate feedback amount
        double feedback = reso * 4.0;
        
        // Input with resonance feedback from output
        double inputWithFeedback = input - (stage4 * feedback);
        
        // Process through 4 one-pole lowpass stages
        // Each stage: y[n] = y[n-1] + f * (x[n] - y[n-1])
        
        stage1 = stage1 + f * (inputWithFeedback - stage1);
        stage2 = stage2 + f * (stage1 - stage2);
        stage3 = stage3 + f * (stage2 - stage3);
        stage4 = stage4 + f * (stage3 - stage4);
        
        // Output is the last stage
        return stage4;
    }
    
    /**
     * Process with separate modulation inputs
     */
    public double processWithMod(double input, double baseFrequency, 
                                  double freqMod, double resonance) {
        // Exponential frequency modulation (1V/Oct style)
        double modFreq = baseFrequency * Math.pow(2.0, freqMod * 5.0);
        
        return process(input, modFreq, resonance);
    }
    
    /**
     * Get current filter state
     */
    public double[] getStageStates() {
        return new double[]{stage1, stage2, stage3, stage4};
    }
    
    /**
     * Process stereo (requires two separate instances for true stereo)
     */
    public double[] processStereo(double inputL, double inputR, 
                                   double frequency, double resonance) {
        double outL = process(inputL, frequency, resonance);
        double outR = process(inputR, frequency, resonance);
        
        return new double[]{outL, outR};
    }
}


public double abs(double x)
{
   if(x < 0) return x*(-1);
   else return x;
}







//[/user-code-and-variables]
}

 