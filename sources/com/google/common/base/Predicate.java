package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public interface Predicate<T> {
    boolean apply(@ParametricNullness T t);

    @Override // java.lang.Object
    boolean equals(Object obj);
}
