package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ku0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6471a;

    public /* synthetic */ ku0(int i) {
        this.f6471a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6471a) {
            case 0:
                QueryResultEntry queryResultEntry = (QueryResultEntry) obj2;
                String str = ((QueryResultEntry) obj).mName;
                String str2 = "";
                if (str == null) {
                    str = str2;
                }
                String str3 = queryResultEntry.mName;
                if (str3 != null) {
                    str2 = str3;
                }
                return Integer.compare(str.length(), str2.length());
            default:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < ((int[]) entry.getValue()).length; i2++) {
                    if (i2 % 2 == 0) {
                        arrayList.add(Integer.valueOf(((int[]) entry.getValue())[i2]));
                    } else {
                        arrayList2.add(Integer.valueOf(((int[]) entry.getValue())[i2]));
                    }
                }
                for (int i3 = 0; i3 < ((int[]) entry2.getValue()).length; i3++) {
                    if (i3 % 2 == 0) {
                        arrayList3.add(Integer.valueOf(((int[]) entry2.getValue())[i3]));
                    } else {
                        arrayList4.add(Integer.valueOf(((int[]) entry2.getValue())[i3]));
                    }
                }
                int intValue = ((Integer) Collections.max(arrayList2)).intValue();
                int intValue2 = ((Integer) Collections.max(arrayList4)).intValue();
                int intValue3 = ((Integer) Collections.min(arrayList2)).intValue();
                int intValue4 = ((Integer) Collections.min(arrayList4)).intValue();
                int min = Math.min(intValue, intValue2) - Math.max(intValue3, intValue4);
                if (min >= 0) {
                    i = min;
                }
                int intValue5 = ((Integer) Collections.min(arrayList)).intValue();
                int intValue6 = ((Integer) Collections.min(arrayList3)).intValue();
                if (((double) i) / (((double) Math.min(intValue - intValue3, intValue2 - intValue4)) + 1.0E-7d) < 0.6d ? intValue3 >= intValue4 : intValue5 >= intValue6) {
                    return 1;
                }
                return -1;
        }
    }
}
