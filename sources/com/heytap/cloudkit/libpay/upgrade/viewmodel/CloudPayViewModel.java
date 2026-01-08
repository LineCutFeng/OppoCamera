package com.heytap.cloudkit.libpay.upgrade.viewmodel;

import android.app.Application;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.heytap.cloudkit.libcommon.livedata.UnPeekLiveData;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.oplus.aiunit.vision.ro3;
import com.oplus.aiunit.vision.so3;
import com.oplus.aiunit.vision.to3;

/* loaded from: classes6.dex */
public class CloudPayViewModel extends AndroidViewModel implements ro3 {

    /* renamed from: a  reason: collision with root package name */
    public final UnPeekLiveData<Boolean> f1524a = new UnPeekLiveData<>();
    public SpaceProductBaseInfo.ProductInfo b;
    public String c;

    public CloudPayViewModel(@NonNull Application application) {
        super(application);
        to3.f10440a = new so3(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("nearme.pay.response");
        intentFilter.addAction("nearme.pay.response.balance");
        intentFilter.addAction("nearme.pay.response.order");
        intentFilter.addAction("nearme.plugin.aciton.notify.cp_sms_pay");
        application.registerReceiver(to3.f10440a, intentFilter, 2);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Application application = getApplication();
        so3 so3 = to3.f10440a;
        if (so3 != null) {
            application.unregisterReceiver(so3);
            to3.f10440a = null;
        }
    }
}
