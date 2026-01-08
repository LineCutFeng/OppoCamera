package com.oplus.gallery.foundation.opengl.transform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentityMatrix.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J4\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J4\u0010\u001c\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0016¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/IdentityMatrix;", "Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "()V", "equalsTransform", "", "dst", "getMatrix", "", "invert", "matrix", "isAffine", "map2DPoints", "", "points", "map2DVectors", "vectors", "map3DPoints", "map3DVectors", "mapVector", "Lcom/oplus/gallery/foundation/opengl/transform/Vector;", "vector", "setPolyToPoly2D", "srcPolygon", "srcOffset", "", "destPolygon", "destOffset", "polygonSize", "setPolyToPoly3D", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class IdentityMatrix extends Matrix {
    public static final IdentityMatrix INSTANCE = new IdentityMatrix();

    private IdentityMatrix() {
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public boolean equalsTransform(Matrix matrix) {
        unitization();
        return super.equalsTransform(matrix);
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public float[] getMatrix() {
        unitization();
        float[] matrix = super.getMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix, "getMatrix(...)");
        return matrix;
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public boolean invert(Matrix matrix) {
        unitization();
        return super.invert(matrix);
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public boolean isAffine() {
        unitization();
        return super.isAffine();
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public boolean setPolyToPoly2D(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        unitization();
        return super.setPolyToPoly2D(fArr, i, fArr2, i2, i3);
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public boolean setPolyToPoly3D(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        unitization();
        return super.setPolyToPoly3D(fArr, i, fArr2, i2, i3);
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public void map2DPoints(float[] fArr) {
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public void map2DVectors(float[] fArr) {
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public void map3DPoints(float[] fArr) {
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public void map3DVectors(float[] fArr) {
    }

    @Override // com.oplus.gallery.foundation.opengl.transform.Matrix
    public Vector mapVector(Vector vector) {
        return vector;
    }
}
