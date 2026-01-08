package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageLoadingLockManager.kt */
/* loaded from: classes9.dex */
public final class lua extends Lambda implements Function0<String> {
    final /* synthetic */ long $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lua(long j) {
        super(0);
        this.$key = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[loadingMediaBitmap] key: "), this.$key, " get bitmap from cache");
    }
}
