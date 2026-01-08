package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.StatFs;
import com.oplus.gallery.cobox.misc.StorageTypes;
import com.oplus.os.OplusUsbEnvironment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Storages.kt */
/* loaded from: classes8.dex */
public final class zcl {

    /* renamed from: a  reason: collision with root package name */
    public static final zcl f12938a = new zcl();

    /* compiled from: Storages.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12939a;

        static {
            int[] iArr = new int[StorageTypes.values().length];
            try {
                iArr[StorageTypes.PHONE_STORAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StorageTypes.SDCARD_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12939a = iArr;
        }
    }

    public static long a(Context context, StorageTypes storageTypes) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storageTypes, "types");
        int i = a.f12939a[storageTypes.ordinal()];
        if (i == 1) {
            str = OplusUsbEnvironment.getInternalPath(context);
        } else if (i == 2) {
            str = OplusUsbEnvironment.getExternalPath(context);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        try {
            Result.Companion companion = Result.Companion;
            return new StatFs(str).getAvailableBytes() - 1048576;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
            return 0;
        }
    }
}
