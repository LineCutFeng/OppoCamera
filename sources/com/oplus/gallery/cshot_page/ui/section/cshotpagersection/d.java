package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.bnh;
import com.oplus.aiunit.vision.bpi;
import com.oplus.aiunit.vision.bxk;
import com.oplus.aiunit.vision.c4n;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.dr2;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.fnh;
import com.oplus.aiunit.vision.gpi;
import com.oplus.aiunit.vision.hoe;
import com.oplus.aiunit.vision.hq2;
import com.oplus.aiunit.vision.jcl;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kr7;
import com.oplus.aiunit.vision.nq2;
import com.oplus.aiunit.vision.oki;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.u22;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.xq2;
import com.oplus.aiunit.vision.z6l;
import com.oplus.aiunit.vision.zmh;
import com.oplus.aiunit.vision.zq2;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nCShotPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPhotoSlotLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPhotoSlotLoadingProxy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
/* loaded from: classes8.dex */
public final class d implements bxk {
    public static final b e = b.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final CShotViewModel f13914a;
    public final hoe b;
    public final ArrayList c = new ArrayList();
    public final Lazy d = LazyKt.lazy(dr2.INSTANCE);

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f13915a;
        public final t7l b;
        public final com.oplus.gallery.photopager.d c;

        public a(int i, t7l t7l) {
            Intrinsics.checkNotNullParameter(t7l, "reply");
            this.f13915a = i;
            this.b = t7l;
            this.c = t7l.f10242a;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13915a == (aVar = (a) obj).f13915a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f13915a) * 31);
        }

        public final String toString() {
            return "BindDataRequest(slot=" + this.f13915a + ", reply=" + this.b + ')';
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Float, Float> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Float invoke(float f) {
            return Float.valueOf(1.0f - ((float) Math.pow((double) (1.0f - f), (double) 2.5f)));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a();
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* renamed from: com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$d  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0756d {

        /* renamed from: a  reason: collision with root package name */
        public final int f13916a;
        public final vbb b;
        public Drawable c;
        public hq2 d;
        public Drawable e;
        public zv5<View, Drawable> f;

        public C0756d() {
            throw null;
        }

        public C0756d(int i, vbb vbb) {
            this.f13916a = i;
            this.b = vbb;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }

        public final boolean equals(Object obj) {
            C0756d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0756d) && this.f13916a == (dVar = (C0756d) obj).f13916a && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e) && Intrinsics.areEqual(this.f, dVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int hashCode = Integer.hashCode(this.f13916a) * 31;
            int i5 = 0;
            vbb vbb = this.b;
            if (vbb == null) {
                i = 0;
            } else {
                i = vbb.hashCode();
            }
            int i6 = (hashCode + i) * 31;
            Drawable drawable = this.c;
            if (drawable == null) {
                i2 = 0;
            } else {
                i2 = drawable.hashCode();
            }
            int i7 = (i6 + i2) * 31;
            hq2 hq2 = this.d;
            if (hq2 == null) {
                i3 = 0;
            } else {
                i3 = hq2.hashCode();
            }
            int i8 = (i7 + i3) * 31;
            Drawable drawable2 = this.e;
            if (drawable2 == null) {
                i4 = 0;
            } else {
                i4 = drawable2.hashCode();
            }
            int i9 = (i8 + i4) * 31;
            zv5<View, Drawable> zv5 = this.f;
            if (zv5 != null) {
                i5 = zv5.hashCode();
            }
            return i9 + i5;
        }

        public final String toString() {
            return "SlotViewData(slot=" + this.f13916a + ", itemViewData=" + this.b + ", thumbnailDrawable=" + this.c + ", cShotPagerOverlay=" + this.d + ", contentDrawable=" + this.e + ", contentRenderer=" + this.f + ')';
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13917a;

        public e(xq2 xq2) {
            Intrinsics.checkNotNullParameter(xq2, "function");
            this.f13917a = xq2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13917a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13917a;
        }

        public final int hashCode() {
            return this.f13917a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13917a.invoke(obj);
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<c, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final void invoke(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class g implements c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f13918a;
        public final /* synthetic */ t7l b;

        public g(String str, t7l t7l) {
            this.f13918a = str;
            this.b = t7l;
        }

        @Override // com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.c
        public final void a() {
            kg8.e("CShotPhotoSlotLoadingProxy", this.f13918a + ", finish: " + this.b, null);
        }
    }

    public d(LifecycleOwner lifecycleOwner, CShotViewModel cShotViewModel, nq2 nq2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(nq2, "overlayScratch");
        this.f13914a = cShotViewModel;
        this.b = nq2;
        cShotViewModel.getActiveInfoLiveData().observe(lifecycleOwner, new e(new xq2(this)));
    }

    public static final boolean b(d dVar, vbb vbb) {
        if (vbb == null) {
            dVar.getClass();
            return false;
        }
        qlc qlc = (qlc) dVar.f13914a.B.b(vbb.getPosition());
        if (qlc == null) {
            return false;
        }
        return kr7.g(qlc);
    }

    public static final boolean e(d dVar, t7l t7l) {
        dVar.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.I(new zq2(booleanRef, zv5.k(), dVar));
        }
        vbb vbb = o(t7l).b;
        if (vbb != null) {
            dVar.f13914a.V().h(vbb, new etk.a());
        }
        k3c.a(new StringBuilder("releaseContent isReleased = "), booleanRef.element, "CShotPhotoSlotLoadingProxy", null);
        return booleanRef.element;
    }

    public static final boolean j(d dVar, t7l t7l, etk etk) {
        int i;
        int i2;
        C0756d dVar2;
        vbb vbb;
        CShotViewModel cShotViewModel = dVar.f13914a;
        Lifecycle lifecycle = cShotViewModel.v;
        if (lifecycle != null && lifecycle.getCurrentState().compareTo(Lifecycle.State.CREATED) <= 0) {
            return true;
        }
        Integer value = cShotViewModel.x.getValue();
        if (value != null && value.intValue() == -1) {
            return true;
        }
        if (value != null) {
            i = value.intValue();
        } else {
            i = 0;
        }
        if (etk instanceof etk.b) {
            i2 = 3;
        } else {
            i2 = 1;
        }
        if (Math.abs(t7l.f10242a.b - i) > i2) {
            return true;
        }
        vei vei = cShotViewModel.j.i;
        com.oplus.gallery.photopager.d dVar3 = t7l.f10242a;
        if (!vei.b(dVar3.b)) {
            return true;
        }
        Object obj = dVar3.g;
        if (obj instanceof C0756d) {
            dVar2 = (C0756d) obj;
        } else {
            dVar2 = null;
        }
        if (dVar2 == null || (vbb = dVar2.b) == null) {
            return true;
        }
        vbb vbb2 = cShotViewModel.j.b[dVar3.b];
        if (vbb2 == null) {
            return false;
        }
        return true ^ Intrinsics.areEqual(vbb.getId(), vbb2.getId());
    }

    public static C0756d o(t7l t7l) {
        C0756d dVar;
        com.oplus.gallery.photopager.d dVar2 = t7l.f10242a;
        Object obj = dVar2.g;
        if (obj instanceof C0756d) {
            dVar = (C0756d) obj;
        } else {
            dVar = null;
        }
        if (dVar == null) {
            return new C0756d(dVar2.b, null);
        }
        return dVar;
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        p("[shouldBindData] slot: " + u22.f10242a.b + ", viewData: " + u22.f10242a.g, u22, new g(this, u22));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        p("[shouldReleaseContent] slot: " + bpi.f10242a.b + ", viewData: " + bpi.f10242a.g, bpi, new l(this, bpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        p("[shouldPrepareContent] slot: " + zmh.f10242a.b + ", viewData: " + zmh.f10242a.g, zmh, new h(zmh, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        p("[shouldStartPresentation] slot: " + z6l.f10242a.b + ", viewData: " + z6l.f10242a.g, z6l, new n(z6l, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        p("[shouldReleaseThumbnail] slot: " + gpi.f10242a.b + ", viewData: " + gpi.f10242a.g, gpi, new m(this, gpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        p("[shouldStopPresentation] slot: " + jcl.f10242a.b + ", viewData: " + jcl.f10242a.g, jcl, new o(jcl, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        p("[shouldRecycleContentRenderer] slot: " + oki.f10242a.b + ", viewData: " + oki.f10242a.g, oki, new k(this, oki));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i, int i2) {
        p(cfi.a("[shouldCacheData] startSlot: ", i, ", endSlot: ", i2), null, f.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        p("[shouldPrepareThumbnail] slot: " + fnh.f10242a.b + ", viewData: " + fnh.f10242a.g, fnh, new j(this, fnh));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        p("[shouldUnbindData] slot: " + c4n.f10242a.b + ", viewData: " + c4n.f10242a.g, c4n, new p(this, c4n));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        p("[shouldPrepareContentRenderer] slot: " + bnh.f10242a.b + ", viewData: " + bnh.f10242a.g, bnh, new i(this, bnh));
    }

    public final void p(String str, t7l t7l, Function1<? super c, Unit> function1) {
        Object obj;
        g gVar = new g(str, t7l);
        Log.d("CShotPhotoSlotLoadingProxy", str);
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke(gVar);
            obj = Result.m99constructorimpl(gVar);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            if (t7l != null) {
                t7l.b("reply.failure.fault");
            }
            kg8.o("CShotPhotoSlotLoadingProxy", str + ", failed", r2);
        }
    }
}
