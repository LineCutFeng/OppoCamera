package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.m50;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.ofi;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.uc6;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.xz1;
import com.oplus.aiunit.vision.zd6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController$initTabView$1;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.BackgroundConfig;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbl.exoplayer2.Renderer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class m50 extends n40 implements uc6.a {
    public c50 B;
    public long D;
    public a s;
    public boolean u;
    public boolean v;
    public boolean x;
    public boolean y;
    public boolean z;
    public int t = 1;
    public int w = 1;
    public vy4 A = new vy4(0, 0, 0, 0, 0, null, 480);
    public String C = "";
    public int E = -100;
    public final f F = new f(this);
    public final vn0<Bundle> G = new vn0<>(new Bundle());
    public final o H = new o(this);

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<m50> f7038a;

        /* compiled from: AiIDPhotoSheet.kt */
        /* renamed from: com.oplus.aiunit.vision.m50$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0322a extends Lambda implements Function0<String> {
            public static final C0322a INSTANCE = new C0322a();

            public C0322a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage] MSG_CHECK_STATUS";
            }
        }

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ m50 $this_run;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(m50 m50) {
                super(0);
                this.$this_run = m50;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage] ：isDestory->" + this.$this_run.n;
            }
        }

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage]:isWifiConnected";
            }
        }

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage]:DIALOG_MOBILE";
            }
        }

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage]:isMobileConnected";
            }
        }

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[handleMessage]:NetworkChangeHandler DIALOG_NO_NETWORK";
            }
        }

        public a(m50 m50) {
            super(Looper.getMainLooper());
            this.f7038a = new WeakReference<>(m50);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            pe6 pe6;
            Unit unit;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            kg8.c("AiIdPhotoSheet", 3, C0322a.INSTANCE);
            m50 m50 = this.f7038a.get();
            if (m50 == null) {
                return;
            }
            if (!m50.n || message.what != 11) {
                kg8.c("AiIdPhotoSheet", 3, new b(m50));
                return;
            }
            zd6 zd6 = m50.e;
            if (zd6 != null) {
                pe6 = zd6.h;
            } else {
                pe6 = null;
            }
            if (pe6 != null) {
                if (NetworkMonitor.d()) {
                    kg8.c("AiIdPhotoSheet", 3, c.INSTANCE);
                    m50.q0();
                } else if (!NetworkMonitor.b()) {
                    kg8.c("AiIdPhotoSheet", 3, f.INSTANCE);
                    pe6.q0(3);
                } else if (!vid.c()) {
                    kg8.c("AiIdPhotoSheet", 3, d.INSTANCE);
                    m50.m0();
                } else {
                    kg8.c("AiIdPhotoSheet", 3, e.INSTANCE);
                    m50.q0();
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("AiIdPhotoSheet", "[handleMessage] controller is null.", null);
            }
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final m50 f7039a;

        public b(m50 m50) {
            this.f7039a = m50;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            if (this.f7039a != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ m50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, m50 m50) {
            super(0);
            this.$code = i;
            this.this$0 = m50;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dealFail]: code->" + this.$code + ",mIsCancel->" + this.this$0.v;
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $code;
        final /* synthetic */ m50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(m50 m50, int i, Bitmap bitmap) {
            super(0);
            this.this$0 = m50;
            this.$code = i;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[dealFinish]:mIsCancel->");
            sb.append(this.this$0.v);
            sb.append(",code->");
            sb.append(this.$code);
            sb.append(",bitmap is empty->");
            sb.append(this.$bitmap == null);
            return sb.toString();
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.AiIDPhotoSheet$dealFinish$2$1", f = "AiIDPhotoSheet.kt", i = {}, l = {506, 507}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ int $code;
        int label;
        final /* synthetic */ m50 this$0;

        /* compiled from: AiIDPhotoSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.AiIDPhotoSheet$dealFinish$2$1$1", f = "AiIDPhotoSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
            final /* synthetic */ int $code;
            int label;
            final /* synthetic */ m50 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(m50 m50, Ref.ObjectRef<Bitmap> objectRef, int i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = m50;
                this.$bitmap = objectRef;
                this.$code = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$bitmap, this.$code, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    m50 m50 = this.this$0;
                    Bitmap bitmap = this.$bitmap.element;
                    int i = this.$code;
                    m50.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    tz1 tz1 = m50.r;
                    if (tz1 != null) {
                        tz1.e(bitmap);
                    }
                    m50.a0(bitmap);
                    m50.d.g0 = false;
                    m50.t0(2);
                    zd6 zd6 = m50.e;
                    Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
                    g50 X = ((rc6) zd6).X();
                    PhotoEditorView photoEditorView = m50.d;
                    Intrinsics.checkNotNullExpressionValue(photoEditorView, "mPhotoView");
                    X.b(photoEditorView, m50.c0(), false);
                    m50.y = true;
                    m50.X();
                    kge<Integer> kge = c9h.f2690a;
                    String str = m50.C;
                    boolean o0 = m50.o0();
                    Intrinsics.checkNotNullParameter(str, "loadingTotalTime");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new x8h(o0, i, str, null), 3, null);
                    kg8.c("AiIdPhotoSheet", 3, new v50(currentTimeMillis));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(m50 m50, Ref.ObjectRef<Bitmap> objectRef, int i, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = m50;
            this.$bitmap = objectRef;
            this.$code = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$bitmap, this.$code, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x00b5 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0020
                if (r1 == r3) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                kotlin.ResultKt.throwOnFailure(r8)
                goto L_0x00d1
            L_0x0013:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L_0x00b6
            L_0x0020:
                kotlin.ResultKt.throwOnFailure(r8)
                com.oplus.aiunit.vision.m50 r8 = r7.this$0
                r7.label = r3
                r8.getClass()
                r1 = 0
                r3 = 4
                java.lang.String r4 = "feature_is_support_ipu_beauty"
                boolean r1 = com.oplus.aiunit.vision.bq4.e(r4, r1, r3)
                if (r1 == 0) goto L_0x003a
                com.oplus.aiunit.vision.q8j r1 = new com.oplus.aiunit.vision.q8j
                r1.<init>()
                goto L_0x003f
            L_0x003a:
                com.oplus.aiunit.vision.g5j r1 = new com.oplus.aiunit.vision.g5j
                r1.<init>()
            L_0x003f:
                com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType r1 = r1.b()
                com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType r3 = com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType.IPU
                if (r1 != r3) goto L_0x00b1
                com.oplus.aiunit.vision.zd6 r8 = r8.e
                java.lang.String r1 = "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r1)
                com.oplus.aiunit.vision.rc6 r8 = (com.oplus.aiunit.vision.rc6) r8
                com.oplus.aiunit.vision.p40 r8 = r8.w
                if (r8 == 0) goto L_0x00b1
                kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
                kotlin.coroutines.Continuation r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
                r1.<init>(r3)
                kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
                r3.<init>()
                com.oplus.aiunit.vision.y40 r4 = r8.d
                if (r4 == 0) goto L_0x009a
                android.graphics.Bitmap r4 = r4.f10082a
                if (r4 == 0) goto L_0x009a
                com.oplus.aiunit.vision.p9b r5 = r8.e
                if (r5 == 0) goto L_0x009a
                com.oplus.aiunit.vision.s40 r6 = new com.oplus.aiunit.vision.s40
                r6.<init>(r3, r8, r1)
                java.lang.String r8 = "bitmap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r8)
                java.lang.String r8 = "resultCallback"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
                com.oplus.aiunit.vision.jci$a r8 = r5.c
                if (r8 == 0) goto L_0x0084
                r8.cancel()
            L_0x0084:
                com.oplus.aiunit.vision.jab r8 = new com.oplus.aiunit.vision.jab
                com.oplus.aiunit.vision.m9b r3 = r5.b
                r8.<init>(r4, r3)
                java.lang.Object r3 = r5.f10793a
                com.oplus.aiunit.vision.rtl r3 = (com.oplus.aiunit.vision.rtl) r3
                com.oplus.aiunit.vision.o9b r4 = new com.oplus.aiunit.vision.o9b
                r4.<init>(r6)
                com.oplus.aiunit.vision.jci$a r8 = r3.d(r8, r4)
                r5.c = r8
            L_0x009a:
                java.lang.Object r8 = r1.getOrThrow()
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r1) goto L_0x00a7
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
            L_0x00a7:
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r1) goto L_0x00ae
                goto L_0x00b3
            L_0x00ae:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                goto L_0x00b3
            L_0x00b1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
            L_0x00b3:
                if (r8 != r0) goto L_0x00b6
                return r0
            L_0x00b6:
                kotlinx.coroutines.Dispatchers r8 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.MainCoroutineDispatcher r8 = com.oplus.aiunit.vision.tfj.i(r8)
                com.oplus.aiunit.vision.m50$e$a r1 = new com.oplus.aiunit.vision.m50$e$a
                com.oplus.aiunit.vision.m50 r3 = r7.this$0
                kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r4 = r7.$bitmap
                int r5 = r7.$code
                r6 = 0
                r1.<init>(r3, r4, r5, r6)
                r7.label = r2
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
                if (r7 != r0) goto L_0x00d1
                return r0
            L_0x00d1:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m50.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasFocus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$hasFocus = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[focusChange]:hasFocus->" + this.$hasFocus;
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $cropX;
        final /* synthetic */ Ref.IntRef $cropY;
        final /* synthetic */ Ref.FloatRef $originScaleRatio;
        final /* synthetic */ int[] $originalCropInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int[] iArr, Ref.FloatRef floatRef, Ref.IntRef intRef, Ref.IntRef intRef2) {
            super(0);
            this.$originalCropInfo = iArr;
            this.$originScaleRatio = floatRef;
            this.$cropX = intRef;
            this.$cropY = intRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPreCropRect]originalCropInfo[0]-[1]:" + this.$originalCropInfo[0] + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$originalCropInfo[1] + ",originScaleRatio-" + this.$originScaleRatio.element + ",cropX:Y->" + this.$cropX.element + FileHighlighter.PARAMS_DIVIDER + this.$cropY.element;
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int[] $preCropInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int[] iArr) {
            super(0);
            this.$preCropInfo = iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPreCropRect]preCropInfo[0]-[1]:" + this.$preCropInfo[0] + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$preCropInfo[1];
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "grantAuthorizationAndStart, context is null, finish";
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class k implements ei5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7041a;

        public k(m50 m50) {
            this.f7041a = m50;
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void a() {
            m50.h0(this.f7041a, 10, false);
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void b() {
            m50.h0(this.f7041a, 10, true);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class l implements ei5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7042a;

        public l(m50 m50) {
            this.f7042a = m50;
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void a() {
            m50.h0(this.f7042a, 6, false);
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void b() {
            m50.h0(this.f7042a, 6, true);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class m implements ei5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7043a;

        public m(m50 m50) {
            this.f7043a = m50;
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void a() {
            m50.h0(this.f7043a, 4, false);
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void b() {
            m50.h0(this.f7043a, 4, true);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ m50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(m50 m50) {
            super(0);
            this.this$0 = m50;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[init] isInited->"), this.this$0.x, " isIsPrivacyPolicyAlert");
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class o implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7044a;

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $alertType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$alertType = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "finish, alertType = " + this.$alertType;
            }
        }

        public o(m50 m50) {
            this.f7044a = m50;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            kg8.c("AiIdPhotoSheet", 3, new a(i));
            m50 m50 = this.f7044a;
            y2a y2a = m50.G.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            m50.G.c = null;
            if (i == 200) {
                m50.t0(1);
                m50.s0();
                return;
            }
            m50.e.n(null);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ m50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(m50 m50) {
            super(0);
            this.this$0 = m50;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[reset]:isRequestingPortraitArea->");
            sb.append(this.this$0.t == 4);
            return sb.toString();
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "summitSaveTask, bitmap is null!";
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class s implements r2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7045a;
        public final /* synthetic */ zd6.b b;

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ d60 $saveInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d60 d60) {
                super(0);
                this.$saveInfo = d60;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[saveInternal] saveInfo=" + this.$saveInfo;
            }
        }

        public s(m50 m50, zd6.b bVar) {
            this.f7045a = m50;
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.r2a
        public final void a(d60 d60) {
            zd6.b bVar = this.b;
            m50 m50 = this.f7045a;
            if (d60 != null) {
                kg8.c("AiIdPhotoSheet", 3, new a(d60));
                vn6 vn6 = m50.c;
                Bitmap bitmap = d60.f3123a;
                vn6.h.c(new gbj(vn6.c.v0(), new obj(new p1l(vn6.d, vn6.b.f11340a.c), false, false, d60.b, bitmap, vn6.n), null, new wn6(bVar)), new xn6(vn6, bVar));
                m50.i0(bVar, true);
            } else {
                m50.i0(bVar, false);
            }
            kge<Integer> kge = c9h.f2690a;
            c9h.f("save", false, null, m50.c0(), 6);
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showToastByCode]:NONE_TOAST code->" + this.$code;
        }
    }

    public static final void f0(int i2, m50 m50) {
        m50.getClass();
        if (s6o.j()) {
            m50.j0(i2);
        } else {
            t3c.a().post(new j50(i2, 0, m50));
        }
    }

    public static final boolean g0(int i2, m50 m50) {
        m50.getClass();
        switch (i2) {
            case 11000:
            case Renderer.MSG_ENABLE_VIDEO_RENDER_STUCK_DETECTOR /* 11001 */:
            case Renderer.MSG_SURFACE_VIEW_DESTROY /* 11002 */:
            case 11003:
            case 11004:
            case 11005:
            case 11006:
            case 11007:
                return true;
            default:
                return false;
        }
    }

    public static final void h0(m50 m50, int i2, boolean z) {
        rc6 rc6;
        zd6 zd6 = m50.e;
        m50 m502 = null;
        if (zd6 instanceof rc6) {
            rc6 = (rc6) zd6;
        } else {
            rc6 = null;
        }
        if (rc6 != null) {
            ljk ljk = rc6.g;
            if (ljk instanceof m50) {
                m502 = (m50) ljk;
            }
            if (m502 != null) {
                m502.p0(i2, z);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static void r0(int i2) {
        int i3;
        switch (i2) {
            case 11000:
            case 11005:
                i3 = R$string.picture3d_aiidphoto_poor_posture;
                break;
            case Renderer.MSG_ENABLE_VIDEO_RENDER_STUCK_DETECTOR /* 11001 */:
            case Renderer.MSG_SURFACE_VIEW_DESTROY /* 11002 */:
            case 11003:
            case 11004:
            case 11006:
            case 11007:
                i3 = R$string.picture3d_aiidphoto_toast_nonconformance_shooting;
                break;
            default:
                kg8.c("AiIdPhotoSheet", 3, new t(i2));
                i3 = 0;
                break;
        }
        if (i3 != 0) {
            kim.g(i3);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        this.v = true;
        super.D();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        if ((!r0.t) == true) goto L_0x0011;
     */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(boolean r12) {
        /*
            r11 = this;
            com.oplus.aiunit.vision.zd6 r0 = r11.e
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.oplus.aiunit.vision.pe6 r0 = r0.h
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.t
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r2 = r1
        L_0x0011:
            if (r2 == 0) goto L_0x0014
            return
        L_0x0014:
            java.lang.String r0 = "mPhotoView"
            java.lang.String r2 = "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState"
            if (r12 == 0) goto L_0x0068
            com.oplus.aiunit.vision.yyl r12 = new com.oplus.aiunit.vision.yyl
            com.oplus.aiunit.vision.y40 r3 = r11.c0()
            r4 = 0
            if (r3 == 0) goto L_0x0026
            android.graphics.Bitmap r3 = r3.f10082a
            goto L_0x0027
        L_0x0026:
            r3 = r4
        L_0x0027:
            r12.<init>(r3)
            com.oplus.aiunit.vision.vn6 r3 = r11.c
            com.oplus.aiunit.vision.vn6$g r3 = r3.b
            com.oplus.gallery.photoeditor.base.PhotoEditorView r5 = r11.d
            com.oplus.aiunit.vision.yyl r6 = r5.q
            r3.f = r6
            r5.d0(r12)
            com.oplus.aiunit.vision.zd6 r12 = r11.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r2)
            com.oplus.aiunit.vision.rc6 r12 = (com.oplus.aiunit.vision.rc6) r12
            com.oplus.aiunit.vision.g50 r12 = r12.X()
            com.oplus.gallery.photoeditor.base.PhotoEditorView r2 = r11.d
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.oplus.aiunit.vision.y40 r0 = new com.oplus.aiunit.vision.y40
            com.oplus.aiunit.vision.y40 r3 = r11.c0()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.graphics.Bitmap r6 = r3.f10082a
            com.oplus.aiunit.vision.rug r7 = com.oplus.aiunit.vision.rug.h
            com.oplus.aiunit.vision.p6f r8 = com.oplus.aiunit.vision.p6f.l
            r9 = 0
            com.oplus.aiunit.vision.vy4 r10 = r11.A
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            r12.b(r2, r0, r1)
            java.lang.String r11 = "compare"
            r12 = 14
            com.oplus.aiunit.vision.c9h.f(r11, r1, r4, r4, r12)
            goto L_0x008a
        L_0x0068:
            com.oplus.gallery.photoeditor.base.PhotoEditorView r12 = r11.d
            com.oplus.aiunit.vision.vn6 r3 = r11.c
            com.oplus.aiunit.vision.vn6$g r3 = r3.b
            com.oplus.aiunit.vision.yyl r3 = r3.f
            r12.d0(r3)
            com.oplus.aiunit.vision.zd6 r12 = r11.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r2)
            com.oplus.aiunit.vision.rc6 r12 = (com.oplus.aiunit.vision.rc6) r12
            com.oplus.aiunit.vision.g50 r12 = r12.X()
            com.oplus.gallery.photoeditor.base.PhotoEditorView r2 = r11.d
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.oplus.aiunit.vision.y40 r11 = r11.c0()
            r12.b(r2, r11, r1)
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m50.E(boolean):void");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        kg8.c("AiIdPhotoSheet", 3, p.INSTANCE);
        this.c.a(this.F);
    }

    @Override // com.oplus.aiunit.vision.n40, com.oplus.aiunit.vision.m40, com.oplus.aiunit.vision.ljk
    public final void G() {
        rc6 rc6;
        Bitmap bitmap;
        p40 p40;
        super.G();
        a aVar = this.s;
        if (aVar != null) {
            if (aVar.hasMessages(11)) {
                aVar.removeMessages(11);
            }
            this.s = null;
        }
        this.f.a(new b(this));
        c50 c50 = this.B;
        if (c50 != null) {
            if (c50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                c50 = null;
            }
            c50.getClass();
            kg8.c("AiIDPhotoManager", 3, f50.INSTANCE);
            c50.e = true;
            c60 c60 = c50.c;
            if (c60 != null) {
                c60.a();
            }
            c50.c = null;
            c50.d = null;
        }
        zd6 zd6 = this.e;
        if (zd6 instanceof rc6) {
            rc6 = (rc6) zd6;
        } else {
            rc6 = null;
        }
        if (!(rc6 == null || (p40 = rc6.w) == null)) {
            s9b s9b = p40.f;
            if (s9b != null) {
                s9b.f();
                s9b.l();
            }
            Bitmap bitmap2 = p40.k;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            p40.k = null;
        }
        y40 c0 = c0();
        if (!(c0 == null || (bitmap = c0.h) == null)) {
            bitmap.recycle();
        }
        y40 c02 = c0();
        if (c02 != null) {
            c02.h = null;
        }
        this.A.i = null;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean N(MotionEvent motionEvent) {
        if (!this.u) {
            return true;
        }
        return super.N(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void P(boolean z) {
        yyl yyl = this.g;
        if (yyl != null) {
            if (!z) {
                yyl.k(true);
            } else {
                yyl.j();
            }
            yyl yyl2 = this.c.b.e;
            if (yyl2 != null) {
                yyl2.j();
            }
            vn6.g gVar = this.c.b;
            gVar.e = null;
            yyl yyl3 = gVar.f;
            if (yyl3 != null) {
                yyl3.j();
            }
            this.c.b.f = null;
            PhotoEditorView photoEditorView = this.d;
            if (photoEditorView != null) {
                photoEditorView.t();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        pe6 pe6;
        rug rug;
        boolean z;
        int i2;
        super.S();
        zd6 zd6 = this.e;
        EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$1 = null;
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController");
        uc6 uc6 = (uc6) pe6;
        y40 c0 = c0();
        if (c0 != null) {
            rug = c0.d;
        } else {
            rug = null;
        }
        uc6.S = rug;
        if (rug == null || (i2 = rug.g) == 1 || i2 == 4 || i2 == 10001) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = uc6.R;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            arrayList = null;
        }
        if (((sl6) arrayList.get(2)).isEnable() == z) {
            ArrayList arrayList2 = uc6.R;
            if (arrayList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                arrayList2 = null;
            }
            ((sl6) arrayList2.get(2)).setEnable(!z);
            EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$12 = uc6.Q;
            if (editorAiIDPhotoUIController$initTabView$12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            } else {
                editorAiIDPhotoUIController$initTabView$1 = editorAiIDPhotoUIController$initTabView$12;
            }
            editorAiIDPhotoUIController$initTabView$1.Q(2);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.f.b(new rcj(this.d.q.f12773a), new na1.c(bVar) { // from class: com.oplus.aiunit.vision.i50
            public final /* synthetic */ zd6.b b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                c50 c50;
                BackgroundConfig backgroundConfig;
                p6f p6f;
                Bitmap bitmap = (Bitmap) obj;
                m50 m50 = m50.this;
                Intrinsics.checkNotNullParameter(m50, "this$0");
                zd6.b bVar2 = this.b;
                Intrinsics.checkNotNullParameter(bVar2, "$listener");
                if (bitmap == null) {
                    kg8.H("AiIdPhotoSheet", 3, m50.r.INSTANCE);
                    m50.i0(bVar2, false);
                }
                c50 c502 = m50.B;
                if (c502 != null) {
                    c50 = c502;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                    c50 = null;
                }
                Intrinsics.checkNotNull(bitmap);
                y40 c0 = m50.c0();
                if (c0 == null || (p6f = c0.e) == null) {
                    backgroundConfig = null;
                } else {
                    backgroundConfig = p6f.c;
                }
                m50.s sVar = new m50.s(m50, bVar2);
                c50.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(sVar, Constants.METHOD_CALLBACK);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new b50(sVar, c50, bitmap, backgroundConfig, null), 3, null);
            }
        });
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0028, code lost:
        if (r0 == false) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x004c, code lost:
        if (r0 == false) goto L_0x002a;
     */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            r1 = 0
            if (r0 != 0) goto L_0x0009
            goto L_0x00a7
        L_0x0009:
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            r2 = 0
            if (r0 == 0) goto L_0x0013
            com.oplus.aiunit.vision.rug r0 = r0.d
            goto L_0x0014
        L_0x0013:
            r0 = r2
        L_0x0014:
            r3 = 1
            if (r0 == 0) goto L_0x002d
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x0027
            com.oplus.aiunit.vision.rug r0 = r0.d
            if (r0 == 0) goto L_0x0027
            int r0 = r0.g
            if (r0 != 0) goto L_0x0027
            r0 = r3
            goto L_0x0028
        L_0x0027:
            r0 = r1
        L_0x0028:
            if (r0 != 0) goto L_0x002d
        L_0x002a:
            r1 = r3
            goto L_0x00a7
        L_0x002d:
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x0036
            com.oplus.aiunit.vision.p6f r0 = r0.e
            goto L_0x0037
        L_0x0036:
            r0 = r2
        L_0x0037:
            if (r0 == 0) goto L_0x004f
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x004b
            com.oplus.aiunit.vision.p6f r0 = r0.e
            if (r0 == 0) goto L_0x004b
            int r4 = com.oplus.gallery.photoeditor.R$drawable.picture3d_editor_ic_background_color_white_normal
            int r0 = r0.f8358a
            if (r0 != r4) goto L_0x004b
            r0 = r3
            goto L_0x004c
        L_0x004b:
            r0 = r1
        L_0x004c:
            if (r0 != 0) goto L_0x004f
            goto L_0x002a
        L_0x004f:
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x0058
            com.oplus.aiunit.vision.q6f r0 = r0.f
            goto L_0x0059
        L_0x0058:
            r0 = r2
        L_0x0059:
            if (r0 == 0) goto L_0x00a7
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x0068
            com.oplus.aiunit.vision.q6f r0 = r0.f
            if (r0 == 0) goto L_0x0068
            java.util.Map<com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry, java.lang.Integer> r0 = r0.b
            goto L_0x0069
        L_0x0068:
            r0 = r2
        L_0x0069:
            if (r0 == 0) goto L_0x0074
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0072
            goto L_0x0074
        L_0x0072:
            r0 = r1
            goto L_0x0075
        L_0x0074:
            r0 = r3
        L_0x0075:
            if (r0 != 0) goto L_0x00a7
            com.oplus.aiunit.vision.y40 r0 = r5.c0()
            if (r0 == 0) goto L_0x0083
            com.oplus.aiunit.vision.q6f r0 = r0.f
            if (r0 == 0) goto L_0x0083
            java.util.Map<com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry, java.lang.Integer> r2 = r0.b
        L_0x0083:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.util.Set r0 = r2.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x008e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00a7
            java.lang.Object r2 = r0.next()
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry r2 = (com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry) r2
            boolean r4 = r2.e()
            if (r4 == 0) goto L_0x008e
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry$BeautyState r2 = r2.m
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry$BeautyState r4 = com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry.BeautyState.DISABLE
            if (r2 == r4) goto L_0x008e
            goto L_0x002a
        L_0x00a7:
            com.oplus.aiunit.vision.zd6 r0 = r5.e
            boolean r5 = r5.y
            com.oplus.aiunit.vision.pe6 r0 = r0.h
            if (r0 == 0) goto L_0x00b5
            r0.p0(r1)
            r0.x0(r5)
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m50.W():void");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
        zd6 zd6 = this.e;
        if (zd6 != null) {
            zd6.H(false, false);
        }
        W();
    }

    @Override // com.oplus.aiunit.vision.uc6.a
    public final void a() {
        q0();
    }

    public final void i0(zd6.b bVar, boolean z) {
        if (s6o.j()) {
            q(bVar, z);
        } else {
            t3c.a().post(new Runnable(bVar, z) { // from class: com.oplus.aiunit.vision.l50
                public final /* synthetic */ zd6.b b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m50 m50 = m50.this;
                    Intrinsics.checkNotNullParameter(m50, "this$0");
                    m50.q(this.b, this.c);
                }
            });
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x006f, code lost:
        if (r7 != false) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j0(int r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.m50$c r0 = new com.oplus.aiunit.vision.m50$c
            r0.<init>(r7, r6)
            java.lang.String r1 = "AiIdPhotoSheet"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            boolean r0 = r6.v
            if (r0 == 0) goto L_0x0010
            return
        L_0x0010:
            r6.E = r7
            r0 = 8
            r6.t = r0
            switch(r7) {
                case 12000: goto L_0x0036;
                case 12001: goto L_0x0029;
                case 12002: goto L_0x001a;
                case 12003: goto L_0x001a;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x0043
        L_0x001a:
            com.oplus.aiunit.vision.zd6 r6 = r6.e
            if (r6 == 0) goto L_0x0093
            com.oplus.aiunit.vision.pe6 r6 = r6.h
            if (r6 == 0) goto L_0x0093
            r7 = 9
            r6.q0(r7)
            goto L_0x0093
        L_0x0029:
            com.oplus.aiunit.vision.zd6 r6 = r6.e
            if (r6 == 0) goto L_0x0093
            com.oplus.aiunit.vision.pe6 r6 = r6.h
            if (r6 == 0) goto L_0x0093
            r6.q0(r0)
            goto L_0x0093
        L_0x0036:
            com.oplus.aiunit.vision.zd6 r6 = r6.e
            if (r6 == 0) goto L_0x0093
            com.oplus.aiunit.vision.pe6 r6 = r6.h
            if (r6 == 0) goto L_0x0093
            r7 = 7
            r6.q0(r7)
            goto L_0x0093
        L_0x0043:
            com.oplus.aiunit.vision.q8h r7 = r6.b
            r0 = 2
            r3 = 0
            if (r7 == 0) goto L_0x0077
            android.content.Context r7 = r7.v0()
            if (r7 == 0) goto L_0x0077
            boolean r7 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d
            r4 = 1
            if (r7 == 0) goto L_0x0071
            boolean r7 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b()
            r5 = 4
            if (r7 == 0) goto L_0x005d
            r7 = r5
            goto L_0x0066
        L_0x005d:
            boolean r7 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d()
            if (r7 == 0) goto L_0x0065
            r7 = r0
            goto L_0x0066
        L_0x0065:
            r7 = r4
        L_0x0066:
            if (r7 != r0) goto L_0x006e
            int r7 = r6.w
            if (r7 != r5) goto L_0x006e
            r7 = r4
            goto L_0x006f
        L_0x006e:
            r7 = r3
        L_0x006f:
            if (r7 == 0) goto L_0x0077
        L_0x0071:
            com.oplus.aiunit.vision.q50 r7 = com.oplus.aiunit.vision.q50.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r1, r2, r7)
            r3 = r4
        L_0x0077:
            if (r3 == 0) goto L_0x0088
            com.oplus.aiunit.vision.m50$a r6 = r6.s
            if (r6 == 0) goto L_0x0093
            r7 = 11
            r6.removeMessages(r7)
            r0 = 1200(0x4b0, double:5.93E-321)
            r6.sendEmptyMessageDelayed(r7, r0)
            goto L_0x0093
        L_0x0088:
            com.oplus.aiunit.vision.zd6 r6 = r6.e
            if (r6 == 0) goto L_0x0093
            com.oplus.aiunit.vision.pe6 r6 = r6.h
            if (r6 == 0) goto L_0x0093
            r6.q0(r0)
        L_0x0093:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m50.j0(int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: android.graphics.Bitmap */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0(android.graphics.Bitmap r10, com.oplus.aiunit.vision.vy4 r11, int r12) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m50.k0(android.graphics.Bitmap, com.oplus.aiunit.vision.vy4, int):void");
    }

    @Override // com.oplus.aiunit.vision.uc6.a
    public final void l(boolean z) {
        this.u = z;
    }

    public final vy4 l0() {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        vy4 vy4 = this.A;
        int[] iArr = vy4.f;
        int[] iArr2 = vy4.h;
        Bitmap bitmap = vy4.i;
        if (bitmap != null) {
            i2 = bitmap.getWidth();
        } else {
            i2 = 1;
        }
        Bitmap bitmap2 = this.A.i;
        if (bitmap2 != null) {
            i3 = bitmap2.getHeight();
        } else {
            i3 = 1;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        if (iArr == null || iArr.length != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            float f2 = this.A.g;
            floatRef.element = f2;
            if (f2 == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                floatRef.element = 1.0f;
            }
            float f3 = floatRef.element;
            intRef.element = (int) (((float) iArr[0]) / f3);
            intRef2.element = (int) (((float) iArr[1]) / f3);
            kg8.c("AiIdPhotoSheet", 3, new h(iArr, floatRef, intRef, intRef2));
        }
        if (iArr2 != null && iArr2.length >= 2) {
            intRef.element += iArr2[0];
            intRef2.element += iArr2[1];
            kg8.c("AiIdPhotoSheet", 3, new i(iArr2));
        }
        return new vy4(intRef.element, intRef2.element, i2, i3, 0, this.A.i, 224);
    }

    public final void m0() {
        BaseActivity baseActivity;
        q8h q8h = this.b;
        if (q8h != null) {
            baseActivity = q8h.r0();
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            kg8.c("AiIdPhotoSheet", 3, j.INSTANCE);
            this.e.n(null);
            return;
        }
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0 wn0 = new wn0(aVar);
        wn0.a(new wwh(baseActivity, "authorize_ai_id_photo", com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_id_photo_statement, new k(this)));
        wn0.a(new bid(baseActivity, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_id_photo, 0, new l(this), 4));
        wn0.a(new j1d(baseActivity, R$string.picture3d_aiidphoto_dialog_mobile_network_use_title, R$string.picture3d_aiidphoto_cancel, R$string.picture3d_aiidphoto_dialog_btn_continue, new m(this)));
        wn0.c(this.H);
        wn0.b(this.G);
    }

    public final void n0() {
        pe6 pe6;
        pe6 pe62;
        uc6 uc6;
        xz1 xz1;
        if (this.x || CTAHelper.k()) {
            kg8.c("AiIdPhotoSheet", 3, new n(this));
            return;
        }
        zd6 zd6 = this.e;
        xz1.a aVar = null;
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        if (pe6 != null) {
            if (pe6 instanceof uc6) {
                ((uc6) pe6).G = this;
            }
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
            r86 r86 = ((rc6) zd6).b;
            if (r86 != null) {
                Intrinsics.checkNotNull(r86);
                this.x = true;
                if (this.s == null) {
                    this.s = new a(this);
                }
                pe6.y = new p50(this);
                Context applicationContext = this.b.v0().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                c50 c50 = new c50(applicationContext);
                Intrinsics.checkNotNullParameter(c50, "<set-?>");
                this.B = c50;
                zd6 zd62 = this.e;
                Intrinsics.checkNotNull(zd62, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
                rc6 rc6 = (rc6) zd62;
                c50 c502 = this.B;
                if (c502 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                    c502 = null;
                }
                rc6.getClass();
                Intrinsics.checkNotNullParameter(c502, "<set-?>");
                rc6.u = c502;
                p40 p40 = rc6.w;
                if (p40 != null) {
                    p40.d = c0();
                }
                zd6 zd63 = this.e;
                if (zd63 != null) {
                    pe62 = zd63.h;
                } else {
                    pe62 = null;
                }
                if (pe62 instanceof uc6) {
                    uc6 = (uc6) pe62;
                } else {
                    uc6 = null;
                }
                if (!(uc6 == null || (xz1 = uc6.e0) == null)) {
                    aVar = xz1.d;
                }
                Context t2 = t();
                Intrinsics.checkNotNullExpressionValue(t2, "getContext(...)");
                rc6.x = new yz1(new vz1(t2), aVar, new n50(this), new o50(this));
            }
            m0();
        }
    }

    public final boolean o0() {
        pe6 pe6;
        zd6 zd6 = this.e;
        uc6 uc6 = null;
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        if (pe6 instanceof uc6) {
            uc6 = (uc6) pe6;
        }
        if (uc6 != null) {
            return uc6.E0();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return !this.u;
    }

    public final void p0(int i2, boolean z) {
        kge<Integer> kge = c9h.f2690a;
        String str = this.C;
        int i3 = this.E;
        boolean o0 = o0();
        Intrinsics.checkNotNullParameter(str, "loadingTotalTime");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new w8h(o0, i2, i3, z, str, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        super.q(bVar, z);
        if (!z) {
            kim.g(com.oplus.gallery.basebiz.R$string.common_saving_failure);
            this.j = false;
        }
    }

    public final void q0() {
        boolean z;
        kg8.c("AiIdPhotoSheet", 3, new q(this));
        if (this.t == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            t0(1);
            s0();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void r(boolean z) {
        kg8.c("AiIdPhotoSheet", 3, new g(z));
        if (z) {
            n0();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        Unit unit;
        Bitmap bitmap;
        n4a n4a;
        lzl lzl;
        a02 a02;
        p40 b0;
        Bitmap bitmap2;
        if (this.z) {
            zd6 zd6 = this.e;
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
            p40 p40 = ((rc6) zd6).w;
            Unit unit2 = null;
            s9b s9b = null;
            sz1 sz1 = null;
            unit2 = null;
            if (p40 == null || (bitmap2 = p40.k) == null) {
                unit = null;
            } else {
                a0(bitmap2);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                y40 c0 = c0();
                if (!(c0 == null || (bitmap = c0.f10082a) == null)) {
                    a0(bitmap);
                    y40 c02 = c0();
                    Intrinsics.checkNotNull(c02);
                    q6f q6f = c02.f;
                    if (q6f != null) {
                        Map<BeautyEntry, Integer> map = q6f.b;
                        Intrinsics.checkNotNull(map);
                        m40.d0(map);
                        y40 c03 = c0();
                        Intrinsics.checkNotNull(c03);
                        this.g = new yyl(c03.f10082a);
                        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                            n4a = new q8j();
                        } else {
                            n4a = new g5j();
                        }
                        if (n4a.b() != BeautyFeatureType.IPU) {
                            p40 b02 = b0();
                            if (b02 != null) {
                                lzl = b02.a();
                            } else {
                                lzl = null;
                            }
                            if (lzl instanceof a02) {
                                a02 = (a02) lzl;
                            } else {
                                a02 = null;
                            }
                            if (a02 != null) {
                                tz1 tz1 = this.r;
                                if (tz1 != null) {
                                    sz1 = tz1.b();
                                }
                                a02.k(sz1, this.g, q6f.f8831a, q6f.b, this);
                            }
                        } else if (!(q6f.f8831a == null || (b0 = b0()) == null)) {
                            lzl a2 = b0.a();
                            if (a2 instanceof s9b) {
                                s9b = (s9b) a2;
                            }
                            if (s9b != null) {
                                o40 o40 = new o40(this);
                                Intrinsics.checkNotNullParameter(map, "beautyConfigMap");
                                s9b.r = o40;
                                s9b.i(new y9b(s9b, false, true, map));
                            }
                        }
                    }
                    unit2 = Unit.INSTANCE;
                }
                if (unit2 == null) {
                    kg8.H("AiIdPhotoSheet", 3, new r50(this));
                }
            }
            zd6 zd62 = this.e;
            Intrinsics.checkNotNull(zd62, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
            g50 X = ((rc6) zd62).X();
            PhotoEditorView photoEditorView = this.d;
            Intrinsics.checkNotNullExpressionValue(photoEditorView, "mPhotoView");
            X.b(photoEditorView, c0(), false);
            return;
        }
        this.z = true;
    }

    public final void s0() {
        pe6 pe6;
        int i2;
        this.t = 1;
        this.b.v0();
        zd6 zd6 = this.e;
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        if (NetworkMonitor.d) {
            kg8.c("AiIdPhotoSheet", 3, s50.INSTANCE);
            if (NetworkMonitor.b()) {
                i2 = 4;
            } else if (NetworkMonitor.d()) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            this.w = i2;
            this.t = 4;
            this.D = System.currentTimeMillis();
            c50 c50 = this.B;
            if (c50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                c50 = null;
            }
            Bitmap w = w(true);
            u50 u50 = new u50(this);
            c50.getClass();
            Intrinsics.checkNotNullParameter(u50, Constants.METHOD_CALLBACK);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new e50(c50, w, u50, null), 3, null);
        } else if (pe6 != null) {
            pe6.q0(3);
        }
    }

    public final void t0(int i2) {
        pe6 pe6;
        zd6 zd6 = this.e;
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        if (pe6 instanceof uc6) {
            ((uc6) pe6).I0(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiIdPhotoSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return this.y;
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class f implements vn6.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ m50 f7040a;

        /* compiled from: AiIDPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ m50 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(m50 m50) {
                super(0);
                this.this$0 = m50;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPreEffectTextureChanged]:isInited = " + this.this$0.x + " isCreated = " + this.this$0.n;
            }
        }

        public f(m50 m50) {
            this.f7040a = m50;
        }

        @Override // com.oplus.aiunit.vision.vn6.d
        public final void b(PreviewScreenNail previewScreenNail) {
            Intrinsics.checkNotNullParameter(previewScreenNail, "screenNail");
        }

        @Override // com.oplus.aiunit.vision.vn6.e
        public final void c(yyl yyl) {
            Intrinsics.checkNotNullParameter(yyl, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        }

        @Override // com.oplus.aiunit.vision.vn6.d
        public final void d(yyl yyl) {
            Intrinsics.checkNotNullParameter(yyl, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            m50 m50 = this.f7040a;
            kg8.c("AiIdPhotoSheet", 3, new a(m50));
            if (!m50.x && m50.n) {
                t3c.a().post(new x4i(m50, 6));
            }
        }

        @Override // com.oplus.aiunit.vision.vn6.d
        public final void a(yyl yyl) {
        }
    }
}
