package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.IdentityMatrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class kt4 implements j3a<Pose> {

    /* renamed from: a  reason: collision with root package name */
    public final Pose f6460a;
    public final Pose b;
    public final Pose c;

    public kt4(Pose pose, Pose pose2, Pose pose3) {
        Intrinsics.checkNotNullParameter(pose, "current");
        Intrinsics.checkNotNullParameter(pose2, "final");
        Intrinsics.checkNotNullParameter(pose3, "default");
        this.f6460a = pose;
        this.b = pose2;
        this.c = pose3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose a() {
        return this.b;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose b() {
        return this.f6460a;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        Pose pose = this.b;
        AxisAngleTransform compositeRotate = pose.getCompositeRotate();
        if (!pose.equalsRzTSTransform(this.c) || !compositeRotate.getAllPastTransform().equalsTransform(IdentityMatrix.INSTANCE) || Float.compare(compositeRotate.getFormatAngle(), 0.0f) != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt4)) {
            return false;
        }
        kt4 kt4 = (kt4) obj;
        if (Intrinsics.areEqual(this.f6460a, kt4.f6460a) && Intrinsics.areEqual(this.b, kt4.b) && Intrinsics.areEqual(this.c, kt4.c)) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose getDefault() {
        return this.c;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f6460a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ContentPoseProperty(current=" + this.f6460a + ", final=" + this.b + ", default=" + this.c + ')';
    }
}
