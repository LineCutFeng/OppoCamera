package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.graphics.Rect;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineAnimator.kt */
/* loaded from: classes9.dex */
public final class m extends Lambda implements Function2<Rect, Float, Unit> {
    final /* synthetic */ PhotoThumbLineAnimator.c $layoutInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(PhotoThumbLineAnimator.c cVar) {
        super(2);
        this.$layoutInfo = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Rect rect, Float f) {
        invoke(rect, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Rect rect, float f) {
        Intrinsics.checkNotNullParameter(rect, "currentRect");
        PhotoThumbLineAnimator.d dVar = this.$layoutInfo.d;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        dVar.b = rect;
        dVar.a(rect);
    }
}
