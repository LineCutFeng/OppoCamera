package com.oplus.aiunit.vision;

import android.os.storage.StorageVolume;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;
import com.oplus.utils.reflect.RefObject;

/* compiled from: StorageVolumeNative.java */
/* loaded from: classes7.dex */
public final class xcl {

    /* compiled from: StorageVolumeNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        private static RefMethod<Integer> getReadOnlyType;
        private static RefObject<Object> mStorageVolumeExt;

        static {
            RefClass.load(a.class, StorageVolume.class);
        }
    }

    /* compiled from: StorageVolumeNative.java */
    /* loaded from: classes7.dex */
    public static class b {
        private static RefMethod<Integer> getReadOnlyType;

        static {
            RefClass.load(b.class, "android.os.storage.IStorageVolumeExt");
        }
    }

    @RequiresApi(api = 28)
    public static int a(StorageVolume storageVolume) {
        int i = kbn.f6254a;
        return ((Integer) b.getReadOnlyType.call(a.mStorageVolumeExt.get(storageVolume), new Object[0])).intValue();
    }

    @RequiresApi(api = 23)
    public static String b(StorageVolume storageVolume) {
        int i = kbn.f6254a;
        try {
            return storageVolume.getPath();
        } catch (NoSuchMethodError e) {
            Log.e("StorageVolumeNative", e.toString());
            throw new UnSupportedApiVersionException("no permission to access the blocked method", e);
        }
    }
}
