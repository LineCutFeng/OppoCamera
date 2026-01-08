package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.wp4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.repair.RepairBeanId;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RepairVM.kt */
/* loaded from: classes10.dex */
public final class rti extends s96 {
    public com.oplus.gallery.photoeditor.editingvvm.repair.c f;
    public final Uri g;
    public final k8i<qti> j;
    public Bitmap k;
    public final g m;
    public final com.oplus.gallery.framework.abilities.editing.sink.a o;
    public int h = 1;
    public int i = 1;
    public final Lazy l = LazyKt.lazy(new a(this));
    public final f n = new f(this);

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<zfi> {
        final /* synthetic */ rti this$0;

        /* compiled from: RepairVM.kt */
        /* renamed from: com.oplus.aiunit.vision.rti$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0442a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ rti this$0;

            /* compiled from: RepairVM.kt */
            /* renamed from: com.oplus.aiunit.vision.rti$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0443a extends Lambda implements Function0<String> {
                public static final C0443a INSTANCE = new C0443a();

                public C0443a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[RealInterceptorChain] onSuccessCallback";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0442a(rti rti) {
                super(1);
                this.this$0 = rti;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                qti qti;
                Intrinsics.checkNotNullParameter(bundle, "it");
                kg8.c("RepairVM", 3, C0443a.INSTANCE);
                rti rti = this.this$0;
                rti.getClass();
                kg8.c("RepairVM", 3, zti.INSTANCE);
                if (rti.k != null) {
                    kg8.c("RepairVM", 3, aui.INSTANCE);
                    xpa xpa = rti.c;
                    if (xpa == null || (qti = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
                        qti = new qti(null, false, null, 0, 127);
                    }
                    qti.a(RepairBeanId.START_REPAIR);
                    qti.c = true;
                    k8i<qti> k8i = rti.j;
                    if (k8i != null) {
                        k8i.a(qti);
                    }
                }
            }
        }

        /* compiled from: RepairVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Bundle, Unit> {
            public static final b INSTANCE = new b();

            /* compiled from: RepairVM.kt */
            /* renamed from: com.oplus.aiunit.vision.rti$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0444a extends Lambda implements Function0<String> {
                public static final C0444a INSTANCE = new C0444a();

                public C0444a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[RealInterceptorChain] onFailCallback";
                }
            }

            public b() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "it");
                kg8.c("RepairVM", 3, C0444a.INSTANCE);
            }
        }

        /* compiled from: RepairVM.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<NotificationAction, Unit> {
            final /* synthetic */ rti this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(rti rti) {
                super(1);
                this.this$0 = rti;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
                invoke(notificationAction);
                return Unit.INSTANCE;
            }

            public final void invoke(NotificationAction notificationAction) {
                Intrinsics.checkNotNullParameter(notificationAction, "it");
                xpa xpa = this.this$0.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", notificationAction);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rti rti) {
            super(0);
            this.this$0 = rti;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zfi invoke() {
            Context applicationContext = this.this$0.d.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            c cVar = new c(this.this$0);
            return new zfi(CollectionsKt.listOf((Object[]) new fr4[]{new exh(applicationContext, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), R$string.authorizing_ai_repair_statement, cVar), new lhd(Integer.valueOf(R$string.authorizing_request_network_ai_repair), cVar, null, 4), new n1d(com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_title_new, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_cancel, cVar)}), new C0442a(this.this$0), b.INSTANCE);
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dealFail] code = " + this.$code;
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* compiled from: RepairVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.repair.RepairVM$onCreate$2", f = "RepairVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ rti this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(rti rti, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = rti;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                rti rti = this.this$0;
                rti.f9810a.b.c(IAvSink.AvSinkType.BITMAP, rti.o);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ rti this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(rti rti) {
            super(1);
            this.this$0 = rti;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            rti rti = this.this$0;
            rti.getClass();
            kg8.c("RepairVM", 3, new wti(mp6));
            xpa xpa = rti.c;
            if (xpa != null) {
                xpa.h("Pipeline/EditorResultState", rti.n);
            }
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<qti, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rti f9620a;

        /* compiled from: RepairVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9621a;

            static {
                int[] iArr = new int[RepairBeanId.values().length];
                try {
                    iArr[RepairBeanId.REFRESH_DRAWABLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RepairBeanId.UPDATE_IMAGE_RECTF.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RepairBeanId.REQUEST_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[RepairBeanId.REQUEST_NETWORK.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[RepairBeanId.REPAIR_STATUS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f9621a = iArr;
            }
        }

        public g(rti rti) {
            this.f9620a = rti;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(qti qti) {
            qti qti2;
            qti qti3;
            qti qti4 = qti;
            Intrinsics.checkNotNullParameter(qti4, BusinessConstants.PARAM_ARG);
            int i = a.f9621a[qti4.f9161a.ordinal()];
            rti rti = this.f9620a;
            if (i == 1) {
                xpa xpa = rti.c;
                if (xpa == null || (qti2 = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
                    qti2 = new qti(null, false, null, 0, 127);
                }
                qti2.a(RepairBeanId.REFRESH_DRAWABLE);
                k8i<qti> k8i = rti.j;
                if (k8i != null) {
                    k8i.a(qti2);
                }
            } else if (i == 2) {
                boolean z = qti4.c;
                xpa xpa2 = rti.c;
                if (xpa2 == null || (qti3 = (qti) han.b(xpa2, "RepairVM/UiState")) == null) {
                    qti3 = new qti(null, false, null, 0, 127);
                }
                qti3.a(RepairBeanId.UPDATE_IMAGE_RECTF);
                qti3.b = rti.u();
                qti3.c = z;
                k8i<qti> k8i2 = rti.j;
                if (k8i2 != null) {
                    k8i2.a(qti3);
                }
            } else if (i == 3) {
                rti.getClass();
                kg8.c("RepairVM", 3, xti.INSTANCE);
                if (rti.f == null) {
                    rti.f = new com.oplus.gallery.photoeditor.editingvvm.repair.c(rti.d.getApplicationContext());
                }
                Uri uri = rti.g;
                if (uri == null) {
                    rti.q();
                } else {
                    String path = uri.getPath();
                    rti.i = 4;
                    com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = rti.f;
                    if (cVar != null) {
                        cVar.c(path, new yti(rti));
                    }
                }
            } else if (i == 4) {
                rti.q();
            } else if (i == 5) {
                rti.i = qti4.e;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestNetwork]";
        }
    }

    /* compiled from: RepairVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.repair.RepairVM$requestNetwork$2", f = "RepairVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRepairVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/repair/RepairVM$requestNetwork$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,486:1\n1#2:487\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ rti this$0;

        /* compiled from: RepairVM.kt */
        /* loaded from: classes10.dex */
        public static final class a implements yae<Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ rti f9622a;

            public a(rti rti) {
                this.f9622a = rti;
            }

            @Override // com.oplus.aiunit.vision.yae
            public final void onFail(int i, String str) {
                this.f9622a.p(i);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.oplus.aiunit.vision.yae
            public final void onFinish(Bitmap bitmap) {
                rti.o(this.f9622a, bitmap);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(rti rti, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = rti;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                rti rti = this.this$0;
                com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = rti.f;
                if (cVar != null) {
                    Bitmap bitmap2 = rti.k;
                    if (bitmap2 != null) {
                        bitmap = bitmap2.copy(a42.f(bitmap2), bitmap2.isMutable());
                    } else {
                        bitmap = null;
                    }
                    cVar.d(bitmap, new a(this.this$0));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reset]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rti(EditingVM editingVM) {
        super(editingVM);
        k8i<qti> k8i;
        b65 b65;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        g gVar = new g(this);
        this.m = gVar;
        xpa xpa = this.c;
        Uri uri = null;
        if (xpa != null) {
            k8i = xpa.k("RepairVM/UiState", gVar);
        } else {
            k8i = null;
        }
        this.j = k8i;
        xpa xpa2 = this.c;
        if (xpa2 != null) {
            b65 = (b65) han.b(xpa2, "InputArgumentsVM/DataSource");
        } else {
            b65 = null;
        }
        this.g = b65 != null ? b65.f2226a : uri;
        int i2 = wp4.b.d;
        this.o = new com.oplus.gallery.framework.abilities.editing.sink.a(i2, i2, new Function4<Bitmap, Integer, Integer, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.rti.c
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
                invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(bitmap, "p0");
                rti rti = (rti) this.receiver;
                rti.getClass();
                kg8.c("RepairVM", 3, new vti(bitmap, i3, i4, i5));
                rti.f9810a.b.K(IAvSink.AvSinkType.BITMAP, rti.o);
                rti.k = bitmap;
                rti.f = new com.oplus.gallery.photoeditor.editingvvm.repair.c(rti.d.getApplicationContext());
                ogc.a((zfi) rti.l.getValue());
            }
        });
    }

    public static final void o(rti rti, Bitmap bitmap) {
        qti qti;
        rti.getClass();
        kg8.c("RepairVM", 3, tti.INSTANCE);
        if (bitmap != null) {
            rti.i = 2;
            kg8.b("RepairVM", 3, "bitmap = " + bitmap.getHeight() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + bitmap.getWidth());
            xpa xpa = rti.c;
            if (xpa == null || (qti = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
                qti = new qti(null, false, null, 0, 127);
            }
            qti.a(RepairBeanId.UPDATE_ANIMATION);
            qti.f = 2;
            k8i<qti> k8i = rti.j;
            if (k8i != null) {
                k8i.a(qti);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(rti, Dispatchers.getMain(), null, new uti(rti, bitmap, null), 2, null);
            return;
        }
        rti.p(AnalyticsListener.EVENT_DRM_KEYS_LOADED);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        qti qti;
        super.onCreate();
        kg8.c("RepairVM", 3, d.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new e(this, null), 3, null);
        xpa xpa = this.c;
        if (xpa == null || (qti = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
            qti = new qti(null, false, null, 0, 127);
        }
        qti.a(RepairBeanId.INIT);
        qti.b = u();
        qti.c = true;
        k8i<qti> k8i = this.j;
        if (k8i != null) {
            k8i.a(qti);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = this.f;
        if (cVar != null) {
            cVar.e();
        }
        this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, this.o);
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "RepairVM/UiState", this.m, this.j);
        }
        ((zfi) this.l.getValue()).d();
    }

    public final void p(int i2) {
        boolean z;
        kg8.c("RepairVM", 3, new b(i2));
        this.i = 8;
        if (i2 != 399) {
            if (i2 == 443) {
                t(8);
                return;
            } else if (i2 == 449) {
                t(16);
                return;
            } else if (!(i2 == 1025 || i2 == 1032)) {
                if (i2 == 1033) {
                    r();
                    return;
                } else if (i2 == 1035) {
                    if (NetworkMonitor.d) {
                        boolean z2 = true;
                        if (NetworkMonitor.b()) {
                            z = true;
                        } else if (NetworkMonitor.d()) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!(z && this.h == 4)) {
                            z2 = false;
                        }
                        if (!z2) {
                            t(2);
                            return;
                        }
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new sti(this, null), 2, null);
                    return;
                } else if (i2 != 1036) {
                    t(2);
                    return;
                } else {
                    return;
                }
            }
        }
        kg8.c("RepairVM", 3, bui.INSTANCE);
        com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = this.f;
        if (cVar == null) {
            kg8.l("RepairVM", 3, "updateProtocol. aiRepairEditor is null.", null);
            return;
        }
        cVar.b.e(new v80(new zae(new cui(this))));
    }

    public final void q() {
        int i2;
        kg8.c("RepairVM", 3, h.INSTANCE);
        if (NetworkMonitor.b()) {
            i2 = 4;
        } else if (NetworkMonitor.d()) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        this.h = i2;
        if (this.f == null) {
            this.f = new com.oplus.gallery.photoeditor.editingvvm.repair.c(this.d.getApplicationContext());
        }
        this.i = 4;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new i(this, null), 3, null);
    }

    public final void r() {
        boolean z;
        qti qti;
        kg8.c("RepairVM", 3, j.INSTANCE);
        if (this.i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            xpa xpa = this.c;
            if (xpa == null || (qti = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
                qti = new qti(null, false, null, 0, 127);
            }
            qti.a(RepairBeanId.RESET);
            k8i<qti> k8i = this.j;
            if (k8i != null) {
                k8i.a(qti);
            }
        }
    }

    public final void t(int i2) {
        qti qti;
        xpa xpa = this.c;
        if (xpa == null || (qti = (qti) han.b(xpa, "RepairVM/UiState")) == null) {
            qti = new qti(null, false, null, 0, 127);
        }
        qti.a(RepairBeanId.SHOW_DIALOG);
        qti.g = i2;
        k8i<qti> k8i = this.j;
        if (k8i != null) {
            k8i.a(qti);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (r3.isEmpty() == true) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.RectF u() {
        /*
            r3 = this;
            r0 = 0
            com.oplus.aiunit.vision.xpa r3 = r3.c
            if (r3 == 0) goto L_0x001a
            java.lang.String r1 = "PreviewVM/PreviewAnimationProperties"
            java.lang.Object r3 = com.oplus.aiunit.vision.han.b(r3, r1)
            com.oplus.aiunit.vision.mth r3 = (com.oplus.aiunit.vision.mth) r3
            if (r3 == 0) goto L_0x001a
            com.oplus.aiunit.vision.j3a<android.graphics.RectF> r3 = r3.g
            if (r3 == 0) goto L_0x001a
            java.lang.Object r3 = r3.b()
            android.graphics.RectF r3 = (android.graphics.RectF) r3
            goto L_0x001b
        L_0x001a:
            r3 = r0
        L_0x001b:
            if (r3 == 0) goto L_0x0025
            boolean r1 = r3.isEmpty()
            r2 = 1
            if (r1 != r2) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = 0
        L_0x0026:
            if (r2 == 0) goto L_0x0031
            java.lang.String r3 = "RepairVM"
            java.lang.String r1 = "updateImageRectF. imageRectF is illegal"
            com.oplus.aiunit.vision.kg8.o(r3, r1, r0)
            return r0
        L_0x0031:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rti.u():android.graphics.RectF");
    }
}
