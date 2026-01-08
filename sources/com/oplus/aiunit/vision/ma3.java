package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.client.platform.opensdk.pay.Utils;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;

/* compiled from: CheckPreOrderParams.java */
/* loaded from: classes11.dex */
public final class ma3 implements b6a {
    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        String str;
        preOrderParameters.mPayId = new v7a().c(context);
        if (TextUtils.isEmpty(preOrderParameters.mPackageName)) {
            preOrderParameters.mPackageName = context.getApplicationContext().getPackageName();
        }
        boolean z = false;
        String str2 = "";
        if (TextUtils.isEmpty(preOrderParameters.mSource)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                str = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
            } catch (Exception e) {
                e.printStackTrace();
                str = str2;
            }
            preOrderParameters.mSource = str;
        }
        if (TextUtils.isEmpty(preOrderParameters.mAppVersion)) {
            preOrderParameters.mAppVersion = Utils.getVersionCode(context, context.getPackageName()) + str2;
        }
        if (TextUtils.isEmpty(preOrderParameters.mCountryCode)) {
            str2 = "mCountryCode is null";
        } else if (TextUtils.isEmpty(preOrderParameters.mPackageName)) {
            str2 = "mPackageName is null";
        } else if (TextUtils.isEmpty(preOrderParameters.mCurrencyName)) {
            str2 = "mCurrencyName is null";
        } else if (TextUtils.isEmpty(preOrderParameters.mAppVersion)) {
            str2 = "mAppVersion is null";
        } else if (TextUtils.isEmpty(preOrderParameters.mSource)) {
            str2 = "mSource is null";
        } else if (TextUtils.isEmpty(preOrderParameters.prePayToken)) {
            str2 = "prePayToken is null";
        } else {
            z = true;
        }
        dve.a("isValid=" + z + ",tipString=" + str2);
        if (!z) {
            resource.updateStatus(PaySdkEnum.CheckParams.getCode(), str2);
        }
        ga3.a(context, preOrderParameters, resource, ga3);
    }
}
