package oops;
//create an interface TvRemote and use it to inherit another interface SmartTvRemote.Create a class Tv which implements Smarttv remote interface

interface TvRemote 
{
    void on();
    void off();
    void channelup();
    void channeldown();
}

interface SmartTvRemote extends TvRemote 
{
    void youtube();
}

class Tv implements SmartTvRemote
{

	@Override
	public void on() 
	{
		System.out.println("Remote on");
	}

	@Override
	public void off() 
	{
		System.out.println("Remote off");
	}

	@Override
	public void channelup() 
	{
		System.out.println("Channel up");
	}

	@Override
	public void channeldown() 
	{
		System.out.println("Channel down");
	}

	@Override
	public void youtube() 
	{
		System.out.println("Youtube");
	}

	
}

public class Question4 {

	public static void main(String[] args) {

		Tv ob = new Tv();
        ob.on();
        ob.channeldown();
        ob.channelup();
        ob.off();
        ob.youtube();

	}

}
