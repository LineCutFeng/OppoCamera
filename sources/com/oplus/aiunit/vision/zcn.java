package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.yca;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class zcn implements yca {
    public static boolean b;

    /* renamed from: a  reason: collision with root package name */
    public static final zcn f12941a = new zcn();
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<C0605a> {
        public static final a INSTANCE = new a();

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.zcn$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0605a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final String f12942a = "VideoEditLoad";

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f12942a;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0605a invoke() {
            return new C0605a();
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
        return "VideoEdit";
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Lifecycle.Event getLifeCycleEvent() {
        if (b) {
            return Lifecycle.Event.ON_RESUME;
        }
        return Lifecycle.Event.ON_PAUSE;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) c.getValue();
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
