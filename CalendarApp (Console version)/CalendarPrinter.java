public class CalendarPrinter{
    public void inThang(Month thang)
    {
        Date ngayDauThang = new Date(1,thang.layThang(),thang.layNam());
        int thuDau = ngayDauThang.maThu();
        int cot = (thuDau + 5)%7;
        int soNgay = ngayDauThang.soNgayTrongThang();
        
        System.out.println("Thang hien tai: " + thang.tenThang() + " " + thang.layNam());
        String thu[] = {"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
        for(String s: thu) System.out.printf("%4s",s);
        System.out.println();
        
        for(int i=0;i<cot;i++) System.out.printf("%4s","");
        for(int ngay = 1; ngay <= soNgay; ngay++)
        {
            System.out.printf("%4d",ngay);
            cot++;
            if(cot==7)
            {
                System.out.println();
                cot=0;
            }
        }
        if(cot!=0) System.out.println();
    }

    public void inLichNam(Year nam)
    {
        for(int i=1;i<=12;i++){
            Month thang = new Month(i,nam.layNam());
            inThang(thang);
            System.out.println();
        }
    }
}