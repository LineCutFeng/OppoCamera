package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.ahk;
import com.oplus.aiunit.vision.ajk;
import com.oplus.aiunit.vision.bhk;
import com.oplus.aiunit.vision.cma;
import com.oplus.aiunit.vision.ehk;
import com.oplus.aiunit.vision.fhk;
import com.oplus.aiunit.vision.fik;
import com.oplus.aiunit.vision.ghk;
import com.oplus.aiunit.vision.hhk;
import com.oplus.aiunit.vision.k2c;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.mfk;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.ofk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.soa;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tck;
import com.oplus.aiunit.vision.thk;
import com.oplus.aiunit.vision.u7n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.xck;
import com.oplus.aiunit.vision.xgk;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zdk;
import com.oplus.aiunit.vision.zgk;
import com.oplus.aiunit.vision.zhk;
import com.oplus.aiunit.vision.zs5;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumUserResponse;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.QueryItemRequest;
import com.oplus.sharealbum.bean.QueryItemResponse;
import com.oplus.sharealbum.net.ApiResponse;
import com.oplus.sharealbum.state.CloudKitSharedState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/gallery/standard_lib/util/network/NetworkMonitor$b;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1218:1\n1774#2,4:1219\n1774#2,4:1224\n1855#2,2:1230\n1#3:1223\n215#4,2:1228\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel\n*L\n263#1:1219,4\n563#1:1224,4\n796#1:1230,2\n665#1:1228,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumTimelineViewModel extends BaseViewModel implements NetworkMonitor.b {
    public final SharedAlbumSingleLiveData<SharedAlbumResponse> c;
    public final SharedAlbumSingleLiveData d;
    public final SharedAlbumSingleLiveData<Integer> f;
    public final SharedAlbumSingleLiveData g;
    public final SharedAlbumSingleLiveData<zhk> h;
    public final SharedAlbumSingleLiveData i;
    public final SharedAlbumSingleLiveData<String> j;
    public final SharedAlbumSingleLiveData k;
    public ofk l;
    public volatile boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public final SharedAlbumSingleLiveData<Boolean> r;
    public final SharedAlbumSingleLiveData s;

    /* renamed from: a  reason: collision with root package name */
    public String f15457a = "";
    public final zdk b = new zdk();
    public final Lazy e = LazyKt.lazy(k.INSTANCE);
    public final e m = new e(this, Looper.getMainLooper());
    public zs5 q = zs5.a.a(CollectionsKt.emptyList());
    public final ConcurrentHashMap<Long, Double> t = new ConcurrentHashMap<>();

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f15458a;
        public boolean b;
        public int c;
        public String d = "";
        public boolean e = true;
        public final xgk f = new xgk();

        public final Pair<Integer, List<QueryItemResponse.Item>> a(String str) {
            String str2;
            List<QueryItemResponse.Item> list;
            int i;
            Intrinsics.checkNotNullParameter(str, "albumId");
            boolean z = true;
            this.b = true;
            int i2 = this.c;
            String str3 = this.d;
            this.f.getClass();
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str3, "pageSession");
            QueryItemRequest queryItemRequest = new QueryItemRequest(str, str3, i2);
            String str4 = xck.b;
            ApiResponse a2 = k2c.a(((cma) xck.b.a().a()).r(queryItemRequest));
            int i3 = 0;
            this.b = false;
            if (!a2.isSuccess()) {
                return new Pair<>(Integer.valueOf(a2.getCode()), CollectionsKt.emptyList());
            }
            if (this.c == 0) {
                QueryItemResponse queryItemResponse = (QueryItemResponse) a2.getData();
                if (queryItemResponse != null) {
                    i = queryItemResponse.getAllCount();
                } else {
                    i = 0;
                }
                this.f15458a = i;
            }
            QueryItemResponse queryItemResponse2 = (QueryItemResponse) a2.getData();
            if (queryItemResponse2 != null) {
                i3 = queryItemResponse2.getIndex();
            }
            this.c = i3;
            QueryItemResponse queryItemResponse3 = (QueryItemResponse) a2.getData();
            if (queryItemResponse3 == null || (str2 = queryItemResponse3.getPageSession()) == null) {
                str2 = "";
            }
            this.d = str2;
            QueryItemResponse queryItemResponse4 = (QueryItemResponse) a2.getData();
            if (queryItemResponse4 != null) {
                z = queryItemResponse4.getComplete();
            }
            this.e = z;
            QueryItemResponse queryItemResponse5 = (QueryItemResponse) a2.getData();
            if (queryItemResponse5 == null || (list = queryItemResponse5.getItems()) == null) {
                list = CollectionsKt.emptyList();
            }
            return new Pair<>(100000, list);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15459a;

        static {
            int[] iArr = new int[CloudKitSharedState.values().length];
            try {
                iArr[CloudKitSharedState.NOT_ATLAS_MEMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudKitSharedState.NO_PERMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudKitSharedState.SPACE_NOT_ENOUGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudKitSharedState.SHARED_FILE_TOO_MANY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CloudKitSharedState.METADATA_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CloudKitSharedState.SHARED_NETWORK_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f15459a = iArr;
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$addNewFile$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$addNewFile$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1603#2,9:1219\n1855#2:1228\n1856#2:1230\n1612#2:1231\n1603#2,9:1232\n1855#2:1241\n1856#2:1243\n1612#2:1244\n1#3:1229\n1#3:1242\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$addNewFile$1\n*L\n211#1:1219,9\n211#1:1228\n211#1:1230\n211#1:1231\n218#1:1232,9\n218#1:1241\n218#1:1243\n218#1:1244\n211#1:1229\n218#1:1242\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Collection<String> $paths;
        final /* synthetic */ String $uploadWay;
        final /* synthetic */ Collection<Uri> $uris;
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends android.net.Uri> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Collection<String> collection, Collection<? extends Uri> collection2, SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$paths = collection;
            this.$uris = collection2;
            this.this$0 = sharedAlbumTimelineViewModel;
            this.$uploadWay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$paths, this.$uris, this.this$0, this.$uploadWay, continuation);
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:156:0x01f8 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x0199 A[Catch: all -> 0x01dd, TRY_LEAVE, TryCatch #4 {all -> 0x01dd, blocks: (B:56:0x0189, B:57:0x0193, B:59:0x0199), top: B:145:0x0189 }] */
        /* JADX WARNING: Removed duplicated region for block: B:71:0x01f5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
            // Method dump skipped, instructions count: 1046
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$checkHasNeedUpload$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$checkHasNeedUpload$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1#2:1219\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                zdk zdk = sharedAlbumTimelineViewModel.b;
                String str = sharedAlbumTimelineViewModel.f15457a;
                zdk.getClass();
                List<qlc> f = zdk.f(str);
                int size = f.size();
                sum.a("checkHasNeedUpload upload size =", size, "SharedAlbumTimelineViewModel", null);
                if (size <= 0) {
                    return Unit.INSTANCE;
                }
                if (!NetworkMonitor.c()) {
                    kg8.e("SharedAlbumTimelineViewModel", "checkHasNeedUpload no network connected", null);
                    String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_no_network_file_no_upload, size, Boxing.boxInt(size));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    zhk.l lVar = new zhk.l();
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                    lVar.d(quantityString);
                    String string = sharedAlbumTimelineViewModel2.getContext().getString(R$string.shared_album_connect_wlan);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    lVar.c(string);
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                    sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.h, lVar);
                } else if (!NetworkMonitor.d) {
                    kg8.e("SharedAlbumTimelineViewModel", "checkHasNeedUpload network error", null);
                    String quantityString2 = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_network_error_file_no_upload, size, Boxing.boxInt(size));
                    Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                    zhk.l lVar2 = new zhk.l();
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel4 = this.this$0;
                    lVar2.d(quantityString2);
                    String string2 = sharedAlbumTimelineViewModel4.getContext().getString(R$string.shared_album_connect_wlan);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    lVar2.c(string2);
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel5 = this.this$0;
                    sharedAlbumTimelineViewModel5.T(sharedAlbumTimelineViewModel5.h, lVar2);
                } else if (NetworkMonitor.b()) {
                    kg8.e("SharedAlbumTimelineViewModel", "checkHasNeedUpload mobile connected", null);
                    long j = 0;
                    for (qlc qlc : f) {
                        j += qlc.x();
                    }
                    String string3 = this.this$0.getContext().getString(R$string.shared_album_mobile_network_is_continue_upload, Boxing.boxLong(RangesKt.coerceAtLeast(j / 1048576, 1L)));
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    zhk.k kVar = new zhk.k();
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel6 = this.this$0;
                    kVar.d(string3);
                    String string4 = sharedAlbumTimelineViewModel6.getContext().getString(R$string.shared_album_cancel_wlan_auto_upload);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    kVar.a(string4);
                    String string5 = sharedAlbumTimelineViewModel6.getContext().getString(R$string.shared_album_continue_upload);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    kVar.c(string5);
                    String string6 = sharedAlbumTimelineViewModel6.getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    kVar.b(string6);
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel7 = this.this$0;
                    sharedAlbumTimelineViewModel7.T(sharedAlbumTimelineViewModel7.h, kVar);
                } else {
                    this.this$0.X();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SharedAlbumTimelineViewModel f15460a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Looper looper) {
            super(looper);
            this.f15460a = sharedAlbumTimelineViewModel;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            this.f15460a.M();
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel) {
            super(0);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onContinueDownloadOriginFiles isDownloadingSharedOriginFiles = " + this.this$0.o;
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$onContinueDownloadOriginFiles$2", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<tck> a2 = this.this$0.q.a();
                int size = a2.size();
                if (size > 0 && !this.this$0.p) {
                    this.this$0.o = true;
                    zhk.c cVar = new zhk.c(0);
                    cVar.d(SharedAlbumTimelineViewModel.E(this.this$0, size, a2));
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                    sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.h, cVar);
                    SharedAlbumTimelineViewModel.D(this.this$0, a2);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$onLoadMore$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            SharedAlbumUserResponse owner;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!NetworkMonitor.d) {
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                    sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.f, Boxing.boxInt(-99998));
                    return Unit.INSTANCE;
                }
                Pair<Integer, List<QueryItemResponse.Item>> a2 = this.this$0.L().a(this.this$0.f15457a);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                sharedAlbumTimelineViewModel2.T(sharedAlbumTimelineViewModel2.f, a2.getFirst());
                if (a2.getFirst().intValue() == 100000) {
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                    zdk zdk = sharedAlbumTimelineViewModel3.b;
                    SharedAlbumResponse J = sharedAlbumTimelineViewModel3.J();
                    if (J == null || (owner = J.getOwner()) == null || (str = owner.getUserId()) == null) {
                        str = "";
                    }
                    zdk.getClass();
                    Intrinsics.checkNotNullParameter(str, "albumOwnerUserId");
                    List b = zdk.b(str, a2.getSecond());
                    if (!b.isEmpty()) {
                        nz1.a aVar = new nz1.a();
                        aVar.b(b);
                        new nz1(aVar).a();
                        u7n.b(null, 29, 0);
                    }
                    this.this$0.W();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$onRefresh$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            SharedAlbumUserResponse owner;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!NetworkMonitor.d) {
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                    sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.f, Boxing.boxInt(-99998));
                    return Unit.INSTANCE;
                }
                Pair<Integer, List<QueryItemResponse.Item>> a2 = this.this$0.L().a(this.this$0.f15457a);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                sharedAlbumTimelineViewModel2.T(sharedAlbumTimelineViewModel2.f, a2.getFirst());
                if (a2.getFirst().intValue() == 100000) {
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                    zdk zdk = sharedAlbumTimelineViewModel3.b;
                    String str2 = sharedAlbumTimelineViewModel3.f15457a;
                    SharedAlbumResponse J = sharedAlbumTimelineViewModel3.J();
                    if (J == null || (owner = J.getOwner()) == null || (str = owner.getUserId()) == null) {
                        str = "";
                    }
                    zdk.getClass();
                    Intrinsics.checkNotNullParameter(str2, "albumId");
                    Intrinsics.checkNotNullParameter(str, "albumOwnerUserId");
                    nz1.a aVar = new nz1.a();
                    StringBuilder a3 = yxh.a("global_id NOT NULL AND album_id = '", str2, "'");
                    ld5.a aVar2 = new ld5.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 29;
                    aVar2.e.put("no-notify", "1");
                    aVar2.f = a3.toString();
                    ld5 ld5 = new ld5(aVar2);
                    Intrinsics.checkNotNullExpressionValue(ld5, "build(...)");
                    aVar.a(ld5);
                    for (x2b x2b : zdk.b(str, a2.getSecond())) {
                        aVar.a(x2b);
                    }
                    new nz1(aVar).a();
                    u7n.b(null, 29, 0);
                    this.this$0.W();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$postDataValue$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedAlbumSingleLiveData<T> $liveData;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(T t, SharedAlbumSingleLiveData<T> sharedAlbumSingleLiveData, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$value = t;
            this.$liveData = sharedAlbumSingleLiveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$value, this.$liveData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                T t = this.$value;
                if (t != 0) {
                    this.$liveData.setValue(t);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<a> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$startDownloadSharedThumbFiles$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* compiled from: SharedAlbumTimelineViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a implements soa {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SharedAlbumTimelineViewModel f15461a;

            public a(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel) {
                this.f15461a = sharedAlbumTimelineViewModel;
            }

            @Override // com.oplus.aiunit.vision.soa
            public final void a(CloudDataType cloudDataType, List list, List list2) {
                Intrinsics.checkNotNullParameter(list, "successFileList");
                Intrinsics.checkNotNullParameter(list2, "errorFileList");
                Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
                kg8.e("SharedAlbumTimelineViewModel", "startDownloadSharedThumbFiles batchResult", null);
                this.f15461a.n = false;
            }

            @Override // com.oplus.aiunit.vision.soa
            public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
                Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
                Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
                kg8.e("SharedAlbumTimelineViewModel", "startDownloadSharedThumbFiles onIOResult cloudKitError = " + cloudKitError, null);
                if (cloudKitError.isSuccess()) {
                    this.f15461a.getContext().getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_media"), null);
                }
            }

            @Override // com.oplus.aiunit.vision.soa
            public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
                Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
                kg8.e("SharedAlbumTimelineViewModel", "startDownloadSharedThumbFiles onProgress = " + d, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                List d = zdk.d(sharedAlbumTimelineViewModel.b, sharedAlbumTimelineViewModel.f15457a);
                kg8.e("SharedAlbumTimelineViewModel", "startDownloadSharedThumbFiles size = " + d.size(), null);
                if (d.isEmpty()) {
                    this.this$0.n = false;
                    return Unit.INSTANCE;
                }
                this.this$0.n = true;
                a aVar = new a(this.this$0);
                Lazy<fik> lazy = fik.b;
                fik.b.a().e(d, aVar);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$startSync$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                mfk.d.getValue().g();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$stopDownloadSharedOriginFiles$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<tck> $values;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<tck> list, Continuation<? super n> continuation) {
            super(2, continuation);
            this.$values = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.$values, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Lazy<fik> lazy = fik.b;
                fik.b.a().h(new ArrayList(this.$values));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$stopDownloadSharedThumbFiles$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                List<tck> d = zdk.d(sharedAlbumTimelineViewModel.b, sharedAlbumTimelineViewModel.f15457a);
                Lazy<fik> lazy = fik.b;
                fik.b.a().i(d);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$stopSync$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                mfk.d.getValue().f();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$updateSyncState$3", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super q> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                zdk zdk = sharedAlbumTimelineViewModel.b;
                String str = sharedAlbumTimelineViewModel.f15457a;
                zdk.getClass();
                int e = zdk.e(str);
                if (e > 0) {
                    String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_file_count_upper_limit, e, Boxing.boxInt(e));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    zhk.j jVar = new zhk.j();
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                    jVar.d(quantityString);
                    String string = sharedAlbumTimelineViewModel2.getContext().getString(com.oplus.gallery.basebiz.R$string.common_ok);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    jVar.c(string);
                    SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                    sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.h, jVar);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$updateSyncState$4", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class r extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super r> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumTimelineViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new r(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                zdk zdk = sharedAlbumTimelineViewModel.b;
                String str = sharedAlbumTimelineViewModel.f15457a;
                zdk.getClass();
                int e = zdk.e(str);
                if (e <= 0) {
                    return Unit.INSTANCE;
                }
                String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_no_network_file_no_upload, e, Boxing.boxInt(e));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                zhk.l lVar = new zhk.l();
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                lVar.d(quantityString);
                String string = sharedAlbumTimelineViewModel2.getContext().getString(R$string.shared_album_connect_wlan);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                lVar.c(string);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.h, lVar);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((r) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumTimelineViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        SharedAlbumSingleLiveData<SharedAlbumResponse> sharedAlbumSingleLiveData = new SharedAlbumSingleLiveData<>();
        this.c = sharedAlbumSingleLiveData;
        this.d = sharedAlbumSingleLiveData;
        SharedAlbumSingleLiveData<Integer> sharedAlbumSingleLiveData2 = new SharedAlbumSingleLiveData<>();
        this.f = sharedAlbumSingleLiveData2;
        this.g = sharedAlbumSingleLiveData2;
        SharedAlbumSingleLiveData<zhk> sharedAlbumSingleLiveData3 = new SharedAlbumSingleLiveData<>();
        this.h = sharedAlbumSingleLiveData3;
        this.i = sharedAlbumSingleLiveData3;
        SharedAlbumSingleLiveData<String> sharedAlbumSingleLiveData4 = new SharedAlbumSingleLiveData<>();
        this.j = sharedAlbumSingleLiveData4;
        this.k = sharedAlbumSingleLiveData4;
        SharedAlbumSingleLiveData<Boolean> sharedAlbumSingleLiveData5 = new SharedAlbumSingleLiveData<>();
        this.r = sharedAlbumSingleLiveData5;
        this.s = sharedAlbumSingleLiveData5;
    }

    public static final int C(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel) {
        double d2 = 0.0d;
        for (Map.Entry<Long, Double> entry : sharedAlbumTimelineViewModel.t.entrySet()) {
            d2 += entry.getValue().doubleValue();
        }
        return (int) d2;
    }

    public static final void D(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, List list) {
        sharedAlbumTimelineViewModel.getClass();
        if (list.isEmpty()) {
            kg8.H("SharedAlbumTimelineViewModel", 3, zgk.INSTANCE);
            return;
        }
        kg8.c("SharedAlbumTimelineViewModel", 3, ahk.INSTANCE);
        sharedAlbumTimelineViewModel.q = zs5.a.a(list);
        sharedAlbumTimelineViewModel.t.clear();
        bhk bhk = new bhk(sharedAlbumTimelineViewModel, list);
        ArrayList arrayList = new ArrayList(sharedAlbumTimelineViewModel.q.f13117a.values());
        Lazy<fik> lazy = fik.b;
        fik.b.a().d(sharedAlbumTimelineViewModel.q, arrayList, bhk);
    }

    public static final String E(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, int i2, List list) {
        sharedAlbumTimelineViewModel.getClass();
        Iterator it = list.iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            if (((tck) it.next()).h == 103) {
                i3++;
            } else {
                i4++;
            }
        }
        if (i3 == 0) {
            String quantityString = sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(com.oplus.gallery.basebiz.R$plurals.base_downloading_photo, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        } else if (i4 == 0) {
            String quantityString2 = sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(com.oplus.gallery.basebiz.R$plurals.base_downloading_video, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNull(quantityString2);
            return quantityString2;
        } else {
            String quantityString3 = sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(com.oplus.gallery.basebiz.R$plurals.base_downloading_item, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNull(quantityString3);
            return quantityString3;
        }
    }

    public static void V(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Set set) {
        sharedAlbumTimelineViewModel.getClass();
        Intrinsics.checkNotNullParameter(set, "selected");
        sharedAlbumTimelineViewModel.p = false;
        Job unused = BuildersKt__Builders_commonKt.launch$default(sharedAlbumTimelineViewModel, Dispatchers.getIO(), null, new hhk(set, false, sharedAlbumTimelineViewModel, null), 2, null);
    }

    public final void F(Collection<String> collection, Collection<? extends Uri> collection2, String str) {
        Intrinsics.checkNotNullParameter(collection, "paths");
        Intrinsics.checkNotNullParameter(collection2, "uris");
        Intrinsics.checkNotNullParameter(str, "uploadWay");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new c(collection, collection2, this, str, null), 2, null);
    }

    @SuppressLint({"StringFormatMatches"})
    public final void H() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new d(this, null), 2, null);
    }

    public final void I() {
        kg8.e("SharedAlbumTimelineViewModel", "clearDownloadData", null);
        this.q = zs5.a.a(CollectionsKt.emptyList());
        this.p = true;
        this.t.clear();
    }

    public final SharedAlbumResponse J() {
        return this.c.getValue();
    }

    public final String K() {
        String albumName;
        SharedAlbumResponse J = J();
        if (J == null || (albumName = J.getAlbumName()) == null) {
            return "";
        }
        return albumName;
    }

    public final a L() {
        return (a) this.e.getValue();
    }

    public final void M() {
        ajk value = ajk.c.getValue();
        String str = this.f15457a;
        value.getClass();
        Intrinsics.checkNotNullParameter(str, "albumId");
        ofk ofk = value.f1958a.get(str);
        kg8.e("SharedAlbumTimelineViewModel", "getSyncState value = " + ofk, null);
        if (ofk != null) {
            ofk ofk2 = this.l;
            if (ofk2 == null) {
                this.l = ofk;
                d0();
            } else if (ofk.b != ofk2.b) {
                this.l = ofk;
                d0();
            }
        }
        this.m.sendEmptyMessageDelayed(11, 1000);
    }

    public final boolean N() {
        boolean z;
        a L = L();
        if (L.b || L.e) {
            return false;
        }
        if (L.d.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void O() {
        kg8.c("SharedAlbumTimelineViewModel", 3, new f(this));
        if (!this.o) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new g(this, null), 2, null);
        }
    }

    public final void P() {
        kg8.e("SharedAlbumTimelineViewModel", "onLoadMore", null);
        if (N()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new h(this, null), 2, null);
        }
    }

    public final void S() {
        kg8.e("SharedAlbumTimelineViewModel", "onRefresh", null);
        if (!L().b) {
            a L = L();
            L.c = 0;
            L.d = "";
            L.e = false;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new i(this, null), 2, null);
        }
    }

    public final <T> void T(SharedAlbumSingleLiveData<T> sharedAlbumSingleLiveData, T t) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new j(t, sharedAlbumSingleLiveData, null), 2, null);
    }

    public final void U() {
        int size = this.q.b.size();
        if (size > 0) {
            String quantityString = getContext().getResources().getQuantityString(R$plurals.shared_album_download_from_sharing, size, Integer.valueOf(size));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            T(this.j, quantityString);
        }
    }

    public final void W() {
        k3c.a(new StringBuilder("startDownloadSharedThumbFiles isDownloadingThumbnail = "), this.n, "SharedAlbumTimelineViewModel", null);
        if (!this.n) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new l(this, null), 2, null);
        }
    }

    public final void X() {
        kg8.e("SharedAlbumTimelineViewModel", "startSync", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new m(null), 2, null);
    }

    public final void Y() {
        kg8.e("SharedAlbumTimelineViewModel", "stopDownloadSharedOriginFiles", null);
        this.o = false;
        List<tck> a2 = this.q.a();
        if (!a2.isEmpty()) {
            this.p = true;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new n(a2, null), 2, null);
        }
    }

    public final void Z() {
        kg8.e("SharedAlbumTimelineViewModel", "stopDownloadSharedThumbFiles", null);
        this.n = false;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new o(this, null), 2, null);
    }

    public final void a0() {
        kg8.e("SharedAlbumTimelineViewModel", "stopSync", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new p(null), 2, null);
    }

    public final void b0(int i2, String str) {
        int i3;
        Intrinsics.checkNotNullParameter(str, "button");
        String str2 = this.f15457a;
        SharedAlbumResponse J = J();
        if (J != null) {
            i3 = J.getType();
        } else {
            i3 = 0;
        }
        Intrinsics.checkNotNullParameter(str2, "albumId");
        Intrinsics.checkNotNullParameter(str, "button");
        ynm.c(kom.b, "2006021010", "2006021", null, false, new thk(str2, i3, str, i2), 12);
    }

    public final void c0() {
        boolean z;
        Integer num = (Integer) this.g.getValue();
        if (num == null) {
            num = 100000;
        }
        int intValue = num.intValue();
        boolean z2 = true;
        if (L().f15458a == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(intValue == -99998 || intValue == -99999)) {
            z2 = false;
        }
        if (z && z2) {
            S();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0066, code lost:
        if (r1.getMaster() == true) goto L_0x006a;
     */
    @android.annotation.SuppressLint({"StringFormatMatches"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.ofk r1 = r7.l
            r2 = 0
            if (r1 == 0) goto L_0x0008
            com.oplus.sharealbum.state.CloudKitSharedState r1 = r1.b
            goto L_0x0009
        L_0x0008:
            r1 = r2
        L_0x0009:
            if (r1 != 0) goto L_0x000d
            r1 = -1
            goto L_0x0015
        L_0x000d:
            int[] r3 = com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel.b.f15459a
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L_0x0015:
            com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData<com.oplus.aiunit.vision.zhk> r3 = r7.h
            java.lang.String r4 = "getString(...)"
            switch(r1) {
                case 1: goto L_0x00b0;
                case 2: goto L_0x00b0;
                case 3: goto L_0x005b;
                case 4: goto L_0x0045;
                case 5: goto L_0x0040;
                case 6: goto L_0x002a;
                default: goto L_0x001c;
            }
        L_0x001c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "updateSyncState uploadState = "
            r1.<init>(r3)
            com.oplus.aiunit.vision.ofk r0 = r7.l
            if (r0 == 0) goto L_0x00da
            goto L_0x00d1
        L_0x002a:
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            r3 = 0
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$r r4 = new com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$r
            r4.<init>(r7, r2)
            r5 = 2
            r6 = 0
            r0 = r7
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            goto L_0x00e0
        L_0x0040:
            r7.W()
            goto L_0x00e0
        L_0x0045:
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            r3 = 0
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$q r4 = new com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$q
            r4.<init>(r7, r2)
            r5 = 2
            r6 = 0
            r0 = r7
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            goto L_0x00e0
        L_0x005b:
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r1 = r7.J()
            if (r1 == 0) goto L_0x0069
            boolean r1 = r1.getMaster()
            r2 = 1
            if (r1 != r2) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r2 = 0
        L_0x006a:
            if (r2 == 0) goto L_0x0087
            android.content.Context r1 = r7.getContext()
            int r2 = com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_cloud_no_space_no_upload
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.content.Context r0 = r7.getContext()
            int r2 = com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_upgrade_cloud_space
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            goto L_0x00a1
        L_0x0087:
            android.content.Context r1 = r7.getContext()
            int r2 = com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_creator_cloud_no_space_no_upload
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.content.Context r0 = r7.getContext()
            int r2 = com.oplus.gallery.basebiz.R$string.common_ok
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
        L_0x00a1:
            com.oplus.aiunit.vision.zhk$b r2 = new com.oplus.aiunit.vision.zhk$b
            r2.<init>()
            r2.d(r1)
            r2.c(r0)
            r3.setValue(r2)
            goto L_0x00e0
        L_0x00b0:
            com.oplus.aiunit.vision.zhk$i r1 = new com.oplus.aiunit.vision.zhk$i
            r1.<init>()
            android.content.Context r2 = r7.getContext()
            int r5 = com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_your_be_removed
            java.lang.String r0 = r7.K()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r2.getString(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.a(r0)
            r3.setValue(r1)
            goto L_0x00e0
        L_0x00d1:
            com.oplus.sharealbum.state.CloudKitSharedState r0 = r0.b
            if (r0 == 0) goto L_0x00da
            java.lang.String r0 = r0.name()
            goto L_0x00db
        L_0x00da:
            r0 = r2
        L_0x00db:
            java.lang.String r3 = "SharedAlbumTimelineViewModel"
            com.oplus.aiunit.vision.zr2.e(r1, r0, r3, r2)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel.d0():void");
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        boolean z2 = true;
        int i2 = 0;
        if (!z) {
            kg8.e("SharedAlbumTimelineViewModel", "onNoneNetworkChanged", null);
            ofk ofk = this.l;
            if (ofk == null || !ofk.f8030a) {
                z2 = false;
            }
            if (z2) {
                a0();
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new ghk(this, null), 2, null);
            }
            Z();
            Y();
            zhk zhk = (zhk) this.i.getValue();
            if (zhk != null && (zhk instanceof zhk.c)) {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new ehk(this, null), 2, null);
            }
        } else if (connectType == NetworkMonitor.ConnectType.MOBILE) {
            kg8.e("SharedAlbumTimelineViewModel", "onMobileNetworkChanged", null);
            c0();
            ofk ofk2 = this.l;
            if (ofk2 == null || !ofk2.f8030a) {
                z2 = false;
            }
            if (z2) {
                a0();
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new fhk(this, null), 2, null);
            } else {
                H();
            }
            W();
            Y();
            List<tck> a2 = this.q.a();
            int size = a2.size();
            sum.a("showDownloadMobileNetworkState size = ", size, "SharedAlbumTimelineViewModel", null);
            if (size > 0) {
                this.p = false;
                for (tck tck : a2) {
                    i2 += tck.l;
                }
                String quantityString = getContext().getResources().getQuantityString(R$plurals.shared_album_poject, size, Integer.valueOf(size), Long.valueOf(((long) i2) / 1048576));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                String string = getContext().getString(R$string.shared_album_cancel_save_download_file);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                zhk.f fVar = new zhk.f();
                fVar.d(quantityString);
                fVar.a(string);
                String string2 = getContext().getString(R$string.shared_album_continue_download);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                fVar.c(string2);
                String string3 = getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                fVar.b(string3);
                T(this.h, fVar);
            }
        } else {
            kg8.e("SharedAlbumTimelineViewModel", "onWifiNetworkChanged", null);
            c0();
            X();
            W();
            this.p = this.q.a().isEmpty();
            O();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        Z();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        NetworkMonitor.a(this);
        M();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        NetworkMonitor.f(this);
        this.m.removeMessages(11);
    }
}
