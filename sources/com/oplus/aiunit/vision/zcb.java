package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: JpegParserConfig.kt */
/* loaded from: classes9.dex */
public final class zcb {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12933a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: JpegParserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ycb> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ycb invoke() {
            return new ycb("ReaderParserConfig", false, true);
        }
    }

    /* compiled from: JpegParserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ycb> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ycb invoke() {
            return new ycb("ReaderXmpParserConfig", true, true);
        }
    }

    /* compiled from: JpegParserConfig.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ycb> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ycb invoke() {
            return new ycb("WriteParserConfig", false, false);
        }
    }

    public static final ycb a() {
        return (ycb) f12933a.getValue();
    }
}
