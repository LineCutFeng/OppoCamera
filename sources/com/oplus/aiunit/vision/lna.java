package com.oplus.aiunit.vision;

import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: ISubViewModelSet.kt */
/* loaded from: classes9.dex */
public interface lna extends Iterable<kna>, KMappedMarker {
    <T extends kna> T a(Class<? extends T> cls);

    <T extends kna> T n(Class<? extends T> cls);

    void release();
}
