package com.oplus.gallery.business_lib.model.data.config;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.StringTokenizer;

/* loaded from: classes8.dex */
public final class IniEditor {
    public static final a d = new a();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f13576a = new HashMap();
    public final LinkedList b = new LinkedList();
    public final d c = new d();

    /* loaded from: classes8.dex */
    public static class NoSuchSectionException extends RuntimeException {
        public NoSuchSectionException() {
        }

        public NoSuchSectionException(String str) {
            super(str);
        }
    }

    /* loaded from: classes8.dex */
    public class a {
        public final String toString() {
            return "";
        }
    }

    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f13577a;
        public final char b;

        public b(String str, char c) {
            this.f13577a = str.trim();
            this.b = c;
        }

        public final String toString() {
            return this.b + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + this.f13577a;
        }
    }

    /* loaded from: classes8.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f13578a;
        public String b;
        public final char c;
        public final d d;

        public c(String str, String str2, char c, d dVar) {
            boolean z = false;
            if (!str.trim().equals("") && str.indexOf(c) < 0) {
                z = true;
            }
            if (z) {
                this.f13578a = str;
                this.c = c;
                this.d = dVar;
                a(str2);
                return;
            }
            throw new IllegalArgumentException("Illegal option name:".concat(str));
        }

        public final void a(String str) {
            if (str == null) {
                this.b = str;
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str.trim(), "\n\r");
            StringBuffer stringBuffer = new StringBuffer();
            while (stringTokenizer.hasMoreTokens()) {
                stringBuffer.append(stringTokenizer.nextToken());
            }
            this.b = stringBuffer.toString();
        }

        public final String toString() {
            String str = this.b;
            StringBuilder sb = new StringBuilder();
            String[] strArr = this.d.f13579a;
            sb.append(strArr[0]);
            sb.append(this.f13578a);
            sb.append(strArr[1]);
            sb.append(this.c);
            sb.append(strArr[2]);
            sb.append(str);
            sb.append(strArr[3]);
            return sb.toString();
        }
    }

    /* loaded from: classes8.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final String[] f13579a;

        public d() {
            String[] strArr = {"", "", "", ""};
            StringBuffer stringBuffer = new StringBuffer();
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < 8; i2++) {
                char charAt = "%s %s %s".charAt(i2);
                if (charAt != '%') {
                    if (charAt != 's') {
                        if (!z) {
                            stringBuffer.append("%s %s %s".charAt(i2));
                        } else {
                            throw new IllegalArgumentException("Illegal option format. Unknown format specifier.");
                        }
                    } else if (!z) {
                        stringBuffer.append("s");
                    } else if (i < 4) {
                        strArr[i] = stringBuffer.toString();
                        i++;
                        stringBuffer = new StringBuffer();
                        z = false;
                    } else {
                        throw new IllegalArgumentException("Illegal option format. Too many %s placeholders.");
                    }
                } else if (z) {
                    stringBuffer.append("%");
                    z = false;
                } else {
                    z = true;
                }
            }
            if (i == 3) {
                strArr[i] = stringBuffer.toString();
                this.f13579a = strArr;
                return;
            }
            throw new IllegalArgumentException("Illegal option format. Not enough %s placeholders.");
        }
    }

    /* loaded from: classes8.dex */
    public static class e {
        public static final char[] h = {'=', COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR};
        public static final char[] i = {'#', ';'};
        public static final char[] j = {' ', '\t'};
        public static final char[] k = {'[', ']'};

        /* renamed from: a  reason: collision with root package name */
        public final HashMap f13580a;
        public final LinkedList b;
        public final char[] c;
        public final char[] d;
        public final char[] e;
        public final boolean f;
        public d g;

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0027  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x005d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e(java.lang.String r5, char[] r6, boolean r7) {
            /*
                r4 = this;
                r4.<init>()
                java.lang.String r0 = r5.trim()
                java.lang.String r1 = ""
                boolean r0 = r0.equals(r1)
                r1 = 2
                r2 = 0
                if (r0 == 0) goto L_0x0012
                goto L_0x001f
            L_0x0012:
                r0 = r2
            L_0x0013:
                if (r0 >= r1) goto L_0x0024
                char[] r3 = com.oplus.gallery.business_lib.model.data.config.IniEditor.e.k
                char r3 = r3[r0]
                int r3 = r5.indexOf(r3)
                if (r3 < 0) goto L_0x0021
            L_0x001f:
                r0 = r2
                goto L_0x0025
            L_0x0021:
                int r0 = r0 + 1
                goto L_0x0013
            L_0x0024:
                r0 = 1
            L_0x0025:
                if (r0 == 0) goto L_0x005d
                r4.f = r7
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
                r4.f13580a = r5
                java.util.LinkedList r5 = new java.util.LinkedList
                r5.<init>()
                r4.b = r5
                char[] r5 = com.oplus.gallery.business_lib.model.data.config.IniEditor.e.h
                r4.c = r5
                if (r6 != 0) goto L_0x003f
                char[] r6 = com.oplus.gallery.business_lib.model.data.config.IniEditor.e.i
            L_0x003f:
                com.oplus.gallery.business_lib.model.data.config.IniEditor$d r7 = new com.oplus.gallery.business_lib.model.data.config.IniEditor$d
                r7.<init>()
                r4.g = r7
                char[] r7 = new char[r1]
                r4.d = r7
                java.lang.System.arraycopy(r5, r2, r7, r2, r1)
                int r5 = r6.length
                char[] r5 = new char[r5]
                r4.e = r5
                int r4 = r6.length
                java.lang.System.arraycopy(r6, r2, r5, r2, r4)
                java.util.Arrays.sort(r7)
                java.util.Arrays.sort(r5)
                return
            L_0x005d:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "Illegal section name:"
                java.lang.String r5 = r6.concat(r5)
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.config.IniEditor.e.<init>(java.lang.String, char[], boolean):void");
        }

        public final void a(String str, char c, String str2) {
            String str3;
            boolean z = this.f;
            if (!z) {
                str = str.toLowerCase();
            }
            String trim = str.trim();
            HashMap hashMap = this.f13580a;
            if (!z) {
                str3 = trim.toLowerCase();
            } else {
                str3 = trim;
            }
            if (hashMap.containsKey(str3.trim())) {
                ((c) hashMap.get(trim)).a(str2);
                return;
            }
            c cVar = new c(trim, str2, c, this.g);
            hashMap.put(trim, cVar);
            this.b.add(cVar);
        }
    }

    public final String a(String str, String str2) {
        String str3;
        String str4;
        HashMap hashMap = this.f13576a;
        if (!hashMap.containsKey(str.toLowerCase().trim())) {
            return null;
        }
        e eVar = (e) hashMap.get(str.toLowerCase().trim());
        HashMap hashMap2 = eVar.f13580a;
        if (!eVar.f) {
            str3 = str2.toLowerCase();
        } else {
            str3 = str2;
        }
        if (!hashMap2.containsKey(str3.trim())) {
            return null;
        }
        boolean z = eVar.f;
        if (!z) {
            str2 = str2.toLowerCase();
        }
        String trim = str2.trim();
        HashMap hashMap3 = eVar.f13580a;
        if (!z) {
            str4 = trim.toLowerCase();
        } else {
            str4 = trim;
        }
        if (hashMap3.containsKey(str4.trim())) {
            return ((c) hashMap3.get(trim)).b;
        }
        return null;
    }

    public final void b(InputStream inputStream) {
        String readLine;
        boolean z;
        int indexOf;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        String str = null;
        while (bufferedReader.ready() && (readLine = bufferedReader.readLine()) != null) {
            String trim = readLine.trim();
            int length = trim.length();
            HashMap hashMap = this.f13576a;
            if (length > 0 && trim.charAt(0) == '[' && (indexOf = trim.indexOf(93)) >= 0) {
                str = trim.substring(1, indexOf);
                String trim2 = str.toLowerCase().trim();
                if (!hashMap.containsKey(trim2.toLowerCase().trim())) {
                    e eVar = new e(trim2, null, false);
                    eVar.g = this.c;
                    hashMap.put(trim2, eVar);
                    this.b.add(trim2);
                }
            }
            if (str != null) {
                e eVar2 = (e) hashMap.get(str.toLowerCase().trim());
                eVar2.getClass();
                while (true) {
                    if (bufferedReader.ready()) {
                        bufferedReader.mark(1024);
                        String readLine2 = bufferedReader.readLine();
                        if (readLine2 == null) {
                            break;
                        }
                        String trim3 = readLine2.trim();
                        if (trim3.length() > 0 && trim3.charAt(0) == '[') {
                            bufferedReader.reset();
                            break;
                        }
                        boolean equals = trim3.equals("");
                        LinkedList linkedList = eVar2.b;
                        if (equals) {
                            linkedList.add(d);
                        } else {
                            char charAt = trim3.charAt(0);
                            char[] cArr = eVar2.e;
                            int binarySearch = Arrays.binarySearch(cArr, charAt);
                            if (binarySearch >= 0) {
                                String substring = trim3.substring(1);
                                char c2 = cArr[binarySearch];
                                StringTokenizer stringTokenizer = new StringTokenizer(substring.trim(), "\n\r");
                                while (stringTokenizer.hasMoreTokens()) {
                                    linkedList.add(new b(stringTokenizer.nextToken(), c2));
                                }
                            } else {
                                int length2 = trim3.length();
                                int i = -1;
                                int i2 = -1;
                                for (int i3 = 0; i3 < length2 && i < 0; i3++) {
                                    if (Arrays.binarySearch(eVar2.d, trim3.charAt(i3)) < 0) {
                                        if (Arrays.binarySearch(e.j, trim3.charAt(i3)) >= 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z && i2 >= 0) {
                                            break;
                                        } else if (z) {
                                            i2 = i3;
                                        }
                                    } else {
                                        i = i3;
                                    }
                                }
                                if (i != 0) {
                                    if (i < 0) {
                                        char[] cArr2 = eVar2.c;
                                        if (i2 < 0) {
                                            eVar2.a(trim3, cArr2[0], "");
                                        } else {
                                            eVar2.a(trim3.substring(0, i2), cArr2[0], trim3.substring(i2 + 1));
                                        }
                                    } else {
                                        eVar2.a(trim3.substring(0, i), trim3.charAt(i), trim3.substring(i + 1));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
