package com.oplus.aiunit.vision;

import android.os.ParcelFileDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalVideoBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class pxb extends Lambda implements Function0<String> {
    final /* synthetic */ ParcelFileDescriptor $parcelFileDescriptor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pxb(ParcelFileDescriptor parcelFileDescriptor) {
        super(0);
        this.$parcelFileDescriptor = parcelFileDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeVideoThumbnailWithKeyFrame] openFileDescriptor" + this.$parcelFileDescriptor.getFileDescriptor();
    }
}
