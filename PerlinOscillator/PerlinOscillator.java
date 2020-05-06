package com.hypeaudio.perlinosc;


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
   super( moduleID, voltageObjects, "My Company", "PerlinNoise", ModuleType.ModuleType_Source, 1.4 );


   mOutputNoise1 = new VoltageAudioJack( "mOutputNoise1", "mOutputNoise1", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise1 );
   mOutputNoise1.SetPosition( 18, 108 );
   mOutputNoise1.SetSize( 25, 25 );
   mOutputNoise1.SetSkin( "Jack Round 25px" );

   mOutputNoise2 = new VoltageAudioJack( "mOutputNoise2", "mOutputNoise2", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise2 );
   mOutputNoise2.SetPosition( 18, 158 );
   mOutputNoise2.SetSize( 25, 25 );
   mOutputNoise2.SetSkin( "Jack Round 25px" );

   mOutputNoise3 = new VoltageAudioJack( "mOutputNoise3", "mOutputNoise3", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise3 );
   mOutputNoise3.SetPosition( 17, 208 );
   mOutputNoise3.SetSize( 25, 25 );
   mOutputNoise3.SetSkin( "Jack Round 25px" );

   mOutputNoise4 = new VoltageAudioJack( "mOutputNoise4", "mOutputNoise4", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise4 );
   mOutputNoise4.SetPosition( 18, 258 );
   mOutputNoise4.SetSize( 25, 25 );
   mOutputNoise4.SetSkin( "Jack Round 25px" );

   mOutputNoise5 = new VoltageAudioJack( "mOutputNoise5", "mOutputNoise5", this, JackType.JackType_AudioOutput );
   AddComponent( mOutputNoise5 );
   mOutputNoise5.SetPosition( 18, 308 );
   mOutputNoise5.SetSize( 25, 25 );
   mOutputNoise5.SetSkin( "Jack Round 25px" );

   mKnobNoise1Frequency = new VoltageKnob( "mKnobNoise1Frequency", "mKnobNoise1Frequency", this, 0.0, 0.6, 0.25 );
   AddComponent( mKnobNoise1Frequency );
   mKnobNoise1Frequency.SetPosition( 70, 108 );
   mKnobNoise1Frequency.SetSize( 27, 27 );
   mKnobNoise1Frequency.SetSkin( "Plastic Black" );
   mKnobNoise1Frequency.SetRange( 0.0, 0.6, 0.25, false, 0 );
   mKnobNoise1Frequency.SetKnobParams( 215, 145 );
   mKnobNoise1Frequency.DisplayValueInPercent( false );
   mKnobNoise1Frequency.SetKnobAdjustsRing( true );

   mKnobNoise1Octaves = new VoltageKnob( "mKnobNoise1Octaves", "mKnobNoise1Octaves", this, 1, 24, 1 );
   AddComponent( mKnobNoise1Octaves );
   mKnobNoise1Octaves.SetPosition( 45, 81 );
   mKnobNoise1Octaves.SetSize( 27, 27 );
   mKnobNoise1Octaves.SetSkin( "Plastic Black" );
   mKnobNoise1Octaves.SetRange( 1, 24, 1, false, 24 );
   mKnobNoise1Octaves.SetKnobParams( 215, 145 );
   mKnobNoise1Octaves.DisplayValueInPercent( false );
   mKnobNoise1Octaves.SetKnobAdjustsRing( true );

   mKnobNoise2Frequency = new VoltageKnob( "mKnobNoise2Frequency", "mKnobNoise2Frequency", this, 0.0, 0.6, 0.25 );
   AddComponent( mKnobNoise2Frequency );
   mKnobNoise2Frequency.SetPosition( 70, 158 );
   mKnobNoise2Frequency.SetSize( 27, 27 );
   mKnobNoise2Frequency.SetSkin( "Plastic Black" );
   mKnobNoise2Frequency.SetRange( 0.0, 0.6, 0.25, false, 0 );
   mKnobNoise2Frequency.SetKnobParams( 215, 145 );
   mKnobNoise2Frequency.DisplayValueInPercent( false );
   mKnobNoise2Frequency.SetKnobAdjustsRing( true );

   mKnobNoise2Octaves = new VoltageKnob( "mKnobNoise2Octaves", "mKnobNoise2Octaves", this, 1, 24, 1 );
   AddComponent( mKnobNoise2Octaves );
   mKnobNoise2Octaves.SetPosition( 43, 136 );
   mKnobNoise2Octaves.SetSize( 27, 27 );
   mKnobNoise2Octaves.SetSkin( "Plastic Black" );
   mKnobNoise2Octaves.SetRange( 1, 24, 1, false, 24 );
   mKnobNoise2Octaves.SetKnobParams( 215, 145 );
   mKnobNoise2Octaves.DisplayValueInPercent( false );
   mKnobNoise2Octaves.SetKnobAdjustsRing( true );

   mKnobNoise3Frequency = new VoltageKnob( "mKnobNoise3Frequency", "mKnobNoise3Frequency", this, 0.0, 0.6, 0.25 );
   AddComponent( mKnobNoise3Frequency );
   mKnobNoise3Frequency.SetPosition( 70, 208 );
   mKnobNoise3Frequency.SetSize( 27, 27 );
   mKnobNoise3Frequency.SetSkin( "Plastic Black" );
   mKnobNoise3Frequency.SetRange( 0.0, 0.6, 0.25, false, 0 );
   mKnobNoise3Frequency.SetKnobParams( 215, 145 );
   mKnobNoise3Frequency.DisplayValueInPercent( false );
   mKnobNoise3Frequency.SetKnobAdjustsRing( true );

   mKnobNoise3Octaves = new VoltageKnob( "mKnobNoise3Octaves", "mKnobNoise3Octaves", this, 1, 24, 1 );
   AddComponent( mKnobNoise3Octaves );
   mKnobNoise3Octaves.SetPosition( 43, 183 );
   mKnobNoise3Octaves.SetSize( 27, 27 );
   mKnobNoise3Octaves.SetSkin( "Plastic Black" );
   mKnobNoise3Octaves.SetRange( 1, 24, 1, false, 24 );
   mKnobNoise3Octaves.SetKnobParams( 215, 145 );
   mKnobNoise3Octaves.DisplayValueInPercent( false );
   mKnobNoise3Octaves.SetKnobAdjustsRing( true );

   mKnobNoise4Frequency = new VoltageKnob( "mKnobNoise4Frequency", "mKnobNoise4Frequency", this, 0.0, 0.6, 0.25 );
   AddComponent( mKnobNoise4Frequency );
   mKnobNoise4Frequency.SetPosition( 70, 258 );
   mKnobNoise4Frequency.SetSize( 27, 27 );
   mKnobNoise4Frequency.SetSkin( "Plastic Black" );
   mKnobNoise4Frequency.SetRange( 0.0, 0.6, 0.25, false, 0 );
   mKnobNoise4Frequency.SetKnobParams( 215, 145 );
   mKnobNoise4Frequency.DisplayValueInPercent( false );
   mKnobNoise4Frequency.SetKnobAdjustsRing( true );

   mKnobNoise4Octaves = new VoltageKnob( "mKnobNoise4Octaves", "mKnobNoise4Octaves", this, 1, 24, 1 );
   AddComponent( mKnobNoise4Octaves );
   mKnobNoise4Octaves.SetPosition( 44, 232 );
   mKnobNoise4Octaves.SetSize( 27, 27 );
   mKnobNoise4Octaves.SetSkin( "Plastic Black" );
   mKnobNoise4Octaves.SetRange( 1, 24, 1, false, 24 );
   mKnobNoise4Octaves.SetKnobParams( 215, 145 );
   mKnobNoise4Octaves.DisplayValueInPercent( false );
   mKnobNoise4Octaves.SetKnobAdjustsRing( true );

   mKnobNoise5Frequency = new VoltageKnob( "mKnobNoise5Frequency", "mKnobNoise5Frequency", this, 0.0, 0.6, 0.25 );
   AddComponent( mKnobNoise5Frequency );
   mKnobNoise5Frequency.SetPosition( 70, 308 );
   mKnobNoise5Frequency.SetSize( 27, 27 );
   mKnobNoise5Frequency.SetSkin( "Plastic Black" );
   mKnobNoise5Frequency.SetRange( 0.0, 0.6, 0.25, false, 0 );
   mKnobNoise5Frequency.SetKnobParams( 215, 145 );
   mKnobNoise5Frequency.DisplayValueInPercent( false );
   mKnobNoise5Frequency.SetKnobAdjustsRing( true );

   mKnobNoise5Octaves = new VoltageKnob( "mKnobNoise5Octaves", "mKnobNoise5Octaves", this, 1, 24, 1 );
   AddComponent( mKnobNoise5Octaves );
   mKnobNoise5Octaves.SetPosition( 43, 286 );
   mKnobNoise5Octaves.SetSize( 27, 27 );
   mKnobNoise5Octaves.SetSkin( "Plastic Black" );
   mKnobNoise5Octaves.SetRange( 1, 24, 1, false, 24 );
   mKnobNoise5Octaves.SetKnobParams( 215, 145 );
   mKnobNoise5Octaves.DisplayValueInPercent( false );
   mKnobNoise5Octaves.SetKnobAdjustsRing( true );


   SetSkin( "9d24579916e745da88d4f871af4e7d7a" );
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
            mNoise1.setFrequency((int)doubleValue);
         }
         
         if(component == mKnobNoise2Frequency)
         {
            mNoise2.setFrequency((int)doubleValue);
         }
         
         if(component == mKnobNoise3Frequency)
         {
            mNoise3.setFrequency((int)doubleValue);
         }
         
         if(component == mKnobNoise4Frequency)
         {
            mNoise4.setFrequency((int)doubleValue);
         }
         
         if(component == mKnobNoise5Frequency)
         {
            mNoise5.setFrequency((int)doubleValue);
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
         
         mTotal = mTotal + interpolatedNoise(x * freq) * amp;
      
      }
      
      return mTotal;
   
   }
   
   public void setOctaves(int newOctValue)
   {
      mNumberOfOctaves = newOctValue;
   }
   
   public void setFrequency(double newPerValue)
   {
      mPersistence = newPerValue;
   }
   
   
   
   
   public double noise(int x)
   {
      x = (x<<13) ^ x;
   
      return (1.0 - ( (x * (x * x * mPrimes[mPrimeIndex] + 789221) + 1376312589) & 0x7fffffff) / 1073741824.0); 
   
   }

   public double cosineInt(double a, double b, double x)
   {
      double ft = x * Values.PI;
      double f = (1 - Math.cos(ft)) * 0.5f;
   
      return a * (1 - f) + b * f;
   }

   public double smoothedNoise(int x)
   {
      return noise(x)/2 + noise(x-1)/4 + noise(x+1)/4;
   }

   public double interpolatedNoise(double x)
   {
      int intX = (int)x;
      double fracX = x - intX;
   
      double v1 = smoothedNoise(intX);
      double v2 = smoothedNoise(intX+1);
   
      return cosineInt(v1, v2, fracX);
   }
   
}




}

 