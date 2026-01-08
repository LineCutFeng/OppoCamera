package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAppUiConfig.kt */
/* loaded from: classes8.dex */
public final class pd6 {

    /* renamed from: a  reason: collision with root package name */
    public AppUiResponder.b f8441a;
    public boolean b;

    public pd6(AppUiResponder.b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        this.f8441a = bVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd6)) {
            return false;
        }
        pd6 pd6 = (pd6) obj;
        if (Intrinsics.areEqual(this.f8441a, pd6.f8441a) && this.b == pd6.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f8441a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorAppUiConfig(appUiConfig=");
        sb.append(this.f8441a);
        sb.append(", isSystembarchanged=");
        return lg2.c(sb, this.b, ')');
    }
}
