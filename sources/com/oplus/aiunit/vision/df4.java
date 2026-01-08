package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class df4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public df4(int i, Uri uri) {
        super(0);
        this.$layoutSlot = i;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPopoutInternal] is fetching now, skip this one, layoutSlot:" + this.$layoutSlot + ", uri = " + this.$uri;
    }
}
