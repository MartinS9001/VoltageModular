package com.hypeaudio.rezon;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

// Add your own imports here





public class REZON extends VoltageModule

{

public REZON( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "My Company", "REZON", ModuleType.ModuleType_Processor, 2.0 );


   mInputJack = new VoltageAudioJack( "mInputJack", "INPUT", this, JackType.JackType_AudioInput );
   AddComponent( mInputJack );
   mInputJack.SetPosition( 48, 82 );
   mInputJack.SetSize( 37, 37 );
   mInputJack.SetSkin( "Jack Straight" );

   mOutputJack = new VoltageAudioJack( "mOutputJack", "OUTPUT", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputJack );
   mOutputJack.SetPosition( 48, 313 );
   mOutputJack.SetSize( 37, 37 );
   mOutputJack.SetSkin( "Jack Straight" );

   mKnobFreq1 = new VoltageKnob( "knob1", "knob1", this, 1, 2000, 1 );
   AddComponent( mKnobFreq1 );
   mKnobFreq1.SetPosition( 35, 131 );
   mKnobFreq1.SetSize( 65, 65 );
   mKnobFreq1.SetSkin( "Cosmo Large Black" );
   mKnobFreq1.SetRange( 1, 2000, 1, false, 0 );
   mKnobFreq1.SetKnobParams( 215, 145 );
   mKnobFreq1.DisplayValueInPercent( false );
   mKnobFreq1.SetKnobAdjustsRing( true );

   mSwitchConfig = new VoltageSwitch( "mSwitchConfig", "Configuration", this, 0 );
   AddComponent( mSwitchConfig );
   mSwitchConfig.SetPosition( 28, 261 );
   mSwitchConfig.SetSize( 35, 35 );
   mSwitchConfig.SetSkin( "2-State Silver" );

   mModFreq = new VoltageAudioJack( "mModFreq", "CV IN FILTER FREQ", this, JackType.JackType_AudioInput );
   AddComponent( mModFreq );
   mModFreq.SetPosition( 48, 205 );
   mModFreq.SetSize( 37, 37 );
   mModFreq.SetSkin( "Jack Straight" );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "R E Z O N" );
   AddComponent( textLabel1 );
   textLabel1.SetPosition( 31, 37 );
   textLabel1.SetSize( 80, 30 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel1.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel1.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel1.SetBorderSize( 1 );
   textLabel1.SetMultiLineEdit( false );
   textLabel1.SetFont( "Arial", 20, false, false );

   textLabel2 = new VoltageLabel( "textLabel2", "textLabel2", this, "INPUT" );
   AddComponent( textLabel2 );
   textLabel2.SetPosition( 69, 86 );
   textLabel2.SetSize( 73, 30 );
   textLabel2.SetEditable( false, false );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel2.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel2.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel2.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel2.SetBorderSize( 1 );
   textLabel2.SetMultiLineEdit( false );
   textLabel2.SetFont( "Arial", 12, false, false );

   textLabel3 = new VoltageLabel( "textLabel3", "textLabel3", this, "MOD" );
   AddComponent( textLabel3 );
   textLabel3.SetPosition( 66, 208 );
   textLabel3.SetSize( 63, 30 );
   textLabel3.SetEditable( false, false );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel3.SetColor( new Color( 255, 254, 254, 255 ) );
   textLabel3.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel3.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel3.SetBorderSize( 1 );
   textLabel3.SetMultiLineEdit( false );
   textLabel3.SetFont( "Arial", 12, false, false );

   textLabel4 = new VoltageLabel( "textLabel4", "textLabel4", this, "OUTPUT" );
   AddComponent( textLabel4 );
   textLabel4.SetPosition( 78, 317 );
   textLabel4.SetSize( 63, 30 );
   textLabel4.SetEditable( false, false );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel4.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel4.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel4.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel4.SetBorderSize( 1 );
   textLabel4.SetMultiLineEdit( false );
   textLabel4.SetFont( "Arial", 12, false, false );

   textLabel5 = new VoltageLabel( "textLabel5", "textLabel5", this, "FREQ" );
   AddComponent( textLabel5 );
   textLabel5.SetPosition( 60, 198 );
   textLabel5.SetSize( 80, 30 );
   textLabel5.SetEditable( false, false );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel5.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel5.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel5.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel5.SetBorderSize( 1 );
   textLabel5.SetMultiLineEdit( false );
   textLabel5.SetFont( "Arial", 12, false, false );

   textLabel6 = new VoltageLabel( "textLabel6", "textLabel6", this, "INPUT" );
   AddComponent( textLabel6 );
   textLabel6.SetPosition( 63, 219 );
   textLabel6.SetSize( 76, 30 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel6.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel6.SetBorderSize( 1 );
   textLabel6.SetMultiLineEdit( false );
   textLabel6.SetFont( "Arial", 12, false, false );

   textLabel7 = new VoltageLabel( "textLabel7", "textLabel7", this, "IN SERIES" );
   AddComponent( textLabel7 );
   textLabel7.SetPosition( 40, 253 );
   textLabel7.SetSize( 80, 30 );
   textLabel7.SetEditable( false, false );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel7.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel7.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel7.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel7.SetBorderSize( 1 );
   textLabel7.SetMultiLineEdit( false );
   textLabel7.SetFont( "Arial", 10, false, false );

   textLabel8 = new VoltageLabel( "textLabel8", "textLabel8", this, "PARALLEL" );
   AddComponent( textLabel8 );
   textLabel8.SetPosition( 41, 273 );
   textLabel8.SetSize( 80, 30 );
   textLabel8.SetEditable( false, false );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel8.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel8.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel8.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel8.SetBorderSize( 1 );
   textLabel8.SetMultiLineEdit( false );
   textLabel8.SetFont( "Arial", 10, false, false );

   textLabel9 = new VoltageLabel( "textLabel9", "textLabel9", this, "FILTER" );
   AddComponent( textLabel9 );
   textLabel9.SetPosition( 94, 145 );
   textLabel9.SetSize( 50, 30 );
   textLabel9.SetEditable( false, false );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel9.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel9.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel9.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel9.SetBorderSize( 1 );
   textLabel9.SetMultiLineEdit( false );
   textLabel9.SetFont( "Arial", 12, false, false );

   textLabel10 = new VoltageLabel( "textLabel10", "textLabel10", this, "DELAY" );
   AddComponent( textLabel10 );
   textLabel10.SetPosition( 93, 155 );
   textLabel10.SetSize( 50, 30 );
   textLabel10.SetEditable( false, false );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel10.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabel10.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel10.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel10.SetBorderSize( 1 );
   textLabel10.SetMultiLineEdit( false );
   textLabel10.SetFont( "Arial", 12, false, false );

   image1 = new VoltageImage( "image1", "image1", this, false );
   AddComponent( image1 );
   image1.SetPosition( 23, 6 );
   image1.SetSize( 93, 25 );
   image1.SetCurrentImage( "image image.png" );


   SetSkin( "4ddedb68de1148d58b1c88de6db55d09" );
}

//-------------------------------------------------------------------------------
//  public void Initialize()

//  Initialize will get called shortly after your module's constructor runs. You can use it to
//  do any initialization that the auto-generated code doesn't handle.
//-------------------------------------------------------------------------------
@Override
public void Initialize()
{
   // add your own code here
   mConfig = (int)mSwitchConfig.GetValue();
   //mDelayMod.SetGlideTime(0.00005f);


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
   // add your own code here



}


//-------------------------------------------------------------------------------
//  public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )

//  Notify will get called when various events occur - control values changing, timers firing, etc.
//-------------------------------------------------------------------------------
@Override
public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )
{
   // add your own code here
   switch( notification )
   {
      case Knob_Changed:   // doubleValue is the new VoltageKnob value
      {
         if(component == mKnobFreq1) 
         {
            mDelay = doubleValue;
            mCenterFreq = doubleValue;
            
            //double mValueInFreq// mDelay = exp(-2*HALF_PI*freq/SampleRate);
            
           // mFreqDisplay.SetValue(mDelay);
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
         if(component == mSwitchConfig) mConfig = (int)doubleValue;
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
   // add your own code here


   double inputSignal = mInputJack.GetValue();
   double outputSignal = 0.f;
   
   
   if (mModFreq.IsConnected())
   {  
      modAmount = (mModFreq.GetValue() / 5.f) * 500.f;
      mDelayMod.SetValue(abs(mCenterFreq + modAmount));
      mDelay = mDelayMod.GetSmoothValue();
      
   }
   
   if (!mModFreq.IsConnected())
   {
      modAmount = 0.0f;
      mDelay = mCenterFreq;
   }   
   
   
   
   
   
   
   
   if(mConfig == 1) // in series
   {
      outputSignal = mComb3.process(mComb2.process(mComb1.process(inputSignal, (int)mDelay), (int)mDelay * 2), (int)mDelay * 4) * 2.3f;
      
   }
   if(mConfig == 0) // parallel
   {
      outputSignal = (mComb1.process(inputSignal, (int)mDelay) + 
      mComb2.process(inputSignal, (int)mDelay * 2) + 
      mComb3.process(inputSignal,(int) mDelay * 4)) * 0.5;
   
   }
   
   
   
   
   mOutputJack.SetValue(outputSignal);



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
   // add your own code here



   return super.GetTooltipText( component );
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
   // add your own code here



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
   // add your own code here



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
   // add your own code here



   return null;
}


//-------------------------------------------------------------------------------
//  public void SetStateInformation(byte[] stateInfo)

//  Gets called when this module's state is getting restored, typically when a user opens a preset with
//  this module in it. The stateInfo parameter will contain whatever custom data you stored in GetStateInformation().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformation(byte[] stateInfo)
{
   // add your own code here



}


// Auto-generated variables
private VoltageImage image1;
private VoltageLabel textLabel10;
private VoltageLabel textLabel9;
private VoltageLabel textLabel8;
private VoltageLabel textLabel7;
private VoltageLabel textLabel6;
private VoltageLabel textLabel5;
private VoltageLabel textLabel4;
private VoltageLabel textLabel3;
private VoltageLabel textLabel2;
private VoltageLabel textLabel1;
private VoltageAudioJack mModFreq;
private VoltageSwitch mSwitchConfig;
private VoltageKnob mKnobFreq1;
private VoltageAudioJack mOutputJack;
private VoltageAudioJack mInputJack;


// Add your own variables and functions here
final int mDelayMax = 10000;

Combfilter mComb1 = new Combfilter(mDelayMax);
Combfilter mComb2 = new Combfilter(mDelayMax);
Combfilter mComb3 = new Combfilter(mDelayMax);

double modAmount = 1.f;

double mDelay = 1.f;
double mCenterFreq = 1.f;

SmoothValue mDelayMod = new SmoothValue();

int mConfig = 0;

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
   
}

public double abs(double x)
{
   if(x < 0) return x*(-1);
   else return x;
}


}

 