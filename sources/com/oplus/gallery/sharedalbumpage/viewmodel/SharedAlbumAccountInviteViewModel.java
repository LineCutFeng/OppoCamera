package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ack;
import com.oplus.aiunit.vision.cck;
import com.oplus.aiunit.vision.hdk;
import com.oplus.aiunit.vision.hz9;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumAccountInviteViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumAccountInviteViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumAccountInviteViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumAccountInviteViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumAccountInviteViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1603#2,9:235\n1855#2:244\n1856#2:246\n1612#2:247\n1#3:245\n*S KotlinDebug\n*F\n+ 1 SharedAlbumAccountInviteViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumAccountInviteViewModel\n*L\n181#1:235,9\n181#1:244\n181#1:246\n181#1:247\n181#1:245\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumAccountInviteViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final Application f15453a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public SharedAlbumResponse d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<List<hz9>> f;
    public final MutableLiveData<List<hz9>> g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData j;

    /* compiled from: SharedAlbumAccountInviteViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<cck> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cck invoke() {
            return new cck();
        }
    }

    /* compiled from: SharedAlbumAccountInviteViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<hdk> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hdk invoke() {
            return new hdk();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumAccountInviteViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
        this.f15453a = application;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        MutableLiveData<List<hz9>> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        MutableLiveData<List<hz9>> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData;
        this.i = mutableLiveData2;
        this.j = mutableLiveData3;
    }

    public static int C() {
        SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
        if (sharedAlbumConfigResponse == null) {
            sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
            ack.f1866a = sharedAlbumConfigResponse;
        }
        return sharedAlbumConfigResponse.getMaxInviteCount();
    }
}
