package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class n91 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $contentUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Uri uri) {
        super(0);
        this.$contentUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[extractLivePhotoVideo] Failed to extract micro video from " + this.$contentUri + ", is the micro video written correctly?";
    }
}
