package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class f6c extends Lambda implements Function0<String> {
    final /* synthetic */ dda.c $cameraConfig;
    final /* synthetic */ e6c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f6c(e6c e6c, dda.c cVar) {
        super(0);
        this.this$0 = e6c;
        this.$cameraConfig = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createMapView, this " + this.this$0 + " cameraConfig " + this.$cameraConfig + " start";
    }
}
