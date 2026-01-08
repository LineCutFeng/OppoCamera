package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrModeManager.kt */
@SourceDebugExtension({"SMAP\nHdrModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrModeManager.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/HdrModeManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n13309#2,2:345\n96#3,2:347\n99#3,10:350\n1#4:349\n*S KotlinDebug\n*F\n+ 1 HdrModeManager.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/HdrModeManager\n*L\n93#1:345,2\n215#1:347,2\n215#1:350,10\n*E\n"})
/* loaded from: classes10.dex */
public final class es9 implements tba, ViewTreeObserver.OnWindowFocusChangeListener, BaseActivity.b {
    public static final long l;
    public static final /* synthetic */ int m = 0;

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<EditingSurfaceView> f3827a;
    public final WeakReference<BaseActivity> b;
    public final b c;
    public final jna[] d;
    public jna e;
    public final Lazy f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final a j;
    public final com.oplus.gallery.foundation.uikit.broadcast.bus.a k;

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends agj {
        public final Function1<es9, Boolean> f;
        public final Function1<es9, Unit> g;
        public final WeakReference<es9> h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(es9 es9, f fVar, g gVar, long j) {
            super(j);
            Intrinsics.checkNotNullParameter(es9, "hdrModeManager");
            Intrinsics.checkNotNullParameter(fVar, "onHighlightScreen");
            Intrinsics.checkNotNullParameter(gVar, "onBurnInWarn");
            this.f = fVar;
            this.g = gVar;
            this.h = new WeakReference<>(es9);
        }

        @Override // com.oplus.aiunit.vision.agj
        public final void b() {
            es9 es9 = this.h.get();
            if (es9 != null) {
                this.g.invoke(es9);
            }
        }

        @Override // com.oplus.aiunit.vision.agj
        public final boolean c() {
            es9 es9 = this.h.get();
            if (es9 != null) {
                return this.f.invoke(es9).booleanValue();
            }
            return false;
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3828a = true;
        public boolean b = true;
        public boolean c = true;
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ es9 this$0;

        /* compiled from: HdrModeManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $reason;
            final /* synthetic */ es9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, es9 es9) {
                super(0);
                this.$reason = str;
                this.this$0 = es9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "rendererReceiver: Receive key event reason " + this.$reason + ", shouldReattach: " + this.this$0.g;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(es9 es9) {
            super(1);
            this.this$0 = es9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "reason");
            kg8.c("HdrModeManager", 3, new a(str, this.this$0));
            es9 es9 = this.this$0;
            if (!es9.g) {
                es9.g = true;
                es9.g(es9);
            }
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("local_hdr_switch_read", false, false));
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasFocus;
        final /* synthetic */ es9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, es9 es9) {
            super(0);
            this.$hasFocus = z;
            this.this$0 = es9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onWindowFocusChanged " + this.$hasFocus + ", " + this.this$0.g;
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<es9, Boolean> {
        public static final f INSTANCE = new f();

        /* compiled from: HdrModeManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onHighlightScreen: is trigger.";
            }
        }

        public f() {
            super(1);
        }

        public final Boolean invoke(es9 es9) {
            Intrinsics.checkNotNullParameter(es9, "$this$$receiver");
            kg8.c("HdrModeManager", 3, a.INSTANCE);
            es9.g = true;
            if (es9.h) {
                es9.h = false;
                for (jna jna : es9.d) {
                    jna.d(false);
                }
            }
            b bVar = es9.c;
            bVar.f3828a = true;
            bVar.b = true;
            bVar.c = true;
            es9.h();
            return Boolean.valueOf(((Boolean) es9.f.getValue()).booleanValue());
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<es9, Unit> {
        public static final g INSTANCE = new g();

        /* compiled from: HdrModeManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onBurnInWarn: is in warn.";
            }
        }

        public g() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(es9 es9) {
            invoke(es9);
            return Unit.INSTANCE;
        }

        public final void invoke(es9 es9) {
            Intrinsics.checkNotNullParameter(es9, "$this$$receiver");
            kg8.c("HdrModeManager", 3, a.INSTANCE);
            if (!es9.h) {
                es9.h = true;
                for (jna jna : es9.d) {
                    jna.d(true);
                }
            }
            es9.g(es9);
        }
    }

    /* compiled from: HdrModeManager.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startChildShow: is called.";
        }
    }

    static {
        int i;
        if (bi8.j()) {
            i = 1;
        } else {
            i = 60;
        }
        l = ((long) i) * 5000;
    }

    public es9(EditingSurfaceView editingSurfaceView) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(editingSurfaceView, "view");
        this.f3827a = new WeakReference<>(editingSurfaceView);
        Context context = editingSurfaceView.getContext();
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        this.b = new WeakReference<>(baseActivity);
        b bVar = new b();
        this.c = bVar;
        this.d = new jna[]{new ql4(), new ey5(editingSurfaceView, bVar), new bgn(), new ihj()};
        this.f = LazyKt.lazy(d.INSTANCE);
        this.j = new a(this, f.INSTANCE, g.INSTANCE, l);
        this.k = new com.oplus.gallery.foundation.uikit.broadcast.bus.a(new c(this), new String[]{"homekey", "recentapps"});
    }

    public static final void g(es9 es9) {
        es9.getClass();
        kg8.c("HdrModeManager", 3, is9.INSTANCE);
        WeakReference<EditingSurfaceView> weakReference = es9.f3827a;
        EditingSurfaceView editingSurfaceView = weakReference.get();
        if (editingSurfaceView != null) {
            editingSurfaceView.a(new v92(es9, 5));
        }
        EditingSurfaceView editingSurfaceView2 = weakReference.get();
        if (editingSurfaceView2 != null) {
            editingSurfaceView2.b();
        }
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void b() {
        if (((Boolean) this.f.getValue()).booleanValue()) {
            if (!this.i) {
                this.i = true;
                kg8.c("HdrModeManager", 3, gs9.INSTANCE);
                EditingSurfaceView editingSurfaceView = this.f3827a.get();
                if (editingSurfaceView != null) {
                    if (ViewCompat.isAttachedToWindow(editingSurfaceView)) {
                        ViewTreeObserver viewTreeObserver = editingSurfaceView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            Intrinsics.checkNotNull(viewTreeObserver);
                            if (!viewTreeObserver.isAlive()) {
                                viewTreeObserver = null;
                            }
                            if (viewTreeObserver != null) {
                                viewTreeObserver.addOnWindowFocusChangeListener(this);
                            }
                        }
                    } else {
                        editingSurfaceView.addOnAttachStateChangeListener(new fs9(editingSurfaceView, this));
                    }
                }
                BaseActivity baseActivity = this.b.get();
                if (baseActivity != null) {
                    this.k.a(baseActivity);
                    baseActivity.L(this);
                }
            }
            a aVar = this.j;
            aVar.e();
            aVar.a();
            jna jna = this.e;
            if (jna != null) {
                jna.b();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void e(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("HdrModeManager.render", new hs9(this, eri, surfaceControlCompat, transaction));
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void f() {
        ViewTreeObserver viewTreeObserver;
        if (((Boolean) this.f.getValue()).booleanValue()) {
            boolean z = this.i;
            WeakReference<EditingSurfaceView> weakReference = this.f3827a;
            if (z) {
                this.i = false;
                kg8.c("HdrModeManager", 3, js9.INSTANCE);
                EditingSurfaceView editingSurfaceView = weakReference.get();
                if (!(editingSurfaceView == null || (viewTreeObserver = editingSurfaceView.getViewTreeObserver()) == null)) {
                    if (!viewTreeObserver.isAlive()) {
                        viewTreeObserver = null;
                    }
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnWindowFocusChangeListener(this);
                    }
                }
                BaseActivity baseActivity = this.b.get();
                if (baseActivity != null) {
                    this.k.b(baseActivity);
                    baseActivity.c0(this);
                }
            }
            this.j.d();
            jna jna = this.e;
            if (jna != null) {
                jna.f();
            }
            EditingSurfaceView editingSurfaceView2 = weakReference.get();
            if (editingSurfaceView2 != null) {
                editingSurfaceView2.b();
            }
        }
    }

    public final void h() {
        kg8.c("HdrModeManager", 3, h.INSTANCE);
        WeakReference<EditingSurfaceView> weakReference = this.f3827a;
        EditingSurfaceView editingSurfaceView = weakReference.get();
        if (editingSurfaceView != null) {
            editingSurfaceView.a(new tri(this, 5));
        }
        EditingSurfaceView editingSurfaceView2 = weakReference.get();
        if (editingSurfaceView2 != null) {
            editingSurfaceView2.b();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        kg8.c("HdrModeManager", 3, new e(z, this));
        if (z) {
            kg8.w("HdrModeManager", 3, "Renderer, onWindowFocusChanged should enable edr for recent apps or menu key pressed.");
            this.g = false;
            b bVar = this.c;
            bVar.f3828a = true;
            bVar.b = true;
            bVar.c = true;
            this.j.a();
            h();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
    public final void q(BaseActivity.InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "type");
        if (interactionType == BaseActivity.InteractionType.TOUCH) {
            this.j.a();
        }
    }
}
