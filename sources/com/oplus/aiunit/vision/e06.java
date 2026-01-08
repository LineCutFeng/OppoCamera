package com.oplus.aiunit.vision;

import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* compiled from: DynamicProvider.java */
/* loaded from: classes5.dex */
public interface e06 {
    Response a();

    default void b(Request request, jw2 jw2) {
        jw2.onReceive(a());
    }

    String getName();
}
