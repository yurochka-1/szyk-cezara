public class Szyfr {

    public static String szyfrujPredstawiajac(String slowo){
        String zaszfrowane = "";
        for (int i = 0; i < slowo.length()-1; i = i+ 2){
            zaszfrowane = zaszfrowane + slowo.charAt(i+1)+slowo.charAt(i);
        }
        if (slowo.length()%2 != 0){
            zaszfrowane = zaszfrowane+slowo.charAt(slowo.length()-1);
        }
        return zaszfrowane;
    }
    public static String szyfrujCezarem(String slowo, int klucz){
        String zaszyfrowany = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        String alfabetPrzesuniety;
        if (klucz<0){
            klucz = - klucz;
            klucz = klucz %26;
            alfabetPrzesuniety = alfabet.substring(alfabet.length()-klucz)+alfabet.substring(0,alfabet.length()-klucz);
        }
        else {
            klucz = klucz % 26;
            alfabetPrzesuniety = alfabet.substring(klucz) + alfabet.substring(0, klucz);
        }
        for (int i = 0; i < slowo.length(); i++) {
            char literka = slowo.charAt(i);
            if (literka == ' ') {
                zaszyfrowany = zaszyfrowany +' ';
            } else {
                int indeks = alfabet.indexOf(literka);
                zaszyfrowany = zaszyfrowany + alfabetPrzesuniety.charAt(indeks);
            }
        }
        return zaszyfrowany;
    }
}
