public class accountTest3 {

public String name;
public double balance, rate;
public int jangkaWaktu, sisaBulan;
public void setTermAndRate(int t){
if(t>=0 && t<12)
rate = 0.005;
else if(t>=12 && t<24)
rate = 0.010;
else if(t>=24 && t<36)
rate = 0.015;
else if(t>=36 && t<48)
rate = 0.020;
else if(t>=48 && t<=60)
rate = 0.025;
else{
System.out.println("tidak valid");
t = 0;
}
jangkaWaktu = t;
sisaBulan = t;
public void earnInterest(){}
if(sisaBulan > 0){
balance += balance * rate / 12;
sisaBulan--;
System.out.println("Balance: $" +balance);
System.out.println("tinglat bunga: " +rate);
System.out.println("sisa bulan : "
+ sisaBulan);

}
else{
System.out.println("jatuh tempo");
   }  
 }
}