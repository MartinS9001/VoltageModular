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


//[/user-imports]


public class Glitcher extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public Glitcher( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Glitcher", ModuleType.ModuleType_Effect, 6.4 );


   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( true );
   rectangle0.SetPosition( 123, 76 );
   rectangle0.SetSize( 215, 215 );
   rectangle0.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   rectangle0.SetBorderColor( new Color( 3, 53, 85, 255 ) );
   rectangle0.SetBorderSize( 3 );
   rectangle0.SetCornerSize( 0 );

   outputSignalL = new VoltageAudioJack( "outputSignalL", "Left Output Signal", this, JackType.JackType_AudioOutput );
   AddComponent( outputSignalL );
   outputSignalL.SetWantsMouseNotifications( false );
   outputSignalL.SetPosition( 412, 160 );
   outputSignalL.SetSize( 25, 25 );
   outputSignalL.SetSkin( "Jack Round 25px" );

   outputSignalR = new VoltageAudioJack( "outputSignalR", "Right Output Signal", this, JackType.JackType_AudioOutput );
   AddComponent( outputSignalR );
   outputSignalR.SetWantsMouseNotifications( false );
   outputSignalR.SetPosition( 412, 188 );
   outputSignalR.SetSize( 25, 25 );
   outputSignalR.SetSkin( "Jack Round 25px" );

   inputSignalR = new VoltageAudioJack( "inputSignalR", "Right Input Signal", this, JackType.JackType_AudioInput );
   AddComponent( inputSignalR );
   inputSignalR.SetWantsMouseNotifications( false );
   inputSignalR.SetPosition( 21, 185 );
   inputSignalR.SetSize( 25, 25 );
   inputSignalR.SetSkin( "Jack Round 25px" );

   inputSignalL = new VoltageAudioJack( "inputSignalL", "Left Input Signal", this, JackType.JackType_AudioInput );
   AddComponent( inputSignalL );
   inputSignalL.SetWantsMouseNotifications( false );
   inputSignalL.SetPosition( 21, 157 );
   inputSignalL.SetSize( 25, 25 );
   inputSignalL.SetSkin( "Jack Round 25px" );

   xyPointer = new VoltageEllipse( "ellipse2", "ellipse2", this );
   AddComponent( xyPointer );
   xyPointer.SetWantsMouseNotifications( true );
   xyPointer.SetPosition( 219, 172 );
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

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "GLITCHER" );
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
   mKnobYCvScale.SetPosition( 214, 294 );
   mKnobYCvScale.SetSize( 27, 27 );
   mKnobYCvScale.SetSkin( "Plastic Black" );
   mKnobYCvScale.SetRange( 0.1, 5, 1, false, 0 );
   mKnobYCvScale.SetKnobParams( 215, 145 );
   mKnobYCvScale.DisplayValueInPercent( true );
   mKnobYCvScale.SetKnobAdjustsRing( true );

   inputYCV = new VoltageAudioJack( "inputYCV", "CV Input for Y", this, JackType.JackType_AudioInput );
   AddComponent( inputYCV );
   inputYCV.SetWantsMouseNotifications( false );
   inputYCV.SetPosition( 214, 320 );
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



   canBeBypassed = false;
   SetSkin( "03c37b56b62748bf8cc10d10854bcb7c" );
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
      double mHowM = mDelaySingleMax / 5;
      
      mDelay = (int)(mVolX.GetValue() * mHowM);
      int mY2 = (int)(mVolY.GetValue() / 2.5);
      int mY3 = (int)(mVolY.GetValue() - 1);
      outputL = mLComb3.process(mLComb2.process(mLComb1.process(inputL, (int)mDelay), (int)mDelay * mY2), (int)mDelay * mY3);
      outputR = mRComb3.process(mRComb2.process(mRComb1.process(inputR, (int)mDelay), (int)mDelay * mY2), (int)mDelay * mY3);
      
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

double mDelay = 1.f;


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


public double abs(double x)
{
   if(x < 0) return x*(-1);
   else return x;
}







//[/user-code-and-variables]
}

 