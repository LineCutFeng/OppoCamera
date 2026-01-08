package javolution.xml.stream;

import com.oplus.aiunit.vision.zm7;
import com.oplus.aiunit.vision.zxb;

/* loaded from: classes4.dex */
public class XMLStreamException extends Exception {
    private static final long serialVersionUID = 1;
    private zxb _location;
    private Throwable _nested;

    public XMLStreamException() {
    }

    public zxb getLocation() {
        return null;
    }

    public Throwable getNestedException() {
        return this._nested;
    }

    @Override // java.lang.Throwable, java.lang.Object
    public String toString() {
        String obj = super.toString();
        if (this._nested == null) {
            return obj;
        }
        StringBuilder b = zm7.b(obj, " caused by ");
        b.append(this._nested.toString());
        return b.toString();
    }

    public XMLStreamException(String str) {
        super(str);
    }

    public XMLStreamException(Throwable th) {
        this._nested = th;
    }

    public XMLStreamException(String str, Throwable th) {
        super(str);
        this._nested = th;
    }

    public XMLStreamException(String str, zxb zxb, Throwable th) {
        super(str);
        this._nested = th;
    }

    public XMLStreamException(String str, zxb zxb) {
        super(str);
    }
}
