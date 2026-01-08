package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformConstraint.kt */
@SourceDebugExtension({"SMAP\nTransformConstraint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformConstraint.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/animator/MutableTransformConstraint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
/* loaded from: classes9.dex */
public final class xed implements vpm {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f12078a;
    public Size b;
    public final RectF c;

    public xed() {
        this(0);
    }

    @Override // com.oplus.aiunit.vision.vpm
    public final RectF a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.vpm
    public final RectF b() {
        return this.f12078a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xed)) {
            return false;
        }
        xed xed = (xed) obj;
        if (Intrinsics.areEqual(this.f12078a, xed.f12078a) && Intrinsics.areEqual(this.b, xed.b) && Intrinsics.areEqual(this.c, xed.c)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.vpm
    public final Size getContentSize() {
        return this.b;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f12078a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableTransformConstraint(displayRect=");
        sb.append(this.f12078a);
        sb.append(", contentSize=");
        sb.append(this.b);
        sb.append(", contentRegion=");
        return ou8.a(sb, this.c, ')');
    }

    public xed(int i) {
        RectF rectF = new RectF();
        Size size = new Size(0, 0);
        RectF rectF2 = new RectF();
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(rectF2, "contentRegion");
        this.f12078a = rectF;
        this.b = size;
        this.c = rectF2;
    }
}
