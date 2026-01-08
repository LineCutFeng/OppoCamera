package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewMaskContract.kt */
@SourceDebugExtension({"SMAP\nPreviewMaskContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewMaskContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/preview/PreviewMaskContract$createHidePreviewMaskTask$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,682:1\n262#2,2:683\n*S KotlinDebug\n*F\n+ 1 PreviewMaskContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/preview/PreviewMaskContract$createHidePreviewMaskTask$1\n*L\n527#1:683,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yth implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xth f12712a;
    public final /* synthetic */ int b;

    public yth(xth xth, int i, Drawable drawable) {
        this.f12712a = xth;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xth xth = this.f12712a;
        if (Intrinsics.areEqual(xth.n, this)) {
            xth.n = null;
        }
        ImageView imageView = xth.c;
        imageView.setVisibility(8);
        imageView.setImageDrawable(null);
        imageView.setBackgroundColor(0);
        xth.u(a.h.b);
        int i = this.b;
        if (xth.p(i)) {
            xth.d.a(i);
        }
    }
}
