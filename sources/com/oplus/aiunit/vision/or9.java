package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Size;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.MainThread;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: HdrImageRendererCompatLHDR.kt */
@SourceDebugExtension({"SMAP\nHdrImageRendererCompatLHDR.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageRendererCompatLHDR.kt\ncom/oplus/gallery/business/renderer/brighten/HdrImageRendererCompatLHDR\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1002:1\n29#2:1003\n81#3:1004\n1#4:1005\n84#5:1006\n*S KotlinDebug\n*F\n+ 1 HdrImageRendererCompatLHDR.kt\ncom/oplus/gallery/business/renderer/brighten/HdrImageRendererCompatLHDR\n*L\n419#1:1003\n419#1:1004\n865#1:1006\n*E\n"})
/* loaded from: classes8.dex */
public final class or9<RenderTarget, RenderContent> extends dw5<RenderTarget, RenderContent> implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnWindowFocusChangeListener, BaseActivity.b, u4a, uja {
    public static final long R;
    public static final /* synthetic */ int S = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final mr9 G;
    public boolean H;
    public jng O;
    public Rect P;
    public boolean Q;
    public pba k;
    public IBrightenSession l;
    public boolean m;
    public ViewTreeObserver q;
    public final Context r;
    public SurfaceControl s;
    public volatile boolean t;
    public View u;
    public final ux6 v;
    public final Choreographer w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int j = -1;
    public boolean n = true;
    public final Lazy o = LazyKt.lazy(f.INSTANCE);
    public final p p = new p(this, R);

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8181a;

        static {
            int[] iArr = new int[IBrightenSession.ChannelState.values().length];
            try {
                iArr[IBrightenSession.ChannelState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IBrightenSession.ChannelState.RECYCLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IBrightenSession.ChannelState.INVALIDATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IBrightenSession.ChannelState.RESET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8181a = iArr;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<handleContentSourceReady>, Renderer ");
            sb.append(this.this$0.j);
            sb.append(" isPhotoBrightenValid: ");
            return c21.b(sb, this.this$0.B, ", ignore.");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<handleContentSourceReady> Renderer index " + this.this$0.j + ", Local hdr photo session " + this.this$0.l + " created.";
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<handleContentSourceReady> Renderer index "), this.this$0.j, " session create success!");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<handleContentSourceReady> Renderer index "), this.this$0.j, " open session failed.");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_disable_local_hdr_layer", false, 6));
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ EdrFlags $edrFlag;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(or9<RenderTarget, RenderContent> or9, EdrFlags edrFlags) {
            super(0);
            this.this$0 = or9;
            this.$edrFlag = edrFlags;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<notifyEdrFlagChanged>, renderer index :" + this.this$0.j + " set edrFlags " + this.$edrFlag + " success.";
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ EdrFlags $edrFlag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(EdrFlags edrFlags) {
            super(0);
            this.$edrFlag = edrFlags;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<notifyEdrFlagChanged>, session is null when notify edr flag changed. " + this.$edrFlag;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.HdrImageRendererCompatLHDR$onChannelStateChanged$1", f = "HdrImageRendererCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(or9<RenderTarget, RenderContent> or9, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = or9;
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
                or9<RenderTarget, RenderContent> or9 = this.this$0;
                int i = or9.S;
                or9.X();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            or9<RenderTarget, RenderContent> or9 = this.this$0;
            int i = or9.S;
            or9.V();
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ boolean $enable;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(or9<RenderTarget, RenderContent> or9, boolean z, boolean z2) {
            super(0);
            this.this$0 = or9;
            this.$enable = z;
            this.$animated = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentBrightenEnableStateChange] " + this.this$0.j + " enable state " + this.$enable + ", animated: " + this.$animated;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(or9<RenderTarget, RenderContent> or9, boolean z) {
            super(0);
            this.this$0 = or9;
            this.$enable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onForceRefreshStateChange], Renderer " + this.this$0.j + ", force refresh " + this.$enable;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $valid;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(or9<RenderTarget, RenderContent> or9, boolean z) {
            super(0);
            this.this$0 = or9;
            this.$valid = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPageBrightenValidChange], Renderer " + this.this$0.j + " valid: " + this.$valid;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<onReleaseContent> Renderer index "), this.this$0.j, ", release content, need close the session.");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<onWindowFocusChanged> Renderer index "), this.this$0.j, ", onWindowFocusChanged should enable edr for recentapps or menu key pressed.");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class p extends agj {
        public final /* synthetic */ or9<RenderTarget, RenderContent> f;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(or9<RenderTarget, RenderContent> or9, long j) {
            super(j);
            this.f = or9;
        }

        @Override // com.oplus.aiunit.vision.agj
        public final void b() {
            kg8.b("HdrImageRendererCompatLHDR", 3, "onBurnInWarn.");
            this.f.getClass();
            if (this.f.t) {
                this.f.T(EdrFlags.DISABLE_HDR_IMAGE_ANIMATED);
                this.f.W();
            }
        }

        @Override // com.oplus.aiunit.vision.agj
        public final boolean c() {
            kg8.b("HdrImageRendererCompatLHDR", 3, "onHighlightScreen.");
            this.f.X();
            return true;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<startPresent>. index=" + this.this$0.j;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<startPresent> Renderer index "), this.this$0.j, ", Session is null when startPresent");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<stopPresent>. index=" + this.this$0.j;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(or9<RenderTarget, RenderContent> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<stopPresent> Renderer index "), this.this$0.j, ", Session is null when stopPresent");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.HdrImageRendererCompatLHDR$tryNotifyDrawableContentReady$1", f = "HdrImageRendererCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(or9<RenderTarget, RenderContent> or9, Continuation<? super u> continuation) {
            super(2, continuation);
            this.this$0 = or9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                or9<RenderTarget, RenderContent> or9 = this.this$0;
                int i = or9.S;
                or9.W();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.HdrImageRendererCompatLHDR$tryNotifyDrawableContentReady$3$1$1$1", f = "HdrImageRendererCompatLHDR.kt", i = {}, l = {754}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class v extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBrightenSession $brightenSession;
        final /* synthetic */ rba $hdrContent;
        int label;
        final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

        /* compiled from: HdrImageRendererCompatLHDR.kt */
        @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.HdrImageRendererCompatLHDR$tryNotifyDrawableContentReady$3$1$1$1$1", f = "HdrImageRendererCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ IBrightenSession $brightenSession;
            final /* synthetic */ rba $hdrContent;
            final /* synthetic */ Bitmap $sharedBitmap;
            int label;
            final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

            /* compiled from: HdrImageRendererCompatLHDR.kt */
            /* renamed from: com.oplus.aiunit.vision.or9$v$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0373a extends Lambda implements Function0<Unit> {
                final /* synthetic */ IBrightenSession $brightenSession;
                final /* synthetic */ rba $hdrContent;
                final /* synthetic */ Bitmap $sharedBitmap;
                final /* synthetic */ or9<RenderTarget, RenderContent> this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0373a(or9<RenderTarget, RenderContent> or9, IBrightenSession iBrightenSession, Bitmap bitmap, rba rba) {
                    super(0);
                    this.this$0 = or9;
                    this.$brightenSession = iBrightenSession;
                    this.$sharedBitmap = bitmap;
                    this.$hdrContent = rba;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    or9<RenderTarget, RenderContent> or9 = this.this$0;
                    IBrightenSession iBrightenSession = this.$brightenSession;
                    Bitmap bitmap = this.$sharedBitmap;
                    rba rba = this.$hdrContent;
                    int i = or9.S;
                    or9.getClass();
                    qi8.b("HdrImageRendererCompatLHDR.updateHdrImageContent", new ur9(iBrightenSession, bitmap, rba, or9));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(or9<RenderTarget, RenderContent> or9, IBrightenSession iBrightenSession, Bitmap bitmap, rba rba, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = or9;
                this.$brightenSession = iBrightenSession;
                this.$sharedBitmap = bitmap;
                this.$hdrContent = rba;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$brightenSession, this.$sharedBitmap, this.$hdrContent, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.b("HdrImageRendererCompatLHDR.updateLocalHdrContent", new C0373a(this.this$0, this.$brightenSession, this.$sharedBitmap, this.$hdrContent));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: HdrImageRendererCompatLHDR.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Bitmap> {
            final /* synthetic */ rba $hdrContent;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(rba rba) {
                super(0);
                this.$hdrContent = rba;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Bitmap invoke() {
                return this.$hdrContent.f().asShared();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(IBrightenSession iBrightenSession, rba rba, or9<RenderTarget, RenderContent> or9, Continuation<? super v> continuation) {
            super(2, continuation);
            this.$brightenSession = iBrightenSession;
            this.$hdrContent = rba;
            this.this$0 = or9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.$brightenSession, this.$hdrContent, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$brightenSession.a5(this.$hdrContent.getMetadata())) {
                    kg8.l("HdrImageRendererCompatLHDR", 3, "<tryNotifyDrawableContentReady> Do not display local hdr effect picture!", null);
                    return Unit.INSTANCE;
                } else if (this.$hdrContent.f().isRecycled()) {
                    return Unit.INSTANCE;
                } else {
                    Object b2 = qi8.b("HdrImageRendererCompatLHDR.hdrContent.grayImage.asShared", new b(this.$hdrContent));
                    Intrinsics.checkNotNullExpressionValue(b2, "trace(...)");
                    Bitmap bitmap = (Bitmap) b2;
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    a aVar = new a(this.this$0, this.$brightenSession, bitmap, this.$hdrContent, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((v) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i2;
        if (bi8.j()) {
            i2 = 1;
        } else {
            i2 = 60;
        }
        R = ((long) i2) * 5000;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public or9(zv5<RenderTarget, RenderContent> zv5) {
        super(zv5);
        Context context;
        Context context2;
        Intrinsics.checkNotNullParameter(zv5, "wrappedRender");
        new Size(0, 0);
        View R2 = R();
        if (R2 == null || (context2 = R2.getContext()) == null) {
            context = null;
        } else {
            context = context2.getApplicationContext();
        }
        this.r = context;
        this.v = new ux6(0);
        this.w = Choreographer.getInstance();
        this.B = true;
        this.G = new mr9(this);
    }

    public static void U(or9 or9, int i2) {
        boolean z;
        boolean z2 = false;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if (z) {
            if (or9.t) {
                if (z2 && or9.A) {
                    or9.E = true;
                    kg8.x("HdrImageRendererCompatLHDR", 3, new sr9(or9));
                    return;
                }
            } else {
                return;
            }
        }
        View R2 = or9.R();
        if (R2 != null) {
            OneShotPreDrawListener.add(R2, new rr9(R2, or9));
        }
        View R3 = or9.R();
        if (R3 != null) {
            R3.invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        super.I(function1);
        V();
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        Unit unit;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        super.M(function1);
        kg8.c("HdrImageRendererCompatLHDR", 3, new q(this));
        if (this.t) {
            this.F = true;
            IBrightenSession iBrightenSession = this.l;
            if (iBrightenSession != null) {
                iBrightenSession.K2(EdrFlags.ENABLE_HDR_IMAGE_ANIMATED);
            }
        }
        synchronized (this) {
            this.z = true;
            IBrightenSession iBrightenSession2 = this.l;
            if (iBrightenSession2 != null) {
                iBrightenSession2.D3(IBrightenSession.SessionEvent.START_PRESENTED);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("HdrImageRendererCompatLHDR", 3, null, new r(this), 4);
            }
            Unit unit2 = Unit.INSTANCE;
        }
        U(this, 3);
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        IBrightenSession.ChannelState channelState;
        Unit unit;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        super.N(function1);
        kg8.c("HdrImageRendererCompatLHDR", 3, new s(this));
        this.z = false;
        IBrightenSession iBrightenSession = this.l;
        if (iBrightenSession != null) {
            channelState = iBrightenSession.U2();
        } else {
            channelState = null;
        }
        if (channelState == IBrightenSession.ChannelState.RECYCLING) {
            this.x = false;
            W();
        }
        IBrightenSession iBrightenSession2 = this.l;
        if (iBrightenSession2 != null) {
            iBrightenSession2.D3(IBrightenSession.SessionEvent.STOP_PRESENTED);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("HdrImageRendererCompatLHDR", 3, null, new t(this), 4);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5
    public final void O(int i2, View view, tx0 tx0) {
        IBrightenSession.ChannelState channelState;
        Intrinsics.checkNotNullParameter(view, "parent");
        Intrinsics.checkNotNullParameter(tx0, "animationControl");
        super.O(i2, view, tx0);
        if (this.j != i2 || !Intrinsics.areEqual(this.u, view) || !e3b.e(tx0.h(), this.O)) {
            this.j = i2;
            this.u = view;
            hkh h2 = tx0.h();
            xgc xgc = this.v.e;
            Intrinsics.checkNotNullParameter(h2, "<this>");
            if (xgc == null) {
                xgc = xgc.c();
            }
            xgc.reset();
            xgc.X(h2.c, h2.d);
            xgc.s(h2.f5123a, h2.b);
            xgc.n(h2.e);
            Intrinsics.checkNotNullExpressionValue(xgc, "apply(...)");
            hkh h3 = tx0.h();
            Intrinsics.checkNotNullParameter(h3, "<this>");
            this.O = new jng(h3);
            IBrightenSession iBrightenSession = this.l;
            if (iBrightenSession != null) {
                channelState = iBrightenSession.U2();
            } else {
                channelState = null;
            }
            if (channelState != IBrightenSession.ChannelState.RECYCLING) {
                U(this, 3);
            }
        }
    }

    public final void P() {
        Choreographer choreographer = this.w;
        mr9 mr9 = this.G;
        choreographer.removeFrameCallback(mr9);
        choreographer.postFrameCallback(mr9);
        this.A = true;
    }

    public final rba Q() {
        Object k2 = super.k();
        if (k2 instanceof rba) {
            return (rba) k2;
        }
        return null;
    }

    public final View R() {
        RenderTarget v2 = v();
        if (v2 instanceof View) {
            return (View) v2;
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008f, code lost:
        if (r5 == null) goto L_0x0091;
     */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S() {
        /*
            r7 = this;
            boolean r0 = r7.B
            r1 = 3
            java.lang.String r2 = "HdrImageRendererCompatLHDR"
            if (r0 != 0) goto L_0x0010
            com.oplus.aiunit.vision.or9$b r0 = new com.oplus.aiunit.vision.or9$b
            r0.<init>(r7)
            com.oplus.aiunit.vision.kg8.x(r2, r1, r0)
            return
        L_0x0010:
            android.view.View r0 = r7.R()
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L_0x0091
            android.view.SurfaceControl r0 = com.oplus.aiunit.vision.wx6.b(r0)
            if (r0 == 0) goto L_0x0091
            boolean r5 = r7.m
            if (r5 != 0) goto L_0x0088
            android.content.Context r5 = r7.r
            if (r5 == 0) goto L_0x003f
            android.content.Context r5 = r5.getApplicationContext()
            boolean r6 = r5 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r6 == 0) goto L_0x0031
            com.oplus.gallery.framework.app.GalleryApplication r5 = (com.oplus.gallery.framework.app.GalleryApplication) r5
            goto L_0x0032
        L_0x0031:
            r5 = r3
        L_0x0032:
            if (r5 == 0) goto L_0x003b
            java.lang.Class<com.oplus.aiunit.vision.pba> r6 = com.oplus.aiunit.vision.pba.class
            java.lang.AutoCloseable r5 = r5.a(r6)
            goto L_0x003c
        L_0x003b:
            r5 = r3
        L_0x003c:
            com.oplus.aiunit.vision.pba r5 = (com.oplus.aiunit.vision.pba) r5
            goto L_0x0040
        L_0x003f:
            r5 = r3
        L_0x0040:
            r7.k = r5
            if (r5 == 0) goto L_0x0080
            com.oplus.gallery.framework.abilities.hardware.f r5 = r5.v5()
            if (r5 == 0) goto L_0x0080
            com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r6 = com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene.PHOTO_PAGE_HDR
            com.oplus.aiunit.vision.xe2 r5 = r5.a(r6)
            com.oplus.aiunit.vision.or9$c r6 = new com.oplus.aiunit.vision.or9$c
            r6.<init>(r7)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r6)
            r7.m = r4
            r7.s = r0
            com.oplus.aiunit.vision.pba r6 = r7.k
            if (r6 == 0) goto L_0x0069
            com.oplus.gallery.framework.abilities.hardware.f r6 = r6.v5()
            if (r6 == 0) goto L_0x0069
            r6.p(r0, r7)
        L_0x0069:
            android.view.View r6 = r7.R()
            if (r6 == 0) goto L_0x0074
            android.view.AttachedSurfaceControl r6 = r6.getRootSurfaceControl()
            goto L_0x0075
        L_0x0074:
            r6 = r3
        L_0x0075:
            r5.d = r6
            com.oplus.aiunit.vision.g67 r6 = new com.oplus.aiunit.vision.g67
            r6.<init>(r4, r7, r5)
            r5.Y6(r0, r6)
            goto L_0x008f
        L_0x0080:
            java.lang.String r0 = "<handleContentSourceReady> Can't create brighten session."
            com.oplus.aiunit.vision.kg8.l(r2, r1, r0, r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L_0x008f
        L_0x0088:
            java.lang.String r0 = "<handleContentSourceReady> Session already created, ingore this request."
            com.oplus.aiunit.vision.kg8.w(r2, r1, r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x008f:
            if (r5 != 0) goto L_0x0098
        L_0x0091:
            java.lang.String r0 = "<handleContentSourceReady> SurfaceControl is null when create session."
            com.oplus.aiunit.vision.kg8.l(r2, r1, r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0098:
            boolean r0 = r7.Q
            if (r0 != 0) goto L_0x00cd
            r7.Q = r4
            android.view.View r0 = r7.R()
            if (r0 == 0) goto L_0x00b2
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L_0x00b2
            r7.q = r0
            r0.addOnWindowFocusChangeListener(r7)
            r0.addOnScrollChangedListener(r7)
        L_0x00b2:
            com.oplus.aiunit.vision.or9$p r0 = r7.p
            r0.e()
            android.view.View r0 = r7.u
            if (r0 == 0) goto L_0x00c0
            android.content.Context r0 = r0.getContext()
            goto L_0x00c1
        L_0x00c0:
            r0 = r3
        L_0x00c1:
            boolean r1 = r0 instanceof com.oplus.gallery.basebiz.uikit.activity.BaseActivity
            if (r1 == 0) goto L_0x00c8
            r3 = r0
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r3
        L_0x00c8:
            if (r3 == 0) goto L_0x00cd
            r3.L(r7)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.or9.S():void");
    }

    @MainThread
    public final void T(EdrFlags edrFlags) {
        Unit unit;
        boolean z;
        Unit unit2;
        IBrightenSession iBrightenSession = this.l;
        if (iBrightenSession != null) {
            IBrightenSession.ChannelState U2 = iBrightenSession.U2();
            if (U2 != IBrightenSession.ChannelState.ACTIVE) {
                kg8.w("HdrImageRendererCompatLHDR", 3, "<notifyEdrFlagChanged>, current Channel state is " + U2 + ", will ignore set flag active.");
                return;
            }
            if (edrFlags == EdrFlags.ENABLE_HDR_IMAGE_ANIMATED) {
                z = true;
            } else {
                z = false;
            }
            this.F = z;
            iBrightenSession.K2(edrFlags);
            View R2 = R();
            if (R2 != null) {
                R2.invalidate();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                kg8.l("HdrImageRendererCompatLHDR", 3, "<notifyEdrFlagChanged>, presentation is null when invalidate after notifyEdrFlag.", null);
            }
            kg8.x("HdrImageRendererCompatLHDR", 3, new g(this, edrFlags));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("HdrImageRendererCompatLHDR", 3, null, new h(edrFlags), 4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x009a  */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V() {
        /*
            r5 = this;
            boolean r0 = r5.Q
            r1 = 0
            if (r0 == 0) goto L_0x0037
            android.view.ViewTreeObserver r0 = r5.q
            if (r0 == 0) goto L_0x0019
            boolean r2 = r0.isAlive()
            if (r2 == 0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            if (r0 == 0) goto L_0x0019
            r0.removeOnScrollChangedListener(r5)
            r0.removeOnWindowFocusChangeListener(r5)
        L_0x0019:
            r5.q = r1
            com.oplus.aiunit.vision.or9$p r0 = r5.p
            r0.d()
            android.view.View r0 = r5.u
            if (r0 == 0) goto L_0x0029
            android.content.Context r0 = r0.getContext()
            goto L_0x002a
        L_0x0029:
            r0 = r1
        L_0x002a:
            boolean r2 = r0 instanceof com.oplus.gallery.basebiz.uikit.activity.BaseActivity
            if (r2 == 0) goto L_0x0031
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r0
            goto L_0x0032
        L_0x0031:
            r0 = r1
        L_0x0032:
            if (r0 == 0) goto L_0x0037
            r0.c0(r5)
        L_0x0037:
            r0 = 0
            r5.Q = r0
            com.oplus.aiunit.vision.or9$n r2 = new com.oplus.aiunit.vision.or9$n
            r2.<init>(r5)
            java.lang.String r3 = "HdrImageRendererCompatLHDR"
            r4 = 3
            com.oplus.aiunit.vision.kg8.x(r3, r4, r2)
            com.oplus.aiunit.vision.qr9 r2 = new com.oplus.aiunit.vision.qr9
            r2.<init>(r5)
            com.oplus.aiunit.vision.kg8.c(r3, r4, r2)
            boolean r2 = r5.n
            if (r2 == 0) goto L_0x0070
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r2 = r5.l
            if (r2 == 0) goto L_0x005a
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r2 = r2.U2()
            goto L_0x005b
        L_0x005a:
            r2 = r1
        L_0x005b:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r3 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.RECYCLING
            if (r2 == r3) goto L_0x0070
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r2 = r5.l
            if (r2 == 0) goto L_0x0068
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r2 = r2.U2()
            goto L_0x0069
        L_0x0068:
            r2 = r1
        L_0x0069:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r3 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE
            if (r2 != r3) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r2 = r0
            goto L_0x0071
        L_0x0070:
            r2 = 1
        L_0x0071:
            if (r2 == 0) goto L_0x0076
            r5.W()
        L_0x0076:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r2 = r5.l
            if (r2 == 0) goto L_0x007d
            r2.close()
        L_0x007d:
            r5.l = r1
            r5.m = r0
            r5.t = r0
            android.view.SurfaceControl r2 = r5.s
            if (r2 == 0) goto L_0x0094
            com.oplus.aiunit.vision.pba r3 = r5.k
            if (r3 == 0) goto L_0x0094
            com.oplus.gallery.framework.abilities.hardware.f r3 = r3.v5()
            if (r3 == 0) goto L_0x0094
            r3.s(r2, r5)
        L_0x0094:
            r5.s = r1
            com.oplus.aiunit.vision.pba r2 = r5.k
            if (r2 == 0) goto L_0x009d
            r2.close()
        L_0x009d:
            r5.k = r1
            r5.x = r0
            r5.y = r0
            android.view.Choreographer r0 = r5.w
            com.oplus.aiunit.vision.mr9 r5 = r5.G
            r0.removeFrameCallback(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.or9.V():void");
    }

    @MainThread
    public final void W() {
        this.v.b();
        IBrightenSession iBrightenSession = this.l;
        if (iBrightenSession != null) {
            IBrightenSession.a.a(iBrightenSession, this.v, null, 6);
        }
        IBrightenSession iBrightenSession2 = this.l;
        if (iBrightenSession2 != null) {
            iBrightenSession2.reset();
        }
        this.t = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0088, code lost:
        if (r11 == null) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void X() {
        /*
            r11 = this;
            boolean r0 = r11.t
            r1 = 0
            if (r0 != 0) goto L_0x001b
            com.oplus.aiunit.vision.rba r0 = r11.Q()
            if (r0 == 0) goto L_0x001b
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r0 = r11.l
            if (r0 == 0) goto L_0x0014
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r0 = r0.U2()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r2 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE
            if (r0 != r2) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            java.lang.String r2 = "HdrImageRendererCompatLHDR"
            r3 = 3
            if (r0 != 0) goto L_0x0029
            com.oplus.aiunit.vision.pr9 r4 = new com.oplus.aiunit.vision.pr9
            r4.<init>(r11)
            com.oplus.aiunit.vision.kg8.x(r2, r3, r4)
        L_0x0029:
            com.oplus.aiunit.vision.y41 r5 = com.oplus.aiunit.vision.y41.f12395a
            if (r0 != 0) goto L_0x0060
            java.lang.Object r0 = super.k()
            if (r0 == 0) goto L_0x005f
            com.oplus.aiunit.vision.rba r0 = r11.Q()
            if (r0 != 0) goto L_0x005f
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r0 = r11.l
            if (r0 == 0) goto L_0x0042
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r0 = r0.U2()
            goto L_0x0043
        L_0x0042:
            r0 = r1
        L_0x0043:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession$ChannelState r4 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.ChannelState.ACTIVE
            if (r0 != r4) goto L_0x005f
            java.lang.String r0 = "<tryNotifyDrawableContentReady>, set invisible for parse local hdr content failed."
            com.oplus.aiunit.vision.kg8.G(r3, r2, r0)
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = r0.getImmediate()
            r7 = 0
            com.oplus.aiunit.vision.or9$u r8 = new com.oplus.aiunit.vision.or9$u
            r8.<init>(r11, r1)
            r9 = 2
            r10 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
        L_0x005f:
            return
        L_0x0060:
            r0 = 5
            java.lang.String r4 = "<tryNotifyDrawableContentReady> Prepare notify drawable content ready."
            com.oplus.aiunit.vision.kg8.b(r2, r0, r4)
            android.view.SurfaceControl r0 = r11.s
            if (r0 == 0) goto L_0x0093
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r0 = r11.l
            if (r0 == 0) goto L_0x008a
            com.oplus.aiunit.vision.rba r4 = r11.Q()
            if (r4 == 0) goto L_0x0087
            kotlinx.coroutines.Dispatchers r6 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r6 = com.oplus.aiunit.vision.tfj.b(r6)
            r7 = 0
            com.oplus.aiunit.vision.or9$v r8 = new com.oplus.aiunit.vision.or9$v
            r8.<init>(r0, r4, r11, r1)
            r9 = 2
            r10 = 0
            kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            goto L_0x0088
        L_0x0087:
            r11 = r1
        L_0x0088:
            if (r11 != 0) goto L_0x0091
        L_0x008a:
            java.lang.String r11 = "<tryNotifyDrawableContentReady> Session is null when notify drawable content ready."
            com.oplus.aiunit.vision.kg8.l(r2, r3, r11, r1)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x0091:
            if (r11 != 0) goto L_0x009a
        L_0x0093:
            java.lang.String r11 = "<tryNotifyDrawableContentReady> SurfaceControl is null when notify drawable content ready."
            com.oplus.aiunit.vision.kg8.l(r2, r3, r11, r1)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.or9.X():void");
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void b() {
        U(this, 3);
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void c(boolean z) {
        kg8.c("HdrImageRendererCompatLHDR", 3, new l(this, z));
        this.y = z;
        if (z) {
            P();
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void g(boolean z) {
        this.D = z;
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void h(Rect rect) {
        if (!Intrinsics.areEqual(this.P, rect)) {
            if (rect == null) {
                this.P = null;
            } else {
                this.P = new Rect(rect);
            }
            U(this, 3);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final RenderContent k() {
        return (RenderContent) super.k();
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void o(boolean z, boolean z2) {
        EdrFlags edrFlags;
        kg8.c("HdrImageRendererCompatLHDR", 3, new k(this, z, z2));
        if (z2) {
            edrFlags = EdrFlags.ENABLE_HDR_IMAGE_ANIMATED;
        } else {
            edrFlags = EdrFlags.ENABLE_HDR_IMAGE;
        }
        T(edrFlags);
        this.C = !z;
        U(this, 3);
    }

    @Override // com.oplus.aiunit.vision.tha
    public final void onPageScrollStateChanged(int i2) {
        boolean z;
        kg8.w("HdrImageRendererCompatLHDR", 3, "onPageScrollStateChanged. state=" + i2);
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        U(this, 3);
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z && this.H) {
            kg8.x("HdrImageRendererCompatLHDR", 3, new o(this));
            X();
            this.H = false;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        kg8.w("HdrImageRendererCompatLHDR", 3, "Renderer index " + this.j + ", receive channel state change " + channelState);
        int i2 = a.f8181a[channelState.ordinal()];
        y41 y41 = y41.f12395a;
        boolean z = false;
        if (i2 == 1) {
            this.x = false;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new i(this, null), 2, null);
        } else if (i2 != 2) {
            if (i2 == 4) {
                j jVar = new j(this);
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null && mainLooper.isCurrentThread()) {
                    z = true;
                }
                if (z) {
                    jVar.invoke();
                } else {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new nr9(jVar, null), 2, null);
                }
            }
        } else if (!this.z) {
            this.x = false;
        } else {
            this.x = true;
            P();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
    public final void q(BaseActivity.InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "type");
        if (interactionType == BaseActivity.InteractionType.TOUCH) {
            this.p.a();
        }
    }

    @Override // com.oplus.aiunit.vision.qda
    public final void s(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        this.H = true;
        T(EdrFlags.DISABLE_HDR_IMAGE);
        W();
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final void t(RenderContent rendercontent) {
        Drawable drawable;
        super.t(rendercontent);
        Unit unit = null;
        if (rendercontent instanceof Drawable) {
            drawable = (Drawable) rendercontent;
        } else {
            drawable = null;
        }
        ux6 ux6 = this.v;
        if (drawable != null) {
            Size size = new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Size size2 = new Size(size.getWidth(), size.getHeight());
            ux6.getClass();
            Intrinsics.checkNotNullParameter(size2, "<set-?>");
            ux6.f11012a = size2;
            ux6.b = xv5.b(drawable);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Size size3 = new Size(0, 0);
            Size size4 = new Size(size3.getWidth(), size3.getHeight());
            ux6.getClass();
            Intrinsics.checkNotNullParameter(size4, "<set-?>");
            ux6.f11012a = size4;
        }
        X();
        if (rendercontent != null) {
            S();
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        if (!z) {
            kg8.w("HdrImageRendererCompatLHDR", 3, "onReleaseRenderer, realRelease " + z);
            V();
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    @MainThread
    public final void x(boolean z) {
        kg8.c("HdrImageRendererCompatLHDR", 3, new m(this, z));
        this.B = z;
        if (z) {
            S();
            return;
        }
        W();
        V();
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
    }
}
