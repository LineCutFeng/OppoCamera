package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddClipView.kt */
/* loaded from: classes11.dex */
public final class gu implements g6a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4751a;

    public gu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4751a = context.getColor(R$color.add_item_background_normal);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void b(ClipViewWrapper clipViewWrapper, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(clipViewWrapper, "view");
        Intrinsics.checkNotNullParameter(str, "path");
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void c(Canvas canvas, ClipViewWrapper clipViewWrapper) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(clipViewWrapper, "clipViewWrapper");
        canvas.drawColor(this.f4751a);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void a() {
    }
}
