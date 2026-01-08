package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.ToIntFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class mhb implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        int intValue = ((Integer) obj).intValue();
        ArrayList arrayList = zhb.f13002a;
        sum.a("convertCloudIdToLocalId, labelId is ", intValue, "LabelDictionary", null);
        ConcurrentHashMap concurrentHashMap = zhb.e;
        if (concurrentHashMap.isEmpty()) {
            kg8.e("LabelDictionary", "convertCloudIdToLocalId, sLocalIdLabelKeyMap is null!", null);
            return intValue;
        } else if (intValue == zhb.j) {
            kg8.e("LabelDictionary", "convertCloudIdToLocalId, labelId is other Id!", null);
            return zhb.i;
        } else {
            String str = (String) zhb.f.get(Integer.valueOf(intValue));
            if (TextUtils.isEmpty(str)) {
                z2c.a("convertCloudIdToLocalId, labelKey is null , labelId is ", intValue, "LabelDictionary", null);
                return zhb.i;
            }
            kg8.e("LabelDictionary", "convertCloudIdToLocalId, labelKey is " + str, null);
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (str.equalsIgnoreCase((String) entry.getValue())) {
                    int intValue2 = ((Integer) entry.getKey()).intValue();
                    sum.a("convertCloudIdToLocalId, labelId converted is ", intValue2, "LabelDictionary", null);
                    return intValue2;
                }
            }
            sum.a("convertCloudIdToLocalId, failed to convert, convert is ", intValue, "LabelDictionary", null);
            return zhb.i;
        }
    }
}
