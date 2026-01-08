package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.cma;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.ick;
import com.oplus.aiunit.vision.k2c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xck;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.sharealbum.bean.NewMsgResponse;
import com.oplus.sharealbum.bean.SharedAlbumRequest;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMainTabViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumMainTabViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumMainTabViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15454a = LazyKt.lazy(a.INSTANCE);
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<NewMsgResponse> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public final MutableLiveData h;
    public final MutableLiveData i;

    /* compiled from: SharedAlbumMainTabViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ick> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ick invoke() {
            return new ick();
        }
    }

    /* compiled from: SharedAlbumMainTabViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel$refreshRedPoint$1", f = "SharedAlbumMainTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumMainTabViewModel this$0;

        /* compiled from: SharedAlbumMainTabViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<NewMsgResponse, Unit> {
            final /* synthetic */ SharedAlbumMainTabViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SharedAlbumMainTabViewModel sharedAlbumMainTabViewModel) {
                super(1);
                this.this$0 = sharedAlbumMainTabViewModel;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NewMsgResponse newMsgResponse) {
                invoke(newMsgResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(NewMsgResponse newMsgResponse) {
                if (newMsgResponse != null) {
                    this.this$0.d.postValue(newMsgResponse);
                } else {
                    kg8.o("SharedAlbumMainTabViewModel", "refreshRedPoint fail: res is null", null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumMainTabViewModel sharedAlbumMainTabViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumMainTabViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.this$0);
                C0999b bVar = C0999b.INSTANCE;
                ((ick) this.this$0.f15454a.getValue()).getClass();
                Intrinsics.checkNotNullParameter(aVar, "successCallback");
                Intrinsics.checkNotNullParameter(bVar, "errorCallback");
                String str = xck.b;
                k2c.b(((cma) xck.b.a().a()).k(new SharedAlbumRequest()), aVar, bVar);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: SharedAlbumMainTabViewModel.kt */
        /* renamed from: com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0999b extends Lambda implements Function2<Integer, String, Unit> {
            public static final C0999b INSTANCE = new C0999b();

            public C0999b() {
                super(2);
            }

            public final void invoke(int i, String str) {
                kg8.o("SharedAlbumMainTabViewModel", dl2.a("refreshRedPoint fail: code = ", i, ", msg = ", str), null);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumMainTabViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        MutableLiveData<NewMsgResponse> mutableLiveData3 = new MutableLiveData<>();
        this.d = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.e = mutableLiveData4;
        this.f = mutableLiveData;
        this.g = mutableLiveData2;
        this.h = mutableLiveData3;
        this.i = mutableLiveData4;
    }

    public final void C() {
        this.b.postValue(Boolean.TRUE);
    }

    public final void D() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
        au3.d().s();
    }
}
