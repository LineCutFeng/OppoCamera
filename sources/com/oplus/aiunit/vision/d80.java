package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.t2a;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Event;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.track.AiLightingGalleryError;
import com.oplus.gallery.photoeditor.editingvvm.detect.HasPersonState;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tbluniformeditor.plugins.ailighting.Constant;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: AiLightingVM.kt */
@SourceDebugExtension({"SMAP\nAiLightingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/AiLightingVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,721:1\n1#2:722\n29#3:723\n81#4:724\n*S KotlinDebug\n*F\n+ 1 AiLightingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/AiLightingVM\n*L\n642#1:723\n642#1:724\n*E\n"})
/* loaded from: classes10.dex */
public final class d80 extends s96 {
    public int f;
    public k8i<y60> g;
    public final o60 j;
    public Reason k;
    public final w70 m;
    public ie7 n;
    public qlc p;
    public final t h = new t(this);
    public final u i = new u(this);
    public final HashMap<String, Object> l = new HashMap<>();
    public final CompletableJob o = JobKt.Job$default((Job) null, 1, (Object) null);
    public final e q = new e(this);
    public final c r = new c(this);
    public final b s = new b(this);
    public final c80 t = new c80(this);

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends CancellationException {
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3150a;

        public b(d80 d80) {
            this.f3150a = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            this.f3150a.r();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3151a;

        public c(d80 d80) {
            this.f3151a = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.b("AiLightingVM", 3, "cancelRep");
            d80 d80 = this.f3151a;
            Object obj = d80.l.get("result_time_cost");
            if (obj != null && (obj instanceof Long)) {
                d80.q(d80, 1);
            }
            d80.n = ie72;
            d80.m.a(Event.EVENT_USER_CANCEL);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function2<Boolean, Reason, Unit> {
        final /* synthetic */ d80 this$0;

        /* compiled from: AiLightingVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Reason $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Reason reason) {
                super(0);
                this.$it = reason;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkAiCompositionLegality] illegalState: " + this.$it;
            }
        }

        /* compiled from: AiLightingVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f3152a;

            static {
                int[] iArr = new int[Reason.values().length];
                try {
                    iArr[Reason.LIGHTING_OFFLINE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Reason.PHOTOS_POSE_RISKS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f3152a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(d80 d80) {
            super(2);
            this.this$0 = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Reason reason) {
            invoke(bool.booleanValue(), reason);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Reason reason) {
            String str;
            d80 d80 = this.this$0;
            if (!d80.e) {
                if (z) {
                    kg8.b("AiLightingVM", 3, "checkAndExecute, real execute");
                    d80 d802 = this.this$0;
                    d802.getClass();
                    Flow flow = FlowKt.flow(new o80(d802, null));
                    CompletableJob completableJob = d802.o;
                    JobKt__JobKt.cancelChildren$default((Job) completableJob, (CancellationException) null, 1, (Object) null);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(d802, completableJob, null, new n80(d802, flow, null), 2, null);
                } else if (reason != null) {
                    int i = b.f3152a[reason.ordinal()];
                    xpa xpa = d80.c;
                    if (i == 1) {
                        xf6 xf6 = new xf6(null, null, null, Integer.valueOf(R$string.picture3d_editor_text_ai_composition_offline_title), Integer.valueOf(R$string.picture3d_editor_text_image_quality_enhance_offline_desc), false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new m80(d80), 8015);
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", xf6);
                        }
                    } else if (i != 2) {
                        kg8.c("AiLightingVM", 3, new a(reason));
                    } else {
                        String a2 = uam.a(bq4.g("ai_lighting_banned_time", 0));
                        Intrinsics.checkNotNullExpressionValue(a2, "getAccurateTime(...)");
                        boolean e = bq4.e("is_region_cn", false, 6);
                        Application application = d80.d;
                        if (e) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String string = application.getString(R$string.picture3d_editor_text_banned_use_dialog_content);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            str = gg8.b(new Object[]{a2}, 1, string, "format(...)");
                        } else {
                            str = application.getString(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                            Intrinsics.checkNotNull(str);
                        }
                        xf6 xf62 = new xf6(null, application.getString(R$string.picture3d_editor_text_banned_use_dialog_title), str, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new p80(d80), 8051);
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", xf62);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3153a;

        public e(d80 d80) {
            this.f3153a = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.b("AiLightingVM", 3, "confirmRep");
            d80 d80 = this.f3153a;
            d80.q(d80, 0);
            k80 k80 = new k80(ie72);
            o60 o60 = d80.j;
            o60.getClass();
            Intrinsics.checkNotNullParameter(k80, "onTextureUpdated");
            z60 z60 = o60.e;
            t2a t2a = o60.b;
            if (z60 != null) {
                t2a.a(z60, false);
                o60.e = null;
            }
            f60 f60 = o60.f;
            if (f60 != null) {
                f60.d().put("should_cached_for_user", Boolean.TRUE);
                t2a.a.a(t2a, f60, null, null, 14);
            }
            k80.invoke();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            State state = State.STATE_IDLE;
            d80.o(d80);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            State state = State.STATE_IDLE;
            d80.o(d80);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80.p(this.this$0);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80.p(this.this$0);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80.p(this.this$0);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            k8i<y60> k8i = d80.g;
            if (k8i != null) {
                k8i.a(new y60(State.STATE_MATCH, null, d80.l));
            }
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            k8i<y60> k8i = d80.g;
            if (k8i != null) {
                k8i.a(new y60(State.STATE_SUCCESS, null, d80.l));
            }
            xpa xpa = d80.c;
            if (xpa != null) {
                han.e(xpa, "PreviewVM/IsTouchable", Boolean.TRUE);
            }
            if (xpa != null) {
                han.e(xpa, "PreviewVM/IsScrollable", Boolean.TRUE);
            }
            if (xpa != null) {
                han.e(xpa, "DetectingVM/DetectResultByAlgo", new ng5.b(HasPersonState.PERSON));
            }
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.t();
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.t();
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.t();
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            State state = State.STATE_IDLE;
            d80.o(d80);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            State state = State.STATE_IDLE;
            d80.o(d80);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ d80 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(d80 d80) {
            super(0);
            this.this$0 = d80;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d80 d80 = this.this$0;
            State state = State.STATE_IDLE;
            d80.o(d80);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class s implements t2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3154a;

        public s(d80 d80) {
            this.f3154a = d80;
        }

        @Override // com.oplus.aiunit.vision.t2a
        public final void a(ald ald, boolean z) {
            Intrinsics.checkNotNullParameter(ald, "record");
            this.f3154a.a(ald, z);
        }

        @Override // com.oplus.aiunit.vision.t2a
        public final void b(ald ald, OperatingType operatingType, boolean z, Function1 function1) {
            Intrinsics.checkNotNullParameter(ald, "record");
            Intrinsics.checkNotNullParameter(operatingType, "operatingType");
            this.f3154a.f(ald, operatingType, z, function1);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends irk<Float, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3155a;

        public t(d80 d80) {
            this.f3155a = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Float f) {
            boolean z;
            float floatValue = f.floatValue();
            d80 d80 = this.f3155a;
            d80.l.put("lighting_strength", Float.valueOf(((float) 100) * floatValue));
            d80.j.b(null, floatValue);
            if (floatValue == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                d80.m(true, false, true);
            } else {
                d80.m(true, true, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class u implements kui<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f3156a;

        public u(d80 d80) {
            this.f3156a = d80;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Unit a(Object[] objArr) {
            Boolean bool;
            Boolean bool2;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            Object orNull = ArraysKt.getOrNull(objArr, 0);
            Boolean bool3 = null;
            if (orNull instanceof Boolean) {
                bool = (Boolean) orNull;
            } else {
                bool = null;
            }
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                Object orNull2 = ArraysKt.getOrNull(objArr, 1);
                if (orNull2 instanceof Boolean) {
                    bool2 = (Boolean) orNull2;
                } else {
                    bool2 = null;
                }
                if (bool2 != null) {
                    boolean booleanValue2 = bool2.booleanValue();
                    Object orNull3 = ArraysKt.getOrNull(objArr, 2);
                    if (orNull3 instanceof Boolean) {
                        bool3 = (Boolean) orNull3;
                    }
                    if (bool3 != null) {
                        this.f3156a.m(booleanValue, booleanValue2, bool3.booleanValue());
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d80(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        s sVar = new s(this);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(sVar, "operator");
        this.j = new o60(editingVM, sVar);
        State state = State.STATE_IDLE;
        w70 w70 = new w70(state);
        State state2 = State.STATE_ANALYZE;
        Event event = Event.EVENT_BEGIN_ALGORITHM;
        w70.d(new s7l<>(state, state2, event, new j(this)));
        State state3 = State.STATE_MATCH;
        w70.d(new s7l<>(state2, state3, Event.EVENT_BEGIN_MATCH, new k(this)));
        State state4 = State.STATE_SUCCESS;
        w70.d(new s7l<>(state3, state4, Event.EVENT_MARKED_SUCCESS, new l(this)));
        State state5 = State.STATE_ERROR;
        Event event2 = Event.EVENT_MARKED_ERROR;
        w70.d(new s7l<>(state, state5, event2, new m(this)));
        w70.d(new s7l<>(state2, state5, event2, new n(this)));
        w70.d(new s7l<>(state3, state5, event2, new o(this)));
        Event event3 = Event.EVENT_USER_CANCEL;
        w70.d(new s7l<>(state, state5, event3, new p(this)));
        w70.d(new s7l<>(state2, state5, event3, new q(this)));
        w70.d(new s7l<>(state3, state5, event3, new r(this)));
        w70.d(new s7l<>(state4, state5, event3, new f(this)));
        w70.d(new s7l<>(state5, state5, event3, new g(this)));
        w70.d(new s7l<>(state5, state2, event, new h(this)));
        w70.d(new s7l<>(state4, state2, event, new i(this)));
        this.m = w70;
    }

    public static final void o(d80 d80) {
        JobKt__JobKt.cancelChildren$default((Job) d80.o, (CancellationException) null, 1, (Object) null);
        d80.k = Reason.CANCELLED_BY_USER;
        d80.t();
        o60 o60 = d80.j;
        o60.getClass();
        kg8.c("AiLightingPipelineImpl", 3, p60.INSTANCE);
        o60.g = true;
        z60 z60 = o60.e;
        t2a t2a = o60.b;
        if (z60 != null) {
            t2a.a(z60, false);
            o60.e = null;
        }
        f60 f60 = o60.f;
        if (f60 != null) {
            t2a.a(f60, false);
            o60.f = null;
        }
        a70 a70 = o60.j;
        d4a d4a = a70.f1808a;
        if (d4a != null) {
            d4a.h(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, a70.c);
        }
        a70.f1808a = null;
        o60.d();
    }

    public static final void p(d80 d80) {
        k8i<y60> k8i = d80.g;
        if (k8i != null) {
            k8i.a(new y60(State.STATE_ANALYZE, null, d80.l));
        }
        d80.m(false, false, false);
    }

    public static final void q(d80 d80, int i2) {
        HashMap<String, Object> hashMap = d80.l;
        Object obj = hashMap.get("ResultBitmap");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
        Bitmap bitmap = (Bitmap) obj;
        Object obj2 = hashMap.get("ResultProcessingLightType");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType");
        Object obj3 = hashMap.get("result_time_cost");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj3).longValue();
        Object obj4 = hashMap.get("lighting_strength");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
        z70 z70 = new z70(i2, bitmap.getWidth(), bitmap.getHeight(), ((LightType) obj2).ordinal(), (int) longValue, (int) 60.000004f, (int) ((Float) obj4).floatValue());
        Intrinsics.checkNotNullParameter(z70, "aiLightingTrackData");
        ynm.c(kom.b, "2006025053", "2006025", null, false, new b80(z70), 12);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.j(null, "AiLightingVM/PageStateProcessingResult");
            xpa.o("OperatingAction/Confirm", this.q);
            xpa.o("OperatingAction/Cancel", this.r);
            xpa.o("AiLightingVM/AlgoRetry", this.s);
            xpa.o("AiLightingVM/AdjustStrength", this.h);
            xpa.o("AiLightingVM/UpdateOperatingViewState", this.i);
        }
        w70 w70 = this.m;
        w70.getClass();
        c80 c80 = this.t;
        Intrinsics.checkNotNullParameter(c80, "stateChange");
        w70.f8375a.add(c80);
        r();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.p(xpa, "AiLightingVM/PageStateProcessingResult", this.g);
            xpa.b("OperatingAction/Confirm", this.q);
            xpa.b("OperatingAction/Cancel", this.r);
            xpa.b("AiLightingVM/AlgoRetry", this.s);
            xpa.b("AiLightingVM/AdjustStrength", this.h);
            xpa.b("AiLightingVM/UpdateOperatingViewState", this.i);
        }
        w70 w70 = this.m;
        w70.getClass();
        c80 c80 = this.t;
        Intrinsics.checkNotNullParameter(c80, "stateChange");
        w70.f8375a.remove(c80);
        this.n = null;
        o60 o60 = this.j;
        o60.getClass();
        kg8.c("AiLightingPipelineImpl", 3, v60.INSTANCE);
        Job job = o60.p;
        if (job != null) {
            o60.p = null;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        a70 a70 = o60.j;
        d4a d4a = a70.f1808a;
        if (d4a != null) {
            d4a.h(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, a70.c);
        }
        a70.f1808a = null;
        o60.d();
        z60 z60 = o60.e;
        if (z60 != null) {
            o60.b.a(z60, false);
            o60.e = null;
        }
        o60.f7898a.B(new z11(o60, 3));
        HashMap<String, Object> hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public final void r() {
        qlc qlc;
        qlc qlc2;
        boolean z = false;
        m(false, false, false);
        if (this.e) {
            kg8.b("AiLightingVM", 3, "checkAndExecute, pass cause cur view destroyed");
            return;
        }
        xpa xpa = this.c;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        this.p = qlc;
        d dVar = new d(this);
        if (xpa != null) {
            qlc2 = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc2 = null;
        }
        this.p = qlc2;
        if (bq4.f("ai_lighting_detect_state", 0) == 12) {
            z = true;
        }
        if (z) {
            dVar.invoke((d) Boolean.FALSE, (Boolean) Reason.LIGHTING_OFFLINE);
            if (this.p != null) {
                u(AiLightingGalleryError.ERROR_ALGORITHM_OFFLINE, null);
            }
            kg8.c("AiLightingVM", 3, h80.INSTANCE);
        } else if (bq4.g("ai_lighting_banned_time", 0) > System.currentTimeMillis()) {
            dVar.invoke((d) Boolean.FALSE, (Boolean) Reason.PHOTOS_POSE_RISKS);
            if (this.p != null) {
                u(AiLightingGalleryError.ERROR_FUNCTION_BANNED, null);
            }
            kg8.c("AiLightingVM", 3, i80.INSTANCE);
        } else {
            dVar.invoke((d) Boolean.TRUE, (Boolean) null);
        }
    }

    public final void t() {
        GalleryApplication galleryApplication;
        k8i<y60> k8i = this.g;
        if (k8i != null) {
            k8i.a(new y60(State.STATE_ERROR, this.k, this.l));
        }
        Reason reason = this.k;
        if (reason == Reason.NO_PERSON) {
            xpa xpa = this.c;
            if (xpa != null) {
                han.e(xpa, "DetectingVM/DetectResultByAlgo", new ng5.b(HasPersonState.NO_PERSON));
            }
        } else if (reason == Reason.PHOTOS_POSE_RISKS) {
            Context applicationContext = this.d.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                yla.s7(SensitiveFuncBanItem.AI_LIGHTING);
            }
        }
    }

    public final void u(AiLightingGalleryError aiLightingGalleryError, h70 h70) {
        int i2;
        qlc qlc = this.p;
        if (qlc != null) {
            Intrinsics.checkNotNullParameter(aiLightingGalleryError, "errorType");
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            int i3 = a80.f1821a[aiLightingGalleryError.ordinal()];
            if (i3 == 1) {
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                int ordinal = EditExceptionType.PHOTO_EXCEPTION.ordinal();
                AiLightingGalleryError aiLightingGalleryError2 = AiLightingGalleryError.ERROR_ALGORITHM_OFFLINE;
                sh6.a(ordinal, aiLightingGalleryError2.getCode(), aiLightingGalleryError2.getMsg(), R$id.strategy_ai_lighting, qlc);
            } else if (i3 == 2) {
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                int ordinal2 = EditExceptionType.PHOTO_EXCEPTION.ordinal();
                AiLightingGalleryError aiLightingGalleryError3 = AiLightingGalleryError.ERROR_FUNCTION_BANNED;
                sh6.a(ordinal2, aiLightingGalleryError3.getCode(), aiLightingGalleryError3.getMsg(), R$id.strategy_ai_lighting, qlc);
            } else if (i3 == 3 && h70 != null) {
                String str = h70.c;
                if (str == null) {
                    str = "";
                }
                int i4 = h70.f4940a;
                int i5 = h70.b;
                if (i5 > 0) {
                    i2 = EditExceptionType.CLOUD_EXCEPTION.ordinal();
                } else if (i4 > 0) {
                    i2 = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
                } else {
                    return;
                }
                if (i5 > 0) {
                    i4 = i5;
                } else if (i4 <= 0) {
                    return;
                }
                sh6.a(i2, i4, str, R$id.strategy_ai_lighting, qlc);
            }
        }
    }
}
