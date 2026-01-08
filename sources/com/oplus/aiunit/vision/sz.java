package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.vision.lga;
import com.oplus.aiunit.vision.nz;
import com.oplus.aiunit.vision.zz7;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionErrorType;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.track.AiCompositionGalleryError;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.transform.Ratio;
import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.aicomposition.Constant;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AiCompositionVM.kt */
@SourceDebugExtension({"SMAP\nAiCompositionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,871:1\n1#2:872\n*E\n"})
/* loaded from: classes10.dex */
public final class sz extends s96 {
    public gc F;
    public qlc f;
    public Job g;
    public final px l;
    public cz m;
    public k8i<Bitmap> n;
    public k8i<List<AiCompositionProgressStage>> o;
    public k8i<cz> p;
    public k8i<Boolean> q;
    public k8i<List<zz7.b>> s;
    public final d08 t;
    public final p h = new p(this);
    public final n i = new n(this);
    public final o j = new o(this);
    public final f k = new f(this);
    public final Lazy r = LazyKt.lazy(new i(this));
    public final a u = new a(this);
    public final m v = new m(this);
    public final e w = new e(this);
    public final k x = new k(this);
    public final g y = new g(this);
    public final q z = new q(this);
    public final c A = new c(this);
    public final b B = new b(this);
    public final d C = new d();
    public final h D = new h(this);
    public final ArrayList E = new ArrayList();
    public final r G = new r(this);

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10139a;

        public a(sz szVar) {
            this.f10139a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            sz szVar = this.f10139a;
            if (booleanValue) {
                szVar.getClass();
                kg8.b("AiCompositionVM", 5, "registerActionTopics");
                xpa xpa = szVar.c;
                if (xpa != null) {
                    xpa.o("OperatingAction/Confirm", szVar.w);
                    xpa.o("OperatingAction/Cancel", szVar.A);
                }
            } else {
                szVar.getClass();
                kg8.b("AiCompositionVM", 5, "unregisterActionTopics");
                xpa xpa2 = szVar.c;
                if (xpa2 != null) {
                    xpa2.b("OperatingAction/Confirm", szVar.w);
                    xpa2.b("OperatingAction/Cancel", szVar.A);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Unit, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10140a;

        public b(sz szVar) {
            this.f10140a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, BusinessConstants.PARAM_ARG);
            kg8.c("AiCompositionVM", 3, tz.INSTANCE);
            sz.o(this.f10140a);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10141a;

        public c(sz szVar) {
            this.f10141a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.c("AiCompositionVM", 3, uz.INSTANCE);
            sz szVar = this.f10141a;
            px pxVar = szVar.l;
            vz vzVar = new vz(ie72, szVar);
            pxVar.getClass();
            Intrinsics.checkNotNullParameter(vzVar, "onTextureUpdated");
            kg8.c("AiCompositionProxy", 3, sx.INSTANCE);
            sy syVar = pxVar.z;
            if (syVar != null) {
                pxVar.z = null;
                pxVar.b.b(syVar, false);
            }
            pxVar.i = true;
            ty tyVar = pxVar.t;
            d4a d4a = tyVar.b;
            if (d4a != null) {
                d4a.h(Constant.AI_COMPOSITION_KEY_RESPONSE_RESULT, tyVar.f10571a);
            }
            tyVar.b = null;
            pxVar.c();
            if (pxVar.f()) {
                pxVar.h.a(vzVar);
            } else {
                vzVar.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<Unit, Unit> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, BusinessConstants.PARAM_ARG);
            kg8.c("AiCompositionVM", 3, zz.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10142a;

        public e(sz szVar) {
            this.f10142a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.b("AiCompositionVM", 3, "confirmRep");
            this.f10142a.r(ie72);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<cz, Unit> {
        final /* synthetic */ sz this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(sz szVar) {
            super(1);
            this.this$0 = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cz czVar) {
            invoke(czVar);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
            if (r3 > 0) goto L_0x0070;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.cz r6) {
            /*
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "helper.resultListener. "
                r0.<init>(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "AiCompositionVM"
                r2 = 3
                com.oplus.aiunit.vision.kg8.b(r1, r2, r0)
                com.oplus.aiunit.vision.sz r5 = r5.this$0
                r5.m = r6
                r5.getClass()
                com.oplus.aiunit.vision.d00 r0 = new com.oplus.aiunit.vision.d00
                r0.<init>(r6, r5)
                com.oplus.aiunit.vision.fw4.a(r5, r0)
                r0 = 0
                if (r6 == 0) goto L_0x0080
                boolean r3 = com.oplus.aiunit.vision.s58.G(r6)
                if (r3 == 0) goto L_0x003c
                float r5 = r6.f
                int r5 = (int) r5
                com.oplus.aiunit.vision.epc.h = r5
                float r5 = r6.g
                int r5 = (int) r5
                com.oplus.aiunit.vision.epc.i = r5
                float r5 = r6.e
                int r5 = (int) r5
                com.oplus.aiunit.vision.epc.j = r5
                goto L_0x007e
            L_0x003c:
                com.oplus.aiunit.vision.e00 r3 = com.oplus.aiunit.vision.e00.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r3)
                com.oplus.aiunit.vision.qlc r5 = r5.f
                if (r5 == 0) goto L_0x0077
                java.lang.String r0 = "mediaItem"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "result"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = r6.c
                if (r0 != 0) goto L_0x0055
                java.lang.String r0 = ""
            L_0x0055:
                int r3 = r6.f3050a
                int r6 = r6.b
                if (r6 <= 0) goto L_0x0062
                com.oplus.gallery.photoeditor.track.EditExceptionType r4 = com.oplus.gallery.photoeditor.track.EditExceptionType.CLOUD_EXCEPTION
                int r4 = r4.ordinal()
                goto L_0x006a
            L_0x0062:
                if (r3 <= 0) goto L_0x0075
                com.oplus.gallery.photoeditor.track.EditExceptionType r4 = com.oplus.gallery.photoeditor.track.EditExceptionType.AIUNIT_EXCEPTION
                int r4 = r4.ordinal()
            L_0x006a:
                if (r6 <= 0) goto L_0x006e
                r3 = r6
                goto L_0x0070
            L_0x006e:
                if (r3 <= 0) goto L_0x0075
            L_0x0070:
                int r6 = com.oplus.gallery.photoeditor.R$id.strategy_ai_composition
                com.oplus.aiunit.vision.sh6.a(r4, r3, r0, r6, r5)
            L_0x0075:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
            L_0x0077:
                if (r0 != 0) goto L_0x007e
                com.oplus.aiunit.vision.f00 r5 = com.oplus.aiunit.vision.f00.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r5)
            L_0x007e:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
            L_0x0080:
                if (r0 != 0) goto L_0x0087
                com.oplus.aiunit.vision.g00 r5 = com.oplus.aiunit.vision.g00.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r5)
            L_0x0087:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sz.f.invoke(com.oplus.aiunit.vision.cz):void");
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<Unit, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10143a;

        public g(sz szVar) {
            this.f10143a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, BusinessConstants.PARAM_ARG);
            this.f10143a.m(true, true, true);
            if (((Boolean) this.f10143a.r.getValue()).booleanValue()) {
                px pxVar = this.f10143a.l;
                pxVar.getClass();
                kg8.c("AiCompositionProxy", 3, new hy(pxVar));
                Bitmap bitmap = pxVar.r;
                if (bitmap != null) {
                    le1 le1 = pxVar.e;
                    le1.getClass();
                    Intrinsics.checkNotNullParameter(bitmap, "requestAutoAdjust");
                    te1 te1 = new te1(le1);
                    synchronized (le1) {
                        Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
                        if (le1.m != null) {
                            le1.b();
                        }
                        le1.c(bitmap);
                        long currentTimeMillis = System.currentTimeMillis();
                        d4a a2 = le1.a();
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ie1 ie1 = new ie1(objectRef, le1);
                        if (a2 != null) {
                            kg8.c("AiCompositionProxy.Adjustment", 3, new ue1(a2));
                            a2.e(Const.KEY_ADJUSTMENT_AUTO, ie1);
                            a2.g(new ve1(a2, ie1, te1, objectRef, le1, currentTimeMillis));
                        }
                    }
                }
            }
            long j = epc.f;
            kg8 kg8 = kg8.f6299a;
            epc.g = System.currentTimeMillis() - j;
            kg8.c("AiCompositionVM", 3, a00.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10144a;

        public h(sz szVar) {
            this.f10144a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            int i;
            int intValue = num.intValue();
            sz szVar = this.f10144a;
            if (!((Boolean) szVar.r.getValue()).booleanValue() || intValue <= 0) {
                i = intValue;
            } else {
                i = intValue - 1;
            }
            kg8.c("AiCompositionVM", 3, new b00(intValue, i));
            Job job = szVar.g;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            sz szVar2 = this.f10144a;
            szVar2.g = BuildersKt__Builders_commonKt.launch$default(szVar2, tfj.i(Dispatchers.INSTANCE), null, new c00(szVar, i, intValue, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        final /* synthetic */ sz this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(sz szVar) {
            super(0);
            this.this$0 = szVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool;
            xpa xpa = this.this$0.c;
            return Boolean.valueOf((xpa == null || (bool = (Boolean) han.b(xpa, "AiCompositionVM/IsSupportAutoAdjust")) == null) ? false : bool.booleanValue());
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ ie7 $arg;
        final /* synthetic */ sz this$0;

        /* compiled from: AiCompositionVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onConfirmExit, pushStack->exitPage";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ie7 ie7, sz szVar) {
            super(0);
            this.$arg = ie7;
            this.this$0 = szVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AiCompositionVM", 3, a.INSTANCE);
            ie7 ie7 = this.$arg;
            if (ie7 != null) {
                ie7.a(true, true);
            }
            if (!rz.f9698a) {
                sz.q(this.this$0, 1);
            } else {
                sz.q(this.this$0, 3);
            }
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class k implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10145a;

        public k(sz szVar) {
            this.f10145a = szVar;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            kg8.b("AiCompositionVM", 3, "onSaveRep");
            this.f10145a.r(null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class l implements lga {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10146a;

        public l(sz szVar) {
            this.f10146a = szVar;
        }

        @Override // com.oplus.aiunit.vision.lga
        public final void a(yde yde, OperatingType operatingType, boolean z, Function1<? super d4a, Unit> function1) {
            Intrinsics.checkNotNullParameter(yde, "record");
            Intrinsics.checkNotNullParameter(operatingType, "operatingType");
            kg8.b("AiCompositionVM", 3, "emitRecord, " + yde.e() + ", " + operatingType);
            this.f10146a.f(yde, operatingType, z, function1);
        }

        @Override // com.oplus.aiunit.vision.lga
        public final void b(sy syVar, boolean z) {
            Intrinsics.checkNotNullParameter(syVar, "record");
            kg8.b("AiCompositionVM", 3, "cancelEffect.  " + syVar.e() + ", " + z);
            this.f10146a.a(syVar, z);
        }

        @Override // com.oplus.aiunit.vision.lga
        public final void c(yde yde, boolean z) {
            Intrinsics.checkNotNullParameter(yde, "record");
            kg8.b("AiCompositionVM", 3, "cancelEffectAndPopRecord.  " + yde.e() + ", " + z);
            sz szVar = this.f10146a;
            szVar.getClass();
            Intrinsics.checkNotNullParameter(yde, "record");
            xpa xpa = szVar.c;
            if (xpa != null) {
                han.e(xpa, "OperatingVM/CancelEffectAndRecord", yde, Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class m implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10147a;

        public m(sz szVar) {
            this.f10147a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x0090 A[EDGE_INSN: B:47:0x0090->B:18:0x0090 ?: BREAK  , SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.graphics.Rect a(java.lang.Object[] r12) {
            /*
            // Method dump skipped, instructions count: 282
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sz.m.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<List<? extends AiCompositionProgressStage>, Unit> {
        final /* synthetic */ sz this$0;

        /* compiled from: AiCompositionVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ List<AiCompositionProgressStage> $stages;
            final /* synthetic */ sz this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<? extends AiCompositionProgressStage> list, sz szVar) {
                super(0);
                this.$stages = list;
                this.this$0 = szVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "helper.processListener. " + this.$stages + ", isDestroyed=" + this.this$0.e;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(sz szVar) {
            super(1);
            this.this$0 = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AiCompositionProgressStage> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends AiCompositionProgressStage> list) {
            k8i<List<AiCompositionProgressStage>> k8i;
            Intrinsics.checkNotNullParameter(list, "stages");
            kg8.c("AiCompositionVM", 3, new a(list, this.this$0));
            sz szVar = this.this$0;
            if (!szVar.e && (k8i = szVar.o) != null) {
                k8i.a(list);
            }
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function2<Boolean, Bitmap, Unit> {
        final /* synthetic */ sz this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(sz szVar) {
            super(2);
            this.this$0 = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap) {
            invoke(bool.booleanValue(), bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "deParametricBitmap");
            kg8.b("AiCompositionVM", 3, "helper.bitmapListener. operatingStackTopBitmap == deParametricBitmap ?= " + z + ", ");
            xk4.a(bitmap);
            k8i<Bitmap> k8i = this.this$0.n;
            if (k8i != null) {
                k8i.a(bitmap);
            }
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ sz this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(sz szVar) {
            super(0);
            this.this$0 = szVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("AiCompositionVM", 3, "helper.startListener.");
            this.this$0.m(false, false, false);
        }
    }

    /* compiled from: AiCompositionVM.kt */
    @SourceDebugExtension({"SMAP\nAiCompositionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM$transformHelper$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,871:1\n46#2,3:872\n*S KotlinDebug\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM$transformHelper$1\n*L\n350#1:872,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class q {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10148a;

        public q(sz szVar) {
            this.f10148a = szVar;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sz f10149a;

        public r(sz szVar) {
            this.f10149a = szVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            if (bool.booleanValue()) {
                sz szVar = this.f10149a;
                sz.t(szVar, new t00(szVar), 1);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sz(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        l lVar = new l(this);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(lVar, "operatingStackOperator");
        this.l = new px(editingVM, lVar);
        this.t = new d08(editingVM);
    }

    public static final void o(sz szVar) {
        qlc qlc;
        if (szVar.e) {
            kg8.b("AiCompositionVM", 3, "checkAndExecute, pass cause cur view destroyed");
            return;
        }
        xpa xpa = szVar.c;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        szVar.f = qlc;
        yz yzVar = new yz(szVar);
        boolean z = false;
        if (bq4.f("ai_composition_detect_state", 0) == 12) {
            z = true;
        }
        if (z) {
            yzVar.invoke((yz) Boolean.FALSE, (Boolean) AiCompositionErrorType.COMPOSITION_OFFLINE);
            qlc qlc2 = szVar.f;
            if (qlc2 != null) {
                Intrinsics.checkNotNullParameter(qlc2, "mediaItem");
                int ordinal = EditExceptionType.PHOTO_EXCEPTION.ordinal();
                AiCompositionGalleryError aiCompositionGalleryError = AiCompositionGalleryError.ERROR_ALGORITHM_OFFLINE;
                sh6.a(ordinal, aiCompositionGalleryError.getCode(), aiCompositionGalleryError.getMsg(), R$id.strategy_ai_composition, qlc2);
            }
            kg8.c("AiCompositionVM", 3, wz.INSTANCE);
        } else if (bq4.g("ai_composition_banned_time", 0) > System.currentTimeMillis()) {
            yzVar.invoke((yz) Boolean.FALSE, (Boolean) AiCompositionErrorType.CONTENT_REFUSE_PUNISH);
            qlc qlc3 = szVar.f;
            if (qlc3 != null) {
                Intrinsics.checkNotNullParameter(qlc3, "mediaItem");
                int ordinal2 = EditExceptionType.PHOTO_EXCEPTION.ordinal();
                AiCompositionGalleryError aiCompositionGalleryError2 = AiCompositionGalleryError.ERROR_FUNCTION_BANNED;
                sh6.a(ordinal2, aiCompositionGalleryError2.getCode(), aiCompositionGalleryError2.getMsg(), R$id.strategy_ai_composition, qlc3);
            }
            kg8.c("AiCompositionVM", 3, xz.INSTANCE);
        } else {
            yzVar.invoke((yz) Boolean.TRUE, (Boolean) null);
        }
    }

    public static final void p(sz szVar) {
        xpa xpa = szVar.c;
        if (xpa != null) {
            han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
        }
    }

    public static final void q(sz szVar, int i2) {
        ioa ioa;
        xpa xpa = szVar.c;
        if (!(xpa == null || (ioa = (ioa) han.b(xpa, "PreviewVM/CurrentTexture")) == null)) {
            epc.f3792a = ioa.getWidth();
            epc.b = ioa.getHeight();
        }
        ynm.c(kom.b, "2006025043", "2006025", null, false, new qz(i2), 12);
    }

    public static void t(sz szVar, t00 t00, int i2) {
        Function0 function0 = t00;
        if ((i2 & 2) != 0) {
            function0 = q00.INSTANCE;
        }
        szVar.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(szVar, Dispatchers.getIO(), null, new r00(0, szVar, function0, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.fpa
    public final void G() {
        kg8.b("AiCompositionVM", 3, "onUnbind.");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.fpa
    public final void b() {
        kg8.b("AiCompositionVM", 3, "onBind.");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        gmd<Unit> k2;
        super.onCreate();
        kg8.b("AiCompositionVM", 3, "onCreate. AiCompositionTimeline. Start!");
        epc.f = System.currentTimeMillis();
        gmd<Unit> gmd = null;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("AiCompositionVM/ActionTopics", this.u);
            xpa.o("AiCompositionVM/CompositionOpt", this.C);
            xpa.o("AiCompositionVM/FilterOpt", this.D);
            xpa.o("AiCompositionVM/FocusChanged", this.G);
            xpa.o("PreviewVM/ChangePreviewSize", this.v);
            xpa.o("AiCompositionVM/AlgoRetry", this.B);
            xpa.o("AiCompositionVM/EffectEnd", this.y);
            if (h() instanceof nz.a) {
                xpa.o("OperatingVM/OnSave", this.x);
            }
            this.n = xpa.j(null, "AiCompositionVM/AlgoStart");
            this.o = xpa.j(null, "AiCompositionVM/AlgoProgress");
            this.p = xpa.j(null, "AiCompositionVM/AlgoDone");
            this.s = xpa.j(null, "AiCompositionVM/CompositionRecommendFilterList");
            k8i<Boolean> j2 = xpa.j(null, "AiCompositionVM/IsSupportAutoAdjust");
            j2.a(Boolean.valueOf(!bq4.e("is_product_light", false, 6)));
            this.q = j2;
        }
        t(this, null, 3);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        gc gcVar = new gc(context, new hc(R$string.authorizing_ai_composition_statement, R$string.authorizing_request_network_ai_composition), DetectName.VISION_IMAGE_AI_COMPOSITION);
        this.F = gcVar;
        gcVar.c(new o00(this), new p00(this));
        if (xpa != null) {
            han.j(xpa, "MenuVM/AvEffectInfoList", new j00(this));
        }
        le1 le1 = this.l.e;
        le1.e = null;
        kg8.c("AiCompositionProxy.Adjustment", 3, new pe1(le1));
        if (le1.e == null) {
            le1.d();
            xpa xpa2 = le1.c;
            if (!(xpa2 == null || (k2 = han.k(xpa2, "DetectingVM/DetectByStrategy")) == null)) {
                k2.a(new lg5(R$id.strategy_adjustment, new qe1(le1, null), true));
                gmd = k2;
            }
            le1.d = gmd;
        }
        kg8.c("AiCompositionVM", 3, h00.INSTANCE);
        if (xpa != null) {
            han.j(xpa, "PreviewVM/PreviewLoaded", new i00(this));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        kg8.b("AiCompositionVM", 3, "onDestroy.");
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("AiCompositionVM/ActionTopics", this.u);
            xpa.b("AiCompositionVM/CompositionOpt", this.C);
            xpa.b("AiCompositionVM/FilterOpt", this.D);
            xpa.b("AiCompositionVM/FocusChanged", this.G);
            xpa.b("PreviewVM/ChangePreviewSize", this.v);
            xpa.b("AiCompositionVM/AlgoRetry", this.B);
            xpa.b("AiCompositionVM/EffectEnd", this.y);
            if (h() instanceof nz.a) {
                xpa.b("OperatingVM/OnSave", this.x);
            }
            han.p(xpa, "AiCompositionVM/AlgoStart", this.n);
            han.p(xpa, "AiCompositionVM/AlgoProgress", this.o);
            han.p(xpa, "AiCompositionVM/AlgoDone", this.p);
            han.p(xpa, "AiCompositionVM/IsSupportAutoAdjust", this.q);
            han.p(xpa, "AiCompositionVM/CompositionRecommendFilterList", this.s);
        }
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        px pxVar = this.l;
        pxVar.getClass();
        kg8.c("AiCompositionProxy", 3, iy.INSTANCE);
        Job job2 = pxVar.v;
        if (job2 != null) {
            pxVar.v = null;
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        ty tyVar = pxVar.t;
        d4a d4a = tyVar.b;
        if (d4a != null) {
            d4a.h(Constant.AI_COMPOSITION_KEY_RESPONSE_RESULT, tyVar.f10571a);
        }
        tyVar.b = null;
        le1 le1 = pxVar.e;
        le1.b();
        xpa xpa2 = le1.c;
        if (xpa2 != null) {
            xpa2.h("OperatingVM/EffectUsage", le1.k);
        }
        le1.d();
        pxVar.c();
        gc gcVar = this.F;
        if (gcVar != null) {
            gcVar.b();
        }
        this.t.b.clear();
        m(true, true, true);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        kg8.b("AiCompositionVM", 3, "onPause.");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        kg8.b("AiCompositionVM", 3, "onResume.");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        kg8.b("AiCompositionVM", 3, "onStart.");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        kg8.b("AiCompositionVM", 3, "onStop.");
    }

    public final void r(ie7 ie7) {
        Size size;
        mth mth;
        j jVar;
        boolean z;
        tqm tqm;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        int i2;
        int i3;
        j jVar2 = new j(ie7, this);
        kg8.c("AiCompositionVM", 3, new k00(this));
        cz czVar = this.m;
        if (czVar == null) {
            kg8.s("AiCompositionVM", 3, null, l00.INSTANCE, 4);
            return;
        }
        int x = tgc.x(czVar.e);
        int x2 = tgc.x(czVar.g);
        int x3 = tgc.x(czVar.f);
        sz szVar = this.z.f10148a;
        xpa xpa = szVar.c;
        if (xpa != null) {
            size = (Size) han.b(xpa, "PreviewVM/SurfaceSize");
        } else {
            size = null;
        }
        xpa xpa2 = szVar.c;
        if (xpa2 != null) {
            mth = (mth) han.b(xpa2, "PreviewVM/PreviewAnimationProperties");
        } else {
            mth = null;
        }
        if (mth != null) {
            Matrix matrix = new Matrix();
            matrix.set(mth.c.a());
            RectF rectF = new RectF(mth.g.a());
            RectF rectF2 = mth.h;
            RectF rectF3 = new RectF(rectF2);
            Matrix matrix2 = new Matrix();
            mth.d.a().getTiltTransform().getTransform().invert(matrix2);
            Matrix matrix3 = new Matrix();
            matrix3.set(mth.f7328a.a());
            matrix3.preConcat(matrix2);
            float width = rectF2.width();
            float height = rectF2.height();
            RectF rectF4 = mth.j;
            jVar = jVar2;
            float j2 = oya.j(width, height, rectF4.width(), rectF4.height(), 2);
            Matrix obtain = Matrix.obtain();
            obtain.set(matrix3);
            obtain.scale(j2, j2, j2);
            Intrinsics.checkNotNull(obtain);
            if (x == 0 && x2 == 0 && x3 == 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            List b2 = f3b.b(rectF3);
            List b3 = f3b.b(rectF);
            if (size != null) {
                i2 = size.getWidth();
            } else {
                i2 = 0;
            }
            if (size != null) {
                i3 = size.getHeight();
            } else {
                i3 = 0;
            }
            z2 = false;
            z = true;
            tqm = new tqm(matrix, b3, b2, i2, i3, RotateOrientation.ROTATE_TOP, x, false, Ratio.RATIO_FREE, -x2, -x3, z4, null, obtain, 43136);
        } else {
            jVar = jVar2;
            z2 = false;
            z = true;
            tqm = null;
        }
        if (tqm == null) {
            kg8.s("AiCompositionVM", 3, null, m00.INSTANCE, 4);
            return;
        }
        px pxVar = this.l;
        pxVar.getClass();
        Intrinsics.checkNotNullParameter(tqm, "transformRecord");
        Intrinsics.checkNotNullParameter(czVar, "aiCompositionResult");
        Intrinsics.checkNotNullParameter(jVar, "onTextureUpdated");
        List<? extends yde> list = pxVar.g.e;
        if (list == null || list.isEmpty()) {
            z3 = z2;
        } else {
            z3 = z;
        }
        LinkedList<c08> linkedList = pxVar.f;
        lga lga = pxVar.b;
        if (z3) {
            gv gvVar = pxVar.e.g;
            pxVar.f();
            c08 c08 = (c08) CollectionsKt.lastOrNull((List<? extends Object>) linkedList);
            kg8.c("AiCompositionProxy", 3, my.INSTANCE);
            if (gvVar != null) {
                str = null;
                lga.a.a(lga, gv.o(gvVar, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, true, -1, 11), null, z2, 10);
            } else {
                str = null;
            }
            if (c08 != null) {
                lga.a.a(lga, c08.o(c08, str, z, 8127), OperatingType.RECORD_AND_EFFECT, z2, 8);
            }
            lga.a(tqm, OperatingType.RECORD_AND_EFFECT, z2, new ny(pxVar));
            String valueOf = String.valueOf(System.currentTimeMillis());
            ps7.h();
            sy syVar = new sy(valueOf, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, true, 0, true, true);
            syVar.o(czVar);
            lga.a.a(lga, syVar, OperatingType.ONLY_RECORD, z2, 12);
        } else {
            kg8.c("AiCompositionProxy", 3, oy.INSTANCE);
            for (c08 c082 : CollectionsKt.reversed(linkedList)) {
                lga.c(c082, z2);
            }
            c08 c083 = (c08) CollectionsKt.lastOrNull((List<? extends Object>) linkedList);
            if (c083 != null) {
                lga.a.a(lga, c08.o(c083, null, z, 8127), OperatingType.RECORD_AND_EFFECT, z2, 8);
            }
            lga.a(tqm, OperatingType.RECORD_AND_EFFECT, z2, new py(pxVar));
            String valueOf2 = String.valueOf(System.currentTimeMillis());
            ps7.h();
            sy syVar2 = new sy(valueOf2, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, true, 0, true, true);
            syVar2.o(czVar);
            lga.a.a(lga, syVar2, OperatingType.ONLY_RECORD, z2, 12);
        }
        pxVar.h.a(jVar);
        pxVar.c();
    }
}
