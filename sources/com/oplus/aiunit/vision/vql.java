package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class vql extends zhm {
    public final /* synthetic */ ImageView i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vql(ImageView imageView, wj5 wj5, boolean z, boolean z2) {
        super(imageView, wj5, z, z2);
        this.i = imageView;
    }

    @Override // com.oplus.aiunit.vision.zhm
    public final void h(float f) {
        Drawable background = this.i.getBackground();
        if (background != null) {
            background.setAlpha((int) (f * 255.0f));
        }
    }
}
