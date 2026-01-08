package com.oplus.gallery.foundation.util.multiprocess;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransBitmapBinder.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/util/multiprocess/TransBitmapBinder;", "Lcom/oplus/gallery/foundation/util/multiprocess/ITransBitmap$Stub;", "image", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getImage", "()Landroid/graphics/Bitmap;", "getBitmap", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransBitmapBinder extends ITransBitmap.Stub {
    private final Bitmap image;

    public TransBitmapBinder(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        this.image = bitmap;
    }

    @Override // com.oplus.gallery.foundation.util.multiprocess.ITransBitmap
    public Bitmap getBitmap() {
        return this.image;
    }

    public final Bitmap getImage() {
        return this.image;
    }
}
