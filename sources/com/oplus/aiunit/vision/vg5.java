package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.tfj;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import com.oplus.sharealbum.net.ConnectServerException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: DetectingVM.kt */
@SourceDebugExtension({"SMAP\nDetectingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,777:1\n1#2:778\n187#3,3:779\n17#4,6:782\n*S KotlinDebug\n*F\n+ 1 DetectingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/detect/DetectingVM\n*L\n389#1:779,3\n636#1:782,6\n*E\n"})
/* loaded from: classes10.dex */
public final class vg5 extends s96 {
    public final d h;
    public final e i;
    public final c j;
    public final b k;
    public final i l;
    public final a n;
    public final LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public final Lazy m = LazyKt.lazy(g.INSTANCE);

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ng5, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vg5 f11245a;

        public a(vg5 vg5) {
            this.f11245a = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ng5 ng5) {
            ng5 ng52 = ng5;
            Intrinsics.checkNotNullParameter(ng52, BusinessConstants.PARAM_ARG);
            if (ng52 instanceof ng5.b) {
                this.f11245a.f.put(DetectAlgo.DETECT_PERSON, ng52);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vg5 f11246a;

        public b(vg5 vg5) {
            this.f11246a = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.f11246a, tfj.i(Dispatchers.INSTANCE), null, new wg5(this.f11246a, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<mg5, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vg5 f11247a;

        public c(vg5 vg5) {
            this.f11247a = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(mg5 mg5) {
            mg5 mg52 = mg5;
            Intrinsics.checkNotNullParameter(mg52, BusinessConstants.PARAM_ARG);
            Bitmap bitmap = mg52.f7173a;
            xg5 xg5 = new xg5(mg52);
            vg5 vg5 = this.f11247a;
            vg5.getClass();
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vg5, (ExecutorCoroutineDispatcher) tfj.l.getValue(), null, new dh5(vg5, xg5, bitmap, 1.0f, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<lg5, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vg5 f11248a;

        public d(vg5 vg5) {
            this.f11248a = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(lg5 lg5) {
            lg5 lg52 = lg5;
            Intrinsics.checkNotNullParameter(lg52, BusinessConstants.PARAM_ARG);
            vg5 vg5 = this.f11248a;
            LinkedHashMap linkedHashMap = vg5.g;
            int i = lg52.f6753a;
            linkedHashMap.put(Integer.valueOf(i), lg52);
            lg5 lg53 = (lg5) linkedHashMap.get(Integer.valueOf(i));
            if (lg53 != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(vg5, null, null, new ah5(lg53, vg5, null), 3, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<Bitmap, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vg5 f11249a;

        public e(vg5 vg5) {
            this.f11249a = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            Intrinsics.checkNotNullParameter(bitmap2, BusinessConstants.PARAM_ARG);
            vg5 vg5 = this.f11249a;
            bh5 bh5 = new bh5(vg5);
            vg5.getClass();
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vg5, (ExecutorCoroutineDispatcher) tfj.l.getValue(), null, new dh5(vg5, bh5, bitmap2, 1.0f, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DetectingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$executeScanningDetect$1", f = "DetectingVM.kt", i = {0, 0}, l = {ConnectServerException.NO_CHECK_LICENSE}, m = "invokeSuspend", n = {"$this$launch", "scale"}, s = {"L$0", "F$0"})
    /* loaded from: classes10.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<List<Rect>, Unit> $callback;
        final /* synthetic */ ioa $texture;
        float F$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ vg5 this$0;

        /* compiled from: DetectingVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "executeScanningDetect: texture to bitmap is null.";
            }
        }

        /* compiled from: DetectingVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Function0<? extends Bitmap>, Continuation<? super Bitmap>, Object>, SuspendFunction {
            public b(Object obj) {
                super(2, obj, EditingVM.class, "doOnGL", "doOnGL(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Function0<? extends Bitmap> function0, Continuation<? super Bitmap> continuation) {
                return invoke((Function0<Bitmap>) function0, continuation);
            }

            public final Object invoke(Function0<Bitmap> function0, Continuation<? super Bitmap> continuation) {
                return ((EditingVM) this.receiver).y(function0, continuation);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<android.graphics.Rect>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ioa ioa, vg5 vg5, Function1<? super List<Rect>, Unit> function1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$texture = ioa;
            this.this$0 = vg5;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.$texture, this.this$0, this.$callback, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float coerceAtMost = RangesKt.coerceAtMost(((float) m6m.e(m6m.b())) / ((float) Math.max(this.$texture.getWidth(), this.$texture.getHeight())), 1.0f);
                ioa ioa = this.$texture;
                b bVar = new b(this.this$0.f9810a);
                this.L$0 = (CoroutineScope) this.L$0;
                this.F$0 = coerceAtMost;
                this.label = 1;
                obj = loa.b(ioa, coerceAtMost, bVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                f = coerceAtMost;
            } else if (i == 1) {
                float f2 = this.F$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                f = f2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap == null) {
                kg8.c("DetectingVM", 3, a.INSTANCE);
                return Unit.INSTANCE;
            }
            vg5 vg5 = this.this$0;
            Function1<List<Rect>, Unit> function1 = this.$callback;
            vg5.getClass();
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vg5, (ExecutorCoroutineDispatcher) tfj.l.getValue(), null, new dh5(vg5, function1, bitmap, f, null), 2, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_beauty", false, 4));
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $beautySource;
        final /* synthetic */ String $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2) {
            super(0);
            this.$path = str;
            this.$beautySource = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadLibs: failed: " + this.$path + tt7.c + this.$beautySource;
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ vg5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(vg5 vg5) {
            super(1);
            this.this$0 = vg5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            Intrinsics.checkNotNullParameter(d4a, "it");
            LinkedHashMap linkedHashMap = this.this$0.f;
            DetectAlgo detectAlgo = DetectAlgo.DETECT_BEAUTY;
            ng5 ng5 = (ng5) linkedHashMap.get(detectAlgo);
            kg8.c("DetectingVM", 3, new gh5(d4a, ng5));
            AvEffect c = d4a != null ? d4a.c() : null;
            boolean z10 = true;
            if (Intrinsics.areEqual(c, AvEffect.z.f14127a)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(c, AvEffect.j0.f14111a);
            }
            if (z) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(c, AvEffect.g0.f14105a);
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(c, AvEffect.x.f14125a);
            }
            if (z3) {
                z4 = true;
            } else {
                z4 = Intrinsics.areEqual(c, AvEffect.g.f14104a);
            }
            if (z4) {
                z5 = true;
            } else {
                z5 = Intrinsics.areEqual(c, AvEffect.f0.f14103a);
            }
            if (z5) {
                z6 = true;
            } else {
                z6 = Intrinsics.areEqual(c, AvEffect.s.f14120a);
            }
            if (z6) {
                z7 = true;
            } else {
                z7 = Intrinsics.areEqual(c, AvEffect.h.f14106a);
            }
            if (z7) {
                z8 = true;
            } else {
                z8 = Intrinsics.areEqual(c, AvEffect.b0.f14095a);
            }
            if (z8) {
                z9 = true;
            } else {
                z9 = Intrinsics.areEqual(c, AvEffect.v.f14123a);
            }
            if (z9 && ng5 != null) {
                linkedHashMap.put(detectAlgo, new ng5.a(FaceState.UNKNOWN, null));
            }
            LinkedHashMap linkedHashMap2 = this.this$0.f;
            DetectAlgo detectAlgo2 = DetectAlgo.DETECT_SCANNING;
            ng5 ng52 = (ng5) linkedHashMap2.get(detectAlgo2);
            kg8.c("DetectingVM", 3, new hh5(d4a, ng52));
            AvEffect c2 = d4a != null ? d4a.c() : null;
            if (!Intrinsics.areEqual(c2, AvEffect.j0.f14111a)) {
                z10 = Intrinsics.areEqual(c2, AvEffect.c0.f14097a);
            }
            if (z10 && ng52 != null) {
                linkedHashMap2.put(detectAlgo2, new ng5.a(FaceState.UNKNOWN, null));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vg5(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        d dVar = new d(this);
        this.h = dVar;
        e eVar = new e(this);
        this.i = eVar;
        c cVar = new c(this);
        this.j = cVar;
        b bVar = new b(this);
        this.k = bVar;
        i iVar = new i(this);
        this.l = iVar;
        a aVar = new a(this);
        this.n = aVar;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("DetectingVM/DetectAll", bVar);
            xpa.o("DetectingVM/DetectTarget", eVar);
            xpa.o("DetectingVM/DetectBitmap", cVar);
            xpa.o("DetectingVM/DetectByStrategy", dVar);
            xpa.o("DetectingVM/DetectResultByAlgo", aVar);
            han.l(xpa, "OperatingVM/EffectUsage", iVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o(com.oplus.aiunit.vision.vg5 r10, com.oplus.aiunit.vision.lg5 r11) {
        /*
        // Method dump skipped, instructions count: 261
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vg5.o(com.oplus.aiunit.vision.vg5, com.oplus.aiunit.vision.lg5):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == null) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.ng5.a p(com.oplus.aiunit.vision.vg5 r2, java.util.List r3) {
        /*
            r2.getClass()
            if (r3 == 0) goto L_0x0017
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0013
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.FACE
            goto L_0x0015
        L_0x0013:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.NO_FACE
        L_0x0015:
            if (r0 != 0) goto L_0x0019
        L_0x0017:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r0 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.NO_FACE
        L_0x0019:
            com.oplus.aiunit.vision.ng5$a r1 = new com.oplus.aiunit.vision.ng5$a
            r1.<init>(r0, r3)
            java.util.LinkedHashMap r2 = r2.f
            com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo r3 = com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo.DETECT_SCANNING
            r2.put(r3, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vg5.p(com.oplus.aiunit.vision.vg5, java.util.List):com.oplus.aiunit.vision.ng5$a");
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public static boolean r() {
        Object obj;
        Intrinsics.checkNotNullParameter("BeautySource", "modelName");
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        new tt7(context.getFilesDir().getAbsolutePath());
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        new tt7(context3.getFilesDir().getAbsolutePath(), "ComponentDownloadManager");
        Context context4 = zt4.f13129a;
        if (context4 != null) {
            context2 = context4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String f2 = new tt7(new tt7(context2.getFilesDir().getAbsolutePath(), "component").b, "BeautySource").f();
        String[] strArr = uz1.k;
        boolean z = true;
        for (int i2 = 0; i2 < 2; i2++) {
            String str = strArr[i2];
            try {
                Result.Companion companion = Result.Companion;
                System.load(f2 + tt7.c + str);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.H("DetectingVM", 3, new h(f2, str));
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("DetectingVM/DetectAll", this.k);
            xpa.b("DetectingVM/DetectTarget", this.i);
            xpa.b("DetectingVM/DetectBitmap", this.j);
            xpa.b("DetectingVM/DetectByStrategy", this.h);
            xpa.b("DetectingVM/DetectResultByAlgo", this.n);
            xpa.h("OperatingVM/EffectUsage", this.l);
        }
    }

    public final void q(ioa ioa, Function1<? super List<Rect>, Unit> function1) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new f(ioa, this, function1, null), 2, null);
    }
}
