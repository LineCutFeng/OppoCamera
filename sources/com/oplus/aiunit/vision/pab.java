package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuRecoverManager.kt */
/* loaded from: classes10.dex */
public final class pab extends Lambda implements Function0<String> {
    public static final pab INSTANCE = new pab();

    public pab() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[useSrcImage] do not support ipu recover";
    }
}
