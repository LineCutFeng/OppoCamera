package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedFeatureUtils.kt */
/* loaded from: classes11.dex */
public final class eik {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3703a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SharedFeatureUtils.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String i = bq4.i("region_mark", "CN");
            return i == null ? "CN" : i;
        }
    }
}
