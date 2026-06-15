import java.util.Scanner;

public class CalendarApp{
    public static Scanner sc = new Scanner(System.in);

    public void hienMenu(){
        System.out.print("===== CALENDAR APP =====\n");
        System.out.println("\n1. Kiem tra thu cua mot ngay.");
        System.out.println("2. Kiem tra nam nhuan.");
        System.out.println("3. Hien lich cua thang.");
        System.out.println("4. Hien lich cua nam.");
        System.out.println("\n0. Thoat.\n");
        System.out.print("Lua chon cua ban: ");
    }
    public static void main(String args[]){
        int luachon;
        while(true)
        {
            CalendarApp app = new CalendarApp();
            app.hienMenu();
            String s = sc.nextLine();
            try {
                luachon = Integer.parseInt(s);
            }
            catch(NumberFormatException ex) {
                System.out.println("Vui long nhap mot so!");
                sc.nextLine();
                continue;
            }

            if(!((luachon>=0) && (luachon<5))) break;
            else if(luachon==0)
            {
                System.out.println("\nDang thoat ung dung. Hen gap lai!\n\n");
                break;
            }
            else
            {
                switch (luachon)
                {
                    case 1 -> {
                        System.out.println("1. Kiem tra thu cua mot ngay.");
                        System.out.print("Vui long nhap ngay thang nam can kiem tra: ");
                        Date a = new Date();
                        a.nhap(sc);
                        System.out.println("Ngay " + a + " la " + a.ngayTrongTuan());
                    }
                    case 2 -> {
                        System.out.println("2. Kiem tra nam nhuan.");
                        System.out.print("Vui long nhap nam can kiem tra: ");
                        Year a = new Year();
                        a.nhap(sc);
                        if(a.laNamNhuan()) System.out.println("Nam " + a.layNam() + " la nam nhuan!");
                        else System.out.println("Nam " + a.layNam() + " khong phai la nam nhuan!");
                    }
                    case 3 -> {
                        System.out.println("3. Hien lich cua thang.");
                        System.out.print("Vui long nhap thang can hien thi: ");
                        Month a = new Month();
                        a.nhap(sc);
                        CalendarPrinter xuat = new CalendarPrinter();
                        xuat.inThang(a);
                    }
                }

                System.out.println("\nNhan Enter de tiep tuc...");
                sc.nextLine(); // ăn ký tự '\n' còn dư
                sc.nextLine(); // chờ Enter

                for(int i=0;i<30;i++) //xóa màn hình vì Java ko hỗ trợ:v
                    System.out.println();
            }
        }
    }
}