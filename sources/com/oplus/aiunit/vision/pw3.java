package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;

/* compiled from: CloudUpgradeTrack.java */
/* loaded from: classes6.dex */
public final class pw3 {
    public static HashMap a() {
        HashMap hashMap = new HashMap();
        hashMap.put("is_half", 0);
        hashMap.put("source_id", 1);
        return hashMap;
    }

    public static String b(List<SpaceProductBaseInfo.ProductInfo> list) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (SpaceProductBaseInfo.ProductInfo productInfo : list) {
            HashMap hashMap = new HashMap();
            if (productInfo.getProductActivityInfo() != null) {
                str = productInfo.getProductActivityInfo().getActivityId();
            } else {
                str = "";
            }
            hashMap.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, str);
            hashMap.put("package_id", productInfo.getProductId());
            arrayList.add(hashMap);
        }
        return new JSONArray((Collection) arrayList).toString();
    }
}
