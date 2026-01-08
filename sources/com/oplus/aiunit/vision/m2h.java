package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTrackViewModel.kt */
/* loaded from: classes8.dex */
public final class m2h extends Lambda implements Function0<String> {
    final /* synthetic */ String $fromPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2h(String str) {
        super(0);
        this.$fromPage = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trackEnterEventFromPickedPage fromPage:" + this.$fromPage;
    }
}
