package text.kadai_015;

public class Car_Chapter15 {
	//フィールド
	private int gear =1;
	private int speed = 10;
	
	//コンストラクタ（初期化処理）
	public Car_Chapter15(int gear,int speed) {
		this.gear = gear;
		this.speed = speed;	
		
	}
	
	public void changeGear(int afterGear) {
		//ギアの値により速度を変える
		System.out.println("ギア" + gear + "から" + afterGear + "に切り替えました");
		gear = afterGear;
		
	}

	
	public void run() {
		//ギアチェンジ後の速度を表示する
		//ギアによってスピードを設定する
		switch(gear) {
		case 1 -> speed = 10;
		case 2 -> speed = 20;
		case 3 -> speed = 30;
		case 4 -> speed = 40;
		case 5 -> speed = 50;
		default -> speed = 10;
		}
		System.out.println("速度は時速" + speed + "kmです");
	}
	
}
