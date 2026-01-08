package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Result.java */
/* loaded from: classes3.dex */
public final class q3j {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8801a;
    public Object b;

    public q3j() {
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(...)");
        this.f8801a = synchronizedMap;
    }

    public q3j(nyi nyi, Throwable th) {
        this.f8801a = nyi;
        this.b = th;
    }
}
