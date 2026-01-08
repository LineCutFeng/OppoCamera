package com.oplus.gallery.basebiz.transition;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.evh;
import com.oplus.aiunit.vision.hmg;
import com.oplus.aiunit.vision.img;
import com.oplus.aiunit.vision.jmg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kmg;
import com.oplus.aiunit.vision.lmg;
import com.oplus.aiunit.vision.mmg;
import com.oplus.aiunit.vision.nmg;
import com.oplus.aiunit.vision.o6f;
import com.oplus.aiunit.vision.omg;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.x63;
import com.oplus.aiunit.vision.xx0;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.c;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class l extends Lambda implements Function1<Drawable, Unit> {
    final /* synthetic */ PhotoPageTransitionManager.b.C0640b $exitThumbnailTransition;
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(PhotoPageTransitionManager photoPageTransitionManager, PhotoPageTransitionManager.b.C0640b bVar) {
        super(1);
        this.this$0 = photoPageTransitionManager;
        this.$exitThumbnailTransition = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
        invoke(drawable);
        return Unit.INSTANCE;
    }

    public final void invoke(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        PhotoPageTransitionManager photoPageTransitionManager = this.this$0;
        xx0<Color> xx0 = this.$exitThumbnailTransition.c;
        Unit unit = null;
        if (xx0 != null) {
            c.a.a(photoPageTransitionManager.c, new xx0(xx0.f12306a, xx0.b, xx0.c, null, xx0.e, null, null, 0.0f, 0.0f, 0, 1000), null, null, null, null, 30);
            StringBuilder sb = new StringBuilder("[doExitColorTransition] duration: ");
            sb.append(xx0.f12306a);
            sb.append(" startDelay: ");
            x63.b(sb, xx0.b, "PhotoPageTransitionManager", null);
        } else {
            photoPageTransitionManager.getClass();
        }
        PhotoPageTransitionManager.b.C0640b bVar = this.$exitThumbnailTransition;
        PhotoPageTransitionManager photoPageTransitionManager2 = this.this$0;
        boolean z = bVar.f13479a;
        AnimateStyle animateStyle = bVar.b;
        xx0<Rect> xx02 = bVar.d;
        photoPageTransitionManager2.getClass();
        if (xx02 != null) {
            Rect rect = (Rect) ArraysKt.lastOrNull(xx02.c);
            Integer num = xx02.d;
            boolean z2 = false;
            if ((rect != null && rect.isEmpty()) && num != null) {
                kg8.i("PhotoPageTransitionManager", hmg.INSTANCE, 2);
                String n = photoPageTransitionManager2.e.n();
                if (n == null) {
                    n = "";
                }
                Rect g = photoPageTransitionManager2.e.g(num.intValue(), n);
                if (g != null) {
                    if (!(!g.isEmpty())) {
                        g = null;
                    }
                    if (g != null) {
                        Rect rect2 = (Rect) ArraysKt.lastOrNull(xx02.c);
                        if (rect2 != null) {
                            rect2.set(g);
                        }
                        kg8.z("PhotoPageTransitionManager", null, new img(g));
                    }
                }
            }
            if (xx02.f12306a != 0) {
                if (xx02.c.length == 0) {
                    z2 = true;
                }
                if (!z2) {
                    evh evh = photoPageTransitionManager2.b;
                    evh.c = 1.0f;
                    evh.d = 0.0f;
                    Intrinsics.checkNotNullParameter(animateStyle, "<set-?>");
                    evh.m = animateStyle;
                    evh.f(drawable);
                    Rect invoke = photoPageTransitionManager2.d.invoke();
                    Intrinsics.checkNotNullParameter(invoke, "<set-?>");
                    evh.l = invoke;
                    o6f k = photoPageTransitionManager2.e.k((Rect) ArraysKt.lastOrNull(xx02.c));
                    Intrinsics.checkNotNullParameter(k, "<set-?>");
                    evh.i = k;
                    k kVar = new k(photoPageTransitionManager2, z);
                    c.a.a(photoPageTransitionManager2.b, xx02, new j(photoPageTransitionManager2), new kmg(photoPageTransitionManager2, kVar), new lmg(photoPageTransitionManager2, kVar), null, 16);
                    kg8.i("PhotoPageTransitionManager", new mmg(xx02), 2);
                    unit = Unit.INSTANCE;
                }
            }
            photoPageTransitionManager2.c(photoPageTransitionManager2.e.p());
            photoPageTransitionManager2.f = PhotoPageTransitionManager.a.EXIT_FINISHED;
            qi8.b("PhotoPageTransitionManager.exitPhotoPage", new omg(z, photoPageTransitionManager2));
            kg8.i("PhotoPageTransitionManager", new jmg(z), 2);
            return;
        }
        if (unit == null) {
            photoPageTransitionManager2.f = PhotoPageTransitionManager.a.EXIT_FINISHED;
            photoPageTransitionManager2.e.e();
            kg8.i("PhotoPageTransitionManager", nmg.INSTANCE, 2);
        }
    }
}
