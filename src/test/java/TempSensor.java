import com.fazecast.jSerialComm.SerialPort;

public class TempSensor{
    public static void main(String[] args){
        SerialPort[] ports = SerialPort.getCommPorts();
        System.out.println("Avaliable Ports: " + ports.length);





    }
}