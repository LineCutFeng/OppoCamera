package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.client.platform.opensdk.pay.BuildConfig;
import com.client.platform.opensdk.pay.Utils;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PayParameters;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: CheckParams.java */
/* loaded from: classes11.dex */
public final class la3 implements b6a {
    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        String str;
        String str2;
        PayParameters payParameters = (PayParameters) preOrderParameters;
        payParameters.mPayId = new v7a().c(context);
        if (TextUtils.isEmpty(payParameters.mPackageName)) {
            payParameters.mPackageName = context.getApplicationContext().getPackageName();
        }
        boolean z = false;
        String str3 = "";
        if (TextUtils.isEmpty(payParameters.mSource)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                str = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
            } catch (Exception e) {
                e.printStackTrace();
                str = str3;
            }
            payParameters.mSource = str;
        }
        if (TextUtils.isEmpty(payParameters.mAppVersion)) {
            payParameters.mAppVersion = Utils.getVersionCode(context, context.getPackageName()) + str3;
        }
        payParameters.paySdkVersion = BuildConfig.PAY_VERSION_NAME;
        payParameters.mPayPackageName = gve.a(context);
        Matcher matcher = Pattern.compile("^(([1-9]{1}\\d*)|([0]{1}))(\\.(\\d){0,2})?$").matcher(new BigDecimal(Double.toString(payParameters.mAmount)).toPlainString());
        if (TextUtils.isEmpty(payParameters.mCountryCode)) {
            str2 = "mCountryCode is null";
        } else if (TextUtils.isEmpty(payParameters.mCurrencyCode)) {
            str2 = "mCurrencyCode is null";
        } else if (!matcher.matches()) {
            if (2 == payParameters.mAutoRenew && "CN".equalsIgnoreCase(payParameters.mCountryCode)) {
                z = true;
            }
            str2 = "mAmount should >= 0.01";
        } else if (("CN".equalsIgnoreCase(payParameters.mCountryCode) && payParameters.mAmount > 9999.99d) || payParameters.mAmount < 0.01d) {
            str3 = String.format("mAmount should >= %s and <= %s", Double.valueOf(0.01d), Double.valueOf(9999.99d));
            if (2 != payParameters.mAutoRenew) {
                str2 = str3;
            }
            str2 = str3;
            z = true;
        } else if (TextUtils.isEmpty(payParameters.mPartnerId)) {
            str2 = "mPartnerId is null";
        } else if (TextUtils.isEmpty(payParameters.mNotifyUrl)) {
            str2 = "mNotifyUrl is null";
        } else if (TextUtils.isEmpty(payParameters.mPackageName)) {
            str2 = "mPackageName is null";
        } else if (TextUtils.isEmpty(payParameters.mAppVersion)) {
            str2 = "mAppVersion is null";
        } else if (TextUtils.isEmpty(payParameters.mCurrencyName)) {
            str2 = "mCurrencyName is null";
        } else if (TextUtils.isEmpty(payParameters.mSource)) {
            str2 = "mSource is null";
        } else if (TextUtils.isEmpty(payParameters.mProductName)) {
            str2 = "mProductName is null";
        } else if (payParameters.mProductName.length() > 40) {
            str2 = "mProductName is too long";
        } else if (payParameters.mProductDesc.length() > 120) {
            str2 = "mProductDesc is too long";
        } else {
            int i = payParameters.mType;
            if (i == 0 || i == 1 || i == 2) {
                if (i == 1) {
                    if (TextUtils.isEmpty(payParameters.mPartnerOrder)) {
                        str2 = "if mType is 1，you should set mPartnerOrder";
                    } else if (TextUtils.isEmpty(payParameters.mSign)) {
                        str2 = "if mType is 1，you should set mSign";
                    }
                }
                str2 = str3;
                z = true;
            } else {
                str2 = "mType can only be 0、1、2";
            }
        }
        dve.a("isValid=" + z + ",tipString=" + str2);
        if (!z) {
            resource.updateStatus(PaySdkEnum.CheckParams.getCode(), str2);
        }
        ga3.a(context, payParameters, resource, ga3);
    }
}
