package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.d4a;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdVmAction;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.tbluniformeditor.plugins.aihd.function.Constant;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AihdVM.kt */
@SourceDebugExtension({"SMAP\nAihdVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/AihdVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
/* loaded from: classes10.dex */
public final class hb0 extends s96 {
    public d4a f;
    public final k8i<Bitmap> g;
    public com.oplus.gallery.framework.abilities.editing.sink.a h;
    public final k8i<eb0> i;
    public final k8i<AihdStatus> j;
    public ma0 k;
    public boolean l;
    public z90 m;
    public final gmd<Unit> p;
    public final gmd<Unit> q;
    public final a t;
    public final f w;
    public final c n = new c(this);
    public final Lazy o = LazyKt.lazy(e.INSTANCE);
    public final d r = new d(this);
    public final b s = new b(this);
    public final h u = new h(this);
    public final gb0 v = new gb0(this);

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ub0, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hb0 f4991a;

        /* compiled from: AihdVM.kt */
        /* renamed from: com.oplus.aiunit.vision.hb0$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0232a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4992a;

            static {
                int[] iArr = new int[AihdVmAction.values().length];
                try {
                    iArr[AihdVmAction.EXECUTE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AihdVmAction.CANCEL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AihdVmAction.RESET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f4992a = iArr;
            }
        }

        public a(hb0 hb0) {
            this.f4991a = hb0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ub0 ub0) {
            ub0 ub02 = ub0;
            Intrinsics.checkNotNullParameter(ub02, BusinessConstants.PARAM_ARG);
            int i = C0232a.f4992a[ub02.f10730a.ordinal()];
            hb0 hb0 = this.f4991a;
            if (i == 1) {
                hb0.l = false;
                kb0 kb0 = new kb0(hb0);
                long currentTimeMillis = System.currentTimeMillis();
                xpa xpa = hb0.c;
                if (xpa != null) {
                    han.j(xpa, "PreviewVM/PreviewLoaded", new mb0(hb0, kb0, currentTimeMillis));
                }
            } else if (i == 2) {
                hb0.getClass();
                kg8.c("AihdVM", 3, jb0.INSTANCE);
                ma0 ma0 = hb0.k;
                if (ma0 != null) {
                    hb0.a(ma0, false);
                }
            } else if (i == 3) {
                hb0.o(hb0, AihdStatus.STATUS_IDLE);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<lj1, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hb0 f4993a;

        public b(hb0 hb0) {
            this.f4993a = hb0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(lj1 lj1) {
            AihdStatus aihdStatus;
            lj1 lj12 = lj1;
            Intrinsics.checkNotNullParameter(lj12, BusinessConstants.PARAM_ARG);
            xpa xpa = this.f4993a.c;
            if (xpa != null) {
                aihdStatus = (AihdStatus) han.b(xpa, "AihdVM/Status");
            } else {
                aihdStatus = null;
            }
            if (aihdStatus == AihdStatus.STATUS_IDLE) {
                kg8.c("AihdVM", 3, ib0.INSTANCE);
            } else {
                lj12.a();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hb0 f4994a;

        public c(hb0 hb0) {
            this.f4994a = hb0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.c("AihdVM", 3, lb0.INSTANCE);
            cb0.a(1, 0, 0, 0L, this.f4994a.m);
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hb0 f4995a;

        public d(hb0 hb0) {
            this.f4995a = hb0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            AihdStatus aihdStatus;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            hb0 hb0 = this.f4995a;
            xpa xpa = hb0.c;
            AihdStatus aihdStatus2 = null;
            if (xpa != null) {
                aihdStatus = (AihdStatus) han.b(xpa, "AihdVM/Status");
            } else {
                aihdStatus = null;
            }
            if (aihdStatus == AihdStatus.STATUS_IDLE) {
                kg8.c("AihdVM", 3, pb0.INSTANCE);
            } else {
                kg8.c("AihdVM", 3, qb0.INSTANCE);
                hb0.l = true;
                xpa xpa2 = hb0.c;
                if (xpa2 != null) {
                    aihdStatus2 = (AihdStatus) han.b(xpa2, "AihdVM/Status");
                }
                if (aihdStatus2 != AihdStatus.STATUS_SUCCESS) {
                    k8i<eb0> k8i = hb0.i;
                    if (k8i != null) {
                        k8i.a(new eb0(AihdStatus.STATUS_CANCEL, null, null, null, 0, null, 125));
                    }
                    hb0.o(hb0, AihdStatus.STATUS_CANCEL);
                    kg8.c("AihdVM", 3, jb0.INSTANCE);
                    ma0 ma0 = hb0.k;
                    if (ma0 != null) {
                        hb0.a(ma0, false);
                    }
                }
                cb0.a(0, 0, 0, 0L, hb0.m);
                ie72.a(false, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ hb0 this$0;

        /* compiled from: AihdVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ d4a $effectUsage;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d4a d4a) {
                super(0);
                this.$effectUsage = d4a;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onEffectUsageChanged] effectUsage is " + this.$effectUsage;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(hb0 hb0) {
            super(1);
            this.this$0 = hb0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Intrinsics.checkNotNullParameter(d4a, "effectUsage");
            kg8.c("AihdVM", 3, new a(d4a));
            if (Intrinsics.areEqual(d4a.c(), AvEffect.m.f14115a)) {
                hb0 hb0 = this.this$0;
                d4a d4a2 = hb0.f;
                if (d4a2 != null) {
                    d4a2.h(Constant.AIHD_RESPONSE_RESULT, hb0.u);
                }
                d4a d4a3 = hb0.f;
                if (d4a3 != null) {
                    d4a3.h(Constant.AIHD_PROGRESS, hb0.v);
                }
                hb0.f = null;
                hb0 hb02 = this.this$0;
                hb02.f = d4a;
                d4a.e(Constant.AIHD_RESPONSE_RESULT, hb02.u);
                d4a.e(Constant.AIHD_PROGRESS, this.this$0.v);
                return;
            }
            hb0 hb03 = this.this$0;
            d4a d4a4 = hb03.f;
            if (d4a4 != null) {
                d4a4.h(Constant.AIHD_RESPONSE_RESULT, hb03.u);
            }
            d4a d4a5 = hb03.f;
            if (d4a5 != null) {
                d4a5.h(Constant.AIHD_PROGRESS, hb03.v);
            }
            hb03.f = null;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$progress = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[progressObserver] progress:" + this.$progress;
        }
    }

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class h implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hb0 f4996a;

        public h(hb0 hb0) {
            this.f4996a = hb0;
        }

        @Override // com.oplus.aiunit.vision.d4a.a
        public final void a(Object obj, String str) {
            Map map;
            ma0 ma0;
            Intrinsics.checkNotNullParameter(str, "key");
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                kg8.o("AihdVM", "[resultObserver] value is invalid:" + obj, null);
                return;
            }
            Object obj2 = map.get(Constant.AIHD_RESULT_CODE);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj2).intValue();
            kg8.c("AihdVM", 3, new rb0(intValue));
            hb0 hb0 = this.f4996a;
            if (intValue == 0) {
                ma0 ma02 = hb0.k;
                if (ma02 != null) {
                    s96.g(hb0, ma02, OperatingType.ONLY_RECORD, false, null, 12);
                }
                AihdStatus aihdStatus = AihdStatus.STATUS_SUCCESS;
                hb0.o(hb0, aihdStatus);
                k8i<eb0> k8i = hb0.i;
                if (k8i != null) {
                    k8i.a(new eb0(aihdStatus, null, null, null, 0, hb0.m, 61));
                }
            } else if (!hb0.l) {
                if (!(intValue == 9 || (ma0 = hb0.k) == null)) {
                    s96.l(hb0, ma0, true, 4);
                }
                Object obj3 = map.get(Constant.AIHD_REFUSE_TYPE);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) obj3).intValue();
                Object obj4 = map.get(Constant.AIHD_RESULT_MSG);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj4;
                k8i<eb0> k8i2 = hb0.i;
                if (k8i2 != null) {
                    k8i2.a(new eb0(AihdStatus.STATUS_FAIL, Integer.valueOf(intValue), Integer.valueOf(intValue2), str2, 0, hb0.m, 33));
                }
                hb0.o(hb0, AihdStatus.STATUS_FAIL);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hb0(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        AihdStatus aihdStatus = AihdStatus.STATUS_IDLE;
        a aVar = new a(this);
        this.t = aVar;
        f fVar = new f(this);
        this.w = fVar;
        xpa xpa = this.c;
        if (xpa != null) {
            this.j = xpa.j(aihdStatus, "AihdVM/Status");
            xpa.o("AihdVM/VmBean", aVar);
            this.i = xpa.j(null, "AihdVM/UiBean");
            this.g = xpa.j(null, "AihdVM/EffectBitmap");
            this.p = han.k(xpa, "PreviewVM/IsTouchable");
            this.q = han.k(xpa, "PreviewVM/IsScrollable");
            han.l(xpa, "OperatingVM/EffectUsage", fVar);
        }
    }

    public static final void o(hb0 hb0, AihdStatus aihdStatus) {
        boolean z;
        bge bge;
        boolean z2;
        boolean z3;
        boolean z4;
        k8i<AihdStatus> k8i = hb0.j;
        if (k8i != null) {
            k8i.a(aihdStatus);
        }
        Intrinsics.checkNotNullParameter(aihdStatus, "<this>");
        int[] iArr = xa0.f12027a;
        int i = iArr[aihdStatus.ordinal()];
        if (i == 1 || i == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean z5 = !z;
        gmd<Unit> gmd = hb0.p;
        if (gmd != null) {
            gmd.a(Boolean.valueOf(z5));
        }
        gmd<Unit> gmd2 = hb0.q;
        if (gmd2 != null) {
            gmd2.a(Boolean.valueOf(z5));
        }
        kg8.c("AihdVM", 3, new tb0(aihdStatus));
        xpa xpa = hb0.c;
        if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
            kg8.o("EditingSubVM", "[updateTitleBarEnableState] can't update because can't find OperatingViewState", null);
            return;
        }
        if (aihdStatus == AihdStatus.STATUS_SUCCESS) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (aihdStatus == AihdStatus.STATUS_IDLE) {
            z3 = true;
        } else {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(aihdStatus, "<this>");
        int i2 = iArr[aihdStatus.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            z4 = true;
        } else {
            z4 = false;
        }
        han.e(xpa, "OperatingVM/OperatingViewState", bge.a(bge, l22.h(bge.f2357a, z2, false), 0, 0, 0, l22.g(bge.e, !z3, true), 0, l22.g(bge.g, !z4, true), 0, 0, 0, 0, 0, 0, 0, 0, 0, 65454));
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.p(xpa, "AihdVM/Status", this.j);
            k8i<eb0> k8i = this.i;
            han.p(xpa, "AihdVM/UiBean", k8i);
            han.p(xpa, "AihdVM/EffectBitmap", k8i);
            xpa.b("AihdVM/VmBean", this.t);
            han.s(xpa, "PreviewVM/IsTouchable", this.p);
            han.s(xpa, "PreviewVM/IsScrollable", this.q);
            xpa.h("OperatingVM/EffectUsage", this.w);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.n);
            xpa.b("OperatingAction/Cancel", this.r);
            xpa.b("OperatingAction/BackKey", this.s);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.n);
            xpa.o("OperatingAction/Cancel", this.r);
            xpa.o("OperatingAction/BackKey", this.s);
        }
    }
}
