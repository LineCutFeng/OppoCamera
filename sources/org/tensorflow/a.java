package org.tensorflow;

import com.oplus.aiunit.vision.be8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public enum a {
    f16393a(1),
    DOUBLE(2),
    INT32(3),
    UINT8(4),
    e(7),
    INT64(9),
    g(10);
    
    private static final a[] i = values();
    private static final Map<Class<?>, a> j;
    private final int h;

    static {
        a aVar = f16393a;
        a aVar2 = DOUBLE;
        a aVar3 = INT32;
        a aVar4 = UINT8;
        a aVar5 = e;
        a aVar6 = INT64;
        a aVar7 = g;
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(Float.class, aVar);
        hashMap.put(Double.class, aVar2);
        hashMap.put(Integer.class, aVar3);
        hashMap.put(org.tensorflow.a.a.class, aVar4);
        hashMap.put(Long.class, aVar6);
        hashMap.put(Boolean.class, aVar7);
        hashMap.put(String.class, aVar5);
    }

    a(int i2) {
        this.h = i2;
    }

    public int a() {
        return this.h;
    }

    public static a a(int i2) {
        a[] aVarArr = i;
        for (a aVar : aVarArr) {
            if (aVar.h == i2) {
                return aVar;
            }
        }
        StringBuilder a2 = be8.a("DataType ", i2, " is not recognized in Java (version ");
        a2.append(TensorFlow.version());
        a2.append(")");
        throw new IllegalArgumentException(a2.toString());
    }
}
