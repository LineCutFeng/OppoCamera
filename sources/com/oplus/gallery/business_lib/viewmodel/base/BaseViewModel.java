package com.oplus.gallery.business_lib.viewmodel.base;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.window.layout.FoldingFeature;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.d65;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.jy1;
import com.oplus.aiunit.vision.kmn;
import com.oplus.aiunit.vision.lwh;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.wd8;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import java.io.Closeable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: BaseViewModel.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003^_`B\u000f\u0012\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u000e\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\bH\u0017J\b\u0010\u000b\u001a\u00020\bH\u0017J\b\u0010\f\u001a\u00020\bH\u0017J\b\u0010\r\u001a\u00020\bH\u0017J\b\u0010\u000e\u001a\u00020\bH\u0017J\b\u0010\u000f\u001a\u00020\bH\u0017J\u0006\u0010\u0010\u001a\u00020\u0005J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0016J4\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u0019J\u001c\u0010\u001c\u001a\u00020\b2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u0019J2\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u0019J\u0006\u0010 \u001a\u00020\u0005J.\u0010#\u001a\u00020\b2\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120!2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\b0\u0019H\u0002R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020\u00128DX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,8\u0006@BX\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00103\u001a\u0002028\u0004X\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u00109\u001a\u0002028DX\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u00106R\u001b\u0010<\u001a\u0002028DX\u0002¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u00106R \u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0004X\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010D\u001a\u00020\u00058DX\u0002¢\u0006\f\n\u0004\bC\u0010(\u001a\u0004\bD\u0010ER\u001f\u0010K\u001a\u00020G*\u00020F8DX\u0002¢\u0006\f\n\u0004\bH\u0010(\u001a\u0004\bI\u0010JR(\u0010M\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00050\u00050=8\u0004X\u0004¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bN\u0010BR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050O8\u0006¢\u0006\f\n\u0004\b\u0007\u0010P\u001a\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020S8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020>0O8F¢\u0006\u0006\u001a\u0004\bW\u0010R¨\u0006a"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/window/layout/FoldingFeature;", "", "isFullyFold", "needExit", "", "setNeedExit", "onCreate", "onStart", "onResume", "onPause", "onStop", "onDestroy", "isResumed", "onCleared", "", "getTag", "Landroid/content/Context;", "context", "name", "", "sceneId", "Lkotlin/Function1;", "onLoadedActionInMain", "loadLabelGalleryIdList", "loadStudyGalleryIdList", "", "names", "loadLocationGalleryIdList", "isPositiveOrderFromSetting", "Lcom/oplus/aiunit/vision/ecb;", "job", "loadGalleryIdList", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "clazzSimpleName$delegate", "Lkotlin/Lazy;", "getClazzSimpleName", "()Ljava/lang/String;", "clazzSimpleName", "Landroidx/lifecycle/Lifecycle$Event;", "<set-?>", "lifeEvent", "Landroidx/lifecycle/Lifecycle$Event;", "getLifeEvent", "()Landroidx/lifecycle/Lifecycle$Event;", "Lcom/oplus/aiunit/vision/iwh;", "session", "Lcom/oplus/aiunit/vision/iwh;", "getSession", "()Lcom/oplus/aiunit/vision/iwh;", "decodeSession$delegate", "getDecodeSession", "decodeSession", "subDecodeSession$delegate", "getSubDecodeSession", "subDecodeSession", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel$b;", "foldStatusDiffLiveData", "Landroidx/lifecycle/MutableLiveData;", "getFoldStatusDiffLiveData", "()Landroidx/lifecycle/MutableLiveData;", "isFoldRemapDisplayEnabled$delegate", "isFoldRemapDisplayEnabled", "()Z", "Lkotlinx/coroutines/Dispatchers;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "ReloadTask$delegate", "getReloadTask", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", BaseViewModel.RELOAD_COROUTINE_NAME, "kotlin.jvm.PlatformType", "internalNeedExit", "getInternalNeedExit", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "getNeedExit", "()Landroidx/lifecycle/LiveData;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getFoldStatusDiff", "foldStatusDiff", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "FoldStatus", "b", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class BaseViewModel extends AndroidViewModel implements LifecycleObserver, CoroutineScope {
    public static final a Companion = new a();
    public static final String RELOAD_COROUTINE_NAME = "ReloadTask";
    private static final String TAG = "BaseViewModel";
    private final Context context;
    private final MutableLiveData<Boolean> internalNeedExit;
    private final LiveData<Boolean> needExit;
    private final /* synthetic */ kmn $$delegate_0 = new kmn();
    private final Lazy clazzSimpleName$delegate = LazyKt.lazy(new d(this));
    private Lifecycle.Event lifeEvent = Lifecycle.Event.ON_ANY;
    private final iwh session = hwh.d(tb5.f10271a, 0, null, 3);
    private final Lazy decodeSession$delegate = LazyKt.lazy(new e(this));
    private final Lazy subDecodeSession$delegate = LazyKt.lazy(new h(this));
    private final MutableLiveData<b> foldStatusDiffLiveData = new MutableLiveData<>();
    private final Lazy isFoldRemapDisplayEnabled$delegate = LazyKt.lazy(f.INSTANCE);
    private final Lazy ReloadTask$delegate = LazyKt.lazy(new c(this));

    /* compiled from: BaseViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel$FoldStatus;", "", "(Ljava/lang/String;I)V", "isClosed", "", "()Z", IndexProtocol.INDEX_STATE_NOT_SUPPORTED, "OPENED", "CLOSED", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class FoldStatus extends Enum<FoldStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FoldStatus[] $VALUES;
        public static final FoldStatus NOT_SUPPORTED = new FoldStatus(IndexProtocol.INDEX_STATE_NOT_SUPPORTED, 0);
        public static final FoldStatus OPENED = new FoldStatus("OPENED", 1);
        public static final FoldStatus CLOSED = new FoldStatus("CLOSED", 2);

        private static final /* synthetic */ FoldStatus[] $values() {
            return new FoldStatus[]{NOT_SUPPORTED, OPENED, CLOSED};
        }

        static {
            FoldStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FoldStatus(String str, int i) {
        }

        public static EnumEntries<FoldStatus> getEntries() {
            return $ENTRIES;
        }

        public static FoldStatus valueOf(String str) {
            return (FoldStatus) Enum.valueOf(FoldStatus.class, str);
        }

        public static FoldStatus[] values() {
            return (FoldStatus[]) $VALUES.clone();
        }

        public final boolean isClosed() {
            if (this == CLOSED) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final FoldStatus f13733a;
        public final FoldStatus b;

        public b(FoldStatus foldStatus, FoldStatus foldStatus2) {
            Intrinsics.checkNotNullParameter(foldStatus2, "newFoldStatus");
            this.f13733a = foldStatus;
            this.b = foldStatus2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f13733a == (bVar = (b) obj).f13733a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            FoldStatus foldStatus = this.f13733a;
            if (foldStatus == null) {
                i = 0;
            } else {
                i = foldStatus.hashCode();
            }
            return this.b.hashCode() + (i * 31);
        }

        public final String toString() {
            return "FoldStatusDiff(oldFoldStatus=" + this.f13733a + ", newFoldStatus=" + this.b + ')';
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        final /* synthetic */ BaseViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseViewModel baseViewModel) {
            super(0);
            this.this$0 = baseViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("ReloadTask-" + this.this$0.getClazzSimpleName(), 10));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ BaseViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseViewModel baseViewModel) {
            super(0);
            this.this$0 = baseViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getClass().getSimpleName();
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<iwh> {
        final /* synthetic */ BaseViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseViewModel baseViewModel) {
            super(0);
            this.this$0 = baseViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            hwh hwh = tb5.f10271a;
            hwh hwh2 = tb5.c;
            return hwh2.c(4, this.this$0.getTag() + "#Decode");
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_fold_remap_display_enabled", false, 6));
        }
    }

    /* compiled from: BaseViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel$loadGalleryIdList$1$1", f = "BaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel$loadGalleryIdList$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Future<String> $future;
        final /* synthetic */ Function1<String, Unit> $onLoadedActionInMain;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Future<String> future, Function1<? super String, Unit> function1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$future = future;
            this.$onLoadedActionInMain = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$future, this.$onLoadedActionInMain, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) d65.b(this.$future);
                if (str != null) {
                    this.$onLoadedActionInMain.invoke(str);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<iwh> {
        final /* synthetic */ BaseViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseViewModel baseViewModel) {
            super(0);
            this.this$0 = baseViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            hwh hwh = tb5.f10271a;
            return ((hwh) tb5.d.getValue()).c(4, this.this$0.getTag() + "#SubDecode");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.context = application;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.internalNeedExit = mutableLiveData;
        this.needExit = mutableLiveData;
    }

    private final void loadGalleryIdList(ecb<String> ecb, Function1<? super String, Unit> function1) {
        this.session.i(ecb, new wd8(function1) { // from class: com.oplus.aiunit.vision.hy1
            public final /* synthetic */ Function1 b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future) {
                BaseViewModel.loadGalleryIdList$lambda$0(BaseViewModel.this, this.b, future);
            }
        });
    }

    /* access modifiers changed from: private */
    public static final void loadGalleryIdList$lambda$0(BaseViewModel baseViewModel, Function1 function1, Future future) {
        Intrinsics.checkNotNullParameter(baseViewModel, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$onLoadedActionInMain");
        Intrinsics.checkNotNullParameter(future, "future");
        Job unused = BuildersKt__Builders_commonKt.launch$default(baseViewModel, tfj.i(Dispatchers.INSTANCE), null, new g(future, function1, null), 2, null);
    }

    /* access modifiers changed from: private */
    public static final String loadLabelGalleryIdList$lambda$1(Context context, String str, int i, fcb fcb) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(str, "$name");
        Intrinsics.checkNotNullParameter(fcb, "it");
        String str2 = cjj.f2821a;
        return cjj.d(context, amj.y + Constants.STRING_VALUE_UNSET + amj.T + "=" + Uri.encode(str) + BuildHeader.CONNECT_CHAR + amj.V + "=" + i);
    }

    /* access modifiers changed from: private */
    public static final String loadLocationGalleryIdList$lambda$3(List list, Context context, fcb fcb) {
        Intrinsics.checkNotNullParameter(list, "$names");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(fcb, "it");
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(",");
            }
            String str2 = cjj.f2821a;
            sb.append(cjj.d(context, amj.u + Constants.STRING_VALUE_UNSET + amj.T + "=" + Uri.encode(str) + BuildHeader.CONNECT_CHAR + amj.a0 + "=4"));
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.Object, java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String loadStudyGalleryIdList$lambda$2(com.oplus.aiunit.vision.fcb r9) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.oplus.aiunit.vision.wel r9 = com.oplus.aiunit.vision.wel.f11668a
            r9.getClass()
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.lang.String r0 = ""
            r9.element = r0
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x00a6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00a6
            r1.<init>()     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.gfi$a r2 = new com.oplus.aiunit.vision.gfi$a     // Catch: all -> 0x00a6
            r2.<init>()     // Catch: all -> 0x00a6
            r3 = 0
            r2.f6623a = r3     // Catch: all -> 0x00a6
            r3 = 20
            r2.b = r3     // Catch: all -> 0x00a6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00a6
            java.lang.String r4 = " SELECT local_media._id AS id FROM local_media INNER JOIN scan_study ON local_media._data = scan_study._data WHERE "
            r3.<init>(r4)     // Catch: all -> 0x00a6
            java.lang.String r4 = com.oplus.aiunit.vision.wel.b     // Catch: all -> 0x00a6
            r3.append(r4)     // Catch: all -> 0x00a6
            java.lang.String r4 = " AND local_media.is_trashed = 0 "
            r3.append(r4)     // Catch: all -> 0x00a6
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x00a6
            r2.f = r3     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.e93 r3 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x00a6
            r3.<init>()     // Catch: all -> 0x00a6
            r2.h = r3     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.gfi r3 = new com.oplus.aiunit.vision.gfi     // Catch: all -> 0x00a6
            r3.<init>(r2)     // Catch: all -> 0x00a6
            java.lang.Object r2 = r3.a()     // Catch: all -> 0x00a6
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: all -> 0x00a6
            if (r2 == 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: all -> 0x00a6
            java.io.Closeable r2 = (java.io.Closeable) r2     // Catch: all -> 0x00a6
            r3 = r2
            android.database.Cursor r3 = (android.database.Cursor) r3     // Catch: all -> 0x008e
            java.lang.String r4 = "id"
            int r4 = r3.getColumnIndex(r4)     // Catch: all -> 0x008e
        L_0x0060:
            boolean r5 = r3.moveToNext()     // Catch: all -> 0x008e
            java.lang.String r6 = ","
            if (r5 == 0) goto L_0x0073
            long r7 = r3.getLong(r4)     // Catch: all -> 0x008e
            r1.append(r7)     // Catch: all -> 0x008e
            r1.append(r6)     // Catch: all -> 0x008e
            goto L_0x0060
        L_0x0073:
            int r3 = r1.lastIndexOf(r6)     // Catch: all -> 0x008e
            int r4 = r1.length()     // Catch: all -> 0x008e
            int r4 = r4 + -1
            if (r3 != r4) goto L_0x0088
            int r3 = r1.length()     // Catch: all -> 0x008e
            int r3 = r3 + -1
            r1.deleteCharAt(r3)     // Catch: all -> 0x008e
        L_0x0088:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008e
            kotlin.io.CloseableKt.closeFinally(r2, r0)     // Catch: all -> 0x00a6
            goto L_0x0095
        L_0x008e:
            r1 = move-exception
            throw r1     // Catch: all -> 0x0090
        L_0x0090:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: all -> 0x00a6
            throw r3     // Catch: all -> 0x00a6
        L_0x0095:
            java.lang.String r2 = r1.toString()     // Catch: all -> 0x00a6
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: all -> 0x00a6
            r9.element = r2     // Catch: all -> 0x00a6
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x00a6
            goto L_0x00b1
        L_0x00a6:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x00b1:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            r2 = 3
            java.lang.String r3 = "StudyDBTableHelper"
            if (r1 == 0) goto L_0x00c3
            com.oplus.aiunit.vision.dfl r4 = new com.oplus.aiunit.vision.dfl
            r4.<init>(r1)
            r1 = 4
            com.oplus.aiunit.vision.kg8.s(r3, r2, r0, r4, r1)
        L_0x00c3:
            com.oplus.aiunit.vision.efl r0 = new com.oplus.aiunit.vision.efl
            r0.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r0)
            T r9 = r9.element
            java.lang.String r9 = (java.lang.String) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel.loadStudyGalleryIdList$lambda$2(com.oplus.aiunit.vision.fcb):java.lang.String");
    }

    public final String getClazzSimpleName() {
        Object value = this.clazzSimpleName$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public final iwh getDecodeSession() {
        return (iwh) this.decodeSession$delegate.getValue();
    }

    public final LiveData<b> getFoldStatusDiff() {
        return this.foldStatusDiffLiveData;
    }

    public final MutableLiveData<b> getFoldStatusDiffLiveData() {
        return this.foldStatusDiffLiveData;
    }

    public final MutableLiveData<Boolean> getInternalNeedExit() {
        return this.internalNeedExit;
    }

    @Override // com.oplus.aiunit.vision.yca
    public Lifecycle.Event getLifeCycleEvent() {
        return getLifeEvent();
    }

    public final Lifecycle.Event getLifeEvent() {
        return this.lifeEvent;
    }

    public final LiveData<Boolean> getNeedExit() {
        return this.needExit;
    }

    public final ExecutorCoroutineDispatcher getReloadTask(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) this.ReloadTask$delegate.getValue();
    }

    public final iwh getSession() {
        return this.session;
    }

    public final iwh getSubDecodeSession() {
        return (iwh) this.subDecodeSession$delegate.getValue();
    }

    public String getTag() {
        return TAG;
    }

    public final boolean isFoldRemapDisplayEnabled() {
        return ((Boolean) this.isFoldRemapDisplayEnabled$delegate.getValue()).booleanValue();
    }

    public final boolean isFullyFold(FoldingFeature foldingFeature) {
        if (foldingFeature == null) {
            return true;
        }
        return false;
    }

    public final boolean isPositiveOrderFromSetting() {
        return e01.j().e();
    }

    public final boolean isResumed() {
        if (this.lifeEvent == Lifecycle.Event.ON_RESUME) {
            return true;
        }
        return false;
    }

    public final void loadLabelGalleryIdList(Context context, String str, int i, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "onLoadedActionInMain");
        loadGalleryIdList(new ecb(context, str, i) { // from class: com.oplus.aiunit.vision.ky1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f6530a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;

            {
                this.f6530a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.ecb
            public final Object e(fcb fcb) {
                return BaseViewModel.loadLabelGalleryIdList$lambda$1(this.f6530a, this.b, this.c, fcb);
            }
        }, function1);
    }

    public final void loadLocationGalleryIdList(Context context, List<String> list, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "names");
        Intrinsics.checkNotNullParameter(function1, "onLoadedActionInMain");
        loadGalleryIdList(new ecb(context, list) { // from class: com.oplus.aiunit.vision.iy1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f5675a;
            public final /* synthetic */ Context b;

            {
                this.f5675a = r2;
                this.b = r1;
            }

            @Override // com.oplus.aiunit.vision.ecb
            public final Object e(fcb fcb) {
                return BaseViewModel.loadLocationGalleryIdList$lambda$3(this.f5675a, this.b, fcb);
            }
        }, function1);
    }

    public final void loadStudyGalleryIdList(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onLoadedActionInMain");
        loadGalleryIdList(new jy1(), function1);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.session.k();
        getDecodeSession().k();
        getSubDecodeSession().k();
        ExecutorCoroutineDispatcher executorCoroutineDispatcher = null;
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        ExecutorCoroutineDispatcher reloadTask = getReloadTask(Dispatchers.INSTANCE);
        if (reloadTask instanceof Closeable) {
            executorCoroutineDispatcher = reloadTask;
        }
        if (executorCoroutineDispatcher != null) {
            executorCoroutineDispatcher.close();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.lifeEvent = Lifecycle.Event.ON_CREATE;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.lifeEvent = Lifecycle.Event.ON_DESTROY;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.lifeEvent = Lifecycle.Event.ON_PAUSE;
        this.session.l();
        getDecodeSession().l();
        getSubDecodeSession().l();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.lifeEvent = Lifecycle.Event.ON_RESUME;
        this.session.m();
        getDecodeSession().m();
        getSubDecodeSession().m();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.lifeEvent = Lifecycle.Event.ON_START;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.lifeEvent = Lifecycle.Event.ON_STOP;
    }

    public final void setNeedExit(boolean z) {
        this.internalNeedExit.postValue(Boolean.valueOf(z));
    }
}
