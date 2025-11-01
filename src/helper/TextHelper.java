package helper;

public class TextHelper {

    public static int hitungKata(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] kata = teks.trim().split("\\s+");
        return kata.length;
    }

    public static int hitungKarakter(String teks) {
        return teks.length();
    }

    public static int hitungKalimat(String teks) {
        if (teks == null || teks.isEmpty()) return 0;
        String[] kalimat = teks.split("[.!?]+");
        return kalimat.length;
    }

    public static int hitungParagraf(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] paragraf = teks.trim().split("\\n+");
        return paragraf.length;
    }

    public static int cariKata(String teks, String kata) {
        if (teks == null || kata == null || kata.trim().isEmpty()) return 0;
        int count = 0;
        for (String w : teks.split("\\s+")) {
            if (w.equalsIgnoreCase(kata)) count++;
        }
        return count;
    }
}
