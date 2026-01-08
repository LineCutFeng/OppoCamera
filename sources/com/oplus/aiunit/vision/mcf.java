package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.mrf;
import com.oplus.aiunit.vision.y18;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: PhotoCloudSyncViewModel.kt */
/* loaded from: classes7.dex */
public final class mcf extends lyg {
    public final PhotoViewModel c;
    public final ICloudSyncDM d;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final icf m;
    public final ep3 o;
    public final Lazy e = LazyKt.lazy(rcf.INSTANCE);
    public final MutableLiveData<mrf> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();
    public final ocf n = new ocf(this);
    public final jcf p = new jcf(this);

    /* compiled from: PhotoCloudSyncViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoCloudSyncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCloudSyncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/cloudsync/PhotoCloudSyncViewModel$AutoDownloadHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,356:1\n1#2:357\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoViewModel f7120a;
        public final ICloudSyncDM b;
        public final Function1<Integer, qlc> c;
        public final ConcurrentHashMap<fue, Integer> d = new ConcurrentHashMap<>();

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PhotoViewModel photoViewModel, ICloudSyncDM iCloudSyncDM, Function1<? super Integer, ? extends qlc> function1) {
            Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
            Intrinsics.checkNotNullParameter(iCloudSyncDM, "cloudSyncDm");
            Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
            this.f7120a = photoViewModel;
            this.b = iCloudSyncDM;
            this.c = function1;
        }
    }

    /* compiled from: PhotoCloudSyncViewModel.kt */
    /* loaded from: classes7.dex */
    public final class b implements Observer<mrf> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // androidx.lifecycle.Observer
        public final void onChanged(mrf mrf) {
            mrf mrf2 = mrf;
            Intrinsics.checkNotNullParameter(mrf2, "downloadStatus");
            mcf mcf = mcf.this;
            bd2.g(mcf.f, mrf2);
            bd2.g(mcf.g, Boolean.valueOf(mrf2 instanceof mrf.a));
        }
    }

    /* compiled from: PhotoCloudSyncViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.PhotoCloudSyncViewModel$onBind$1", f = "PhotoCloudSyncViewModel.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ mcf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mcf mcf, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = mcf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j H = this.this$0.c.H();
                Intrinsics.checkNotNullParameter(H, "<this>");
                ocf ocf = this.this$0.n;
                this.label = 1;
                if (u38.b((Flow) H.r().f14559a.getValue(), ocf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mcf(PhotoViewModel photoViewModel, ICloudSyncProxyDM iCloudSyncProxyDM, d3g d3g, CoroutineScope coroutineScope) {
        super(photoViewModel);
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(iCloudSyncProxyDM, "cloudSyncDm");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.c = photoViewModel;
        this.d = iCloudSyncProxyDM;
        this.h = LazyKt.lazy(new qcf(this, d3g, coroutineScope));
        Lazy lazy = LazyKt.lazy(new pcf(this));
        this.i = lazy;
        this.j = LazyKt.lazy(new ncf(this, d3g));
        Lazy lazy2 = LazyKt.lazy(new tcf(this, d3g, coroutineScope));
        this.k = lazy2;
        icf icf = new icf(this);
        this.m = icf;
        ep3 ep3 = new ep3(this, 2);
        this.o = ep3;
        h().c.observeForever((b) lazy.getValue());
        h().d.observeForever(ep3);
        t6n t6n = (t6n) lazy2.getValue();
        if (t6n != null && (mutableLiveData = t6n.c) != null) {
            mutableLiveData.observeForever(icf);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new c(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        MutableLiveData<Boolean> mutableLiveData;
        super.d();
        h().c.removeObserver((b) this.i.getValue());
        h().d.removeObserver(this.o);
        a aVar = (a) this.j.getValue();
        aVar.getClass();
        fw4.g(null, new kcf(aVar), 3);
        kke h = h();
        h.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new mke(h, null), 2, null);
        h.a();
        Lazy lazy = this.k;
        t6n t6n = (t6n) lazy.getValue();
        if (!(t6n == null || (mutableLiveData = t6n.c) == null)) {
            mutableLiveData.removeObserver(this.m);
        }
        t6n t6n2 = (t6n) lazy.getValue();
        if (t6n2 != null) {
            et4.b(t6n2.f10232a, t6n2.f);
        }
        NetworkMonitor.f(this.p);
    }

    public final kke h() {
        return (kke) this.h.getValue();
    }

    public final void i(FragmentActivity fragmentActivity, FileProcessScene fileProcessScene, y18 y18) {
        boolean z;
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        Intrinsics.checkNotNullParameter(y18, "finishListener");
        kke h = h();
        Lifecycle lifecycle = this.c.b;
        h.getClass();
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        Intrinsics.checkNotNullParameter(y18, "finishListener");
        qlc qlc = h.j;
        if (qlc != null) {
            qlc B = vlc.B(qlc);
            if (B == null || B.D() != 8) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e("OriginalDownloadProxy", "triggerDownloadOriginal, is original file, return", null);
                y18.a.a(y18, true, 304, 4);
                return;
            }
            qke qke = new qke(y18);
            yv7 yv7 = new yv7(fragmentActivity, CollectionsKt.listOf(qlc.b), qke, fileProcessScene);
            yv7.f = true;
            yv7.a();
            yv7.g = new dt7(qke);
            mp1 b2 = yv7.b();
            if (b2 != null) {
                wv7.c(b2);
                if (lifecycle != null) {
                    Intrinsics.checkNotNullParameter(b2, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                }
            }
        }
    }

    public final void j(FragmentActivity fragmentActivity, FileProcessScene fileProcessScene, Function2 function2, Function0 function0) {
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        Intrinsics.checkNotNullParameter(function2, "onDownloadOriginalFailAction");
        Intrinsics.checkNotNullParameter(function0, "onDownloadOriginalSuccessAction");
        if (fragmentActivity == null) {
            kg8.K("PhotoCloudSyncViewModel", "execute triggerDownloadOriginal but activity = null", null);
            function2.invoke(0, "activity = null");
            return;
        }
        i(fragmentActivity, fileProcessScene, new scf(function0, function2));
    }
}
