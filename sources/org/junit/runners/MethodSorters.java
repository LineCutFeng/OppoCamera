package org.junit.runners;

import com.oplus.aiunit.vision.h0d;
import java.lang.reflect.Method;
import java.util.Comparator;

/* loaded from: classes3.dex */
public enum MethodSorters {
    NAME_ASCENDING(h0d.b),
    JVM(null),
    DEFAULT(h0d.f4879a);
    
    private final Comparator<Method> comparator;

    MethodSorters(Comparator comparator) {
        this.comparator = comparator;
    }

    public Comparator<Method> getComparator() {
        return this.comparator;
    }
}
