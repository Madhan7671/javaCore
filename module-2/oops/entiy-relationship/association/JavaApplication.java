class JavaApplication{
	public static void execution(){
		Engine engine=new Engine(1200,4,33432);
	Mediaplayer mediaplayer=new Mediaplayer("Sony",12099.00,"Germany");
	Car car=new Car("Kia-Carnival","Black","India",30.5656,engine);
	car.displayCarinfo();
	car.getengine().displayEngine();

	car.setmediaplayer(mediaplayer);
	car.getmediaplayer().displaymediaplayer();
}
}