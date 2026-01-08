package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class aoi extends Lambda implements Function0<String> {
    public static final aoi INSTANCE = new aoi();

    public aoi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[exportCShotPic] cshot info cannot be null";
    }
}
