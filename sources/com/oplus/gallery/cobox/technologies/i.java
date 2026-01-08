package com.oplus.gallery.cobox.technologies;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.wtl;
import com.oplus.aiunit.vision.xj9;
import com.oplus.aiunit.vision.xtl;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import com.oplus.gallery.cobox.technologies.i;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: ImageTechnology.kt */
@SourceDebugExtension({"SMAP\nImageTechnology.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTechnology.kt\ncom/oplus/gallery/cobox/technologies/ImageTechnology\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1#2:382\n*E\n"})
/* loaded from: classes8.dex */
public final class i extends wtl<ImageRenderingScope> {
    public static final /* synthetic */ int h = 0;
    public ImageRenderingScope e;
    public final c f;
    public final f g;

    /* compiled from: ImageTechnology.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final yfb a(Object obj, Function1 function1) {
            int i = i.h;
            return zfb.c(obj, new h(function1), true, true);
        }
    }

    /* compiled from: ImageTechnology.kt */
    /* loaded from: classes8.dex */
    public final class b implements ImageRenderingScope, wtl.a {
        public static final /* synthetic */ KProperty<Object>[] i = {Reflection.property1(new PropertyReference1Impl(b.class, "viewport", "getViewport()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "camera", "getCamera()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$CameraPose;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "bound", "getBound()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0)), it1.a(b.class, "boundCornerRadius", "getBoundCornerRadius()F", 0), it1.a(b.class, "alpha", "getAlpha()F", 0), it1.a(b.class, "depth", "getDepth()I", 0), it1.a(b.class, "usage", "getUsage()Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$Usage;", 0), it1.a(b.class, "isDualBufferHdr", "isDualBufferHdr()Z", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wtl.a f13835a;
        public final yfb b;
        public final yfb c;
        public final yfb d;
        public final yfb e;
        public final yfb f;
        public final yfb g;
        public final /* synthetic */ i h;

        public b(i iVar, xtl.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "delegateScope");
            this.h = iVar;
            this.f13835a = cVar;
            int i2 = i.h;
            this.b = a.a(new tii(), new q(iVar));
            a.a(new ImageRenderingScope.a(0), new m(iVar));
            this.c = a.a(new tii(), new k(iVar));
            this.d = a.a(Float.valueOf(0.0f), new l(iVar));
            a.a(Float.valueOf(1.0f), new j(iVar));
            this.e = a.a(0, new n(iVar));
            this.f = a.a(ImageRenderingScope.Usage.Unspecified, new p(iVar));
            this.g = a.a(Boolean.FALSE, new o(iVar));
            c cVar2 = iVar.f;
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void a(int i2) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.I.setValue(cVar, c.W[6], Integer.valueOf(i2));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void b(int i2) {
            this.e.setValue(this, i[5], Integer.valueOf(i2));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final vyl c() {
            return this.h.g.t();
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void clear() {
            i iVar = this.h;
            c cVar = iVar.f;
            cVar.getClass();
            KProperty<?>[] kPropertyArr = c.W;
            KProperty<?> kProperty = kPropertyArr[0];
            LinkedList linkedList = tii.d;
            ((tii) cVar.C.getValue(cVar, kProperty)).e3(tii.b.a());
            cVar.u().e3(tii.b.a());
            cVar.G.setValue(cVar, kPropertyArr[4], Float.valueOf(1.0f));
            cVar.H.setValue(cVar, kPropertyArr[5], 0);
            cVar.I.setValue(cVar, kPropertyArr[6], 0);
            KProperty<?> kProperty2 = kPropertyArr[7];
            Boolean bool = Boolean.FALSE;
            cVar.J.setValue(cVar, kProperty2, bool);
            cVar.L.setValue(cVar, kPropertyArr[9], null);
            ((g38) cVar.K.getValue(cVar, kPropertyArr[8])).s();
            KProperty<?> kProperty3 = kPropertyArr[10];
            Lazy<wj4> lazy = wj4.d;
            ((wj4) cVar.M.getValue(cVar, kProperty3)).q1(wj4.g.a());
            ImageRenderingScope.Usage usage = ImageRenderingScope.Usage.Unspecified;
            Intrinsics.checkNotNullParameter(usage, "<set-?>");
            cVar.N.setValue(cVar, kPropertyArr[11], usage);
            cVar.O = false;
            q38 q38 = cVar.t().f13833a;
            q38.n0(0.0f);
            q38.t0(0.0f);
            q38.G0(-1.0f);
            q38.X(1.0f);
            q38 q382 = cVar.t().b;
            q382.n0(0.0f);
            q382.t0(0.0f);
            q382.G0(0.0f);
            q382.X(1.0f);
            q38 q383 = cVar.t().c;
            q383.n0(0.0f);
            q383.t0(1.0f);
            q383.G0(0.0f);
            q383.X(0.0f);
            cVar.P.setValue(cVar, kPropertyArr[12], null);
            cVar.Q = 0.0f;
            cVar.R.setValue(cVar, kPropertyArr[13], bool);
            cVar.S.setValue(cVar, kPropertyArr[14], bool);
            cVar.T.setValue(cVar, kPropertyArr[15], bool);
            cVar.U.setValue(cVar, kPropertyArr[16], bool);
            f fVar = iVar.g;
            fVar.getClass();
            KProperty<?>[] kPropertyArr2 = f.G;
            ((tii) fVar.v.getValue(fVar, kPropertyArr2[0])).e3(tii.b.a());
            fVar.s().e3(tii.b.a());
            fVar.y.setValue(fVar, kPropertyArr2[3], Float.valueOf(1.0f));
            fVar.z.setValue(fVar, kPropertyArr2[4], 0);
            ImageRenderingScope.OutlineMode outlineMode = ImageRenderingScope.OutlineMode.None;
            Intrinsics.checkNotNullParameter(outlineMode, "<set-?>");
            fVar.A.setValue(fVar, kPropertyArr2[5], outlineMode);
            fVar.B.setValue(fVar, kPropertyArr2[6], null);
            ((wj4) fVar.C.getValue(fVar, kPropertyArr2[7])).q1(wj4.g.a());
            fVar.D.setValue(fVar, kPropertyArr2[8], Float.valueOf(0.0f));
            Intrinsics.checkNotNullParameter(usage, "<set-?>");
            fVar.E.setValue(fVar, kPropertyArr2[9], usage);
            q38 q384 = fVar.r().f13833a;
            q384.n0(0.0f);
            q384.t0(0.0f);
            q384.G0(-1.0f);
            q384.X(1.0f);
            q38 q385 = fVar.r().b;
            q385.n0(0.0f);
            q385.t0(0.0f);
            q385.G0(0.0f);
            q385.X(1.0f);
            q38 q386 = fVar.r().c;
            q386.n0(0.0f);
            q386.t0(1.0f);
            q386.G0(0.0f);
            q386.X(0.0f);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void d(float f) {
            this.d.setValue(this, i[3], Float.valueOf(f));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void e(ImageRenderingScope.OutlineMode outlineMode) {
            Intrinsics.checkNotNullParameter(outlineMode, "<set-?>");
            f fVar = this.h.g;
            fVar.getClass();
            Intrinsics.checkNotNullParameter(outlineMode, "<set-?>");
            fVar.A.setValue(fVar, f.G[5], outlineMode);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void f(boolean z) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.R.setValue(cVar, c.W[13], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void g(ImageRenderingScope.Usage usage) {
            Intrinsics.checkNotNullParameter(usage, "<set-?>");
            this.f.setValue(this, i[6], usage);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final tii getBound() {
            return (tii) this.c.getValue(this, i[2]);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final vyl h() {
            return this.h.f.y();
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void i(vyl vyl) {
            f fVar = this.h.g;
            fVar.getClass();
            fVar.B.setValue(fVar, f.G[6], vyl);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void j(boolean z) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.S.setValue(cVar, c.W[14], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void k(boolean z) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.J.setValue(cVar, c.W[7], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void l(boolean z) {
            this.g.setValue(this, i[7], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void n(boolean z) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.U.setValue(cVar, c.W[16], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final wj4 o() {
            f fVar = this.h.g;
            fVar.getClass();
            return (wj4) fVar.C.getValue(fVar, f.G[7]);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void p(vyl vyl) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.P.setValue(cVar, c.W[12], vyl);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void q(vyl vyl) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.L.setValue(cVar, c.W[9], vyl);
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i r(Duration duration) {
            Intrinsics.checkNotNullParameter(duration, RequestParamConstant.PARAM_KEY_TIME_OUT);
            return this.f13835a.r(duration);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void s(float f) {
            this.h.f.Q = f;
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void t(boolean z) {
            c cVar = this.h.f;
            cVar.getClass();
            cVar.T.setValue(cVar, c.W[15], Boolean.valueOf(z));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final tii u() {
            return (tii) this.b.getValue(this, i[0]);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final g38 v() {
            c cVar = this.h.f;
            cVar.getClass();
            return (g38) cVar.K.getValue(cVar, c.W[8]);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final void w(float f) {
            f fVar = this.h.g;
            fVar.getClass();
            fVar.D.setValue(fVar, f.G[8], Float.valueOf(f));
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final vyl x() {
            return this.h.f.w();
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i y(asi asi) {
            Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
            return this.f13835a.y(asi);
        }

        @Override // com.oplus.gallery.cobox.technologies.ImageRenderingScope
        public final wj4 z() {
            c cVar = this.h.f;
            cVar.getClass();
            return (wj4) cVar.M.getValue(cVar, c.W[10]);
        }
    }

    static {
        new a();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(xj9 xj9) {
        super(xj9);
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        this.f = new c(xj9);
        this.g = new f(xj9);
    }

    @Override // com.oplus.aiunit.vision.wtl
    public final List<pri> a() {
        return CollectionsKt.listOf((Object[]) new pri[]{this.f, this.g});
    }

    @Override // com.oplus.aiunit.vision.wtl
    public final wtl.a c(xtl.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "delegateScope");
        b bVar = new b(this, cVar);
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.fya
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                ImageRenderingScope imageRenderingScope = ((i) this.receiver).e;
                if (imageRenderingScope != null) {
                    return imageRenderingScope;
                }
                Intrinsics.throwUninitializedPropertyAccessException("imageRenderingScope");
                return null;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((i) this.receiver).e = (ImageRenderingScope) obj;
            }
        }.set(bVar);
        return bVar;
    }
}
