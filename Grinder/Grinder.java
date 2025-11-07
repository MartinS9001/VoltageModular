package com.hypeaudio.grinder;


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


public class Grinder extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

public Grinder( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Grinder", ModuleType.ModuleType_Processor, 3.0 );


   saturationAmnt = new VoltageKnob( "saturationAmnt", "Saturation Amount", this, 1.0, 4.0, 2.50 );
   AddComponent( saturationAmnt );
   saturationAmnt.SetWantsMouseNotifications( false );
   saturationAmnt.SetPosition( 69, 86 );
   saturationAmnt.SetSize( 80, 80 );
   saturationAmnt.SetSkin( "7 edge blue" );
   saturationAmnt.SetRange( 1.0, 4.0, 2.50, false, 0 );
   saturationAmnt.SetKnobParams( 215, 145 );
   saturationAmnt.DisplayValueInPercent( true );
   saturationAmnt.SetKnobAdjustsRing( true );

   inputJack = new VoltageAudioJack( "inputJack", "Input Jack", this, JackType.JackType_AudioInput );
   AddComponent( inputJack );
   inputJack.SetWantsMouseNotifications( false );
   inputJack.SetPosition( 23, 316 );
   inputJack.SetSize( 37, 37 );
   inputJack.SetSkin( "Jack Straight" );

   outputJack = new VoltageAudioJack( "outputJack", "Output Jack", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack );
   outputJack.SetWantsMouseNotifications( false );
   outputJack.SetPosition( 160, 316 );
   outputJack.SetSize( 37, 37 );
   outputJack.SetSkin( "Jack Straight" );

   mSatModIn = new VoltageAudioJack( "SatModIn", "Saturation Modulation", this, JackType.JackType_AudioInput );
   AddComponent( mSatModIn );
   mSatModIn.SetWantsMouseNotifications( false );
   mSatModIn.SetPosition( 69, 215 );
   mSatModIn.SetSize( 37, 37 );
   mSatModIn.SetSkin( "Jack Straight" );

   saturationModKnob = new VoltageKnob( "saturationModKnob", "Saturation Modulation Depth", this, 1.0, 2.0, 1.0 );
   AddComponent( saturationModKnob );
   saturationModKnob.SetWantsMouseNotifications( false );
   saturationModKnob.SetPosition( 114, 210 );
   saturationModKnob.SetSize( 47, 47 );
   saturationModKnob.SetSkin( "7 edge blue" );
   saturationModKnob.SetRange( 1.0, 2.0, 1.0, false, 0 );
   saturationModKnob.SetKnobParams( 215, 145 );
   saturationModKnob.DisplayValueInPercent( false );
   saturationModKnob.SetKnobAdjustsRing( true );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "G R I N D E R" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 43, 40 );
   textLabel1.SetSize( 137, 41 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 255, 255, 255, 255 ) );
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
   textLabel1.SetFont( "Arial", 18, false, false );

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "SATURATE" );
   AddComponent( textLabel2 );
   textLabel2.SetWantsMouseNotifications( false );
   textLabel2.SetPosition( 48, 164 );
   textLabel2.SetSize( 127, 30 );
   textLabel2.SetEditable( false, false );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel2.SetColor( new Color( 255, 255, 255, 255 ) );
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

   textLabel3 = new VoltageLabel( "textLabel3", "textLabel3", this, "MOD AMNT" );
   AddComponent( textLabel3 );
   textLabel3.SetWantsMouseNotifications( false );
   textLabel3.SetPosition( 161, 204 );
   textLabel3.SetSize( 34, 61 );
   textLabel3.SetEditable( false, false );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel3.SetColor( new Color( 255, 255, 255, 255 ) );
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
   textLabel3.SetFont( "Arial", 10, false, false );

   textLabel4 = new VoltageLabel( "textLabel4", "textLabel4", this, "AUDIO IN" );
   AddComponent( textLabel4 );
   textLabel4.SetWantsMouseNotifications( false );
   textLabel4.SetPosition( 3, 290 );
   textLabel4.SetSize( 80, 30 );
   textLabel4.SetEditable( false, false );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel4.SetColor( new Color( 255, 255, 255, 255 ) );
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

   textLabel5 = new VoltageLabel( "textLabel5", "textLabel5", this, "AUDIO OUT" );
   AddComponent( textLabel5 );
   textLabel5.SetWantsMouseNotifications( false );
   textLabel5.SetPosition( 134, 290 );
   textLabel5.SetSize( 77, 30 );
   textLabel5.SetEditable( false, false );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel5.SetColor( new Color( 255, 255, 255, 255 ) );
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

   mSwitchFlav = new VoltageSwitch( "switchFlav", "Saturation Flavour", this, 0 );
   AddComponent( mSwitchFlav );
   mSwitchFlav.SetWantsMouseNotifications( false );
   mSwitchFlav.SetPosition( 34, 117 );
   mSwitchFlav.SetSize( 35, 35 );
   mSwitchFlav.SetSkin( "3-State Silver" );

   textLabel6 = new VoltageLabel( "textLabel6", "textLabel6", this, "FLAVOUR" );
   AddComponent( textLabel6 );
   textLabel6.SetWantsMouseNotifications( false );
   textLabel6.SetPosition( 16, 143 );
   textLabel6.SetSize( 74, 30 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 255, 255, 255, 255 ) );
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
   textLabel6.SetFont( "Arial", 10, false, false );

   mSwitchScale = new VoltageSwitch( "mSwitchScale", "Scale Switch", this, 0 );
   AddComponent( mSwitchScale );
   mSwitchScale.SetWantsMouseNotifications( false );
   mSwitchScale.SetPosition( 150, 117 );
   mSwitchScale.SetSize( 35, 35 );
   mSwitchScale.SetSkin( "3-State Silver" );

   textLabel7 = new VoltageLabel( "textLabel7", "textLabel7", this, "SAT SCALE" );
   AddComponent( textLabel7 );
   textLabel7.SetWantsMouseNotifications( false );
   textLabel7.SetPosition( 146, 143 );
   textLabel7.SetSize( 52, 30 );
   textLabel7.SetEditable( false, false );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel7.SetColor( new Color( 255, 255, 255, 255 ) );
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
   textLabel7.SetFont( "Arial", 10, false, false );

   textLabel8 = new VoltageLabel( "textLabel8", "textLabel8", this, "MOD CV IN" );
   AddComponent( textLabel8 );
   textLabel8.SetWantsMouseNotifications( false );
   textLabel8.SetPosition( 11, 219 );
   textLabel8.SetSize( 61, 30 );
   textLabel8.SetEditable( false, false );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel8.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel8.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel8.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel8.SetBorderSize( 1 );
   textLabel8.SetMultiLineEdit( false );
   textLabel8.SetIsNumberEditor( false );
   textLabel8.SetNumberEditorRange( 0, 100 );
   textLabel8.SetNumberEditorInterval( 1 );
   textLabel8.SetNumberEditorUsesMouseWheel( false );
   textLabel8.SetHasCustomTextHoverColor( false );
   textLabel8.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel8.SetFont( "Arial", 10, false, false );

   textLabel9 = new VoltageLabel( "textLabel9", "textLabel9", this, "WIERD SH*T" );
   AddComponent( textLabel9 );
   textLabel9.SetWantsMouseNotifications( false );
   textLabel9.SetPosition( 71, 6 );
   textLabel9.SetSize( 80, 30 );
   textLabel9.SetEditable( false, false );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel9.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel9.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel9.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel9.SetBorderSize( 1 );
   textLabel9.SetMultiLineEdit( false );
   textLabel9.SetIsNumberEditor( false );
   textLabel9.SetNumberEditorRange( 0, 100 );
   textLabel9.SetNumberEditorInterval( 1 );
   textLabel9.SetNumberEditorUsesMouseWheel( false );
   textLabel9.SetHasCustomTextHoverColor( false );
   textLabel9.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel9.SetFont( "Arial", 14, false, false );



   canBeBypassed = false;
   SetSkin( "541e6243a1d34a7b844e5b8de5048022" );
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
   if(mSatModIn.IsConnected()) mSaturationMod.SetValue(mSatModIn.GetValue());
   else mSaturationMod.SetValue(1.0);
   
   mSaturation.SetValue(mSaturationMod.GetValue() * saturationAmnt.GetValue());
   mSaturationScale = 1 + mSwitchScale.GetValue();
   
   mFlavour.SetValue(mSwitchFlav.GetValue());
   
   if(mFlavour.GetValue() == 0.0)
   {
      mS1Gain.SetValue(1.0);
      mS2Gain.SetValue(0.0);
      mS3Gain.SetValue(0.0);
   }
            
   if(mFlavour.GetValue() == 1.0)
   {
      mS1Gain.SetValue(0.0);
      mS2Gain.SetValue(1.0);
      mS3Gain.SetValue(0.0);
   }
            
   if(mFlavour.GetValue() == 2.0)
   {
      mS1Gain.SetValue(0.0);
      mS2Gain.SetValue(0.0);
      mS3Gain.SetValue(1.0);
   }
   
        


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
         if(component == saturationAmnt)
         {
            mSaturation.SetValue(doubleValue);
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
         if(component == mSwitchScale)
         {
            mSaturationScale = 1 + doubleValue;
         }
         
         
         
         if(component == mSwitchFlav)
         {
            mFlavour.SetValue(doubleValue);
            
            
            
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

   if(outputJack.IsConnected())
   {
      if (mSatModIn.IsConnected())
      {
         mSaturationMod.SetValue((1+mSatModIn.GetValue()) * saturationModKnob.GetValue());
      }
      else mSaturationMod.SetValue( 1.0);
   
      double signal = inputJack.GetValue();
      
      double signal4 = signal * signal * signal;// * signal;
      double signal1 = tanh((signal4*mSaturation.GetValue())*mSaturationMod.GetValue()*mSaturationScale)*1.2;
      double signal2 = hyper((signal*mSaturation.GetValue())*mSaturationMod.GetValue()*mSaturationScale);
      double signal3 = tanh((signal*mSaturation.GetValue())*mSaturationMod.GetValue()*mSaturationScale);
      
      
      if(mFlavour.GetValue() == 0.0)
      {
         mS1Gain.SetValue(1.0);
         mS2Gain.SetValue(0.0);
         mS3Gain.SetValue(0.0);
      }
            
      if(mFlavour.GetValue() == 1.0)
      {
         mS1Gain.SetValue(0.0);
         mS2Gain.SetValue(1.0);
         mS3Gain.SetValue(0.0);
      }
            
      if(mFlavour.GetValue() == 2.0)
      {
         mS1Gain.SetValue(0.0);
         mS2Gain.SetValue(0.0);
         mS3Gain.SetValue(1.2);
      }
      
      
      signal = signal1 * mS1Gain.GetValue() + signal2 * mS2Gain.GetValue() + signal3 * mS3Gain.GetValue();
      
      
      
      outputJack.SetValue(signal*5.f);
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
private VoltageLabel textLabel9;
private VoltageLabel textLabel8;
private VoltageLabel textLabel7;
private VoltageSwitch mSwitchScale;
private VoltageLabel textLabel6;
private VoltageSwitch mSwitchFlav;
private VoltageLabel textLabel5;
private VoltageLabel textLabel4;
private VoltageLabel textLabel3;
private VoltageLabel textLabel2;
private VoltageLabel textLabel1;
private VoltageKnob saturationModKnob;
private VoltageAudioJack mSatModIn;
private VoltageAudioJack outputJack;
private VoltageAudioJack inputJack;
private VoltageKnob saturationAmnt;


//[user-code-and-variables]    Add your own variables and functions here
// double mSaturation;
SmoothValue mSaturation = new SmoothValue();
SmoothValue mSaturationMod = new SmoothValue();
SmoothValue mFlavour = new SmoothValue();

SmoothValue mS1Gain = new SmoothValue();
SmoothValue mS2Gain = new SmoothValue();
SmoothValue mS3Gain = new SmoothValue();


double mSaturationScale;
static int s3 = 6;
static int s5 = 120;
static int s7 = 5040;


public double hyper(double x)
{
   x = x / (1 + abs(x));
   return x;
}

public double abs(double x)
{
   if(x >= 0) return x;
   else return (-1)*x;
}

public double min(double x, double y)
{
   if(x > y) return y;
   else return x;
}

public double max(double x, double y)
{
   if(x > y) return x;
   else return y;
}

public double tanh(double x)
  
{
  x = min(max(x,-1.13894395),1.13894395);
  double x2 = x * x;
  x = x*(1 - x2*(0.3333333333 - x2*(0.1333333333 - x2*0.053968254)));
  
  return x;
}

public double sin(double x)
{
   double x3 = x*x*x;
   double x5 = x3*x*x;
   double x7 = x5*x*x;
   x = x - (x3/s3) + (x5/s5) - (x7/s7);
   return x;
}


//[/user-code-and-variables]
}

 