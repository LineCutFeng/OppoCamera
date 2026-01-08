package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.qph;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class qph implements bxk {

    /* renamed from: a  reason: collision with root package name */
    public final PresentationContentViewModel f9098a;
    public final ArrayList b = new ArrayList();

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<PresentationContentViewModel.d, Unit> {
        final /* synthetic */ qph this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qph qph) {
            super(1);
            this.this$0 = qph;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PresentationContentViewModel.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0087 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0008 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.d r9) {
            /*
                r8 = this;
                com.oplus.aiunit.vision.qph r8 = r8.this$0
                java.util.ArrayList r9 = r8.b
                java.util.Iterator r9 = r9.iterator()
            L_0x0008:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L_0x008c
                java.lang.Object r0 = r9.next()
                com.oplus.aiunit.vision.qph$b r0 = (com.oplus.aiunit.vision.qph.b) r0
                int r1 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.X
                com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel r1 = r8.f9098a
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$d> r1 = r1.u
                int r2 = r0.f9099a
                com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r1 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.Companion.b(r2, r1)
                java.lang.String r2 = "bindDataRequest"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                com.oplus.aiunit.vision.t7l r2 = r0.b
                boolean r3 = r2.c()
                r4 = 0
                java.lang.String r5 = "PresentationPhotoSlotLoadingProxy"
                int r6 = r0.f9099a
                if (r3 != 0) goto L_0x007f
                boolean r3 = r2.d()
                if (r3 == 0) goto L_0x0039
                goto L_0x007f
            L_0x0039:
                if (r1 != 0) goto L_0x0042
                java.lang.String r0 = "[handleBindDataRequest] data is null, slot="
                com.oplus.aiunit.vision.sum.a(r0, r6, r5, r4)
                r0 = 0
                goto L_0x0085
            L_0x0042:
                int r3 = r1.getPosition()
                com.oplus.aiunit.vision.qph$c r0 = r0.c
                if (r3 == r6) goto L_0x006a
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "[handleBindDataRequest] reply index changed, slot="
                r1.<init>(r3)
                r1.append(r6)
                java.lang.String r1 = r1.toString()
                com.oplus.aiunit.vision.kg8.e(r5, r1, r4)
                java.lang.String r1 = "failedAction"
                java.lang.String r3 = "reply.failure.invalid_data"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                r2.b(r3)
                r0.a()
                goto L_0x0084
            L_0x006a:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r7 = "[handleBindDataRequest] bind data, slot="
                r3.<init>(r7)
                r3.append(r6)
                java.lang.String r3 = r3.toString()
                com.oplus.aiunit.vision.kg8.e(r5, r3, r4)
                com.oplus.aiunit.vision.qph.o(r2, r1, r0)
                goto L_0x0084
            L_0x007f:
                java.lang.String r0 = "[handleBindDataRequest] reply is invalid, slot="
                com.oplus.aiunit.vision.sum.a(r0, r6, r5, r4)
            L_0x0084:
                r0 = 1
            L_0x0085:
                if (r0 == 0) goto L_0x0008
                r9.remove()
                goto L_0x0008
            L_0x008c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qph.a.invoke(com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$d):void");
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9099a;
        public final t7l b;
        public final c c;

        public b(int i, t7l t7l, c cVar) {
            Intrinsics.checkNotNullParameter(t7l, "reply");
            Intrinsics.checkNotNullParameter(cVar, "confirmBlock");
            this.f9099a = i;
            this.b = t7l;
            this.c = cVar;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f9099a == (bVar = (b) obj).f9099a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f9099a) * 31)) * 31);
        }

        public final String toString() {
            return "BindDataRequest(slot=" + this.f9099a + ", reply=" + this.b + ", confirmBlock=" + this.c + ')';
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a();
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f9100a;
        public PresentationContentViewModel.h b;
        public Drawable c;
        public Drawable d;
        public zv5<View, Drawable> e;

        public d() {
            throw null;
        }

        public d(int i, PresentationContentViewModel.h hVar, int i2) {
            hVar = (i2 & 2) != 0 ? null : hVar;
            this.f9100a = i;
            this.b = hVar;
            this.c = null;
            this.d = null;
            this.e = null;
        }

        public final boolean equals(Object obj) {
            d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f9100a == (dVar = (d) obj).f9100a && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int hashCode = Integer.hashCode(this.f9100a) * 31;
            PresentationContentViewModel.h hVar = this.b;
            int i4 = 0;
            if (hVar == null) {
                i = 0;
            } else {
                i = hVar.hashCode();
            }
            int i5 = (hashCode + i) * 31;
            Drawable drawable = this.c;
            if (drawable == null) {
                i2 = 0;
            } else {
                i2 = drawable.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            Drawable drawable2 = this.d;
            if (drawable2 == null) {
                i3 = 0;
            } else {
                i3 = drawable2.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            zv5<View, Drawable> zv5 = this.e;
            if (zv5 != null) {
                i4 = zv5.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            return "SlotViewData(slot=" + this.f9100a + ", itemViewData=" + this.b + ", thumbnailDrawable=" + this.c + ", contentDrawable=" + this.d + ", contentRenderer=" + this.e + ')';
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f9101a;

        public e(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f9101a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f9101a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9101a;
        }

        public final int hashCode() {
            return this.f9101a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9101a.invoke(obj);
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<c, Unit> {
        final /* synthetic */ int $endSlot;
        final /* synthetic */ int $startSlot;
        final /* synthetic */ qph this$0;

        /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $endSlot;
            final /* synthetic */ int $startSlot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$startSlot = i;
                this.$endSlot = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[shouldCacheData] startSlot=" + this.$startSlot + ", endSlot=" + this.$endSlot;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(qph qph, int i, int i2) {
            super(1);
            this.this$0 = qph;
            this.$startSlot = i;
            this.$endSlot = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
            this.this$0.getClass();
            kg8.i("PresentationPhotoSlotLoadingProxy", new a(this.$startSlot, this.$endSlot), 2);
            this.this$0.f9098a.setVisibleRange(this.$startSlot, this.$endSlot);
            cVar.a();
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $msgTag;
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, t7l t7l) {
            super(0);
            this.$msgTag = str;
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            com.oplus.gallery.photopager.d dVar;
            com.oplus.gallery.photopager.d dVar2;
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$msgTag);
            sb.append("] ┏━━ start:  slot=");
            t7l t7l = this.$reply;
            Object obj = null;
            sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
            sb.append(", canceled=");
            t7l t7l2 = this.$reply;
            sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
            sb.append(", viewData=");
            t7l t7l3 = this.$reply;
            if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                obj = dVar.g;
            }
            return gx2.a(sb, obj, " ━━┓");
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $msgTag;
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, t7l t7l) {
            super(0);
            this.$msgTag = str;
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            com.oplus.gallery.photopager.d dVar;
            com.oplus.gallery.photopager.d dVar2;
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$msgTag);
            sb.append("] ┗━━ failed: slot=");
            t7l t7l = this.$reply;
            Object obj = null;
            sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
            sb.append(", canceled=");
            t7l t7l2 = this.$reply;
            sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
            sb.append(", viewData=");
            t7l t7l3 = this.$reply;
            if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                obj = dVar.g;
            }
            return gx2.a(sb, obj, " ━━┛");
        }
    }

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $msgTag;
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, t7l t7l) {
            super(0);
            this.$msgTag = str;
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            com.oplus.gallery.photopager.d dVar;
            com.oplus.gallery.photopager.d dVar2;
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$msgTag);
            sb.append("] ┗━━ finish: slot=");
            t7l t7l = this.$reply;
            Object obj = null;
            sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
            sb.append(", canceled=");
            t7l t7l2 = this.$reply;
            sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
            sb.append(", viewData=");
            t7l t7l3 = this.$reply;
            if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                obj = dVar.g;
            }
            return gx2.a(sb, obj, " ━━┛");
        }
    }

    public qph(LifecycleOwner lifecycleOwner, PresentationContentViewModel presentationContentViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(presentationContentViewModel, "mainViewModel");
        this.f9098a = presentationContentViewModel;
        presentationContentViewModel.u.observe(lifecycleOwner, new e(new a(this)));
    }

    public static final boolean b(qph qph, t7l t7l) {
        qph.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.I(new rph(booleanRef, zv5.k(), qph));
        }
        PresentationContentViewModel.h hVar = p(t7l).b;
        if (hVar != null) {
            qph.f9098a.V().f(hVar, new etk.a());
        }
        k3c.a(new StringBuilder("releaseContent isReleased = "), booleanRef.element, "PresentationPhotoSlotLoadingProxy", null);
        return booleanRef.element;
    }

    public static final boolean e(qph qph, t7l t7l, etk etk) {
        Unit unit;
        PresentationContentViewModel presentationContentViewModel = qph.f9098a;
        Lifecycle lifecycle = presentationContentViewModel.G;
        if (lifecycle == null || lifecycle.getCurrentState().compareTo(Lifecycle.State.CREATED) > 0) {
            Integer value = presentationContentViewModel.z.f13742a.getValue();
            if (value == null) {
                unit = null;
            } else if (presentationContentViewModel.D.i.b(t7l.f10242a.b) && (!(etk instanceof etk.a) || t7l.f10242a.b == value.intValue())) {
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return qph.q(t7l);
            }
        }
        return true;
    }

    public static final void j(qph qph, t7l t7l) {
        qph.getClass();
        int i2 = PresentationContentViewModel.X;
        PresentationContentViewModel.h b2 = PresentationContentViewModel.Companion.b(t7l.f10242a.b, qph.f9098a.u);
        if (b2 != null) {
            t7l.f10242a.e.j = b2.e.getBoolean("isRotatable", false);
            p(t7l).b = b2;
        }
    }

    public static void o(t7l t7l, PresentationContentViewModel.h hVar, c cVar) {
        t7l.f10242a.e.j = hVar.e.getBoolean("isRotatable", false);
        com.oplus.gallery.photopager.d dVar = t7l.f10242a;
        dVar.g = new d(dVar.b, hVar, 28);
        ky8 ky8 = dVar.e().m;
        ky8.U = false;
        ky8.T = false;
        ky8.P = false;
        ky8.R = false;
        ky8.Q = false;
        ky8.S = false;
        t7l.e();
        cVar.a();
    }

    public static d p(t7l t7l) {
        d dVar;
        com.oplus.gallery.photopager.d dVar2 = t7l.f10242a;
        Object obj = dVar2.g;
        if (obj instanceof d) {
            dVar = (d) obj;
        } else {
            dVar = null;
        }
        if (dVar == null) {
            return new d(dVar2.b, null, 30);
        }
        return dVar;
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        r("shouldBindData", u22, new sph(u22, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        r("shouldReleaseContent", bpi, new aqh(this, bpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        r("shouldPrepareContent", zmh, new uph(zmh, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        r("shouldStartPresentation", z6l, new cqh(z6l, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        r("shouldReleaseThumbnail", gpi, new bqh(this, gpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        r("shouldStopPresentation", jcl, new dqh(jcl, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        r("shouldRecycleContentRenderer", oki, new zph(this, oki));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i2, int i3) {
        r("shouldCacheData", null, new f(this, i2, i3));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        r("shouldPrepareThumbnail", fnh, new yph(this, fnh));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        r("shouldUnbindData", c4n, new fqh(this, c4n));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        r("shouldPrepareContentRenderer", bnh, new wph(this, bnh));
    }

    public final boolean q(t7l t7l) {
        d dVar;
        PresentationContentViewModel.h hVar;
        com.oplus.gallery.photopager.d dVar2 = t7l.f10242a;
        Object obj = dVar2.g;
        if (obj instanceof d) {
            dVar = (d) obj;
        } else {
            dVar = null;
        }
        if (dVar == null || (hVar = dVar.b) == null) {
            return true;
        }
        vbb vbb = this.f9098a.D.b[dVar2.b];
        if (vbb == null) {
            return false;
        }
        return !vbb.isContentEquals(hVar);
    }

    public final void r(String str, t7l t7l, Function1<? super c, Unit> function1) {
        Object obj;
        pph pph = new c(str, t7l) { // from class: com.oplus.aiunit.vision.pph
            public final /* synthetic */ String b;
            public final /* synthetic */ t7l c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.qph.c
            public final void a() {
                qph qph = qph.this;
                Intrinsics.checkNotNullParameter(qph, "this$0");
                String str2 = this.b;
                Intrinsics.checkNotNullParameter(str2, "$msgTag");
                qph.getClass();
                kg8.i("PresentationPhotoSlotLoadingProxy", new qph.i(str2, this.c), 2);
            }
        };
        kg8.i("PresentationPhotoSlotLoadingProxy", new g(str, t7l), 2);
        try {
            Result.Companion companion = Result.Companion;
            function1.invoke(pph);
            obj = Result.m99constructorimpl(pph);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            if (t7l != null) {
                t7l.b("reply.failure.fault");
            }
            kg8.q("PresentationPhotoSlotLoadingProxy", r3, new h(str, t7l));
        }
    }
}
