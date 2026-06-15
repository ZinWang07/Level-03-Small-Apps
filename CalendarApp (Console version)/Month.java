import java.util.Scanner;

public class Month{
    private int m,y;

    public Month(){
        m = 1;
        y = 2026;
    }
    public Month(int m1, int y1){
        m = m1;
        y = y1;
    }
    public Month(Month a){
        m = a.m;
        y = a.y;
    }
    public String tenThang(){
        return switch (m){
            case 1 -> "Thang 01";
            case 2 -> "Thang 02";
            case 3 -> "Thang 03";
            case 4 -> "Thang 04";
            case 5 -> "Thang 05";
            case 6 -> "Thang 06";
            case 7 -> "Thang 07";
            case 8 -> "Thang 08";
            case 9 -> "Thang 09";
            case 10 -> "Thang 10";
            case 11 -> "Thang 11";
            case 12 -> "Thang 12";
            default -> "Khong hop le";
        };
    }
    public int layThang(){
        return m;
    }
    public int layNam(){
        return y;
    }
    public void nhap(Scanner sc){
        int cnt=0;
        do{
            if(cnt>0) System.out.print("Nhap lai!");
            System.out.print("\nNhap thang: "); m = sc.nextInt();
            System.out.print("Nhap nam: "); y = sc.nextInt();
            cnt++;
        } while(!hopLe());
    }
    public boolean hopLe(){
        return (m>0 && y>0 && m<13);
    }
}