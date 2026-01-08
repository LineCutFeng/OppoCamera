package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.aiunit.vision.dda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class w5c extends Lambda implements Function0<String> {
    final /* synthetic */ dda.c $cameraConfig;
    final /* synthetic */ ViewGroup $viewContainer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w5c(ViewGroup viewGroup, dda.c cVar) {
        super(0);
        this.$viewContainer = viewGroup;
        this.$cameraConfig = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addMapViewToGroup viewContainer " + this.$viewContainer + ", cameraConfig " + this.$cameraConfig + " start";
    }
}
