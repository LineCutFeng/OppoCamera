package com.oplus.aiunit.vision;

import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import androidx.annotation.RequiresApi;
import com.oplus.utils.reflect.MethodName;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;
import java.util.HashMap;
import java.util.List;

/* compiled from: StorageManagerNative.java */
/* loaded from: classes7.dex */
public final class ocl {

    /* compiled from: StorageManagerNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        @MethodName(name = "getVolumeList", params = {int.class, int.class})
        private static RefMethod<StorageVolume[]> getVolumeList;
        private static RefMethod<String[]> getVolumePaths;
        private static RefMethod<String> getVolumeState;
        private static RefMethod<List<Object>> getVolumes;
        private static RefMethod<Boolean> isFileEncryptedNativeOnly;

        static {
            RefClass.load(a.class, StorageManager.class);
        }
    }

    static {
        new HashMap();
        new HashMap();
    }

    @RequiresApi(api = 23)
    public static StorageVolume[] a(int i) {
        int i2 = kbn.f6254a;
        return (StorageVolume[]) a.getVolumeList.call(null, Integer.valueOf(i), 0);
    }
}
