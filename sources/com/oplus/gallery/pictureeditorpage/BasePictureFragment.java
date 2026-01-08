package com.oplus.gallery.pictureeditorpage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.aje;
import com.oplus.aiunit.vision.au;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.cyi;
import com.oplus.aiunit.vision.dt1;
import com.oplus.aiunit.vision.et1;
import com.oplus.aiunit.vision.fe8;
import com.oplus.aiunit.vision.ft1;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.gt1;
import com.oplus.aiunit.vision.hg8;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mf8;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.oma;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.qvm;
import com.oplus.aiunit.vision.r7l;
import com.oplus.aiunit.vision.r86;
import com.oplus.aiunit.vision.sdd;
import com.oplus.aiunit.vision.sga;
import com.oplus.aiunit.vision.t1o;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.vf8;
import com.oplus.aiunit.vision.wf8;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zaa;
import com.oplus.aiunit.vision.zmi;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import com.oplus.gallery.pictureeditorpage.gl.widget.GLSplitMenu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BasePictureFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/BasePictureFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/q8h;", "Lcom/oplus/aiunit/vision/hg8$a;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBasePictureFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePictureFragment.kt\ncom/oplus/gallery/pictureeditorpage/BasePictureFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BasePictureFragment extends BaseFragment implements q8h, hg8.a {
    public static final /* synthetic */ int Y = 0;
    public GLRootView C;
    public boolean D;
    @SuppressLint({"NewApi"})
    public WindowInsets E;
    public ft1 H;
    public final Lazy F = LazyKt.lazy(new e(this));
    public final Lazy G = LazyKt.lazy(new c(this));
    public final dt1 O = new dt1(this);
    public final Lazy P = LazyKt.lazy(new p(this));
    public final Lazy Q = LazyKt.lazy(new d(this));
    public final Lazy R = LazyKt.lazy(new n(this));
    public final Lazy S = LazyKt.lazy(new b(this));
    public final Lazy T = LazyKt.lazy(new o(this));
    public final Lazy U = LazyKt.lazy(new m(this));
    public final Lazy V = LazyKt.lazy(new a(this));
    public final Lazy W = LazyKt.lazy(new f(this));
    public final qvm X = new qvm();

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<BaseActivity> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BaseActivity invoke() {
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            return (BaseActivity) requireActivity;
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.L2().d);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<com.oplus.gallery.pictureeditorpage.gl.widget.a> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.pictureeditorpage.gl.widget.a invoke() {
            return new com.oplus.gallery.pictureeditorpage.gl.widget.a(this.this$0);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<fe8> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fe8 invoke() {
            BasePictureFragment basePictureFragment = this.this$0;
            int i = BasePictureFragment.Y;
            return new fe8(basePictureFragment, basePictureFragment.J2());
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<GLSplitMenu> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GLSplitMenu invoke() {
            return new GLSplitMenu(this.this$0);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<sdd> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sdd invoke() {
            return new sdd(this.this$0.v0());
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Intent $data;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ int $resultCode;
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BasePictureFragment basePictureFragment, int i, int i2, Intent intent) {
            super(0);
            this.this$0 = basePictureFragment;
            this.$requestCode = i;
            this.$resultCode = i2;
            this.$data = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            r7l a1 = this.this$0.a1();
            int i = this.$requestCode;
            int i2 = this.$resultCode;
            Intent intent = this.$data;
            au d = a1.d();
            if (d != null) {
                d.l(i, i2, intent);
            } else {
                kg8.n("StateManager", "[notifyActivityResult] state is null");
            }
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a1().a();
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a1().c(false);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a1().f();
            this.this$0.getClass();
            j45.n();
            this.this$0.a1().c(true);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bundle $outState;
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BasePictureFragment basePictureFragment, Bundle bundle) {
            super(0);
            this.this$0 = basePictureFragment;
            this.$outState = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BasePictureFragment.super.onSaveInstanceState(this.$outState);
            r7l a1 = this.this$0.a1();
            Bundle bundle = this.$outState;
            Stack<r7l.a>[] stackArr = a1.d;
            int i = 0;
            for (Stack<r7l.a> stack : stackArr) {
                if (stack != null) {
                    i += stack.size();
                }
            }
            Parcelable[] parcelableArr = new Parcelable[i];
            int i2 = 0;
            for (Stack<r7l.a> stack2 : stackArr) {
                if (stack2 != null) {
                    Iterator<r7l.a> it = stack2.iterator();
                    while (it.hasNext()) {
                        r7l.a next = it.next();
                        Bundle bundle2 = new Bundle();
                        bundle2.putSerializable("class", next.b.getClass());
                        bundle2.putBundle("data", next.f9316a);
                        Bundle bundle3 = new Bundle();
                        next.b.getClass();
                        bundle2.putBundle("bundle", bundle3);
                        parcelableArr[i2] = bundle2;
                        i2++;
                    }
                }
            }
            hx2.b("saveState length = ", i, "StateManager");
            bundle.putParcelableArray("activity-state", parcelableArr);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ BasePictureFragment this$0;

        /* compiled from: BasePictureFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.BasePictureFragment$onStart$2$1", f = "BasePictureFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BasePictureFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePictureFragment basePictureFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = basePictureFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    j45.n();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.a1().g();
            boolean d = z7j.d(this.this$0.r0());
            u4c.a("onStart, force resume, havePermission :", d, "BasePictureFragment", 3);
            if (d) {
                BasePictureFragment basePictureFragment = this.this$0;
                if (!basePictureFragment.D) {
                    basePictureFragment.a1().f();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.b(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
                    BasePictureFragment basePictureFragment2 = this.this$0;
                    basePictureFragment2.D = true;
                    basePictureFragment2.H2();
                }
            }
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<aje> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aje invoke() {
            return new aje(this.this$0.requireActivity());
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<c4l> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c4l invoke() {
            BasePictureFragment basePictureFragment = this.this$0;
            int i = BasePictureFragment.Y;
            return new c4l(basePictureFragment, basePictureFragment.K2());
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<r7l> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final r7l invoke() {
            return new r7l(this.this$0);
        }
    }

    /* compiled from: BasePictureFragment.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<t1o> {
        final /* synthetic */ BasePictureFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BasePictureFragment basePictureFragment) {
            super(0);
            this.this$0 = basePictureFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final t1o invoke() {
            return new t1o(this.this$0.requireActivity());
        }
    }

    public BasePictureFragment() {
        WindowInsets windowInsets = WindowInsets.CONSUMED;
        Intrinsics.checkNotNullExpressionValue(windowInsets, "CONSUMED");
        this.E = windowInsets;
        Uri uri = j45.f5743a;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final gao D0() {
        return r0().T();
    }

    @Override // com.oplus.aiunit.vision.hg8.a
    public final void E0(hg8 hg8) {
        Intrinsics.checkNotNullParameter(hg8, MapController.ITEM_LAYER_TAG);
        r7l a1 = a1();
        if (!a1.c.isEmpty()) {
            a1.d().getClass();
        }
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final oma F0() {
        return (oma) this.R.getValue();
    }

    public abstract void I2(View view);

    public final com.oplus.gallery.pictureeditorpage.gl.widget.a J2() {
        return (com.oplus.gallery.pictureeditorpage.gl.widget.a) this.G.getValue();
    }

    public final GLSplitMenu K2() {
        return (GLSplitMenu) this.F.getValue();
    }

    public final sdd L2() {
        return (sdd) this.W.getValue();
    }

    public final void M2(Function0<Unit> function0) {
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.g();
            try {
                try {
                    function0.invoke();
                } catch (Exception e2) {
                    kg8.l("BasePictureFragment", 3, "runOnGLThread: exception=" + e2, null);
                }
            } finally {
                gLRootView.e();
            }
        }
    }

    public void N2() {
        if (getResources().getConfiguration().orientation == 2 && !z1()) {
            t();
        } else if (J2().T()) {
            R1();
        }
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final boolean Q() {
        return L2().a();
    }

    @Override // com.oplus.aiunit.vision.hg8.a
    public final void R0(hg8 hg8) {
        Intrinsics.checkNotNullParameter(hg8, MapController.ITEM_LAYER_TAG);
        r7l a1 = a1();
        Stack<r7l.a> stack = a1.c;
        if (!stack.isEmpty()) {
            a1.d().getClass();
            if (hg8.q() == 16908332 && stack.size() > 1) {
                a1.d().f();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final zaa V0() {
        return (zaa) this.Q.getValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        kg8.b("BasePictureFragment", 3, "doViewCreated");
        COUIThemeOverlay.getInstance().applyThemeOverlays(view.getContext());
        View findViewById = view.findViewById(R$id.back_ground_view);
        GLRootView gLRootView = (GLRootView) view.findViewById(R$id.picture_gl_root_view);
        gLRootView.setMultiWindowManager(L2());
        gLRootView.setOrientationManager((sga) this.U.getValue());
        gLRootView.setBackground(findViewById);
        gLRootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.ct1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                int i2 = BasePictureFragment.Y;
                BasePictureFragment basePictureFragment = BasePictureFragment.this;
                Intrinsics.checkNotNullParameter(basePictureFragment, "this$0");
                Intrinsics.checkNotNullParameter(view2, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(windowInsets, "insets");
                if (windowInsets.equals(basePictureFragment.E)) {
                    kg8.E("BasePictureFragment", " insets same as last time. " + windowInsets);
                } else {
                    basePictureFragment.E = windowInsets;
                    basePictureFragment.K2().h();
                    basePictureFragment.J2().h();
                    basePictureFragment.V0().f();
                }
                return windowInsets;
            }
        });
        this.C = gLRootView;
        I2(view);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        r7l a1 = a1();
        a1.getClass();
        kg8.d("StateManager", "onAppUiStateChanged config" + bVar);
        Iterator<r7l.a> it = a1.c.iterator();
        while (it.hasNext()) {
            it.next().b.e(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final r7l a1() {
        return (r7l) this.T.getValue();
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final void c1() {
        au auVar;
        boolean z;
        com.oplus.gallery.pictureeditorpage.gl.widget.a J2 = J2();
        GLSplitMenu K2 = K2();
        kg8.b("BasePictureFragment", 3, "onCreateGLOptionMenu");
        int i2 = 0;
        Stack<r7l.a> stack = a1().d[0];
        if (!stack.isEmpty()) {
            auVar = stack.peek().b;
        } else {
            auVar = null;
        }
        if (J2 == null || K2 == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            oma F0 = F0();
            if (!F0().c() || (auVar instanceof r86)) {
                i2 = 4;
            }
            F0.a(i2);
            r7l a1 = a1();
            if (!a1.c.isEmpty()) {
                au d2 = a1.d();
                zaa V0 = d2.b.V0();
                V0.b();
                if (d2.g == 0) {
                    V0.d(true);
                    d2.p();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("onCreateGLOptionMenu, glActionBar and glSplitMenu can not be null!".toString());
    }

    @Override // com.oplus.aiunit.vision.q8h
    @SuppressLint({"NewApi"})
    public final int d0() {
        Insets insets;
        Window window = r0().getWindow();
        if (window != null) {
            Intrinsics.checkNotNullParameter(window, "window");
            WindowInsets rootWindowInsets = window.getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                insets = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars());
            } else {
                insets = null;
            }
            if (insets != null) {
                return insets.top;
            }
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final com.oplus.gallery.photoeditor.gl.widget.a e1() {
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final int h1() {
        return i1(true);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new gt1(this);
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final boolean o1() {
        return k().i.f14056a.booleanValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        kg8.b("BasePictureFragment", 3, "onActivityResult: ");
        M2(new g(this, i2, i3, intent));
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        boolean isInMultiWindowMode = r0().isInMultiWindowMode();
        V0().f();
        if (L2().b(isInMultiWindowMode)) {
            J2().I();
            K2().I();
        }
        Iterator<r7l.a> it = a1().c.iterator();
        while (it.hasNext()) {
            it.next().b.getClass();
        }
        N2();
        zmi.b(r0());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean isInMultiWindowMode = r0().isInMultiWindowMode();
        J2().E = this;
        sdd L2 = L2();
        getResources().getConfiguration();
        L2.b(isInMultiWindowMode);
        K2().B = this;
        zmi.b(r0());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        kg8.E("BasePictureFragment", "onDestroy this = " + this);
        M2(new h(this));
        com.oplus.gallery.pictureeditorpage.gl.widget.a J2 = J2();
        J2.getClass();
        kg8.e("GLActionBar", "recycle", null);
        wf8 wf8 = J2.z;
        if (wf8 != null) {
            wf8.O();
        }
        wf8 wf82 = J2.y;
        if (wf82 != null) {
            wf82.O();
        }
        ArrayList<mf8> arrayList = J2.F;
        Iterator<mf8> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().O();
        }
        arrayList.clear();
        cyi cyi = J2.C;
        if (cyi != null) {
            cyi.o();
        }
        wf8 wf83 = J2.A;
        if (wf83 != null) {
            wf83.O();
        }
        J2.p = -1;
        J2.E();
        GLSplitMenu K2 = K2();
        K2.getClass();
        kg8.e("GLSplitMenu", "recycle", null);
        synchronized (K2.m) {
            Iterator<vf8> it2 = K2.D.iterator();
            while (it2.hasNext()) {
                it2.next().O();
            }
            K2.D.clear();
            Iterator<vf8> it3 = K2.E.iterator();
            while (it3.hasNext()) {
                it3.next().O();
            }
            K2.E.clear();
        }
        cyi cyi2 = K2.A;
        if (cyi2 != null) {
            cyi2.o();
        }
        K2.r = -1;
        K2.E();
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.setFinish(true);
            if (!r0().isFinishing()) {
                gLRootView.setFinish(false);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        kg8.b("BasePictureFragment", 3, "onPause");
        M2(new i(this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean d2 = z7j.d(r0());
        u4c.a("onResume, hasPermission=", d2, "BasePictureFragment", 3);
        if (!d2) {
            return;
        }
        if (!this.D) {
            M2(new j(this));
            H2();
            return;
        }
        r7l a1 = a1();
        if (!a1.c.isEmpty()) {
            a1.d().getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        M2(new k(this, bundle));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        ViewTreeObserver viewTreeObserver;
        super.onStart();
        kg8.b("BasePictureFragment", 3, "onStart");
        getResources().getConfiguration();
        if (L2().b(false)) {
            J2().I();
            K2().I();
        }
        View view = getView();
        if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnWindowFocusChangeListener(this.O);
            this.H = new ft1(viewTreeObserver, this);
        }
        M2(new l(this));
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.onResume();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        kg8.b("BasePictureFragment", 3, "onStop");
        if (a1().c.size() != 0) {
            a1().d();
        }
        ft1 ft1 = this.H;
        if (ft1 != null) {
            ft1.invoke();
        }
        this.H = null;
        kg8.b("BasePictureFragment", 3, "doStop");
        M2(new et1(this));
        GLRootView gLRootView = this.C;
        if (gLRootView != null) {
            gLRootView.onPause();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean q2() {
        kg8.b("BasePictureFragment", 3, "onBackPressed, stateCount=" + a1().c.size());
        au d2 = a1().d();
        if (d2 == null) {
            return false;
        }
        d2.f();
        return false;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final BaseActivity r0() {
        return (BaseActivity) this.V.getValue();
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final Context v0() {
        Context context;
        if (isAdded()) {
            context = requireContext();
        } else {
            context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
        }
        Intrinsics.checkNotNull(context);
        return context;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final qvm z() {
        return this.X;
    }

    @Override // com.oplus.aiunit.vision.q8h
    public final boolean z1() {
        if (k().g.f14056a == AppUiResponder.ScreenMode.LARGE) {
            return true;
        }
        return false;
    }

    public void H2() {
    }
}
