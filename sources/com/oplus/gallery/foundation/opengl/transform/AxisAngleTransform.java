package com.oplus.gallery.foundation.opengl.transform;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AxisAngleTransform.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u0000  2\u00020\u0001:\u0002 !B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0000H\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0005J\b\u0010\u001b\u001a\u00020\u0000H\u0014J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0000J\u0006\u0010\u001d\u001a\u00020\u0015J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e¨\u0006\""}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform;", "", "rotateAxis", "Lcom/oplus/gallery/foundation/opengl/transform/Vector;", "rotateAngle", "", "(Lcom/oplus/gallery/foundation/opengl/transform/Vector;F)V", "<set-?>", "Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "allPastTransform", "getAllPastTransform", "()Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "angle", "getAngle", "()F", "axis", "getAxis", "()Lcom/oplus/gallery/foundation/opengl/transform/Vector;", "formatAngle", "getFormatAngle", "apply", "", TypedValues.AttributesType.S_TARGET, "approxEquals", "", "anotherConfig", "epsilon", "clone", "equals", "reset", "toString", "", "Companion", "Empty", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public class AxisAngleTransform implements Cloneable {
    public static final float CIRCUMFERENCE = 360.0f;
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "AxisAngleTransform";
    private Matrix allPastTransform = new Matrix();
    private float angle;
    private Vector axis;

    /* compiled from: AxisAngleTransform.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform$Companion;", "", "()V", "CIRCUMFERENCE", "", "TAG", "", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: AxisAngleTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0016¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform$Empty;", "Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform;", "()V", "apply", "", TypedValues.AttributesType.S_TARGET, "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Empty extends AxisAngleTransform {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(new Vector(0.0f, 0.0f, 1.0f, 1), 0.0f);
        }

        @Override // com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform
        public void apply(AxisAngleTransform axisAngleTransform) {
            Intrinsics.checkNotNullParameter(axisAngleTransform, TypedValues.AttributesType.S_TARGET);
        }
    }

    public AxisAngleTransform(Vector vector, float f) {
        Intrinsics.checkNotNullParameter(vector, "rotateAxis");
        this.axis = vector;
        this.angle = f;
    }

    public void apply(AxisAngleTransform axisAngleTransform) {
        Intrinsics.checkNotNullParameter(axisAngleTransform, TypedValues.AttributesType.S_TARGET);
        if (axisAngleTransform.allPastTransform.equalsTransform(IdentityMatrix.INSTANCE) && Float.compare(axisAngleTransform.angle, 0.0f) == 0) {
            return;
        }
        if (Intrinsics.areEqual(this.axis, axisAngleTransform.axis)) {
            this.angle += axisAngleTransform.angle;
            return;
        }
        this.allPastTransform.rotate(this.angle, this.axis.getX(), this.axis.getY(), this.axis.getZ());
        this.allPastTransform.postConcat(axisAngleTransform.allPastTransform);
        Vector clone = axisAngleTransform.axis.clone();
        Intrinsics.checkNotNullExpressionValue(clone, "clone(...)");
        this.axis = clone;
        this.angle = axisAngleTransform.angle;
    }

    public final boolean approxEquals(AxisAngleTransform axisAngleTransform, float f) {
        Intrinsics.checkNotNullParameter(axisAngleTransform, "anotherConfig");
        if (!Intrinsics.areEqual(this.axis, axisAngleTransform.axis) || Math.abs(axisAngleTransform.angle - this.angle) > f || !this.allPastTransform.equalsTransform(axisAngleTransform.allPastTransform)) {
            return false;
        }
        return true;
    }

    public final boolean equals(AxisAngleTransform axisAngleTransform) {
        Intrinsics.checkNotNullParameter(axisAngleTransform, "anotherConfig");
        if (!Intrinsics.areEqual(this.axis, axisAngleTransform.axis) || Math.abs(axisAngleTransform.angle - this.angle) > 0.001f || !this.allPastTransform.equalsTransform(axisAngleTransform.allPastTransform)) {
            return false;
        }
        return true;
    }

    public final Matrix getAllPastTransform() {
        return this.allPastTransform;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final Vector getAxis() {
        return this.axis;
    }

    public final float getFormatAngle() {
        return this.angle % 360.0f;
    }

    public final void reset() {
        this.axis.set(0.0f, 0.0f, 1.0f);
        this.angle = 0.0f;
        this.allPastTransform.reset();
    }

    @Override // java.lang.Object
    public String toString() {
        return super.toString() + " \n rotateAxis = " + this.axis + " degree = " + this.angle + " \n lastTrans = " + this.allPastTransform;
    }

    @Override // java.lang.Object
    public AxisAngleTransform clone() {
        Vector clone = this.axis.clone();
        Intrinsics.checkNotNullExpressionValue(clone, "clone(...)");
        AxisAngleTransform axisAngleTransform = new AxisAngleTransform(clone, this.angle);
        Matrix matrix = new Matrix();
        matrix.set(this.allPastTransform);
        axisAngleTransform.allPastTransform = matrix;
        return axisAngleTransform;
    }
}
