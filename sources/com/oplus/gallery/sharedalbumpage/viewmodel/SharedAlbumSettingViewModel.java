package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.tt0;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.sharealbum.bean.FetchDocResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumSettingViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumSettingViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumSettingViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public SharedAlbumResponse f15456a;
    public final MutableLiveData<Integer> b;
    public final MutableLiveData c;
    public final MutableLiveData<List<FetchDocResponse.ChildrenBean>> d;
    public final MutableLiveData e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumSettingViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<List<FetchDocResponse.ChildrenBean>> mutableLiveData2 = new MutableLiveData<>();
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
    }

    public final void C(String str, String str2) {
        String str3;
        SharedAlbumResponse sharedAlbumResponse = this.f15456a;
        if (sharedAlbumResponse != null) {
            if (sharedAlbumResponse.getType() == 2) {
                str3 = "family";
            } else {
                str3 = "others";
            }
            tt0.i(str, null, null, str2, str3, sharedAlbumResponse.getAlbumId(), 6);
        }
    }
}
