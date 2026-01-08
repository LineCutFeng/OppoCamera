package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class d91 extends Lambda implements Function0<String> {
    final /* synthetic */ u74 $dataSource;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d91(u74 u74) {
        super(0);
        this.$dataSource = u74;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[transcodeVideo]: get LocalMediaItem failed, uri: " + this.$dataSource.f10686a + " may not be a valid uri.";
    }
}
