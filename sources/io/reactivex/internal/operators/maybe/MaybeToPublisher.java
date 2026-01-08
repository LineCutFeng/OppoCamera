package io.reactivex.internal.operators.maybe;

import com.oplus.aiunit.vision.j8i;
import com.oplus.aiunit.vision.khc;
import com.oplus.aiunit.vision.lhc;
import com.oplus.aiunit.vision.zc8;

/* loaded from: classes4.dex */
public enum MaybeToPublisher implements zc8<khc<Object>, j8i<Object>> {
    INSTANCE;

    public static <T> zc8<khc<T>, j8i<T>> instance() {
        return INSTANCE;
    }

    public j8i<Object> apply(khc<Object> khc) {
        return new lhc(khc);
    }
}
