package helper;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextHelper {

    // Hitung jumlah kata
    public static int hitungKata(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] kata = teks.trim().split("\\s+");
        return kata.length;
    }

    // Hitung jumlah karakter (termasuk spasi)
    public static int hitungKarakter(String teks) {
        if (teks == null) return 0;
        return teks.length();
    }

    // Hitung jumlah kalimat berdasarkan tanda titik, tanda seru, atau tanda tanya
    public static int hitungKalimat(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] kalimat = teks.trim().split("[.!?]+");
        return kalimat.length;
    }

    // Hitung jumlah paragraf berdasarkan enter (baris baru)
    public static int hitungParagraf(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] paragraf = teks.trim().split("\\n+");
        return paragraf.length;
    }

    // Cari kemunculan kata tertentu di dalam teks
    public static int cariKata(String teks, String kataDicari) {
        if (teks == null || kataDicari == null || kataDicari.trim().isEmpty()) return 0;
        int count = 0;
        Pattern p = Pattern.compile("\\b" + Pattern.quote(kataDicari) + "\\b", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(teks);
        while (m.find()) count++;
        return count;
    }

}
