package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.animation.Animator;
import android.graphics.Rect;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineAnimator.kt */
/* loaded from: classes9.dex */
public final class l extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ PhotoThumbLineAnimator.c $layoutInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(PhotoThumbLineAnimator.c cVar) {
        super(1);
        this.$layoutInfo = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "it");
        PhotoThumbLineAnimator.c cVar = this.$layoutInfo;
        PhotoThumbLineAnimator.d dVar = cVar.d;
        dVar.getClass();
        Rect rect = cVar.c;
        Intrinsics.checkNotNullParameter(rect, "rect");
        dVar.b = rect;
        dVar.a(rect);
        this.$layoutInfo.d.b(false);
    }
}
