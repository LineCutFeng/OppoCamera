package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lu4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewMaskContract.kt */
/* loaded from: classes9.dex */
public final class cuh extends Lambda implements Function0<String> {
    final /* synthetic */ lu4.a $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cuh(lu4.a aVar) {
        super(0);
        this.$event = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCoordinateEvent] event=" + this.$event;
    }
}
