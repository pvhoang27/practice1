/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import RMI.ByteService;
import java.rmi.*;
import java.rmi.registry.*;
/**
 *
 * @author hoang
 */
public class XTmGJ0cv_MaHoaCaesar {
    public static void main(String[] args) throws Exception{
        String studentCode = "B21DCCN238", qCode = "XTmGJ0cv";
        Registry rg = LocateRegistry.getRegistry("203.162.10.109");
        ByteService sv = (ByteService) rg.lookup("RMIByteService");
        byte[] a = sv.requestData(studentCode, qCode);
        int n = a.length;
        byte[] kq = new byte[n];
        
        System.out.println(a);
        for(int i = 0; i < n; i++){
            kq[i] = (byte) (a[i]+ n);
        }
        sv.submitData(studentCode, qCode, kq);
        
    }
}
