package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemoriesSingleCoverThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class qvc extends ax1 {
    public final qlc l;
    public boolean m;
    public int n;
    public Bitmap o;
    public final String p;

    /* compiled from: MemoriesSingleCoverThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qvc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qvc qvc) {
            super(0);
            this.this$0 = qvc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLoadBitmap: bitmap is null, mediaItem: " + this.this$0.l;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvc(Context context, qlc qlc, StyleData styleData) {
        super(context, styleData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        this.l = qlc;
        this.p = qvc.class.getSimpleName() + '{' + qlc.b + '}';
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
        Bitmap bitmap;
        int i;
        Bitmap k;
        boolean z;
        pxa<Bitmap> e = e(this.l, this.b);
        Unit unit = null;
        if (e != null) {
            if (e.b == LoadStatus.LOW_RESOLUTION) {
                z = true;
            } else {
                z = false;
            }
            this.j = z;
            bitmap = e.f8733a;
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            if (this.m && (k = w52.k((i = this.n), i, bitmap)) != null) {
                Intrinsics.checkNotNull(k);
                mr7.a(45, k);
                this.o = k;
                if (!Intrinsics.areEqual(k, k)) {
                    k.recycle();
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H("MemoriesSingleCoverThumbnailTask", 3, new a(this));
        }
        return bitmap;
    }

    @Override // com.oplus.aiunit.vision.coa
    public final String getId() {
        return this.p;
    }
}
