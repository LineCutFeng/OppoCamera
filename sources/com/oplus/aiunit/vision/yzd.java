package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveExt.kt */
/* loaded from: classes8.dex */
public final class yzd extends Lambda implements Function0<String> {
    final /* synthetic */ npd $srcOlivePhoto;
    final /* synthetic */ long $targetFlag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzd(long j, npd npd) {
        super(0);
        this.$targetFlag = j;
        this.$srcOlivePhoto = npd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "migrateOliveFeatureFlag, result=" + this.$targetFlag + ", source=" + this.$srcOlivePhoto.f;
    }
}
