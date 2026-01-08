package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mxm;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class nym extends Lambda implements Function1<mxm.b, String> {
    public static final nym INSTANCE = new nym();

    public nym() {
        super(1);
    }

    public final String invoke(mxm.b bVar) {
        return String.valueOf(bVar.b);
    }
}
