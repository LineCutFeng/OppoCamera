package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class z0g extends Lambda implements Function0<String> {
    public static final z0g INSTANCE = new z0g();

    public z0g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkIsSupportLns] mediaItem is not a original file,  unable to execute L&S";
    }
}
