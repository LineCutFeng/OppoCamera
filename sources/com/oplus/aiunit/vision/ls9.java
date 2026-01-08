package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrOliveDrawable.kt */
/* loaded from: classes8.dex */
public final class ls9 extends yod implements rba {
    public final /* synthetic */ rba d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ls9(Drawable drawable, Drawable drawable2, rba rba, lpd lpd) {
        super(drawable, drawable2, lpd);
        Intrinsics.checkNotNullParameter(drawable, "coverDrawable");
        Intrinsics.checkNotNullParameter(drawable2, "videoDrawable");
        Intrinsics.checkNotNullParameter(rba, "hdrImageContent");
        Intrinsics.checkNotNullParameter(lpd, "oliveImageContent");
        this.d = rba;
    }

    @Override // com.oplus.aiunit.vision.rba
    public final Bitmap f() {
        return this.d.f();
    }

    @Override // com.oplus.aiunit.vision.rba
    public final IHdrMetadataPack getMetadata() {
        return this.d.getMetadata();
    }

    @Override // com.oplus.aiunit.vision.yod
    public final boolean v() {
        if (!super.v() || !f().isRecycled()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.yod
    public final void w() {
        super.w();
        f().recycle();
    }
}
