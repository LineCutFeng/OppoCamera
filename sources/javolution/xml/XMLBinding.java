package javolution.xml;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.b6o;
import com.oplus.aiunit.vision.c6o;
import com.oplus.aiunit.vision.d6o;
import com.oplus.aiunit.vision.wmi;
import java.util.Collection;
import java.util.Map;
import javolution.util.FastMap;
import javolution.xml.stream.XMLStreamException;

/* loaded from: classes4.dex */
public class XMLBinding implements b5j, XMLSerializable {
    static final XMLBinding DEFAULT = new XMLBinding();
    static final b6o OBJECT_XML = new a();
    static final b6o COLLECTION_XML = new b();
    static final b6o MAP_XML = new c();
    private QName _classAttribute = QName.valueOf("class");
    private final FastMap _classToAlias = new FastMap();
    private final FastMap _aliasToClass = new FastMap();

    /* loaded from: classes4.dex */
    public static class a extends b6o {
        public a() {
            super(Object.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends b6o {
        public b() {
            super(Collection.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends b6o {
        public c() {
            super(Map.class);
        }
    }

    public b6o getFormat(Class cls) {
        b6o b6o = OBJECT_XML;
        b6o b6o2 = (b6o) wmi.f11764a.f(cls, b6o.class, true);
        if (b6o2 != null) {
            return b6o2;
        }
        return b6o;
    }

    public Class readClass(c6o c6o, boolean z) {
        QName qName;
        if (z) {
            QName qName2 = this._classAttribute;
            if (qName2 != null) {
                qName2.getNamespaceURI();
                this._classAttribute.getLocalName();
                qName = QName.valueOf(c6o.c());
                if (qName == null) {
                    throw new XMLStreamException("Cannot retrieve class (class attribute not found)");
                }
            } else {
                throw new XMLStreamException("Binding has no class attribute defined, cannot retrieve class");
            }
        } else {
            qName = QName.valueOf(c6o.a(), c6o.b());
        }
        Class cls = (Class) this._aliasToClass.get(qName);
        if (cls != null) {
            return cls;
        }
        Class cls2 = (Class) this._aliasToClass.get(QName.valueOf(qName.getLocalName()));
        if (cls2 != null) {
            return cls2;
        }
        Class a2 = wmi.f11764a.a(qName.getLocalName());
        if (a2 != null) {
            this._aliasToClass.put(qName, a2);
            return a2;
        }
        throw new XMLStreamException("Class " + ((Object) qName.getLocalName()) + " not found (see javolution.lang.Reflection to support additional class loader)");
    }

    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        this._classAttribute = QName.valueOf("class");
        this._aliasToClass.reset();
        this._classToAlias.reset();
    }

    public void setAlias(Class cls, QName qName) {
        this._classToAlias.put(cls, qName);
        this._aliasToClass.put(qName, cls);
    }

    public void setClassAttribute(QName qName) {
        this._classAttribute = qName;
    }

    public void writeClass(Class cls, d6o d6o, boolean z) {
        String str;
        QName qName = (QName) this._classToAlias.get(cls);
        if (qName != null) {
            str = qName.toString();
        } else {
            str = cls.getName();
        }
        if (z) {
            QName qName2 = this._classAttribute;
            if (qName2 != null) {
                if (qName2.getNamespaceURI() == null) {
                    this._classAttribute.getLocalName();
                    QName.j2meToCharSeq(str);
                    d6o.b();
                    return;
                }
                this._classAttribute.getNamespaceURI();
                this._classAttribute.getLocalName();
                QName.j2meToCharSeq(str);
                d6o.a();
            }
        } else if (qName == null) {
            QName.j2meToCharSeq(str);
            d6o.d();
        } else if (qName.getNamespaceURI() == null) {
            qName.getLocalName();
            d6o.d();
        } else {
            qName.getNamespaceURI();
            qName.getLocalName();
            d6o.c();
        }
    }

    public final void setClassAttribute(String str) {
        setClassAttribute(str == null ? null : QName.valueOf(str));
    }

    public final void setAlias(Class cls, String str) {
        setAlias(cls, QName.valueOf(str));
    }
}
