package com.hypeaudio.perlinosc;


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


public class PerlinNoise extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public PerlinNoise( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Perlin Noise", ModuleType.ModuleType_Source, 2.4 );


   mOutputNoise1 = new VoltageAudioJack( "mOutputNoise1", "Output Noise 1", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise1 );
   mOutputNoise1.SetWantsMouseNotifications( false );
   mOutputNoise1.SetPosition( 18, 108 );
   mOutputNoise1.SetSize( 25, 25 );
   mOutputNoise1.SetSkin( "Jack Round 25px" );

   mOutputNoise2 = new VoltageAudioJack( "mOutputNoise2", "Output Noise 2", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise2 );
   mOutputNoise2.SetWantsMouseNotifications( false );
   mOutputNoise2.SetPosition( 18, 158 );
   mOutputNoise2.SetSize( 25, 25 );
   mOutputNoise2.SetSkin( "Jack Round 25px" );

   mOutputNoise3 = new VoltageAudioJack( "mOutputNoise3", "Output Noise 3", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise3 );
   mOutputNoise3.SetWantsMouseNotifications( false );
   mOutputNoise3.SetPosition( 18, 208 );
   mOutputNoise3.SetSize( 25, 25 );
   mOutputNoise3.SetSkin( "Jack Round 25px" );

   mOutputNoise4 = new VoltageAudioJack( "mOutputNoise4", "Output Noise 4", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise4 );
   mOutputNoise4.SetWantsMouseNotifications( false );
   mOutputNoise4.SetPosition( 18, 258 );
   mOutputNoise4.SetSize( 25, 25 );
   mOutputNoise4.SetSkin( "Jack Round 25px" );

   mOutputNoise5 = new VoltageAudioJack( "mOutputNoise5", "Output Noise 5", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise5 );
   mOutputNoise5.SetWantsMouseNotifications( false );
   mOutputNoise5.SetPosition( 18, 308 );
   mOutputNoise5.SetSize( 25, 25 );
   mOutputNoise5.SetSkin( "Jack Round 25px" );

   mKnobNoise1Frequency = new VoltageKnob( "mKnobNoise1Frequency", "Persistence 1", this, 0.01, 0.5, 0.25 );
   AddComponent( mKnobNoise1Frequency );
   mKnobNoise1Frequency.SetWantsMouseNotifications( false );
   mKnobNoise1Frequency.SetPosition( 70, 108 );
   mKnobNoise1Frequency.SetSize( 27, 27 );
   mKnobNoise1Frequency.SetSkin( "Plastic Black" );
   mKnobNoise1Frequency.SetRange( 0.01, 0.5, 0.25, false, 0 );
   mKnobNoise1Frequency.SetKnobParams( 215, 145 );
   mKnobNoise1Frequency.DisplayValueInPercent( false );
   mKnobNoise1Frequency.SetKnobAdjustsRing( true );

   mKnobNoise1Octaves = new VoltageKnob( "mKnobNoise1Octaves", "Octaves 1", this, 4, 24, 4 );
   AddComponent( mKnobNoise1Octaves );
   mKnobNoise1Octaves.SetWantsMouseNotifications( false );
   mKnobNoise1Octaves.SetPosition( 44, 86 );
   mKnobNoise1Octaves.SetSize( 27, 27 );
   mKnobNoise1Octaves.SetSkin( "Plastic Black" );
   mKnobNoise1Octaves.SetRange( 4, 24, 4, false, 21 );
   mKnobNoise1Octaves.SetKnobParams( 215, 145 );
   mKnobNoise1Octaves.DisplayValueInPercent( false );
   mKnobNoise1Octaves.SetKnobAdjustsRing( true );

   mKnobNoise2Frequency = new VoltageKnob( "mKnobNoise2Frequency", "Persistence 2", this, 0.01, 0.5, 0.25 );
   AddComponent( mKnobNoise2Frequency );
   mKnobNoise2Frequency.SetWantsMouseNotifications( false );
   mKnobNoise2Frequency.SetPosition( 70, 158 );
   mKnobNoise2Frequency.SetSize( 27, 27 );
   mKnobNoise2Frequency.SetSkin( "Plastic Black" );
   mKnobNoise2Frequency.SetRange( 0.01, 0.5, 0.25, false, 0 );
   mKnobNoise2Frequency.SetKnobParams( 215, 145 );
   mKnobNoise2Frequency.DisplayValueInPercent( false );
   mKnobNoise2Frequency.SetKnobAdjustsRing( true );

   mKnobNoise2Octaves = new VoltageKnob( "mKnobNoise2Octaves", "Octaves 2", this, 4, 24, 4 );
   AddComponent( mKnobNoise2Octaves );
   mKnobNoise2Octaves.SetWantsMouseNotifications( false );
   mKnobNoise2Octaves.SetPosition( 44, 136 );
   mKnobNoise2Octaves.SetSize( 27, 27 );
   mKnobNoise2Octaves.SetSkin( "Plastic Black" );
   mKnobNoise2Octaves.SetRange( 4, 24, 4, false, 21 );
   mKnobNoise2Octaves.SetKnobParams( 215, 145 );
   mKnobNoise2Octaves.DisplayValueInPercent( false );
   mKnobNoise2Octaves.SetKnobAdjustsRing( true );

   mKnobNoise3Frequency = new VoltageKnob( "mKnobNoise3Frequency", "Persistence 3", this, 0.01, 0.5, 0.25 );
   AddComponent( mKnobNoise3Frequency );
   mKnobNoise3Frequency.SetWantsMouseNotifications( false );
   mKnobNoise3Frequency.SetPosition( 70, 208 );
   mKnobNoise3Frequency.SetSize( 27, 27 );
   mKnobNoise3Frequency.SetSkin( "Plastic Black" );
   mKnobNoise3Frequency.SetRange( 0.01, 0.5, 0.25, false, 0 );
   mKnobNoise3Frequency.SetKnobParams( 215, 145 );
   mKnobNoise3Frequency.DisplayValueInPercent( false );
   mKnobNoise3Frequency.SetKnobAdjustsRing( true );

   mKnobNoise3Octaves = new VoltageKnob( "mKnobNoise3Octaves", "Octaves 3", this, 4, 24, 4 );
   AddComponent( mKnobNoise3Octaves );
   mKnobNoise3Octaves.SetWantsMouseNotifications( false );
   mKnobNoise3Octaves.SetPosition( 44, 186 );
   mKnobNoise3Octaves.SetSize( 27, 27 );
   mKnobNoise3Octaves.SetSkin( "Plastic Black" );
   mKnobNoise3Octaves.SetRange( 4, 24, 4, false, 21 );
   mKnobNoise3Octaves.SetKnobParams( 215, 145 );
   mKnobNoise3Octaves.DisplayValueInPercent( false );
   mKnobNoise3Octaves.SetKnobAdjustsRing( true );

   mKnobNoise4Frequency = new VoltageKnob( "mKnobNoise4Frequency", "Persistence 4", this, 0.01, 0.5, 0.25 );
   AddComponent( mKnobNoise4Frequency );
   mKnobNoise4Frequency.SetWantsMouseNotifications( false );
   mKnobNoise4Frequency.SetPosition( 70, 258 );
   mKnobNoise4Frequency.SetSize( 27, 27 );
   mKnobNoise4Frequency.SetSkin( "Plastic Black" );
   mKnobNoise4Frequency.SetRange( 0.01, 0.5, 0.25, false, 0 );
   mKnobNoise4Frequency.SetKnobParams( 215, 145 );
   mKnobNoise4Frequency.DisplayValueInPercent( false );
   mKnobNoise4Frequency.SetKnobAdjustsRing( true );

   mKnobNoise4Octaves = new VoltageKnob( "mKnobNoise4Octaves", "Octaves 4", this, 4, 24, 4 );
   AddComponent( mKnobNoise4Octaves );
   mKnobNoise4Octaves.SetWantsMouseNotifications( false );
   mKnobNoise4Octaves.SetPosition( 44, 236 );
   mKnobNoise4Octaves.SetSize( 27, 27 );
   mKnobNoise4Octaves.SetSkin( "Plastic Black" );
   mKnobNoise4Octaves.SetRange( 4, 24, 4, false, 21 );
   mKnobNoise4Octaves.SetKnobParams( 215, 145 );
   mKnobNoise4Octaves.DisplayValueInPercent( false );
   mKnobNoise4Octaves.SetKnobAdjustsRing( true );

   mKnobNoise5Frequency = new VoltageKnob( "mKnobNoise5Frequency", "Persistence 5", this, 0.01, 0.5, 0.25 );
   AddComponent( mKnobNoise5Frequency );
   mKnobNoise5Frequency.SetWantsMouseNotifications( false );
   mKnobNoise5Frequency.SetPosition( 70, 308 );
   mKnobNoise5Frequency.SetSize( 27, 27 );
   mKnobNoise5Frequency.SetSkin( "Plastic Black" );
   mKnobNoise5Frequency.SetRange( 0.01, 0.5, 0.25, false, 0 );
   mKnobNoise5Frequency.SetKnobParams( 215, 145 );
   mKnobNoise5Frequency.DisplayValueInPercent( false );
   mKnobNoise5Frequency.SetKnobAdjustsRing( true );

   mKnobNoise5Octaves = new VoltageKnob( "mKnobNoise5Octaves", "Octaves 5", this, 4, 24, 4 );
   AddComponent( mKnobNoise5Octaves );
   mKnobNoise5Octaves.SetWantsMouseNotifications( false );
   mKnobNoise5Octaves.SetPosition( 44, 286 );
   mKnobNoise5Octaves.SetSize( 27, 27 );
   mKnobNoise5Octaves.SetSkin( "Plastic Black" );
   mKnobNoise5Octaves.SetRange( 4, 24, 4, false, 21 );
   mKnobNoise5Octaves.SetKnobParams( 215, 145 );
   mKnobNoise5Octaves.DisplayValueInPercent( false );
   mKnobNoise5Octaves.SetKnobAdjustsRing( true );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "P E R L I N N O I S E" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 48, 26 );
   textLabel1.SetSize( 80, 30 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 144, 142, 142, 255 ) );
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

   textLabel4 = new VoltageLabel( "textLabel4", "textLabel4", this, "WIERD SH*T" );
   AddComponent( textLabel4 );
   textLabel4.SetWantsMouseNotifications( false );
   textLabel4.SetPosition( 48, 0 );
   textLabel4.SetSize( 80, 24 );
   textLabel4.SetEditable( false, false );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel4.SetColor( new Color( 144, 142, 142, 255 ) );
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

   textLabel2 = new VoltageLabel( "textLabel2", "Octaves Knobs", this, "Oct" );
   AddComponent( textLabel2 );
   textLabel2.SetWantsMouseNotifications( false );
   textLabel2.SetPosition( 44, 67 );
   textLabel2.SetSize( 27, 16 );
   textLabel2.SetEditable( false, false );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel2.SetColor( new Color( 144, 142, 142, 255 ) );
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
   textLabel2.SetFont( "Arial", 14, false, false );

   textLabel3 = new VoltageLabel( "textLabel3", "Persistance Knobs", this, "Per" );
   AddComponent( textLabel3 );
   textLabel3.SetWantsMouseNotifications( false );
   textLabel3.SetPosition( 71, 90 );
   textLabel3.SetSize( 27, 16 );
   textLabel3.SetEditable( false, false );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel3.SetColor( new Color( 144, 142, 142, 255 ) );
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

   textLabel6 = new VoltageLabel( "textLabel6", "Persistence CV Inputs", this, "Per CV" );
   AddComponent( textLabel6 );
   textLabel6.SetWantsMouseNotifications( false );
   textLabel6.SetPosition( 113, 90 );
   textLabel6.SetSize( 40, 16 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 144, 142, 142, 255 ) );
   textLabel6.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel6.SetBorderSize( 1 );
   textLabel6.SetMultiLineEdit( false );
   textLabel6.SetIsNumberEditor( false );
   textLabel6.SetNumberEditorRange( 0, 100 );
   textLabel6.SetNumberEditorInterval( 1 );
   textLabel6.SetNumberEditorUsesMouseWheel( false );
   textLabel6.SetHasCustomTextHoverColor( false );
   textLabel6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel6.SetFont( "Arial", 14, false, false );

   mPerCV1 = new VoltageAudioJack( "mPerCV1", "Persistence CV 1", this, JackType.JackType_AudioInput );
   AddComponent( mPerCV1 );
   mPerCV1.SetWantsMouseNotifications( false );
   mPerCV1.SetPosition( 117, 108 );
   mPerCV1.SetSize( 25, 25 );
   mPerCV1.SetSkin( "Jack Round 25px" );

   mPerCV2 = new VoltageAudioJack( "mPerCV2", "Persistence CV 2", this, JackType.JackType_AudioInput );
   AddComponent( mPerCV2 );
   mPerCV2.SetWantsMouseNotifications( false );
   mPerCV2.SetPosition( 117, 158 );
   mPerCV2.SetSize( 25, 25 );
   mPerCV2.SetSkin( "Jack Round 25px" );

   mPerCV3 = new VoltageAudioJack( "mPerCV3", "Persistence CV 3", this, JackType.JackType_AudioInput );
   AddComponent( mPerCV3 );
   mPerCV3.SetWantsMouseNotifications( false );
   mPerCV3.SetPosition( 117, 208 );
   mPerCV3.SetSize( 25, 25 );
   mPerCV3.SetSkin( "Jack Round 25px" );

   mPerCV4 = new VoltageAudioJack( "mPerCV4", "Persistence CV 4", this, JackType.JackType_AudioInput );
   AddComponent( mPerCV4 );
   mPerCV4.SetWantsMouseNotifications( false );
   mPerCV4.SetPosition( 117, 258 );
   mPerCV4.SetSize( 25, 25 );
   mPerCV4.SetSkin( "Jack Round 25px" );

   mPerCV5 = new VoltageAudioJack( "mPerCV5", "Persistence CV 5", this, JackType.JackType_AudioInput );
   AddComponent( mPerCV5 );
   mPerCV5.SetWantsMouseNotifications( false );
   mPerCV5.SetPosition( 117, 308 );
   mPerCV5.SetSize( 25, 25 );
   mPerCV5.SetSkin( "Jack Round 25px" );

   mOptSwitch = new VoltageSwitch( "mOptSwitch", "Optimization Switch", this, 0 );
   AddComponent( mOptSwitch );
   mOptSwitch.SetWantsMouseNotifications( false );
   mOptSwitch.SetPosition( 100, 332 );
   mOptSwitch.SetSize( 12, 21 );
   mOptSwitch.SetSkin( "2-State Slide" );



   canBeBypassed = false;
   SetSkin( "5e22817233ac475c9e6f765eaf917273" );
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
   
   mNoise1.setOctaves((int)mKnobNoise1Octaves.GetValue());
   mNoise2.setOctaves((int)mKnobNoise2Octaves.GetValue());
   mNoise3.setOctaves((int)mKnobNoise3Octaves.GetValue());
   mNoise4.setOctaves((int)mKnobNoise4Octaves.GetValue());
   mNoise5.setOctaves((int)mKnobNoise5Octaves.GetValue());
   
   mNoise1.setFrequency(mKnobNoise1Frequency.GetValue());
   mNoise2.setFrequency(mKnobNoise2Frequency.GetValue());
   mNoise3.setFrequency(mKnobNoise3Frequency.GetValue());
   mNoise4.setFrequency(mKnobNoise4Frequency.GetValue());
   mNoise5.setFrequency(mKnobNoise5Frequency.GetValue());
   
   mNoise1.reset();
   mNoise2.reset();
   mNoise3.reset();
   mNoise4.reset();
   mNoise5.reset();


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
         //octaves control
         if(component == mKnobNoise1Octaves)
         {
            mNoise1.setOctaves((int)doubleValue);
         }
         
         if(component == mKnobNoise2Octaves)
         {
            mNoise2.setOctaves((int)doubleValue);
         }
         
         if(component == mKnobNoise3Octaves)
         {
            mNoise3.setOctaves((int)doubleValue);
         }
         
         if(component == mKnobNoise4Octaves)
         {
            mNoise4.setOctaves((int)doubleValue);
         }
         
         if(component == mKnobNoise5Octaves)
         {
            mNoise5.setOctaves((int)doubleValue);
         }
         
         //frequency control
         
         if(component == mKnobNoise1Frequency)
         {
            mNoise1.setFrequency(doubleValue);
         }
         
         if(component == mKnobNoise2Frequency)
         {
            mNoise2.setFrequency(doubleValue);
         }
         
         if(component == mKnobNoise3Frequency)
         {
            mNoise3.setFrequency(doubleValue);
         }
         
         if(component == mKnobNoise4Frequency)
         {
            mNoise4.setFrequency(doubleValue);
         }
         
         if(component == mKnobNoise5Frequency)
         {
            mNoise5.setFrequency(doubleValue);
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
         if(component == mOptSwitch)
         {
            mNoise1.setOptimization((int)doubleValue);
            mNoise2.setOptimization((int)doubleValue);
            mNoise3.setOptimization((int)doubleValue);
            mNoise4.setOptimization((int)doubleValue);
            mNoise5.setOptimization((int)doubleValue);
         }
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
   
      // Less-common notifications:
   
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
   
      case Canvas_MouseMove:   // The mouse has moved over a Canvas object
      {
      }
      break;
   
      case Canvas_LeftButtonDown:   // The user has left-clicked on a Canvas object
      {
      }
      break;
   
      case Canvas_LeftButtonUp:   // The user has released left-click on a Canvas object
      {
      }
      break;
   
      case Canvas_RightButtonDown:   // The user has right-clicked on a Canvas object
      {
      }
      break;
   
      case Canvas_RightButtonUp:   // The user has released left-click on a Canvas object
      {
      }
      break;
   
      case Canvas_MouseLeave:   // The mouse has moved off a Canvas object
      {
      }
      break;
   
      case Control_DragStart:   // A user has started dragging on a control that has been marked as dragable
      {
      }
      break;
   
      case Control_DragOn:   // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragOff:   // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragEnd:   // A user has ended their drag on a control that has been marked as dragable
      {
      }
      break;
   
      case Label_Changed:   // The text of an editable text control has changed
      {
      }
      break;
   
      case SoundPlayback_Start: // A sound has begun playback
      {
      }
      break;
   
      case SoundPlayback_End:    // A sound has ended playback
      {
      }
      break;
   
      case Scrollbar_Position:    // longValue is the new scrollbar position
      {
      }
      break;
   
      case PolyVoices_Changed:    // longValue is the new number of Poly Voices
      {
      }
      break;
   
      case File_Dropped:        // 'object' is a String containing the file path
      {
      }
      break;
   
      case Preset_Loading_Start:  // called when preset loading begins
      {
      }
      break;
   
      case Preset_Loading_Finish:  // called when preset loading finishes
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
   
   if(mOutputNoise1.IsConnected())
   {
      if(mPerCV1.IsConnected()) mOutputNoise1.SetValue(mNoise1.process(mT, mPerCV1.GetValue(), true) * 5.f);
      else mOutputNoise1.SetValue(mNoise1.process(mT, 1.0, false) * 5.f);
      
      
   }
   else
   {
      mOutputNoise1.SetValue(0.f);
      
   }
   
   
   
   if(mOutputNoise2.IsConnected())
   {
      if(mPerCV2.IsConnected()) mOutputNoise2.SetValue(mNoise2.process(mT, mPerCV2.GetValue(), true) * 5.f);
      else mOutputNoise2.SetValue(mNoise2.process(mT, 1.0, false) * 5.f);
      
   }
   else
   {
      mOutputNoise2.SetValue(0.f);
      
   }
   
   
   if(mOutputNoise3.IsConnected())
   {
      if(mPerCV3.IsConnected()) mOutputNoise3.SetValue(mNoise3.process(mT, mPerCV3.GetValue(), true) * 5.f);
      else mOutputNoise3.SetValue(mNoise3.process(mT, 1.0, false) * 5.f);
      
   }
   else
   {
      mOutputNoise3.SetValue(0.f);
      
   }
   
   
   if(mOutputNoise4.IsConnected()) 
   {
      if(mPerCV4.IsConnected()) mOutputNoise4.SetValue(mNoise4.process(mT, mPerCV4.GetValue(), true) * 5.f);
      else mOutputNoise4.SetValue(mNoise4.process(mT, 1.0, false) * 5.f);
      
   }
   else
   {
      mOutputNoise4.SetValue(0.f);
      
   }
   
   
   if(mOutputNoise5.IsConnected()) 
   {
      if(mPerCV5.IsConnected()) mOutputNoise5.SetValue(mNoise5.process(mT, mPerCV5.GetValue(), true) * 5.f);
      else mOutputNoise5.SetValue(mNoise5.process(mT, 1.0, false) * 5.f);
      
   }
   else
   {
      mOutputNoise5.SetValue(0.f);
      
   }
   
   
   mT+=0.01;
   
   
   
   
   
   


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
private VoltageSwitch mOptSwitch;
private VoltageAudioJack mPerCV5;
private VoltageAudioJack mPerCV4;
private VoltageAudioJack mPerCV3;
private VoltageAudioJack mPerCV2;
private VoltageAudioJack mPerCV1;
private VoltageLabel textLabel6;
private VoltageLabel textLabel3;
private VoltageLabel textLabel2;
private VoltageLabel textLabel4;
private VoltageLabel textLabel1;
private VoltageKnob mKnobNoise5Octaves;
private VoltageKnob mKnobNoise5Frequency;
private VoltageKnob mKnobNoise4Octaves;
private VoltageKnob mKnobNoise4Frequency;
private VoltageKnob mKnobNoise3Octaves;
private VoltageKnob mKnobNoise3Frequency;
private VoltageKnob mKnobNoise2Octaves;
private VoltageKnob mKnobNoise2Frequency;
private VoltageKnob mKnobNoise1Octaves;
private VoltageKnob mKnobNoise1Frequency;
private VoltageAudioJack mOutputNoise5;
private VoltageAudioJack mOutputNoise4;
private VoltageAudioJack mOutputNoise3;
private VoltageAudioJack mOutputNoise2;
private VoltageAudioJack mOutputNoise1;


//[user-code-and-variables]    Add your own variables and functions here
Perlin mNoise1 = new Perlin(0.5, 4, 0);
Perlin mNoise2 = new Perlin(0.5, 4, 1);
Perlin mNoise3 = new Perlin(0.5, 4, 2);
Perlin mNoise4 = new Perlin(0.5, 4, 3);
Perlin mNoise5 = new Perlin(0.5, 4, 4);


double mT = 0.0f;
boolean mIsCounterRunning = false;



public class Perlin
{
   double mTotal = 0.f;
   double mPersistence = 0.f;
   
   boolean modPer = false;
   
   int mOptimized = 0;
   
   
   int mNumberOfOctaves = 0;
   
   int mPrimeIndex = 0;
   
   SmoothValue mOctavesSmooth = new SmoothValue();
   SmoothValue mPersistanceSmooth = new SmoothValue();
   
   Limiter mClamp = new Limiter();
   
   int[] mPrimes = new int[]{15731,
   64499,
   57389,
   59441,
   51329,
   90107 };
   
   int[] mFreqs = new int[]{1,
   4,
   8,
   16,
   32,
   64,
   128,
   256,
   512,
   1024,
   2048,
   4096,
   8192,
   16384,
   32768,
   65536,
   131072,
   262144,
   524288,
   1048576,
   2097152,
   4194304,
   8388608,
   16777216,
   33554432};

   
   public Perlin(double Persistence, int NumberOfOctaves, int PrimeIndex)
   {
      mPersistence = Persistence;
      mNumberOfOctaves = NumberOfOctaves;
      mPrimeIndex = PrimeIndex;
      
      mOctavesSmooth.SetValue(NumberOfOctaves);
      mPersistanceSmooth.SetValue(Persistence);
      
      mClamp.SetThresholdDecibels(-3.f);
      mClamp.SetAttackTime(3.f);
      mClamp.SetReleaseTime(15.f);
      
      
   }
   
   public void reset()
   {
      mTotal = 0.0f;
      mClamp.Reset();
      
      
   }
   
   public double process(double x, double modP, boolean modulate)
   {
      mTotal = 0.f;
      modPer = modulate;
      for(int i = 0; i < mOctavesSmooth.GetValue(); i++)
      {
         
         double freq = mFreqs[i];
         //double freq = Math.pow(2, i);
         double amp = 0.f;
         if(modPer == true)
         {
            //modP = 0.1f * (modP + 5.f);
            amp = Math.pow((mPersistanceSmooth.GetValue() * modP / 5.f), i);
         }
         else
         {
            amp = Math.pow(mPersistanceSmooth.GetValue(), i);
         }
         
         
         mTotal = mTotal + interpolatedNoise(x * freq) * amp;
         mClamp.ProcessSample(mTotal);
      
      }
      //if (mTotal > 1.f) return 1.f;
      return mTotal;
   
   }
   
   public void setOctaves(int newOctValue)
   {
      mNumberOfOctaves = newOctValue;
      if(mOptimized == 1) mOctavesSmooth.SetValue(newOctValue/2);
      else mOctavesSmooth.SetValue(newOctValue);
      
   }
   
   public void setFrequency(double newPerValue)
   {
      mPersistanceSmooth.SetValue(newPerValue);
      //mPersistence = newPerValue;
   }
   
   public void setOptimization(int newOpt)
   {
      
      mOptimized = newOpt;
      setOctaves(mNumberOfOctaves);
      
      
      
      //mPersistence = newPerValue;
   }
   
   
   
   public double noise(int x)
   {
      x = (x<<13) ^ x; //seems very consuming
   
      return (1.0 - ( (x * (x * x * mPrimes[mPrimeIndex] + 789221) + 1376312589) & 0x7fffffff) / 1073741824.0); 
      
   
   }
   
   public double linearInt(double a, double b, double x)
   {
      return  a*(1-x) + b*x;
   }

   public double cosineInt(double a, double b, double x)
   {
      double ft = x * Values.PI;
      
      //double f = (1 - cos_t(ft)) * 0.5f;
      
      double f = (1 - Math.cos(ft)) * 0.5f; // optimize with taylor?
   
      return a * (1 - f) + b * f;
   }

   public double smoothedNoise(int x)
   {
      return noise(x)/2 + noise(x-1)/2 + noise(x+1)/4;
   }

   public double interpolatedNoise(double x)
   {
      int intX = (int)x;
      double fracX = x - intX;
   
      double v1 = smoothedNoise(intX);
      double v2 = smoothedNoise(intX+1);
      
      if(mOptimized == 1) return linearInt(v1, v2, fracX);
      else return cosineInt(v1, v2, fracX);
      
      //return linearInt(v1, v2, fracX);
      
      
   }
   
}




//[/user-code-and-variables]
}

 