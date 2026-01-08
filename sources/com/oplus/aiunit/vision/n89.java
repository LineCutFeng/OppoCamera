package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.source.RenderCacheKeyType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FramePipelineSource.kt */
/* loaded from: classes9.dex */
public final class n89 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7487a;
    public final RenderCacheKeyType b;

    public n89(String str, RenderCacheKeyType renderCacheKeyType) {
        Intrinsics.checkNotNullParameter(str, "renderCacheKey");
        Intrinsics.checkNotNullParameter(renderCacheKeyType, "renderCacheKeyType");
        this.f7487a = str;
        this.b = renderCacheKeyType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n89)) {
            return false;
        }
        n89 n89 = (n89) obj;
        if (Intrinsics.areEqual(this.f7487a, n89.f7487a) && this.b == n89.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7487a.hashCode() * 31);
    }

    public final String toString() {
        return "GpuFrameRenderCacheKeySource(renderCacheKey=" + this.f7487a + ", renderCacheKeyType=" + this.b + ')';
    }
}
