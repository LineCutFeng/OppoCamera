package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HostConfigCache.kt */
/* loaded from: classes6.dex */
public final class zz9 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13199a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: HostConfigCache.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, WeakReference<d0a>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, WeakReference<d0a>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }
}
