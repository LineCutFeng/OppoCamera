package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapDebugUtil.kt */
/* loaded from: classes8.dex */
public final class d7c {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3143a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: MapDebugUtil.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.map.draw", false));
        }
    }

    /* compiled from: MapDebugUtil.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.map.log", false));
        }
    }

    public static boolean a() {
        return ((Boolean) f3143a.getValue()).booleanValue();
    }
}
