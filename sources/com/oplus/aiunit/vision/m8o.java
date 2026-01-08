package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.yca;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheManager.kt */
/* loaded from: classes9.dex */
public final class m8o implements yca {

    /* renamed from: a  reason: collision with root package name */
    public final Lifecycle.Event f7085a = Lifecycle.Event.ON_RESUME;
    public final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<C0327a> {
        public static final a INSTANCE = new a();

        /* compiled from: XqipCacheManager.kt */
        /* renamed from: com.oplus.aiunit.vision.m8o$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0327a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f7086a = true;

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> int c(T t) {
                return 100;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final boolean f() {
                return this.f7086a;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0327a invoke() {
            return new C0327a();
        }
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getAffinities() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return "XQIP";
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Lifecycle.Event getLifeCycleEvent() {
        return this.f7085a;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.b.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isChild() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isInForeground() {
        return yca.a.d(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public final boolean isOnStart() {
        return yca.a.h(this);
    }
}
