package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleViewControllerImpl.kt */
/* loaded from: classes10.dex */
public final class f03 extends Lambda implements Function0<String> {
    public static final f03 INSTANCE = new f03();

    public f03() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateCapsuleViewPosition] can't not calculate topMargin because drawingOutBound is null";
    }
}
