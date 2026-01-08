package com.heytap.cloudkit.libpay.upgrade.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.c41;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.uo3;

/* loaded from: classes6.dex */
public class CloudPayRecommendedViewModel extends AndroidViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<uo3> f1522a = new MutableLiveData<>(new uo3.c());

    public CloudPayRecommendedViewModel(@NonNull Application application) {
        super(application);
    }

    public void y() {
        dv3.e(new c41(this, 1));
    }

    public final void z(uo3 uo3) {
        this.f1522a.postValue(uo3);
    }
}
