package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* compiled from: IDao.java */
@WorkerThread
/* loaded from: classes9.dex */
public interface z7a {
    <Result> Result a(gfi<Result> gfi);

    @NonNull
    Uri b(int i, @Nullable String str);

    @Nullable
    @WorkerThread
    Uri c(x2b x2b);

    @WorkerThread
    int d(ld5 ld5);

    @WorkerThread
    int e(tg2 tg2);

    @NonNull
    String f(int i);

    @NonNull
    <Result> Uri g(@NonNull l55<Result> l55);

    @WorkerThread
    int h(h6n h6n);

    @Nullable
    @WorkerThread
    <Result> Result i(ebi<Result> ebi);

    @WorkerThread
    oz1[] j(nz1 nz1);
}
