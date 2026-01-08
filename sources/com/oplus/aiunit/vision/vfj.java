package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScopeDomain.kt */
/* loaded from: classes10.dex */
public final class vfj extends Lambda implements Function0<String> {
    public static final vfj INSTANCE = new vfj();

    public vfj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "runBlockingCatch: ";
    }
}
