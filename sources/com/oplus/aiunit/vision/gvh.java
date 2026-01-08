package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.editingvvm.preview.LayoutChaneAnimationType;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewContentClipMode;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewGesture;
import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionState;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewVM.kt */
@SourceDebugExtension({"SMAP\nPreviewVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1274:1\n1#2:1275\n1855#3,2:1276\n*S KotlinDebug\n*F\n+ 1 PreviewVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewVM\n*L\n1066#1:1276,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gvh extends s96 {
    public static final Lazy<Boolean> W0 = LazyKt.lazy(a.INSTANCE);
    public final k8i<Float> A;
    public final k A0;
    public final k8i<Boolean> B;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.b> C;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.h> D;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.a> E;
    public final k8i<PointF> F;
    public final k8i<PointF> G;
    public final k8i<PointF> H;
    public final c0 H0;
    public final j0 I0;
    public final z J0;
    public final f0 K0;
    public final e0 L0;
    public final g0 M0;
    public final i0 N0;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.f> O;
    public final w O0;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.d> P;
    public final u P0;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.c> Q;
    public final y Q0;
    public final k8i<RectF> R;
    public final x R0;
    public final k8i<zw0> S;
    public final c S0;
    public final k8i<PreviewContentClipMode> T;
    public final h0 T0;
    public final k8i<Size> U;
    public final h U0;
    public final k8i<Boolean> V;
    public final a0 V0;
    public final k8i<com.oplus.gallery.photoeditor.editingvvm.preview.e> W;
    public final k8i<pth> X;
    public final k8i<Float> Y;
    public final k8i<PreviewGesture> Z;
    public final k8i<Pair<Boolean, qpm>> a0;
    public final w0 b0;
    public hnn c0;
    public final k8i<Boolean> f;
    public final k8i<mth> g;
    public final q0 g0;
    public final k8i<Boolean> h;
    public final l0 h0;
    public final k8i<LayoutChaneAnimationType> i;
    public final l i0;
    public final k8i<Boolean> j;
    public final t j0;
    public final k8i<hm5> k;
    public final k0 k0;
    public final k8i<Size> l;
    public final p0 l0;
    public final k8i<PhotoEditorView.PreviewMode> m;
    public final b0 m0;
    public final k8i<Boolean> n;
    public final s n0;
    public final k8i<Boolean> o;
    public final o o0;
    public final k8i<Boolean> p;
    public final r p0;
    public final k8i<Boolean> q;
    public final m0 q0;
    public final k8i<ioa> r;
    public final d0 r0;
    public final k8i<czl> s;
    public final u0 s0;
    public final k8i<dni> t;
    public final e t0;
    public final k8i<Boolean> u;
    public final f u0;
    public final k8i<ioa> v;
    public final r0 v0;
    public final k8i<Integer> w;
    public final j w0;
    public final k8i<Boolean> x;
    public final t0 x0;
    public final k8i<ioa> y;
    public final n y0;
    public final k8i<ioa> z;
    public final m z0;
    public final LinkedHashMap d0 = new LinkedHashMap();
    public boolean e0 = true;
    public final nqi f0 = new nqi(this.c);
    public final s0 B0 = new s0(this);
    public final d C0 = new d(this);
    public final v0 D0 = new v0(this);
    public final g E0 = new g(this);
    public final p F0 = new p(this);
    public final x0 G0 = new x0(this);

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.photoedit.regionclip", false));
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends irk<PreviewGesture, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4768a;

        public a0(gvh gvh) {
            this.f4768a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PreviewGesture previewGesture) {
            PreviewGesture previewGesture2 = previewGesture;
            Intrinsics.checkNotNullParameter(previewGesture2, BusinessConstants.PARAM_ARG);
            gvh gvh = this.f4768a;
            gvh.getClass();
            Intrinsics.checkNotNullParameter(previewGesture2, "gesture");
            k8i<PreviewGesture> k8i = gvh.Z;
            if (k8i != null) {
                k8i.a(previewGesture2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4769a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CompareTarget.values().length];
            try {
                iArr[CompareTarget.PreEffect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompareTarget.RecoverEffect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4769a = iArr;
            int[] iArr2 = new int[TransitionState.values().length];
            try {
                iArr2[TransitionState.ENTER_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TransitionState.ENTER_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TransitionState.EXIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends irk<LayoutChaneAnimationType, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4770a;

        public b0(gvh gvh) {
            this.f4770a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(LayoutChaneAnimationType layoutChaneAnimationType) {
            LayoutChaneAnimationType layoutChaneAnimationType2 = layoutChaneAnimationType;
            Intrinsics.checkNotNullParameter(layoutChaneAnimationType2, BusinessConstants.PARAM_ARG);
            k8i<LayoutChaneAnimationType> k8i = this.f4770a.i;
            if (k8i != null) {
                k8i.a(layoutChaneAnimationType2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<zw0, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4771a;

        public c(gvh gvh) {
            this.f4771a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(zw0 zw0) {
            zw0 zw02 = zw0;
            Intrinsics.checkNotNullParameter(zw02, BusinessConstants.PARAM_ARG);
            k8i<zw0> k8i = this.f4771a.S;
            if (k8i != null) {
                k8i.a(zw02);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.b, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4772a;

        public c0(gvh gvh) {
            this.f4772a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.b bVar2;
            boolean z;
            Boolean bool;
            com.oplus.gallery.photoeditor.editingvvm.preview.b bVar3 = bVar;
            Intrinsics.checkNotNullParameter(bVar3, BusinessConstants.PARAM_ARG);
            gvh gvh = this.f4772a;
            xpa xpa = gvh.c;
            if (xpa != null) {
                bVar2 = (com.oplus.gallery.photoeditor.editingvvm.preview.b) han.b(xpa, "PreviewVM/LongPressState");
            } else {
                bVar2 = null;
            }
            boolean z2 = bVar2 instanceof b.a;
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.b> k8i = gvh.C;
            if (!z2) {
                xpa xpa2 = gvh.c;
                if (xpa2 == null || (bool = (Boolean) han.d(xpa2, "VideoEditVM/ShouldToggleOliveVideoWhenLongPressed", bVar3)) == null) {
                    z = false;
                } else {
                    z = bool.booleanValue();
                }
                if (!z && k8i != null) {
                    k8i.a(bVar3);
                }
            } else if (k8i != null) {
                k8i.a(bVar3);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<CompareTarget, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompareTarget compareTarget) {
            invoke(compareTarget);
            return Unit.INSTANCE;
        }

        public final void invoke(CompareTarget compareTarget) {
            ioa O;
            hnn hnn;
            ioa ioa;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(compareTarget, "it");
            gvh gvh = this.this$0;
            Lazy<Boolean> lazy = gvh.W0;
            gvh.getClass();
            int i = b.f4769a[compareTarget.ordinal()];
            EditingVM editingVM = gvh.f9810a;
            boolean z = true;
            ioa ioa2 = null;
            k8i<ioa> k8i = gvh.v;
            if (i == 1) {
                a5c a5c = editingVM.l;
                if (a5c != null) {
                    kg8.e("PublisherDataProcess", Action.LIFE_CIRCLE_VALUE_PAUSE, null);
                    a5c.b = false;
                }
                e9a h = gvh.h();
                if (h == null || h.u() != 0) {
                    z = false;
                }
                LinkedHashMap linkedHashMap = gvh.d0;
                if (z) {
                    hnn hnn2 = gvh.c0;
                    if (hnn2 == null) {
                        xpa xpa = gvh.c;
                        if (xpa == null || (bitmap = (Bitmap) han.b(xpa, "InputArgumentsVM/OriginThumbnail")) == null) {
                            hnn = null;
                        } else {
                            hnn = new hnn(new r52(bitmap, false));
                            gvh.c0 = hnn;
                        }
                        if (hnn == null) {
                            ioa ioa3 = (ioa) linkedHashMap.get(0);
                            if (ioa3 != null) {
                                ioa2 = ioa3;
                            } else if (!(xpa == null || (ioa = (ioa) han.b(xpa, "PreviewVM/PreviewScreenNail")) == null)) {
                                ioa2 = ioa.O();
                            }
                        } else {
                            ioa2 = hnn;
                        }
                    } else {
                        ioa2 = hnn2;
                    }
                    if (k8i != null) {
                        k8i.a(ioa2);
                        return;
                    }
                    return;
                }
                e9a h2 = gvh.h();
                if (h2 != null) {
                    int u = h2.u();
                    ioa ioa4 = (ioa) linkedHashMap.get(Integer.valueOf(u));
                    if (ioa4 != null && (O = ioa4.O()) != null) {
                        kg8.c("PreviewVM", 3, new mvh(u, O));
                        if (k8i != null) {
                            k8i.a(O);
                        }
                    }
                }
            } else if (i == 2) {
                editingVM.A();
                if (k8i != null) {
                    k8i.a(null);
                }
            }
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends irk<PhotoEditorView.PreviewMode, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4773a;

        public d0(gvh gvh) {
            this.f4773a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PhotoEditorView.PreviewMode previewMode) {
            PhotoEditorView.PreviewMode previewMode2 = previewMode;
            Intrinsics.checkNotNullParameter(previewMode2, BusinessConstants.PARAM_ARG);
            k8i<PhotoEditorView.PreviewMode> k8i = this.f4773a.m;
            if (k8i != null) {
                k8i.a(previewMode2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<RectF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4774a;

        public e(gvh gvh) {
            this.f4774a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(RectF rectF) {
            boolean z;
            Boolean bool;
            RectF rectF2 = rectF;
            Intrinsics.checkNotNullParameter(rectF2, BusinessConstants.PARAM_ARG);
            gvh gvh = this.f4774a;
            xpa xpa = gvh.c;
            if (xpa == null || (bool = (Boolean) han.b(xpa, "PreviewVM/IsAnimateWhenLayout")) == null) {
                z = false;
            } else {
                z = bool.booleanValue();
            }
            hm5 hm5 = new hm5(rectF2, z);
            k8i<hm5> k8i = gvh.k;
            if (k8i != null) {
                k8i.a(hm5);
            }
            k8i<Boolean> k8i2 = gvh.h;
            if (k8i2 != null) {
                k8i2.a(Boolean.FALSE);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends irk<PointF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4775a;

        public e0(gvh gvh) {
            this.f4775a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PointF pointF) {
            PointF pointF2 = pointF;
            Intrinsics.checkNotNullParameter(pointF2, BusinessConstants.PARAM_ARG);
            k8i<PointF> k8i = this.f4775a.G;
            if (k8i != null) {
                k8i.a(pointF2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<RectF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4776a;

        public f(gvh gvh) {
            this.f4776a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(RectF rectF) {
            boolean z;
            Boolean bool;
            RectF rectF2 = rectF;
            Intrinsics.checkNotNullParameter(rectF2, BusinessConstants.PARAM_ARG);
            gvh gvh = this.f4776a;
            xpa xpa = gvh.c;
            if (xpa == null || (bool = (Boolean) han.b(xpa, "PreviewVM/IsAnimateWhenLayout")) == null) {
                z = false;
            } else {
                z = bool.booleanValue();
            }
            hm5 hm5 = new hm5(rectF2, z);
            k8i<hm5> k8i = gvh.k;
            if (k8i != null) {
                k8i.a(hm5);
            }
            k8i<Boolean> k8i2 = gvh.h;
            if (k8i2 != null) {
                k8i2.a(Boolean.FALSE);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends irk<PointF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4777a;

        public f0(gvh gvh) {
            this.f4777a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PointF pointF) {
            PointF pointF2 = pointF;
            Intrinsics.checkNotNullParameter(pointF2, BusinessConstants.PARAM_ARG);
            k8i<PointF> k8i = this.f4777a.F;
            if (k8i != null) {
                k8i.a(pointF2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<dy6, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dy6 dy6) {
            invoke(dy6);
            return Unit.INSTANCE;
        }

        public final void invoke(dy6 dy6) {
            Intrinsics.checkNotNullParameter(dy6, "it");
            kg8.e("PreviewVM", "effectRequestObserver " + dy6, null);
            this.this$0.f0.a(dy6);
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends irk<PointF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4778a;

        public g0(gvh gvh) {
            this.f4778a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PointF pointF) {
            PointF pointF2 = pointF;
            Intrinsics.checkNotNullParameter(pointF2, BusinessConstants.PARAM_ARG);
            k8i<PointF> k8i = this.f4778a.H;
            if (k8i != null) {
                k8i.a(pointF2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<pth, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4779a;

        public h(gvh gvh) {
            this.f4779a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(pth pth) {
            pth pth2 = pth;
            Intrinsics.checkNotNullParameter(pth2, BusinessConstants.PARAM_ARG);
            k8i<pth> k8i = this.f4779a.X;
            if (k8i != null) {
                k8i.a(pth2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.e, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4780a;

        public h0(gvh gvh) {
            this.f4780a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.e eVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.e eVar2 = eVar;
            Intrinsics.checkNotNullParameter(eVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.e> k8i = this.f4780a.W;
            if (k8i != null) {
                k8i.a(eVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends irk<Float, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4781a;

        public i(gvh gvh) {
            this.f4781a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Float f) {
            float floatValue = f.floatValue();
            k8i<Float> k8i = this.f4781a.Y;
            if (k8i != null) {
                k8i.a(Float.valueOf(floatValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.f, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4782a;

        public i0(gvh gvh) {
            this.f4782a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.f fVar2 = fVar;
            Intrinsics.checkNotNullParameter(fVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.f> k8i = this.f4782a.O;
            if (k8i != null) {
                k8i.a(fVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4783a;

        public j(gvh gvh) {
            this.f4783a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            k8i<Boolean> k8i = this.f4783a.B;
            if (k8i != null) {
                k8i.a(Boolean.TRUE);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.h, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4784a;

        public j0(gvh gvh) {
            this.f4784a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.h hVar2 = hVar;
            Intrinsics.checkNotNullParameter(hVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.h> k8i = this.f4784a.D;
            if (k8i != null) {
                k8i.a(hVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4785a;

        public k(gvh gvh) {
            this.f4785a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4785a.p;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4786a;

        public k0(gvh gvh) {
            this.f4786a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            k8i<dni> k8i = this.f4786a.t;
            if (k8i != null) {
                k8i.a(null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4787a;

        public l(gvh gvh) {
            this.f4787a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            gvh gvh = this.f4787a;
            k8i<Boolean> k8i = gvh.u;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            k3c.a(new StringBuilder("isRenderSinkFrame="), gvh.e0, "PreviewVM", null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class l0 extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4788a;

        public l0(gvh gvh) {
            this.f4788a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            gvh gvh = this.f4788a;
            gvh.e0 = booleanValue;
            k3c.a(new StringBuilder("isRenderSinkFrame="), gvh.e0, "PreviewVM", null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4789a;

        public m(gvh gvh) {
            this.f4789a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4789a.o;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class m0 extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4790a;

        public m0(gvh gvh) {
            this.f4790a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4790a.q;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4791a;

        public n(gvh gvh) {
            this.f4791a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4791a.n;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $pageLevel;
        final /* synthetic */ ioa $preTexture;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(int i, ioa ioa) {
            super(0);
            this.$pageLevel = i;
            this.$preTexture = ioa;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPreTexture: pageLevel = " + this.$pageLevel + " , preTexture = " + this.$preTexture;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4792a;

        public o(gvh gvh) {
            this.f4792a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4792a.x;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        final /* synthetic */ wyl $texture;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(wyl wyl) {
            super(0);
            this.$texture = wyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPreTexture: this texture cannot used. " + this.$texture;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            boolean z;
            Intrinsics.checkNotNullParameter(ioa, "it");
            gvh gvh = this.this$0;
            if (!gvh.e0) {
                kg8.K("PreviewVM", "[onMainTextChanged] ignore this texture", null);
                return;
            }
            kg8.K("PreviewVM", "[onMainTextChanged] " + ioa, null);
            boolean z2 = false;
            if (gvh.f0.b(ioa)) {
                e9a h = gvh.h();
                if (h != null) {
                    z = h.s();
                } else {
                    kg8.o("PreviewVM", "[shouldRemoveWatermark] can't not find strategy", null);
                    z = false;
                }
                if (z) {
                    kg8.c("PreviewVM", 3, new nvh(ioa));
                    gvh.o(ioa);
                }
            }
            xpa xpa = gvh.c;
            czl czl = xpa != null ? (czl) han.b(xpa, "PreviewVM/TextureDiff") : null;
            k8i<ioa> k8i = gvh.r;
            if (k8i != null) {
                k8i.a(ioa);
            }
            czl czl2 = new czl(czl != null ? czl.b : null, ioa);
            if ((xpa != null ? Intrinsics.areEqual(han.b(xpa, "PreviewVM/regionClipEnable"), Boolean.TRUE) : false) || gvh.W0.getValue().booleanValue()) {
                RectF rectF = xpa != null ? (RectF) han.b(xpa, "WatermarkEditingVM/PrimaryContentRect") : null;
                ioa ioa2 = czl2.f3063a;
                k8i<dni> k8i2 = gvh.t;
                if (ioa2 != null && rectF != null) {
                    int width = ioa2.getWidth() - ioa2.getHeight();
                    ioa ioa3 = czl2.b;
                    if (Math.abs(width - (ioa3.getWidth() - ioa3.getHeight())) > 4) {
                        z2 = true;
                    }
                    if (z2) {
                        if (ioa2.getWidth() <= ioa3.getWidth() && ioa2.getHeight() <= ioa3.getHeight()) {
                            ioa2 = ioa3;
                        }
                        if (Intrinsics.areEqual(new RectF(0.0f, 0.0f, (float) ioa2.getWidth(), (float) ioa2.getHeight()), rectF)) {
                            kg8.b("PreviewVM", 5, "[updateRegionClipAnimationType] unnecessary update because region is full image");
                            if (k8i2 != null) {
                                k8i2.a(null);
                            }
                        } else if (k8i2 != null) {
                            k8i2.a(new dni(rectF, Intrinsics.areEqual(ioa2, ioa3)));
                        }
                    } else if (k8i2 != null) {
                        k8i2.a(null);
                    }
                } else if (k8i2 != null) {
                    k8i2.a(null);
                }
            } else {
                kg8.b("PreviewVM", 5, "[updateRegionClipAnimationState] regionClip animation switcher is closed");
            }
            k8i<czl> k8i3 = gvh.s;
            if (k8i3 != null) {
                k8i3.a(czl2);
            }
            k8i<Boolean> k8i4 = gvh.V;
            if (k8i4 != null) {
                k8i4.a(Boolean.TRUE);
            }
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class p0 extends irk<ioa, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4793a;

        public p0(gvh gvh) {
            this.f4793a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ioa ioa) {
            ioa ioa2 = ioa;
            Intrinsics.checkNotNullParameter(ioa2, BusinessConstants.PARAM_ARG);
            this.f4793a.o(ioa2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Boolean invoke(int i) {
            boolean z;
            z86 z86;
            gvh gvh = this.this$0;
            Lazy<Boolean> lazy = gvh.W0;
            e9a h = gvh.h();
            Unit unit = null;
            if (h != null) {
                z = h.s();
            } else {
                kg8.o("PreviewVM", "[shouldRemoveWatermark] can't not find strategy", null);
                z = false;
            }
            if (z) {
                xpa xpa = gvh.c;
                if (xpa != null) {
                    han.e(xpa, "PreviewVM/RenderPipelineFrame", Boolean.FALSE);
                }
                jvh jvh = new jvh(gvh);
                if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                    jvh.invoke((jvh) z86);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    fw4.b(y41.f12395a, new ivh(gvh, jvh));
                }
            } else {
                gvh.j(new kvh(gvh));
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class q0 extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4794a;

        public q0(gvh gvh) {
            this.f4794a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean z;
            Boolean bool2;
            boolean booleanValue = bool.booleanValue();
            gvh gvh = this.f4794a;
            k8i<Boolean> k8i = gvh.f;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            StringBuilder sb = new StringBuilder("showOliveVideoPreview=");
            xpa xpa = gvh.c;
            if (xpa == null || (bool2 = (Boolean) han.b(xpa, "PreviewVM/ShowOliveVideoPreview")) == null) {
                z = false;
            } else {
                z = bool2.booleanValue();
            }
            k3c.a(sb, z, "PreviewVM", null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends esk<ioa, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4795a;

        public r(gvh gvh) {
            this.f4795a = gvh;
        }

        @Override // com.oplus.aiunit.vision.irk
        public final Object b(Object obj) {
            ioa ioa = (ioa) obj;
            k8i<ioa> k8i = this.f4795a.y;
            if (k8i != null) {
                k8i.a(ioa);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class r0 extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4796a;

        public r0(gvh gvh) {
            this.f4796a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4796a.j;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends irk<Float, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4797a;

        public s(gvh gvh) {
            this.f4797a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Float f) {
            float floatValue = f.floatValue();
            k8i<Float> k8i = this.f4797a.A;
            if (k8i != null) {
                k8i.a(Float.valueOf(floatValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class s0 extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s0(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ioa ioa;
            gvh gvh = this.this$0;
            Lazy<Boolean> lazy = gvh.W0;
            xpa xpa = gvh.c;
            if (xpa != null) {
                han.e(xpa, "PreviewVM/PreviewAnimate", Boolean.TRUE);
            }
            if (!(xpa == null || (ioa = (ioa) han.b(xpa, "PreviewVM/CurrentTexture")) == null)) {
                kg8.c("PreviewVM", 3, new ovh(ioa));
                gvh.o(ioa);
            }
            k8i<LayoutChaneAnimationType> k8i = gvh.i;
            if (k8i != null) {
                k8i.a(LayoutChaneAnimationType.REVERT);
            }
            e9a e9a = (e9a) gvh.f9810a.p.get(Integer.valueOf(i));
            if (e9a != null) {
                k8i<Boolean> k8i2 = gvh.n;
                if (k8i2 != null) {
                    k8i2.a(Boolean.valueOf(e9a.g()));
                }
                k8i<Boolean> k8i3 = gvh.o;
                if (k8i3 != null) {
                    k8i3.a(Boolean.valueOf(e9a.m()));
                }
            }
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4798a;

        public t(gvh gvh) {
            this.f4798a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4798a.h;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class t0 extends irk<Size, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4799a;

        public t0(gvh gvh) {
            this.f4799a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Size size) {
            Size size2 = size;
            Intrinsics.checkNotNullParameter(size2, BusinessConstants.PARAM_ARG);
            gvh gvh = this.f4799a;
            gvh.getClass();
            kg8.e("PreviewVM", "[notifySurfaceSizeChanged] surfaceSize: " + size2, null);
            k8i<Size> k8i = gvh.U;
            if (k8i != null) {
                k8i.a(size2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.c, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4800a;

        public u(gvh gvh) {
            this.f4800a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.c cVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.c cVar2 = cVar;
            Intrinsics.checkNotNullParameter(cVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.c> k8i = this.f4800a.Q;
            if (k8i != null) {
                k8i.a(cVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class u0 extends irk<Size, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4801a;

        public u0(gvh gvh) {
            this.f4801a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Size size) {
            Size size2 = size;
            Intrinsics.checkNotNullParameter(size2, BusinessConstants.PARAM_ARG);
            k8i<Size> k8i = this.f4801a.l;
            if (k8i != null) {
                k8i.a(size2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends irk<mth, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4802a;

        public v(gvh gvh) {
            this.f4802a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(mth mth) {
            mth mth2 = mth;
            Intrinsics.checkNotNullParameter(mth2, BusinessConstants.PARAM_ARG);
            k8i<mth> k8i = this.f4802a.g;
            if (k8i != null) {
                k8i.a(mth2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class v0 extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v0(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            k8i<ioa> k8i = this.this$0.z;
            if (k8i != null) {
                k8i.a(new r52(bitmap, false));
            }
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4803a;

        public w(gvh gvh) {
            this.f4803a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.d dVar2 = dVar;
            Intrinsics.checkNotNullParameter(dVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.d> k8i = this.f4803a.P;
            if (k8i != null) {
                k8i.a(dVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class w0 extends irk<Pair<? extends Boolean, ? extends qpm>, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4804a;

        public w0(gvh gvh) {
            this.f4804a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.aiunit.vision.k8i<kotlin.Pair<java.lang.Boolean, com.oplus.aiunit.vision.qpm>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Pair<? extends Boolean, ? extends qpm> pair) {
            Pair<? extends Boolean, ? extends qpm> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, BusinessConstants.PARAM_ARG);
            k8i<Pair<Boolean, qpm>> k8i = this.f4804a.a0;
            if (k8i != 0) {
                k8i.a(pair2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class x extends irk<RectF, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4805a;

        public x(gvh gvh) {
            this.f4805a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(RectF rectF) {
            RectF rectF2 = rectF;
            Intrinsics.checkNotNullParameter(rectF2, BusinessConstants.PARAM_ARG);
            k8i<RectF> k8i = this.f4805a.R;
            if (k8i != null) {
                k8i.a(rectF2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class x0 extends Lambda implements Function1<TransitionState, Unit> {
        final /* synthetic */ gvh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x0(gvh gvh) {
            super(1);
            this.this$0 = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TransitionState transitionState) {
            invoke(transitionState);
            return Unit.INSTANCE;
        }

        public final void invoke(TransitionState transitionState) {
            Intrinsics.checkNotNullParameter(transitionState, "it");
            gvh gvh = this.this$0;
            Lazy<Boolean> lazy = gvh.W0;
            gvh.getClass();
            int i = b.b[transitionState.ordinal()];
            k8i<Float> k8i = gvh.A;
            Float valueOf = Float.valueOf(0.0f);
            if (i == 1) {
                k8i<Boolean> k8i2 = gvh.j;
                if (k8i2 != null) {
                    k8i2.a(Boolean.TRUE);
                }
                if (k8i != null) {
                    k8i.a(valueOf);
                }
            } else if (i != 2) {
                if (i != 3) {
                    kg8.K("PreviewVM", "[onTransitionStateChanged] TransitionState=" + transitionState, null);
                } else if (k8i != null) {
                    k8i.a(valueOf);
                }
            } else if (k8i != null) {
                k8i.a(Float.valueOf(1.0f));
            }
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class y extends irk<PreviewContentClipMode, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4806a;

        public y(gvh gvh) {
            this.f4806a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(PreviewContentClipMode previewContentClipMode) {
            PreviewContentClipMode previewContentClipMode2 = previewContentClipMode;
            Intrinsics.checkNotNullParameter(previewContentClipMode2, BusinessConstants.PARAM_ARG);
            k8i<PreviewContentClipMode> k8i = this.f4806a.T;
            if (k8i != null) {
                k8i.a(previewContentClipMode2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.a, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gvh f4807a;

        public z(gvh gvh) {
            this.f4807a = gvh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(com.oplus.gallery.photoeditor.editingvvm.preview.a aVar) {
            com.oplus.gallery.photoeditor.editingvvm.preview.a aVar2 = aVar;
            Intrinsics.checkNotNullParameter(aVar2, BusinessConstants.PARAM_ARG);
            k8i<com.oplus.gallery.photoeditor.editingvvm.preview.a> k8i = this.f4807a.E;
            if (k8i != null) {
                k8i.a(aVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gvh(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        w0 w0Var = new w0(this);
        this.b0 = w0Var;
        q0 q0Var = new q0(this);
        this.g0 = q0Var;
        l0 l0Var = new l0(this);
        this.h0 = l0Var;
        l lVar = new l(this);
        this.i0 = lVar;
        t tVar = new t(this);
        this.j0 = tVar;
        k0 k0Var = new k0(this);
        this.k0 = k0Var;
        p0 p0Var = new p0(this);
        this.l0 = p0Var;
        b0 b0Var = new b0(this);
        this.m0 = b0Var;
        s sVar = new s(this);
        this.n0 = sVar;
        o oVar = new o(this);
        this.o0 = oVar;
        r rVar = new r(this);
        this.p0 = rVar;
        m0 m0Var = new m0(this);
        this.q0 = m0Var;
        d0 d0Var = new d0(this);
        this.r0 = d0Var;
        u0 u0Var = new u0(this);
        this.s0 = u0Var;
        e eVar = new e(this);
        this.t0 = eVar;
        f fVar = new f(this);
        this.u0 = fVar;
        r0 r0Var = new r0(this);
        this.v0 = r0Var;
        j jVar = new j(this);
        this.w0 = jVar;
        t0 t0Var = new t0(this);
        this.x0 = t0Var;
        n nVar = new n(this);
        this.y0 = nVar;
        m mVar = new m(this);
        this.z0 = mVar;
        k kVar = new k(this);
        this.A0 = kVar;
        c0 c0Var = new c0(this);
        this.H0 = c0Var;
        v vVar = new v(this);
        j0 j0Var = new j0(this);
        this.I0 = j0Var;
        z zVar = new z(this);
        this.J0 = zVar;
        f0 f0Var = new f0(this);
        this.K0 = f0Var;
        e0 e0Var = new e0(this);
        this.L0 = e0Var;
        g0 g0Var = new g0(this);
        this.M0 = g0Var;
        i0 i0Var = new i0(this);
        this.N0 = i0Var;
        w wVar = new w(this);
        this.O0 = wVar;
        u uVar = new u(this);
        this.P0 = uVar;
        y yVar = new y(this);
        this.Q0 = yVar;
        x xVar = new x(this);
        this.R0 = xVar;
        c cVar = new c(this);
        this.S0 = cVar;
        h0 h0Var = new h0(this);
        this.T0 = h0Var;
        h hVar = new h(this);
        this.U0 = hVar;
        i iVar = new i(this);
        a0 a0Var = new a0(this);
        this.V0 = a0Var;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("PreviewVM/PreviewAnimate", tVar);
            xpa.o("PreviewVM/PreviewExeType", b0Var);
            xpa.o("PreviewVM/PreviewAlphaChanged", sVar);
            xpa.o("PreviewVM/RenderTexture", m0Var);
            xpa.o("PreviewVM/PreviewModeChanged", d0Var);
            xpa.o("PreviewVM/TextureSizeChanged", u0Var);
            xpa.o("PreviewVM/DisplayRectChanged", eVar);
            xpa.o("PreviewVM/DisplayRectChangedWithAnimator", fVar);
            xpa.o("PreviewVM/NotifyShowScreennail", r0Var);
            xpa.o("PreviewVM/ReplyRender", jVar);
            xpa.o("PreviewVM/ReplySurfaceSize", t0Var);
            xpa.o("PreviewVM/RenderPipelineFrame", l0Var);
            xpa.o("PreviewVM/ShowOliveVideo", q0Var);
            xpa.o("PreviewVM/regionClipEnd", k0Var);
            xpa.o("PreviewVM/SetPreTexture", p0Var);
            this.f = xpa.j(null, "PreviewVM/ShowOliveVideoPreview");
            this.A = xpa.j(Float.valueOf(1.0f), "PreviewVM/PreviewAlpha");
            this.z = xpa.j(null, "PreviewVM/PreviewScreenNail");
            this.x = xpa.k("PreviewVM/UpdateTextureWithAlpha", oVar);
            this.u = xpa.k("PreviewVM/regionClipEnable", lVar);
            this.r = xpa.j(null, "PreviewVM/CurrentTexture");
            this.s = xpa.j(null, "PreviewVM/TextureDiff");
            this.t = xpa.j(null, "PreviewVM/regionClipAnimationType");
            this.v = xpa.j(null, "PreviewVM/CompareTexture");
            this.w = xpa.j(null, "PreviewVM/CompareHdrDrawable");
            Boolean bool = Boolean.TRUE;
            this.q = xpa.j(bool, "PreviewVM/EnableRenderTexture");
            this.m = xpa.j(PhotoEditorView.PreviewMode.PREVIEW, "PreviewVM/PreviewMode");
            this.l = xpa.j(null, "PreviewVM/TextureSize");
            this.k = xpa.j(null, "PreviewVM/DisplayRectWrapper");
            this.j = xpa.j(null, "PreviewVM/ShowScreenNail");
            this.h = xpa.j(bool, "PreviewVM/IsAnimateWhenLayout");
            this.i = xpa.j(null, "PreviewVM/LayoutExecuteType");
            this.B = xpa.j(null, "PreviewVM/Invalidate");
            this.U = xpa.j(null, "PreviewVM/SurfaceSize");
            this.V = xpa.j(null, "PreviewVM/PreviewLoaded");
            this.y = xpa.k("PreviewVM/HighlightTexture", rVar);
            this.g = xpa.k("PreviewVM/PreviewAnimationProperties", vVar);
            this.C = xpa.k("PreviewVM/LongPressState", c0Var);
            this.D = xpa.k("PreviewVM/SingleTapState", j0Var);
            this.E = xpa.k("PreviewVM/onDoubleTap", zVar);
            this.F = xpa.k("PreviewVM/OnMoveState", f0Var);
            this.G = xpa.k("PreviewVM/OnDownState", e0Var);
            this.H = xpa.k("PreviewVM/OnUpState", g0Var);
            this.Z = xpa.k("PreviewVM/PreviewGesture", a0Var);
            this.P = xpa.k("PreviewVM/PreviewAnimationState", wVar);
            this.Q = xpa.k("Preview/AnimationCommand", uVar);
            this.T = xpa.k("PreviewVM/ContentClipMode", yVar);
            this.R = xpa.k("PreviewVM/PreviewClipRect", xVar);
            this.S = xpa.k("PreviewVM/CurrentOperation", cVar);
            this.O = xpa.k("PreviewVM/PreviewRenderState", i0Var);
            this.n = xpa.k("PreviewVM/IsTouchable", nVar);
            this.o = xpa.k("PreviewVM/IsScrollable", mVar);
            this.p = xpa.k("PreviewVM/isDoubleTapEnable", kVar);
            this.W = xpa.k("PreviewVM/RenderListenerRegister", h0Var);
            this.X = xpa.k("PreviewVMFinalContentTransformRegister", hVar);
            this.Y = xpa.k("PreviewVM/HdrSdrRatio", iVar);
            this.a0 = xpa.k("PreviewVM/PreviewAddOrRemoveTransformChangeListener", w0Var);
        }
    }

    public final void o(ioa ioa) {
        e9a h2 = h();
        if (h2 != null) {
            int u2 = h2.u();
            ioa.L();
            this.f9810a.B(new fvh(this, u2, ioa));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            han.l(xpa, "InputArgumentsVM/Thumbnail", this.D0);
            han.l(xpa, "Pipeline/EffectRequest", this.E0);
            han.l(xpa, "OperatingVM/CompareTarget", this.C0);
            han.l(xpa, "PageManagementVM/StrategyID", this.B0);
            han.l(xpa, "TransitionVM/TransitionState", this.G0);
            han.l(xpa, "Pipeline/MainTexture", this.F0);
        }
        if (xpa != null) {
            han.m(xpa, "PageManagementVM/StrategyID", true, new q(this));
        }
        if (xpa != null) {
            han.m(xpa, "Pipeline/MainTexture", true, new pvh(this));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("PreviewVM/PreviewAnimate", this.j0);
            xpa.b("PreviewVM/PreviewExeType", this.m0);
            xpa.b("PreviewVM/PreviewAlphaChanged", this.n0);
            xpa.b("PreviewVM/RenderTexture", this.q0);
            xpa.b("PreviewVM/PreviewModeChanged", this.r0);
            xpa.b("PreviewVM/TextureSizeChanged", this.s0);
            xpa.b("PreviewVM/DisplayRectChanged", this.t0);
            xpa.b("PreviewVM/DisplayRectChangedWithAnimator", this.u0);
            xpa.b("PreviewVM/NotifyShowScreennail", this.v0);
            xpa.b("PreviewVM/ReplyRender", this.w0);
            xpa.b("PreviewVM/ReplySurfaceSize", this.x0);
            xpa.b("PreviewVM/RenderPipelineFrame", this.h0);
            xpa.b("PreviewVM/ShowOliveVideo", this.g0);
            xpa.b("PreviewVM/regionClipEnd", this.k0);
            xpa.b("PreviewVM/SetPreTexture", this.l0);
            han.p(xpa, "PreviewVM/ShowOliveVideoPreview", this.f);
            han.p(xpa, "PreviewVM/PreviewAlpha", this.A);
            han.p(xpa, "PreviewVM/PreviewScreenNail", this.z);
            han.p(xpa, "PreviewVM/CurrentTexture", this.r);
            han.p(xpa, "PreviewVM/TextureDiff", this.s);
            han.p(xpa, "PreviewVM/regionClipAnimationType", this.t);
            han.p(xpa, "PreviewVM/CompareTexture", this.v);
            han.p(xpa, "PreviewVM/CompareHdrDrawable", this.w);
            han.p(xpa, "PreviewVM/EnableRenderTexture", this.q);
            han.n(xpa, "PreviewVM/HighlightTexture", this.p0, this.y);
            han.n(xpa, "PreviewVM/UpdateTextureWithAlpha", this.o0, this.x);
            han.n(xpa, "PreviewVM/regionClipEnable", this.i0, this.u);
            han.n(xpa, "PreviewVM/IsScrollable", this.z0, this.o);
            han.n(xpa, "PreviewVM/IsTouchable", this.y0, this.n);
            han.n(xpa, "PreviewVM/isDoubleTapEnable", this.A0, this.p);
            han.p(xpa, "PreviewVM/PreviewMode", this.m);
            han.p(xpa, "PreviewVM/TextureSize", this.l);
            han.p(xpa, "PreviewVM/DisplayRectWrapper", this.k);
            han.p(xpa, "PreviewVM/ShowScreenNail", this.j);
            han.p(xpa, "PreviewVM/IsAnimateWhenLayout", this.h);
            han.p(xpa, "PreviewVM/LayoutExecuteType", this.i);
            han.p(xpa, "PreviewVM/PreviewAnimationProperties", this.g);
            han.p(xpa, "PreviewVM/Invalidate", this.B);
            han.p(xpa, "PreviewVM/SurfaceSize", this.U);
            han.p(xpa, "PreviewVM/PreviewLoaded", this.V);
            han.n(xpa, "PreviewVM/LongPressState", this.H0, this.C);
            han.n(xpa, "PreviewVM/SingleTapState", this.I0, this.D);
            han.n(xpa, "PreviewVM/onDoubleTap", this.J0, this.E);
            han.n(xpa, "PreviewVM/OnMoveState", this.K0, this.F);
            han.n(xpa, "PreviewVM/PreviewGesture", this.V0, this.Z);
            han.n(xpa, "PreviewVM/OnDownState", this.L0, this.G);
            han.n(xpa, "PreviewVM/OnUpState", this.M0, this.H);
            han.n(xpa, "PreviewVM/PreviewAnimationState", this.O0, this.P);
            han.n(xpa, "Preview/AnimationCommand", this.P0, this.Q);
            han.n(xpa, "PreviewVM/ContentClipMode", this.Q0, this.T);
            han.n(xpa, "PreviewVM/PreviewClipRect", this.R0, this.R);
            han.n(xpa, "PreviewVM/CurrentOperation", this.S0, this.S);
            han.n(xpa, "PreviewVM/PreviewRenderState", this.N0, this.O);
            han.n(xpa, "PreviewVM/RenderListenerRegister", this.T0, this.W);
            han.n(xpa, "PreviewVMFinalContentTransformRegister", this.U0, this.X);
            han.n(xpa, "PreviewVM/PreviewAddOrRemoveTransformChangeListener", this.b0, this.a0);
            xpa.h("InputArgumentsVM/Thumbnail", this.D0);
            xpa.h("Pipeline/EffectRequest", this.E0);
            xpa.h("OperatingVM/CompareTarget", this.C0);
            xpa.h("PageManagementVM/StrategyID", this.B0);
            xpa.h("TransitionVM/TransitionState", this.G0);
            xpa.h("Pipeline/MainTexture", this.F0);
        }
        this.f9810a.B(new am2(this, 7));
    }
}
