package com.oplus.aiunit.vision;

import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class jh7 extends MutablePropertyReference1Impl {
    public static final jh7 INSTANCE = new jh7();

    public jh7() {
        super(cq1.class, "mSize", "getMSize()J", 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return Long.valueOf(((cq1) obj).k);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public void set(Object obj, Object obj2) {
        ((cq1) obj).k = ((Number) obj2).longValue();
    }
}
