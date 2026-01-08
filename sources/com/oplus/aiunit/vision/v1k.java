package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.yca;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingLoadTaskOwner.kt */
/* loaded from: classes10.dex */
public final class v1k implements yca {

    /* renamed from: a  reason: collision with root package name */
    public Lifecycle.Event f11069a = Lifecycle.Event.ON_ANY;
    public final String b = "Setting";
    public final xsl c;

    public v1k() {
        xsl xsl = new xsl();
        this.c = xsl;
    }

    public final void a(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        this.f11069a = event;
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
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Lifecycle.Event getLifeCycleEvent() {
        return this.f11069a;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return this.c;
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
