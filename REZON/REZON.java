package com.mycompany.newmodule;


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
   super( moduleID, voltageObjects, "My Company", "REZON", ModuleType.ModuleType_Effect, 2.0 );


   mInputJack = new VoltageAudioJack( "mInputJack", "INPUT", this, JackType.JackType_AudioInput );
   AddComponent( mInputJack );
   mInputJack.SetPosition( 2, 9 );
   mInputJack.SetSize( 37, 37 );
   mInputJack.SetSkin( "Jack Straight" );

   mOutputJack = new VoltageAudioJack( "mOutputJack", "OUTPUT", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputJack );
   mOutputJack.SetPosition( 102, 309 );
   mOutputJack.SetSize( 37, 37 );
   mOutputJack.SetSkin( "Jack Straight" );

   mKnobFreq1 = new VoltageKnob( "knob1", "knob1", this, 1, 2000, 1 );
   AddComponent( mKnobFreq1 );
   mKnobFreq1.SetPosition( 53, 98 );
   mKnobFreq1.SetSize( 65, 65 );
   mKnobFreq1.SetSkin( "Plastic White" );
   mKnobFreq1.SetRange( 1, 2000, 1, false, 0 );
   mKnobFreq1.SetKnobParams( 215, 145 );
   mKnobFreq1.DisplayValueInPercent( false );
   mKnobFreq1.SetKnobAdjustsRing( true );

   mSwitchConfig = new VoltageSwitch( "mSwitchConfig", "Configuration", this, 0 );
   AddComponent( mSwitchConfig );
   mSwitchConfig.SetPosition( 22, 195 );
   mSwitchConfig.SetSize( 35, 35 );
   mSwitchConfig.SetSkin( "2-State Silver" );

   mModFreq = new VoltageAudioJack( "mModFreq", "CV IN FILTER FREQ", this, JackType.JackType_AudioInput );
   AddComponent( mModFreq );
   mModFreq.SetPosition( 13, 114 );
   mModFreq.SetSize( 37, 37 );
   mModFreq.SetSkin( "Jack Straight" );


   SetSkin( "fe9821e2d92340c7855bf3b2341bc5e8" );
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
   mDelayMod.SetGlideTime(0.005f);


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
   double outputSignal;
   
   
   if (mModFreq.IsConnected())
   {  
      modAmount = (mModFreq.GetValue() / 5.f) * 100.f;
      mDelayMod.SetValue(mCenterFreq + modAmount);
      mDelay = mDelayMod.GetSmoothValue();
      
   }
   
   if (!mModFreq.IsConnected())
   {
      modAmount = 0.0f;
      mDelay = mCenterFreq;
   }   
   
   
   
   
   
   
   
   if(mConfig == 0) // in series
   {
      outputSignal = mComb3.process(mComb2.process(mComb1.process(inputSignal, (int)mDelay), (int)mDelay * 2), (int)mDelay * 4);
      
   }
   else // parallel
   {
      outputSignal = mComb1.process(inputSignal, (int)mDelay) * 0.6 + 
      mComb2.process(inputSignal, (int)mDelay * 2) * 0.6 + 
      mComb3.process(inputSignal,(int) mDelay * 4) * 0.6;
   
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
private VoltageAudioJack mModFreq;
private VoltageSwitch mSwitchConfig;
private VoltageKnob mKnobFreq1;
private VoltageAudioJack mOutputJack;
private VoltageAudioJack mInputJack;


// Add your own variables and functions here
Combfilter mComb1 = new Combfilter(8000);
Combfilter mComb2 = new Combfilter(8000);
Combfilter mComb3 = new Combfilter(8000);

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

      bX0[rIndex] = signal;
      bY0[rIndex] = y0;
      
      rIndex = rIndex+1;
      
      return y0 * 0.7;
   
   }
   
}

public double abs(double x)
{
   if(x < 0) return x*(-1);
   else return x;
}


}

 