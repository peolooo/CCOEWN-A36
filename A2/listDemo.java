import java.awt.*;
import jaya.applet.*;
/*
<applet code="listDemo" width=300 height=180>
</applet>
*/
public class listDemo extends applet
{
	list os,browser;
	string msg="";
	public void init()
	{
		os=newlist(4,true);
		browser=new list(4,false);
		os.add=("window 98/XP");
		os.add=("window NT/2000");
		os.add=("solaris");
		os.add=("MacOS");
		browser.add("Netscape 3.X");
		browser.add("Netscape 4.X");
		browser.add("Netscape 5.X");
		browser.add("Netscape 6.X");
		browser.add("Internet Explorer 4.0");
		browser.add("Internet Explorer 5.0");
		browser.add("Internet Explorer 6.0");
		browser.add("Lynx 2.4");
		browser.select(1);
		add(os);
		add(browser);
}
public void paint(Graphics g)
{
	int idx[];
	msg ="current os:";
	idx=os.getselected Indexes();
	for(int i=0;i<idx.length;i++)
		msg+=os.getItem(idx[i])+"";
	g.drawstring(msg,6,120);
	msg="current Browser:";
	msg+=browser.getselectedItem();
	g.draxstring(msg,6,140);
	}
}
