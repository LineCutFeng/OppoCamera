package io.reactivex.internal.util;

import com.oplus.aiunit.vision.zc8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public enum ArrayListSupplier implements Callable<List<Object>>, zc8<Object, List<Object>> {
    INSTANCE;

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> zc8<O, List<T>> asFunction() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.zc8
    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public List<Object> call() {
        return new ArrayList();
    }
}
