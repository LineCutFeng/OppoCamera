package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ff9 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $uri;
    final /* synthetic */ re9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ff9(re9 re9, Uri uri) {
        super(0);
        this.this$0 = re9;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupBitmapOperationCache] originalBitmap get null from CompatSubImage. preState=" + this.this$0.F + ", uri=" + this.$uri;
    }
}
