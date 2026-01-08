package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCShotCacheCleanUpStrategy.kt */
/* loaded from: classes8.dex */
public final class xp7 extends qn1 {
    public static final Lazy<String> b = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12216a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: FastCShotCacheCleanUpStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + y11.g.g;
        }
    }

    /* compiled from: FastCShotCacheCleanUpStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<tt7> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            Lazy<String> lazy = xp7.b;
            return new tt7(xp7.b.getValue());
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
        return 300000;
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final int g() {
        return 200;
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final String getTag() {
        return "FastCShotCacheCleanUpStrategy";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f12216a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
