package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditPhotoOperation.kt */
/* loaded from: classes8.dex */
public final class b36 extends Lambda implements Function0<String> {
    final /* synthetic */ ColorSpace $colorSpace;
    final /* synthetic */ Drawable $this_drawableToBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b36(Drawable drawable, ColorSpace colorSpace) {
        super(0);
        this.$this_drawableToBitmap = drawable;
        this.$colorSpace = colorSpace;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "drawableToBitmap. transfer " + this.$this_drawableToBitmap + " to bitmap. colorSpace=" + this.$colorSpace;
    }
}
