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





public class MyModule extends VoltageModule

{

public MyModule( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "My Module", ModuleType.ModuleType_Processor, 3.4 );


   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( true );
   rectangle0.SetPosition( 55, 96 );
   rectangle0.SetSize( 144, 144 );
   rectangle0.SetRectangleColor( new Color( 165, 165, 165, 255 ) );
   rectangle0.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle0.SetBorderSize( 0 );
   rectangle0.SetCornerSize( 0 );

   xyPointer = new VoltageEllipse( "ellipse2", "ellipse2", this );
   AddComponent( xyPointer );
   xyPointer.SetWantsMouseNotifications( true );
   xyPointer.SetPosition( 116, 157 );
   xyPointer.SetSize( 15, 15 );
   xyPointer.SetEllipseColor( new Color( 38, 56, 126, 255 ) );
   xyPointer.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   xyPointer.SetBorderSize( 0 );

   inputMultiA = new VoltageAudioJack( "inputJack1", "inputJack1", this, JackType.JackType_AudioInput );
   AddComponent( inputMultiA );
   inputMultiA.SetWantsMouseNotifications( false );
   inputMultiA.SetPosition( 7, 152 );
   inputMultiA.SetSize( 37, 37 );
   inputMultiA.SetSkin( "Jack Straight" );

   outputSignal = new VoltageAudioJack( "outputJack1", "outputJack1", this, JackType.JackType_AudioOutput );
   AddComponent( outputSignal );
   outputSignal.SetWantsMouseNotifications( false );
   outputSignal.SetPosition( 108, 314 );
   outputSignal.SetSize( 37, 37 );
   outputSignal.SetSkin( "Jack Straight" );

   inputMultiB = new VoltageAudioJack( "inputJack2", "inputJack2", this, JackType.JackType_AudioInput );
   AddComponent( inputMultiB );
   inputMultiB.SetWantsMouseNotifications( false );
   inputMultiB.SetPosition( 203, 148 );
   inputMultiB.SetSize( 37, 37 );
   inputMultiB.SetSkin( "Jack Straight" );

   inputMultiC = new VoltageAudioJack( "inputJack3", "inputJack3", this, JackType.JackType_AudioInput );
   AddComponent( inputMultiC );
   inputMultiC.SetWantsMouseNotifications( false );
   inputMultiC.SetPosition( 107, 59 );
   inputMultiC.SetSize( 37, 37 );
   inputMultiC.SetSkin( "Jack Straight" );

   inputMultiD = new VoltageAudioJack( "inputJack4", "inputJack4", this, JackType.JackType_AudioInput );
   AddComponent( inputMultiD );
   inputMultiD.SetWantsMouseNotifications( false );
   inputMultiD.SetPosition( 106, 242 );
   inputMultiD.SetSize( 37, 37 );
   inputMultiD.SetSkin( "Jack Straight" );

   inputSignal = new VoltageAudioJack( "inputJack5", "inputJack5", this, JackType.JackType_AudioInput );
   AddComponent( inputSignal );
   inputSignal.SetWantsMouseNotifications( false );
   inputSignal.SetPosition( 3, 6 );
   inputSignal.SetSize( 37, 37 );
   inputSignal.SetSkin( "Jack Straight" );



   canBeBypassed = false;
   SetSkin( "e9aedf8fd32546b89aa10337bec399ed" );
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
         //mEllipseXY.SetPosition(mEllipseXY.GetX() + 1, mEllipseXY.GetY()+1);
         
         
         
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
            
            
         }
         
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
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
   double input = inputSignal.GetValue();
   
   
   double signalA = inputMultiA.GetValue();
   double signalB = inputMultiB.GetValue();
   double signalC = inputMultiC.GetValue();
   double signalD = inputMultiD.GetValue();
   
   //outputSignal.SetValue(input * signalB / 5.f);
   
   double output = ((input * signalA) / 5.f) * (5.f - mVolX) 
                 + ((input * signalB) / 5.f) * mVolX
                 + ((input * signalC) / 5.f) * (5.f - mVolY)
                 + ((input * signalD) / 5.f) * mVolY;
   
   outputSignal.SetValue(output / 6.f);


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
private VoltageAudioJack inputSignal;
private VoltageAudioJack inputMultiD;
private VoltageAudioJack inputMultiC;
private VoltageAudioJack inputMultiB;
private VoltageAudioJack outputSignal;
private VoltageAudioJack inputMultiA;
private VoltageEllipse xyPointer;
private VoltageRectangle rectangle0;


// Add your own variables and functions here
boolean xyMousePressed = false;
boolean inXYRect = false;
boolean inPointer = false;

int nX, nY = 0;

double mVolX = 1.0f;
double mVolY = 1.0f;


}

 