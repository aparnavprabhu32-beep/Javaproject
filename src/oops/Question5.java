package oops;

//Create an interface MusicPlayer with methods play,pause,stop.
//Create 2 classes Spotify and YouTubeMusic that implements MusicPlayer.
 interface MusicPlayer
 {
	 void play();
	 void pause();
	 void stop();
 }
 class Spotify implements MusicPlayer
 {

	@Override
	public void play() 
	{
		System.out.println("Play Spotify");
	}

	@Override
	public void pause() 
	{
		System.out.println("Pause Spotify");
	}

	@Override
	public void stop() 
	{
		System.out.println("Stop Spotify");
	}
	 
 }
class YouTubeMusic implements MusicPlayer
{

	@Override
	public void play() 
	{
		System.out.println("Play YouTubeMusic");
	}

	@Override
	public void pause()
	{
		System.out.println("Pause YouTubeMusic");
	}

	@Override
	public void stop() 
	{
		System.out.println("Stop YouTubeMusic");
	}
	
}


public class Question5 {

	public static void main(String[] args) {
		
		Spotify ob=new Spotify();
		ob.play();
		ob.pause();
		ob.stop();
		YouTubeMusic ob1=new YouTubeMusic();
		ob1.play();
		ob1.pause();
		ob1.stop();

	}

}
