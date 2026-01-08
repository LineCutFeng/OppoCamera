package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j3a;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewAnimationProperties.kt */
@SourceDebugExtension({"SMAP\nPreviewAnimationProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewAnimationProperties.kt\ncom/oplus/gallery/foundation/ui/preview/ContentTransform\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
/* loaded from: classes9.dex */
public final class qt4 implements j3a<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f9155a;
    public final Matrix b;
    public final Pose c;

    public qt4(Matrix matrix, Matrix matrix2, Pose pose) {
        Intrinsics.checkNotNullParameter(matrix, "currentTransform");
        Intrinsics.checkNotNullParameter(matrix2, "finalTransform");
        Intrinsics.checkNotNullParameter(pose, "defaultPose");
        this.f9155a = matrix;
        this.b = matrix2;
        this.c = pose;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix a() {
        return this.b;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix b() {
        return this.f9155a;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        return j3a.a.a(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt4)) {
            return false;
        }
        qt4 qt4 = (qt4) obj;
        if (Intrinsics.areEqual(this.f9155a, qt4.f9155a) && Intrinsics.areEqual(this.b, qt4.b) && Intrinsics.areEqual(this.c, qt4.c)) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final Matrix getDefault() {
        Matrix matrix = new Matrix();
        this.c.affine(matrix);
        return matrix;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f9155a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ContentTransform(currentTransform=" + this.f9155a + ", finalTransform=" + this.b + ", defaultPose=" + this.c + ')';
    }
}
