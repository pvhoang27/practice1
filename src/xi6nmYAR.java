/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import RMI.ObjectService;
import RMI.ProductX;
import java.rmi.*;
import java.rmi.registry.*;
/**
 *
 * @author hoang
 */
public class xi6nmYAR {
    public static void main(String[] args) throws Exception{
        // khi ko log dc thì nhớ nhìn lại msv , qcode , host ,port , khi submit cũng nhìn lại những giá trị đó
        String studentCode = "B21DCCN238",qCode = "xi6nmYAR";
        Registry rg = LocateRegistry.getRegistry("203.162.10.109");
        ObjectService sv = (ObjectService) rg.lookup("RMIObjectService");
        ProductX product = (ProductX) sv.requestObject(studentCode, qCode);
        System.out.println(product);
        String dis  = product.getDiscountCode();
        int sum = 0;
        for(int i = 0 ; i < dis.length(); i++){
            char c = dis.charAt(i);
            if(Character.isDigit(c)){
                sum +=  c -'0';
            }
        }
        System.out.println(sum);
        product.setDiscount(sum);
        System.out.println(product);
        sv.submitObject(studentCode, qCode, product);
        
    }
}
