package com.oplus.aiunit.vision;

import kotlinx.coroutines.Job;

/* compiled from: Future.java */
/* loaded from: classes10.dex */
public interface qd8<T> {
    default Job b() {
        return null;
    }

    T get();

    @Override // com.oplus.aiunit.vision.r0m.c
    boolean isCancelled();
}
