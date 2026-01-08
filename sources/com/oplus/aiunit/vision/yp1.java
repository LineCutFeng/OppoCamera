package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: BaseHdrTransform.java */
/* loaded from: classes11.dex */
public abstract class yp1 {
    public static boolean c = false;
    public static int d = -1;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f12653a = new ArrayList();
    public long b = 0;

    public abstract void a(int i, nq1 nq1, HashMap<String, Object> hashMap);

    public final int b(HashMap<String, Object> hashMap) {
        int i;
        Object obj = hashMap.get(FontsContractCompat.Columns.RESULT_CODE);
        if (obj != null) {
            i = ((Integer) obj).intValue();
        } else {
            i = 0;
        }
        bs9.c("getResultCode, resultCode: " + i);
        synchronized (this) {
            hashMap.clear();
            this.f12653a.add(hashMap);
        }
        return i;
    }

    public final HashMap<String, Object> c(int i, nq1 nq1, int i2) {
        HashMap<String, Object> hashMap;
        HashMap<String, Object> hashMap2;
        Bundle bundle;
        ArrayList arrayList = this.f12653a;
        if (arrayList.size() > 0) {
            hashMap = (HashMap) arrayList.remove(0);
        } else {
            hashMap = new HashMap<>();
        }
        ArrayList arrayList2 = this.f12653a;
        if (arrayList2.size() > 0) {
            hashMap2 = (HashMap) arrayList2.remove(0);
        } else {
            hashMap2 = new HashMap<>();
        }
        a(i, nq1, hashMap);
        bs9.c("transaction, code: " + i + ", params: " + hashMap);
        long j = this.b;
        if (0 != j) {
            hashMap.put("common_native_ptr", Long.valueOf(j));
        }
        if (!(nq1 == null || (bundle = (Bundle) nq1.f7713a) == null)) {
            hashMap.put("common_extra_params", bundle);
        }
        if (HdrTransform.e(i, i2, hashMap, hashMap2) == -1) {
            hashMap2.put(FontsContractCompat.Columns.RESULT_CODE, -1);
        }
        synchronized (this) {
            if (hashMap != null) {
                hashMap.clear();
                this.f12653a.add(hashMap);
            }
        }
        return hashMap2;
    }
}
