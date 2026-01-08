package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class sm8 extends Lambda implements Function0<String> {
    final /* synthetic */ String $searchText;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sm8(String str) {
        super(0);
        this.$searchText = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q15.a(new StringBuilder("[performAISearchQuery] failed for searchText='"), this.$searchText, '\'');
    }
}
