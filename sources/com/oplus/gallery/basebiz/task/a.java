package com.oplus.gallery.basebiz.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vlc;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaItemThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class a extends ax1 {
    public final qlc l;
    public final String m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, qlc qlc, StyleData styleData) {
        super(context, styleData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        this.l = qlc;
        this.m = a.class.getSimpleName() + '{' + qlc.b + '}';
    }

    @Override // com.oplus.gallery.basebiz.task.IThumbTask
    public final IThumbTask.TaskType b() {
        if (this.l.D() == 1) {
            return IThumbTask.TaskType.CLOUD;
        }
        if (this.j) {
            return IThumbTask.TaskType.LOCAL_RETRY;
        }
        return IThumbTask.TaskType.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Drawable f(Bitmap bitmap) {
        if (bitmap != null) {
            return new ggl(this.b).a(bitmap, vlc.g(this.l), null);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Bitmap g() {
        boolean z;
        pxa<Bitmap> e = e(this.l, this.b);
        if (e == null) {
            return null;
        }
        if (e.b == LoadStatus.LOW_RESOLUTION) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        return e.f8733a;
    }

    @Override // com.oplus.aiunit.vision.coa
    public final String getId() {
        return this.m;
    }
}
