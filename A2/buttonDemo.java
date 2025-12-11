import java.awt.*;
import java.awt.event.*;

public class buttonDemo extends Frame implements ActionListener{ 
{
checkbox win98 , winNT,solaris,mac;
checkboxgroup cbg;
Applet
{
string msg="";
Buttonyes,no,maybe;
public void init()
{
yes = new Button("yes");
no = new Button("No");
maybe = new Button("Understand");
add(yes);
add(no);
add(maybe);
}
pubic void paint(Graphics g)
{
g.drawString(msg,6,100);
}
pubic void init()
{
cbg = new checkboxgroup();
win98 = new checkbox("Window 98/XP",cbg,true);
winNT = new checkbox("Window NT/2000",cbg,false);
solaris = new checkbox("solaris",cbg,false);
mac = new checkbox("mac OS");
add(win98);
add(winNT);
add(solaris);
add(mac);
}
public void point(Graphics g)
{
msg="current selection";
msg+=cbg.getselectedcheckboxU.getlabel();
g.draw string(msg,6,100);
}
}



