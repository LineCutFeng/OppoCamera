package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j3a;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class lc8 implements j3a<Pose> {

    /* renamed from: a  reason: collision with root package name */
    public final j3a<Matrix> f6705a;
    public final j3a<Pose> b;

    public lc8(nc8 nc8, kt4 kt4) {
        Intrinsics.checkNotNullParameter(nc8, "fullTransform");
        Intrinsics.checkNotNullParameter(kt4, "contentPose");
        this.f6705a = nc8;
        this.b = kt4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose a() {
        j3a<Pose> j3a = this.b;
        AxisAngleTransform compositeRotate = j3a.a().getCompositeRotate();
        Intrinsics.checkNotNullExpressionValue(compositeRotate, "getCompositeRotate(...)");
        TiltTransform tiltTransform = j3a.a().getTiltTransform();
        Intrinsics.checkNotNullExpressionValue(tiltTransform, "getTiltTransform(...)");
        Pose pose = new Pose();
        pose.apply(this.f6705a.a());
        pose.setCompositeRotate(compositeRotate);
        pose.setTiltTransform(tiltTransform);
        return pose;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose b() {
        j3a<Pose> j3a = this.b;
        AxisAngleTransform compositeRotate = j3a.b().getCompositeRotate();
        Intrinsics.checkNotNullExpressionValue(compositeRotate, "getCompositeRotate(...)");
        TiltTransform tiltTransform = j3a.b().getTiltTransform();
        Intrinsics.checkNotNullExpressionValue(tiltTransform, "getTiltTransform(...)");
        Pose pose = new Pose();
        pose.apply(this.f6705a.b());
        pose.setCompositeRotate(compositeRotate);
        pose.setTiltTransform(tiltTransform);
        return pose;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        return j3a.a.a(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Pose getDefault() {
        j3a<Pose> j3a = this.b;
        AxisAngleTransform compositeRotate = j3a.getDefault().getCompositeRotate();
        Intrinsics.checkNotNullExpressionValue(compositeRotate, "getCompositeRotate(...)");
        TiltTransform tiltTransform = j3a.getDefault().getTiltTransform();
        Intrinsics.checkNotNullExpressionValue(tiltTransform, "getTiltTransform(...)");
        Pose pose = new Pose();
        pose.apply(this.f6705a.getDefault());
        pose.setCompositeRotate(compositeRotate);
        pose.setTiltTransform(tiltTransform);
        return pose;
    }
}
