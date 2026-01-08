package com.airbnb.lottie.parser.moshi;

import com.oplus.aiunit.vision.ldb;
import com.oplus.aiunit.vision.ndb;
import com.oplus.aiunit.vision.zm7;
import java.io.Closeable;
import java.util.Arrays;
import okio.Options;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes.dex */
public abstract class JsonReader implements Closeable {
    public static final String[] e = new String[128];

    /* renamed from: a  reason: collision with root package name */
    public int f471a;
    public int[] b = new int[32];
    public String[] c = new String[32];
    public int[] d = new int[32];

    /* loaded from: classes.dex */
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String[] f472a;
        public final Options b;

        public a(String[] strArr, Options options) {
            this.f472a = strArr;
            this.b = options;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x0069, TryCatch #0 {IOException -> 0x0069, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:19:0x003a, B:20:0x003d, B:21:0x0042, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.airbnb.lottie.parser.moshi.JsonReader.a a(java.lang.String... r12) {
            /*
                int r0 = r12.length     // Catch: IOException -> 0x0069
                okio.ByteString[] r0 = new okio.ByteString[r0]     // Catch: IOException -> 0x0069
                okio.Buffer r1 = new okio.Buffer     // Catch: IOException -> 0x0069
                r1.<init>()     // Catch: IOException -> 0x0069
                r2 = 0
                r3 = r2
            L_0x000a:
                int r4 = r12.length     // Catch: IOException -> 0x0069
                if (r3 >= r4) goto L_0x0059
                r4 = r12[r3]     // Catch: IOException -> 0x0069
                java.lang.String[] r5 = com.airbnb.lottie.parser.moshi.JsonReader.e     // Catch: IOException -> 0x0069
                r6 = 34
                r1.writeByte(r6)     // Catch: IOException -> 0x0069
                int r7 = r4.length()     // Catch: IOException -> 0x0069
                r8 = r2
                r9 = r8
            L_0x001c:
                if (r8 >= r7) goto L_0x0045
                char r10 = r4.charAt(r8)     // Catch: IOException -> 0x0069
                r11 = 128(0x80, float:1.8E-43)
                if (r10 >= r11) goto L_0x002b
                r10 = r5[r10]     // Catch: IOException -> 0x0069
                if (r10 != 0) goto L_0x0038
                goto L_0x0042
            L_0x002b:
                r11 = 8232(0x2028, float:1.1535E-41)
                if (r10 != r11) goto L_0x0032
                java.lang.String r10 = "\\u2028"
                goto L_0x0038
            L_0x0032:
                r11 = 8233(0x2029, float:1.1537E-41)
                if (r10 != r11) goto L_0x0042
                java.lang.String r10 = "\\u2029"
            L_0x0038:
                if (r9 >= r8) goto L_0x003d
                r1.writeUtf8(r4, r9, r8)     // Catch: IOException -> 0x0069
            L_0x003d:
                r1.writeUtf8(r10)     // Catch: IOException -> 0x0069
                int r9 = r8 + 1
            L_0x0042:
                int r8 = r8 + 1
                goto L_0x001c
            L_0x0045:
                if (r9 >= r7) goto L_0x004a
                r1.writeUtf8(r4, r9, r7)     // Catch: IOException -> 0x0069
            L_0x004a:
                r1.writeByte(r6)     // Catch: IOException -> 0x0069
                r1.readByte()     // Catch: IOException -> 0x0069
                okio.ByteString r4 = r1.readByteString()     // Catch: IOException -> 0x0069
                r0[r3] = r4     // Catch: IOException -> 0x0069
                int r3 = r3 + 1
                goto L_0x000a
            L_0x0059:
                com.airbnb.lottie.parser.moshi.JsonReader$a r1 = new com.airbnb.lottie.parser.moshi.JsonReader$a     // Catch: IOException -> 0x0069
                java.lang.Object r12 = r12.clone()     // Catch: IOException -> 0x0069
                java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: IOException -> 0x0069
                okio.Options r0 = okio.Options.of(r0)     // Catch: IOException -> 0x0069
                r1.<init>(r12, r0)     // Catch: IOException -> 0x0069
                return r1
            L_0x0069:
                r12 = move-exception
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>(r12)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.a.a(java.lang.String[]):com.airbnb.lottie.parser.moshi.JsonReader$a");
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            e[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public final void G0(int i) {
        int i2 = this.f471a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 != 256) {
                this.b = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.c;
                this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.d;
                this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new ldb("Nesting too deep at " + getPath());
            }
        }
        int[] iArr3 = this.b;
        int i3 = this.f471a;
        this.f471a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract double Q();

    public abstract int U0(a aVar);

    public abstract int X();

    public abstract void Y0();

    public abstract void a();

    public abstract void a1();

    public abstract void c();

    public final String getPath() {
        int i = this.f471a;
        int[] iArr = this.b;
        String[] strArr = this.c;
        int[] iArr2 = this.d;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract void k();

    public abstract void m();

    public abstract boolean n();

    public abstract String n0();

    public final void q1(String str) {
        StringBuilder b = zm7.b(str, " at path ");
        b.append(getPath());
        throw new ndb(b.toString());
    }

    public abstract boolean s();

    public abstract Token t0();
}
