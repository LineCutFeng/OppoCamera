package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.x1d;
import java.util.ArrayDeque;

/* compiled from: ModelCache.java */
/* loaded from: classes5.dex */
public final class w1d extends f2c<x1d.a<Object>, Object> {
    public w1d() {
        super(500);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.f2c
    public final void c(@NonNull x1d.a<Object> aVar, @Nullable Object obj) {
        x1d.a<Object> aVar2 = aVar;
        aVar2.getClass();
        ArrayDeque arrayDeque = x1d.a.d;
        synchronized (arrayDeque) {
            arrayDeque.offer(aVar2);
        }
    }
}
