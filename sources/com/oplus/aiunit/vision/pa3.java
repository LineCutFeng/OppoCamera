package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import com.client.platform.opensdk.pay.Constants;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;

/* compiled from: CheckStart.java */
/* loaded from: classes11.dex */
public final class pa3 implements b6a {
    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        String str;
        boolean z;
        String str2 = preOrderParameters.mCountryCode;
        try {
            str = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(Constants.META_DATA_PAY_SDK_FLAVOR_REGION).toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            str = "";
        }
        if (str.equalsIgnoreCase("CN")) {
            z = str2.equalsIgnoreCase("CN");
        } else {
            z = !str2.equalsIgnoreCase("CN");
        }
        if (!z) {
            resource.updateStatus(PaySdkEnum.CheckStart);
        }
        ga3.a(context, preOrderParameters, resource, ga3);
    }
}
