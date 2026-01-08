package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvAsset.kt */
/* loaded from: classes9.dex */
public final class a32 extends sg1 {
    public final Bitmap g;
    public final b32 h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a32(Application application, Uri uri, Bitmap bitmap) {
        super(application, uri, null, IAvAsset.AvAssetType.BITMAP);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.g = bitmap;
        this.h = new b32(bitmap);
    }

    @Override // com.oplus.aiunit.vision.sg1, com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public final void a(IAvAsset iAvAsset) {
        Intrinsics.checkNotNullParameter(iAvAsset, "otherAsset");
        this.h.d = iAvAsset.b();
    }

    @Override // com.oplus.aiunit.vision.sg1, com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public final z3a b() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.sg1
    public final int e() {
        return this.g.getByteCount();
    }
}
