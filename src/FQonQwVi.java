/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hoang
 */
import RMI.ByteService;
import java.rmi.*;
import java.rmi.registry.*;
public class FQonQwVi {
    public static void main(String[] args) throws Exception{
        String studentCode ="B21DCCN550", qCode = "FQonQwVi";
        Registry rg = LocateRegistry.getRegistry("203.162.10.109");
        ByteService sv = (ByteService) rg.lookup("RMIByteService");
        byte[] a = sv.requestData(studentCode, qCode);
        System.out.println(a);
        byte[] kq = new byte[a.length];
        int index = 0;
        for(int i = 0 ; i < a.length;i++){
            if(a[i] % 2 == 0) {
                kq[index] = a[i];
                index ++;
            }
        }
        for(int i = 0 ; i < a.length;i++){
            if(a[i] % 2 != 0) {
                kq[index] = a[i];
                index ++;
            }
        }
        sv.submitData(studentCode, qCode, kq);
        
    }
}
