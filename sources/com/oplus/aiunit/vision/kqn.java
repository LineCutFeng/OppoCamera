package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class kqn extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $materiasDirectory;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kqn(tt7 tt7) {
        super(0);
        this.$materiasDirectory = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getDownloadDirectory] materiasDirectory: " + que.b.a(this.$materiasDirectory.f()) + ", mkdirs failed";
    }
}
