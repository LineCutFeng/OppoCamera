package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RealTexture.kt */
/* loaded from: classes12.dex */
public final class cgi extends Lambda implements Function1<nvl, hgi> {
    public static final cgi INSTANCE = new cgi();

    public cgi() {
        super(1);
    }

    public final hgi invoke(nvl nvl) {
        Intrinsics.checkNotNullParameter(nvl, "it");
        return new hgi(nvl);
    }
}
