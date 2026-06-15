import java.util.Scanner;

public class Year{
    private int y;

    public Year(){
        y = 2026;
    }
    public Year(int y1){
        y = y1;
    }
    public Year(Year a){
        y = a.y;
    }
    @Override
    public String toString(){
        return "y";
    }
    public int layNam(){
        return y;
    }
    public void nhap(Scanner sc){
        int cnt=0;
        do{
            if(cnt>0) System.out.print("Nhap lai!");
            System.out.print("\nNhap nam: "); y = sc.nextInt();
            cnt++;
        } while(!hopLe());
    }
    
    public boolean hopLe(){
        return (y>0);
    }
    
    public boolean laNamNhuan(){
        return ((y % 4 == 0) && (y % 100 != 0)) || (y % 400 == 0);
    }
}