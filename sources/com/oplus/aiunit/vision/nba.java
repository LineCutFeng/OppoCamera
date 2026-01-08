package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: IGroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public interface nba {
    @WorkerThread
    void a(boolean z, Function1<? super Continuation<? super ykh>, ? extends Object> function1, Function1<? super ykh, Unit> function12);

    void release();
}
