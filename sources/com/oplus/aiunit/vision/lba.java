package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public interface lba extends AutoCloseable {
    byte[] B(byte[] bArr);

    @WorkerThread
    wu7 E1(Uri uri);

    @WorkerThread
    boolean E2(boolean z);

    @WorkerThread
    boolean F0(String str, boolean z, String str2, boolean z2);

    @WorkerThread
    int H1(Uri uri);

    @WorkerThread
    Bitmap H4(Uri uri);

    @WorkerThread
    void I4(int i, int i2, mf9 mf9, nba nba, xkh xkh);

    @WorkerThread
    void P3(Uri uri, Bitmap bitmap, boolean z, s3j s3j);

    @WorkerThread
    fb9 Q7(Uri uri);

    @WorkerThread
    List<qlc> S2(Uri uri, long j, int i);

    @WorkerThread
    Unit S3(Uri uri, Bitmap bitmap, boolean z, ConcurrentHashMap concurrentHashMap, ykh ykh, s3j s3j, og8 og8);

    boolean T6();

    @WorkerThread
    void X0(Uri uri, boolean z, Bitmap bitmap, int i, nba nba, xkh xkh);

    @WorkerThread
    Map<Integer, Bitmap> a0(long j);

    @WorkerThread
    Bitmap f0(Uri uri);

    @WorkerThread
    nc9 f3(Uri uri);

    @WorkerThread
    nc9 i5(String str);

    @WorkerThread
    Bitmap o4(Uri uri);

    @WorkerThread
    void r0();

    @WorkerThread
    void t1(Context context);

    @WorkerThread
    uu8 t8(Uri uri);

    @WorkerThread
    Object v1(cua cua, pbj pbj, mn7 mn7, own own, long j, Function1<? super xc9, Unit> function1, Continuation<? super Unit> continuation);

    boolean w1(long j, long j2, boolean z);

    void y8();
}
