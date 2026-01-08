package javolution.util;

import com.oplus.aiunit.vision.br4;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import java.util.Comparator;
import javolution.text.Text;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public abstract class FastComparator<T> implements Comparator<T>, XMLSerializable {
    public static final br4<Boolean> REHASH_SYSTEM_HASHCODE;
    private static boolean _Rehash;
    public static final FastComparator<Object> DEFAULT = new b(null);
    public static final FastComparator<Object> DIRECT = new c(null);
    public static final FastComparator<Object> REHASH = new f(null);
    public static final FastComparator<String> STRING = new g(null);
    public static final FastComparator<Object> IDENTITY = new d(null);
    public static final FastComparator<CharSequence> LEXICAL = new e(null);

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a(Boolean bool) {
            super(bool);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b<T> extends FastComparator<T> {
        private b() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(T t, T t2) {
            if (t == null) {
                if (t2 != null) {
                    return false;
                }
            } else if (t != t2 && !t.equals(t2)) {
                return false;
            }
            return true;
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(T t, T t2) {
            return ((Comparable) t).compareTo(t2);
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(T t) {
            if (t == null) {
                return 0;
            }
            if (FastComparator._Rehash) {
                return FastComparator.REHASH.hashCodeOf(t);
            }
            return t.hashCode();
        }

        public Object readResolve() {
            return FastComparator.DEFAULT;
        }

        @Override // java.lang.Object
        public String toString() {
            return "Default";
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c<T> extends FastComparator<T> {
        private c() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(T t, T t2) {
            if (t == null) {
                if (t2 != null) {
                    return false;
                }
            } else if (t != t2 && !t.equals(t2)) {
                return false;
            }
            return true;
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(T t, T t2) {
            return ((Comparable) t).compareTo(t2);
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(T t) {
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public Object readResolve() {
            return FastComparator.DIRECT;
        }

        @Override // java.lang.Object
        public String toString() {
            return "Direct";
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends FastComparator {
        private d() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(Object obj, Object obj2) {
            if (obj == obj2) {
                return true;
            }
            return false;
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(Object obj) {
            int identityHashCode = System.identityHashCode(obj);
            if (!FastComparator._Rehash) {
                return identityHashCode;
            }
            int i = identityHashCode + (~(identityHashCode << 9));
            int i2 = i ^ (i >>> 14);
            int i3 = i2 + (i2 << 4);
            return i3 ^ (i3 >>> 10);
        }

        public Object readResolve() {
            return FastComparator.IDENTITY;
        }

        @Override // java.lang.Object
        public String toString() {
            return "Identity";
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends FastComparator {
        private e() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(Object obj, Object obj2) {
            boolean z = obj instanceof String;
            if (z && (obj2 instanceof String)) {
                return obj.equals(obj2);
            }
            if ((obj instanceof CharSequence) && (obj2 instanceof String)) {
                CharSequence charSequence = (CharSequence) obj;
                String str = (String) obj2;
                int length = str.length();
                if (charSequence.length() != length) {
                    return false;
                }
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    if (str.charAt(i) != charSequence.charAt(i)) {
                        return false;
                    }
                    i = i2;
                }
                return true;
            } else if (z && (obj2 instanceof CharSequence)) {
                CharSequence charSequence2 = (CharSequence) obj2;
                String str2 = (String) obj;
                int length2 = str2.length();
                if (charSequence2.length() != length2) {
                    return false;
                }
                int i3 = 0;
                while (i3 < length2) {
                    int i4 = i3 + 1;
                    if (str2.charAt(i3) != charSequence2.charAt(i3)) {
                        return false;
                    }
                    i3 = i4;
                }
                return true;
            } else if (obj != null && obj2 != null) {
                CharSequence charSequence3 = (CharSequence) obj;
                CharSequence charSequence4 = (CharSequence) obj2;
                int length3 = charSequence3.length();
                if (charSequence4.length() != length3) {
                    return false;
                }
                int i5 = 0;
                while (i5 < length3) {
                    int i6 = i5 + 1;
                    if (charSequence3.charAt(i5) != charSequence4.charAt(i5)) {
                        return false;
                    }
                    i5 = i6;
                }
                return true;
            } else if (obj == obj2) {
                return true;
            } else {
                return false;
            }
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int i = 0;
            if (obj instanceof String) {
                if (obj2 instanceof String) {
                    return ((String) obj).compareTo((String) obj2);
                }
                String str = (String) obj;
                CharSequence charSequence = (CharSequence) obj2;
                int min = Math.min(str.length(), charSequence.length());
                while (true) {
                    int i2 = min - 1;
                    if (min == 0) {
                        return str.length() - charSequence.length();
                    }
                    char charAt = str.charAt(i);
                    int i3 = i + 1;
                    char charAt2 = charSequence.charAt(i);
                    if (charAt != charAt2) {
                        return charAt - charAt2;
                    }
                    min = i2;
                    i = i3;
                }
            } else if (obj2 instanceof String) {
                return -compare(obj2, obj);
            } else {
                CharSequence charSequence2 = (CharSequence) obj;
                CharSequence charSequence3 = (CharSequence) obj2;
                int min2 = Math.min(charSequence2.length(), charSequence3.length());
                while (true) {
                    int i4 = min2 - 1;
                    if (min2 == 0) {
                        return charSequence2.length() - charSequence3.length();
                    }
                    char charAt3 = charSequence2.charAt(i);
                    int i5 = i + 1;
                    char charAt4 = charSequence3.charAt(i);
                    if (charAt3 != charAt4) {
                        return charAt3 - charAt4;
                    }
                    min2 = i4;
                    i = i5;
                }
            }
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(Object obj) {
            if (obj == null) {
                return 0;
            }
            if ((obj instanceof String) || (obj instanceof Text)) {
                return obj.hashCode();
            }
            CharSequence charSequence = (CharSequence) obj;
            int length = charSequence.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i = (i * 31) + charSequence.charAt(i2);
            }
            return i;
        }

        public Object readResolve() {
            return FastComparator.LEXICAL;
        }

        @Override // java.lang.Object
        public String toString() {
            return "Lexical";
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class f<T> extends FastComparator<T> {
        private f() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(T t, T t2) {
            if (t == null) {
                if (t2 != null) {
                    return false;
                }
            } else if (t != t2 && !t.equals(t2)) {
                return false;
            }
            return true;
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(T t, T t2) {
            return ((Comparable) t).compareTo(t2);
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(T t) {
            if (t == null) {
                return 0;
            }
            int hashCode = t.hashCode();
            int i = hashCode + (~(hashCode << 9));
            int i2 = i ^ (i >>> 14);
            int i3 = i2 + (i2 << 4);
            return i3 ^ (i3 >>> 10);
        }

        public Object readResolve() {
            return FastComparator.REHASH;
        }

        @Override // java.lang.Object
        public String toString() {
            return "Rehash";
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class g extends FastComparator {
        private g() {
        }

        @Override // javolution.util.FastComparator
        public boolean areEqual(Object obj, Object obj2) {
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj != obj2 && !obj.equals(obj2)) {
                return false;
            }
            return true;
        }

        @Override // javolution.util.FastComparator, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((String) obj).compareTo((String) obj2);
        }

        @Override // javolution.util.FastComparator
        public int hashCodeOf(Object obj) {
            String str;
            int length;
            if (obj == null || (length = (str = (String) obj).length()) == 0) {
                return 0;
            }
            int i = length - 1;
            int charAt = (str.charAt(length >> 1) * 1009) + (str.charAt(i) * TimeNerCollection.TIME_SPLIT_CHAR) + str.charAt(0);
            int i2 = length >> 2;
            return (str.charAt(i - i2) * 8539) + (str.charAt(i2) * 27583) + charAt;
        }

        public Object readResolve() {
            return FastComparator.STRING;
        }

        @Override // java.lang.Object
        public String toString() {
            return "String";
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    static {
        Boolean bool = new Boolean(isPoorSystemHash());
        REHASH_SYSTEM_HASHCODE = new a(bool);
        _Rehash = bool.booleanValue();
    }

    private static boolean isPoorSystemHash() {
        boolean[] zArr = new boolean[64];
        for (int i = 0; i < 64; i++) {
            zArr[new Object().hashCode() & 63] = true;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 64; i3++) {
            i2 += zArr[i3] ? 1 : 0;
        }
        if (i2 < 16) {
            return true;
        }
        return false;
    }

    public abstract boolean areEqual(T t, T t2);

    @Override // java.util.Comparator
    public abstract int compare(T t, T t2);

    public abstract int hashCodeOf(T t);
}
