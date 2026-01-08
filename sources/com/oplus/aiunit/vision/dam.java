package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeLineProLoadCacheCleanUpStrategy.kt */
/* loaded from: classes8.dex */
public final class dam extends qn1 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f3175a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TimeLineProLoadCacheCleanUpStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<tt7> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            Lazy lazy = rcm.f9373a;
            return new tt7((String) rcm.f9373a.getValue());
        }
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long d() {
        return 2592000000L;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long e() {
        return 104857600;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long f() {
        return SDKConfig.ACCOUNT_INTERVAL_TIME;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final int g() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final String getTag() {
        return "TimeLineProLoadCacheCleanUpStrategy";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f3175a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
