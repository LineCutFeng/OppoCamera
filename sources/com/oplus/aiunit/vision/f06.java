package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;

/* compiled from: DynamicProvider.java */
/* loaded from: classes6.dex */
public interface f06 {
    Response a();

    default void b(Request request, kw2 kw2) {
        kw2.onReceive(a());
    }
}
