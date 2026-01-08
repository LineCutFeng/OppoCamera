package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.ToIntFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rhb implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        int intValue = ((Integer) obj).intValue();
        ArrayList arrayList = zhb.f13002a;
        sum.a("convertCloudId, labelId is ", intValue, "LabelDictionary", null);
        ConcurrentHashMap concurrentHashMap = zhb.f;
        if (concurrentHashMap.isEmpty()) {
            kg8.e("LabelDictionary", "convertCloudId, sCloudIdLabelKeyMap is null!", null);
            return intValue;
        }
        int i = zhb.i;
        int i2 = zhb.j;
        if (intValue == i) {
            kg8.e("LabelDictionary", "convertCloudId, labelId is other Id!", null);
        } else {
            String str = (String) zhb.e.get(Integer.valueOf(intValue));
            if (TextUtils.isEmpty(str)) {
                z2c.a("convert, labelKey is null , labelId is ", intValue, "LabelDictionary", null);
            } else {
                kg8.e("LabelDictionary", "convertCloudId, labelKey is " + str, null);
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (str.equalsIgnoreCase((String) entry.getValue())) {
                        int intValue2 = ((Integer) entry.getKey()).intValue();
                        sum.a("convertCloudId, labelId converted is ", intValue2, "LabelDictionary", null);
                        return intValue2;
                    }
                }
                sum.a("convertCloudId, failed to convert, convert is ", intValue, "LabelDictionary", null);
            }
        }
        return i2;
    }
}
