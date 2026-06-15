import java.util.Scanner;

public class Date{
    private int d,m,y;

    public Date(){
        d = 1;
        m = 1;
        y = 2026;
    }
    public Date(int d1, int m1, int y1){
        d = d1;
        m = m1;
        y = y1;
    }
    public Date(Date a){
        d = a.d;
        m = a.m;
        y = a.y;
    }
    public void xuat(){
        System.out.printf("%02d/%02d/%d\n",d,m,y);
    }
    @Override
    public String toString(){
        return d + "/" + m + "/" + y;
    }

    public void nhap(Scanner sc){
        int cnt=0;
        do{
            if(cnt>0) System.out.print("Nhap lai!");
            System.out.print("\nNhap ngay: "); d = sc.nextInt();
            System.out.print("Nhap thang: "); m = sc.nextInt();
            System.out.print("Nhap nam: "); y = sc.nextInt();
            cnt++;
        } while(!hopLe());
    }

    public boolean laNamNhuan(){
        return ((y % 4 == 0) && (y % 100 != 0)) || (y % 400 == 0);
    }

    public boolean hopLe(){
        if(y<=0 || ((m<1) || (m>12))) return false;
        int max[] = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if(laNamNhuan()) max[2] = 29;
        return (d>=1 && d<=max[m]);
    }

    public int soNgayTrongThang(){
        if(!hopLe()) return -1;
        int thang[] = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if(laNamNhuan()) thang[2] = 29;
        return thang[m];
    }
    
    public int maThu(){
        if(!hopLe()) return -1;
        int thang = m, nam = y;
        if(thang==1)
        {
            thang=13;
            nam--;
        }
        else if(thang==2)
        {
            thang=14;
            nam--;
        }
        int k = nam%100, j = nam/100;
        int h = (d+(13*(thang+1))/5 + k + (k/4) + (j/4) - 2*j) % 7;

        if(h < 0) h+=7;
        return h;
    }

    public String ngayTrongTuan(){ //Cong thuc Zeller
        return switch (maThu()) {
            case 0 -> "T7";
            case 1 -> "CN";
            case 2 -> "T2";
            case 3 -> "T3";
            case 4 -> "T4";
            case 5 -> "T5";
            case 6 -> "T6";
            default -> "Khong hop le";
        };
    }

    public Date ngayHomSau(){
        Date a = new Date(d,m,y);
        a.d++;
        if(!a.hopLe())
        {
            a.d = 1;
            a.m++;
            if(!a.hopLe())
            {
                a.m = 1;
                a.y++;
            }
        }
        return a;
    }
    public Date congNgay(int n){
        Date a = new Date(d,m,y);
        for(int i=0;i<n;i++)
            a = a.ngayHomSau();
        return a;
    }
}