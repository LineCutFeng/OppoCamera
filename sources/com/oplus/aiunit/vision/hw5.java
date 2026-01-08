package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DrawableThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class hw5 extends ax1 {
    public final Drawable l;
    public final String m;
    public final IThumbTask.TaskType n = IThumbTask.TaskType.LOCAL;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hw5(Context context, Drawable drawable, StyleData styleData) {
        super(context, styleData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        this.l = drawable;
        this.m = hw5.class.getSimpleName() + '{' + drawable.hashCode() + '}';
    }

    @Override // com.oplus.gallery.basebiz.task.IThumbTask
    public final IThumbTask.TaskType b() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Drawable f(Bitmap bitmap) {
        ggl ggl = new ggl(this.b);
        Bitmap n = w52.n(this.l, null);
        Intrinsics.checkNotNullExpressionValue(n, "drawableToBitmap(...)");
        return ggl.c(ggl, n, 0, 6);
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Bitmap g() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.coa
    public final String getId() {
        return this.m;
    }
}
