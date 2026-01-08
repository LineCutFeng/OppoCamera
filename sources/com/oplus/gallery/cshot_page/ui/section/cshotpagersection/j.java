package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.hq2;
import com.oplus.aiunit.vision.mn2;
import com.oplus.aiunit.vision.mq0;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.tv5;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(d dVar, t7l t7l) {
        super(1);
        this.this$0 = dVar;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2(vbb vbb, d.c cVar, d dVar, t7l t7l, Drawable drawable) {
        float f;
        mq0 mq0;
        Intrinsics.checkNotNullParameter(vbb, "$this_apply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Unit unit = null;
        d.C0756d dVar2 = null;
        if (drawable != null) {
            d.b bVar = d.e;
            dVar.getClass();
            d.o(t7l).c = drawable;
            com.oplus.gallery.photopager.d dVar3 = t7l.f10242a;
            Drawable drawable2 = dVar3.i;
            boolean z = drawable2 instanceof mq0;
            if (!z) {
                mq0 mq02 = new mq0();
                mq02.f7278a = RangesKt.coerceAtLeast(400L, 0L);
                mq02.b(0, drawable);
                dVar3.v(mq02);
            } else {
                if (z) {
                    mq0 = (mq0) drawable2;
                } else {
                    mq0 = null;
                }
                if (mq0 != null) {
                    PathInterpolator pathInterpolator = mq0.k;
                    mq0.a(drawable, 0, null);
                }
            }
            Intrinsics.checkNotNullParameter(drawable, "<this>");
            if (drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
                f = 1.0f;
            } else {
                f = ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight());
            }
            Object obj = dVar3.g;
            if (obj instanceof d.C0756d) {
                dVar2 = (d.C0756d) obj;
            }
            if (dVar2 != null) {
                f fVar = new f(dVar3, dVar, f, dVar2);
                hq2 hq2 = dVar2.d;
                if (hq2 != null) {
                    fVar.invoke((f) hq2);
                    dVar3.c(hq2);
                } else {
                    dVar.b.a(new e(dVar2, fVar, dVar3));
                }
            }
            t7l.e();
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            t7l.b("reply.failure.load_failed");
        }
        cVar.a();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(d.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        d dVar = this.this$0;
        t7l t7l = this.$reply;
        d.b bVar = d.e;
        dVar.getClass();
        vbb vbb = d.o(t7l).b;
        if (vbb != null) {
            d dVar2 = this.this$0;
            mn2.i(dVar2.f13914a.V(), vbb, new etk.b(d.b(dVar2, vbb) ? 2 : 3), new tv5(cVar, dVar2, this.$reply) { // from class: com.oplus.aiunit.vision.gr2
                public final /* synthetic */ d.c b;
                public final /* synthetic */ d c;
                public final /* synthetic */ t7l d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    j.invoke$lambda$3$lambda$2(vbb.this, this.b, this.c, this.d, drawable);
                }
            });
        }
    }
}
