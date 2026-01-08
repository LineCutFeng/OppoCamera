package com.oplus.gallery.photo_page.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.ael;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bf8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.csf;
import com.oplus.aiunit.vision.dsf;
import com.oplus.aiunit.vision.ekm;
import com.oplus.aiunit.vision.esf;
import com.oplus.aiunit.vision.f2h;
import com.oplus.aiunit.vision.fkm;
import com.oplus.aiunit.vision.fsf;
import com.oplus.aiunit.vision.gkm;
import com.oplus.aiunit.vision.gsf;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.hkm;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.jkm;
import com.oplus.aiunit.vision.k9g;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkm;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.ksf;
import com.oplus.aiunit.vision.l2h;
import com.oplus.aiunit.vision.lkm;
import com.oplus.aiunit.vision.llg;
import com.oplus.aiunit.vision.mkm;
import com.oplus.aiunit.vision.mlg;
import com.oplus.aiunit.vision.n4o;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.oa1;
import com.oplus.aiunit.vision.ob2;
import com.oplus.aiunit.vision.pb2;
import com.oplus.aiunit.vision.q3j;
import com.oplus.aiunit.vision.qb2;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rb2;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.zka;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.foundation.arch.sectionpage.SectionSetManager;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.phototrack.PhotoTrackEnterEvent;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/PhotoFragment;", "Lcom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationFragment;", "Lcom/oplus/aiunit/vision/cla;", "Lcom/oplus/gallery/photo_page/viewmodel/PhotoViewModel;", "<init>", "()V", "GalleryAppSwitchObserver", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@w6j
@SourceDebugExtension({"SMAP\nPhotoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 2 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,604:1\n77#2,5:605\n68#3,4:610\n40#3:614\n56#3:615\n75#3:616\n1603#4,9:617\n1855#4:626\n1856#4:628\n1612#4:629\n1360#4:630\n1446#4,5:631\n1#5:627\n1#5:636\n*S KotlinDebug\n*F\n+ 1 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n282#1:605,5\n302#1:610,4\n302#1:614\n302#1:615\n302#1:616\n492#1:617,9\n492#1:626\n492#1:628\n492#1:629\n492#1:630\n492#1:631,5\n492#1:627\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoFragment extends PhotoIsolationFragment implements cla<PhotoFragment, PhotoViewModel> {
    public static final /* synthetic */ int p0 = 0;
    public final Lazy h0 = LazyKt.lazy(new h(this));
    public final Lazy i0 = LazyKt.lazy(new k(this));
    public final Lazy j0 = LazyKt.lazy(new b(this));
    public final Lazy k0 = LazyKt.lazy(new j(this));
    public final Lazy l0 = LazyKt.lazy(new i(this));
    public final Lazy m0 = LazyKt.lazy(new c(this));
    public final Lazy n0 = LazyKt.lazy(new l(this));
    public boolean o0;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,432:1\n72#2:433\n73#2:436\n304#3,2:434\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoFragment f14311a;

        public a(PhotoFragment photoFragment) {
            this.f14311a = photoFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            PhotoTrackEnterEvent photoTrackEnterEvent = PhotoTrackEnterEvent.LAYOUT_FINISH;
            int i9 = PhotoFragment.p0;
            this.f14311a.I3(photoTrackEnterEvent);
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<PhotoExitExecutor> {
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PhotoExitExecutor invoke() {
            PhotoFragment photoFragment = this.this$0;
            return new PhotoExitExecutor(photoFragment, photoFragment.B0());
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<GalleryAppSwitchObserver> {
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GalleryAppSwitchObserver invoke() {
            return new GalleryAppSwitchObserver(this.this$0);
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoFragment.onAttach";
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Job> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PhotoFragment this$0;

        /* compiled from: PhotoFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.PhotoFragment$onAttach$2$1", f = "PhotoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhotoFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoFragment photoFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = photoFragment;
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
                    h2h a0 = this.this$0.B0().a0();
                    a0.getClass();
                    Unit unit = (Unit) h2h.i("startEnterTracking", new l2h(a0));
                    this.this$0.I3(PhotoTrackEnterEvent.ON_ATTACH);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoFragment photoFragment, Context context) {
            super(0);
            this.this$0 = photoFragment;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Job invoke() {
            PhotoFragment.super.onAttach(this.$context);
            this.this$0.getSections();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            tfj.p pVar = tfj.f10336a;
            Intrinsics.checkNotNullParameter(dispatchers, "<this>");
            return BuildersKt__Builders_commonKt.launch$default(lifecycleScope, (ExecutorCoroutineDispatcher) tfj.d.getValue(), null, new a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoFragment.onCreate";
        }
    }

    /* compiled from: PhotoFragment.kt */
    @SourceDebugExtension({"SMAP\nPhotoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment$onCreate$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,604:1\n1#2:605\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bundle $savedInstanceState;
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Bundle bundle, PhotoFragment photoFragment) {
            super(0);
            this.$savedInstanceState = bundle;
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Window window;
            Bundle bundle;
            Bundle bundle2 = this.$savedInstanceState;
            if (!(bundle2 == null || (bundle = bundle2.getBundle("saved_input_arguments")) == null)) {
                this.this$0.setArguments(bundle);
            }
            PhotoFragment photoFragment = this.this$0;
            int i = PhotoFragment.p0;
            photoFragment.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(photoFragment), tfj.b(Dispatchers.INSTANCE), null, new gsf(null), 2, null);
            PhotoFragment photoFragment2 = this.this$0;
            synchronized (photoFragment2) {
                FragmentActivity requireActivity = photoFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                Intent intent = requireActivity.getIntent();
                if (intent == null) {
                    intent = PhotoInputArgumentsViewModel.z;
                }
                Bundle arguments = photoFragment2.getArguments();
                if (arguments == null) {
                    arguments = Bundle.EMPTY;
                }
                boolean areEqual = Intrinsics.areEqual(arguments.getString("media-from"), "from_video_editor");
                llg llg = photoFragment2.B0().S().f;
                llg.c = areEqual;
                if (areEqual) {
                    klg klg = klg.j;
                    klg a2 = klg == null ? llg.a() : klg;
                    kg8.c("PhotoPageThemeManager", 3, new mlg(a2, klg, llg));
                    llg.b.tryEmit(a2);
                }
                kg8.c("PhotoFragment", 3, new dsf(areEqual));
                PhotoInputArgumentsViewModel J = photoFragment2.B0().J();
                Intrinsics.checkNotNull(arguments);
                J.h(requireActivity, intent, arguments);
            }
            PhotoFragment photoFragment3 = this.this$0;
            photoFragment3.getClass();
            photoFragment3.I3(PhotoTrackEnterEvent.ON_CREATE);
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoFragment3.B0()), Dispatchers.getMain(), null, new ksf(FlowKt.distinctUntilChanged(FlowKt.combineTransform(photoFragment3.B0().H().f, photoFragment3.B0().S().D, new PhotoFragment$trackEnter$$inlined$activeWhen$1(null))), photoFragment3, null), 2, null);
            this.this$0.K3();
            FragmentActivity activity = this.this$0.getActivity();
            if (!(activity == null || (window = activity.getWindow()) == null)) {
                if (csd.b(30)) {
                    n4o.d(window, false);
                }
                n4o.f(window, true);
            }
            PhotoFragment photoFragment4 = this.this$0;
            photoFragment4.o0 = false;
            PhotoFragment.super.onCreate(this.$savedInstanceState);
        }
    }

    /* compiled from: PhotoFragment.kt */
    @SourceDebugExtension({"SMAP\nPhotoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment$pageViewModel$2\n+ 2 ViewModelExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewModelExtKt\n*L\n1#1,604:1\n38#2,15:605\n*S KotlinDebug\n*F\n+ 1 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment$pageViewModel$2\n*L\n116#1:605,15\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<PhotoViewModel> {
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PhotoViewModel invoke() {
            ViewModelProvider viewModelProvider = new ViewModelProvider(this.this$0);
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            ViewModel viewModel = viewModelProvider.get(PhotoViewModel.class);
            if (!(viewModel instanceof LifecycleObserver)) {
                kg8.u("ViewModelExt", new IllegalStateException("[getWithLifecycle] viewModel(" + viewModel.getClass() + ") must implements LifecycleObserver"), null, 4);
            } else {
                lifecycle.addObserver((LifecycleObserver) viewModel);
            }
            return (PhotoViewModel) viewModel;
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<com.oplus.gallery.foundation.uikit.broadcast.bus.a> {
        final /* synthetic */ PhotoFragment this$0;

        /* compiled from: PhotoFragment.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<String, Unit> {
            final /* synthetic */ PhotoFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PhotoFragment photoFragment) {
                super(1);
                this.this$0 = photoFragment;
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
                SectionSetManager G3 = this.this$0.getSections();
                G3.getClass();
                Intrinsics.checkNotNullParameter(str, "reason");
                for (zka zka : G3.b.values()) {
                    zka.w(str);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.foundation.uikit.broadcast.bus.a invoke() {
            return new com.oplus.gallery.foundation.uikit.broadcast.bus.a(new a(this.this$0), new String[]{"recentapps", "homekey"});
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<aoj> {
        final /* synthetic */ PhotoFragment this$0;

        /* compiled from: PhotoFragment.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<k9g, PhotoMenuSection> {
            public a(Object obj) {
                super(1, obj, PhotoFragment.class, "createPhotoMenuSection", "createPhotoMenuSection(Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuExecutor;)Lcom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuSection;", 0);
            }

            public final PhotoMenuSection invoke(k9g k9g) {
                Intrinsics.checkNotNullParameter(k9g, "p0");
                PhotoFragment photoFragment = (PhotoFragment) this.receiver;
                int i = PhotoFragment.p0;
                return new PhotoMenuSection(photoFragment, photoFragment.d0, photoFragment.e0, k9g);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aoj invoke() {
            PhotoFragment photoFragment = this.this$0;
            int i = PhotoFragment.p0;
            iwh c2 = photoFragment.c2();
            PhotoViewModel F3 = this.this$0.B0();
            PhotoFragment photoFragment2 = this.this$0;
            photoFragment2.getClass();
            k9g k9g = new k9g(photoFragment, c2, F3, new csf(photoFragment2));
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            return new aoj(requireActivity, this.this$0, k9g, new a(this.this$0));
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<SectionSetManager> {
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionSetManager invoke() {
            return new SectionSetManager(this.this$0);
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<b> {
        final /* synthetic */ PhotoFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PhotoFragment photoFragment) {
            super(0);
            this.this$0 = photoFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            PhotoFragment photoFragment = this.this$0;
            int i = PhotoFragment.p0;
            SectionSetManager G3 = photoFragment.getSections();
            ArrayList arrayList = new ArrayList();
            for (zka zka : G3) {
                AbstractPhotoSection abstractPhotoSection = zka instanceof AbstractPhotoSection ? (AbstractPhotoSection) zka : null;
                if (abstractPhotoSection != null) {
                    arrayList.add(abstractPhotoSection);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((AbstractPhotoSection) it.next()).X());
            }
            return new b(photoFragment, arrayList2);
        }
    }

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unRegisterGallerySwitchObserver], will ignore, for context is null";
        }
    }

    public final boolean D3() {
        if (k().d.f14056a.intValue() >= 360) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int E2() {
        return 0;
    }

    public final void E3() {
        this.o0 = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* renamed from: F3 */
    public final PhotoViewModel B0() {
        return (PhotoViewModel) this.h0.getValue();
    }

    /* renamed from: G3 */
    public final SectionSetManager getSections() {
        return (SectionSetManager) this.i0.getValue();
    }

    public final void H3() {
        Context context = getContext();
        if (context != null) {
            OplusAppSwitchConfig oplusAppSwitchConfig = new OplusAppSwitchConfig();
            oplusAppSwitchConfig.addAppConfig(2, CollectionsKt.listOf(context.getPackageName()));
            OplusAppSwitchManager.getInstance().registerAppSwitchObserver(context.getApplicationContext(), (GalleryAppSwitchObserver) this.m0.getValue(), oplusAppSwitchConfig);
        }
    }

    public final void I3(PhotoTrackEnterEvent photoTrackEnterEvent) {
        h2h a0 = B0().a0();
        f2h f2h = f2h.f3941a;
        a0.getClass();
        Intrinsics.checkNotNullParameter(f2h, "key");
        Intrinsics.checkNotNullParameter(photoTrackEnterEvent, NotificationCompat.CATEGORY_EVENT);
    }

    public final void J3() {
        Context context = getContext();
        if (context == null) {
            kg8.s("PhotoFragment", 3, null, m.INSTANCE, 4);
        } else {
            OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(context.getApplicationContext(), (GalleryAppSwitchObserver) this.m0.getValue());
        }
    }

    public final void K3() {
        boolean z;
        PhotoInputArgumentsViewModel.c value = B0().J().n.getValue();
        if (value != null) {
            z = value.w;
        } else {
            z = true;
        }
        if (!z) {
            FragmentActivity activity = getActivity();
            if (!(activity instanceof Activity)) {
                activity = null;
            }
            if (activity != null) {
                activity.setTheme(R$style.concise_main_ViewGalleryTheme);
                COUIThemeOverlay.getInstance().applyThemeOverlays(activity);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.cla
    public final <T> T U0(int i2) {
        return (T) requireView().findViewById(i2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        I3(PhotoTrackEnterEvent.INFLATE_FINISH);
        I3(PhotoTrackEnterEvent.VIEW_CREATED);
        if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(this));
        } else {
            I3(PhotoTrackEnterEvent.LAYOUT_FINISH);
        }
        super.W1(view, bundle);
        getSections().d(view);
        Context context = getContext();
        if (context != null) {
            ((com.oplus.gallery.foundation.uikit.broadcast.bus.a) this.l0.getValue()).a(context);
        }
        getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.bsf
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                boolean z;
                int i2 = PhotoFragment.p0;
                PhotoFragment photoFragment = PhotoFragment.this;
                Intrinsics.checkNotNullParameter(photoFragment, "this$0");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                if (event == Lifecycle.Event.ON_RESUME || event == Lifecycle.Event.ON_PAUSE) {
                    boolean hasWindowFocus = photoFragment.requireView().hasWindowFocus();
                    boolean isAtLeast = event.getTargetState().isAtLeast(Lifecycle.State.RESUMED);
                    kg8.c("PhotoFragment", 3, new hsf(event, hasWindowFocus, isAtLeast, photoFragment));
                    SectionSetManager G3 = photoFragment.getSections();
                    if (!hasWindowFocus || !isAtLeast) {
                        z = false;
                    } else {
                        z = true;
                    }
                    G3.f(z);
                }
            }
        });
        H3();
    }

    @Override // com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.Y0(windowInsetsCompat);
        SectionSetManager G3 = getSections();
        G3.getClass();
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        for (zka zka : G3.b.values()) {
            zka.i(windowInsetsCompat);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0077 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: java.lang.Integer */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Integer] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00eb  */
    @Override // com.oplus.aiunit.vision.cla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.Class<? extends com.oplus.aiunit.vision.zka>, com.oplus.aiunit.vision.zka> Z() {
        /*
        // Method dump skipped, instructions count: 896
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.PhotoFragment.Z():java.util.Map");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        I3(PhotoTrackEnterEvent.INFLATE_START);
        return R$layout.photo_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        getSections().b(bVar);
        K3();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean a2() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Lifecycle d() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        if (r0.intValue() == 1) goto L_0x001e;
     */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String g2(java.lang.String r1) {
        /*
            r0 = this;
            android.os.Bundle r0 = r0.getArguments()
            if (r0 == 0) goto L_0x0011
            java.lang.String r1 = "key_photo_type"
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            if (r0 != 0) goto L_0x0015
            goto L_0x001d
        L_0x0015:
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            if (r1 == 0) goto L_0x0024
            java.lang.String r0 = "preview_photo_page"
            goto L_0x0026
        L_0x0024:
            java.lang.String r0 = "photo_page"
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.PhotoFragment.g2(java.lang.String):java.lang.String");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        kg8.e("PhotoFragment", cfi.a("onActivityResult requestCode=", i2, ", resultCode=", i3), null);
        for (zka zka : getSections().b.values()) {
            zka.y(i2, i3, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        boolean z;
        com.oplus.gallery.photo_page.viewmodel.menucontrol.h m2;
        boolean z2;
        List<Integer> list;
        ekm ekm;
        ReentrantLock reentrantLock;
        rb2 rb2;
        int i2;
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle arguments = getArguments();
        try {
            try {
                if (arguments == null) {
                    FragmentActivity activity = getActivity();
                    if (activity == null || (intent = activity.getIntent()) == null) {
                        arguments = null;
                    } else {
                        arguments = intent.getExtras();
                    }
                    if (arguments == null) {
                        kg8.u("PhotoFragment", null, new fsf(this), 2);
                        qi8.c(d.INSTANCE, new e(this, context));
                        return;
                    }
                }
                oa1 a2 = rb2.a(i2, context);
                a2.b(ob2.INSTANCE);
                kg8.z("BottomMenuPreloader", null, new pb2(a2, i2));
                qi8.c(d.INSTANCE, new e(this, context));
                return;
            } finally {
            }
            oa1<COUIToolbar> c2 = ekm.c(context, list);
            c2.b(jkm.INSTANCE);
            kg8.z("TopMenuPreloader", null, new kkm(c2, list));
            oa1<Drawable> b2 = ekm.b(context);
            b2.b(hkm.INSTANCE);
            kg8.z("TopMenuPreloader", null, new ikm(b2));
            oa1<Drawable> a3 = ekm.a(context);
            a3.b(fkm.INSTANCE);
            kg8.z("TopMenuPreloader", null, new gkm(a3));
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            rb2 = this.e0.c;
            i2 = m2.b;
            rb2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            reentrantLock = rb2.f9353a;
            reentrantLock.lock();
        } finally {
        }
        B0().J().getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        boolean e2 = bq4.e("is_multi_display", false, 6);
        boolean c3 = yt4.c(context);
        if (!e2 || c3) {
            z = true;
        } else {
            z = false;
        }
        B0().J().getClass();
        m2 = PhotoInputArgumentsViewModel.m(arguments, z);
        if (k().c.f14056a.intValue() < 600) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            list = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(m2.f14625a), Integer.valueOf(m2.b)});
        } else {
            list = CollectionsKt.listOf(Integer.valueOf(m2.f14625a));
        }
        ekm = this.d0.c;
        ekm.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "menuResId");
        reentrantLock = ekm.f3731a;
        reentrantLock.lock();
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        SectionSetManager G3 = getSections();
        G3.getClass();
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        for (zka zka : G3.b.values()) {
            zka.A(configuration);
        }
        ael ael = ael.f1901a;
        q3j q3j = ael.b;
        if (q3j == null) {
            synchronized (ael) {
                q3j = ael.b;
                if (q3j == null) {
                    q3j = new q3j();
                    ael.b = q3j;
                }
            }
        }
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        Configuration configuration2 = (Configuration) q3j.b;
        if (configuration2 == null) {
            q3j.b = new Configuration(configuration);
            ((Map) q3j.f8801a).clear();
            return;
        }
        if ((configuration.diff(configuration2) & 4) != 0) {
            ((Map) q3j.f8801a).clear();
        }
        q3j.b = new Configuration(configuration);
    }

    @Override // com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        qi8.c(f.INSTANCE, new g(bundle, this));
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Window window;
        oa1<BottomNavigationView> second;
        oa1<COUIToolbar> second2;
        super.onDestroy();
        synchronized (ael.f1901a) {
            ael.b = null;
            Unit unit = Unit.INSTANCE;
        }
        ekm ekm = this.d0.c;
        ReentrantLock reentrantLock = ekm.f3731a;
        reentrantLock.lock();
        try {
            kg8.u("TopMenuPreloader", null, new lkm(ekm), 2);
            Pair<? extends List<Integer>, oa1<COUIToolbar>> pair = ekm.b;
            if (!(pair == null || (second2 = pair.getSecond()) == null)) {
                second2.a();
            }
            ekm.b = null;
            kg8.u("TopMenuPreloader", null, new mkm(ekm), 2);
            oa1<Drawable> oa1 = ekm.c;
            if (oa1 != null) {
                oa1.a();
            }
            ekm.c = null;
            kg8.u("TopMenuPreloader", null, new nkm(ekm), 2);
            oa1<Drawable> oa12 = ekm.d;
            if (oa12 != null) {
                oa12.a();
            }
            ekm.d = null;
            reentrantLock.unlock();
            rb2 rb2 = this.e0.c;
            ReentrantLock reentrantLock2 = rb2.f9353a;
            reentrantLock2.lock();
            try {
                kg8.u("BottomMenuPreloader", null, new qb2(rb2), 2);
                Pair<Integer, oa1<BottomNavigationView>> pair2 = rb2.b;
                if (!(pair2 == null || (second = pair2.getSecond()) == null)) {
                    second.a();
                }
                rb2.b = null;
                reentrantLock2.unlock();
                FragmentActivity activity = getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    if (csd.b(30)) {
                        n4o.d(window, true);
                    }
                    n4o.f(window, false);
                }
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        getSections().e();
        Context context = getContext();
        if (context != null) {
            ((com.oplus.gallery.foundation.uikit.broadcast.bus.a) this.l0.getValue()).b(context);
        }
        J3();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new esf(this, "onPause", null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new esf(this, "onResume", null), 2, null);
        if (this.o0) {
            kg8.o("PhotoFragment", "onResume and exiting", null);
            View view = getView();
            if (view != null) {
                view.post(new bf8(this, 4));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        Bundle bundle2 = new Bundle();
        PhotoInputArgumentsViewModel.n(B0().J(), null, bundle2, 1);
        Unit unit = Unit.INSTANCE;
        bundle.putBundle("saved_input_arguments", bundle2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        if (this.o0 || !getSections().c()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void q3(boolean z) {
        boolean z2;
        SectionSetManager G3 = getSections();
        if (!z || !getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            z2 = false;
        } else {
            z2 = true;
        }
        G3.f(z2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean r2(int i2) {
        Collection<zka> values = getSections().b.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (zka zka : values) {
                if (zka.x(i2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean s2(int i2) {
        Collection<zka> values = getSections().b.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (zka zka : values) {
                if (zka.f()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean t2(int i2, int i3) {
        Collection<zka> values = getSections().b.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (zka zka : values) {
                if (zka.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean u2(int i2) {
        Collection<zka> values = getSections().b.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (zka zka : values) {
                if (zka.u()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cla
    public final PhotoFragment w1() {
        return this;
    }

    /* compiled from: PhotoFragment.kt */
    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0017R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/PhotoFragment$GalleryAppSwitchObserver;", "Lcom/oplus/app/OplusAppSwitchManager$OnAppSwitchObserver;", "fragmentInstance", "Lcom/oplus/gallery/photo_page/ui/PhotoFragment;", "(Lcom/oplus/gallery/photo_page/ui/PhotoFragment;)V", "photoFragmentRef", "Ljava/lang/ref/WeakReference;", "onActivityEnter", "", "p0", "Lcom/oplus/app/OplusAppEnterInfo;", "onActivityExit", "Lcom/oplus/app/OplusAppExitInfo;", "onAppEnter", "onAppExit", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class GalleryAppSwitchObserver implements OplusAppSwitchManager.OnAppSwitchObserver {
        private final WeakReference<PhotoFragment> photoFragmentRef;

        public GalleryAppSwitchObserver(PhotoFragment photoFragment) {
            Intrinsics.checkNotNullParameter(photoFragment, "fragmentInstance");
            this.photoFragmentRef = new WeakReference<>(photoFragment);
        }

        @WorkerThread
        public void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
            PhotoFragment photoFragment = this.photoFragmentRef.get();
            if (photoFragment != null) {
                for (zka zka : photoFragment.getSections().b.values()) {
                    zka.k();
                }
            }
        }

        public void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        }

        public void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
        }

        public void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        }
    }
}
