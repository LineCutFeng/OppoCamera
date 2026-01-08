package com.oplus.aiunit.vision;

import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* compiled from: MediaDataEntryHelper.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class njc extends MutablePropertyReference1Impl {
    public static final njc INSTANCE = new njc();

    public njc() {
        super(wt0.class, "data", "getData()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return ((wt0) obj).e;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public void set(Object obj, Object obj2) {
        ((wt0) obj).e = (String) obj2;
    }
}
