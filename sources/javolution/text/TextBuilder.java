package javolution.text;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.c3n;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.mgi;
import com.oplus.aiunit.vision.sgc;
import com.oplus.aiunit.vision.w93;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Serializable;
import java.io.Writer;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes4.dex */
public class TextBuilder implements Appendable, CharSequence, b5j, mgi, Serializable {
    private static final int B0 = 5;
    private static final int B1 = 10;
    private static final int C0 = 32;
    private static final int C1 = 1024;
    private static final int M1 = 1023;
    private static final c3n SYSTEM_OUT_WRITER;
    private int _capacity;
    private char[][] _high;
    private int _length;
    private char[] _low;
    private static final gsd FACTORY = new a();
    private static final char[] DIGIT_TO_CHAR = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    private static final long[] POW10_LONG = {1, 10, 100, 1000, SDKConfig.CWR_TIME, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* loaded from: classes4.dex */
    public static class a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new TextBuilder();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextBuilder textBuilder = TextBuilder.this;
            if (textBuilder._capacity < 1024) {
                TextBuilder.access$060(textBuilder, 1);
                char[] cArr = new char[textBuilder._capacity];
                System.arraycopy(textBuilder._low, 0, cArr, 0, textBuilder._length);
                textBuilder._low = cArr;
                textBuilder._high[0] = cArr;
                return;
            }
            int i = textBuilder._capacity >> 10;
            if (i >= textBuilder._high.length) {
                char[][] cArr2 = new char[textBuilder._high.length * 2];
                System.arraycopy(textBuilder._high, 0, cArr2, 0, textBuilder._high.length);
                textBuilder._high = cArr2;
            }
            textBuilder._high[i] = new char[1024];
            TextBuilder.access$012(textBuilder, 1024);
        }
    }

    static {
        c3n c3n = new c3n();
        PrintStream printStream = System.out;
        if (c3n.f2635a == null) {
            c3n.f2635a = printStream;
            SYSTEM_OUT_WRITER = c3n;
            return;
        }
        throw new IllegalStateException("Writer not closed or reset");
    }

    public TextBuilder() {
        this._capacity = 32;
        char[] cArr = new char[32];
        this._low = cArr;
        this._high = r1;
        char[][] cArr2 = {cArr};
    }

    public static /* synthetic */ int access$012(TextBuilder textBuilder, int i) {
        int i2 = textBuilder._capacity + i;
        textBuilder._capacity = i2;
        return i2;
    }

    public static /* synthetic */ int access$060(TextBuilder textBuilder, int i) {
        int i2 = textBuilder._capacity << i;
        textBuilder._capacity = i2;
        return i2;
    }

    private final void appendFraction(long j, int i, boolean z) {
        append(FilenameUtils.EXTENSION_SEPARATOR);
        if (j != 0) {
            for (int d = sgc.d(j); d < i; d++) {
                append('0');
            }
            if (!z) {
                while (j % 10 == 0) {
                    j /= 10;
                }
            }
            append(j);
        } else if (z) {
            for (int i2 = 0; i2 < i; i2++) {
                append('0');
            }
        } else {
            append('0');
        }
    }

    private TextBuilder appendNumber(Object obj) {
        if (obj instanceof Integer) {
            return append(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return append(((Long) obj).longValue());
        }
        if (obj instanceof Float) {
            return append(((Float) obj).floatValue());
        }
        if (obj instanceof Double) {
            return append(((Double) obj).doubleValue());
        }
        return append(String.valueOf(obj));
    }

    private void appendPositive(int i, int i2) {
        if (i >= i2) {
            int i3 = i / i2;
            if (i3 >= i2) {
                int i4 = i3 / i2;
                if (i4 >= i2) {
                    int i5 = i4 / i2;
                    appendPositive(i5, i2);
                    append(DIGIT_TO_CHAR[i4 - (i5 * i2)]);
                } else {
                    append(DIGIT_TO_CHAR[i4]);
                }
                append(DIGIT_TO_CHAR[i3 - (i4 * i2)]);
            } else {
                append(DIGIT_TO_CHAR[i3]);
            }
            append(DIGIT_TO_CHAR[i - (i3 * i2)]);
            return;
        }
        append(DIGIT_TO_CHAR[i]);
    }

    private void increaseCapacity() {
        new b().run();
    }

    public static TextBuilder newInstance() {
        TextBuilder textBuilder = (TextBuilder) FACTORY.d();
        textBuilder._length = 0;
        return textBuilder;
    }

    public static void recycle(TextBuilder textBuilder) {
        FACTORY.e(textBuilder);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i >= this._length) {
            throw new IndexOutOfBoundsException();
        } else if (i < 1024) {
            return this._low[i];
        } else {
            return this._high[i >> 10][i & 1023];
        }
    }

    public final TextBuilder clear() {
        this._length = 0;
        return this;
    }

    public final boolean contentEquals(CharSequence charSequence) {
        if (charSequence.length() != this._length) {
            return false;
        }
        int i = 0;
        while (i < this._length) {
            int i2 = i + 1;
            if (charSequence.charAt(i) != (i < 1024 ? this._low[i] : this._high[i >> 10][i & 1023])) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public final TextBuilder delete(int i, int i2) {
        if (i < 0 || i2 < 0 || i > i2 || i2 > length()) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i;
        int i4 = i2;
        while (true) {
            int i5 = this._length;
            if (i4 < i5) {
                setCharAt(i3, charAt(i4));
                i3++;
                i4++;
            } else {
                this._length = i5 - (i2 - i);
                return this;
            }
        }
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextBuilder)) {
            return false;
        }
        TextBuilder textBuilder = (TextBuilder) obj;
        if (this._length != textBuilder._length) {
            return false;
        }
        int i = 0;
        while (i < this._length) {
            int i2 = i + 1;
            if (charAt(i) != textBuilder.charAt(i)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public final void getChars(int i, int i2, char[] cArr, int i3) {
        if (i < 0 || i > i2 || i2 > this._length) {
            throw new IndexOutOfBoundsException();
        }
        while (i < i2) {
            char[] cArr2 = this._high[i >> 10];
            int i4 = i & 1023;
            int i5 = 1024 - i4;
            int i6 = i2 - i;
            byte[] bArr = sgc.f9919a;
            if (i5 >= i6) {
                i5 = i6;
            }
            System.arraycopy(cArr2, i4, cArr, i3, i5);
            i += i5;
            i3 += i5;
        }
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int i = 0;
        for (int i2 = 0; i2 < this._length; i2++) {
            i = (i * 31) + charAt(i2);
        }
        return i;
    }

    public final TextBuilder insert(int i, CharSequence charSequence) {
        int i2;
        if (i < 0 || i > this._length) {
            throw new IndexOutOfBoundsException(bic.a("index: ", i));
        }
        int length = charSequence.length();
        this._length += length;
        while (true) {
            i2 = this._length;
            if (i2 < this._capacity) {
                break;
            }
            increaseCapacity();
        }
        int i3 = i2 - length;
        while (true) {
            i3--;
            if (i3 < i) {
                break;
            }
            setCharAt(i3 + length, charAt(i3));
        }
        int length2 = charSequence.length();
        while (true) {
            length2--;
            if (length2 < 0) {
                return this;
            }
            setCharAt(i + length2, charSequence.charAt(length2));
        }
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this._length;
    }

    public void print() {
        try {
            c3n c3n = SYSTEM_OUT_WRITER;
            synchronized (c3n) {
                print(c3n);
                c3n.flush();
            }
        } catch (IOException e) {
            throw new Error(e.getMessage());
        }
    }

    public void println() {
        try {
            c3n c3n = SYSTEM_OUT_WRITER;
            synchronized (c3n) {
                println(c3n);
                c3n.flush();
            }
        } catch (IOException e) {
            throw new Error(e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.b5j
    public final void reset() {
        this._length = 0;
    }

    public final TextBuilder reverse() {
        int i = this._length - 1;
        int i2 = (i - 1) >> 1;
        while (i2 >= 0) {
            char charAt = charAt(i2);
            int i3 = i - i2;
            setCharAt(i2, charAt(i3));
            i2--;
            setCharAt(i3, charAt);
        }
        return this;
    }

    public final void setCharAt(int i, char c) {
        if (i < 0 || i >= this._length) {
            throw new IndexOutOfBoundsException();
        }
        this._high[i >> 10][i & 1023] = c;
    }

    public final void setLength(int i) {
        setLength(i, 0);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i2 >= 0 && i <= i2 && i2 <= this._length) {
            return Text.valueOf(this, i, i2);
        }
        throw new IndexOutOfBoundsException();
    }

    public final w93 toCharArray() {
        char[] cArr;
        w93 w93 = new w93();
        int i = this._length;
        if (i < 1024) {
            cArr = this._low;
        } else {
            char[] cArr2 = new char[i];
            getChars(0, i, cArr2, 0);
            cArr = cArr2;
        }
        int i2 = this._length;
        w93.f11609a = cArr;
        w93.b = 0;
        w93.c = i2;
        return w93;
    }

    @Override // java.lang.Object, java.lang.CharSequence
    public final String toString() {
        int i = this._length;
        char[] cArr = new char[i];
        getChars(0, i, cArr, 0);
        return new String(cArr, 0, this._length);
    }

    @Override // com.oplus.aiunit.vision.mgi
    public final Text toText() {
        return Text.valueOf(this, 0, this._length);
    }

    public final void setLength(int i, char c) {
        if (i >= 0) {
            int i2 = this._length;
            if (i <= i2) {
                this._length = i;
                return;
            }
            while (true) {
                int i3 = i2 + 1;
                if (i2 < i) {
                    append(c);
                    i2 = i3;
                } else {
                    return;
                }
            }
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.lang.Appendable
    public final TextBuilder append(char c) {
        if (this._length >= this._capacity) {
            increaseCapacity();
        }
        char[][] cArr = this._high;
        int i = this._length;
        cArr[i >> 10][i & 1023] = c;
        this._length = i + 1;
        return this;
    }

    public TextBuilder(String str) {
        this();
        append(str);
    }

    public final boolean contentEquals(String str) {
        if (str.length() != this._length) {
            return false;
        }
        int i = 0;
        while (i < this._length) {
            int i2 = i + 1;
            if (str.charAt(i) != (i < 1024 ? this._low[i] : this._high[i >> 10][i & 1023])) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public void print(Writer writer) {
        int i = 0;
        while (true) {
            int i2 = this._length;
            if (i < i2) {
                char[] cArr = this._high[i >> 10];
                int i3 = i2 - i;
                byte[] bArr = sgc.f9919a;
                if (1024 < i3) {
                    i3 = 1024;
                }
                writer.write(cArr, 0, i3);
                i += 1024;
            } else {
                return;
            }
        }
    }

    public void println(Writer writer) {
        print(writer);
        writer.write(10);
    }

    public TextBuilder(int i) {
        this();
        while (i > this._capacity) {
            increaseCapacity();
        }
    }

    public final TextBuilder append(Object obj) {
        if (obj instanceof String) {
            return append((String) obj);
        }
        if (obj instanceof mgi) {
            return append(((mgi) obj).toText());
        }
        if (obj instanceof Number) {
            return appendNumber((Number) obj);
        }
        return append(String.valueOf(obj));
    }

    private void appendPositive(long j, int i) {
        long j2 = (long) i;
        if (j >= j2) {
            long j3 = j / j2;
            if (j3 >= j2) {
                long j4 = j3 / j2;
                if (j4 >= j2) {
                    long j5 = j4 / j2;
                    appendPositive(j5, i);
                    append(DIGIT_TO_CHAR[(int) (j4 - (j5 * j2))]);
                } else {
                    append(DIGIT_TO_CHAR[(int) j4]);
                }
                append(DIGIT_TO_CHAR[(int) (j3 - (j4 * j2))]);
            } else {
                append(DIGIT_TO_CHAR[(int) j3]);
            }
            append(DIGIT_TO_CHAR[(int) (j - (j3 * j2))]);
            return;
        }
        append(DIGIT_TO_CHAR[(int) j]);
    }

    @Override // java.lang.Appendable
    public final TextBuilder append(CharSequence charSequence) {
        return charSequence == null ? append("null") : append(charSequence, 0, charSequence.length());
    }

    @Override // java.lang.Appendable
    public final TextBuilder append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return append("null");
        }
        if (i < 0 || i2 < 0 || i > i2 || i2 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        while (i < i2) {
            append(charSequence.charAt(i));
            i++;
        }
        return this;
    }

    public final TextBuilder append(String str) {
        return str == null ? append("null") : append(str, 0, str.length());
    }

    public final TextBuilder append(String str, int i, int i2) {
        if (str == null) {
            return append("null");
        }
        if (i < 0 || i2 < 0 || i > i2 || i2 > str.length()) {
            StringBuilder a2 = bl2.a("start: ", i, ", end: ", i2, ", str.length(): ");
            a2.append(str.length());
            throw new IndexOutOfBoundsException(a2.toString());
        }
        int i3 = (this._length + i2) - i;
        while (this._capacity < i3) {
            increaseCapacity();
        }
        int i4 = this._length;
        while (i < i2) {
            char[] cArr = this._high[i4 >> 10];
            int i5 = i4 & 1023;
            int i6 = 1024 - i5;
            int i7 = i2 - i;
            byte[] bArr = sgc.f9919a;
            if (i6 >= i7) {
                i6 = i7;
            }
            int i8 = i + i6;
            str.getChars(i, i8, cArr, i5);
            i4 += i6;
            i = i8;
        }
        this._length = i3;
        return this;
    }

    public final TextBuilder append(Text text) {
        return text == null ? append("null") : append(text, 0, text.length());
    }

    public final TextBuilder append(Text text, int i, int i2) {
        if (text == null) {
            return append("null");
        }
        if (i < 0 || i2 < 0 || i > i2 || i2 > text.length()) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = (this._length + i2) - i;
        while (this._capacity < i3) {
            increaseCapacity();
        }
        int i4 = this._length;
        while (i < i2) {
            char[] cArr = this._high[i4 >> 10];
            int i5 = i4 & 1023;
            int i6 = 1024 - i5;
            int i7 = i2 - i;
            byte[] bArr = sgc.f9919a;
            if (i6 >= i7) {
                i6 = i7;
            }
            int i8 = i + i6;
            text.getChars(i, i8, cArr, i5);
            i4 += i6;
            i = i8;
        }
        this._length = i3;
        return this;
    }

    public final TextBuilder append(char[] cArr) {
        append(cArr, 0, cArr.length);
        return this;
    }

    public final TextBuilder append(char[] cArr, int i, int i2) {
        int i3 = i + i2;
        if (i < 0 || i2 < 0 || i3 > cArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i4 = this._length + i2;
        while (this._capacity < i4) {
            increaseCapacity();
        }
        int i5 = this._length;
        while (i < i3) {
            char[] cArr2 = this._high[i5 >> 10];
            int i6 = i5 & 1023;
            int i7 = 1024 - i6;
            int i8 = i3 - i;
            byte[] bArr = sgc.f9919a;
            if (i7 >= i8) {
                i7 = i8;
            }
            System.arraycopy(cArr, i, cArr2, i6, i7);
            i += i7;
            i5 += i7;
        }
        this._length = i4;
        return this;
    }

    public final TextBuilder append(boolean z) {
        return append(z ? GalleryOpenProvider.STRING_TRUE : GalleryOpenProvider.STRING_FALSE);
    }

    public final TextBuilder append(int i) {
        if (i <= 0) {
            if (i == 0) {
                return append("0");
            }
            if (i == Integer.MIN_VALUE) {
                return append("-2147483648");
            }
            append(Soundex.SILENT_MARKER);
            i = -i;
        }
        int c = sgc.c(i);
        if (this._capacity < this._length + c) {
            increaseCapacity();
        }
        int i2 = this._length + c;
        this._length = i2;
        int i3 = i2 - 1;
        while (true) {
            int i4 = i / 10;
            this._high[i3 >> 10][i3 & 1023] = (char) ((i + 48) - (i4 * 10));
            if (i4 == 0) {
                return this;
            }
            i3--;
            i = i4;
        }
    }

    public final TextBuilder append(int i, int i2) {
        if (i2 == 10) {
            return append(i);
        }
        if (i2 < 2 || i2 > 36) {
            throw new IllegalArgumentException(bic.a("radix: ", i2));
        }
        if (i < 0) {
            append(Soundex.SILENT_MARKER);
            if (i == Integer.MIN_VALUE) {
                appendPositive(-(i / i2), i2);
                return append(DIGIT_TO_CHAR[-(i % i2)]);
            }
            i = -i;
        }
        appendPositive(i, i2);
        return this;
    }

    public final TextBuilder append(long j) {
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i <= 0) {
            if (i == 0) {
                return append("0");
            }
            if (j == Long.MIN_VALUE) {
                return append("-9223372036854775808");
            }
            append(Soundex.SILENT_MARKER);
            j = -j;
        }
        if (j <= 2147483647L) {
            return append((int) j);
        }
        append(j / 1000000000);
        int i2 = (int) (j % 1000000000);
        append("000000000", 0, 9 - sgc.c(i2));
        return append(i2);
    }

    public final TextBuilder append(long j, int i) {
        if (i == 10) {
            return append(j);
        }
        if (i < 2 || i > 36) {
            throw new IllegalArgumentException(bic.a("radix: ", i));
        }
        if (j < 0) {
            append(Soundex.SILENT_MARKER);
            if (j == Long.MIN_VALUE) {
                long j2 = (long) i;
                appendPositive(-(j / j2), i);
                return append(DIGIT_TO_CHAR[(int) (-(j % j2))]);
            }
            j = -j;
        }
        appendPositive(j, i);
        return this;
    }

    public final TextBuilder append(float f) {
        boolean z;
        double d = (double) f;
        byte[] bArr = sgc.f9919a;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (((double) (i < 0 ? -f : f)) < 1.0E7d) {
            if (i < 0) {
                f = -f;
            }
            if (((double) f) >= 0.001d) {
                z = false;
                return append(d, 10, z, false);
            }
        }
        z = true;
        return append(d, 10, z, false);
    }

    public final TextBuilder append(double d) {
        boolean z;
        byte[] bArr = sgc.f9919a;
        int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
        if ((i < 0 ? -d : d) < 1.0E7d) {
            if ((i < 0 ? -d : d) >= 0.001d) {
                z = false;
                return append(d, -1, z, false);
            }
        }
        z = true;
        return append(d, -1, z, false);
    }

    public final TextBuilder append(double d, int i, boolean z, boolean z2) {
        long j;
        if (i > 19) {
            throw new IllegalArgumentException(bic.a("digits: ", i));
        } else if (d != d) {
            return append("NaN");
        } else {
            if (d == Double.POSITIVE_INFINITY) {
                return append("Infinity");
            }
            if (d == Double.NEGATIVE_INFINITY) {
                return append("-Infinity");
            }
            if (d != 0.0d) {
                if (d < 0.0d) {
                    d = -d;
                    append(Soundex.SILENT_MARKER);
                }
                int e = (int) (((double) sgc.e(d)) * 0.3010299956639812d);
                double f = sgc.f(e, 1);
                if (f > d || 10.0d * f <= d) {
                    e = f > d ? e - 1 : e + 1;
                }
                if (i < 0) {
                    j = sgc.h(d, 16 - e);
                    long j2 = j / 10;
                    if (sgc.f((e - 16) + 1, j2) == d) {
                        i = 16;
                        j = j2;
                    } else {
                        i = 17;
                    }
                } else {
                    j = sgc.h(d, (i - 1) - e);
                }
                if (z || e >= i) {
                    int i2 = i - 1;
                    long j3 = POW10_LONG[i2];
                    int i3 = (int) (j / j3);
                    append((char) (i3 + 48));
                    appendFraction(j - (j3 * ((long) i3)), i2, z2);
                    append('E');
                    append(e);
                } else {
                    int i4 = (i - e) - 1;
                    long[] jArr = POW10_LONG;
                    if (i4 < jArr.length) {
                        long j4 = jArr[i4];
                        long j5 = j / j4;
                        append(j5);
                        j -= j5 * j4;
                    } else {
                        append('0');
                    }
                    appendFraction(j, i4, z2);
                }
                return this;
            } else if (i < 0) {
                return append("0.0");
            } else {
                append('0');
                if (z2) {
                    append(FilenameUtils.EXTENSION_SEPARATOR);
                    for (int i5 = 1; i5 < i; i5++) {
                        append('0');
                    }
                }
                return this;
            }
        }
    }
}
