package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class nfj implements ai {

    /* renamed from: a  reason: collision with root package name */
    public final String f7581a;
    public final String b;

    public nfj(String str) {
        Intrinsics.checkNotNullParameter(str, "sceneName");
        this.f7581a = str;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String b() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String c() {
        return this.f7581a;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final List<String> d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nfj) && Intrinsics.areEqual(this.f7581a, ((nfj) obj).f7581a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7581a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("SceneNamePluginID(sceneName="), this.f7581a, ')');
    }
}
