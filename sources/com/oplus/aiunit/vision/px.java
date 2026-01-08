package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.e3a;
import com.oplus.aiunit.vision.lga;
import com.oplus.aiunit.vision.sz;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AiCompositionProxyImpl.kt */
@SourceDebugExtension({"SMAP\nAiCompositionProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,670:1\n314#2,11:671\n29#3:682\n29#3:685\n81#4:683\n81#4:686\n1#5:684\n1855#6,2:687\n1855#6,2:689\n*S KotlinDebug\n*F\n+ 1 AiCompositionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/aicomposition/AiCompositionProxyImpl\n*L\n360#1:671,11\n382#1:682\n411#1:685\n382#1:683\n411#1:686\n473#1:687,2\n548#1:689,2\n*E\n"})
/* loaded from: classes10.dex */
public final class px {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f8725a;
    public final lga b;
    public final xpa c;
    public final Application d;
    public final le1 e;
    public final qlh g;
    public final hx h;
    public boolean i;
    public c9a l;
    public IAvTrack m;
    public IAvAsset n;
    public a4a o;
    public com.oplus.gallery.framework.abilities.editing.sink.a p;
    public d4a q;
    public Bitmap r;
    public long u;
    public Job v;
    public Function1<? super cz, Unit> x;
    public Function1<? super List<? extends AiCompositionProgressStage>, Unit> y;
    public sy z;
    public final LinkedList<c08> f = new LinkedList<>();
    public final CompletableDeferred<Unit> j = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    public long k = System.currentTimeMillis();
    public final Lazy s = LazyKt.lazy(new dy(this));
    public final ty t = new ty();
    public final Lazy w = LazyKt.lazy(ey.INSTANCE);

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e3a {
        @Override // com.oplus.aiunit.vision.e3a
        public final Set<AvEffect> a() {
            return SetsKt.emptySet();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final String b(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z) {
            return e3a.a.a(str, str2, inputSourceType, str3, str4, z);
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> c() {
            return MapsKt.emptyMap();
        }

        @Override // com.oplus.aiunit.vision.e3a
        public final Map<AvEffect, String> d() {
            return MapsKt.mapOf(TuplesKt.to(AvEffect.e.f14100a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_composition_plugin", InputSourceType.CPU, null, "com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionPluginMetaProvider", false, 80)));
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "AiCompositionSession close complete";
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $chooseOrCancel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$chooseOrCancel = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAutoAdjustChooseOrCancel. chooseOrCancel=" + this.$chooseOrCancel;
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ c08 $newFilterRecord;
        final /* synthetic */ boolean $render;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c08 c08, boolean z) {
            super(0);
            this.$newFilterRecord = c08;
            this.$render = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFilterChoose. newFilterRecord=" + this.$newFilterRecord.i + ", render=" + this.$render;
        }
    }

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreEditorAsNothingHappened.";
        }
    }

    public px(EditingVM editingVM, sz.l lVar) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(lVar, "operatingStackOperator");
        this.f8725a = editingVM;
        this.b = lVar;
        this.c = editingVM.x;
        this.d = editingVM.getApplication();
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(lVar, "operatingStackOperator");
        this.e = new le1(editingVM, lVar);
        this.g = new qlh(editingVM);
        this.h = new hx(editingVM);
    }

    public static final void a(px pxVar) {
        boolean z;
        qlc qlc;
        if (((Boolean) pxVar.w.getValue()).booleanValue()) {
            xpa xpa = pxVar.c;
            if (xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null || vlc.r(qlc)) {
                z = false;
            } else {
                z = true;
            }
            if (!z && xpa != null) {
                Unit unit = (Unit) han.d(xpa, "TransformVM/OriginTransformRecord", Boolean.FALSE);
            }
        }
    }

    public static final void b(cz czVar, px pxVar) {
        pxVar.getClass();
        kg8.c("AiCompositionProxy", 3, new fy(czVar, pxVar));
        Job job = pxVar.v;
        if (job != null) {
            pxVar.v = null;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        pxVar.v = BuildersKt__Builders_commonKt.launch$default(pxVar.f8725a, tfj.i(Dispatchers.INSTANCE), null, new gy(pxVar, czVar, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.aiunit.vision.a4a, java.lang.Throwable] */
    public final void c() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        c9a c9a = this.l;
        if (c9a != null) {
            Context applicationContext = this.d.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = th;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                try {
                    z8a.r2(c9a.m());
                    this.o = th;
                    kg8.c("AiCompositionProxy", 3, b.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(z8a, th);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008a, code lost:
        if (r6 == null) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0094, code lost:
        if (com.oplus.aiunit.vision.hv.a.a(r5) == false) goto L_0x00a8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0090  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(boolean r9) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.px$c r0 = new com.oplus.aiunit.vision.px$c
            r0.<init>(r9)
            java.lang.String r1 = "AiCompositionProxy"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            com.oplus.aiunit.vision.le1 r8 = r8.e
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L_0x00b9
            com.oplus.aiunit.vision.gv r9 = r8.f
            java.lang.String r3 = "AiCompositionProxy.Adjustment"
            if (r9 == 0) goto L_0x00b1
            com.oplus.aiunit.vision.ne1 r4 = com.oplus.aiunit.vision.ne1.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r3, r2, r4)
            r8.g = r9
            r8.i = r1
            com.oplus.aiunit.vision.y41 r4 = com.oplus.aiunit.vision.y41.f12395a
            com.oplus.aiunit.vision.oe1 r5 = new com.oplus.aiunit.vision.oe1
            r5.<init>(r8)
            com.oplus.aiunit.vision.fw4.a(r4, r5)
            r4 = 1
            com.oplus.aiunit.vision.xpa r5 = r8.c
            if (r5 == 0) goto L_0x0041
            java.lang.String r6 = "InputArgumentsVM/MediaItem"
            java.lang.Object r6 = com.oplus.aiunit.vision.han.b(r5, r6)
            com.oplus.aiunit.vision.qlc r6 = (com.oplus.aiunit.vision.qlc) r6
            if (r6 == 0) goto L_0x0041
            boolean r6 = com.oplus.aiunit.vision.vlc.r(r6)
            if (r6 != r4) goto L_0x0041
            r6 = r4
            goto L_0x0042
        L_0x0041:
            r6 = r0
        L_0x0042:
            if (r6 != 0) goto L_0x0096
            if (r5 == 0) goto L_0x0053
            java.lang.String r6 = "InputArgumentsVM/ParametricDataSource"
            java.lang.Object r6 = com.oplus.aiunit.vision.han.b(r5, r6)
            com.oplus.aiunit.vision.mse r6 = (com.oplus.aiunit.vision.mse) r6
            if (r6 == 0) goto L_0x0053
            boolean r6 = r6.d
            goto L_0x0054
        L_0x0053:
            r6 = r0
        L_0x0054:
            if (r6 == 0) goto L_0x0096
            if (r5 == 0) goto L_0x0075
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$j0 r6 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.j0.f14111a
            r6.getClass()
            java.lang.String r6 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.j0.b
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "OperatingVM/FindALLRecord"
            java.lang.Object r6 = com.oplus.aiunit.vision.han.d(r5, r7, r6)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L_0x0075
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r4
            goto L_0x0076
        L_0x0075:
            r6 = r0
        L_0x0076:
            if (r6 == 0) goto L_0x008d
            if (r5 == 0) goto L_0x0089
            java.lang.String r6 = "TransformEffect"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "OperatingVM/FindRecordUntilNonParametric"
            java.lang.Object r6 = com.oplus.aiunit.vision.han.d(r5, r7, r6)
            com.oplus.aiunit.vision.tqm r6 = (com.oplus.aiunit.vision.tqm) r6
            goto L_0x008a
        L_0x0089:
            r6 = r1
        L_0x008a:
            if (r6 != 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r4 = r0
        L_0x008e:
            if (r4 == 0) goto L_0x0096
            boolean r4 = com.oplus.aiunit.vision.hv.a.a(r5)
            if (r4 == 0) goto L_0x00a8
        L_0x0096:
            com.oplus.aiunit.vision.me1 r4 = com.oplus.aiunit.vision.me1.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r3, r2, r4)
            r9.S = r0
            androidx.collection.ArrayMap r4 = r9.d()
            java.lang.String r5 = "key_keep_cache"
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r4.put(r5, r6)
        L_0x00a8:
            com.oplus.aiunit.vision.lga r8 = r8.b
            r4 = 14
            com.oplus.aiunit.vision.lga.a.a(r8, r9, r1, r0, r4)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00b1:
            if (r1 != 0) goto L_0x00c4
            com.oplus.aiunit.vision.ke1 r8 = com.oplus.aiunit.vision.ke1.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r3, r2, r8)
            goto L_0x00c4
        L_0x00b9:
            com.oplus.aiunit.vision.gv r9 = r8.g
            if (r9 == 0) goto L_0x00c4
            com.oplus.aiunit.vision.lga r2 = r8.b
            r2.c(r9, r0)
            r8.g = r1
        L_0x00c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.px.d(boolean):void");
    }

    public final void e(c08 c08, boolean z) {
        Intrinsics.checkNotNullParameter(c08, "newFilterRecord");
        kg8.c("AiCompositionProxy", 3, new d(c08, z));
        lga.a.a(this.b, c08, null, z, 10);
        this.f.add(c08);
    }

    public final boolean f() {
        lga lga;
        kg8.c("AiCompositionProxy", 3, e.INSTANCE);
        Iterator it = CollectionsKt.reversed(this.f).iterator();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean hasNext = it.hasNext();
            lga = this.b;
            if (!hasNext) {
                break;
            }
            lga.c((c08) it.next(), false);
            z2 = true;
        }
        gv gvVar = this.e.g;
        if (gvVar != null) {
            lga.c(gvVar, false);
            z2 = true;
        }
        qlh qlh = this.g;
        List<? extends yde> list = qlh.e;
        if (list != null && !list.isEmpty()) {
            z = true;
        }
        if (!z) {
            return z2;
        }
        List<? extends yde> list2 = qlh.e;
        if (list2 == null) {
            return true;
        }
        qlh.e = null;
        if (list2.isEmpty()) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!((yde) obj).d) {
                arrayList.add(obj);
            }
        }
        qlh.f9049a.b.k(CollectionsKt.reversed(CollectionsKt.sortedWith(arrayList, new slh())), b77.a(wh1.d), true);
        return true;
    }
}
