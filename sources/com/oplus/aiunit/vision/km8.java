package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class km8 extends Lambda implements Function0<String> {
    final /* synthetic */ String $token;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public km8(String str) {
        super(0);
        this.$token = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[buildNextPageToken] token:" + this.$token;
    }
}
