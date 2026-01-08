package com.oplus.gallery.photoeditor.editingvvm.adjustment;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.a0k;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.ew;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gv;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hv;
import com.oplus.aiunit.vision.hw;
import com.oplus.aiunit.vision.ie7;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.iv;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.kv;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.lg5;
import com.oplus.aiunit.vision.mg5;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.xpa;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: AdjustmentVM.kt */
@SourceDebugExtension({"SMAP\nAdjustmentVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustmentVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustmentVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,908:1\n1549#2:909\n1620#2,3:910\n1559#2:913\n1590#2,4:914\n526#3:918\n511#3,6:919\n125#4:925\n152#4,3:926\n13404#5,3:929\n13330#5,2:933\n1#6:932\n68#7,6:935\n*S KotlinDebug\n*F\n+ 1 AdjustmentVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustmentVM\n*L\n593#1:909\n593#1:910,3\n596#1:913\n596#1:914,4\n601#1:918\n601#1:919,6\n601#1:925\n601#1:926,3\n605#1:929,3\n706#1:933,2\n863#1:935,6\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends s96 {
    public AdjustEntry f;
    public AdjustEntry g;
    public int h;
    public int i;
    public k8i<kv> m;
    public d4a n;
    public gmd<Unit> o;
    public List<Rect> p;
    public com.oplus.gallery.framework.abilities.editing.sink.a r;
    public final hv s;
    public final HashMap<String, ArrayList<Integer>> j = new HashMap<>();
    public HashMap<Integer, AdjustEntry> k = new HashMap<>();
    public gv l = new gv(0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, -1, 15);
    public final b q = new b(this);
    public final Lazy t = LazyKt.lazy(e.INSTANCE);
    public final c u = new c(this);
    public final d v = new d(this);
    public final ew w = new ew(this);

    /* compiled from: AdjustmentVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.adjustment.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public /* synthetic */ class C0905a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14694a;

        static {
            int[] iArr = new int[AdjustEntry.AdjustState.values().length];
            try {
                iArr[AdjustEntry.AdjustState.DISABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdjustEntry.AdjustState.ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14694a = iArr;
        }
    }

    /* compiled from: AdjustmentVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Intrinsics.checkNotNullParameter(d4a, "it");
            if (!Intrinsics.areEqual(this.this$0.n, d4a)) {
                String b = d4a.c().b();
                AvEffect.c.f14096a.getClass();
                if (Intrinsics.areEqual(b, AvEffect.c.b)) {
                    a aVar = this.this$0;
                    d4a d4a2 = aVar.n;
                    if (d4a2 != null) {
                        d4a2.h(Const.KEY_ADJUSTMENT_AUTO, aVar.w);
                    }
                    d4a.e(Const.KEY_ADJUSTMENT_AUTO, this.this$0.w);
                    this.this$0.n = d4a;
                }
            }
        }
    }

    /* compiled from: AdjustmentVM.kt */
    /* loaded from: classes10.dex */
    public static final class c implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f14695a;

        /* compiled from: AdjustmentVM.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.adjustment.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0906a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14696a;

            static {
                int[] iArr = new int[AdjustBeanId.values().length];
                try {
                    iArr[AdjustBeanId.RECOVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdjustBeanId.ALGO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AdjustBeanId.RULE_SELECT_VALUE_CHANGED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AdjustBeanId.UPDATE_ADJUST_STATE_FROM_USER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AdjustBeanId.ADSORPTION_COMPLETE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f14696a = iArr;
            }
        }

        public c(a aVar) {
            this.f14695a = aVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:55:0x016c, code lost:
            if (r1 != null) goto L_0x0174;
         */
        /* JADX WARNING: Removed duplicated region for block: B:142:0x0408  */
        /* JADX WARNING: Removed duplicated region for block: B:284:0x0411 A[SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r57) {
            /*
            // Method dump skipped, instructions count: 1788
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.adjustment.a.c.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: AdjustmentVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f14697a;

        public d(a aVar) {
            this.f14697a = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            a aVar = this.f14697a;
            s96.g(aVar, gv.o(aVar.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, true, -1, 11), null, false, null, 14);
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AdjustmentVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light_low", false, 6));
        }
    }

    /* compiled from: AdjustmentVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ xpa $this_apply;
        final /* synthetic */ a this$0;

        /* compiled from: AdjustmentVM.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.adjustment.a$f$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0907a extends Lambda implements Function1<ng5, Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0907a(a aVar) {
                super(1);
                this.this$0 = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
                invoke(ng5);
                return Unit.INSTANCE;
            }

            public final void invoke(ng5 ng5) {
                Intrinsics.checkNotNullParameter(ng5, "detectingResult");
                kg8.b("AdjustmentVM", 3, "bitmap detectingResult = " + ng5);
                FaceState faceState = null;
                ng5.a aVar = ng5 instanceof ng5.a ? (ng5.a) ng5 : null;
                if (aVar != null) {
                    faceState = aVar.f7586a;
                }
                if (faceState == FaceState.FACE) {
                    this.this$0.p = ((ng5.a) ng5).b;
                }
            }
        }

        /* compiled from: AdjustmentVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<ng5, Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(1);
                this.this$0 = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
                invoke(ng5);
                return Unit.INSTANCE;
            }

            public final void invoke(ng5 ng5) {
                Intrinsics.checkNotNullParameter(ng5, "detectingResult");
                kg8.b("AdjustmentVM", 3, "strategyId detectingResult = " + ng5);
                FaceState faceState = null;
                ng5.a aVar = ng5 instanceof ng5.a ? (ng5.a) ng5 : null;
                if (aVar != null) {
                    faceState = aVar.f7586a;
                }
                if (faceState == FaceState.FACE) {
                    this.this$0.p = ((ng5.a) ng5).b;
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(xpa xpa, a aVar) {
            super(1);
            this.$this_apply = xpa;
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Unit unit;
            gmd<Unit> gmd = null;
            if (bitmap != null) {
                a aVar = this.this$0;
                han.e(aVar.c, "DetectingVM/DetectBitmap", new mg5(bitmap, new C0907a(aVar)));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                xpa xpa = this.$this_apply;
                a aVar2 = this.this$0;
                gmd<Unit> k = han.k(xpa, "DetectingVM/DetectByStrategy");
                if (k != null) {
                    k.a(new lg5(R$id.strategy_adjustment, new b(aVar2), true));
                    gmd = k;
                }
                aVar2.o = gmd;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.s = new hv(editingVM);
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o(com.oplus.gallery.photoeditor.editingvvm.adjustment.a r16, int r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 353
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.adjustment.a.o(com.oplus.gallery.photoeditor.editingvvm.adjustment.a, int, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        boolean z;
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.m = xpa.k("AdjustmentVM/UiState", this.u);
            this.o = han.k(xpa, "DetectingVM/DetectByStrategy");
            f fVar = new f(xpa, this);
            AvEffect.j0.f14111a.getClass();
            List list = (List) han.d(xpa, "OperatingVM/FindRecordsAfterNonparametric", AvEffect.j0.b);
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fVar.invoke((f) null);
            } else {
                int i = wp4.b.d;
                com.oplus.gallery.framework.abilities.editing.sink.a aVar = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new hw(fVar, this, list));
                a0k.l(this.f9810a.b, list, aVar, false, 10);
                this.r = aVar;
            }
            han.l(xpa, "OperatingVM/EffectUsage", this.q);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "AdjustmentVM/UiState", this.u, this.m);
            han.s(xpa, "DetectingVM/DetectByStrategy", this.o);
            xpa.h("OperatingVM/EffectUsage", this.q);
            d4a d4a = (d4a) han.b(xpa, "OperatingVM/EffectUsage");
            if (d4a != null) {
                String b2 = d4a.c().b();
                AvEffect.c.f14096a.getClass();
                if (Intrinsics.areEqual(b2, AvEffect.c.b)) {
                    d4a.h(Const.KEY_ADJUSTMENT_AUTO, this.w);
                }
            }
        }
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.r;
        if (aVar != null) {
            this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            this.r = null;
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.v);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.v);
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final void p(String str, float f2, AdjustEntry.AdjustState adjustState) {
        gv gvVar;
        switch (str.hashCode()) {
            case -1948483023:
                if (str.equals(Const.KEY_ADJUSTMENT_BRIGHTNESS)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -12289, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1734804780:
                if (str.equals(Const.KEY_ADJUSTMENT_HIGHLIGHT)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -769, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1711064743:
                if (str.equals(Const.KEY_ADJUSTMENT_DENOISE)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, false, null, false, -805306369, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1701953185:
                if (str.equals(Const.KEY_ADJUSTMENT_BRILLIANCE)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, false, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1283559438:
                if (str.equals(Const.KEY_ADJUSTMENT_VIBRANCE)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -3073, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1209434061:
                if (str.equals(Const.KEY_ADJUSTMENT_SHARPEN)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -786433, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -1143982310:
                if (str.equals(Const.KEY_ADJUSTMENT_VIGNETTE)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -12582913, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case -20329753:
                if (str.equals(Const.KEY_ADJUSTMENT_EXPOSURE)) {
                    gvVar = gv.o(this.l, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -13, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 75907793:
                if (str.equals(Const.KEY_ADJUSTMENT_BLACKPOINT)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, false, null, false, -201326593, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 500571023:
                if (str.equals(Const.KEY_ADJUSTMENT_AUTO)) {
                    gvVar = gv.o(this.l, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, this.p, false, -4, 13);
                    break;
                }
                gvVar = this.l;
                break;
            case 501125339:
                if (str.equals(Const.KEY_ADJUSTMENT_TINT)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -196609, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 515161856:
                if (str.equals(Const.KEY_ADJUSTMENT_SHADOW)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -49153, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 683903795:
                if (str.equals(Const.KEY_ADJUSTMENT_DEFINITION)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -3145729, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 1338728674:
                if (str.equals(Const.KEY_ADJUSTMENT_CONTRAST)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -49, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 1430072212:
                if (str.equals(Const.KEY_ADJUSTMENT_TEMPERATURE)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -193, 15);
                    break;
                }
                gvVar = this.l;
                break;
            case 1467830706:
                if (str.equals(Const.KEY_ADJUSTMENT_SATURATION)) {
                    gvVar = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, f2, adjustState != AdjustEntry.AdjustState.DISABLE, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -50331649, 15);
                    break;
                }
                gvVar = this.l;
                break;
            default:
                gvVar = this.l;
                break;
        }
        this.l = gvVar;
    }

    public final float q(Float f2, Float f3) {
        if (f2 == null || f3 == null) {
            return 0.0f;
        }
        return f2.floatValue() / f3.floatValue();
    }

    public final void r(AdjustEntry adjustEntry, boolean z) {
        ArrayList<Integer> arrayList = this.j.get(adjustEntry.b());
        if (arrayList != null) {
            float f2 = (float) adjustEntry.b;
            float intValue = (float) arrayList.get(0).intValue();
            float a2 = kw5.a((float) arrayList.get(1).intValue(), intValue, (((float) adjustEntry.f) - f2) / (((float) adjustEntry.c) - f2), intValue);
            if (z && adjustEntry.h == AdjustEntry.AdjustState.DISABLE) {
                this.l = iv.b(this.l);
            }
            this.l = gv.o(this.l, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, z, null, false, -1, 10);
            if (!z && AdjustEntry.e(adjustEntry)) {
                p(Const.KEY_ADJUSTMENT_AUTO, 0.0f, AdjustEntry.AdjustState.DISABLE);
            }
            String b2 = adjustEntry.b();
            Intrinsics.checkNotNullExpressionValue(b2, "getName(...)");
            AdjustEntry.AdjustState adjustState = adjustEntry.h;
            Intrinsics.checkNotNullExpressionValue(adjustState, "getAdjustState(...)");
            p(b2, a2, adjustState);
            this.s.a(this.l);
            kg8.e("AdjustmentVM", "emitRecordToStack record = " + this.l, null);
            adjustEntry.g = adjustEntry.f;
            s96.g(this, this.l, null, false, null, 14);
        }
    }

    public final float t(AdjustEntry adjustEntry, float f2) {
        ArrayList<Integer> arrayList = this.j.get(adjustEntry.b());
        if (arrayList == null) {
            return f2;
        }
        float intValue = (float) arrayList.get(0).intValue();
        float intValue2 = (f2 - intValue) / (((float) arrayList.get(1).intValue()) - intValue);
        float f3 = (float) adjustEntry.b;
        return kw5.a((float) adjustEntry.c, f3, intValue2, f3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry r8, int r9, com.oplus.aiunit.vision.sl6 r10, boolean r11) {
        /*
        // Method dump skipped, instructions count: 260
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.adjustment.a.u(com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry, int, com.oplus.aiunit.vision.sl6, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.fpa
    public final void b() {
    }
}
