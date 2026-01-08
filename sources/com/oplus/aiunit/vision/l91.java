package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class l91 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $contentUri;
    final /* synthetic */ i0d $microVideo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l91(i0d i0d, Uri uri) {
        super(0);
        this.$microVideo = i0d;
        this.$contentUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[extractLivePhotoVideo] illegal microVideo offset:" + this.$microVideo.b + " or length:" + this.$microVideo.c + " for " + this.$contentUri;
    }
}
