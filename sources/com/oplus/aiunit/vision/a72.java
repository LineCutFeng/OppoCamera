package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.draw.BlockMeshHelper;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlockDrawer.kt */
@SourceDebugExtension({"SMAP\nBlockDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockDrawer.kt\ncom/oplus/gallery/timelinepage/drawer/BlockDrawer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,180:1\n13330#2,2:181\n*S KotlinDebug\n*F\n+ 1 BlockDrawer.kt\ncom/oplus/gallery/timelinepage/drawer/BlockDrawer\n*L\n129#1:181,2\n*E\n"})
/* loaded from: classes10.dex */
public final class a72 {

    /* renamed from: a  reason: collision with root package name */
    public final glb f1810a;
    public float b;
    public float c;
    public boolean d;
    public int e;
    public final float[] f;
    public int g;
    public final float[] h;

    public a72(glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        this.f1810a = glb;
        int i = glb.b;
        int i2 = glb.c;
        this.f = new float[i * i2 * 8];
        this.h = new float[i * i2 * 8];
    }

    public final void a(int i, float[] fArr) {
        if (i > 0) {
            int length = fArr.length;
            float[] fArr2 = this.h;
            if (length < fArr2.length) {
                kg8.o("BlockDrawer", "bindTexCoords. Error, the size of outTexCoords(" + fArr.length + ") shouldn't less than tmpTexCoords(" + fArr2.length + ')', null);
                return;
            }
            if (this.g != i) {
                short[] sArr = BlockMeshHelper.f13643a;
                glb glb = this.f1810a;
                int i2 = glb.b;
                Intrinsics.checkNotNullParameter(fArr2, "texCoords");
                int i3 = glb.c;
                int i4 = i2 * i3 * 8;
                if (fArr2.length >= i4) {
                    float f = ((float) i) / ((float) i2);
                    int i5 = 0;
                    for (int i6 = 0; i6 < i3; i6++) {
                        int i7 = 0;
                        while (i7 < i2) {
                            float f2 = ((float) i7) * f;
                            i7++;
                            float f3 = ((float) i7) * f;
                            float f4 = ((float) i6) * f;
                            float f5 = ((float) (i6 + 1)) * f;
                            int i8 = i5 + 1;
                            fArr2[i5] = f2;
                            int i9 = i8 + 1;
                            fArr2[i8] = f4;
                            int i10 = i9 + 1;
                            fArr2[i9] = f3;
                            int i11 = i10 + 1;
                            fArr2[i10] = f4;
                            int i12 = i11 + 1;
                            fArr2[i11] = f3;
                            int i13 = i12 + 1;
                            fArr2[i12] = f5;
                            int i14 = i13 + 1;
                            fArr2[i13] = f2;
                            i5 = i14 + 1;
                            fArr2[i14] = f5;
                        }
                    }
                    this.g = i;
                } else {
                    throw new IllegalArgumentException(yge.a(new StringBuilder("texCoords size("), fArr2.length, ") is too short, required=", i4));
                }
            }
            ArraysKt___ArraysJvmKt.copyInto$default(fArr2, fArr, 0, 0, 0, 14, (Object) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005d, code lost:
        if (r19.e == r24) goto L_0x011c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(float r20, float r21, int r22, int[] r23, int r24, float[] r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a72.b(float, float, int, int[], int, float[], boolean):void");
    }
}
