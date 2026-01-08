package com.oplus.anim.parser.moshi;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.kdb;
import com.oplus.aiunit.vision.mdb;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.EOFException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* compiled from: JsonUtf8Reader.java */
/* loaded from: classes7.dex */
public final class a extends JsonReader {
    public static final ByteString l = ByteString.encodeUtf8("'\\");
    public static final ByteString m = ByteString.encodeUtf8("\"\\");
    public static final ByteString n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public final BufferedSource f;
    public final Buffer g;
    public int h = 0;
    public long i;
    public int j;
    @Nullable
    public String k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public a(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            this.f = bufferedSource;
            this.g = bufferedSource.buffer();
            G0(6);
            return;
        }
        throw new NullPointerException("source == null");
    }

    public final boolean F2(int i) {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (!(i == 47 || i == 61)) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        L1();
        throw null;
    }

    public final void L1() {
        q1("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final String M3() {
        long indexOfElement = this.f.indexOfElement(n);
        int i = (indexOfElement > -1 ? 1 : (indexOfElement == -1 ? 0 : -1));
        Buffer buffer = this.g;
        if (i != 0) {
            return buffer.readUtf8(indexOfElement);
        }
        return buffer.readUtf8();
    }

    public final char O3() {
        int i;
        int i2;
        BufferedSource bufferedSource = this.f;
        if (bufferedSource.request(1)) {
            Buffer buffer = this.g;
            byte readByte = buffer.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return '\b';
            }
            if (readByte == 102) {
                return '\f';
            }
            if (readByte == 110) {
                return '\n';
            }
            if (readByte == 114) {
                return '\r';
            }
            if (readByte == 116) {
                return '\t';
            }
            if (readByte != 117) {
                q1("Invalid escape sequence: \\" + ((char) readByte));
                throw null;
            } else if (bufferedSource.request(4)) {
                char c = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    byte b = buffer.getByte((long) i3);
                    char c2 = (char) (c << 4);
                    if (b < 48 || b > 57) {
                        if (b >= 97 && b <= 102) {
                            i2 = b - 97;
                        } else if (b < 65 || b > 70) {
                            q1("\\u" + buffer.readUtf8(4));
                            throw null;
                        } else {
                            i2 = b - 65;
                        }
                        i = i2 + 10;
                    } else {
                        i = b - 48;
                    }
                    c = (char) (i + c2);
                }
                buffer.skip(4);
                return c;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            }
        } else {
            q1("Unterminated escape sequence");
            throw null;
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final double Q() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 16) {
            this.h = 0;
            int[] iArr = this.d;
            int i2 = this.f13225a - 1;
            iArr[i2] = iArr[i2] + 1;
            return (double) this.i;
        }
        if (i == 17) {
            this.k = this.g.readUtf8((long) this.j);
        } else if (i == 9) {
            this.k = r3(m);
        } else if (i == 8) {
            this.k = r3(l);
        } else if (i == 10) {
            this.k = M3();
        } else if (i != 11) {
            throw new kdb("Expected a double but was " + t0() + " at path " + getPath());
        }
        this.h = 11;
        try {
            double parseDouble = Double.parseDouble(this.k);
            if (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble)) {
                throw new mdb("JSON forbids NaN and infinities: " + parseDouble + " at path " + getPath());
            }
            this.k = null;
            this.h = 0;
            int[] iArr2 = this.d;
            int i3 = this.f13225a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new kdb("Expected a double but was " + this.k + " at path " + getPath());
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final int U0(JsonReader.a aVar) {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return u2(this.k, aVar);
        }
        int select = this.f.select(aVar.b);
        if (select != -1) {
            this.h = 0;
            this.c[this.f13225a - 1] = aVar.f13226a[select];
            return select;
        }
        String str = this.c[this.f13225a - 1];
        String e3 = e3();
        int u2 = u2(e3, aVar);
        if (u2 == -1) {
            this.h = 15;
            this.k = e3;
            this.c[this.f13225a - 1] = str;
        }
        return u2;
    }

    public final void V3(ByteString byteString) {
        while (true) {
            long indexOfElement = this.f.indexOfElement(byteString);
            if (indexOfElement != -1) {
                Buffer buffer = this.g;
                if (buffer.getByte(indexOfElement) == 92) {
                    buffer.skip(indexOfElement + 1);
                    O3();
                } else {
                    buffer.skip(indexOfElement + 1);
                    return;
                }
            } else {
                q1("Unterminated string");
                throw null;
            }
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final int X() {
        String str;
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 16) {
            long j = this.i;
            int i2 = (int) j;
            if (j == ((long) i2)) {
                this.h = 0;
                int[] iArr = this.d;
                int i3 = this.f13225a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new kdb("Expected an int but was " + this.i + " at path " + getPath());
        }
        if (i == 17) {
            this.k = this.g.readUtf8((long) this.j);
        } else if (i == 9 || i == 8) {
            if (i == 9) {
                str = r3(m);
            } else {
                str = r3(l);
            }
            this.k = str;
            try {
                int parseInt = Integer.parseInt(str);
                this.h = 0;
                int[] iArr2 = this.d;
                int i4 = this.f13225a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i != 11) {
            throw new kdb("Expected an int but was " + t0() + " at path " + getPath());
        }
        this.h = 11;
        try {
            double parseDouble = Double.parseDouble(this.k);
            int i5 = (int) parseDouble;
            if (((double) i5) == parseDouble) {
                this.k = null;
                this.h = 0;
                int[] iArr3 = this.d;
                int i6 = this.f13225a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new kdb("Expected an int but was " + this.k + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new kdb("Expected an int but was " + this.k + " at path " + getPath());
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void Y0() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 14) {
            long indexOfElement = this.f.indexOfElement(n);
            int i2 = (indexOfElement > -1 ? 1 : (indexOfElement == -1 ? 0 : -1));
            Buffer buffer = this.g;
            if (i2 == 0) {
                indexOfElement = buffer.size();
            }
            buffer.skip(indexOfElement);
        } else if (i == 13) {
            V3(m);
        } else if (i == 12) {
            V3(l);
        } else if (i != 15) {
            throw new kdb("Expected a name but was " + t0() + " at path " + getPath());
        }
        this.h = 0;
        this.c[this.f13225a - 1] = "null";
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void a() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 3) {
            G0(1);
            this.d[this.f13225a - 1] = 0;
            this.h = 0;
            return;
        }
        throw new kdb("Expected BEGIN_ARRAY but was " + t0() + " at path " + getPath());
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void a1() {
        int i = 0;
        do {
            int i2 = this.h;
            if (i2 == 0) {
                i2 = m2();
            }
            if (i2 == 3) {
                G0(1);
            } else if (i2 == 1) {
                G0(3);
            } else {
                if (i2 == 4) {
                    i--;
                    if (i >= 0) {
                        this.f13225a--;
                    } else {
                        throw new kdb("Expected a value but was " + t0() + " at path " + getPath());
                    }
                } else if (i2 == 2) {
                    i--;
                    if (i >= 0) {
                        this.f13225a--;
                    } else {
                        throw new kdb("Expected a value but was " + t0() + " at path " + getPath());
                    }
                } else {
                    Buffer buffer = this.g;
                    if (i2 == 14 || i2 == 10) {
                        long indexOfElement = this.f.indexOfElement(n);
                        if (indexOfElement == -1) {
                            indexOfElement = buffer.size();
                        }
                        buffer.skip(indexOfElement);
                    } else if (i2 == 9 || i2 == 13) {
                        V3(m);
                    } else if (i2 == 8 || i2 == 12) {
                        V3(l);
                    } else if (i2 == 17) {
                        buffer.skip((long) this.j);
                    } else if (i2 == 18) {
                        throw new kdb("Expected a value but was " + t0() + " at path " + getPath());
                    }
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i3 = this.f13225a;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.c[i3 - 1] = "null";
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void c() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 1) {
            G0(3);
            this.h = 0;
            return;
        }
        throw new kdb("Expected BEGIN_OBJECT but was " + t0() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.h = 0;
        this.b[0] = 8;
        this.f13225a = 1;
        this.g.clear();
        this.f.close();
    }

    public final String e3() {
        String str;
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 14) {
            str = M3();
        } else if (i == 13) {
            str = r3(m);
        } else if (i == 12) {
            str = r3(l);
        } else if (i == 15) {
            str = this.k;
        } else {
            throw new kdb("Expected a name but was " + t0() + " at path " + getPath());
        }
        this.h = 0;
        this.c[this.f13225a - 1] = str;
        return str;
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void k() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 4) {
            int i2 = this.f13225a - 1;
            this.f13225a = i2;
            int[] iArr = this.d;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.h = 0;
            return;
        }
        throw new kdb("Expected END_ARRAY but was " + t0() + " at path " + getPath());
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final void m() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 2) {
            int i2 = this.f13225a - 1;
            this.f13225a = i2;
            this.c[i2] = null;
            int[] iArr = this.d;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.h = 0;
            return;
        }
        throw new kdb("Expected END_OBJECT but was " + t0() + " at path " + getPath());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0193, code lost:
        if (F2(r1) != false) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0195, code lost:
        if (r4 != 2) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0197, code lost:
        if (r6 == false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x019d, code lost:
        if (r10 != Long.MIN_VALUE) goto L_0x01a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x019f, code lost:
        if (r7 == false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01a5, code lost:
        if (r10 != 0) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x01a7, code lost:
        if (r7 != false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x01a9, code lost:
        if (r7 == false) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x01ac, code lost:
        r10 = -r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01ad, code lost:
        r17.i = r10;
        r5.skip((long) r3);
        r8 = 16;
        r17.h = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x01b8, code lost:
        if (r4 == 2) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x01bb, code lost:
        if (r4 == 4) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x01be, code lost:
        if (r4 != 7) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x01c0, code lost:
        r17.j = r3;
        r8 = 17;
        r17.h = 17;
     */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x01f8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0112 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int m2() {
        /*
        // Method dump skipped, instructions count: 682
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.parser.moshi.a.m2():int");
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final boolean n() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 2 || i == 4 || i == 18) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final String n0() {
        String str;
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 10) {
            str = M3();
        } else if (i == 9) {
            str = r3(m);
        } else if (i == 8) {
            str = r3(l);
        } else if (i == 11) {
            str = this.k;
            this.k = null;
        } else if (i == 16) {
            str = Long.toString(this.i);
        } else if (i == 17) {
            str = this.g.readUtf8((long) this.j);
        } else {
            throw new kdb("Expected a string but was " + t0() + " at path " + getPath());
        }
        this.h = 0;
        int[] iArr = this.d;
        int i2 = this.f13225a - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public final int q3(boolean z) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            BufferedSource bufferedSource = this.f;
            if (bufferedSource.request((long) i2)) {
                long j = (long) i;
                Buffer buffer = this.g;
                byte b = buffer.getByte(j);
                if (b == 10 || b == 32 || b == 13 || b == 9) {
                    i = i2;
                } else {
                    buffer.skip((long) (i2 - 1));
                    if (b == 47) {
                        if (!bufferedSource.request(2)) {
                            return b;
                        }
                        L1();
                        throw null;
                    } else if (b != 35) {
                        return b;
                    } else {
                        L1();
                        throw null;
                    }
                }
            } else if (!z) {
                return -1;
            } else {
                throw new EOFException("End of input");
            }
        }
    }

    public final String r3(ByteString byteString) {
        StringBuilder sb = null;
        while (true) {
            long indexOfElement = this.f.indexOfElement(byteString);
            if (indexOfElement != -1) {
                Buffer buffer = this.g;
                if (buffer.getByte(indexOfElement) == 92) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(buffer.readUtf8(indexOfElement));
                    buffer.readByte();
                    sb.append(O3());
                } else if (sb == null) {
                    String readUtf8 = buffer.readUtf8(indexOfElement);
                    buffer.readByte();
                    return readUtf8;
                } else {
                    sb.append(buffer.readUtf8(indexOfElement));
                    buffer.readByte();
                    return sb.toString();
                }
            } else {
                q1("Unterminated string");
                throw null;
            }
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final boolean s() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        if (i == 5) {
            this.h = 0;
            int[] iArr = this.d;
            int i2 = this.f13225a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.h = 0;
            int[] iArr2 = this.d;
            int i3 = this.f13225a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new kdb("Expected a boolean but was " + t0() + " at path " + getPath());
        }
    }

    @Override // com.oplus.anim.parser.moshi.JsonReader
    public final JsonReader.Token t0() {
        int i = this.h;
        if (i == 0) {
            i = m2();
        }
        switch (i) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        return "JsonReader(" + this.f + ")";
    }

    public final int u2(String str, JsonReader.a aVar) {
        int length = aVar.f13226a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.f13226a[i])) {
                this.h = 0;
                this.c[this.f13225a - 1] = str;
                return i;
            }
        }
        return -1;
    }
}
