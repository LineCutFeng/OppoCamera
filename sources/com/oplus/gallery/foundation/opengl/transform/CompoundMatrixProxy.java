package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CompoundMatrixProxy.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0000J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0000J\u0006\u0010\"\u001a\u00020#J(\u0010$\u001a\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&J\b\u0010*\u001a\u00020\u0000H\u0002J(\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020&H\u0002J \u00101\u001a\u0004\u0018\u00010\u00162\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020&2\u0006\u0010-\u001a\u00020.J\u0016\u00102\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&J\b\u00103\u001a\u00020\u001fH\u0016J\b\u00104\u001a\u000205H\u0016J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u0001H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0001X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00069"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/CompoundMatrixProxy;", "Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "()V", "axisAngleTransform", "Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform;", "getAxisAngleTransform", "()Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform;", "setAxisAngleTransform", "(Lcom/oplus/gallery/foundation/opengl/transform/AxisAngleTransform;)V", "drawPartialArea", "", "getDrawPartialArea", "()Z", "setDrawPartialArea", "(Z)V", "<set-?>", "finalMatrix", "getFinalMatrix", "()Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "finalMatrixWithoutTilt", "getFinalMatrixWithoutTilt", "points", "", "tempMatrix", "tiltTransform", "Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform;", "getTiltTransform", "()Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform;", "setTiltTransform", "(Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform;)V", "applyAxisAngleTransform", "", "matrixProxy", "applyTiltTransform", "calculateRelativelyYAxis", "Lcom/oplus/gallery/foundation/opengl/transform/Vector;", "calculateTranslateTransform", "moveX", "", "moveY", "centerX", "centerY", "cloneBaseMatrix", "decodeClipRect", "oriTransInvert", "clipRectF", "Landroid/graphics/RectF;", "imageWidth", "imageHeight", "getPartialAreaPointList", "makeFinalMatrix", "reset", "toString", "", "updateFinalMatrix", TypedValues.AttributesType.S_TARGET, "Companion", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CompoundMatrixProxy extends Matrix {
    public static final Companion Companion = new Companion(null);
    public static final int INDEX_Z_TRANSLATE = 14;
    public static final String TAG = "CompoundMatrixProxy";
    private boolean drawPartialArea;
    private Matrix finalMatrix;
    private final Matrix tempMatrix;
    private AxisAngleTransform axisAngleTransform = AxisAngleTransform.Empty.INSTANCE;
    private TiltTransform tiltTransform = TiltTransform.InitTransform.INSTANCE;
    private final float[] points = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f};

    /* compiled from: CompoundMatrixProxy.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/CompoundMatrixProxy$Companion;", "", "()V", "INDEX_Z_TRANSLATE", "", "TAG", "", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CompoundMatrixProxy() {
        Matrix matrix = new Matrix();
        System.arraycopy(this.mMatrix, 0, matrix.mMatrix, 0, 32);
        this.finalMatrix = matrix;
        this.tempMatrix = matrix;
    }

    private final CompoundMatrixProxy cloneBaseMatrix() {
        CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
        System.arraycopy(this.mMatrix, 0, compoundMatrixProxy.mMatrix, 0, 32);
        return compoundMatrixProxy;
    }

    private final void decodeClipRect(Matrix matrix, RectF rectF, float f, float f2) {
        if (f2 > 0.0f && f > 0.0f) {
            Vector vector = new Vector(rectF.left, rectF.top, 0.0f, 1);
            Vector vector2 = new Vector(rectF.left, rectF.bottom, 0.0f, 1);
            Vector vector3 = new Vector(rectF.right, rectF.top, 0.0f, 1);
            Vector vector4 = new Vector(rectF.right, rectF.bottom, 0.0f, 1);
            matrix.mapVector(vector);
            matrix.mapVector(vector2);
            matrix.mapVector(vector3);
            matrix.mapVector(vector4);
            if (!this.drawPartialArea) {
                this.points[0] = vector.getX() / f;
                this.points[1] = vector.getY() / f2;
                this.points[4] = vector2.getX() / f;
                this.points[5] = vector2.getY() / f2;
                this.points[8] = vector4.getX() / f;
                this.points[9] = vector4.getY() / f2;
                this.points[12] = vector3.getX() / f;
                this.points[13] = vector3.getY() / f2;
            }
        }
    }

    private final void updateFinalMatrix(Matrix matrix) {
        Matrix matrix2 = new Matrix();
        matrix2.set(matrix);
        this.finalMatrix = matrix2;
    }

    public final void applyAxisAngleTransform(CompoundMatrixProxy compoundMatrixProxy) {
        Intrinsics.checkNotNullParameter(compoundMatrixProxy, "matrixProxy");
        this.axisAngleTransform.apply(compoundMatrixProxy.axisAngleTransform);
    }

    public final void applyTiltTransform(CompoundMatrixProxy compoundMatrixProxy) {
        Intrinsics.checkNotNullParameter(compoundMatrixProxy, "matrixProxy");
        this.tiltTransform.apply(compoundMatrixProxy.tiltTransform);
    }

    public final Vector calculateRelativelyYAxis() {
        Matrix matrix = new Matrix();
        Matrix obtain = Matrix.obtain();
        obtain.set(this.finalMatrix);
        Matrix obtain2 = Matrix.obtain();
        this.tiltTransform.getTransform().invert(obtain2);
        obtain.preConcat(obtain2);
        obtain.invert(matrix);
        Vector mapVector = matrix.mapVector(new Vector(0.0f, 0.0f, 0.0f, 1));
        Vector mapVector2 = matrix.mapVector(new Vector(0.0f, 1.0f, 0.0f, 1));
        return new Vector(mapVector2.getX() - mapVector.getX(), mapVector2.getY() - mapVector.getY(), mapVector2.getZ() - mapVector.getZ(), 1);
    }

    public final Matrix calculateTranslateTransform(float f, float f2, float f3, float f4) {
        Vector vector = new Vector(f3, f4, 0.0f, 1);
        Matrix matrix = new Matrix();
        this.finalMatrix.invert(matrix);
        matrix.mapVector(vector);
        Vector vector2 = new Vector(f3 - f, f4 - f2, 0.0f, 1);
        matrix.mapVector(vector2);
        float x = vector2.getX() - vector.getX();
        float y = vector2.getY() - vector.getY();
        float z = vector2.getZ() - vector.getZ();
        Matrix matrix2 = new Matrix();
        matrix2.translate(x, y, z);
        return matrix2;
    }

    public final AxisAngleTransform getAxisAngleTransform() {
        return this.axisAngleTransform;
    }

    public final boolean getDrawPartialArea() {
        return this.drawPartialArea;
    }

    public final Matrix getFinalMatrix() {
        return this.finalMatrix;
    }

    public final Matrix getFinalMatrixWithoutTilt() {
        Matrix matrix = new Matrix();
        matrix.set(this.finalMatrix);
        Matrix matrix2 = this.tempMatrix;
        matrix2.reset();
        this.tiltTransform.getTransform().invert(matrix2);
        matrix.preConcat(matrix2);
        return matrix;
    }

    public final float[] getPartialAreaPointList(float f, float f2, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "clipRectF");
        Matrix matrix = this.tempMatrix;
        matrix.reset();
        this.finalMatrix.invert(matrix);
        decodeClipRect(matrix, rectF, f, f2);
        if (this.drawPartialArea) {
            return this.points;
        }
        return null;
    }

    public final TiltTransform getTiltTransform() {
        return this.tiltTransform;
    }

    public final void makeFinalMatrix(float f, float f2) {
        AxisAngleTransform axisAngleTransform = this.axisAngleTransform;
        CompoundMatrixProxy cloneBaseMatrix = cloneBaseMatrix();
        float formatAngle = axisAngleTransform.getFormatAngle();
        Vector axis = axisAngleTransform.getAxis();
        Matrix matrix = this.tempMatrix;
        matrix.reset();
        cloneBaseMatrix.invert(matrix);
        Vector vector = new Vector(f, f2, 0.0f, 1);
        matrix.mapVector(vector);
        CompoundMatrixProxy cloneBaseMatrix2 = cloneBaseMatrix();
        cloneBaseMatrix2.translate(-vector.getX(), -vector.getY());
        cloneBaseMatrix2.preConcat(axisAngleTransform.getAllPastTransform());
        cloneBaseMatrix2.rotate(formatAngle, axis.getX(), axis.getY(), axis.getZ());
        Matrix matrix2 = this.tempMatrix;
        matrix2.reset();
        cloneBaseMatrix2.invert(matrix2);
        Vector vector2 = new Vector(f, f2, 0.0f, 1);
        matrix2.mapVector(vector2);
        cloneBaseMatrix2.translate(vector2.getX() - vector.getX(), vector2.getY() - vector.getY(), vector2.getZ() - vector.getZ());
        cloneBaseMatrix2.preConcat(this.tiltTransform.getTransform());
        updateFinalMatrix(cloneBaseMatrix2);
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public void reset() {
        super.reset();
        this.axisAngleTransform.reset();
        this.tiltTransform.reset();
        updateFinalMatrix(this);
    }

    public final void setAxisAngleTransform(AxisAngleTransform axisAngleTransform) {
        Intrinsics.checkNotNullParameter(axisAngleTransform, "<set-?>");
        this.axisAngleTransform = axisAngleTransform;
    }

    public final void setDrawPartialArea(boolean z) {
        this.drawPartialArea = z;
    }

    public final void setTiltTransform(TiltTransform tiltTransform) {
        Intrinsics.checkNotNullParameter(tiltTransform, "<set-?>");
        this.tiltTransform = tiltTransform;
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public String toString() {
        return super.toString() + "\n rotateConfig = " + this.axisAngleTransform + "\n tilt=" + this.tiltTransform + ' ';
    }
}
