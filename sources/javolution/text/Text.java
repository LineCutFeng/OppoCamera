package javolution.text;

import com.oplus.aiunit.vision.c3n;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.mgi;
import com.oplus.aiunit.vision.qan;
import com.oplus.aiunit.vision.sgc;
import com.oplus.aiunit.vision.z93;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Writer;
import javolution.util.FastComparator;
import javolution.util.FastMap;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public final class Text implements CharSequence, Comparable, XMLSerializable, qan, mgi {
    private static final int BLOCK_MASK = -32;
    private static final int BLOCK_SIZE = 32;
    private static final gsd COMPOSITE_FACTORY;
    private static final gsd PRIMITIVE_FACTORY;
    private static final c3n SYSTEM_OUT_WRITER;
    private int _count;
    private final char[] _data;
    private Text _head;
    private Text _tail;
    private static final FastMap INTERN_INSTANCES = new FastMap().setKeyComparator(FastComparator.LEXICAL);
    public static final Text EMPTY = intern("");
    private static final Text TRUE = intern(GalleryOpenProvider.STRING_TRUE);
    private static final Text FALSE = intern(GalleryOpenProvider.STRING_FALSE);

    /* loaded from: classes4.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f16349a;

        public a(String str) {
            this.f16349a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Text text = new Text(this.f16349a);
            Text.INTERN_INSTANCES.put(text, text);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new Text(true, null);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new Text(false, null);
        }
    }

    static {
        c3n c3n = new c3n();
        PrintStream printStream = System.out;
        if (c3n.f2635a == null) {
            c3n.f2635a = printStream;
            SYSTEM_OUT_WRITER = c3n;
            PRIMITIVE_FACTORY = new b();
            COMPOSITE_FACTORY = new c();
            return;
        }
        throw new IllegalStateException("Writer not closed or reset");
    }

    public /* synthetic */ Text(boolean z, a aVar) {
        this(z);
    }

    private Text append(String str) {
        int length = str.length();
        if (this._data == null) {
            Text append = this._tail.append(str);
            if (append != null) {
                return newComposite(this._head, append);
            }
            return null;
        }
        int i = this._count;
        if (i + length > 32) {
            return null;
        }
        Text newPrimitive = newPrimitive(i + length);
        System.arraycopy(this._data, 0, newPrimitive._data, 0, this._count);
        str.getChars(0, length, newPrimitive._data, this._count);
        return newPrimitive;
    }

    private int getDepth() {
        if (this._data != null) {
            return 0;
        }
        int depth = this._head.getDepth();
        int depth2 = this._tail.getDepth();
        byte[] bArr = sgc.f9919a;
        if (depth < depth2) {
            depth = depth2;
        }
        return depth + 1;
    }

    private int getNbrOfBranches() {
        if (this._data == null) {
            return this._head.getNbrOfBranches() + this._tail.getNbrOfBranches() + 1;
        }
        return 0;
    }

    private int getNbrOfLeaves() {
        if (this._data == null) {
            return this._head.getNbrOfLeaves() + this._tail.getNbrOfLeaves();
        }
        return 1;
    }

    public static Text intern(CharSequence charSequence) {
        Text text = (Text) INTERN_INSTANCES.get(charSequence);
        return text != null ? text : internImpl(charSequence.toString());
    }

    private static synchronized Text internImpl(String str) {
        Text text;
        synchronized (Text.class) {
            FastMap fastMap = INTERN_INSTANCES;
            if (!fastMap.containsKey(str)) {
                new a(str).run();
            }
            text = (Text) fastMap.get(str);
        }
        return text;
    }

    private Text leftRotation() {
        Text text = this._tail;
        if (text._data != null) {
            return this;
        }
        Text text2 = text._head;
        return newComposite(newComposite(this._head, text2), text._tail);
    }

    private static Text newComposite(Text text, Text text2) {
        Text text3 = (Text) COMPOSITE_FACTORY.d();
        text3._count = text._count + text2._count;
        text3._head = text;
        text3._tail = text2;
        return text3;
    }

    private static Text newPrimitive(int i) {
        Text text = (Text) PRIMITIVE_FACTORY.d();
        text._count = i;
        return text;
    }

    private Text rightRotation() {
        Text text = this._head;
        if (text._data != null) {
            return this;
        }
        return newComposite(text._head, newComposite(text._tail, this._tail));
    }

    public static Text valueOf(Object obj) {
        if (obj instanceof mgi) {
            return ((mgi) obj).toText();
        }
        if (obj instanceof Number) {
            return valueOfNumber(obj);
        }
        return valueOf(String.valueOf(obj));
    }

    private static Text valueOfNumber(Object obj) {
        if (obj instanceof Integer) {
            return valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return valueOf(((Long) obj).longValue());
        }
        if (obj instanceof Float) {
            return valueOf(((Float) obj).floatValue());
        }
        if (obj instanceof Double) {
            return valueOf(((Double) obj).doubleValue());
        }
        return valueOf(String.valueOf(obj));
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        if (i < this._count) {
            char[] cArr = this._data;
            if (cArr != null) {
                return cArr[i];
            }
            Text text = this._head;
            int i2 = text._count;
            if (i < i2) {
                return text.charAt(i);
            }
            return this._tail.charAt(i - i2);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return FastComparator.LEXICAL.compare(this, obj);
    }

    public Text concat(Text text) {
        int i = this._count;
        int i2 = text._count;
        int i3 = i + i2;
        if (i3 <= 32) {
            Text newPrimitive = newPrimitive(i3);
            getChars(0, this._count, newPrimitive._data, 0);
            text.getChars(0, text._count, newPrimitive._data, this._count);
            return newPrimitive;
        }
        if ((i << 1) < i2 && text._data == null) {
            if (text._head._count > text._tail._count) {
                text = text.rightRotation();
            }
            this = concat(text._head);
            text = text._tail;
        } else if ((i2 << 1) < i && this._data == null) {
            if (this._tail._count > this._head._count) {
                this = leftRotation();
            }
            text = this._tail.concat(text);
            this = this._head;
        }
        return newComposite(this, text);
    }

    public boolean contentEquals(CharSequence charSequence) {
        if (charSequence.length() != this._count) {
            return false;
        }
        int i = 0;
        while (i < this._count) {
            int i2 = i + 1;
            if (charAt(i) != charSequence.charAt(i)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public boolean contentEqualsIgnoreCase(CharSequence charSequence) {
        char upperCase;
        char upperCase2;
        if (this._count != charSequence.length()) {
            return false;
        }
        int i = 0;
        while (i < this._count) {
            char charAt = charAt(i);
            int i2 = i + 1;
            char charAt2 = charSequence.charAt(i);
            if (charAt != charAt2 && (upperCase = Character.toUpperCase(charAt)) != (upperCase2 = Character.toUpperCase(charAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public Text delete(int i, int i2) {
        if (i <= i2) {
            return subtext(0, i).concat(subtext(i2));
        }
        throw new IndexOutOfBoundsException();
    }

    public boolean endsWith(CharSequence charSequence) {
        return startsWith(charSequence, length() - charSequence.length());
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text)) {
            return false;
        }
        Text text = (Text) obj;
        if (this._count != text._count) {
            return false;
        }
        int i = 0;
        while (i < this._count) {
            int i2 = i + 1;
            if (charAt(i) != text.charAt(i)) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public void getChars(int i, int i2, char[] cArr, int i3) {
        char[] cArr2 = this._data;
        if (cArr2 == null) {
            Text text = this._head;
            int i4 = text._count;
            if (i2 <= i4) {
                text.getChars(i, i2, cArr, i3);
            } else if (i >= i4) {
                this._tail.getChars(i - i4, i2 - i4, cArr, i3);
            } else {
                text.getChars(i, i4, cArr, i3);
                this._tail.getChars(0, i2 - i4, cArr, (i3 + i4) - i);
            }
        } else if (i < 0 || i2 > this._count || i > i2) {
            throw new IndexOutOfBoundsException();
        } else {
            System.arraycopy(cArr2, i, cArr, i3, i2 - i);
        }
    }

    @Override // java.lang.Object
    public int hashCode() {
        int length = length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i = (i * 31) + charAt(i2);
        }
        return i;
    }

    public int indexOf(CharSequence charSequence) {
        return indexOf(charSequence, 0);
    }

    public int indexOfAny(z93 z93) {
        return indexOfAny(z93, 0, length());
    }

    public Text insert(int i, Text text) {
        return subtext(0, i).concat(text).concat(subtext(i));
    }

    public boolean isBlank() {
        return isBlank(0, length());
    }

    public int lastIndexOf(CharSequence charSequence) {
        return lastIndexOf(charSequence, this._count);
    }

    public int lastIndexOfAny(z93 z93) {
        return lastIndexOfAny(z93, 0, length());
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this._count;
    }

    public Text padLeft(int i) {
        return padLeft(i, ' ');
    }

    public Text padRight(int i) {
        return padRight(i, ' ');
    }

    public Text plus(Object obj) {
        return concat(valueOf(obj));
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

    public void printStatistics(PrintStream printStream) {
        int length = length();
        int nbrOfLeaves = getNbrOfLeaves();
        synchronized (printStream) {
            printStream.print("LENGTH: " + length());
            printStream.print(", MAX DEPTH: " + getDepth());
            printStream.print(", NBR OF BRANCHES: " + getNbrOfBranches());
            printStream.print(", NBR OF LEAVES: " + nbrOfLeaves);
            printStream.print(", AVG LEAVE LENGTH: " + ((length + (nbrOfLeaves >> 1)) / nbrOfLeaves));
            printStream.println();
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

    public Text replace(CharSequence charSequence, CharSequence charSequence2) {
        int indexOf = indexOf(charSequence);
        return indexOf < 0 ? this : subtext(0, indexOf).concat(valueOf(charSequence2)).concat(subtext(charSequence.length() + indexOf).replace(charSequence, charSequence2));
    }

    public boolean startsWith(CharSequence charSequence) {
        return startsWith(charSequence, 0);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return subtext(i, i2);
    }

    public Text subtext(int i) {
        return subtext(i, length());
    }

    public Text toLowerCase() {
        if (this._data == null) {
            return newComposite(this._head.toLowerCase(), this._tail.toLowerCase());
        }
        Text newPrimitive = newPrimitive(this._count);
        for (int i = 0; i < this._count; i++) {
            newPrimitive._data[i] = Character.toLowerCase(this._data[i]);
        }
        return newPrimitive;
    }

    @Override // java.lang.CharSequence, java.lang.Object
    public String toString() {
        char[] cArr = this._data;
        if (cArr != null) {
            return new String(cArr, 0, this._count);
        }
        int i = this._count;
        char[] cArr2 = new char[i];
        getChars(0, i, cArr2, 0);
        return new String(cArr2, 0, this._count);
    }

    public Text toUpperCase() {
        if (this._data == null) {
            return newComposite(this._head.toUpperCase(), this._tail.toUpperCase());
        }
        Text newPrimitive = newPrimitive(this._count);
        for (int i = 0; i < this._count; i++) {
            newPrimitive._data[i] = Character.toUpperCase(this._data[i]);
        }
        return newPrimitive;
    }

    public Text trim() {
        int length = length() - 1;
        int i = 0;
        while (i <= length && charAt(i) <= ' ') {
            i++;
        }
        while (length >= i && charAt(length) <= ' ') {
            length--;
        }
        return subtext(i, length + 1);
    }

    public Text trimEnd() {
        int length = length() - 1;
        while (length >= 0 && charAt(length) <= ' ') {
            length--;
        }
        return subtext(0, length + 1);
    }

    public Text trimStart() {
        int length = length() - 1;
        int i = 0;
        while (i <= length && charAt(i) <= ' ') {
            i++;
        }
        return subtext(i, length + 1);
    }

    private Text(boolean z) {
        this._data = z ? new char[32] : null;
    }

    @Override // com.oplus.aiunit.vision.qan
    public Text copy() {
        if (this._data == null) {
            return newComposite(this._head.copy(), this._tail.copy());
        }
        Text newPrimitive = newPrimitive(this._count);
        System.arraycopy(this._data, 0, newPrimitive._data, 0, this._count);
        return newPrimitive;
    }

    public int indexOf(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int max = Math.max(0, i);
        int i2 = this._count - length;
        if (length != 0) {
            char charAt = charSequence.charAt(0);
            while (true) {
                int indexOf = indexOf(charAt, max);
                if (indexOf < 0 || indexOf > i2) {
                    break;
                }
                boolean z = true;
                int i3 = 1;
                while (true) {
                    if (i3 >= length) {
                        break;
                    } else if (charAt(indexOf + i3) != charSequence.charAt(i3)) {
                        z = false;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z) {
                    return indexOf;
                }
                max = indexOf + 1;
            }
            return -1;
        } else if (max > i2) {
            return -1;
        } else {
            return max;
        }
    }

    public int indexOfAny(z93 z93, int i) {
        return indexOfAny(z93, i, length() - i);
    }

    public boolean isBlank(int i, int i2) {
        while (i < i2) {
            if (charAt(i) > ' ') {
                return false;
            }
            i++;
        }
        return true;
    }

    public int lastIndexOf(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int min = Math.min(i, this._count - length);
        if (length != 0) {
            char charAt = charSequence.charAt(0);
            while (true) {
                int lastIndexOf = lastIndexOf(charAt, min);
                if (lastIndexOf < 0) {
                    return -1;
                }
                boolean z = true;
                int i2 = 1;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (charAt(lastIndexOf + i2) != charSequence.charAt(i2)) {
                        z = false;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    return lastIndexOf;
                }
                min = lastIndexOf - 1;
            }
        } else if (min < 0) {
            return -1;
        } else {
            return min;
        }
    }

    public int lastIndexOfAny(z93 z93, int i) {
        return lastIndexOfAny(z93, i, length() - i);
    }

    public Text padLeft(int i, char c2) {
        return insert(0, valueOf(c2, i <= length() ? 0 : i - length()));
    }

    public Text padRight(int i, char c2) {
        return concat(valueOf(c2, i <= length() ? 0 : i - length()));
    }

    public Text plus(String str) {
        Text append = append(str);
        return append != null ? append : concat(valueOf(str));
    }

    public boolean startsWith(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i < 0 || i > length() - length) {
            return false;
        }
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            i++;
            if (charSequence.charAt(i2) != charAt(i)) {
                return false;
            }
            i2 = i3;
        }
        return true;
    }

    public Text subtext(int i, int i2) {
        int i3;
        if (this._data == null) {
            Text text = this._head;
            int i4 = text._count;
            if (i2 <= i4) {
                return text.subtext(i, i2);
            }
            if (i >= i4) {
                return this._tail.subtext(i - i4, i2 - i4);
            }
            if (i == 0 && i2 == this._count) {
                return this;
            }
            return text.subtext(i, i4).concat(this._tail.subtext(0, i2 - i4));
        } else if (i < 0 || i > i2 || i2 > (i3 = this._count)) {
            throw new IndexOutOfBoundsException();
        } else if (i == 0 && i2 == i3) {
            return this;
        } else {
            if (i == i2) {
                return EMPTY;
            }
            int i5 = i2 - i;
            Text newPrimitive = newPrimitive(i5);
            System.arraycopy(this._data, i, newPrimitive._data, 0, i5);
            return newPrimitive;
        }
    }

    public static Text intern(String str) {
        Text text = (Text) INTERN_INSTANCES.get(str);
        return text != null ? text : internImpl(str);
    }

    public int indexOfAny(z93 z93, int i, int i2) {
        if (i >= i2 + i) {
            return -1;
        }
        charAt(i);
        throw null;
    }

    public int lastIndexOfAny(z93 z93, int i, int i2) {
        int i3 = (i2 + i) - 1;
        if (i3 < i) {
            return -1;
        }
        charAt(i3);
        throw null;
    }

    public Text replace(z93 z93, CharSequence charSequence) {
        int indexOfAny = indexOfAny(z93);
        return indexOfAny < 0 ? this : subtext(0, indexOfAny).concat(valueOf(charSequence)).concat(subtext(indexOfAny + 1).replace(z93, charSequence));
    }

    public Text(String str) {
        this(str.length() <= 32);
        int length = str.length();
        this._count = length;
        char[] cArr = this._data;
        if (cArr != null) {
            str.getChars(0, length, cArr, 0);
            return;
        }
        int i = ((length + 32) >> 1) & BLOCK_MASK;
        this._head = new Text(str.substring(0, i));
        this._tail = new Text(str.substring(i, this._count));
    }

    private static Text valueOf(String str) {
        return valueOf(str, 0, str.length());
    }

    public void print(Writer writer) {
        char[] cArr = this._data;
        if (cArr != null) {
            writer.write(cArr, 0, this._count);
            return;
        }
        this._head.print(writer);
        this._tail.print(writer);
    }

    public void println(Writer writer) {
        print(writer);
        writer.write(10);
    }

    private static Text valueOf(String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 32) {
            Text newPrimitive = newPrimitive(i3);
            str.getChars(i, i2, newPrimitive._data, 0);
            return newPrimitive;
        }
        int i4 = (((i3 + 32) >> 1) & BLOCK_MASK) + i;
        return newComposite(valueOf(str, i, i4), valueOf(str, i4, i2));
    }

    public int lastIndexOf(char c2, int i) {
        int lastIndexOf;
        if (this._data != null) {
            int i2 = this._count - 1;
            byte[] bArr = sgc.f9919a;
            if (i >= i2) {
                i = i2;
            }
            while (i >= 0) {
                if (this._data[i] == c2) {
                    return i;
                }
                i--;
            }
            return -1;
        }
        int i3 = this._head._count;
        if (i < i3 || (lastIndexOf = this._tail.lastIndexOf(c2, i - i3)) < 0) {
            return this._head.lastIndexOf(c2, i);
        }
        return lastIndexOf + i3;
    }

    public int indexOf(char c2) {
        return indexOf(c2, 0);
    }

    public int indexOf(char c2, int i) {
        int indexOf;
        if (this._data != null) {
            byte[] bArr = sgc.f9919a;
            if (i < 0) {
                i = 0;
            }
            while (i < this._count) {
                if (this._data[i] == c2) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Text text = this._head;
        int i2 = text._count;
        if (i < i2 && (indexOf = text.indexOf(c2, i)) >= 0) {
            return indexOf;
        }
        int indexOf2 = this._tail.indexOf(c2, i - i2);
        if (indexOf2 >= 0) {
            return indexOf2 + i2;
        }
        return -1;
    }

    public static Text valueOf(char[] cArr) {
        return valueOf(cArr, 0, cArr.length);
    }

    public static Text valueOf(char[] cArr, int i, int i2) {
        if (i < 0 || i2 < 0 || i + i2 > cArr.length) {
            throw new IndexOutOfBoundsException();
        } else if (i2 <= 32) {
            Text newPrimitive = newPrimitive(i2);
            System.arraycopy(cArr, i, newPrimitive._data, 0, i2);
            return newPrimitive;
        } else {
            int i3 = ((i2 + 32) >> 1) & BLOCK_MASK;
            return newComposite(valueOf(cArr, i, i3), valueOf(cArr, i + i3, i2 - i3));
        }
    }

    public static Text valueOf(TextBuilder textBuilder, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 32) {
            Text newPrimitive = newPrimitive(i3);
            textBuilder.getChars(i, i2, newPrimitive._data, 0);
            return newPrimitive;
        }
        int i4 = (((i3 + 32) >> 1) & BLOCK_MASK) + i;
        return newComposite(valueOf(textBuilder, i, i4), valueOf(textBuilder, i4, i2));
    }

    public static Text valueOf(boolean z) {
        return z ? TRUE : FALSE;
    }

    public static Text valueOf(char c2) {
        Text newPrimitive = newPrimitive(1);
        newPrimitive._data[0] = c2;
        return newPrimitive;
    }

    public static Text valueOf(int i) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(i).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(int i, int i2) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(i, i2).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(long j) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(j).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(long j, int i) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(j, i).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(float f) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(f).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(double d) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(d).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Text valueOf(double d, int i, boolean z, boolean z2) {
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            return newInstance.append(d, i, z, z2).toText();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    @Override // com.oplus.aiunit.vision.mgi
    public Text toText() {
        return this;
    }

    public static Text valueOf(char c2, int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i <= 32) {
            Text newPrimitive = newPrimitive(i);
            int i2 = 0;
            while (i2 < i) {
                i2++;
                newPrimitive._data[i2] = c2;
            }
            return newPrimitive;
        } else {
            int i3 = i >> 1;
            return newComposite(valueOf(c2, i3), valueOf(c2, i - i3));
        }
    }
}
