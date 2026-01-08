package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class r5g extends Lambda implements Function0<String> {
    final /* synthetic */ uwc $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r5g(uwc uwc) {
        super(0);
        this.$it = uwc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[subscribeSelfFlow] updateMenuFlow collect: " + this.$it;
    }
}
