package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BurstCacheService.kt */
/* loaded from: classes8.dex */
public final class bh2 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ boolean $decodeFromExifFirst;
    final /* synthetic */ Uri $finalUri;
    final /* synthetic */ eh2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bh2(eh2 eh2, Uri uri, boolean z) {
        super(0);
        this.this$0 = eh2;
        this.$finalUri = uri;
        this.$decodeFromExifFirst = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        eh2 eh2 = this.this$0;
        Uri uri = this.$finalUri;
        Intrinsics.checkNotNullExpressionValue(uri, "$finalUri");
        boolean z = this.$decodeFromExifFirst;
        String str = eh2.c;
        eh2.getClass();
        if (!z) {
            return null;
        }
        try {
            ParcelFileDescriptor d = oc7.d(eh2.f3683a, uri, "r", "BurstCacheService");
            if (d == null) {
                return null;
            }
            Bitmap thumbnailBitmap = new ExifInterface(d.getFileDescriptor()).getThumbnailBitmap();
            CloseableKt.closeFinally(d, null);
            return thumbnailBitmap;
        } catch (Exception e) {
            kg8.s("BurstCacheService", 3, null, new yg2(e), 4);
            return null;
        }
    }
}
