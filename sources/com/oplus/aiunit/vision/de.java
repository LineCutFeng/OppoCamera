package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.wp4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AIGraffitiVM.kt */
@SourceDebugExtension({"SMAP\nAIGraffitiVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,592:1\n1#2:593\n*E\n"})
/* loaded from: classes10.dex */
public final class de extends s96 {
    public final k8i<be> f;
    public final int g;
    public final int h;
    public d4a i;
    public pc j;
    public boolean k;
    public final gmd<Unit> l;
    public final gmd<Unit> m;
    public final k8i<mse> n;
    public final a p;
    public final j q;
    public final com.oplus.gallery.framework.abilities.editing.sink.a x;
    public final Lazy y;
    public final l o = new l(this);
    public final d r = new d(this);
    public final k s = new k(this);
    public final m t = new m(this);
    public final b u = new b(this);
    public final c v = new c(this);
    public final f w = new f(this);

    /* compiled from: AIGraffitiVM.kt */
    @SourceDebugExtension({"SMAP\nAIGraffitiVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiVM$aiGraffitiRepRep$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,592:1\n1#2:593\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends irk<be, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3214a;
        public final /* synthetic */ EditingVM b;

        /* compiled from: AIGraffitiVM.kt */
        /* renamed from: com.oplus.aiunit.vision.de$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0148a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f3215a;

            static {
                int[] iArr = new int[AIGraffitiBeanId.values().length];
                try {
                    iArr[AIGraffitiBeanId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AIGraffitiBeanId.REFRESH_PAINT_VIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AIGraffitiBeanId.UPDATE_DOODLE_CANVAS_BITMAP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AIGraffitiBeanId.CHANGE_UI_CONFIG.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AIGraffitiBeanId.GENERATE_BITMAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AIGraffitiBeanId.RENDER_END.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AIGraffitiBeanId.REFRESH_PAINT_VIEW_SCALE_DATA.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AIGraffitiBeanId.START_INIT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f3215a = iArr;
            }
        }

        public a(de deVar, EditingVM editingVM) {
            this.f3214a = deVar;
            this.b = editingVM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(be beVar) {
            float[] fArr;
            Matrix matrix;
            Float f;
            Float f2;
            be beVar2;
            be beVar3;
            be beVar4;
            be beVar5;
            float[] fArr2;
            Matrix matrix2;
            Float f3;
            Float f4;
            be beVar6;
            boolean z;
            be beVar7;
            boolean z2;
            be beVar8 = beVar;
            Intrinsics.checkNotNullParameter(beVar8, BusinessConstants.PARAM_ARG);
            int i = C0148a.f3215a[beVar8.f2326a.ordinal()];
            boolean z3 = true;
            de deVar = this.f3214a;
            Float f5 = null;
            switch (i) {
                case 1:
                    kg8.P("AIGraffitiVM", null, new ee(beVar8), 2);
                    deVar.getClass();
                    ere ere = beVar8.h;
                    if (ere != null) {
                        fArr = ere.f3816a;
                    } else {
                        fArr = null;
                    }
                    ere ere2 = new ere(false, false, null, 127);
                    ere ere3 = beVar8.h;
                    if (ere3 != null) {
                        matrix = ere3.g;
                    } else {
                        matrix = null;
                    }
                    ere2.g = matrix;
                    if (matrix != null) {
                        matrix.getValues(fArr);
                    }
                    if (fArr != null) {
                        f = Float.valueOf(fArr[0]);
                    } else {
                        f = null;
                    }
                    ere2.b = f;
                    if (fArr != null) {
                        f2 = Float.valueOf(fArr[2]);
                    } else {
                        f2 = null;
                    }
                    ere2.c = f2;
                    if (fArr != null) {
                        f5 = Float.valueOf(fArr[5]);
                    }
                    ere2.d = f5;
                    if (fArr != null) {
                        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
                        ere2.f3816a = fArr;
                    }
                    xpa xpa = deVar.c;
                    if (xpa == null || (beVar2 = (be) han.b(xpa, "AIGraffitiVM/UiState")) == null) {
                        beVar2 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                    }
                    beVar2.a(AIGraffitiBeanId.INIT);
                    beVar2.e = deVar.g;
                    beVar2.f = deVar.h;
                    beVar2.h = ere2;
                    k8i<be> k8i = deVar.f;
                    if (k8i != null) {
                        k8i.a(beVar2);
                    }
                    deVar.o(AIGraffitiStatus.STATUS_IDLE);
                    break;
                case 2:
                    kg8.P("AIGraffitiVM", null, new fe(beVar8), 2);
                    xpa xpa2 = deVar.c;
                    if (xpa2 == null || (beVar3 = (be) han.b(xpa2, "AIGraffitiVM/UiState")) == null) {
                        beVar3 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                    }
                    beVar3.a(AIGraffitiBeanId.REFRESH_PAINT_VIEW);
                    beVar3.g = false;
                    k8i<be> k8i2 = deVar.f;
                    if (k8i2 != null) {
                        k8i2.a(beVar3);
                        break;
                    }
                    break;
                case 3:
                    kg8.P("AIGraffitiVM", null, new ge(beVar8), 2);
                    Bitmap bitmap = beVar8.k;
                    if (bitmap != null) {
                        xpa xpa3 = deVar.c;
                        if (xpa3 == null || (beVar4 = (be) han.b(xpa3, "AIGraffitiVM/UiState")) == null) {
                            beVar4 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                        }
                        beVar4.k = bitmap;
                    }
                    Bitmap bitmap2 = beVar8.k;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        this.b.B(new b21(deVar, 5));
                        break;
                    }
                    break;
                case 4:
                    kg8.P("AIGraffitiVM", null, new he(beVar8), 2);
                    xpa xpa4 = deVar.c;
                    if (xpa4 == null || (beVar5 = (be) han.b(xpa4, "AIGraffitiVM/UiState")) == null) {
                        beVar5 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                    }
                    beVar5.i = beVar8.i;
                    beVar5.j = beVar8.j;
                    break;
                case 5:
                    kg8.P("AIGraffitiVM", null, new ie(beVar8), 2);
                    if (beVar8.m == AIGraffitiStatus.STATUS_START) {
                        deVar.getClass();
                        if (!beVar8.l) {
                            kg8.P("AIGraffitiVM", null, new pe(beVar8), 2);
                        } else {
                            deVar.f9810a.B(new ce(beVar8.k, deVar, beVar8.d));
                        }
                        deVar.k = false;
                        ne neVar = new ne(deVar);
                        long currentTimeMillis = System.currentTimeMillis();
                        xpa xpa5 = deVar.c;
                        if (xpa5 != null) {
                            han.j(xpa5, "PreviewVM/PreviewLoaded", new oe(deVar, neVar, currentTimeMillis));
                        }
                    }
                    deVar.o(beVar8.m);
                    break;
                case 6:
                    kg8.P("AIGraffitiVM", null, new je(beVar8), 2);
                    deVar.getClass();
                    ere ere4 = beVar8.h;
                    if (ere4 != null) {
                        fArr2 = ere4.f3816a;
                    } else {
                        fArr2 = null;
                    }
                    ere ere5 = new ere(false, false, null, 127);
                    ere ere6 = beVar8.h;
                    if (ere6 != null) {
                        matrix2 = ere6.g;
                    } else {
                        matrix2 = null;
                    }
                    ere5.g = matrix2;
                    if (matrix2 != null) {
                        matrix2.getValues(fArr2);
                    }
                    if (fArr2 != null) {
                        f3 = Float.valueOf(fArr2[0]);
                    } else {
                        f3 = null;
                    }
                    ere5.b = f3;
                    if (fArr2 != null) {
                        f4 = Float.valueOf(fArr2[2]);
                    } else {
                        f4 = null;
                    }
                    ere5.c = f4;
                    if (fArr2 != null) {
                        f5 = Float.valueOf(fArr2[5]);
                    }
                    ere5.d = f5;
                    if (fArr2 != null) {
                        Intrinsics.checkNotNullParameter(fArr2, "<set-?>");
                        ere5.f3816a = fArr2;
                    }
                    xpa xpa6 = deVar.c;
                    if (xpa6 == null || (beVar6 = (be) han.b(xpa6, "AIGraffitiVM/UiState")) == null) {
                        beVar6 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                    }
                    beVar6.a(AIGraffitiBeanId.RENDER_END);
                    ere ere7 = beVar6.h;
                    if (ere7 == null || !ere7.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ere5.e = z;
                    if (ere7 == null || !ere7.f) {
                        z3 = false;
                    }
                    ere5.f = z3;
                    beVar6.h = ere5;
                    k8i<be> k8i3 = deVar.f;
                    if (k8i3 != null) {
                        k8i3.a(beVar6);
                        break;
                    }
                    break;
                case 7:
                    kg8.H("AIGraffitiVM", 3, new ke(beVar8));
                    xpa xpa7 = deVar.c;
                    if (xpa7 == null || (beVar7 = (be) han.b(xpa7, "AIGraffitiVM/UiState")) == null) {
                        beVar7 = new be(null, false, null, null, false, null, false, null, 0, 65535);
                    }
                    ere ere8 = beVar7.h;
                    if (ere8 != null) {
                        ere ere9 = beVar8.h;
                        if (ere9 == null || !ere9.e) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        ere8.e = z2;
                    }
                    if (ere8 != null) {
                        ere ere10 = beVar8.h;
                        if (ere10 == null || !ere10.f) {
                            z3 = false;
                        }
                        ere8.f = z3;
                        break;
                    }
                    break;
                case 8:
                    deVar.o(beVar8.m);
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3216a;

        public b(de deVar) {
            this.f3216a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            de deVar = this.f3216a;
            deVar.getClass();
            kg8.H("AIGraffitiVM", 3, le.INSTANCE);
            pc pcVar = deVar.j;
            if (pcVar != null) {
                deVar.a(pcVar, false);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3217a;

        public c(de deVar) {
            this.f3217a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            int i = R$string.picture3d_editor_exit_title_new;
            Integer valueOf = Integer.valueOf(R$string.picture3d_editor_exit_subtitle_new);
            de deVar = this.f3217a;
            ge7 ge7 = new ge7(i, valueOf, new me(deVar, ie72));
            xpa xpa = deVar.c;
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", ge7);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3218a;

        public d(de deVar) {
            this.f3218a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            ie72.a(true, true);
            ae.a(1, 0, 0, 0L);
            k8i<mse> k8i = this.f3218a.n;
            if (k8i != null) {
                k8i.a(new mse("", false, null, 4));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3219a;

        public f(de deVar) {
            this.f3219a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            be beVar;
            de deVar = this.f3219a;
            xpa xpa = deVar.c;
            if (xpa == null || (beVar = (be) han.b(xpa, "AIGraffitiVM/UiState")) == null) {
                beVar = new be(null, false, null, null, false, null, false, null, 0, 65535);
            }
            kg8.K("AIGraffitiVM", "[generateAIGraffiti], originBitmap " + beVar.d, null);
            beVar.a(AIGraffitiBeanId.GENERATE_BITMAP);
            AIGraffitiStatus aIGraffitiStatus = AIGraffitiStatus.STATUS_START;
            Intrinsics.checkNotNullParameter(aIGraffitiStatus, "<set-?>");
            beVar.m = aIGraffitiStatus;
            k8i<be> k8i = deVar.f;
            if (k8i != null) {
                k8i.a(beVar);
            }
            ae.a(4, Integer.valueOf(beVar.o), Integer.valueOf(beVar.p), 0L);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiVM$onCreate$2", f = "AIGraffitiVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ de this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(de deVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = deVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                de deVar = this.this$0;
                deVar.f9810a.b.c(IAvSink.AvSinkType.BITMAP, deVar.x);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ de this$0;

        /* compiled from: AIGraffitiVM.kt */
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
        public j(de deVar) {
            super(1);
            this.this$0 = deVar;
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
            kg8.H("AIGraffitiVM", 3, new a(d4a));
            if (Intrinsics.areEqual(d4a.c(), AvEffect.h.f14106a)) {
                de deVar = this.this$0;
                d4a d4a2 = deVar.i;
                if (d4a2 != null) {
                    d4a2.h(Constant.RESPONSE_RESULT, deVar.o);
                }
                deVar.i = null;
                de deVar2 = this.this$0;
                deVar2.i = d4a;
                d4a.e(Constant.RESPONSE_RESULT, deVar2.o);
                return;
            }
            de deVar3 = this.this$0;
            d4a d4a3 = deVar3.i;
            if (d4a3 != null) {
                d4a3.h(Constant.RESPONSE_RESULT, deVar3.o);
            }
            deVar3.i = null;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3220a;

        public k(de deVar) {
            this.f3220a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            be beVar;
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            de deVar = this.f3220a;
            deVar.getClass();
            kg8.i("AIGraffitiVM", re.INSTANCE, 2);
            xpa xpa = deVar.c;
            if (xpa == null || (beVar = (be) han.b(xpa, "AIGraffitiVM/UiState")) == null) {
                beVar = new be(null, false, null, null, false, null, false, null, 0, 65535);
            }
            beVar.a(AIGraffitiBeanId.OPERATING_REDO);
            k8i<be> k8i = deVar.f;
            if (k8i != null) {
                k8i.a(beVar);
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class l implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3221a;

        public l(de deVar) {
            this.f3221a = deVar;
        }

        @Override // com.oplus.aiunit.vision.d4a.a
        public final void a(Object obj, String str) {
            Map map;
            k8i<be> k8i;
            Intrinsics.checkNotNullParameter(str, "key");
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                kg8.o("AIGraffitiVM", "[resultObserver] value is invalid:" + obj, null);
                return;
            }
            Object obj2 = map.get("code");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj2).intValue();
            kg8.H("AIGraffitiVM", 3, new ue(intValue));
            de deVar = this.f3221a;
            if (intValue == 0) {
                pc pcVar = deVar.j;
                if (pcVar != null) {
                    s96.g(deVar, pcVar, OperatingType.ONLY_RECORD, false, null, 12);
                }
                AIGraffitiStatus aIGraffitiStatus = AIGraffitiStatus.STATUS_SUCCESS;
                deVar.o(aIGraffitiStatus);
                k8i<be> k8i2 = deVar.f;
                if (k8i2 != null) {
                    k8i2.a(new be(AIGraffitiBeanId.GENERATE_BITMAP, false, null, null, false, null, false, aIGraffitiStatus, 0, 61438));
                }
            } else if (!deVar.k) {
                pc pcVar2 = deVar.j;
                if (pcVar2 != null) {
                    s96.l(deVar, pcVar2, true, 4);
                }
                Object obj3 = map.get("refuseCode");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) obj3).intValue();
                Object obj4 = map.get("message");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                kg8.K("AIGraffitiVM", dl2.a("error refuse code is ", intValue2, ", error msg is ", (String) obj4), null);
                if (!(intValue == 9 || (k8i = deVar.f) == null)) {
                    k8i.a(new be(AIGraffitiBeanId.ERROR, false, null, null, false, null, false, AIGraffitiStatus.STATUS_FAIL, intValue, 45054));
                }
                deVar.o(AIGraffitiStatus.STATUS_FAIL);
            }
        }
    }

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ de f3222a;

        public m(de deVar) {
            this.f3222a = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            be beVar;
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            de deVar = this.f3222a;
            deVar.getClass();
            kg8.i("AIGraffitiVM", se.INSTANCE, 2);
            xpa xpa = deVar.c;
            if (xpa == null || (beVar = (be) han.b(xpa, "AIGraffitiVM/UiState")) == null) {
                beVar = new be(null, false, null, null, false, null, false, null, 0, 65535);
            }
            beVar.a(AIGraffitiBeanId.OPERATING_UNDO);
            k8i<be> k8i = deVar.f;
            if (k8i != null) {
                k8i.a(beVar);
            }
            dee2.onResult(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public de(EditingVM editingVM) {
        super(editingVM);
        k8i<be> k8i;
        gmd<Unit> gmd;
        gmd<Unit> gmd2;
        ioa ioa;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        a aVar = new a(this, editingVM);
        this.p = aVar;
        j jVar = new j(this);
        this.q = jVar;
        xpa xpa = this.c;
        k8i k8i2 = null;
        if (xpa != null) {
            k8i = xpa.k("AIGraffitiVM/UiState", aVar);
        } else {
            k8i = null;
        }
        this.f = k8i;
        xpa xpa2 = this.c;
        if (!(xpa2 == null || (ioa = (ioa) han.b(xpa2, "PreviewVM/CurrentTexture")) == null)) {
            this.g = ioa.getWidth();
            this.h = ioa.getHeight();
        }
        xpa xpa3 = this.c;
        if (xpa3 != null) {
            han.l(xpa3, "OperatingVM/EffectUsage", jVar);
        }
        xpa xpa4 = this.c;
        if (xpa4 != null) {
            gmd = han.k(xpa4, "PreviewVM/IsTouchable");
        } else {
            gmd = null;
        }
        this.l = gmd;
        xpa xpa5 = this.c;
        if (xpa5 != null) {
            gmd2 = han.k(xpa5, "PreviewVM/IsScrollable");
        } else {
            gmd2 = null;
        }
        this.m = gmd2;
        y4a y4a = this.c;
        this.n = y4a != null ? y4a.j(null, "InputArgumentsVM/ParametricDataSource") : k8i2;
        int i2 = wp4.b.d;
        this.x = new com.oplus.gallery.framework.abilities.editing.sink.a(i2, i2, new Function4<Bitmap, Integer, Integer, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.de.e
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
                invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, int i3, int i4, int i5) {
                be beVar;
                Intrinsics.checkNotNullParameter(bitmap, "p0");
                de deVar = (de) this.receiver;
                deVar.getClass();
                kg8.c("AIGraffitiVM", 3, new te(bitmap, i3, i4, i5));
                xk4.a(bitmap);
                deVar.f9810a.b.K(IAvSink.AvSinkType.BITMAP, deVar.x);
                xpa xpa6 = deVar.c;
                if (xpa6 == null || (beVar = (be) han.b(xpa6, "AIGraffitiVM/UiState")) == null) {
                    beVar = new be(null, false, null, null, false, null, false, null, 0, 65535);
                }
                beVar.a(AIGraffitiBeanId.START_INIT);
                beVar.d = bitmap.copy(a42.f(bitmap), bitmap.isMutable());
                k8i<be> k8i3 = deVar.f;
                if (k8i3 != null) {
                    k8i3.a(beVar);
                }
            }
        });
        this.y = LazyKt.lazy(g.INSTANCE);
    }

    public final void o(AIGraffitiStatus aIGraffitiStatus) {
        boolean z;
        bge bge;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(aIGraffitiStatus, "<this>");
        int[] iArr = ud.f10757a;
        int i2 = iArr[aIGraffitiStatus.ordinal()];
        boolean z5 = false;
        if (i2 == 1 || i2 == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean z6 = !z;
        gmd<Unit> gmd = this.l;
        if (gmd != null) {
            gmd.a(Boolean.valueOf(z6));
        }
        gmd<Unit> gmd2 = this.m;
        if (gmd2 != null) {
            gmd2.a(Boolean.valueOf(z6));
        }
        kg8.H("AIGraffitiVM", 3, new ve(aIGraffitiStatus));
        xpa xpa = this.c;
        if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
            kg8.o("EditingSubVM", "[updateTitleBarEnableState] can't update because can't find OperatingViewState", null);
            return;
        }
        if (aIGraffitiStatus == AIGraffitiStatus.STATUS_SUCCESS) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(aIGraffitiStatus, "<this>");
        int i3 = iArr[aIGraffitiStatus.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        int g2 = l22.g(bge.g, !z3, true);
        int h2 = l22.h(bge.f2357a, z2, true);
        Intrinsics.checkNotNullParameter(aIGraffitiStatus, "<this>");
        int i4 = iArr[aIGraffitiStatus.ordinal()];
        if (i4 == 3 || i4 == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        int h3 = l22.h(bge.c, z4, true);
        Intrinsics.checkNotNullParameter(aIGraffitiStatus, "<this>");
        int i5 = iArr[aIGraffitiStatus.ordinal()];
        if (i5 == 3 || i5 == 4) {
            z5 = true;
        }
        han.e(xpa, "OperatingVM/OperatingViewState", bge.a(bge, h2, 0, h3, l22.h(bge.d, z5, true), 0, 0, g2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65458));
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        kg8.i("AIGraffitiVM", h.INSTANCE, 2);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new i(this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, this.x);
        o(AIGraffitiStatus.STATUS_END);
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "AIGraffitiVM/UiState", this.p, this.f);
            xpa.h("OperatingVM/EffectUsage", this.q);
            han.s(xpa, "PreviewVM/IsTouchable", this.l);
            han.s(xpa, "PreviewVM/IsScrollable", this.m);
            han.p(xpa, "InputArgumentsVM/ParametricDataSource", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.r);
            xpa.b("OperatingAction/Redo", this.s);
            xpa.b("OperatingAction/Undo", this.t);
            xpa.b("AIGraffitiVM/Generate", this.w);
            xpa.b("AIGraffitiVM/CancelAIGraffiti", this.u);
            xpa.b("OperatingAction/Cancel", this.v);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.r);
            xpa.o("OperatingAction/Redo", this.s);
            xpa.o("OperatingAction/Undo", this.t);
            xpa.o("AIGraffitiVM/Generate", this.w);
            xpa.o("AIGraffitiVM/CancelAIGraffiti", this.u);
            xpa.o("OperatingAction/Cancel", this.v);
        }
    }
}
