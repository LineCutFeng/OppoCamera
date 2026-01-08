package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;

/* compiled from: BaseSyncFileUtils.java */
/* loaded from: classes9.dex */
public class pw1 extends ut1 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8715a = {"_id", "_file_download_status", "_sync_percent", "local_file_status", "cloud_size", "_auto_download_origin", "mime_type"};
    public static final String b = "_file_id IS NOT NULL AND _global_id IS NOT NULL AND _operation >= 20 AND " + w07.d("_operation = 21 OR _file_download_status=2");

    public static void g(HashMap<Integer, wt5> hashMap, List<Integer> list) {
        for (Integer num : list) {
            if (num != null && !hashMap.containsKey(num)) {
                hashMap.put(num, new wt5(num.intValue(), "", 2, 0, true, 0, true));
            }
        }
    }
}
