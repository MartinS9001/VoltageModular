package com.mycompany.newmodule;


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
   super( moduleID, voltageObjects, "The Ball", ModuleType.ModuleType_Sequencers, 4.6 );


   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( true );
   rectangle0.SetPosition( 56, 109 );
   rectangle0.SetSize( 144, 144 );
   rectangle0.SetRectangleColor( new Color( 16, 16, 16, 0 ) );
   rectangle0.SetBorderColor( new Color( 3, 53, 85, 255 ) );
   rectangle0.SetBorderSize( 3 );
   rectangle0.SetCornerSize( 0 );

   outputCvX = new VoltageAudioJack( "outputJack1", "outputJack1", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvX );
   outputCvX.SetWantsMouseNotifications( false );
   outputCvX.SetPosition( 37, 285 );
   outputCvX.SetSize( 37, 37 );
   outputCvX.SetSkin( "Jack Straight" );

   xyPointer = new VoltageEllipse( "ellipse2", "ellipse2", this );
   AddComponent( xyPointer );
   xyPointer.SetWantsMouseNotifications( true );
   xyPointer.SetPosition( 106, 170 );
   xyPointer.SetSize( 15, 15 );
   xyPointer.SetEllipseColor( new Color( 3, 53, 85, 255 ) );
   xyPointer.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   xyPointer.SetBorderSize( 0 );

   outputCvY = new VoltageAudioJack( "outputJack3", "outputJack3", this, JackType.JackType_AudioOutput );
   AddComponent( outputCvY );
   outputCvY.SetWantsMouseNotifications( false );
   outputCvY.SetPosition( 180, 283 );
   outputCvY.SetSize( 37, 37 );
   outputCvY.SetSkin( "Jack Straight" );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "WIERD SH*T" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 83, 12 );
   textLabel1.SetSize( 80, 30 );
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

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "T H E  B A L L" );
   AddComponent( textLabel2 );
   textLabel2.SetWantsMouseNotifications( false );
   textLabel2.SetPosition( 44, 44 );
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

   mKnobSpeedY = new VoltageSlider( "slider1", "slider1", this, false, 0, 10, 1, 10 );
   AddComponent( mKnobSpeedY );
   mKnobSpeedY.SetWantsMouseNotifications( false );
   mKnobSpeedY.SetPosition( 57, 91 );
   mKnobSpeedY.SetSize( 144, 17 );
   mKnobSpeedY.SetSkin( "Straight Black Plain Horizontal" );
   mKnobSpeedY.DisplayValueInPercent( true );
   mKnobSpeedY.SetTrackSize( 17 );
   mKnobSpeedY.SetSliderSize( 5, 5 );

   mKnobSpeedX = new VoltageSlider( "slider2", "slider2", this, true, 0, 10, 1, 10 );
   AddComponent( mKnobSpeedX );
   mKnobSpeedX.SetWantsMouseNotifications( false );
   mKnobSpeedX.SetPosition( 34, 110 );
   mKnobSpeedX.SetSize( 17, 144 );
   mKnobSpeedX.SetSkin( "Straight Black Plain" );
   mKnobSpeedX.DisplayValueInPercent( true );
   mKnobSpeedX.SetTrackSize( 17 );
   mKnobSpeedX.SetSliderSize( 5, 5 );

   mKnobGravity = new VoltageKnob( "gravityK", "gravity", this, 0.0, 20, 0 );
   AddComponent( mKnobGravity );
   mKnobGravity.SetWantsMouseNotifications( false );
   mKnobGravity.SetPosition( 261, 134 );
   mKnobGravity.SetSize( 27, 27 );
   mKnobGravity.SetSkin( "Plastic White" );
   mKnobGravity.SetRange( 0.0, 20, 0, false, 0 );
   mKnobGravity.SetKnobParams( 215, 145 );
   mKnobGravity.DisplayValueInPercent( false );
   mKnobGravity.SetKnobAdjustsRing( true );



   canBeBypassed = false;
   SetSkin( "570de838df8c4f40a20a91d84e3e414a" );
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

   speedX = (int)mKnobSpeedX.GetValue();
   speedY = (int)mKnobSpeedY.GetValue();
   
   gravity = (int)mKnobGravity.GetValue();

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
         if(component == mKnobGravity)
         {
            gravity = (int)doubleValue;
         }
         
      }
      break;
   
      case Slider_Changed:   // doubleValue is the new slider value
      {
         if(component == mKnobSpeedX)
         {
            if(speedX <= 0)
            {
               speedX = (-1) * (int)doubleValue;
            }
            else
            {
               speedX = (int)doubleValue;
            }
            
         
         }
         
         if(component == mKnobSpeedY)
         {
            if(speedY <= 0)
            {
               speedY = (-1) * (int)doubleValue;
            }
            else
            {
               speedY = (int)doubleValue;
            }
         }
         
         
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
         nY = nY + speedY + gravity;
         
         if(nX <= padXStart) 
         {
            nX = padXStart;
            speedX = speedX * (-1);
         }
         
         if(nY <= padYStart) 
         {
            nY = padYStart;
            speedY = speedY * (-1);
         }
         
         if(nX >= padXEnd - ballS) 
         {
            nX = padXEnd - ballS;
            speedX = speedX * (-1);
         }
         
         if(nY >= padYEnd - ballS) 
         {
            nY = padYEnd - ballS;
            speedY = speedY * (-1);
         }
         
         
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
private VoltageKnob mKnobGravity;
private VoltageSlider mKnobSpeedX;
private VoltageSlider mKnobSpeedY;
private VoltageLabel textLabel2;
private VoltageLabel textLabel1;
private VoltageAudioJack outputCvY;
private VoltageEllipse xyPointer;
private VoltageAudioJack outputCvX;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here
boolean xyMousePressed = false;
boolean inXYRect = false;
boolean inPointer = false;

int nX;
int nY;

int ballS;

int speedX;
int speedY;

int gravity;

int padXStart;
int padYStart;

int padXEnd;
int padYEnd;

SmoothValue cvX = new SmoothValue();
SmoothValue cvY = new SmoothValue();


//[/user-code-and-variables]
}

 