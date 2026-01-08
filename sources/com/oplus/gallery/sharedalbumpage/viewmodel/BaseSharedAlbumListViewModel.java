package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.nv1;
import com.oplus.aiunit.vision.vid;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseSharedAlbumListViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel;", "TData", "TViewData", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseSharedAlbumListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n766#2:195\n857#2,2:196\n*S KotlinDebug\n*F\n+ 1 BaseSharedAlbumListViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel\n*L\n99#1:195\n99#1:196,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseSharedAlbumListViewModel<TData, TViewData> extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15451a;
    public final a c;
    public final Lazy b = LazyKt.lazy(new b(this));
    public final MutableLiveData<List<TViewData>> d = new MutableLiveData<>();
    public final MutableLiveData<List<TViewData>> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final SharedAlbumSingleLiveData<Boolean> g = new SharedAlbumSingleLiveData<>();

    /* compiled from: BaseSharedAlbumListViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a implements NetworkMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseSharedAlbumListViewModel<TData, TViewData> f15452a;

        public a(BaseSharedAlbumListViewModel<TData, TViewData> baseSharedAlbumListViewModel) {
            this.f15452a = baseSharedAlbumListViewModel;
        }

        @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
        public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
            boolean z2;
            Intrinsics.checkNotNullParameter(connectType, "connectType");
            if (!vid.d() || !NetworkMonitor.d) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.f15452a.g.postValue(Boolean.valueOf(z2));
        }
    }

    /* compiled from: BaseSharedAlbumListViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<kpi<TData>> {
        final /* synthetic */ BaseSharedAlbumListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseSharedAlbumListViewModel<TData, TViewData> baseSharedAlbumListViewModel) {
            super(0);
            this.this$0 = baseSharedAlbumListViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final kpi<TData> invoke() {
            return this.this$0.D();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSharedAlbumListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        a aVar = new a(this);
        NetworkMonitor.a(aVar);
        this.c = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList C(List list, Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        TViewData E = E(obj);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList.add(E);
        } else {
            arrayList.addAll(list2);
            arrayList.add(0, E);
        }
        return arrayList;
    }

    public abstract kpi<TData> D();

    public abstract TViewData E(TData tdata);

    public abstract boolean F();

    public void H(List list, List list2, boolean z) {
        MutableLiveData<List<TViewData>> mutableLiveData = this.d;
        if (z) {
            mutableLiveData.postValue(list2);
        } else {
            ArrayList arrayList = new ArrayList();
            List<TViewData> value = mutableLiveData.getValue();
            if (value != null) {
                arrayList.addAll(value);
            }
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            mutableLiveData.postValue(arrayList);
        }
        this.f15451a = false;
    }

    public final void I() {
        kg8.e("BaseSharedAlbumListViewModel", "refresh, refresh()", null);
        this.f15451a = true;
        ((kpi) this.b.getValue()).c();
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new nv1(this, true, null), 2, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList J(Object obj, List list) {
        TViewData E = E(obj);
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!Intrinsics.areEqual(obj2, E)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "BaseSharedAlbumListViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        NetworkMonitor.f(this.c);
    }
}
