package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.ay9;
import com.oplus.aiunit.vision.cy9;
import com.oplus.aiunit.vision.fq4;
import com.oplus.aiunit.vision.i4b;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o73;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.u5a;
import com.oplus.aiunit.vision.xh5;
import com.oplus.cast.service.sdk.DeviceInfo;
import com.oplus.cast.service.sdk.IDeviceSearchListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class OCDeviceSearchListener extends IDeviceSearchListener.Stub {
    public static final String TAG = "OCDeviceSearchListener";
    private xh5 mDeviceSearchListener;

    @Override // com.oplus.cast.service.sdk.IDeviceSearchListener
    public void onDeviceSearched(int i, List<DeviceInfo> list) {
        boolean z;
        Log.d(TAG, "onDeviceSearched " + this.mDeviceSearchListener + "/" + this);
        if (!(list == null || list.size() == 0)) {
            if (this.mDeviceSearchListener == null) {
                Log.e(TAG, "mDeviceSearchListener is NULL");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (DeviceInfo deviceInfo : list) {
                o73 c = fq4.c(deviceInfo);
                if (c != null) {
                    arrayList.add(c);
                } else {
                    Log.e(TAG, "device null");
                }
            }
            xh5 xh5 = this.mDeviceSearchListener;
            if (xh5 != null) {
                ay9 ay9 = (ay9) ((i4b) xh5).f5342a;
                Intrinsics.checkNotNullParameter(ay9, "this$0");
                synchronized (ay9.h) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        z = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((o73) next).b == null) {
                            z = false;
                        }
                        if (z) {
                            arrayList2.add(next);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        o73 o73 = (o73) it2.next();
                        ay9.a aVar = new ay9.a(o73);
                        StringBuilder sb = new StringBuilder();
                        o73 o732 = aVar.f2144a;
                        sb.append(o732.f7918a);
                        sb.append(o732.b);
                        String sb2 = sb.toString();
                        if (!linkedHashMap.containsKey(sb2)) {
                            linkedHashMap.put(sb2, o73);
                            arrayList3.add(aVar);
                        } else if (Intrinsics.areEqual(o73.i, "lelink")) {
                            linkedHashMap.put(sb2, o73);
                        }
                    }
                    kg8.e("HeyDlnaCast", "resetSearchedDevices deviceInfos.size=" + arrayList.size() + " size=" + arrayList2.size() + " tempDeviceMap.size=" + linkedHashMap.size(), null);
                    int size = ay9.h.size();
                    int size2 = linkedHashMap.size();
                    if (size != 0 && size == size2) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<t5a> it3 = ay9.h.iterator();
                        while (it3.hasNext()) {
                            t5a next2 = it3.next();
                            if (next2 instanceof cy9) {
                                arrayList4.add(new ay9.a(((cy9) next2).f3043a));
                            }
                        }
                        Iterator it4 = arrayList4.iterator();
                        int i2 = 0;
                        while (it4.hasNext()) {
                            Object next3 = it4.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            if (!Intrinsics.areEqual((ay9.a) next3, arrayList3.get(i2))) {
                                z = false;
                            }
                            i2 = i3;
                        }
                        if (z) {
                            kg8.e("HeyDlnaCast", "resetSearchedDevices onDeviceSearched containsAll", null);
                            return;
                        }
                    }
                    ay9.h.clear();
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        ay9.a aVar2 = (ay9.a) it5.next();
                        StringBuilder sb3 = new StringBuilder();
                        o73 o733 = aVar2.f2144a;
                        sb3.append(o733.f7918a);
                        sb3.append(o733.b);
                        if (linkedHashMap.containsKey(sb3.toString())) {
                            ay9.h.add(new cy9(aVar2.f2144a));
                        }
                    }
                    u5a u5a = ay9.i;
                    if (u5a != null) {
                        u5a.c(ay9.h);
                    }
                }
            }
        }
    }

    public void setDeviceSearchListener(xh5 xh5) {
        this.mDeviceSearchListener = xh5;
    }
}
