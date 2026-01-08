package com.oplus.gallery.basebiz.uikit.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coui.appcompat.statusbar.COUIStatusBarResponseUtil;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.bc5;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.cae;
import com.oplus.aiunit.vision.clh;
import com.oplus.aiunit.vision.dba;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.elh;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.jtk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ktk;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.ltk;
import com.oplus.aiunit.vision.m8l;
import com.oplus.aiunit.vision.mp7;
import com.oplus.aiunit.vision.occ;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.p58;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q58;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r58;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.yka;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.appcompat.R$anim;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: BaseFragment.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\b\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/gallery/foundation/ui/BaseUiFragment;", "", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/coui/appcompat/statusbar/COUIStatusBarResponseUtil$StatusBarClickListener;", "Lcom/oplus/aiunit/vision/cae;", "<init>", "()V", "ObserverFactory", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFragment.kt\ncom/oplus/gallery/basebiz/uikit/fragment/BaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,698:1\n1#2:699\n55#3,4:700\n29#4:704\n81#5:705\n*S KotlinDebug\n*F\n+ 1 BaseFragment.kt\ncom/oplus/gallery/basebiz/uikit/fragment/BaseFragment\n*L\n631#1:700,4\n676#1:704\n676#1:705\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseFragment extends BaseUiFragment implements com.oplus.gallery.foundation.uikit.responsiveui.c, COUIStatusBarResponseUtil.StatusBarClickListener, cae {
    public static final int[] B = ktk.k;
    public p58 A;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public l58 q;
    public View v;
    public boolean w;
    public boolean e = true;
    public Lifecycle.Event f = Lifecycle.Event.ON_ANY;
    public final Lazy g = LazyKt.lazy(new c(this));
    public final String n = "base_fragment";
    public String o = "system_album";
    public final boolean p = true;
    public Function0<Boolean> r = x.INSTANCE;
    public boolean s = true;
    public final boolean t = true;
    public final Lazy u = LazyKt.lazy(new e(this));
    public final Lazy x = LazyKt.lazy(new w(this));
    public final occ y = new occ(this, 2);
    public final Lazy z = LazyKt.lazy(new i(this));

    /* compiled from: BaseFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment$ObserverFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class ObserverFactory implements ViewModelProvider.Factory {

        /* renamed from: a */
        public final Lifecycle f13493a;
        public final ViewModelProvider.Factory b;

        public ObserverFactory(Lifecycle lifecycle, ViewModelProvider.Factory factory) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(factory, "factory");
            this.f13493a = lifecycle;
            this.b = factory;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            T t = (T) this.b.create(cls);
            if (t instanceof LifecycleObserver) {
                this.f13493a.addObserver((LifecycleObserver) t);
            }
            return t;
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ecb<Object> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.ecb
        public final Object e(fcb fcb) {
            Intrinsics.checkNotNullParameter(fcb, "jc");
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            yka yka = (yka) ((GalleryApplication) context).a(yka.class);
            if (yka != null) {
                try {
                    Uri uri = amj.g;
                    Intrinsics.checkNotNullExpressionValue(uri, "BACKGROUND_COLLECT_URI");
                    yka.H0(uri);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return th;
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkIfNeedShowPrivacyDialog, showPrivacyDialog";
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getClass().getSimpleName();
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onclick,Intercept click events," + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<dba> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dba invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity instanceof dba) {
                return (dba) activity;
            }
            return null;
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "when drop not support, intercept drop event, fragment=" + this.this$0.X1();
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPrivacyAuthorized, isPrivacyAuthorized get null";
        }
    }

    /* compiled from: BaseFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.fragment.BaseFragment$isPrivacyAuthorizedSuspend$2", f = "BaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $privacyType;
        int label;
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseFragment baseFragment, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = baseFragment;
            this.$privacyType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$privacyType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseFragment baseFragment = this.this$0;
                String str = this.$privacyType;
                int[] iArr = BaseFragment.B;
                return Boxing.boxBoolean(baseFragment.l2(str));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.X1() + '@' + this.this$0.hashCode();
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate:fragment:<" + BaseFragment.S1(this.this$0) + ">,tag:" + this.this$0.getTag();
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity $this_apply;
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BaseActivity baseActivity, BaseFragment baseFragment) {
            super(0);
            this.$this_apply = baseActivity;
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onCreate,Activity:");
            sb.append(!this.$this_apply.w);
            sb.append(", fragment:");
            sb.append(!this.this$0.j2());
            return sb.toString();
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Animation {
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreateOptionsMenu:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreateView:fragment:<" + BaseFragment.S1(this.this$0) + "> ,tag : " + this.this$0.getTag() + ", contentView: " + this.this$0.v;
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<View> {
        final /* synthetic */ ViewGroup $container;
        final /* synthetic */ LayoutInflater $inflater;
        final /* synthetic */ BaseFragment this$0;

        /* compiled from: BaseFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ BaseFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseFragment baseFragment) {
                super(0);
                this.this$0 = baseFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCreateView:fragment is reuse last one view , fragment is: ".concat(this.this$0.getClass().getSimpleName());
            }
        }

        /* compiled from: BaseFragment.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCreateView:use cache view";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BaseFragment baseFragment, LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(0);
            this.this$0 = baseFragment;
            this.$inflater = layoutInflater;
            this.$container = viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v8, types: [android.view.View] */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            ViewGroup viewGroup;
            BaseFragment baseFragment = this.this$0;
            View view = baseFragment.v;
            ViewGroup viewGroup2 = null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent;
                }
                if (viewGroup2 != null) {
                    viewGroup2.endViewTransition(view);
                }
                baseFragment.w = true;
                kg8.c("BaseFragment", 3, new a(baseFragment));
                return view;
            }
            if (baseFragment.getContext() != null) {
                BaseFragment baseFragment2 = this.this$0;
                ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap = elh.f3746a;
                int Z1 = baseFragment2.Z1();
                ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap2 = elh.f3746a;
                ArrayBlockingQueue<View> arrayBlockingQueue = concurrentHashMap2.get(Integer.valueOf(Z1));
                ViewGroup poll = arrayBlockingQueue != null ? arrayBlockingQueue.poll(0, TimeUnit.MILLISECONDS) : null;
                kg8.c("PreInflateViewHelper", 3, new clh(poll, Z1));
                concurrentHashMap2.remove(Integer.valueOf(Z1));
                if (poll != null) {
                    elh.c++;
                    viewGroup = poll;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    kg8.c("BaseFragment", 3, b.INSTANCE);
                    baseFragment2.w = false;
                    baseFragment2.v = viewGroup;
                    viewGroup2 = viewGroup;
                }
            }
            if (viewGroup2 != null) {
                return viewGroup2;
            }
            View inflate = this.$inflater.inflate(this.this$0.Z1(), this.$container, false);
            BaseFragment baseFragment3 = this.this$0;
            baseFragment3.w = false;
            baseFragment3.v = inflate;
            return inflate;
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroyView:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPause:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onResume:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStart:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStop:" + BaseFragment.S1(this.this$0);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bundle $savedInstanceState;
        final /* synthetic */ View $view;
        final /* synthetic */ BaseFragment this$0;

        /* compiled from: BaseFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Bundle $savedInstanceState;
            final /* synthetic */ View $view;
            final /* synthetic */ BaseFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseFragment baseFragment, View view, Bundle bundle) {
                super(0);
                this.this$0 = baseFragment;
                this.$view = view;
                this.$savedInstanceState = bundle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (this.this$0.k2()) {
                    BaseFragment baseFragment = this.this$0;
                    View view = baseFragment.v;
                    if (view != null) {
                        view.setOnClickListener(baseFragment.y);
                    }
                } else {
                    View view2 = this.this$0.v;
                    if (view2 != null) {
                        view2.setClickable(false);
                    }
                }
                BaseFragment baseFragment2 = this.this$0;
                baseFragment2.h = baseFragment2.getResources().getConfiguration().orientation;
                BaseFragment baseFragment3 = this.this$0;
                baseFragment3.i = baseFragment3.getResources().getConfiguration().screenWidthDp;
                BaseFragment baseFragment4 = this.this$0;
                baseFragment4.j = baseFragment4.getResources().getConfiguration().screenHeightDp;
                this.this$0.W1(this.$view, this.$savedInstanceState);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(BaseFragment baseFragment, View view, Bundle bundle) {
            super(0);
            this.this$0 = baseFragment;
            this.$view = view;
            this.$savedInstanceState = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseFragment.super.onViewCreated(this.$view, this.$savedInstanceState);
            BaseFragment baseFragment = this.this$0;
            if (!baseFragment.w) {
                View view = baseFragment.v;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    viewGroup.setMotionEventSplittingEnabled(false);
                }
                qi8.b(this.this$0.X1() + ".doViewCreated", new a(this.this$0, this.$view, this.$savedInstanceState));
            }
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<iwh> {
        final /* synthetic */ BaseFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(BaseFragment baseFragment) {
            super(0);
            this.this$0 = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            return hwh.d(tb5.f10271a, 0, this.this$0.getClass().getSimpleName(), 1);
        }
    }

    /* compiled from: BaseFragment.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<Boolean> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public static /* synthetic */ BaseFragment C2(BaseFragment baseFragment, int i2, Class cls, Bundle bundle, int[] iArr, int i3) {
        String str;
        Bundle bundle2;
        if ((i3 & 2) != 0) {
            i2 = R$id.base_fragment_container;
        }
        if ((i3 & 8) != 0) {
            str = "default_tag";
        } else {
            str = null;
        }
        if ((i3 & 32) != 0) {
            bundle2 = null;
        } else {
            bundle2 = bundle;
        }
        if ((i3 & 64) != 0) {
            iArr = i58.f5354a;
        }
        return baseFragment.B2(null, i2, cls, str, null, bundle2, iArr);
    }

    public static /* synthetic */ BaseFragment D2(BaseFragment baseFragment, Integer num, int i2, pkh pkh, String str, Integer num2, Bundle bundle, int[] iArr, int i3) {
        Integer num3;
        int i4;
        String str2;
        Integer num4;
        Bundle bundle2;
        int[] iArr2;
        if ((i3 & 1) != 0) {
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i3 & 2) != 0) {
            i4 = R$id.base_fragment_container;
        } else {
            i4 = i2;
        }
        if ((i3 & 8) != 0) {
            str2 = "default_tag";
        } else {
            str2 = str;
        }
        if ((i3 & 16) != 0) {
            num4 = null;
        } else {
            num4 = num2;
        }
        if ((i3 & 32) != 0) {
            bundle2 = null;
        } else {
            bundle2 = bundle;
        }
        if ((i3 & 64) != 0) {
            iArr2 = new int[]{0, 0, 0, 0};
        } else {
            iArr2 = iArr;
        }
        return baseFragment.A2(num3, i4, pkh, str2, num4, bundle2, iArr2);
    }

    public static final String S1(BaseFragment baseFragment) {
        return (String) baseFragment.z.getValue();
    }

    public static void p2(View view, AppUiResponder.b bVar) {
        ViewGroup viewGroup;
        com.oplus.gallery.foundation.uikit.responsiveui.c cVar = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                p2(viewGroup.getChildAt(i2), bVar);
            }
        }
        if (view instanceof com.oplus.gallery.foundation.uikit.responsiveui.c) {
            cVar = (com.oplus.gallery.foundation.uikit.responsiveui.c) view;
        }
        if (cVar != null) {
            cVar.a(bVar);
        }
    }

    public final <T extends BaseFragment> T A2(Integer num, int i2, pkh pkh, String str, Integer num2, Bundle bundle, int[] iArr) {
        Class<?> cls;
        Class<? extends BaseFragment> cls2;
        Intrinsics.checkNotNullParameter(pkh, "postCard");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(iArr, "anim");
        v6j b2 = u6j.f10683a.b(pkh);
        if (b2 != null) {
            cls = b2.a();
        } else {
            cls = null;
        }
        if (cls instanceof Class) {
            cls2 = cls;
        } else {
            cls2 = null;
        }
        if (cls2 != null) {
            return (T) B2(num, i2, cls2, str, num2, bundle, iArr);
        }
        return null;
    }

    public final <T extends BaseFragment> T B2(Integer num, int i2, Class<? extends BaseFragment> cls, String str, Integer num2, Bundle bundle, int[] iArr) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(cls, "fragmentClass");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(iArr, "anim");
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            return null;
        }
        FragmentManager supportFragmentManager = baseActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment f2 = i58.f(supportFragmentManager, num, i2, cls, str, num2, bundle, baseActivity, iArr, 512);
        if (f2 instanceof BaseFragment) {
            return (T) ((BaseFragment) f2);
        }
        return null;
    }

    public int E2() {
        return 1;
    }

    public boolean F2() {
        return this instanceof MainTabAlbumSetFragment;
    }

    public iwh T() {
        return c2();
    }

    public boolean U1() {
        return false;
    }

    public void V1() {
        Context context;
        if (!Intrinsics.areEqual(b2(), "") && !l2(b2()) && (context = getContext()) != null) {
            kg8.c("BaseFragment", 3, b.INSTANCE);
            z2(context);
        }
    }

    public void W1(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        V1();
        if ((this instanceof PhotoFragment) && (view2 = this.v) != null) {
            view2.setOnDragListener(new View.OnDragListener() { // from class: com.oplus.aiunit.vision.sp1
                @Override // android.view.View.OnDragListener
                public final boolean onDrag(View view3, DragEvent dragEvent) {
                    int[] iArr = BaseFragment.B;
                    BaseFragment baseFragment = BaseFragment.this;
                    Intrinsics.checkNotNullParameter(baseFragment, "this$0");
                    int action = dragEvent.getAction();
                    if (action == 1) {
                        return true;
                    }
                    if (action == 3) {
                        kg8.H("BaseFragment", 3, new BaseFragment.f(baseFragment));
                    }
                    return false;
                }
            });
        }
    }

    public final String X1() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    /* renamed from: Y1 */
    public final ObserverFactory getDefaultViewModelProviderFactory() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ViewModelProvider.Factory defaultViewModelProviderFactory = super.getDefaultViewModelProviderFactory();
        Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "<get-defaultViewModelProviderFactory>(...)");
        return new ObserverFactory(lifecycle, defaultViewModelProviderFactory);
    }

    public abstract int Z1();

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        View view;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.b() && (view = getView()) != null) {
            view.dispatchConfigurationChanged(view.getResources().getConfiguration());
            p2(view, bVar);
        }
    }

    public boolean a2() {
        return this.t;
    }

    public String b2() {
        return "";
    }

    public final iwh c2() {
        return (iwh) this.x.getValue();
    }

    public String d2() {
        return this.o;
    }

    public String e2() {
        return this.n;
    }

    public Function0<Boolean> f2() {
        return this.r;
    }

    public String g2(String str) {
        return null;
    }

    public final Window h2() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getWindow();
        }
        return null;
    }

    public final boolean i2() {
        dba dba = (dba) this.u.getValue();
        if (dba != null) {
            return dba.v();
        }
        return false;
    }

    public boolean j2() {
        return this instanceof SidePaneFragment;
    }

    public final AppUiResponder.b k() {
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar;
        AppUiResponder.b k2;
        FragmentActivity activity = getActivity();
        if (activity instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) activity;
        } else {
            dVar = null;
        }
        if (dVar == null || (k2 = dVar.k()) == null) {
            return AppUiResponder.b.l;
        }
        return k2;
    }

    public boolean k2() {
        return this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v10 */
    public final boolean l2(String str) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        Context applicationContext = activity.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1(str);
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                kg8.c("BaseFragment", 3, g.INSTANCE);
                z = false;
            }
            return z;
        } catch (Throwable th2) {
            try {
                throw th2;
            } finally {
                AutoCloseableKt.closeFinally(bja, th2);
            }
        }
    }

    public final Object m2(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(tfj.h(Dispatchers.INSTANCE), new h(this, str, null), continuation);
    }

    public boolean o2() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar;
        boolean z;
        super.onCreate(bundle);
        this.f = Lifecycle.Event.ON_CREATE;
        bgi.b(X1());
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = null;
        if (activity instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) activity;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.w(this, this);
        }
        kg8.c("BaseFragment", 7, new j(this));
        FragmentActivity activity2 = getActivity();
        if (activity2 instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity2;
        }
        if (baseActivity != null) {
            if (!baseActivity.w || !j2()) {
                z = true;
            } else {
                z = false;
            }
            baseActivity.e0(z);
            kg8.c("BaseFragment", 3, new k(baseActivity, this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i2, boolean z, int i3) {
        boolean z2;
        p58 p58;
        AnimationSet animationSet;
        float f2;
        if (!f2().invoke().booleanValue()) {
            l lVar = new l();
            lVar.setDuration(0);
            return lVar;
        }
        if (this.k == 0 ? !(getResources().getConfiguration().orientation == this.h && getResources().getConfiguration().screenWidthDp == this.i && getResources().getConfiguration().screenHeightDp == this.j) : !(getResources().getConfiguration().orientation == this.k && getResources().getConfiguration().screenWidthDp == this.l && getResources().getConfiguration().screenHeightDp == this.m)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || U1()) {
            if (i3 == thj.l) {
                i3 = R$anim.coui_close_slide_enter;
            } else if (i3 == thj.m) {
                i3 = R$anim.coui_close_slide_exit;
            }
        }
        Intrinsics.checkNotNullParameter(this, "fragment");
        if (ArraysKt.contains(ktk.k, i3)) {
            p58 = new ktk(this);
        } else if (ArraysKt.contains(jtk.j, i3)) {
            p58 = new jtk(this);
        } else if (ArraysKt.contains(thj.n, i3)) {
            p58 = new thj(this);
        } else if (ArraysKt.contains(ltk.k, i3)) {
            p58 = new ltk(this);
        } else if (ArraysKt.contains(mp7.h, i3)) {
            p58 = new mp7(this);
        } else {
            p58 = new bc5(this);
        }
        this.A = p58;
        if (i3 == thj.l || i3 == thj.k || i3 == 0) {
            this.s = false;
        }
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList arrayList = p58.c;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        p58 p582 = this.A;
        if (p582 != null) {
            if (!this.s || k().i.f14056a.booleanValue()) {
                f2 = 0.0f;
            } else {
                f2 = ogj.e(h2());
            }
            p582.d(f2);
        }
        p58 p583 = this.A;
        if (p583 == null || i3 == 0) {
            return null;
        }
        try {
            Animation loadAnimation = AnimationUtils.loadAnimation(p583.f8347a.getContext(), i3);
            if (loadAnimation instanceof AnimationSet) {
                animationSet = (AnimationSet) loadAnimation;
            } else {
                animationSet = null;
            }
            if (animationSet == null) {
                return null;
            }
            p583.b(animationSet, i3);
            animationSet.setAnimationListener(new r58(p583, i3, z));
            return animationSet;
        } catch (Resources.NotFoundException unused) {
            kg8.s("FragmentTransitionAnimation", 3, null, new q58(z, i3), 4);
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        kg8.c("BaseFragment", 3, new m(this));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        kg8.c("BaseFragment", 7, new n(this));
        if (this.q == null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
            this.q = new l58(parentFragmentManager, ((uaa) requireActivity).d());
        }
        return (View) qi8.b(X1() + ".onCreateView", new o(this, layoutInflater, viewGroup));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        p58 p58 = this.A;
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar = null;
        if (p58 != null) {
            View view = p58.b;
            if (view != null) {
                view.setTranslationZ(p58.f);
            }
            if (view != null) {
                view.setOutlineProvider(null);
            }
            p58.c.clear();
            p58.c();
            p58.g = true;
        }
        this.A = null;
        this.f = Lifecycle.Event.ON_DESTROY;
        c2().k();
        l58 l58 = this.q;
        if (l58 != null) {
            l58.b();
        }
        View view2 = this.v;
        if (view2 != null) {
            view2.setOnDragListener(null);
        }
        this.v = null;
        FragmentActivity activity = getActivity();
        if (activity instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) activity;
        }
        if (dVar != null) {
            dVar.l(this);
        }
        if (a2()) {
            getViewModelStore().clear();
        }
        kg8.c("BaseFragment", 7, new p(this));
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        kg8.c("BaseFragment", 7, new q(this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f = Lifecycle.Event.ON_PAUSE;
        c2().l();
        kg8.c("BaseFragment", 7, new r(this));
        if (F2()) {
            ArrayList arrayList = m8l.f7084a;
            Intrinsics.checkNotNullParameter(this, "listener");
            ArrayList arrayList2 = m8l.f7084a;
            if (arrayList2.contains(this)) {
                arrayList2.remove(this);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"RestrictedApi"})
    public void onResume() {
        BaseActivity baseActivity;
        boolean z;
        FragmentActivity activity;
        super.onResume();
        this.f = Lifecycle.Event.ON_RESUME;
        c2().m();
        if (this.k != 0) {
            w2(0, 0, 0);
        }
        kg8.c("BaseFragment", 7, new s(this));
        if (F2()) {
            ArrayList arrayList = m8l.f7084a;
            Intrinsics.checkNotNullParameter(this, "listener");
            ArrayList arrayList2 = m8l.f7084a;
            if (!arrayList2.contains(this)) {
                arrayList2.add(this);
            }
        }
        if (hasOptionsMenu() && (activity = getActivity()) != null) {
            activity.invalidateOptionsMenu();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity2;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null && baseActivity.w && j2()) {
            Iterator it = baseActivity.v.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z && baseActivity.j() <= 1) {
                baseActivity.e0(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f = Lifecycle.Event.ON_START;
        kg8.c("BaseFragment", 7, new t(this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f = Lifecycle.Event.ON_STOP;
        kg8.c("BaseFragment", 7, new u(this));
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        qi8.b(X1() + ".onViewCreated", new v(this, view, bundle));
    }

    @Override // com.oplus.aiunit.vision.cae
    public void q0(Animation animation, int i2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public boolean q2() {
        return true;
    }

    public boolean r2(int i2) {
        return false;
    }

    public boolean s2(int i2) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.cae
    public void t1(Animation animation, int i2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public boolean t2(int i2, int i3) {
        return false;
    }

    public boolean u2(int i2) {
        return false;
    }

    public void v2(CTAHelper.CTAUserOp cTAUserOp) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
    }

    public final void w2(int i2, int i3, int i4) {
        this.k = i2;
        this.l = i3;
        this.m = i4;
    }

    public void x2(String str) {
        this.o = str;
    }

    public void y2(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.r = function0;
    }

    public void z2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public void onStatusBarClicked() {
    }
}
