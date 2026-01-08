package com.oplus.gallery.widgetpage.ui.picturemanager;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.k15;
import com.oplus.aiunit.vision.l15;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.x2o;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CustomPictureManagerViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/picturemanager/CustomPictureManagerViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/o9e;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class CustomPictureManagerViewModel extends BaseViewModel implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<k15> f15929a;
    public final MutableLiveData b;
    public String c;
    public x2o d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPictureManagerViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<k15> mutableLiveData = new MutableLiveData<>();
        this.f15929a = mutableLiveData;
        this.b = mutableLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "WidgetModeSelectionViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        x2o x2o = this.d;
        if (x2o != null) {
            x2o.unregisterContentChangedListener(this);
        }
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a<?> aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new l15(this, null), 2, null);
    }
}
