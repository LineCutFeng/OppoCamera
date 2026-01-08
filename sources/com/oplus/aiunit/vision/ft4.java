package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.et4;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentObserverManager.kt */
/* loaded from: classes9.dex */
public final class ft4 extends Lambda implements Function1<Integer, CopyOnWriteArraySet<et4.a>> {
    public static final ft4 INSTANCE = new ft4();

    public ft4() {
        super(1);
    }

    public final CopyOnWriteArraySet<et4.a> invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new CopyOnWriteArraySet<>();
    }
}
