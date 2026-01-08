package com.oplus.gallery.pictureeditorpage.app.olive;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.j0e;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pqd;
import com.oplus.aiunit.vision.vod;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveEditViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/olive/OLiveEditViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveEditViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveEditViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1#2:249\n1549#3:250\n1620#3,3:251\n1549#3:254\n1620#3,3:255\n*S KotlinDebug\n*F\n+ 1 OLiveEditViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveEditViewModel\n*L\n146#1:250\n146#1:251,3\n159#1:254\n159#1:255,3\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveEditViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public j0e f15310a;
    public final MutableLiveData<List<pqd>> b = new MutableLiveData<>();
    public final MutableLiveData<vod> c = new MutableLiveData<>();
    public final MutableLiveData<vod> d = new MutableLiveData<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OLiveEditViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullExpressionValue(Uri.EMPTY, "EMPTY");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "OLiveEditViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        kg8.e("OLiveEditViewModel", "[onCleared] close thumbnail loader", null);
        super.onCleared();
    }
}
