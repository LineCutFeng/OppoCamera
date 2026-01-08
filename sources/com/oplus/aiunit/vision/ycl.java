package com.oplus.aiunit.vision;

import android.os.storage.StorageVolume;
import com.oplus.os.storage.OplusStorageVolume;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: StorageVolumeWrapper.kt */
/* loaded from: classes6.dex */
public final class ycl {
    @JvmStatic
    public static final int a(StorageVolume storageVolume) {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 11)) {
                i = new OplusStorageVolume(storageVolume).getOplusReadOnlyType();
            } else {
                i = xcl.a(storageVolume);
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(num);
        if (r0 != null) {
            q8j.f("StorageVolumeWrapper", "getOplusReadOnlyType, e:", r0);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final String b(StorageVolume storageVolume) {
        Object obj;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(26, 1)) {
                str = new com.oplus.wrapper.os.storage.StorageVolume(storageVolume).getPath();
            } else {
                str = xcl.b(storageVolume);
            }
            obj = Result.m99constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f("StorageVolumeWrapper", "getPath, e:", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }
}
