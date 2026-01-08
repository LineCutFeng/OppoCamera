package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.ry0;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;

/* compiled from: AiIDPhotoSizeMenuDataAdapter.kt */
/* loaded from: classes10.dex */
public final class a implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder f15253a;

    public a(AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder photoSizeViewHolder) {
        this.f15253a = photoSizeViewHolder;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        AiIDPhotoSizeMenuDataAdapter.PhotoSizeViewHolder photoSizeViewHolder = this.f15253a;
        Drawable background = photoSizeViewHolder.f.getBackground();
        if (background != null) {
            background.setAlpha(kw6.c(f, photoSizeViewHolder.h));
        }
    }
}
