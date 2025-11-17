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

import java.lang.Math.*;

//[/user-imports]


public class MyModule extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public MyModule( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "My Module", ModuleType.ModuleType_Utility, 3.4 );


   mCvInputL = new VoltageAudioJack( "inputJack1", "inputJack1", this, JackType.JackType_AudioInput );
   AddComponent( mCvInputL );
   mCvInputL.SetWantsMouseNotifications( false );
   mCvInputL.SetPosition( 3, 318 );
   mCvInputL.SetSize( 37, 37 );
   mCvInputL.SetSkin( "Jack Straight" );

   mCvOutputL = new VoltageAudioJack( "outputJack1", "outputJack1", this, JackType.JackType_AudioOutput );
   AddComponent( mCvOutputL );
   mCvOutputL.SetWantsMouseNotifications( false );
   mCvOutputL.SetPosition( 207, 323 );
   mCvOutputL.SetSize( 37, 37 );
   mCvOutputL.SetSkin( "Jack Straight" );

   mKnobT = new VoltageKnob( "knob1", "Treshold", this, -60, 0.0, 0.0 );
   AddComponent( mKnobT );
   mKnobT.SetWantsMouseNotifications( false );
   mKnobT.SetPosition( 20, 197 );
   mKnobT.SetSize( 27, 27 );
   mKnobT.SetSkin( "JP-106 Gray" );
   mKnobT.SetRange( -60, 0.0, 0.0, false, 0 );
   mKnobT.SetKnobParams( 215, 145 );
   mKnobT.DisplayValueInPercent( false );
   mKnobT.SetKnobAdjustsRing( true );

   mKnobRatio = new VoltageKnob( "knob2", "Ratio", this, 1, 80, 8.0 );
   AddComponent( mKnobRatio );
   mKnobRatio.SetWantsMouseNotifications( false );
   mKnobRatio.SetPosition( 67, 197 );
   mKnobRatio.SetSize( 27, 27 );
   mKnobRatio.SetSkin( "JP-106 Gray" );
   mKnobRatio.SetRange( 1, 80, 8.0, false, 0 );
   mKnobRatio.SetKnobParams( 215, 145 );
   mKnobRatio.DisplayValueInPercent( false );
   mKnobRatio.SetKnobAdjustsRing( true );

   mKnobAttack = new VoltageKnob( "knob3", "Attack", this, 1, 60, 20 );
   AddComponent( mKnobAttack );
   mKnobAttack.SetWantsMouseNotifications( false );
   mKnobAttack.SetPosition( 111, 197 );
   mKnobAttack.SetSize( 27, 27 );
   mKnobAttack.SetSkin( "JP-106 Gray" );
   mKnobAttack.SetRange( 1, 60, 20, false, 0 );
   mKnobAttack.SetKnobParams( 215, 145 );
   mKnobAttack.DisplayValueInPercent( false );
   mKnobAttack.SetKnobAdjustsRing( true );

   mKnobRelease = new VoltageKnob( "knob4", "Release", this, 5, 300, 50 );
   AddComponent( mKnobRelease );
   mKnobRelease.SetWantsMouseNotifications( false );
   mKnobRelease.SetPosition( 151, 196 );
   mKnobRelease.SetSize( 27, 27 );
   mKnobRelease.SetSkin( "JP-106 Gray" );
   mKnobRelease.SetRange( 5, 300, 50, false, 0 );
   mKnobRelease.SetKnobParams( 215, 145 );
   mKnobRelease.DisplayValueInPercent( false );
   mKnobRelease.SetKnobAdjustsRing( true );

   mKnobGain = new VoltageKnob( "knob5", "MakeUp Gain", this, 5, 300, 50 );
   AddComponent( mKnobGain );
   mKnobGain.SetWantsMouseNotifications( false );
   mKnobGain.SetPosition( 191, 195 );
   mKnobGain.SetSize( 27, 27 );
   mKnobGain.SetSkin( "JP-106 Gray" );
   mKnobGain.SetRange( 5, 300, 50, false, 0 );
   mKnobGain.SetKnobParams( 215, 145 );
   mKnobGain.DisplayValueInPercent( false );
   mKnobGain.SetKnobAdjustsRing( true );



   canBeBypassed = false;
   SetSkin( "5a3dbb07a12f418785fa0bb031af54a9" );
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
   mT = mKnobT.GetValue();
   mRatio = mKnobRatio.GetValue();
   mTauA = mKnobAttack.GetValue();
   mTauR = mKnobRelease.GetValue();
   
   prev0 = 0;
   prev1 = 10^(-6);
   nl = 1.5; 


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
         if(component == mKnobT) mT = doubleValue;
         if(component == mKnobRatio) mRatio = doubleValue;
         if(component == mKnobAttack) mTauA = doubleValue;
         if(component == mKnobRelease) mTauR = doubleValue;
         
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
      }
      break;
   
      case Object_MouseMove:   // called when mouse is over an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_MouseLeave:  // called when mouse leaves an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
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
   
      case Object_LeftButtonDoubleClick: // called when user left-button double-clicks on an object that receives mouse notifications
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
   
      case Variation_Loading_Start:    // sent when a variation is about to load
      {
      }
      break;
   
      case Variation_Loading_Finish:   // sent when a variation has just finished loading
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
   
      case VariationListChanged:   // sent when a variation gets added, deleted, or renamed, or the variations list gets reordered
      {
      }
      break;
   
      case Key_Press:     // sent when module has keyboard focus and a key is pressed; object is a VoltageKeyPressInfo object
      {
      }
      break;
   
      case Reset:    // sent when the module has been reset to default settings
      {
      }
      break;
   
      case Keyboard_NoteOn:   // sent when a note has been pressed on a VoltageKeyboard object. longValue is the note value ( 0-127 )
      {
      }
      break;
   
      case Keyboard_NoteOff:   // sent when a note has been released on a VoltageKeyboard object. longValue is the note value ( 0-127 )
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
   
   if(mCvInputL.IsConnected())
   {
      double x0 = mCvInputL.GetValue();
   
      double yL0 = Math.max(Math.abs(x0), Math.pow(10, (-6)));
      double xdB0 = yL0;
      double ydB0 = 20 * Math.log10(xdB0);
      double xG0 = ydB0;
      double yG0 = 0.0;
      
      double slope = 1.0/mRatio -1;
      double overshoot0 = xG0 - mT;
      
      if(overshoot0 <= mW/2.0)
      {
         yG0 = xG0;
      }
      
      if(overshoot0 > (-1.0)*mW/2.0 && (overshoot0 < mW/2.0))
      {
         yG0 = xG0 + slope * (Math.pow((overshoot0 + mW/2.0), 2) / (2.0*mW));
      }
      
      
      
      if(overshoot0 >= mW/2.0)
      {
         yG0 = xG0 + slope * overshoot0;
      }
      
      double xT0 = yG0 - xG0;
      
      double alfaA = Math.exp((-1.0)/(mTauA * Values.SampleRate / 1000.f));
      double alfaR = Math.exp((-1.0)/(mTauR * Values.SampleRate / 1000.f));
      
      double yT0 = xT0;
      
      if(xT0 > prev0)
      {
         yT0 = alfaR * prev0 + (1.0 - alfaR) * xT0;
      }
      else yT0 = alfaA * prev0 + (1.0 - alfaA) * xT0;
      
      double cdB0 = mG + yT0;
      double gain0 = Math.pow(10, cdB0/20);
      
      if(mCvOutputL.IsConnected())
      {
         mCvOutputL.SetValue(gain0 * mCvInputL.GetValue());
      }
      
      prev0 = yT0;
      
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
private VoltageKnob mKnobGain;
private VoltageKnob mKnobRelease;
private VoltageKnob mKnobAttack;
private VoltageKnob mKnobRatio;
private VoltageKnob mKnobT;
private VoltageAudioJack mCvOutputL;
private VoltageAudioJack mCvInputL;


//[user-code-and-variables]    Add your own variables and functions here
double mT = -50.0; // treshold
double mRatio = 25.0; // ratio
double mTauA = 10.0; // attack time
double mTauR = 50.0; // release time
double mW = 0.0; // knee width
double mG = 0.0; // make up gain

double prev0 = 0.0;
double prev1 = 10^(-6);
double nl = 1.5; 




//[/user-code-and-variables]
}

 