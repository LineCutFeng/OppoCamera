package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoAutoCropTransitionThumbnailAdapter.kt */
@SourceDebugExtension({"SMAP\nPhotoAutoCropTransitionThumbnailAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoAutoCropTransitionThumbnailAdapter.kt\ncom/oplus/gallery/basebiz/transition/adapter/PhotoAutoCropTransitionThumbnailAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes8.dex */
public final class o6f implements qia {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f7905a = new Rect();
    public final Rect b = new Rect();
    public final Rect c = new Rect();

    @Override // com.oplus.aiunit.vision.qia
    public final Rect a(Drawable drawable, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(drawable, "content");
        Rect rect = this.f7905a;
        Rect rect2 = this.b;
        Rect rect3 = this.c;
        tgc.v(rect, rect2, f, rect3);
        if (rect3.isEmpty() || i2 <= 0) {
            return new Rect();
        }
        float f2 = ((float) i) / ((float) i2);
        if (((float) rect3.width()) / ((float) rect3.height()) > f2) {
            int height = (((int) (((float) rect3.height()) * f2)) - rect3.width()) / 2;
            return new Rect(rect3.left - height, rect3.top, rect3.right + height, rect3.bottom);
        }
        int width = (((int) (((float) rect3.width()) / f2)) - rect3.height()) / 2;
        return new Rect(rect3.left, rect3.top - width, rect3.right, rect3.bottom + width);
    }

    public final void b(Drawable drawable, wy4 wy4, int i) {
        int i2;
        int i3;
        Rect b;
        if (drawable != null) {
            i2 = drawable.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        if (drawable != null) {
            i3 = drawable.getIntrinsicHeight();
        } else {
            i3 = 0;
        }
        Rect rect = this.f7905a;
        rect.set(0, 0, i2, i3);
        if (!(wy4 == null || (b = wy4.b(i2, i3, i)) == null)) {
            rect.set(b);
        }
        Rect rect2 = this.b;
        rect2.set(0, 0, i2, i3);
        kg8.e("PhotoAutoCropTransitionThumbnailAdapter", "updateParameters. cropRect=" + wy4 + ", degrees=" + i + ", startRect=" + rect + ", endRect=" + rect2, null);
    }
}
