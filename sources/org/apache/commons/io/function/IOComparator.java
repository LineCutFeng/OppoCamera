package org.apache.commons.io.function;

import java.util.Comparator;
import org.apache.commons.io.function.IOComparator;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOComparator<T> {
    /* access modifiers changed from: private */
    /* synthetic */ default int lambda$asComparator$0(Object obj, Object obj2) {
        return Uncheck.compare(this, obj, obj2);
    }

    default Comparator<T> asComparator() {
        return new Comparator() { // from class: com.oplus.aiunit.vision.rea
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return IOComparator.this.lambda$asComparator$0(obj, obj2);
            }
        };
    }

    int compare(T t, T t2);
}
