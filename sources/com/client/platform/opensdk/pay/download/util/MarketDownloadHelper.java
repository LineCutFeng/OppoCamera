package com.client.platform.opensdk.pay.download.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.client.platform.opensdk.pay.Constants;
import com.client.platform.opensdk.pay.Utils;
import com.oplus.aiunit.vision.yxh;
import java.util.List;

/* loaded from: classes5.dex */
public class MarketDownloadHelper {
    public static final String EXTRA_KEY_PRODUCTDETAIL_START_WITH_DOWNLOAD = "extra.key.productdetail_start_with_download";
    public static final String LAUNCH_EXTAR_GO_BACK_TO_LAUNCHER_APP = "go_back_to_launcher_app";
    public static final int PRODUCT_INTENT_FROM_OUT_DETAIL_SEARCH = 1606;
    public static final String URL_MARKET = "b3Bwb21hcmtldDovL2RldGFpbHM/cGFja2FnZW5hbWU9";

    public static boolean jumpMarketItemDetail(Context context, String str) {
        boolean z;
        StringBuilder a2 = yxh.a("market://details?id=", str, "&caller=");
        a2.append(context.getPackageName());
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(a2.toString()));
        PackageManager packageManager = context.getPackageManager();
        try {
            try {
                packageManager.getApplicationInfo(Constants.MARKET_PKG_NAME_OLD, 0);
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager.getApplicationInfo(Constants.MARKET_PKG_NAME_NEW, 0);
            z = true;
        }
        if (true == z) {
            intent.setPackage(Constants.MARKET_PKG_NAME_NEW);
        } else if (true == z) {
            intent.setPackage(Constants.MARKET_PKG_NAME_OLD);
        }
        try {
            context.startActivity(intent);
            return z || z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void jumpMarketItemDetail(Context context, String str, boolean z) {
        try {
            Uri parse = Uri.parse(Utils.getDecodeString(URL_MARKET) + str);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(parse);
            intent.putExtra("out_intent_from", PRODUCT_INTENT_FROM_OUT_DETAIL_SEARCH);
            intent.addFlags(276824064);
            intent.putExtra(EXTRA_KEY_PRODUCTDETAIL_START_WITH_DOWNLOAD, z);
            intent.putExtra(LAUNCH_EXTAR_GO_BACK_TO_LAUNCHER_APP, true);
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 32);
            if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                context.startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
