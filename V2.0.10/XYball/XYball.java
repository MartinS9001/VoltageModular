package ws.theball;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here
//[/user-imports]


public class TheBall extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public TheBall( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "The Ball", ModuleType.ModuleType_CVProcessors, 6.8 );


   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( true );
   rectangle0.SetPosition( 38, 89 );
   rectangle0.SetSize( 212, 212 );
   rectangle0.SetRectangleColor( new Color( 16, 16, 16, 0 ) );
   rectangle0.SetBorderColor( new Color( 3, 53, 85, 255 ) );
   rectangle0.SetBorderSize( 3 );
   rectangle0.SetCornerSize( 0 );

   outputCvX = new VoltageAudioJack( "OutputCvX", "OutputCvX", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvX );
   outputCvX.SetWantsMouseNotifications( false );
   outputCvX.SetPosition( 357, 278 );
   outputCvX.SetSize( 37, 37 );
   outputCvX.SetSkin( "Jack Straight" );

   xyPointer = new VoltageEllipse( "ellipse2", "ellipse2", this );
   AddComponent( xyPointer );
   xyPointer.SetWantsMouseNotifications( true );
   xyPointer.SetPosition( 136, 181 );
   xyPointer.SetSize( 15, 15 );
   xyPointer.SetEllipseColor( new Color( 3, 53, 85, 255 ) );
   xyPointer.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   xyPointer.SetBorderSize( 0 );

   outputCvY = new VoltageAudioJack( "OutputCvY", "OutputCvY", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvY );
   outputCvY.SetWantsMouseNotifications( false );
   outputCvY.SetPosition( 414, 278 );
   outputCvY.SetSize( 37, 37 );
   outputCvY.SetSkin( "Jack Straight" );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "WIERD SH*T" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 19, 12 );
   textLabel1.SetSize( 95, 30 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 183, 183, 183, 255 ) );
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
   textLabel1.SetFont( "Arial", 14, false, false );

   textLabel3 = new VoltageLabel( "textLabel3", "textLabel3", this, "Horizontal Speed" );
   AddComponent( textLabel3 );
   textLabel3.SetWantsMouseNotifications( false );
   textLabel3.SetPosition( 360, 113 );
   textLabel3.SetSize( 100, 30 );
   textLabel3.SetEditable( false, false );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel3.SetColor( new Color( 183, 183, 183, 255 ) );
   textLabel3.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel3.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel3.SetBorderSize( 1 );
   textLabel3.SetMultiLineEdit( false );
   textLabel3.SetIsNumberEditor( false );
   textLabel3.SetNumberEditorRange( 0, 100 );
   textLabel3.SetNumberEditorInterval( 1 );
   textLabel3.SetNumberEditorUsesMouseWheel( false );
   textLabel3.SetHasCustomTextHoverColor( false );
   textLabel3.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel3.SetFont( "Arial", 14, false, false );

   textLabel4 = new VoltageLabel( "textLabel4", "textLabel4", this, "Vertical Speed" );
   AddComponent( textLabel4 );
   textLabel4.SetWantsMouseNotifications( false );
   textLabel4.SetPosition( 360, 160 );
   textLabel4.SetSize( 97, 30 );
   textLabel4.SetEditable( false, false );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel4.SetColor( new Color( 183, 183, 183, 255 ) );
   textLabel4.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel4.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel4.SetBorderSize( 1 );
   textLabel4.SetMultiLineEdit( false );
   textLabel4.SetIsNumberEditor( false );
   textLabel4.SetNumberEditorRange( 0, 100 );
   textLabel4.SetNumberEditorInterval( 1 );
   textLabel4.SetNumberEditorUsesMouseWheel( false );
   textLabel4.SetHasCustomTextHoverColor( false );
   textLabel4.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel4.SetFont( "Arial", 14, false, false );

   textLabel5 = new VoltageLabel( "textLabel5", "textLabel5", this, "Gravity" );
   AddComponent( textLabel5 );
   textLabel5.SetWantsMouseNotifications( false );
   textLabel5.SetPosition( 357, 203 );
   textLabel5.SetSize( 97, 30 );
   textLabel5.SetEditable( false, false );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel5.SetColor( new Color( 183, 183, 183, 255 ) );
   textLabel5.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel5.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel5.SetBorderSize( 1 );
   textLabel5.SetMultiLineEdit( false );
   textLabel5.SetIsNumberEditor( false );
   textLabel5.SetNumberEditorRange( 0, 100 );
   textLabel5.SetNumberEditorInterval( 1 );
   textLabel5.SetNumberEditorUsesMouseWheel( false );
   textLabel5.SetHasCustomTextHoverColor( false );
   textLabel5.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel5.SetFont( "Arial", 14, false, false );

   textLabel6 = new VoltageLabel( "textLabel6", "textLabel6", this, "Control Voltage Signals Corresponding To Ball Position" );
   AddComponent( textLabel6 );
   textLabel6.SetWantsMouseNotifications( false );
   textLabel6.SetPosition( 319, 306 );
   textLabel6.SetSize( 170, 54 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 183, 183, 183, 255 ) );
   textLabel6.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel6.SetBorderSize( 1 );
   textLabel6.SetMultiLineEdit( true );
   textLabel6.SetIsNumberEditor( false );
   textLabel6.SetNumberEditorRange( 0, 100 );
   textLabel6.SetNumberEditorInterval( 1 );
   textLabel6.SetNumberEditorUsesMouseWheel( false );
   textLabel6.SetHasCustomTextHoverColor( false );
   textLabel6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel6.SetFont( "Arial", 14, false, false );

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "T H E  B A L L" );
   AddComponent( textLabel2 );
   textLabel2.SetWantsMouseNotifications( false );
   textLabel2.SetPosition( 157, 12 );
   textLabel2.SetSize( 164, 30 );
   textLabel2.SetEditable( false, false );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel2.SetColor( new Color( 183, 183, 183, 255 ) );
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

   mKnobGravity = new VoltageKnob( "gravityK", "gravity", this, 0.0, 20, 0 );
   AddComponent( mKnobGravity );
   mKnobGravity.SetWantsMouseNotifications( false );
   mKnobGravity.SetPosition( 317, 202 );
   mKnobGravity.SetSize( 34, 34 );
   mKnobGravity.SetSkin( "JP-106 Gray" );
   mKnobGravity.SetRange( 0.0, 20, 0, false, 0 );
   mKnobGravity.SetKnobParams( 215, 145 );
   mKnobGravity.DisplayValueInPercent( false );
   mKnobGravity.SetKnobAdjustsRing( true );

   outputCvLeft = new VoltageAudioJack( "LeftTrigger", "LeftTrigger", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvLeft );
   outputCvLeft.SetWantsMouseNotifications( false );
   outputCvLeft.SetPosition( 14, 183 );
   outputCvLeft.SetSize( 25, 25 );
   outputCvLeft.SetSkin( "Jack Round Sky Ring" );

   outputCvRight = new VoltageAudioJack( "RightTrigger", "RightTrigger", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvRight );
   outputCvRight.SetWantsMouseNotifications( false );
   outputCvRight.SetPosition( 249, 184 );
   outputCvRight.SetSize( 25, 25 );
   outputCvRight.SetSkin( "Jack Round Sky Ring" );

   outputCvTop = new VoltageAudioJack( "TopTrigger", "TopTrigger", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvTop );
   outputCvTop.SetWantsMouseNotifications( false );
   outputCvTop.SetPosition( 131, 67 );
   outputCvTop.SetSize( 25, 25 );
   outputCvTop.SetSkin( "Jack Round Sky Ring" );

   outputCvBottom = new VoltageAudioJack( "outputJack21", "BottomTrigger", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvBottom );
   outputCvBottom.SetWantsMouseNotifications( false );
   outputCvBottom.SetPosition( 131, 301 );
   outputCvBottom.SetSize( 25, 25 );
   outputCvBottom.SetSkin( "Jack Round Sky Ring" );

   mKnobSpeedX = new VoltageKnob( "SpeedX", "Speed X", this, 0.0, 20, 0 );
   AddComponent( mKnobSpeedX );
   mKnobSpeedX.SetWantsMouseNotifications( false );
   mKnobSpeedX.SetPosition( 318, 113 );
   mKnobSpeedX.SetSize( 34, 34 );
   mKnobSpeedX.SetSkin( "JP-106 Gray" );
   mKnobSpeedX.SetRange( 0.0, 20, 0, false, 0 );
   mKnobSpeedX.SetKnobParams( 215, 145 );
   mKnobSpeedX.DisplayValueInPercent( false );
   mKnobSpeedX.SetKnobAdjustsRing( true );

   mKnobSpeedY = new VoltageKnob( "SpeedY", "gravity_2", this, 0.0, 20, 0 );
   AddComponent( mKnobSpeedY );
   mKnobSpeedY.SetWantsMouseNotifications( false );
   mKnobSpeedY.SetPosition( 317, 158 );
   mKnobSpeedY.SetSize( 34, 34 );
   mKnobSpeedY.SetSkin( "JP-106 Gray" );
   mKnobSpeedY.SetRange( 0.0, 20, 0, false, 0 );
   mKnobSpeedY.SetKnobParams( 215, 145 );
   mKnobSpeedY.DisplayValueInPercent( false );
   mKnobSpeedY.SetKnobAdjustsRing( true );

   textLabel7 = new VoltageLabel( "textLabel7", "textLabel7", this, "Friction" );
   AddComponent( textLabel7 );
   textLabel7.SetWantsMouseNotifications( false );
   textLabel7.SetPosition( 357, 244 );
   textLabel7.SetSize( 97, 30 );
   textLabel7.SetEditable( false, false );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel7.SetColor( new Color( 183, 183, 183, 255 ) );
   textLabel7.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel7.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel7.SetBorderSize( 1 );
   textLabel7.SetMultiLineEdit( false );
   textLabel7.SetIsNumberEditor( false );
   textLabel7.SetNumberEditorRange( 0, 100 );
   textLabel7.SetNumberEditorInterval( 1 );
   textLabel7.SetNumberEditorUsesMouseWheel( false );
   textLabel7.SetHasCustomTextHoverColor( false );
   textLabel7.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel7.SetFont( "Arial", 14, false, false );

   mKnobFriction = new VoltageKnob( "frictionK", "friction", this, 0.0, 20, 0 );
   AddComponent( mKnobFriction );
   mKnobFriction.SetWantsMouseNotifications( false );
   mKnobFriction.SetPosition( 317, 243 );
   mKnobFriction.SetSize( 34, 34 );
   mKnobFriction.SetSkin( "JP-106 Gray" );
   mKnobFriction.SetRange( 0.0, 20, 0, false, 0 );
   mKnobFriction.SetKnobParams( 215, 145 );
   mKnobFriction.DisplayValueInPercent( false );
   mKnobFriction.SetKnobAdjustsRing( true );

   outputCvRight_1 = new VoltageAudioJack( "RightTrigger_1", "RightTrigger_1", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvRight_1 );
   outputCvRight_1.SetWantsMouseNotifications( false );
   outputCvRight_1.SetPosition( 289, 117 );
   outputCvRight_1.SetSize( 25, 25 );
   outputCvRight_1.SetSkin( "Jack Round Sky Ring" );

   outputCvRight_2 = new VoltageAudioJack( "RightTrigger_2", "RightTrigger_2", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvRight_2 );
   outputCvRight_2.SetWantsMouseNotifications( false );
   outputCvRight_2.SetPosition( 289, 160 );
   outputCvRight_2.SetSize( 25, 25 );
   outputCvRight_2.SetSkin( "Jack Round Sky Ring" );

   outputCvRight_3 = new VoltageAudioJack( "RightTrigger_3", "RightTrigger_3", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvRight_3 );
   outputCvRight_3.SetWantsMouseNotifications( false );
   outputCvRight_3.SetPosition( 289, 204 );
   outputCvRight_3.SetSize( 25, 25 );
   outputCvRight_3.SetSkin( "Jack Round Sky Ring" );

   outputCvRight_4 = new VoltageAudioJack( "RightTrigger_4", "RightTrigger_4", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvRight_4 );
   outputCvRight_4.SetWantsMouseNotifications( false );
   outputCvRight_4.SetPosition( 289, 247 );
   outputCvRight_4.SetSize( 25, 25 );
   outputCvRight_4.SetSkin( "Jack Round Sky Ring" );

   mBallRetrigger = new VoltageAudioJack( "mBallRetrigger", "Ball Position Retrigger", this, JackType.JackType_AudioInput );
   AddComponent( mBallRetrigger );
   mBallRetrigger.SetWantsMouseNotifications( false );
   mBallRetrigger.SetPosition( 395, 64 );
   mBallRetrigger.SetSize( 25, 25 );
   mBallRetrigger.SetSkin( "Jack Round Sky Ring" );



   canBeBypassed = false;
   SetSkin( "6b0b26914b5948b48967c69bfffc080a" );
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
   
   StartGuiUpdateTimer(25);
   
   nX = xyPointer.GetX();
   nY = xyPointer.GetY();

   ballS = xyPointer.GetWidth();

   speedX0 = (int)mKnobSpeedX.GetValue();
   speedY0 = (int)mKnobSpeedY.GetValue();
   
   speedX = speedX0;
   speedY = speedY0;
   
   gravity = (int)mKnobGravity.GetValue();
   
   friction = (int)mKnobGravity.GetValue();

   padXStart = rectangle0.GetX();
   padYStart = rectangle0.GetY();

   padXEnd = padXStart + rectangle0.GetWidth();
   padYEnd = padYStart + rectangle0.GetHeight();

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
         if(component == mKnobSpeedX)
         {
            
            speedX0 = (int)doubleValue;
            
            
            if(speedX <= 0)
            {
               speedX = (-1) * speedX0;
            }
            else
            {
               speedX = speedX0;
            }
            
         
         }
         
         if(component == mKnobSpeedY)
         {
         
            speedY0 = (int)doubleValue;
         
            if(speedY <= 0)
            {
               speedY = (-1) * speedY0;
            }
            else
            {
               speedY = speedY0;
            }
         }
      
      
      
      
         if(component == mKnobGravity)
         {
            gravity = (int)doubleValue;
         }
         
         if(component == mKnobFriction)
         {
            friction = (int)doubleValue;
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
      }
      break;
   
      case Jack_Disconnected:   // All cables have been disconnected from this jack
      {
      }
      break;
   
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         xyPointer.SetPosition(nX, nY);
         nX = nX + speedX;
         nY = nY + speedY;
         
         
         
         if(nX <= padXStart) 
         {
            nX = padXStart;
            speedX = speedX * (-1);
            padLeft = true;
         }
         
         if(nY <= padYStart) 
         {
            nY = padYStart;
            speedY = speedY * (-1);
            padTop = true;
            
         }
         
         if(nX >= padXEnd - ballS) 
         {
            nX = padXEnd - ballS;
            speedX = speedX * (-1);
            padRight = true;
            
         }
         
         if(nY >= padYEnd - ballS) 
         {
            nY = padYEnd - ballS;
            speedY = speedY * (-1);
            padBottom = true;
         }
         
         speedX -= friction;
         speedY += (gravity + friction);
         
         
      }
      break;
   
      case Object_MouseMove:   // called when mouse is over an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         /*
         if(component == rectangle0)
         {
            inXYRect = true;
         }
         
         if(component == xyPointer)
         {
            inPointer = true;
         }
         
         if(xyMousePressed == true && inXYRect == true)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
            
            xyPointer.SetPosition(nX + 56 - 7, nY + 96 - 7);
            mVolX = ((double)nX / 144.f) * 5.f;
            mVolY = ((double)nY / 144.f) * 5.f;
            
            
            
         }
         
         if(xyMousePressed == true && inPointer == true)
         {
            nX = xyPointer.GetX() - 55 + x;
            nY = xyPointer.GetY() - 96 + y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
         
            xyPointer.SetPosition(nX + 55 - 7, nY + 96 - 7);
            mVolX = ((double)nX / 144.f) * 5.f;
            mVolY = ((double)nY / 144.f) * 5.f;
            
         }
         */
         
         
      }
      break;
   
      case Object_MouseLeave:  // called when mouse leaves an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         /*
         if(component == rectangle0) 
         {
            inXYRect = false;
            xyMousePressed = false;
           
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
            
         }
         
         if(component == xyPointer)
         {
            inPointer = false;
            xyMousePressed = false;
            
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
            
            
         }*/
         
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         /*
         if(component == rectangle0)
         {
            nX = x;
            nY = y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
            
            xyPointer.SetPosition(nX + 56 - 7, nY + 96 - 7);
            mVolX = ((double)nX / 144.f) * 5.f;
            mVolY = ((double)nY / 144.f) * 5.f;
            
            xyMousePressed = true;
            
         }
         
         if(component == xyPointer)
         {
            nX = xyPointer.GetX() - 55 + x;
            nY = xyPointer.GetY() - 96 + y;
         
            if(nX <= 0) nX = 0;
            if(nY <= 0) nY = 0;
            if(nX >= 144) nX = 144;
            if(nY >= 144) nY = 144;
      
            xyPointer.SetPosition(nX + 55 - 7, nY + 96 - 7);
            mVolX = ((double)nX / 144.f) * 5.f;
            mVolY = ((double)nY / 144.f) * 5.f;
            
            xyMousePressed = true;
            
         }*/
         
         
      
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         //xyMousePressed = false; 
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
   //outputCvX.SetValue(((nX - padXStart) / (padXEnd - padXStart)) * 5.f);
   //outputCvY.SetValue(((nY - padYStart) / (padYEnd - padYStart)) * 5.f);
   
   if(mBallRetrigger.IsConnected())
   {
   
      if (mBallRetrigger.GetValue() > 0.0)
      {
         nX = padXStart + rectangle0.GetWidth() / 2 - ballS / 2;
         nY = padYStart + rectangle0.GetHeight() / 2 - ballS / 2;
      }
      
   }
   
   if(outputCvX.IsConnected())
   {
      cvX.SetValue((double)nX);
      outputCvX.SetValue(((cvX.GetValue() - (double)padXStart) / ((double)padXEnd - (double)padXStart)) * 5.f);
   }
   
   
   if(outputCvY.IsConnected())
   {
      cvY.SetValue((double)nY);
      outputCvY.SetValue(((cvY.GetValue() - (double)padYStart) / ((double)padYEnd - (double)padYStart)) * 5.f);
   }
   
   if(outputCvLeft.IsConnected())
   {
      if(padLeft == true)
      {
         outputCvLeft.SetValue(5.f);
         padLeft = false;
      }
      else outputCvLeft.SetValue(0.f);
      
   }
   
   if(outputCvRight.IsConnected())
   {
      if(padRight == true)
      {
         outputCvRight.SetValue(5.f);
         padRight = false;
      }
      else outputCvRight.SetValue(0.f);
      
   }
   
   if(outputCvTop.IsConnected())
   {
      if(padTop == true)
      {
         outputCvTop.SetValue(5.f);
         padTop = false;
      }
      else outputCvTop.SetValue(0.f);
      
   }
   
   if(outputCvBottom.IsConnected())
   {
      if(padBottom == true)
      {
         outputCvBottom.SetValue(5.f);
         padBottom = false;
      }
      else outputCvBottom.SetValue(0.f);
      
   }
   
   
   
   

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
private VoltageAudioJack mBallRetrigger;
private VoltageAudioJack outputCvRight_4;
private VoltageAudioJack outputCvRight_3;
private VoltageAudioJack outputCvRight_2;
private VoltageAudioJack outputCvRight_1;
private VoltageKnob mKnobFriction;
private VoltageLabel textLabel7;
private VoltageKnob mKnobSpeedY;
private VoltageKnob mKnobSpeedX;
private VoltageAudioJack outputCvBottom;
private VoltageAudioJack outputCvTop;
private VoltageAudioJack outputCvRight;
private VoltageAudioJack outputCvLeft;
private VoltageKnob mKnobGravity;
private VoltageLabel textLabel2;
private VoltageLabel textLabel6;
private VoltageLabel textLabel5;
private VoltageLabel textLabel4;
private VoltageLabel textLabel3;
private VoltageLabel textLabel1;
private VoltageAudioJack outputCvY;
private VoltageEllipse xyPointer;
private VoltageAudioJack outputCvX;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here
boolean xyMousePressed = false;
boolean inXYRect = false;
boolean inPointer = false;

boolean padLeft = false;
boolean padRight = false;
boolean padTop = false;
boolean padBottom = false;

int nX;
int nY;

int ballS;

int speedX0;
int speedY0;

int speedX;
int speedY;

int gravity;

int friction;

int padXStart;
int padYStart;

int padXEnd;
int padYEnd;

SmoothValue cvX = new SmoothValue();
SmoothValue cvY = new SmoothValue();





//[/user-code-and-variables]
}

 