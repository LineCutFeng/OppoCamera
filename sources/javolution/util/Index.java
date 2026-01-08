package javolution.util;

import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.mgi;
import com.oplus.aiunit.vision.wmi;
import com.oplus.aiunit.vision.zvl;
import java.io.IOException;
import java.util.List;
import javolution.text.Text;
import javolution.text.TextBuilder;
import javolution.util.FastCollection;
import javolution.xml.XMLSerializable;

/* loaded from: classes4.dex */
public final class Index extends Number implements Comparable<Index>, FastCollection.b, mgi, XMLSerializable {
    private static final Runnable AUGMENT_NEGATIVE;
    private static final Runnable AUGMENT_POSITIVE;
    private static final awc IMMORTAL_MEMORY;
    private static final int INCREASE_AMOUNT = 32;
    public static final br4<Integer> INITIAL_LAST;
    static final zvl TEXT_FORMAT;
    public static final Index ZERO;
    private static Index[] _NegativeIndices = null;
    private static Index[] _PositiveIndices = null;
    private static int _PositiveIndicesLength = 0;
    private static final long serialVersionUID = 1;
    private final int _value;
    private static int _NegativeIndicesLength = 2;
    public static final br4<Integer> INITIAL_FIRST = new a(new Integer(-1));

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a(Integer num) {
            super(num);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends br4 {
        public b(Integer num) {
            super(num);
        }
    }

    /* loaded from: classes4.dex */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            int i = Index._PositiveIndicesLength + 32;
            for (int i2 = Index._PositiveIndicesLength; i2 < i; i2++) {
                Index index = new Index(i2, null);
                if (Index._PositiveIndices.length <= i2) {
                    Index[] indexArr = new Index[Index._PositiveIndices.length * 2];
                    System.arraycopy(Index._PositiveIndices, 0, indexArr, 0, Index._PositiveIndices.length);
                    Index[] unused = Index._PositiveIndices = indexArr;
                }
                Index._PositiveIndices[i2] = index;
            }
            Index.access$012(32);
        }
    }

    /* loaded from: classes4.dex */
    public static class d implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            int i = Index._NegativeIndicesLength + 32;
            for (int i2 = Index._NegativeIndicesLength; i2 < i; i2++) {
                Index index = new Index(-i2, null);
                if (Index._NegativeIndices.length <= i2) {
                    Index[] indexArr = new Index[Index._NegativeIndices.length * 2];
                    System.arraycopy(Index._NegativeIndices, 0, indexArr, 0, Index._NegativeIndices.length);
                    Index[] unused = Index._NegativeIndices = indexArr;
                }
                Index._NegativeIndices[i2] = index;
            }
            Index.access$312(32);
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends zvl {
        public e() {
            super(Index.class);
        }

        @Override // com.oplus.aiunit.vision.zvl
        public final Appendable a(Object obj, TextBuilder textBuilder) {
            return jz9.b(((Index) obj).intValue(), textBuilder);
        }
    }

    static {
        Index index = new Index(0);
        ZERO = index;
        Index[] indexArr = new Index[32];
        _NegativeIndices = indexArr;
        indexArr[0] = index;
        indexArr[1] = new Index(-1);
        Index[] indexArr2 = new Index[32];
        _PositiveIndices = indexArr2;
        indexArr2[0] = index;
        int i = 1;
        while (true) {
            Index[] indexArr3 = _PositiveIndices;
            if (i < indexArr3.length) {
                indexArr3[i] = new Index(i);
                i++;
            } else {
                int length = indexArr3.length;
                _PositiveIndicesLength = length;
                INITIAL_LAST = new b(new Integer(length - 1));
                IMMORTAL_MEMORY = awc.f2121a;
                AUGMENT_POSITIVE = new c();
                AUGMENT_NEGATIVE = new d();
                TEXT_FORMAT = new e();
                return;
            }
        }
    }

    public /* synthetic */ Index(int i, a aVar) {
        this(i);
    }

    public static /* synthetic */ int access$012(int i) {
        int i2 = _PositiveIndicesLength + i;
        _PositiveIndicesLength = i2;
        return i2;
    }

    public static /* synthetic */ int access$312(int i) {
        int i2 = _NegativeIndicesLength + i;
        _NegativeIndicesLength = i2;
        return i2;
    }

    private static synchronized Index createNegative(int i) {
        synchronized (Index.class) {
            if (i < _NegativeIndicesLength) {
                return _NegativeIndices[i];
            }
            while (i >= _NegativeIndicesLength) {
                awc awc = IMMORTAL_MEMORY;
                Runnable runnable = AUGMENT_NEGATIVE;
                awc.getClass();
                runnable.run();
            }
            return _NegativeIndices[i];
        }
    }

    private static synchronized Index createPositive(int i) {
        synchronized (Index.class) {
            if (i < _PositiveIndicesLength) {
                return _PositiveIndices[i];
            }
            while (i >= _PositiveIndicesLength) {
                awc awc = IMMORTAL_MEMORY;
                Runnable runnable = AUGMENT_POSITIVE;
                awc.getClass();
                runnable.run();
            }
            return _PositiveIndices[i];
        }
    }

    public static List<Index> rangeOf(int i, int i2) {
        FastTable newInstance = FastTable.newInstance();
        while (i < i2) {
            newInstance.add(valueOf(i));
            i++;
        }
        return newInstance;
    }

    public static void setMinimumRange(int i, int i2) {
        if (i <= i2) {
            valueOf(i);
            valueOf(i2);
            return;
        }
        throw new IllegalArgumentException();
    }

    public static Index valueOf(int i) {
        if (i < 0) {
            return valueOfNegative(-i);
        }
        if (i < _PositiveIndicesLength) {
            return _PositiveIndices[i];
        }
        return createPositive(i);
    }

    private static Index valueOfNegative(int i) {
        if (i < _NegativeIndicesLength) {
            return _NegativeIndices[i];
        }
        return createNegative(i);
    }

    public static List<Index> valuesOf(int... iArr) {
        FastTable newInstance = FastTable.newInstance();
        for (int i : iArr) {
            newInstance.add(valueOf(i));
        }
        return newInstance;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return (double) intValue();
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) intValue();
    }

    @Override // javolution.util.FastCollection.b
    public final FastCollection.b getNext() {
        return valueOf(this._value + 1);
    }

    @Override // javolution.util.FastCollection.b
    public final FastCollection.b getPrevious() {
        return valueOf(this._value - 1);
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return this._value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this._value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) intValue();
    }

    public final Object readResolve() {
        return valueOf(this._value);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x001a */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: javolution.text.TextBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [javolution.text.TextBuilder] */
    @Override // java.lang.Object
    public String toString() {
        zvl.b.d dVar;
        zvl.b.d dVar2 = zvl.b.f13159a;
        TextBuilder textBuilder = 1;
        zvl.a aVar = (zvl.a) wmi.f11764a.f(Index.class, zvl.a.class, true);
        if (aVar == null) {
            dVar = zvl.b.f13159a;
        } else {
            dVar = (zvl) aVar.a();
        }
        try {
            dVar.getClass();
            textBuilder = TextBuilder.newInstance();
            try {
                dVar.a(this, textBuilder);
                return textBuilder.toString();
            } catch (IOException unused) {
                throw new Error();
            }
        } finally {
            TextBuilder.recycle(textBuilder);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x001a */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: javolution.text.TextBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [javolution.text.TextBuilder] */
    @Override // com.oplus.aiunit.vision.mgi
    public Text toText() {
        zvl.b.d dVar;
        zvl.b.d dVar2 = zvl.b.f13159a;
        TextBuilder textBuilder = 1;
        zvl.a aVar = (zvl.a) wmi.f11764a.f(Index.class, zvl.a.class, true);
        if (aVar == null) {
            dVar = zvl.b.f13159a;
        } else {
            dVar = (zvl) aVar.a();
        }
        try {
            dVar.getClass();
            textBuilder = TextBuilder.newInstance();
            try {
                dVar.a(this, textBuilder);
                return textBuilder.toText();
            } catch (IOException unused) {
                throw new Error();
            }
        } finally {
            TextBuilder.recycle(textBuilder);
        }
    }

    private Index(int i) {
        this._value = i;
    }

    public final int compareTo(Index index) {
        return this._value - index._value;
    }
}
