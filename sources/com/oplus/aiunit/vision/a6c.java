package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class a6c extends Lambda implements Function0<String> {
    final /* synthetic */ dda.b $alreadyAddedMarker;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6c(dda.b bVar) {
        super(0);
        this.$alreadyAddedMarker = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addMarker has added marker " + this.$alreadyAddedMarker + ", not add again, end";
    }
}
