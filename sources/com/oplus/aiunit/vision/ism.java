package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class ism extends Lambda implements Function1<ra7, yk7> {
    public static final ism INSTANCE = new ism();

    public ism() {
        super(1);
    }

    public final yk7 invoke(ra7 ra7) {
        Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
        return (yk7) pz9.c(ra7, yk7.s);
    }
}
