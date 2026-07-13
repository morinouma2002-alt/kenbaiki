package 券売機;
import java.util.Scanner;

public class Main {
	
	public static boolean found=true;
	
	public static void main(Scanner sc,String []args) {
		System.out.println("入力してください");
		int menu =sc.nextInt();
		
		int pay =Integer.parseInt(args[0]);
		System.out.println("あなたの所持金は"+pay+"\\です");
		
		int price =0;
		switch(menu) {
		case 1:
			System.out.println("ラーメン　580円");
			price+=580;
			break;
		case 2:
			System.out.println("うどん 480円");
			price+=480;
			
			break;
		case 3:
			System.out.println("そば　500円");
			price+=500;
			break;
		default:
			System.out.println("その番号はありません");		
		}
		
		if(price==0) {
			found=false;
		}
		
		if(found) {
			System.out.println("おつりは"+(pay-price)+"\\です");
		}else {
			System.out.println("おつりがないので計算はできません");
		}
	}
}
