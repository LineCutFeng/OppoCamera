package com.oplus.aiunit.vision;

import java.io.Serializable;

/* compiled from: SerializableValueDescription.java */
/* loaded from: classes3.dex */
public final class oyj implements Serializable {
    private final String value;

    private oyj(Object obj) {
        this.value = String.valueOf(obj);
    }

    public static Object asSerializableValue(Object obj) {
        if (obj == null || (obj instanceof Serializable)) {
            return obj;
        }
        return new oyj(obj);
    }

    @Override // java.lang.Object
    public String toString() {
        return this.value;
    }
}
