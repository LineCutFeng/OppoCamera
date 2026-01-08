package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libpay.upgrade.http.CloudUpgradeRepository;
import com.heytap.cloudkit.libpay.upgrade.http.request.SaveOrderRequest;
import com.heytap.cloudkit.libpay.upgrade.http.response.SaveOrderResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel;
import com.oplus.aiunit.vision.id3;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class hp3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudPayViewModel f5164a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ MutableLiveData d;

    public /* synthetic */ hp3(CloudPayViewModel cloudPayViewModel, Context context, String str, MutableLiveData mutableLiveData) {
        this.f5164a = cloudPayViewModel;
        this.b = context;
        this.c = str;
        this.d = mutableLiveData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CloudPayViewModel cloudPayViewModel = this.f5164a;
        cloudPayViewModel.getClass();
        Context context = this.b;
        String integratedAppPackagename = CloudDeviceInfoUtil.getIntegratedAppPackagename(context);
        SaveOrderRequest saveOrderRequest = new SaveOrderRequest();
        ArrayList arrayList = new ArrayList();
        SaveOrderRequest.ProductItem productItem = new SaveOrderRequest.ProductItem();
        productItem.setProductId(cloudPayViewModel.b.getProductId());
        SpaceProductBaseInfo.ProductActivityInfo productActivityInfo = cloudPayViewModel.b.getProductActivityInfo();
        if (productActivityInfo != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(productActivityInfo.getActivityId());
            productItem.setActivities(arrayList2);
        }
        arrayList.add(productItem);
        saveOrderRequest.setProducts(arrayList);
        saveOrderRequest.setTrackId(integratedAppPackagename + "—" + this.c + "—cloudkit_purchase——choose_menu_buy_btn");
        saveOrderRequest.setCurrency(SaveOrderRequest.CN_CURRENCY);
        saveOrderRequest.setPayChannel(cloudPayViewModel.c);
        StringBuilder sb = new StringBuilder("createSaveOrderRequest saveOrderRequest:");
        sb.append(saveOrderRequest);
        el3.d("CloudPayViewModel", sb.toString());
        CloudBaseResponse<SaveOrderResponse> saveOrder = CloudUpgradeRepository.saveOrder(saveOrderRequest);
        el3.a("CloudPayViewModel", saveOrder.toString());
        int i = saveOrder.code;
        MutableLiveData mutableLiveData = this.d;
        if (i == 200) {
            SaveOrderResponse saveOrderResponse = saveOrder.data;
            String prePayToken = saveOrderResponse.getPrePayToken();
            String countryCode = saveOrderResponse.getCountryCode();
            String currency = saveOrderResponse.getCurrency();
            String payChannel = saveOrderResponse.getPayChannel();
            PreOrderParameters preOrderParameters = new PreOrderParameters();
            preOrderParameters.mPackageName = CloudDeviceInfoUtil.getIntegratedAppPackagename(context);
            preOrderParameters.mAppVersion = CloudDeviceInfoUtil.getIntegrationAppVersionName(context);
            String str = id3.a.f5451a.d().c;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            preOrderParameters.mToken = str;
            preOrderParameters.prePayToken = prePayToken;
            preOrderParameters.mCountryCode = countryCode;
            preOrderParameters.mCurrencyName = currency;
            preOrderParameters.mAutoOrderChannel = payChannel;
            flh flh = new flh(preOrderParameters);
            flh.b = saveOrderResponse.getOrderId();
            mutableLiveData.postValue(flh);
            return;
        }
        el3.b("CloudPayViewModel", "prepayOrder orderResponse code:" + saveOrder.code);
        mutableLiveData.postValue(new flh(saveOrder.code));
    }
}
