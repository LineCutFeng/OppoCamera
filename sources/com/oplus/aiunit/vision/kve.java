package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PendingIntentExt.kt */
/* loaded from: classes9.dex */
public final class kve {
    public static final void a(PendingIntent pendingIntent) {
        int i;
        Intrinsics.checkNotNullParameter(pendingIntent, "<this>");
        if (h01.c()) {
            if (h01.a()) {
                i = 3;
            } else {
                i = 1;
            }
            pendingIntent.send(null, 0, null, null, null, null, ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(i).toBundle());
            return;
        }
        pendingIntent.send();
    }
}
