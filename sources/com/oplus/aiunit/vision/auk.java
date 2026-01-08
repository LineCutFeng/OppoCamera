package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
/* loaded from: classes10.dex */
public final class auk implements bxk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2095a;
    public final Function1<Integer, qlc> b;
    public final Function1<Integer, Drawable> c;
    public final Function1<IntRange, Unit> d;

    /* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes10.dex */
    public interface a {
        void a();
    }

    /* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ int $endSlot;
        final /* synthetic */ int $startSlot;
        final /* synthetic */ auk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(auk auk, int i, int i2) {
            super(1);
            this.this$0 = auk;
            this.$startSlot = i;
            this.$endSlot = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$watchReplyMethod");
            this.this$0.d.invoke(new IntRange(this.$startSlot, this.$endSlot));
        }
    }

    /* compiled from: SlidingShowPhotoPagerLoadingProxy.kt */
    /* loaded from: classes10.dex */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f2096a;
        public final /* synthetic */ t7l b;

        public c(String str, t7l t7l) {
            this.f2096a = str;
            this.b = t7l;
        }

        @Override // com.oplus.aiunit.vision.auk.a
        public final void a() {
            kg8.e("PhotoSlotLoadingProxy", this.f2096a + ", finish: " + this.b, null);
        }
    }

    public auk(Context context, SlidingShowViewModel.b bVar, muk muk, nuk nuk) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "onGetViewData");
        Intrinsics.checkNotNullParameter(muk, "onGetDrawable");
        Intrinsics.checkNotNullParameter(nuk, "onShouldCacheImage");
        this.f2095a = context;
        this.b = bVar;
        this.c = muk;
        this.d = nuk;
    }

    @VisibleForTesting(otherwise = 2)
    public static void b(String str, t7l t7l, Function1 function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(function1, "block");
        c cVar = new c(str, t7l);
        Log.d("PhotoSlotLoadingProxy", str);
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke(cVar);
            obj = Result.m99constructorimpl(cVar);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            if (t7l != null) {
                t7l.b("reply.failure.fault");
            }
            kg8.o("PhotoSlotLoadingProxy", str + ", failed", r5);
        }
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        b("[shouldBindData] slot: " + u22.f10242a.b + ' ' + u22, u22, new buk(this, u22));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        b("[shouldReleaseContent] slot: " + bpi.f10242a.b + ", " + bpi.f10242a.g, bpi, new guk(bpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        b("[shouldPrepareContent] slot: " + zmh.f10242a.b + ", " + zmh.f10242a.g, zmh, new cuk(zmh));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        b("[shouldStartPresentation] slot: " + z6l.f10242a.b + ", " + z6l.f10242a.g, z6l, new iuk(z6l));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        b("[shouldReleaseThumbnail] slot: " + gpi.f10242a.b + ", " + gpi.f10242a.g, gpi, new huk(gpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        b("[shouldStopPresentation] slot: " + jcl.f10242a.b + ", " + jcl.f10242a.g, jcl, new juk(jcl));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        b("[shouldRecycleContentRenderer] slot: " + oki.f10242a.b + ", " + oki.f10242a.g, oki, new fuk(oki));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i, int i2) {
        b(cfi.a("[shouldCacheData] from: ", i, ", to: ", i2), null, new b(this, i, i2));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        b("[shouldPrepareThumbnail] slot: " + fnh.f10242a.b + ", " + fnh.f10242a.g, fnh, new euk(this, fnh));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        b("[shouldUnbindData] slot: " + c4n.f10242a.b + ", " + c4n.f10242a.g, c4n, new kuk(c4n));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        b("[shouldPrepareContentRenderer] slot: " + bnh.f10242a.b + ", " + bnh.f10242a.g, bnh, new duk(bnh, this));
    }
}
