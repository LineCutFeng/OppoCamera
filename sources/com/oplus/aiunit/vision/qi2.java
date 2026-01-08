package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.COEData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: COEDataCache.kt */
/* loaded from: classes4.dex */
public final class qi2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f8999a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: COEDataCache.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, COEData>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, COEData> invoke() {
            return new ConcurrentHashMap<>();
        }
    }
}
