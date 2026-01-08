package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureDetector.kt */
/* loaded from: classes8.dex */
public final class wq7 extends Lambda implements Function0<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uriForGetType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wq7(Context context, Uri uri) {
        super(0);
        this.$context = context;
        this.$uriForGetType = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$context.getContentResolver().getType(this.$uriForGetType);
    }
}
