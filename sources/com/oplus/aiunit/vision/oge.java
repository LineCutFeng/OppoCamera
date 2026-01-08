package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import com.heytap.addon.app.OplusAppInfo;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusAppInfoWrapper.kt */
/* loaded from: classes6.dex */
public final class oge {

    /* renamed from: a  reason: collision with root package name */
    public final OplusAppInfo f8037a;
    @JvmField
    public final ApplicationInfo b;
    @JvmField
    public final ComponentName c;
    @JvmField
    public final int d;

    public oge(OplusAppInfo oplusAppInfo) {
        Intrinsics.checkNotNullParameter(oplusAppInfo, "info");
        this.f8037a = oplusAppInfo;
        int i = new com.oplus.app.OplusAppInfo().displayId;
        ApplicationInfo applicationInfo = oplusAppInfo.appInfo;
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "appInfo");
        this.b = applicationInfo;
        ComponentName componentName = oplusAppInfo.topActivity;
        Intrinsics.checkNotNullExpressionValue(componentName, "topActivity");
        this.c = componentName;
        this.d = oplusAppInfo.windowingMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof oge) && Intrinsics.areEqual(this.f8037a, ((oge) obj).f8037a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8037a.hashCode();
    }

    public final String toString() {
        return "OplusAppInfoWrapper(info=" + this.f8037a + ')';
    }
}
