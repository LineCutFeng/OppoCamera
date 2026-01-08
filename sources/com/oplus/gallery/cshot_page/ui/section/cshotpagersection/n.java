package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.c7m;
import com.oplus.aiunit.vision.d9m;
import com.oplus.aiunit.vision.e9m;
import com.oplus.aiunit.vision.t0h;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class n extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ t7l $reply;
        final /* synthetic */ d.c $this_watchReplyMethod;
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, t7l t7l, d.c cVar) {
            super(1);
            this.this$0 = dVar;
            this.$reply = t7l;
            this.$this_watchReplyMethod = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                d dVar = this.this$0;
                t7l t7l = this.$reply;
                d.b bVar = d.e;
                dVar.getClass();
                Drawable drawable = d.o(t7l).e;
                if (drawable instanceof e9m) {
                    c7m c7m = ((e9m) drawable).w;
                    t0h t0h = c7m instanceof t0h ? (t0h) c7m : null;
                    if (t0h != null) {
                        ((d9m) this.this$0.f13914a.V().f.getValue()).b(t0h);
                    }
                }
                this.$reply.e();
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(t7l t7l, d dVar) {
        super(1);
        this.$reply = t7l;
        this.this$0 = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(d.c cVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        t7l t7l = this.$reply;
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.M(new a(this.this$0, t7l, cVar));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.$reply.b("reply.failure.load_failed");
            cVar.a();
        }
    }
}
