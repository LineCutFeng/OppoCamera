package com.oplus.aiunit.vision;

import android.view.View;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreInflateViewHelper.kt */
/* loaded from: classes9.dex */
public final class blh extends Lambda implements Function1<Integer, ArrayBlockingQueue<View>> {
    public static final blh INSTANCE = new blh();

    public blh() {
        super(1);
    }

    public final ArrayBlockingQueue<View> invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new ArrayBlockingQueue<>(1);
    }
}
