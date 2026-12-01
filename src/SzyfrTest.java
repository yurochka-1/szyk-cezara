import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void testSzyfrujPrzedstawieniowoJezeliPustSlowo(){
        Assertions.assertEquals("",Szyfr.szyfrujPredstawiajac(""));
    }

    @Test
    void getTestSzyfrujPrzedstawieniowoDlugoscParzysta(){
        Assertions.assertEquals("badc", Szyfr.szyfrujPredstawiajac("abcd"));
    }

    @Test
    void getTestSzyfrujPrzedstawieniowoDlugoscNieParzysta(){
        Assertions.assertEquals("badce", Szyfr.szyfrujPredstawiajac("abcde"));
    }







    @org.junit.jupiter.api.Test
    void szyfrujCezaremJezeliPusteSlowo() {
        Assertions.assertEquals("", Szyfr.szyfrujCezarem("", 232));
    }

    @Test
    void testSzyfrujCezaremJezeliDanePodstawoweKluczkrotszeOdAlfabetu(){
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 3));
    }

    @Test
    void testSzyfrujCezaremJezeliZawijanie(){
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz", 3));
    }
    @Test
    void testSzyfrujCezaremJezeliOdszyfrowanie(){
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("def", -3));
    }
    @Test
    void SzyfrujCezaremJezeliKluczWiekszyNizDlugoscAlfabetu(){
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 29));
    }
    @Test
    void testSzyfrujCezeremJezeliSpacja(){
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem("ab cd", 2));
    }
}