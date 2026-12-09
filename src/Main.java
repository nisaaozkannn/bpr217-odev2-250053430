public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Odev 2 | Hayriye Nisa Ozkan | 250053430");

        Gonderi[] gonderiler = {
                new StandartGonderi("KG100001", "Ahmet Yilmaz", "Mehmet Demir", 3.0),
                new StandartGonderi("KG100002", "Ayse Kaya", "Can Ozturk", 5.0),
                new EkspresGonderi("KG200001", "Zeynep Arslan", "Elif Yildiz", 2.0, true),
                new EkspresGonderi("KG200002", "Burak Celik", "Deniz Koc", 4.0, false),
                new SogukZincirGonderi("KG300001", "Medikal Depo", "Sifa Eczanesi", 6.0, -10),
                new SogukZincirGonderi("KG300002", "Taze Gida", "Merve Sahin", 4.5, 4),
                new UluslararasiGonderi("KG400001", "Selin Korkmaz", "Lukas Weber", 2.5, "Almanya", 300.0),
                new UluslararasiGonderi("KG400002", "Emre Aydin", "Chloe Martin", 3.0, "Fransa", 250.0)
        };

        for (Gonderi gonderi : gonderiler) {
            gonderi.etiketYazdir();
        }

        double toplamCiro = 0;
        int toplamGun = 0;
        Gonderi enPahali = gonderiler[0];

        for (Gonderi gonderi : gonderiler) {
            double ucret = gonderi.ucretHesapla();
            toplamCiro += ucret;
            toplamGun += gonderi.teslimGunu();
            if (ucret > enPahali.ucretHesapla()) {
                enPahali = gonderi;
            }
        }

        double ortalamaGun = (double) toplamGun / gonderiler.length;

        System.out.println + toplamCiro);
        System.out.println + enPahali.getTakipNo());
        System.out.println;

        int ayniGunSayisi = 0;
        for (Gonderi gonderi : gonderiler) {
            if (gonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderi;
                if (ekspres.isAyniGun()) {
                    ayniGunSayisi++;
                }
            }
        }

        System.out.println;
        System.out.println("Indirimli Ucret (%15): " + gonderiler[0].ucretHesapla(15));

        // new Gonderi("KG000001", "Ali Kaya", "Ayse Demir", 2.0);
    }
}
