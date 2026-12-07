package text.kadai_015;

public class CarExec_Chapter15 {

	public static void main(String[] args) {
		//車クラスのインスタンスを作成する
		Car_Chapter15 car = new Car_Chapter15(1,10);
		//ギアチェンジ
		car.changeGear(3);
		//速度を表示
		car.run();

	}

}
