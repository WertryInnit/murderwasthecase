package com.example.myapplication;

public class Kalkulator {
    public static String zDziesietnegoNainnySystem(int liczbaDziesietnie, int system){
        String wynik = "";
        while(liczbaDziesietnie > 0){
            int cyfra = liczbaDziesietnie%system;

            liczbaDziesietnie = liczbaDziesietnie/system;
            if(cyfra > 9){
                wynik = (char)(cyfra+55)+wynik;
            }else {
                wynik = cyfra + wynik;
            }

        }
        return wynik;

    }
    public  static int naDziesietnyZinnegoSystemu(String liczbaInna, int system){
        int wynik = 0;
        int potega = 1;
        for (int i = liczbaInna.length()-1; i >= 0  ; i--) {
            int cyfra = Integer.parseInt(liczbaInna.charAt(i)+"", 16);
            wynik = wynik + potega * cyfra;
            potega = potega * system;
        }
        return wynik;
    }
}
