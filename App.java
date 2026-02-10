import java.lang.Math;

class bidangDuaDimensi{
    protected String nama;

    public bidangDuaDimensi(String nama){
        this.nama = nama;
    }
    public void info(){
        System.out.println(this.nama);
    }
    public void luas(){}
}

class bujurSangkar extends bidangDuaDimensi{
    protected int sisi;
    public bujurSangkar(String nama, int sisi){
        super(nama);
        this.sisi = sisi;
    }
    @Override
    public void luas(){
        int L = sisi * sisi;
        System.out.println("Luas : " + L);
    }
}

class Lingkaran extends bidangDuaDimensi{
    protected int jari;
    public Lingkaran(String nama, int jari){
        super(nama);
        this.jari = jari;
    }
    @Override
    public void luas(){
        double L = Math.PI*jari * jari;
        System.out.println("Luas : " + L);
    }
}

public class App {
    public static void main(String[] args){
        bujurSangkar bs = new bujurSangkar("Bujur Sangkar", 4);
        bs.info();
        bs.luas();

        Lingkaran l = new Lingkaran("Lingkaran" , 3);
        l.info();
        l.luas();
    }
}
