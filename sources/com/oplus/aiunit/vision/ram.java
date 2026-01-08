package com.oplus.aiunit.vision;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: timeUtil.kt */
/* loaded from: classes6.dex */
public final class ram {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f9351a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: timeUtil.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<SimpleDateFormat> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("dd HH:mm:ss", Locale.US);
        }
    }

    public static final long a() {
        eam.b.getClass();
        return eam.a();
    }
}
