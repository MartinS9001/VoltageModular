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





public class PerlinNoise extends VoltageModule

{

public PerlinNoise( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "My Company", "PerlinNoise", ModuleType.ModuleType_Utility, 3.6 );


   mOutputNoise1 = new VoltageAudioJack( "mOutputNoise1", "mOutputNoise1", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise1 );
   mOutputNoise1.SetPosition( 109, 146 );
   mOutputNoise1.SetSize( 37, 37 );
   mOutputNoise1.SetSkin( "Jack Round" );

   mOutputNoise2 = new VoltageAudioJack( "mOutputNoise2", "mOutputNoise2", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise2 );
   mOutputNoise2.SetPosition( 38, 247 );
   mOutputNoise2.SetSize( 37, 37 );
   mOutputNoise2.SetSkin( "Jack Round" );

   mOutputNoise3 = new VoltageAudioJack( "mOutputNoise3", "mOutputNoise3", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise3 );
   mOutputNoise3.SetPosition( 185, 239 );
   mOutputNoise3.SetSize( 37, 37 );
   mOutputNoise3.SetSkin( "Jack Round" );

   mOutputNoise4 = new VoltageAudioJack( "mOutputNoise4", "mOutputNoise4", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise4 );
   mOutputNoise4.SetPosition( 24, 34 );
   mOutputNoise4.SetSize( 37, 37 );
   mOutputNoise4.SetSkin( "Jack Round" );

   mOutputNoise5 = new VoltageAudioJack( "mOutputNoise5", "mOutputNoise5", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise5 );
   mOutputNoise5.SetPosition( 189, 35 );
   mOutputNoise5.SetSize( 37, 37 );
   mOutputNoise5.SetSkin( "Jack Round" );

   SetSkin( "332484f6834f4fb980e009e5bfe361e9" );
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
   mNoise1.reset();
   mNoise2.reset();
   mNoise3.reset();
   mNoise4.reset();
   mNoise5.reset();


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
   
   
   mOutputNoise1.SetValue(mNoise1.process(mT)*5.f);
   mOutputNoise2.SetValue(mNoise2.process(mT)*5.f);
   mOutputNoise3.SetValue(mNoise3.process(mT)*5.f);
   mOutputNoise4.SetValue(mNoise4.process(mT)*5.f);
   mOutputNoise5.SetValue(mNoise5.process(mT)*5.f);
   
   
   mT+=0.001;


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
private VoltageAudioJack mOutputNoise5;
private VoltageAudioJack mOutputNoise4;
private VoltageAudioJack mOutputNoise3;
private VoltageAudioJack mOutputNoise2;
private VoltageAudioJack mOutputNoise1;


// Add your own variables and functions here
Perlin mNoise1 = new Perlin(0.7, 4, 0);
Perlin mNoise2 = new Perlin(0.7, 32, 1);
Perlin mNoise3 = new Perlin(0.7, 16, 2);
Perlin mNoise4 = new Perlin(0.7, 32, 3);
Perlin mNoise5 = new Perlin(0.7, 8, 4);


double mT = 0.0f;






public class Perlin
{
   double mTotal = 0.f;
   double mPersistence = 0.f;
   
   int mNumberOfOctaves = 0;
   
   int mPrimeIndex = 0;
   
   int[] mPrimes = new int[]{15731,
   64499,
   57389,
   59441,
   51329,
   90107 };

   
   public Perlin(double Persistence, int NumberOfOctaves, int PrimeIndex)
   {
      mPersistence = Persistence;
      mNumberOfOctaves = NumberOfOctaves;
      mPrimeIndex = PrimeIndex;
      
   }
   
   public void reset()
   {
      mTotal = 0.0f;
      
      
   }
   
   public double process(double x)
   {
      mTotal = 0;
      for(int i = 0; i < mNumberOfOctaves; i++)
      {
         double freq = Math.pow(2,i);
         double amp = Math.pow(mPersistence, i);
         
         mTotal = mTotal + InterpolatedNoise(x * freq) * amp;
      
      }
      
      return mTotal;
   
   }
   
   
   public double Noise(int x)
   {
      x = (x<<13) ^ x;
   
      return (1.0 - ( (x * (x * x * mPrimes[mPrimeIndex] + 789221) + 1376312589) & 0x7fffffff) / 1073741824.0); 
   
   }

   public double CosineInt(double a, double b, double x)
   {
      double ft = x * Values.PI;
      double f = (1 - Math.cos(ft)) * 0.5f;
   
      return a * (1 - f) + b * f;
   }

   public double SmoothedNoise(int x)
   {
      return Noise(x)/2 + Noise(x-1)/4 + Noise(x+1)/4;
   }

   public double InterpolatedNoise(double x)
   {
      int intX = (int)x;
      double fracX = x - intX;
   
      double v1 = SmoothedNoise(intX);
      double v2 = SmoothedNoise(intX+1);
   
      return CosineInt(v1, v2, fracX);
   }
   
}




}

 