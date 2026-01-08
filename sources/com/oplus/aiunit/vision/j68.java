package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameLayerPipeline.kt */
/* loaded from: classes9.dex */
public final class j68 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseFrame f5771a;
    public final List<ow5> b;

    public j68(BaseFrame baseFrame, List<ow5> list) {
        Intrinsics.checkNotNullParameter(baseFrame, TypedValues.AttributesType.S_FRAME);
        Intrinsics.checkNotNullParameter(list, "algoList");
        this.f5771a = baseFrame;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j68)) {
            return false;
        }
        j68 j68 = (j68) obj;
        if (Intrinsics.areEqual(this.f5771a, j68.f5771a) && Intrinsics.areEqual(this.b, j68.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5771a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameLayerPipeline(frame=");
        sb.append(this.f5771a);
        sb.append(", algoList=");
        return irl.a(sb, this.b, ')');
    }
}
