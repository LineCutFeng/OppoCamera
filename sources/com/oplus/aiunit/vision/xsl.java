package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskConfigStrategy.kt */
/* loaded from: classes9.dex */
public class xsl {
    public ld7 a() {
        return new ld7(false, null, 7);
    }

    public <T> int b(T t) {
        return 0;
    }

    public <T> int c(T t) {
        return 10;
    }

    public final <T> int d(yca yca, T t) {
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        if (!yca.isInBackground()) {
            if (yca.isInForeground()) {
                return b(t);
            }
            if (yca.isOnPreload()) {
                return c(t);
            }
            if (yca.isOnDestroy()) {
                return -1;
            }
        }
        return 100;
    }

    public <T> String e(T t) {
        return "LoadTask";
    }

    public boolean f() {
        return false;
    }
}
