package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class md9 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $resultUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public md9(Uri uri) {
        super(0);
        this.$resultUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<insertLocalMediaIfNeed>: result uri = " + this.$resultUri;
    }
}
