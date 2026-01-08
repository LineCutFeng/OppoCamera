package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* compiled from: EditablePhotoPage.java */
/* loaded from: classes10.dex */
public final class o86 implements Continuation<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f7934a;

    public o86(CoroutineContext coroutineContext) {
        this.f7934a = coroutineContext;
    }

    @Override // kotlin.coroutines.Continuation
    @NonNull
    public final CoroutineContext getContext() {
        return this.f7934a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(@NonNull Object obj) {
    }
}
