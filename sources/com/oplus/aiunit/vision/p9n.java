package com.oplus.aiunit.vision;

import java.util.HashSet;
import org.apache.commons.codec.language.Soundex;

/* compiled from: Utils.java */
/* loaded from: classes.dex */
public final class p9n {
    public static boolean[] b = new boolean[256];

    /* renamed from: a  reason: collision with root package name */
    public static boolean[] f8401a = new boolean[256];

    /* compiled from: Utils.java */
    /* loaded from: classes.dex */
    public static class a extends HashSet<String> {
        public a() {
            add("xmpDM:album");
            add("xmpDM:altTapeName");
            add("xmpDM:altTimecode");
            add("xmpDM:artist");
            add("xmpDM:cameraAngle");
            add("xmpDM:cameraLabel");
            add("xmpDM:cameraModel");
            add("xmpDM:cameraMove");
            add("xmpDM:client");
            add("xmpDM:comment");
            add("xmpDM:composer");
            add("xmpDM:director");
            add("xmpDM:directorPhotography");
            add("xmpDM:engineer");
            add("xmpDM:genre");
            add("xmpDM:good");
            add("xmpDM:instrument");
            add("xmpDM:logComment");
            add("xmpDM:projectName");
            add("xmpDM:releaseDate");
            add("xmpDM:scene");
            add("xmpDM:shotDate");
            add("xmpDM:shotDay");
            add("xmpDM:shotLocation");
            add("xmpDM:shotName");
            add("xmpDM:shotNumber");
            add("xmpDM:shotSize");
            add("xmpDM:speakerPlacement");
            add("xmpDM:takeNumber");
            add("xmpDM:tapeName");
            add("xmpDM:trackNumber");
            add("xmpDM:videoAlphaMode");
            add("xmpDM:videoAlphaPremultipleColor");
        }
    }

    static {
        boolean z;
        char c = 0;
        while (true) {
            boolean[] zArr = b;
            if (c < zArr.length) {
                boolean[] zArr2 = f8401a;
                boolean z2 = true;
                if (c == ':' || (('A' <= c && c <= 'Z') || c == '_' || (('a' <= c && c <= 'z') || ((192 <= c && c <= 214) || ((216 <= c && c <= 246) || (248 <= c && c <= 255)))))) {
                    z = true;
                } else {
                    z = false;
                }
                zArr2[c] = z;
                if (!z && c != '-' && c != '.' && (('0' > c || c > '9') && c != 183)) {
                    z2 = false;
                }
                zArr[c] = z2;
                c = (char) (c + 1);
            } else {
                new a();
                return;
            }
        }
    }

    public static boolean a(char c) {
        if ((c > 31 && c != 127) || c == '\t' || c == '\n' || c == '\r') {
            return false;
        }
        return true;
    }

    public static boolean b(char c) {
        if ((c > 255 || !b[c]) && !c(c) && ((c < 768 || c > 879) && (c < 8255 || c > 8256))) {
            return false;
        }
        return true;
    }

    public static boolean c(char c) {
        if ((c > 255 || !f8401a[c]) && ((c < 256 || c > 767) && ((c < 880 || c > 893) && ((c < 895 || c > 8191) && ((c < 8204 || c > 8205) && ((c < 8304 || c > 8591) && ((c < 11264 || c > 12271) && ((c < 12289 || c > 55295) && ((c < 63744 || c > 64975) && ((c < 65008 || c > 65533) && (c < 0 || c > 65535))))))))))) {
            return false;
        }
        return true;
    }

    public static boolean d(String str) {
        if (str.length() > 0 && (!c(str.charAt(0)) || str.charAt(0) == ':')) {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            if (!b(str.charAt(i)) || str.charAt(i) == ':') {
                return false;
            }
        }
        return true;
    }

    public static String e(String str) {
        if ("x-default".equals(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != ' ') {
                if (charAt == '-' || charAt == '_') {
                    stringBuffer.append(Soundex.SILENT_MARKER);
                    i++;
                } else if (i != 2) {
                    stringBuffer.append(Character.toLowerCase(str.charAt(i2)));
                } else {
                    stringBuffer.append(Character.toUpperCase(str.charAt(i2)));
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String[] f(String str) {
        int i;
        int indexOf = str.indexOf(61);
        if (str.charAt(1) == '?') {
            i = 2;
        } else {
            i = 1;
        }
        String substring = str.substring(i, indexOf);
        int i2 = indexOf + 1;
        char charAt = str.charAt(i2);
        int i3 = i2 + 1;
        int length = str.length() - 2;
        StringBuffer stringBuffer = new StringBuffer(length - indexOf);
        while (i3 < length) {
            stringBuffer.append(str.charAt(i3));
            i3++;
            if (str.charAt(i3) == charAt) {
                i3++;
            }
        }
        return new String[]{substring, stringBuffer.toString()};
    }
}
