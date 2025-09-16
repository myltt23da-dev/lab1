package com.example.myapplication

 open class SmartDevice(val name: String, val category: String){
     class SmartTvDevice(deviceName: String, deviceCategory: String) :
         SmartDevice(name = deviceName, category = deviceCategory) {
             var speakerVolume = 2
                 set(value){
                     if(value in 0..100){
                         field = value
                     }
                 }
         var channelNumber = 1
             set(value){
                 if(value in 0..200){
                     field = value
                 }
             }
         fun increaseSpeakerVolume(){
             speakerVolume++
             println("Speaker volume increased to $speakerVolume.")
         }
         fun nextChannel() {
             channelNumber++
             println("Channel number increased to $channelNumber.")
         }

     }



    var deviceStatus = "online"
    constructor(name: String, category: String, statusCode: Int): this(name, category){
        deviceStatus = when (statusCode){
            0 ->"offline"
            1 ->"online"
            else ->"unknown"
        }
    }

    var speakrVolume: Int = 2
        set(value) {
            if(value in 0..100) {
                field = value
            }
        }
    fun turnOn() {
        println("Smart Device is turned on")
    }

    fun turnOff() {
        println("Smart Device is turned off")
    }
}

fun main() {

    SmartDevice("Android TV", "Entertainment")

    println("Device name is: ${smartTvDevice.name}")
    smartTvDevice.turnOn()
    smartTvDevice.turnOff()

    }

