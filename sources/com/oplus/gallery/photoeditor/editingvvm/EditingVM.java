package com.oplus.gallery.photoeditor.editingvvm;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.a0k;
import com.oplus.aiunit.vision.a5c;
import com.oplus.aiunit.vision.bkh;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cda;
import com.oplus.aiunit.vision.cdn;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.d80;
import com.oplus.aiunit.vision.de;
import com.oplus.aiunit.vision.do4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dy6;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f47;
import com.oplus.aiunit.vision.fmd;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.fwa;
import com.oplus.aiunit.vision.g18;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gme;
import com.oplus.aiunit.vision.gtm;
import com.oplus.aiunit.vision.gvh;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hb0;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.ibl;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.k7d;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kmn;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.kyl;
import com.oplus.aiunit.vision.l96;
import com.oplus.aiunit.vision.lna;
import com.oplus.aiunit.vision.m8n;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.ngl;
import com.oplus.aiunit.vision.npe;
import com.oplus.aiunit.vision.p1;
import com.oplus.aiunit.vision.pg;
import com.oplus.aiunit.vision.q02;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.qqn;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.rti;
import com.oplus.aiunit.vision.rvm;
import com.oplus.aiunit.vision.rxc;
import com.oplus.aiunit.vision.s92;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.sz;
import com.oplus.aiunit.vision.u6;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vf;
import com.oplus.aiunit.vision.vg5;
import com.oplus.aiunit.vision.vxn;
import com.oplus.aiunit.vision.wt9;
import com.oplus.aiunit.vision.x45;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.z0o;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.archv2.lifecycle.VMLifecycleDispatcher;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt;

/* compiled from: EditingVM.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/oplus/aiunit/vision/cda;", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/EditingVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,605:1\n29#2:606\n29#2:608\n81#3:607\n81#3:609\n1#4:610\n*S KotlinDebug\n*F\n+ 1 EditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/EditingVM\n*L\n317#1:606\n378#1:608\n317#1:607\n378#1:609\n*E\n"})
/* loaded from: classes10.dex */
public final class EditingVM extends AndroidViewModel implements cda, CoroutineScope {
    public final a0k b;
    public k8i<Boolean> c;
    public k8i<ioa> d;
    public k8i<rba> e;
    public k8i<mp6> f;
    public k8i<d4a> g;
    public k8i<Boolean> h;
    public k8i<dy6> i;
    public gmd<Unit> j;
    public gmd<Unit> k;
    public a5c l;
    public com.oplus.gallery.framework.abilities.editing.sink.e n;
    public x45 o;
    public hok q;
    public VMLifecycleDispatcher v;
    public xpa x;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kmn f14686a = new kmn();
    public final a m = new a(this);
    public Map<Integer, ? extends e9a> p = MapsKt.emptyMap();
    public final Lazy r = LazyKt.lazy(new g(this));
    public final Lazy s = LazyKt.lazy(c.INSTANCE);
    public final Lazy t = LazyKt.lazy(new f(this));
    public final Map<String, Class<? extends s96>> u = MapsKt.mapOf(new Pair("AdjustmentVM", com.oplus.gallery.photoeditor.editingvvm.adjustment.a.class), new Pair("BeautyVM", q02.class), new Pair("PortraitBlurVM", bkh.class), new Pair("MosaicVM", k7d.class), new Pair("ComponentVM", do4.class), new Pair("EditingPageVM", l96.class), new Pair("OliveVM", com.oplus.gallery.photoeditor.editingvvm.olive.h.class), new Pair("FilterVM", g18.class), new Pair("HdrVM", wt9.class), new Pair("VideoEditVM", cdn.class), new Pair("InputArgumentsVM", f2b.class), new Pair("MenuVM", rxc.class), new Pair("NotificationVM", fmd.class), new Pair("OperatingVM", com.oplus.gallery.photoeditor.editingvvm.operating.f.class), new Pair("DetectingVM", vg5.class), new Pair("OutputVM", gme.class), new Pair("PageManagementVM", npe.class), new Pair("PreviewVM", gvh.class), new Pair("TransformVM", gtm.class), new Pair("TransitionVM", rvm.class), new Pair("WatermarkVM", z0o.class), new Pair("WatermarkMasterVM", com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.class), new Pair("AIRepairVM", vf.class), new Pair("ImageQualityEnhanceVM", fwa.class), new Pair("TextVM", kyl.class), new Pair("BlurVM", com.oplus.gallery.photoeditor.editingvvm.blur.c.class), new Pair("StickerVM", ibl.class), new Pair("DoodleVM", ur5.class), new Pair("BorderVM", s92.class), new Pair("AihdVM", hb0.class), new Pair("AISceneryVM", pg.class), new Pair("BlurVM", com.oplus.gallery.photoeditor.editingvvm.blur.c.class), new Pair("EliminateVM", f47.class), new Pair("PmStickerVM", qeh.class), new Pair("RepairVM", rti.class), new Pair("WatermarkEditingVM", qqn.class), new Pair("WatermarkPersonalizedEditVM", vxn.class), new Pair("AIGraffitiVM", de.class), new Pair("AiCompositionVM", sz.class), new Pair("AiLightingVM", d80.class), new Pair("AIBestTakeVM", u6.class), new Pair("AILogoVM", com.oplus.gallery.photoeditor.editingvvm.ailogo.c.class));
    public final h w = new h(this);

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditingVM f14687a;

        public a(EditingVM editingVM) {
            this.f14687a = editingVM;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            up9 up9;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            Object obj = objArr[0];
            if (obj instanceof up9) {
                up9 = (up9) obj;
            } else {
                up9 = null;
            }
            k8i<rba> k8i = this.f14687a.e;
            if (k8i != null) {
                k8i.a(up9);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<T> f14688a;
        public final /* synthetic */ Continuation<T> b;

        public b(Function0 function0, SafeContinuation safeContinuation) {
            this.f14688a = function0;
            this.b = safeContinuation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object invoke = this.f14688a.invoke();
            Continuation<T> continuation = this.b;
            if (JobKt.isActive(continuation.getContext())) {
                continuation.resumeWith(Result.m99constructorimpl(invoke));
                return;
            }
            kg8.l("EditingVM", 3, "[doOnGL] result:" + invoke + ", can't resume coroutine because coroutine is unActive", null);
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("feature_is_support_ipu_filter", false, 4) || bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCleared.";
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy.";
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<PipelineEditMode> {
        final /* synthetic */ EditingVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditingVM editingVM) {
            super(0);
            this.this$0 = editingVM;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode invoke() {
            /*
                r4 = this;
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r4 = r4.this$0
                com.oplus.aiunit.vision.xpa r0 = r4.x
                r1 = 0
                if (r0 == 0) goto L_0x0016
                java.lang.String r2 = "InputArgumentsVM/IsSupportHdrEdit"
                java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                if (r0 == 0) goto L_0x0016
                boolean r0 = r0.booleanValue()
                goto L_0x0017
            L_0x0016:
                r0 = r1
            L_0x0017:
                android.app.Application r4 = r4.getApplication()
                android.content.Context r4 = r4.getApplicationContext()
                boolean r2 = r4 instanceof com.oplus.gallery.framework.app.GalleryApplication
                r3 = 0
                if (r2 == 0) goto L_0x0027
                com.oplus.gallery.framework.app.GalleryApplication r4 = (com.oplus.gallery.framework.app.GalleryApplication) r4
                goto L_0x0028
            L_0x0027:
                r4 = r3
            L_0x0028:
                if (r4 == 0) goto L_0x0031
                java.lang.Class<com.oplus.aiunit.vision.h7a> r2 = com.oplus.aiunit.vision.h7a.class
                java.lang.AutoCloseable r4 = r4.a(r2)
                goto L_0x0032
            L_0x0031:
                r4 = r3
            L_0x0032:
                com.oplus.aiunit.vision.h7a r4 = (com.oplus.aiunit.vision.h7a) r4
                if (r4 == 0) goto L_0x005e
                if (r0 == 0) goto L_0x004b
                java.lang.String r2 = "feature_is_support_hdr_combine_display_edit"
                java.lang.Boolean r1 = r4.l6(r2, r1)     // Catch: all -> 0x0049
                java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: all -> 0x0049
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)     // Catch: all -> 0x0049
                if (r1 == 0) goto L_0x004b
                com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode r0 = com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode.HDR_DISPLAY_COMBINE_MODE     // Catch: all -> 0x0049
                goto L_0x0052
            L_0x0049:
                r0 = move-exception
                goto L_0x0058
            L_0x004b:
                if (r0 == 0) goto L_0x0050
                com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode r0 = com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode.HDR_DISPLAY_INDEPENDENT_MODE     // Catch: all -> 0x0049
                goto L_0x0052
            L_0x0050:
                com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode r0 = com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode.SDR_DISPLAY_MODE     // Catch: all -> 0x0049
            L_0x0052:
                kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r3)
                if (r0 != 0) goto L_0x0060
                goto L_0x005e
            L_0x0058:
                throw r0     // Catch: all -> 0x0059
            L_0x0059:
                r1 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r0)
                throw r1
            L_0x005e:
                com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode r0 = com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode.SDR_DISPLAY_MODE
            L_0x0060:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.EditingVM.f.invoke():com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode");
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<ngl> {
        final /* synthetic */ EditingVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditingVM editingVM) {
            super(0);
            this.this$0 = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ngl invoke() {
            EditingVM editingVM = this.this$0;
            return new ngl(editingVM, editingVM.v);
        }
    }

    /* compiled from: EditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h implements m8n {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditingVM f14689a;

        public h(EditingVM editingVM) {
            this.f14689a = editingVM;
        }

        @Override // com.oplus.aiunit.vision.m8n
        public final void a(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "topic");
            EditingVM editingVM = this.f14689a;
            fw4.a(editingVM, new a(i, editingVM, str));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditingVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.b = new a0k(this, application);
    }

    public final void A() {
        a5c a5c = this.l;
        if (a5c != null) {
            kg8.e("PublisherDataProcess", "resume, pendingData = " + a5c.f7488a, null);
            a5c.b = true;
            T t = a5c.f7488a;
            if (t != 0) {
                a5c.a(t);
                a5c.f7488a = null;
            }
        }
    }

    public final boolean B(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "block");
        hok hok = this.q;
        if (hok != null) {
            PreviewSection previewSection = (PreviewSection) hok.b;
            doj doj = PreviewSection.e0;
            Intrinsics.checkNotNullParameter(previewSection, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "it");
            EditingSurfaceView editingSurfaceView = previewSection.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.a(runnable);
            }
        }
        if (this.q != null) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f14686a.getCoroutineContext();
    }

    @Override // com.oplus.aiunit.vision.cda
    public final VMLifecycleDispatcher n() {
        return this.v;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        kg8.c("EditingVM", 3, d.INSTANCE);
        VMLifecycleDispatcher vMLifecycleDispatcher = this.v;
        if (vMLifecycleDispatcher != null) {
            Intrinsics.checkNotNullParameter(this, "observer");
            vMLifecycleDispatcher.e(SetsKt.setOf(this));
            vMLifecycleDispatcher.g(this);
        }
        ((lna) this.r.getValue()).release();
        ViewModelKt.getViewModelScope(this);
        if (!Intrinsics.areEqual(this.v, (Object) null)) {
            this.v = null;
        }
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onCreate() {
        xpa xpa = this.x;
        if (xpa != null) {
            this.d = xpa.j(null, "Pipeline/MainTexture");
            this.e = xpa.j(null, "Pipeline/HdrDrawable");
            this.i = xpa.j(null, "Pipeline/EffectRequest");
            this.f = xpa.j(null, "Pipeline/EditorResultState");
            this.g = xpa.j(null, "OperatingVM/EffectUsage");
            this.h = xpa.j(null, "Pipeline/SessionCreated");
            this.j = han.k(xpa, "InputArgumentsVM/Collect");
            this.k = han.k(xpa, "NotificationVM/NotificationAction");
            this.c = xpa.j(Boolean.FALSE, "OliveVM/DownloadXDRComponentExecuted");
            xpa.o("OliveVM/UpdateCustomizeHdrDrawable", this.m);
        }
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        kg8.c("EditingVM", 3, e.INSTANCE);
        synchronized (p1.c) {
            p1.d.clear();
            p1.f8306a.f3021a.clear();
            p1.b.f3021a.clear();
            Unit unit = Unit.INSTANCE;
        }
        xpa xpa = this.x;
        if (xpa != null) {
            han.s(xpa, "InputArgumentsVM/Collect", this.j);
            han.s(xpa, "NotificationVM/NotificationAction", this.k);
            han.p(xpa, "Pipeline/MainTexture", this.d);
            han.p(xpa, "Pipeline/HdrDrawable", this.e);
            han.p(xpa, "Pipeline/EffectRequest", this.i);
            han.p(xpa, "Pipeline/EditorResultState", this.f);
            han.p(xpa, "OperatingVM/EffectUsage", this.g);
            han.p(xpa, "Pipeline/SessionCreated", this.h);
            han.p(xpa, "OliveVM/DownloadXDRComponentExecuted", this.c);
            xpa.b("OliveVM/UpdateCustomizeHdrDrawable", this.m);
        }
        xpa xpa2 = this.x;
        if (xpa2 != null) {
            xpa2.c(this.w);
        }
        if (!Intrinsics.areEqual(this.x, (Object) null)) {
            this.x = null;
        }
        this.q = null;
    }

    public final <T> Object y(Function0<? extends T> function0, Continuation<? super T> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (!B(new b(function0, safeContinuation))) {
            safeContinuation.resumeWith(Result.m99constructorimpl(null));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final a0k z() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onPause() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onResume() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onStart() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public final void onStop() {
    }
}
