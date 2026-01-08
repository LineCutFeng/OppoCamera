package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoCache.kt */
/* loaded from: classes9.dex */
public final class ab9 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $uri;
    final /* synthetic */ long $version;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ab9(Uri uri, long j) {
        super(0);
        this.$uri = uri;
        this.$version = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getFaceDataFromCache> uri=" + this.$uri + ", version=" + this.$version;
    }
}
