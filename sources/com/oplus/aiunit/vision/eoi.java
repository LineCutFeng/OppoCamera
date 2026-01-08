package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class eoi extends Lambda implements Function0<String> {
    public static final eoi INSTANCE = new eoi();

    public eoi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releaseCShot] selectedIds isEmpty";
    }
}
