package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.tdk;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMainViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumMainViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager$e;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumMainViewModel extends BaseViewModel implements AccountManager.e {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15455a = LazyKt.lazy(a.INSTANCE);
    public final SharedAlbumSingleLiveData<Integer> b = new SharedAlbumSingleLiveData<>();
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData d;

    /* compiled from: SharedAlbumMainViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ArrayList<ibe>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<ibe> invoke() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumMainViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        AccountManager.f14172a.j(this, false);
    }

    public final void C(ibe ibe) {
        Intrinsics.checkNotNullParameter(ibe, "listener");
        if (!E().contains(ibe)) {
            E().add(ibe);
        }
    }

    public final MutableLiveData D() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new tdk(mutableLiveData, null), 2, null);
        return mutableLiveData;
    }

    public final ArrayList<ibe> E() {
        return (ArrayList) this.f15455a.getValue();
    }

    public final void F(ibe ibe) {
        Intrinsics.checkNotNullParameter(ibe, "listener");
        E().remove(ibe);
    }

    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void m() {
        this.c.postValue(Boolean.TRUE);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AccountManager accountManager = AccountManager.f14172a;
        AccountManager.k(this);
    }

    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void r(boolean z) {
        this.c.postValue(Boolean.FALSE);
    }
}
