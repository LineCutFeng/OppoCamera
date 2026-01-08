package com.oplus.gallery.videoeditorpage.video.business.base;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.rid;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.standard_lib.util.network.e;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseResourceViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0004:\u0001\tB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", ExifInterface.GPS_DIRECTION_TRUE, "U", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "ApplyResourceState", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public abstract class BaseResourceViewModel<T extends Item, U> extends AndroidViewModel {
    public Job b;

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<a> f15707a = new MutableLiveData<>();
    public NetworkMonitor.ConnectType c = NetworkMonitor.ConnectType.NONE;

    /* compiled from: BaseResourceViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel$ApplyResourceState;", "", "(Ljava/lang/String;I)V", "IDLE", "START_LOAD_FILE", "LOADING_FILE", "LOAD_FILE_FINISH", "LOAD_FILE_ERROR", "LOAD_FILE_CANCEL", "APPLYING", "APPLY_ERROR", "APPLY_PUASE", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class ApplyResourceState extends Enum<ApplyResourceState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ApplyResourceState[] $VALUES;
        public static final ApplyResourceState IDLE = new ApplyResourceState("IDLE", 0);
        public static final ApplyResourceState START_LOAD_FILE = new ApplyResourceState("START_LOAD_FILE", 1);
        public static final ApplyResourceState LOADING_FILE = new ApplyResourceState("LOADING_FILE", 2);
        public static final ApplyResourceState LOAD_FILE_FINISH = new ApplyResourceState("LOAD_FILE_FINISH", 3);
        public static final ApplyResourceState LOAD_FILE_ERROR = new ApplyResourceState("LOAD_FILE_ERROR", 4);
        public static final ApplyResourceState LOAD_FILE_CANCEL = new ApplyResourceState("LOAD_FILE_CANCEL", 5);
        public static final ApplyResourceState APPLYING = new ApplyResourceState("APPLYING", 6);
        public static final ApplyResourceState APPLY_ERROR = new ApplyResourceState("APPLY_ERROR", 7);
        public static final ApplyResourceState APPLY_PUASE = new ApplyResourceState("APPLY_PUASE", 8);

        private static final /* synthetic */ ApplyResourceState[] $values() {
            return new ApplyResourceState[]{IDLE, START_LOAD_FILE, LOADING_FILE, LOAD_FILE_FINISH, LOAD_FILE_ERROR, LOAD_FILE_CANCEL, APPLYING, APPLY_ERROR, APPLY_PUASE};
        }

        static {
            ApplyResourceState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ApplyResourceState(String str, int i) {
        }

        public static EnumEntries<ApplyResourceState> getEntries() {
            return $ENTRIES;
        }

        public static ApplyResourceState valueOf(String str) {
            return (ApplyResourceState) Enum.valueOf(ApplyResourceState.class, str);
        }

        public static ApplyResourceState[] values() {
            return (ApplyResourceState[]) $VALUES.clone();
        }
    }

    /* compiled from: BaseResourceViewModel.kt */
    @SourceDebugExtension({"SMAP\nBaseResourceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseResourceViewModel.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel$download$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a implements oae<T> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ oae<T> f15708a;
        public final /* synthetic */ BaseResourceViewModel<T, U> b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super T extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(oae<? super T> oae, BaseResourceViewModel<T, U> baseResourceViewModel) {
            this.f15708a = oae;
            this.b = baseResourceViewModel;
        }

        @Override // com.oplus.aiunit.vision.oae
        public final void onCancel(Object obj) {
            Item item = (Item) obj;
            Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
            kg8.G(3, "BaseResourceViewModel", "[onCancel]");
            oae<T> oae = this.f15708a;
            if (oae != 0) {
                oae.onCancel(item);
            }
            this.b.f15707a.postValue(new a(ApplyResourceState.LOAD_FILE_CANCEL, null));
        }

        @Override // com.oplus.aiunit.vision.oae
        public final void onError(ErrorCode errorCode, Object obj) {
            String str;
            boolean z;
            Item item = (Item) obj;
            Intrinsics.checkNotNullParameter(errorCode, "errCode");
            StringBuilder sb = new StringBuilder("[onError], errCode=");
            sb.append(errorCode);
            sb.append(", [");
            if (item != null) {
                str = item.getName();
            } else {
                str = null;
            }
            kg8.l("BaseResourceViewModel", 3, q15.a(sb, str, ']'), null);
            oae<T> oae = this.f15708a;
            if (oae != 0) {
                oae.onError(errorCode, item);
            }
            if (ErrorCode.NO_NETWORK_WHEN_DOWNLOADING == errorCode) {
                NetworkMonitor.ConnectType connectType = this.b.c;
                ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
                Intrinsics.checkNotNullParameter(connectType, "lastConnectType");
                StringBuilder sb2 = new StringBuilder("isNetworkChanged, last: ");
                sb2.append(connectType);
                sb2.append(", current: ");
                sb2.append(NetworkMonitor.c);
                sb2.append(", validated: ");
                al2.b(sb2, NetworkMonitor.d, "NetworkMonitor", 3);
                if (connectType == NetworkMonitor.c || !NetworkMonitor.d) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    BaseResourceViewModel<T, U> baseResourceViewModel = this.b;
                    CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(baseResourceViewModel);
                    b bVar = new b(item, this.b, errorCode);
                    Intrinsics.checkNotNullParameter(viewModelScope, "scope");
                    Intrinsics.checkNotNullParameter(bVar, "onValidatedNetworkSwitched");
                    kg8.c("NetworkMonitor", 3, new rid(6, 500));
                    baseResourceViewModel.b = BuildersKt__Builders_commonKt.launch$default(viewModelScope, Dispatchers.getMain(), null, new e(6, 500, bVar, null), 2, null);
                } else if (item != null) {
                    BaseResourceViewModel<T, U> baseResourceViewModel2 = this.b;
                    String itemUniqueId = item.getItemUniqueId();
                    Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                    baseResourceViewModel2.z(itemUniqueId, null);
                }
            } else {
                this.b.f15707a.postValue(new a(ApplyResourceState.LOAD_FILE_ERROR, errorCode));
            }
        }

        @Override // com.oplus.aiunit.vision.oae
        public final void onFinish(Object obj) {
            Item item = (Item) obj;
            Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
            oae<T> oae = this.f15708a;
            if (oae != 0) {
                oae.onFinish(item);
            }
            this.b.f15707a.postValue(new a(ApplyResourceState.LOAD_FILE_FINISH, null));
        }

        @Override // com.oplus.aiunit.vision.oae
        public final void onProgress(int i, Object obj) {
            Item item = (Item) obj;
            Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
            oae<T> oae = this.f15708a;
            if (oae != 0) {
                oae.onProgress(i, item);
            }
            this.b.f15707a.postValue(new a(ApplyResourceState.LOADING_FILE, null));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseResourceViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public bv1<T> A() {
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        kg8.b("BaseResourceViewModel", 3, "onCleared");
        y();
        kg8.e("BaseResourceViewModel", "cancelDownloadTask", null);
        bv1<T> A = A();
        if (A != null) {
            A.cancelAllDownloadTask();
        }
    }

    public final void y() {
        kg8.b("BaseResourceViewModel", 3, "cancelRetryDownloadJobByNetworkChange");
        Job job = this.b;
        boolean z = false;
        if (job != null && !job.isCancelled()) {
            z = true;
        }
        if (z) {
            Job job2 = this.b;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.b = null;
        }
    }

    public void z(String str, oae<? super T> oae) {
        Intrinsics.checkNotNullParameter(str, "id");
        kg8.G(3, "BaseResourceViewModel", "[download], id= " + str);
        y();
        ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
        this.c = NetworkMonitor.c;
        this.f15707a.postValue(new a(ApplyResourceState.START_LOAD_FILE, null));
        bv1<T> A = A();
        if (A != null) {
            A.loadFile(str, new a(oae, this));
        }
    }
}
