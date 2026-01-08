package com.oplus.aiunit.vision;

import android.app.Activity;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.aiunit.vision.lf;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.tracing.constant.AIEditGalleryError;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIRepairVM.kt */
@SourceDebugExtension({"SMAP\nAIRepairVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,831:1\n1#2:832\n29#3:833\n29#3:835\n81#4:834\n81#4:836\n*S KotlinDebug\n*F\n+ 1 AIRepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairVM\n*L\n373#1:833\n632#1:835\n373#1:834\n632#1:836\n*E\n"})
/* loaded from: classes10.dex */
public final class vf extends s96 {
    public k8i<pf> f;
    public k8i<List<AIRepairIntroductionDialog>> g;
    public v1a h;
    public yde j;
    public Job k;
    public qlc l;
    public final lf m;
    public volatile boolean v;
    public uf w;
    public final Lazy i = LazyKt.lazy(h.INSTANCE);
    public final j n = new j(this);
    public final c o = new c(this);
    public final n p = new n(this);
    public final e q = new e(this);
    public final d r = new d(this);
    public final b s = new b(this);
    public final g t = new g(this);
    public final f u = new f(this);

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11217a;

        static {
            int[] iArr = new int[AIRepairState.values().length];
            try {
                iArr[AIRepairState.EFFECT_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIRepairState.ERROR_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIRepairState.ERROR_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIRepairState.REACH_DAY_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIRepairState.ERROR_SERVICE_BUSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AIRepairState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AIRepairState.ERROR_TIMEOUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AIRepairState.ERROR_REPAIR_BAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f11217a = iArr;
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11218a;

        public b(vf vfVar) {
            this.f11218a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            vf.o(this.f11218a);
            ie72.a(false, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11219a;

        public c(vf vfVar) {
            this.f11219a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            vf vfVar = this.f11219a;
            vf.o(vfVar);
            vf.p(vfVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11220a;

        public d(vf vfVar) {
            this.f11220a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            uf ufVar = this.f11220a.w;
            if (ufVar != null) {
                sf.d(ufVar, true);
            }
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<Unit, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11221a;

        public e(vf vfVar) {
            this.f11221a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, BusinessConstants.PARAM_ARG);
            vf.y(this.f11221a, AIRepairState.EFFECT_END);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<Unit, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11222a;

        public f(vf vfVar) {
            this.f11222a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, BusinessConstants.PARAM_ARG);
            this.f11222a.u();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIRepairVM.kt */
    @SourceDebugExtension({"SMAP\nAIRepairVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairVM$introductionConfirmChannel$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,831:1\n1#2:832\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends irk<Unit, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11223a;

        public g(vf vfVar) {
            this.f11223a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
            if (com.oplus.aiunit.vision.bq4.e(r3, true, 4) == true) goto L_0x001f;
         */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(kotlin.Unit r3) {
            /*
                r2 = this;
                kotlin.Unit r3 = (kotlin.Unit) r3
                java.lang.String r0 = "arg"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                com.oplus.aiunit.vision.vf r2 = r2.f11223a
                com.oplus.aiunit.vision.jc r3 = r2.r()
                if (r3 == 0) goto L_0x001e
                java.lang.String r3 = r3.d()
                if (r3 == 0) goto L_0x001e
                r0 = 4
                r1 = 1
                boolean r3 = com.oplus.aiunit.vision.bq4.e(r3, r1, r0)
                if (r3 != r1) goto L_0x001e
                goto L_0x001f
            L_0x001e:
                r1 = 0
            L_0x001f:
                if (r1 == 0) goto L_0x005f
                com.oplus.aiunit.vision.vf.q(r2)
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r3 = r2.f9810a
                android.app.Application r3 = r3.getApplication()
                android.content.Context r3 = r3.getApplicationContext()
                boolean r0 = r3 instanceof com.oplus.gallery.framework.app.GalleryApplication
                r1 = 0
                if (r0 == 0) goto L_0x0036
                com.oplus.gallery.framework.app.GalleryApplication r3 = (com.oplus.gallery.framework.app.GalleryApplication) r3
                goto L_0x0037
            L_0x0036:
                r3 = r1
            L_0x0037:
                if (r3 == 0) goto L_0x0040
                java.lang.Class<com.oplus.aiunit.vision.yla> r0 = com.oplus.aiunit.vision.yla.class
                java.lang.AutoCloseable r3 = r3.a(r0)
                goto L_0x0041
            L_0x0040:
                r3 = r1
            L_0x0041:
                com.oplus.aiunit.vision.yla r3 = (com.oplus.aiunit.vision.yla) r3
                if (r3 == 0) goto L_0x005f
                com.oplus.aiunit.vision.jc r2 = r2.r()     // Catch: all -> 0x0058
                if (r2 == 0) goto L_0x0054
                java.lang.String r2 = r2.d()     // Catch: all -> 0x0058
                r3.g1(r2)     // Catch: all -> 0x0058
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0058
            L_0x0054:
                kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r1)
                goto L_0x005f
            L_0x0058:
                r2 = move-exception
                throw r2     // Catch: all -> 0x005a
            L_0x005a:
                r0 = move-exception
                kotlin.jdk7.AutoCloseableKt.closeFinally(r3, r2)
                throw r0
            L_0x005f:
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vf.g.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: AIRepairVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairVM$onCreate$2", f = "AIRepairVM.kt", i = {}, l = {CloudHttpStatusCode.HTTP_DATA_ERROR}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ vf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(vf vfVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = vfVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                xpa xpa = this.this$0.c;
                if (xpa != null) {
                    han.e(xpa, "PreviewVM/IsTouchable", Boxing.boxBoolean(false));
                }
                xpa xpa2 = this.this$0.c;
                if (xpa2 != null) {
                    han.e(xpa2, "PreviewVM/IsScrollable", Boxing.boxBoolean(false));
                }
                this.label = 1;
                if (DelayKt.delay(300, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vf.q(this.this$0);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ vf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(vf vfVar) {
            super(1);
            this.this$0 = vfVar;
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
            kg8.e("AIRepairVM", "[onEffectUsageChanged] effectUsage is " + d4a, null);
            lf lfVar = this.this$0.m;
            if (!Intrinsics.areEqual(lfVar.b, d4a)) {
                boolean areEqual = Intrinsics.areEqual(d4a != null ? d4a.c() : null, AvEffect.j.f14110a);
                lf.a aVar = lfVar.f6735a;
                if (!areEqual) {
                    if (!Intrinsics.areEqual(d4a != null ? d4a.c() : null, AvEffect.k.f14112a)) {
                        d4a d4a2 = lfVar.b;
                        if (d4a2 != null) {
                            d4a2.h("key_response_result", aVar);
                        }
                        lfVar.b = null;
                        return;
                    }
                }
                d4a d4a3 = lfVar.b;
                if (d4a3 != null) {
                    d4a3.h("key_response_result", aVar);
                }
                lfVar.b = d4a;
                d4a.e("key_response_result", aVar);
            }
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11226a;

        public n(vf vfVar) {
            this.f11226a = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            if (bool.booleanValue()) {
                vf vfVar = this.f11226a;
                vf.w(vfVar, new jg(vfVar), 1);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vf(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        lf lfVar = new lf();
        lfVar.c = new Function1<mf, Unit>(this) { // from class: com.oplus.aiunit.vision.vf.k
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(mf mfVar) {
                invoke(mfVar);
                return Unit.INSTANCE;
            }

            public final void invoke(mf mfVar) {
                vf vfVar = (vf) this.receiver;
                vfVar.getClass();
                kg8.e("AIRepairVM", "[onRepairEnd] result:" + mfVar, null);
                fw4.a(vfVar, new ag(vfVar, mfVar));
            }
        };
        this.m = lfVar;
    }

    public static final void o(vf vfVar) {
        kg8.e("AIRepairVM", "[cancelRepair] type:" + vfVar.r(), null);
        uf ufVar = vfVar.w;
        if (ufVar != null) {
            sf.d(ufVar, false);
        }
        y(vfVar, AIRepairState.CANCEL);
        yde yde = vfVar.j;
        if (yde != null) {
            vfVar.a(yde, true);
        }
    }

    public static final void p(vf vfVar) {
        xpa xpa = vfVar.c;
        if (xpa != null) {
            han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
        }
    }

    public static final void q(vf vfVar) {
        qlc qlc;
        xpa xpa = vfVar.c;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        vfVar.l = qlc;
        fg fgVar = new fg(vfVar);
        if (bq4.g("ai_repair_banned_time", 0) > System.currentTimeMillis()) {
            kg8.i("AIRepairVM", wf.INSTANCE, 2);
            qlc qlc2 = vfVar.l;
            if (qlc2 != null) {
                sf.c(qlc2, vfVar.w, AIEditGalleryError.ERROR_FUNCTION_BANNED);
            }
            y(vfVar, AIRepairState.ERROR_REPAIR_BAN);
            return;
        }
        fgVar.invoke();
    }

    public static void w(vf vfVar, jg jgVar, int i2) {
        Function0 function0 = jgVar;
        if ((i2 & 2) != 0) {
            function0 = gg.INSTANCE;
        }
        vfVar.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(vfVar, Dispatchers.getIO(), null, new hg(0, vfVar, function0, null), 2, null);
    }

    public static /* synthetic */ void y(vf vfVar, AIRepairState aIRepairState) {
        vfVar.x(aIRepairState, MapsKt.emptyMap());
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        boolean z = false;
        this.v = false;
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = han.g(xpa, "AIRepairVM/RepairStatus", "AIRepairSection");
            this.g = han.g(xpa, "AIRepairVM/IntroductionViewData", "AIRepairSection");
            xpa.o("AIRepairVM/FocusChanged", this.p);
            xpa.o("AIRepairVM/Cancel", this.o);
            xpa.o("AIRepairVM/EffectEnd", this.q);
            xpa.o("AIRepairVM/clickIntroduction", this.u);
            xpa.o("AIRepairVM/introductionClick", this.t);
            han.l(xpa, "OperatingVM/EffectUsage", this.n);
        }
        jc r = r();
        gc gcVar = null;
        if (r == null) {
            kg8.o("AIRepairVM", "[showIntroductionIfNeed] can't show because can't get template", null);
        } else {
            z = bq4.e(r.d(), true, 4);
            if (z) {
                u();
            }
        }
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new i(this, null), 2, null);
        }
        w(this, null, 3);
        jc r2 = r();
        if (r2 != null) {
            gcVar = r2.c(this.f9810a.getApplication());
        }
        this.h = gcVar;
        if (gcVar != null) {
            gcVar.c(new dg(this), new eg(this));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.o(xpa, "AIRepairVM/RepairStatus", "AIRepairSection", this.f);
            han.o(xpa, "AIRepairVM/IntroductionViewData", "AIRepairSection", this.g);
            xpa.b("AIRepairVM/FocusChanged", this.p);
            xpa.b("AIRepairVM/Cancel", this.o);
            xpa.b("AIRepairVM/EffectEnd", this.q);
            xpa.b("AIRepairVM/clickIntroduction", this.t);
            xpa.b("AIRepairVM/introductionClick", this.u);
            xpa.h("OperatingVM/EffectUsage", this.n);
        }
        lf lfVar = this.m;
        lfVar.c = null;
        d4a d4a = lfVar.b;
        if (d4a != null) {
            d4a.h("key_response_result", lfVar.f6735a);
        }
        lfVar.b = null;
        v1a v1a = this.h;
        if (v1a != null) {
            v1a.b();
        }
        z(true);
        this.v = true;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.r);
            xpa.b("OperatingAction/Cancel", this.s);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.r);
            xpa.o("OperatingAction/Cancel", this.s);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0090, code lost:
        if (r0.intValue() != r2) goto L_0x0093;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.jc r() {
        /*
            r6 = this;
            com.oplus.aiunit.vision.e9a r0 = r6.h()
            r1 = 0
            if (r0 == 0) goto L_0x0010
            int r0 = r0.e()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_ai_deblur
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x0018
            goto L_0x001f
        L_0x0018:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x001f
            goto L_0x002a
        L_0x001f:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deblur
            if (r0 != 0) goto L_0x0024
            goto L_0x002c
        L_0x0024:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x002c
        L_0x002a:
            r2 = r4
            goto L_0x002d
        L_0x002c:
            r2 = r3
        L_0x002d:
            if (r2 == 0) goto L_0x0036
            com.oplus.aiunit.vision.f9 r1 = new com.oplus.aiunit.vision.f9
            r1.<init>()
            goto L_0x00c1
        L_0x0036:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_ai_dereflection
            if (r0 != 0) goto L_0x003b
            goto L_0x0042
        L_0x003b:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x0042
            goto L_0x004d
        L_0x0042:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_dereflection
            if (r0 != 0) goto L_0x0047
            goto L_0x004f
        L_0x0047:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x004f
        L_0x004d:
            r2 = r4
            goto L_0x0050
        L_0x004f:
            r2 = r3
        L_0x0050:
            if (r2 == 0) goto L_0x0059
            com.oplus.aiunit.vision.r9 r1 = new com.oplus.aiunit.vision.r9
            r1.<init>()
            goto L_0x00c1
        L_0x0059:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_ai_deglare
            if (r0 != 0) goto L_0x005e
            goto L_0x0065
        L_0x005e:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x0065
            goto L_0x0070
        L_0x0065:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deglare
            if (r0 != 0) goto L_0x006a
            goto L_0x0072
        L_0x006a:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x0072
        L_0x0070:
            r2 = r4
            goto L_0x0073
        L_0x0072:
            r2 = r3
        L_0x0073:
            if (r2 == 0) goto L_0x007b
            com.oplus.aiunit.vision.n9 r1 = new com.oplus.aiunit.vision.n9
            r1.<init>()
            goto L_0x00c1
        L_0x007b:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_ai_defog
            if (r0 != 0) goto L_0x0080
            goto L_0x0087
        L_0x0080:
            int r5 = r0.intValue()
            if (r5 != r2) goto L_0x0087
            goto L_0x0092
        L_0x0087:
            int r2 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_defog
            if (r0 != 0) goto L_0x008c
            goto L_0x0093
        L_0x008c:
            int r0 = r0.intValue()
            if (r0 != r2) goto L_0x0093
        L_0x0092:
            r3 = r4
        L_0x0093:
            if (r3 == 0) goto L_0x009b
            com.oplus.aiunit.vision.i9 r1 = new com.oplus.aiunit.vision.i9
            r1.<init>()
            goto L_0x00c1
        L_0x009b:
            com.oplus.aiunit.vision.e9a r0 = r6.h()
            if (r0 == 0) goto L_0x00ac
            int r0 = r0.f()
            android.app.Application r6 = r6.d
            java.lang.String r6 = r6.getString(r0)
            goto L_0x00ad
        L_0x00ac:
            r6 = r1
        L_0x00ad:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[template] error strategy:"
            r0.<init>(r2)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "AIRepairVM"
            r2 = 3
            com.oplus.aiunit.vision.kg8.l(r0, r2, r6, r1)
        L_0x00c1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vf.r():com.oplus.aiunit.vision.jc");
    }

    public final void t(int i2) {
        xf6 xf6 = new xf6(null, this.f9810a.getApplication().getResources().getString(i2), null, null, null, false, Integer.valueOf(R$string.common_ok), null, null, null, new l(this), 8059);
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", xf6);
        }
    }

    public final void u() {
        List<AIRepairIntroductionDialog> h2;
        k8i<List<AIRepairIntroductionDialog>> k8i;
        jc r = r();
        if (r != null && (h2 = r.h()) != null && (k8i = this.g) != null) {
            k8i.a(h2);
        }
    }

    public final void v(int i2) {
        String string = this.f9810a.getApplication().getString(i2);
        int i3 = R$string.common_quit;
        int i4 = R$string.common_retry;
        xf6 xf6 = new xf6(null, string, null, null, null, false, Integer.valueOf(i4), Integer.valueOf(i3), null, null, new m(this), 7803);
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", xf6);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState r23, java.util.Map<java.lang.String, ? extends java.lang.Object> r24) {
        /*
        // Method dump skipped, instructions count: 456
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vf.x(com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState, java.util.Map):void");
    }

    public final void z(boolean z) {
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "PreviewVM/IsTouchable", Boolean.valueOf(z));
        }
        if (xpa != null) {
            han.e(xpa, "PreviewVM/IsScrollable", Boolean.valueOf(z));
        }
        if (z) {
            this.k = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new bg(this, null), 2, null);
        } else {
            m(false, false, false);
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class l implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11224a;

        public l(vf vfVar) {
            this.f11224a = vfVar;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            vf.p(this.f11224a);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class m implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vf f11225a;

        public m(vf vfVar) {
            this.f11225a = vfVar;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            vf.p(this.f11225a);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            vf.q(this.f11225a);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }
}
