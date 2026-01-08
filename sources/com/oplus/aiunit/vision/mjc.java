package com.oplus.aiunit.vision;

import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* compiled from: MediaDataEntryHelper.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class mjc extends MutablePropertyReference1Impl {
    public static final mjc INSTANCE = new mjc();

    public mjc() {
        super(wt0.class, "gpsKey", "getGpsKey()Ljava/lang/Long;", 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((wt0) obj).p;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public void set(Object obj, Object obj2) {
        ((wt0) obj).p = (Long) obj2;
    }
}
