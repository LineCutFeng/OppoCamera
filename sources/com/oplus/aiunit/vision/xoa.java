package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.MainThread;
import kotlin.coroutines.Continuation;

/* compiled from: IUhdrEngine.kt */
/* loaded from: classes11.dex */
public interface xoa {
    Bitmap a(Bitmap bitmap);

    @MainThread
    Object b(long j, Continuation<? super Bitmap> continuation);
}
