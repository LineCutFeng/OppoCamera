package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class a91 extends Lambda implements Function0<String> {
    final /* synthetic */ fin $bestSpec;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a91(fin fin) {
        super(0);
        this.$bestSpec = fin;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[transcodeVideo] bestSpec = " + this.$bestSpec;
    }
}
