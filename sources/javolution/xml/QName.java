package javolution.xml;

import com.oplus.aiunit.vision.w93;
import javolution.text.TextBuilder;
import javolution.util.FastComparator;
import javolution.util.FastMap;

/* loaded from: classes4.dex */
public final class QName implements XMLSerializable, CharSequence {
    private static final FastMap FULL_NAME_TO_QNAME = new FastMap().setKeyComparator(FastComparator.LEXICAL).shared();
    private final transient w93 _localName;
    private final transient w93 _namespaceURI;
    private final String _toString;

    private QName(String str, String str2, String str3) {
        w93 w93;
        if (str == null) {
            w93 = null;
        } else {
            w93 = new w93(str);
        }
        this._namespaceURI = w93;
        this._localName = new w93(str2);
        this._toString = str3;
    }

    private static QName createNoNamespace(String str) {
        String str2;
        String str3;
        if (str.length() <= 0 || str.charAt(0) != '{') {
            str3 = null;
            str2 = str;
        } else {
            int lastIndexOf = str.lastIndexOf(125);
            str2 = str.substring(lastIndexOf + 1);
            str3 = str.substring(1, lastIndexOf);
        }
        QName qName = new QName(str3, str2, str);
        FastMap fastMap = FULL_NAME_TO_QNAME;
        synchronized (fastMap) {
            QName qName2 = (QName) fastMap.putIfAbsent(str, qName);
            if (qName2 != null) {
                qName = qName2;
            }
        }
        return qName;
    }

    public static CharSequence j2meToCharSeq(Object obj) {
        return (CharSequence) obj;
    }

    private Object readResolve() {
        return valueOf(this._toString);
    }

    public static QName valueOf(CharSequence charSequence) {
        QName qName = (QName) FULL_NAME_TO_QNAME.get(charSequence);
        return qName != null ? qName : createNoNamespace(charSequence.toString());
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this._toString.charAt(i);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    public CharSequence getLocalName() {
        return this._localName;
    }

    public CharSequence getNamespaceURI() {
        return this._namespaceURI;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this._toString.hashCode();
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this._toString.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return j2meToCharSeq(this._toString.substring(i, i2));
    }

    @Override // java.lang.Object, java.lang.CharSequence
    public String toString() {
        return this._toString;
    }

    public static QName valueOf(String str) {
        QName qName = (QName) FULL_NAME_TO_QNAME.get(str);
        return qName != null ? qName : createNoNamespace(str);
    }

    public static QName valueOf(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null) {
            return valueOf(charSequence2);
        }
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            newInstance.append('{');
            newInstance.append(charSequence);
            newInstance.append('}');
            newInstance.append(charSequence2);
            return valueOf(newInstance);
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }
}
