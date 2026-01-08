package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class om8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $pageSize;
    final /* synthetic */ String $pageToken;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public om8(String str, int i) {
        super(0);
        this.$pageToken = str;
        this.$pageSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSearchMedia] start, pageToken:" + this.$pageToken + ", pageSize:" + this.$pageSize;
    }
}
