package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoSharedMediaViewModel.kt */
/* loaded from: classes8.dex */
public final class nug extends lyg implements NetworkMonitor.b {
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public Set<fue> e = SetsKt.emptySet();
    public final MutableLiveData<qug> f = new MutableLiveData<>();
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public final vtg h;
    public final a i;
    public final b j;

    /* compiled from: PhotoSharedMediaViewModel.kt */
    /* loaded from: classes8.dex */
    public final class a implements Observer<qug> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // androidx.lifecycle.Observer
        public final void onChanged(qug qug) {
            qug qug2 = qug;
            Intrinsics.checkNotNullParameter(qug2, "state");
            nug.this.f.postValue(qug2);
        }
    }

    /* compiled from: PhotoSharedMediaViewModel.kt */
    /* loaded from: classes8.dex */
    public final class b implements Observer<String> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // androidx.lifecycle.Observer
        public final void onChanged(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "message");
            nug.this.g.postValue(str2);
        }
    }

    /* compiled from: PhotoSharedMediaViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaViewModel$onBind$1", f = "PhotoSharedMediaViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ nug this$0;

        /* compiled from: PhotoSharedMediaViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ nug f7780a;

            public a(nug nug) {
                this.f7780a = nug;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                qi8.c(oug.INSTANCE, new pug((jj5) obj, this.f7780a));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(nug nug, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = nug;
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
                MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
                a aVar = new a(this.this$0);
                this.label = 1;
                if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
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
    public nug(PhotoViewModel photoViewModel, d3g d3g, CoroutineScope coroutineScope) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.c = photoViewModel;
        this.d = d3g;
        vtg vtg = new vtg(photoViewModel.getContext(), d3g, coroutineScope);
        this.h = vtg;
        a aVar = new a();
        this.i = aVar;
        b bVar = new b();
        this.j = bVar;
        vtg.d.observeForever(aVar);
        vtg.e.observeForever(bVar);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new c(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        vtg vtg = this.h;
        vtg.d.removeObserver(this.i);
        vtg.e.removeObserver(this.j);
    }

    public final void h() {
        vtg vtg = this.h;
        if (vtg.g.b.size() > 0) {
            String string = vtg.f11412a.getString(R$string.base_shared_album_downloaded_from_shared_album);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            vtg.b(vtg.e, string);
        }
    }

    public final void i() {
        vtg vtg = this.h;
        vtg.getClass();
        kg8.e("PhotoShareAlbumProxy", "stopDownloadSharedOriginFiles", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new aug(vtg, null), 2, null);
    }

    public final void j(String str, Set set) {
        Intrinsics.checkNotNullParameter(set, "selected");
        Intrinsics.checkNotNullParameter(str, "button");
        vtg vtg = this.h;
        vtg.getClass();
        Intrinsics.checkNotNullParameter(set, "selected");
        Intrinsics.checkNotNullParameter(str, "button");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new bug(set, vtg, str, null), 2, null);
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        vtg vtg = this.h;
        MutableLiveData<qug> mutableLiveData = this.f;
        if (!z) {
            kg8.e("PhotoSharedMediaViewModel", "onNoneNetworkChanged", null);
            i();
            qug value = mutableLiveData.getValue();
            if (value != null && (value instanceof qug.b)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new xtg(vtg, null), 2, null);
            }
        } else if (connectType == NetworkMonitor.ConnectType.MOBILE) {
            kg8.e("PhotoSharedMediaViewModel", "onMobileNetworkChanged", null);
            i();
            qug value2 = mutableLiveData.getValue();
            if (value2 != null && (value2 instanceof qug.b)) {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new wtg(vtg, null), 2, null);
            }
        } else {
            kg8.e("PhotoSharedMediaViewModel", "onWifiNetworkChanged", null);
            qug value3 = mutableLiveData.getValue();
            if (value3 != null) {
                if ((value3 instanceof qug.e) || (value3 instanceof qug.d)) {
                    Set<fue> set = this.e;
                    vtg.getClass();
                    Intrinsics.checkNotNullParameter(set, "selected");
                    vtg.h = false;
                    Job unused3 = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ztg(set, false, vtg, null), 2, null);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        NetworkMonitor.a(this);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        NetworkMonitor.f(this);
    }
}
