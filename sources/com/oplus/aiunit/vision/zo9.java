package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class zo9 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $contentUri;
    final /* synthetic */ String $filePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zo9(String str, Uri uri) {
        super(0);
        this.$filePath = str;
        this.$contentUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestOplusUhdrResource filePath:" + hma.l(this.$filePath) + " contentUri:" + this.$contentUri;
    }
}
