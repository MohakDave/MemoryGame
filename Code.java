import javax.swing.*;
import java.awt.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Random;
import java.util.Locale;
import java.util.*;
public class MainMemoryGame
  {
    JFrame f;
    void fetchEasy() throws MalformedURLException 
    {
        String N[]=new String[121];
        N[1]="Sofa";
        N[2]="Pluto";
        N[3]="Mobile";
        N[4]="Chair";
        N[5]="Mohak";
        N[6]="Laptop";
        N[7]="Mumbai";
        N[8]="Orange";
        N[9]="ISRO";
        N[10]="Bricks";
        N[11]="Piano";
        N[12]="Backspace";
        N[13]="Watermelon";
        N[14]="Wheat";
        N[15]="Bulb";
        N[16]="Dave";
        N[17]="Music";
        N[18]="Equal";
        N[19]="Hook";
        N[20]="Thermometer";
        N[21]="String";
        N[22]="Apple";
        N[23]="Train";
        N[24]="Pillow";
        N[25]="USA";
        N[26]="Coconut";
        N[27]="Wire";
        N[28]="APPLE";
        N[29]="Spaceship";
        N[30]="India";
        N[31]="Delete";
        N[32]="Oats";
        N[33]="AC";
        N[34]="YouTube";
        N[35]="Mr. X";
        N[36]="Rocket";
        N[37]="Sword";
        N[38]="Virus";
        N[39]="Creeper";
        N[40]="Sand";
        N[41]="Pressure";
        N[42]="Chemistry";
        N[43]="Zero";
        N[44]="News";
        N[45]="Canva";
        N[46]="Gmail";
        N[47]="Microphone";
        N[48]="Kite";
        N[49]="Noise";
        N[50]="Alarm";
        N[51]="Almond";
        N[52]="Design";
        N[53]="Pay";
        N[54]="Chrome";
        N[15]="Hair";
        N[56]="Band";
        N[57]="Doctor";
        N[58]="Art";
        N[59]="Spider";
        N[60]="Trader";
        N[61]="Bullet";
        N[62]="Compiler";
        N[63]="Glass";
        N[64]="Chlorophyll";
        N[65]="Teeth";
        N[66]="Brave";
        N[67]="Headphone";
        N[68]="Crow";
        N[69]="Wheel";
        N[70]="Rice";
        N[71]="Fire";
        N[72]="Dell";
        N[73]="Current";
        N[74]="Table";
        N[75]="Uranium";
        N[76]="IAF";
        N[77]="Handle";
        N[78]="Cube";
        N[79]="Switch";
        N[80]="Zombie";
        N[81]="Wifi";
        N[82]="Track";
        N[83]="Malad";
        N[84]="Alchemy";
        N[85]="Sun";
        N[86]="Garage";
        N[87]="TNT";
        N[88]="Horse";
        N[89]="Igloo";
        N[90]="Curtain";
        N[91]="Study";
        N[92]="Wizard";
        N[93]="Box";
        N[94]="Discard";
        N[95]="BlueJ";
        N[96]="Hero";
        N[97]="Aircraft";
        N[98]="Dolphin";
        N[99]="Helmet";
        N[100]="Climate";
        N[101]="Tor";
        N[102]="Soil";
        N[103]="King";
        N[104]="Files";
        N[105]="Electricity";
        N[106]="VPN";
        N[107]="Hindi";
        N[108]="Ray";
        N[109]="Lock";
        N[110]="Notification";
        N[111]="Ocean";
        N[112]="Microsoft";
        N[113]="Sir";
        N[114]="Double";
        N[115]="Song";
        N[116]="Canal";
        N[117]="Bauxite";
        N[118]="Energy";
        N[119]="Revolution";
        N[120]="Bing";
        f = new JFrame();
        int a[]=new int[100];
        
                
                int min = 1;
                int max = 120;
        Random rn = new Random();
        for(int i=1;i<=10;i++)
        {
            a[i]=rn.nextInt((max - min) + 1) + min;
        }

       JOptionPane.showMessageDialog(f, "Easy level : " +
                "\n 1: "+N[a[1]] +
                "\n 2: "+N[a[2]] +
                "\n 3: "+N[a[3]] +
                "\n 4: "+N[a[4]] +
                "\n 5: "+N[a[5]] +
                "\n 6: "+N[a[6]] +
                "\n 7: "+N[a[7]] +
                "\n 8: "+N[a[8]] + 
                "\n 9: "+N[a[9]] +
                "\n 10: "+N[a[10]]);
                min = 1;
                max = 10;
                int correct=0;
        int randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[a[randomNum]]+ " present : ", field1,
        "Please enter at which number was "+N[a[randomNum1]]+ " present : ", field2,
        "Please enter at which number was "+N[a[randomNum2]]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[a[randomNum]]+"\n"+s+
                "\n\n"+N[a[randomNum1]]+"\n"+s1+
                "\n\n"+N[a[randomNum2]]+"\n"+s2);
                
        }
        
        
        
        String ask3=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to back to the Main Menu press 0"); 
        int con4 = Integer.parseInt(ask3);
        if(con4==1)
        {
            fetchEasy();
        }
        else
        {
            start();
        }
       
   }
   void fetchMedium() throws MalformedURLException 
    {
        f = new JFrame();
        int a[]=new int[100];
        String N[]=new String[121];
        N[1]="Sofa";
        N[2]="Pluto";
        N[3]="Mobile";
        N[4]="Chair";
        N[5]="Mohak";
        N[6]="Laptop";
        N[7]="Mumbai";
        N[8]="Orange";
        N[9]="ISRO";
        N[10]="Bricks";
        N[11]="Piano";
        N[12]="Backspace";
        N[13]="Watermelon";
        N[14]="Wheat";
        N[15]="Bulb";
        N[16]="Dave";
        N[17]="Music";
        N[18]="Equal";
        N[19]="Hook";
        N[20]="Thermometer";
        N[21]="String";
        N[22]="Apple";
        N[23]="Train";
        N[24]="Pillow";
        N[25]="USA";
        N[26]="Coconut";
        N[27]="Wire";
        N[28]="APPLE";
        N[29]="Spaceship";
        N[30]="India";
        N[31]="Delete";
        N[32]="Oats";
        N[33]="AC";
        N[34]="YouTube";
        N[35]="Mr. X";
        N[36]="Rocket";
        N[37]="Sword";
        N[38]="Virus";
        N[39]="Creeper";
        N[40]="Sand";
        N[41]="Pressure";
        N[42]="Chemistry";
        N[43]="Zero";
        N[44]="News";
        N[45]="Canva";
        N[46]="Gmail";
        N[47]="Microphone";
        N[48]="Kite";
        N[49]="Noise";
        N[50]="Alarm";
        N[51]="Almond";
        N[52]="Design";
        N[53]="Pay";
        N[54]="Chrome";
        N[15]="Hair";
        N[56]="Band";
        N[57]="Doctor";
        N[58]="Art";
        N[59]="Spider";
        N[60]="Trader";
        N[61]="Bullet";
        N[62]="Compiler";
        N[63]="Glass";
        N[64]="Chlorophyll";
        N[65]="Teeth";
        N[66]="Brave";
        N[67]="Headphone";
        N[68]="Crow";
        N[69]="Wheel";
        N[70]="Rice";
        N[71]="Fire";
        N[72]="Dell";
        N[73]="Current";
        N[74]="Table";
        N[75]="Uranium";
        N[76]="IAF";
        N[77]="Handle";
        N[78]="Cube";
        N[79]="Switch";
        N[80]="Zombie";
        N[81]="Wifi";
        N[82]="Track";
        N[83]="Malad";
        N[84]="Alchemy";
        N[85]="Sun";
        N[86]="Garage";
        N[87]="TNT";
        N[88]="Horse";
        N[89]="Igloo";
        N[90]="Curtain";
        N[91]="Study";
        N[92]="Wizard";
        N[93]="Box";
        N[94]="Discard";
        N[95]="BlueJ";
        N[96]="Hero";
        N[97]="Aircraft";
        N[98]="Dolphin";
        N[99]="Helmet";
        N[100]="Climate";
        N[101]="Tor";
        N[102]="Soil";
        N[103]="King";
        N[104]="Files";
        N[105]="Electricity";
        N[106]="VPN";
        N[107]="Hindi";
        N[108]="Ray";
        N[109]="Lock";
        N[110]="Notification";
        N[111]="Ocean";
        N[112]="Microsoft";
        N[113]="Sir";
        N[114]="Double";
        N[115]="Song";
        N[116]="Canal";
        N[117]="Bauxite";
        N[118]="Energy";
        N[119]="Revolution";
        N[120]="Bing";
                
                int min = 1;
                int max = 120;
        Random rn = new Random();
        for(int i=1;i<=20;i++)
        {
            a[i]=rn.nextInt((max - min) + 1) + min;
        }
       JOptionPane.showMessageDialog(f, "Medium level : " +
                "\n 1: "+N[a[1]] +
                "\n 2: "+N[a[2]] +
                "\n 3: "+N[a[3]] +
                "\n 4: "+N[a[4]] +
                "\n 5: "+N[a[5]] +
                "\n 6: "+N[a[6]] +
                "\n 7: "+N[a[7]] +
                "\n 8: "+N[a[8]] + 
                "\n 9: "+N[a[9]] +
                "\n 10: "+N[a[10]] +
                "\n 11: "+N[a[11]] +
                "\n 12: "+N[a[12]] +
                "\n 13: "+N[a[13]] +
                "\n 14: "+N[a[14]] +
                "\n 15: "+N[a[15]] +
                "\n 16: "+N[a[16]] +
                "\n 17: "+N[a[17]] +
                "\n 18: "+N[a[18]] + 
                "\n 19: "+N[a[19]] +
                "\n 20: "+N[a[20]]);
                min = 1;
                max = 20;
                int correct=0;
        int randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[a[randomNum]]+ " present : ", field1,
        "Please enter at which number was "+N[a[randomNum1]]+ " present : ", field2,
        "Please enter at which number was "+N[a[randomNum2]]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[a[randomNum]]+"\n"+s+
                "\n\n"+N[a[randomNum1]]+"\n"+s1+
                "\n\n"+N[a[randomNum2]]+"\n"+s2);
                
        }
        
        
        
        String ask3=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to back to the Main Menu press 0"); 
        int con4 = Integer.parseInt(ask3);
        if(con4==1)
        {
            fetchMedium();
        }
        else
        {
            start();
        }
       
   }
   void fetchDifficult() throws MalformedURLException 
    {
        f = new JFrame();
        int a[]=new int[100];
        String N[]=new String[121];
        N[1]="Sofa";
        N[2]="Pluto";
        N[3]="Mobile";
        N[4]="Chair";
        N[5]="Mohak";
        N[6]="Laptop";
        N[7]="Mumbai";
        N[8]="Orange";
        N[9]="ISRO";
        N[10]="Bricks";
        N[11]="Piano";
        N[12]="Backspace";
        N[13]="Watermelon";
        N[14]="Wheat";
        N[15]="Bulb";
        N[16]="Dave";
        N[17]="Music";
        N[18]="Equal";
        N[19]="Hook";
        N[20]="Thermometer";
        N[21]="String";
        N[22]="Apple";
        N[23]="Train";
        N[24]="Pillow";
        N[25]="USA";
        N[26]="Coconut";
        N[27]="Wire";
        N[28]="APPLE";
        N[29]="Spaceship";
        N[30]="India";
        N[31]="Delete";
        N[32]="Oats";
        N[33]="AC";
        N[34]="YouTube";
        N[35]="Mr. X";
        N[36]="Rocket";
        N[37]="Sword";
        N[38]="Virus";
        N[39]="Creeper";
        N[40]="Sand";
        N[41]="Pressure";
        N[42]="Chemistry";
        N[43]="Zero";
        N[44]="News";
        N[45]="Canva";
        N[46]="Gmail";
        N[47]="Microphone";
        N[48]="Kite";
        N[49]="Noise";
        N[50]="Alarm";
        N[51]="Almond";
        N[52]="Design";
        N[53]="Pay";
        N[54]="Chrome";
        N[15]="Hair";
        N[56]="Band";
        N[57]="Doctor";
        N[58]="Art";
        N[59]="Spider";
        N[60]="Trader";
        N[61]="Bullet";
        N[62]="Compiler";
        N[63]="Glass";
        N[64]="Chlorophyll";
        N[65]="Teeth";
        N[66]="Brave";
        N[67]="Headphone";
        N[68]="Crow";
        N[69]="Wheel";
        N[70]="Rice";
        N[71]="Fire";
        N[72]="Dell";
        N[73]="Current";
        N[74]="Table";
        N[75]="Uranium";
        N[76]="IAF";
        N[77]="Handle";
        N[78]="Cube";
        N[79]="Switch";
        N[80]="Zombie";
        N[81]="Wifi";
        N[82]="Track";
        N[83]="Malad";
        N[84]="Alchemy";
        N[85]="Sun";
        N[86]="Garage";
        N[87]="TNT";
        N[88]="Horse";
        N[89]="Igloo";
        N[90]="Curtain";
        N[91]="Study";
        N[92]="Wizard";
        N[93]="Box";
        N[94]="Discard";
        N[95]="BlueJ";
        N[96]="Hero";
        N[97]="Aircraft";
        N[98]="Dolphin";
        N[99]="Helmet";
        N[100]="Climate";
        N[101]="Tor";
        N[102]="Soil";
        N[103]="King";
        N[104]="Files";
        N[105]="Electricity";
        N[106]="VPN";
        N[107]="Hindi";
        N[108]="Ray";
        N[109]="Lock";
        N[110]="Notification";
        N[111]="Ocean";
        N[112]="Microsoft";
        N[113]="Sir";
        N[114]="Double";
        N[115]="Song";
        N[116]="Canal";
        N[117]="Bauxite";
        N[118]="Energy";
        N[119]="Revolution";
        N[120]="Bing";
                
                int min = 1;
                int max = 120;
        Random rn = new Random();
        for(int i=1;i<=30;i++)
        {
            a[i]=rn.nextInt((max - min) + 1) + min;
        }
        for(int j=0;j<=30;j++)
        {
            for(int i=1;i<=30;i++)
            {
                if(a[j]==a[i])
                {
                    a[j]=rn.nextInt((max - min) + 1) + min;
                }
            }
        }
       
       JOptionPane.showMessageDialog(f, "Difficult level : " +
                "\n 1: "+N[a[1]] +
                "\n 2: "+N[a[2]] +
                "\n 3: "+N[a[3]] +
                "\n 4: "+N[a[4]] +
                "\n 5: "+N[a[5]] +
                "\n 6: "+N[a[6]] +
                "\n 7: "+N[a[7]] +
                "\n 8: "+N[a[8]] + 
                "\n 9: "+N[a[9]] +
                "\n 10: "+N[a[10]] +
                "\n 11: "+N[a[11]] +
                "\n 12: "+N[a[12]] +
                "\n 13: "+N[a[13]] +
                "\n 14: "+N[a[14]] +
                "\n 15: "+N[a[15]] +
                "\n 16: "+N[a[16]] +
                "\n 17: "+N[a[17]] +
                "\n 18: "+N[a[18]] + 
                "\n 19: "+N[a[19]] +
                "\n 20: "+N[a[20]] +
                "\n 21: "+N[a[21]] +
                "\n 22: "+N[a[22]] +
                "\n 23: "+N[a[23]] +
                "\n 24: "+N[a[24]] +
                "\n 25: "+N[a[25]] +
                "\n 26: "+N[a[26]] +
                "\n 27: "+N[a[27]] +
                "\n 28: "+N[a[28]] + 
                "\n 29: "+N[a[29]] +
                "\n 30: "+N[a[30]]);
                min = 1;
                max = 30;
                int correct=0;
        int randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[a[randomNum]]+ " present : ", field1,
        "Please enter at which number was "+N[a[randomNum1]]+ " present : ", field2,
        "Please enter at which number was "+N[a[randomNum2]]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[a[randomNum]]+"\n"+s+
                "\n\n"+N[a[randomNum1]]+"\n"+s1+
                "\n\n"+N[a[randomNum2]]+"\n"+s2);
                
        }
        
        
        
        String ask3=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to back to the Main Menu press 0"); 
        int con4 = Integer.parseInt(ask3);
        if(con4==1)
        {
            fetchDifficult();
        }
        else
        {
            start();
        }
       
   }
             void caller() throws MalformedURLException 
   { 
        String ask = JOptionPane.showInputDialog(f, "Please enter your difficulty level : " +
                "\nInput 1 for Easy." +
                "\nInput 2 for Medium." +
                "\nInput 3 for Difficult."+
                "\nInput 4 to go back to the Main Menu.");
        int con=0;
        con = Integer.parseInt(ask);
        MainMemoryGame object = new MainMemoryGame();
        
        if (con == 1) 
        {
            object.fetchEasy();
        } else if (con == 2) 
        {
            object.fetchMedium();
        } else if (con == 3) 
        {
            object.fetchDifficult();
        }
        else if(con==4)
        {
            start();
        }
        else {
            JOptionPane.showMessageDialog(f, "Please enter correctly");
            caller();
        }
    }
    void  copy() throws MalformedURLException 
     {
    String ask = JOptionPane.showInputDialog(f, "Please enter your difficulty level : " +
                "\nInput 1 for Easy." +
                "\nInput 2 for Medium." +
                "\nInput 3 for Difficult."+
                "\nInput 4 to go back to the Main Menu.");
        int con=0,length=0;
        con = Integer.parseInt(ask);
        if(con==1)
        {
            length=5;
        }
        else if(con==2)
        {
            length =10;
        }
        else if(con==3)
        {
            length=15;
        }
        else if(con==4)
        {
            start();
        }
        else
        {
            JOptionPane.showMessageDialog(f, "Please enter correctly");
            copy();
        }
    String alpha="abcdefghijklmnopqrstuvwxyz";
    String num="1234567890";
    String symbol="@#₹_&-+()/*':;!?,.{}[]÷×=]()!";
    String tot= alpha+num+symbol;
    String g=""; 
    for(int i=0;i<length;i++)
    {
      double a =50*Math.random();
      int b=(int)a;
      g=(tot.charAt(b))+g;
    }
      JOptionPane.showMessageDialog(f,"Remember: "+g);
      String ask1 = JOptionPane.showInputDialog(f,"Please enter what you were told to remember");
       if(ask1.equals(g))
       {
       JOptionPane.showMessageDialog(f,"You are correct!");   
     }
       else
        {
        JOptionPane.showMessageDialog(f, "Sorry your answer was incorrect!"+
                                        "\nYour answer : "+ask1+
                                        "\nThe correct answer :"+g);
                                    } 
        String ask2=JOptionPane.showInputDialog(f, "If you want to try again press 1 and if you want to go back to the Main Menu 0"); 
        int con1 = Integer.parseInt(ask2);
        if(con1==1)
        {
            copy();
        }
        else
        {
            start();
        }
   
        
  }
  void noEasy() throws MalformedURLException{
      Random rn = new Random();
      int min=1;
      int max=100;
      int N[]=new int[12];
     int i =0,randomNum=0;
    for(i = 0;i<11;i++)
      {
       randomNum = rn.nextInt((max - min) + 1) + min;
      N[i]=randomNum;
      
    }
    for(i = 0;i<11;i++)
    {
    for(int j = 1;j<11;j++)
      {
          if(N[i]==N[j]){
          while(N[i]!=N[j])
          {
              N[i]=randomNum = rn.nextInt((max - min) + 1) + min;
          }
        }
      }
    }
    JOptionPane.showMessageDialog(f, "Easy level : " +
                "\n 1: "+N[1] +
                "\n 2: "+N[2] +
                "\n 3: "+N[3] +
                "\n 4: "+N[4] +
                "\n 5: "+N[5] +
                "\n 6: "+N[6] +
                "\n 7: "+N[7] +
                "\n 8: "+N[8] + 
                "\n 9: "+N[9] +
                "\n 10: "+N[10]);
                int correct=0;
                min = 1;
                max = 10;
                int a[]=new int[100];
        randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[randomNum]+ " present : ", field1,
        "Please enter at which number was "+N[randomNum1]+ " present : ", field2,
        "Please enter at which number was "+N[randomNum2]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[randomNum]+"\n"+s+
                "\n\n"+N[randomNum1]+"\n"+s1+
                "\n\n"+N[randomNum2]+"\n"+s2);
                
        }
        
        String ask1=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to go back to the Main Menu press 0"); 
        con1 = Integer.parseInt(ask1);
        if(con1==1)
        {
            number();
        }
        else
        {
            start();
        }
    }
  void noMedium() throws MalformedURLException{
      Random rn = new Random();
      int min=1;
      int max=100;
      int N[]=new int[22];
      int i =0,randomNum=0;
      for(i = 0;i<22;i++)
      {
      randomNum = rn.nextInt((max - min) + 1) + min;
      N[i]=randomNum;
      
    }
    for(i = 0;i<22;i++)
    {
    for(int j = 1;j<22;j++)
      {
          if(N[i]==N[j]){
          while(N[i]!=N[j])
          {
              N[i]=randomNum = rn.nextInt((max - min) + 1) + min;
          }
        }
      }
    }
    JOptionPane.showMessageDialog(f, "Medium level : " +
                "\n 1: "+N[1] +
                "\n 2: "+N[2] +
                "\n 3: "+N[3] +
                "\n 4: "+N[4] +
                "\n 5: "+N[5] +
                "\n 6: "+N[6] +
                "\n 7: "+N[7] +
                "\n 8: "+N[8] + 
                "\n 9: "+N[9] +
                "\n 10: "+N[10]+
                "\n 11: "+N[11] +
                "\n 12: "+N[12] +
                "\n 13: "+N[13] +
                "\n 14: "+N[14] +
                "\n 15: "+N[15] +
                "\n 16: "+N[16] +
                "\n 17: "+N[17] +
                "\n 18: "+N[18] + 
                "\n 19: "+N[19] +
                "\n 20: "+N[20]);
                int correct=0;
       
        max=20;
        min=1;
                int a[]=new int[100];
        randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[randomNum]+ " present : ", field1,
        "Please enter at which number was "+N[randomNum1]+ " present : ", field2,
        "Please enter at which number was "+N[randomNum2]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[randomNum]+"\n"+s+
                "\n\n"+N[randomNum1]+"\n"+s1+
                "\n\n"+N[randomNum2]+"\n"+s2);
                
        }
        
        String ask1=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to go back to the Main Menu press 0"); 
        con1 = Integer.parseInt(ask1);
        ask1=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to go back to the Main Menu press 0"); 
        con1 = Integer.parseInt(ask1);
        if(con1==1)
        {
            number();
        }
        else
        {
            start();
        }
  }
  void noDif() throws MalformedURLException{
      Random rn = new Random();
      int min=1;
      int max=100;
      int i=0,randomNum=0;
      int N[]=new int[33];
      for(i = 0;i<32;i++)
      {
      randomNum = rn.nextInt((max - min) + 1) + min;
      
      N[i]=randomNum;
      
    }
    for(i = 0;i<32;i++)
    {
    for(int j = 0;j<32;j++)
      {
          if(N[i]==N[j])
          {
              N[i]=randomNum = rn.nextInt((max - min) + 1) + min;
            
        }
      }
    }
    JOptionPane.showMessageDialog(f, "Difficult level : " +
                "\n 1: "+N[1] +
                "\n 2: "+N[2] +
                "\n 3: "+N[3] +
                "\n 4: "+N[4] +
                "\n 5: "+N[5] +
                "\n 6: "+N[6] +
                "\n 7: "+N[7] +
                "\n 8: "+N[8] + 
                "\n 9: "+N[9] +
                "\n 10: "+N[10]+
                "\n 11: "+N[11] +
                "\n 12: "+N[12] +
                "\n 13: "+N[13] +
                "\n 14: "+N[14] +
                "\n 15: "+N[15] +
                "\n 16: "+N[16] +
                "\n 17: "+N[17] +
                "\n 18: "+N[18] + 
                "\n 19: "+N[19] +
                "\n 20: "+N[20]+
                "\n 21: "+N[21] +
                "\n 22: "+N[22] +
                "\n 23: "+N[23] +
                "\n 24: "+N[24] +
                "\n 25: "+N[25] +
                "\n 26: "+N[26] +
                "\n 27: "+N[27] +
                "\n 28: "+N[28] + 
                "\n 29: "+N[29] +
                "\n 30: "+N[30]);
                int correct=0;
                max=30;
                min = 1;
                int a[]=new int[100];
        randomNum = rn.nextInt((max - min) + 1) + min;
        int randomNum1 = rn.nextInt((max - min) + 1) + min;
        while(randomNum1 == randomNum)
        {
            randomNum1 = rn.nextInt((max - min) + 1) + min;
        }
        int randomNum2 = rn.nextInt((max - min) + 1) + min;
                while(randomNum2 == randomNum1 || randomNum2 == randomNum)
        {
            randomNum2 = rn.nextInt((max - min) + 1) + min;
        }
        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField();
        JTextField field3 = new JTextField();
        Object[] message = {
        "Please enter at which number was "+N[randomNum]+ " present : ", field1,
        "Please enter at which number was "+N[randomNum1]+ " present : ", field2,
        "Please enter at which number was "+N[randomNum2]+ " present : ", field3,
        };
        int con1,con2,con3;
        int option = JOptionPane.showConfirmDialog(f, message, "Enter all your values", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION)
        {
            String v1 = field1.getText();
        con1=Integer.parseInt(v1);
        String v2 = field2.getText();
        con2=Integer.parseInt(v2);
        String v3 = field3.getText();
        con3=Integer.parseInt(v3);
        String s,s1,s2,s3;
        if(con1 == randomNum){
        s="Correct Answer !"; 
        correct++;}
        else{
        s= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con1+
                                          "\nCorrect Answer: "+randomNum;}
        if(con2 == randomNum1){
         s1="Correct Answer !"; 
        correct++;
        }
        else{
        s1= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con2+
                                          "\nCorrect Answer: "+randomNum1;}
        if(con3 == randomNum2){
        s2="Correct Answer !"; 
        correct++;}
        else{
        s2= "Sorry your answer was incorrect!"+
                                            "\nYour Answer: "+con3+
                                          "\nCorrect Answer: "+randomNum2;}
                                          JOptionPane.showMessageDialog(f, "Result : " +
                "\n "+N[randomNum]+"\n"+s+
                "\n\n"+N[randomNum1]+"\n"+s1+
                "\n\n"+N[randomNum2]+"\n"+s2);
                
        }
        
        String ask1=JOptionPane.showInputDialog(f, "Score: "+correct+"/3"+
          "\nIf you want to try again press 1 and if you want to go back to the Main Menu press 0"); 
        con1 = Integer.parseInt(ask1);
        if(con1==1)
        {
            number();
        }
        else
        {
            start();
        }
  }
   void number() throws MalformedURLException 
   {
       String ask = JOptionPane.showInputDialog(f, "Please enter your difficulty level : " +
                "\nInput 1 for Easy." +
                "\nInput 2 for Medium." +
                "\nInput 3 for Difficult."+
                "\nInput 4 to go back to the Main Menu.");
        int con=0;
        con = Integer.parseInt(ask);
        if(con==1){
            noEasy();
        }
        if(con==2){
            noMedium();
        }
        if(con==3){
            noDif();
        }
        if(con==4)
        {
            start();
        }
    }
    void start() throws MalformedURLException 
   {
       String ask = JOptionPane.showInputDialog(f, "Please enter which game you want to play : " +
                "\nInput 1 for Object Game." +
                "\nInput 2 for Copy Game." +
                "\nInput 3 for Number Game."+
                "\nInput 4 to Exit.");
        int con=0;
        con = Integer.parseInt(ask);
        MainMemoryGame object = new MainMemoryGame();
        if(con==4)
        {
            JOptionPane.showMessageDialog(f, "Thank you for using our program! Goodbye!");
            System.exit(0);
        }
        if (con == 1) {
            caller();
        } else if (con == 2) {
            copy();
        } 
        else if(con == 3){
            
            number();
        }
        else {
            JOptionPane.showMessageDialog(f, "Please enter correctly");
            start();
        }
        
    }
    void wish() throws MalformedURLException
    {
        GregorianCalendar time = new GregorianCalendar();
        int hour = time.get(Calendar.HOUR_OF_DAY);
        switch(hour/1)
        {
            case 24:
            case 23:
            case 22:
            case 21:
            case 20:
            case 19:
            case 18:
            case 17:
            JOptionPane.showMessageDialog(f,"Good Evening!");
            break;
            case 16:
            case 15:
            case 14:
            case 13:
            case 12:
            JOptionPane.showMessageDialog(f,"Good Afternoon!");
            break;
            case 11:
            case 10:
            case 9:
            case 8:
            case 7:
            case 6:
            case 5:
            case 4:
            case 3:
            case 2:
            case 1: 
            case 0:
            JOptionPane.showMessageDialog(f,"Good Morning!");
            break;
            
        }
    }
    public static void main(String[] args) throws MalformedURLException {
        MainMemoryGame call = new MainMemoryGame();
        call.wish();
        call.start();
    }
        }
