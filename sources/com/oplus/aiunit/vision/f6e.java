package com.oplus.aiunit.vision;

import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVideoEditCleanUpStrategy.kt */
/* loaded from: classes10.dex */
public final class f6e extends qn1 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4009a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OliveVideoEditCleanUpStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<tt7> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            return h6e.b();
        }
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long d() {
        return TextUtil.ONE_DAY;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long e() {
        return 209715200;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long f() {
        return TextUtil.ONE_HOUR;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final int g() {
        return 30;
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final String getTag() {
        return "OliveVideoEditCleanUpStrategy";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f4009a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
