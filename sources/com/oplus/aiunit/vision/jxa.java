package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageReplaceRecord.kt */
@SourceDebugExtension({"SMAP\nImageReplaceRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageReplaceRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ImageReplaceRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,119:1\n22#2:120\n11065#3:121\n11400#3,3:122\n*S KotlinDebug\n*F\n+ 1 ImageReplaceRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ImageReplaceRecord\n*L\n33#1:120\n42#1:121\n42#1:122,3\n*E\n"})
/* loaded from: classes10.dex */
public final class jxa extends yde {
    public final Integer i;
    public final Integer j;
    public final int[] k;
    public final int[] l;
    public final ColorSpace[] m;
    public final Bitmap.Config[] n;
    public final Map<String, Object> o;
    public final boolean p;
    public final boolean q;

    public jxa() {
        this(null, null, null, null, null, null, null, false, 511);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder("ImageReplaceRecord(newImageTextureId=");
        sb.append(this.i);
        sb.append(", gainMapTextureId=");
        sb.append(this.j);
        sb.append(", outputSourceWidthIntArray=");
        String str4 = null;
        int[] iArr = this.k;
        if (iArr != null) {
            str = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", outputSourceHeightIntArray=");
        int[] iArr2 = this.l;
        if (iArr2 != null) {
            str2 = Arrays.toString(iArr2);
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", colorSpaceArray=");
        ColorSpace[] colorSpaceArr = this.m;
        if (colorSpaceArr != null) {
            str3 = Arrays.toString(colorSpaceArr);
            Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(", formatArray=");
        Bitmap.Config[] configArr = this.n;
        if (configArr != null) {
            str4 = Arrays.toString(configArr);
            Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
        }
        sb.append(str4);
        sb.append(", hdrInfoMap=");
        sb.append(this.o);
        sb.append(", shouldCachedForUser=");
        sb.append(this.p);
        sb.append(", useParameterColorSpace=");
        return c21.b(sb, this.q, ", isModifiable=false, isParametric=false)");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jxa(java.lang.Integer r7, java.lang.Integer r8, int[] r9, int[] r10, android.graphics.ColorSpace[] r11, android.graphics.Bitmap.Config[] r12, java.util.Map r13, boolean r14, int r15) {
        /*
            r6 = this;
            r0 = r15 & 1
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r7 = r1
        L_0x0006:
            r0 = r15 & 2
            if (r0 == 0) goto L_0x000b
            r8 = r1
        L_0x000b:
            r0 = r15 & 4
            if (r0 == 0) goto L_0x0010
            r9 = r1
        L_0x0010:
            r0 = r15 & 8
            if (r0 == 0) goto L_0x0015
            r10 = r1
        L_0x0015:
            r0 = r15 & 16
            if (r0 == 0) goto L_0x001a
            r11 = r1
        L_0x001a:
            r0 = r15 & 32
            if (r0 == 0) goto L_0x001f
            r12 = r1
        L_0x001f:
            r0 = r15 & 64
            if (r0 == 0) goto L_0x0024
            r13 = r1
        L_0x0024:
            r0 = r15 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r0 == 0) goto L_0x002b
            r0 = 1
            goto L_0x002c
        L_0x002b:
            r0 = r2
        L_0x002c:
            r15 = r15 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L_0x0031
            r14 = r2
        L_0x0031:
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$v r15 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.v.f14123a
            r15.getClass()
            java.lang.String r15 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.v.b
            androidx.collection.ArrayMap r3 = new androidx.collection.ArrayMap
            r3.<init>()
            java.lang.String r4 = "global_key_execute_command"
            java.lang.String r5 = "cmd_image_replace"
            r3.put(r4, r5)
            java.lang.String r4 = "should_cached_for_user"
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            r3.put(r4, r5)
            java.lang.String r4 = "key_replace_primary"
            r3.put(r4, r7)
            java.lang.String r4 = "key_replace_gain"
            r3.put(r4, r8)
            java.lang.String r4 = "key_replace_map_width"
            r3.put(r4, r9)
            java.lang.String r4 = "key_replace_map_height"
            r3.put(r4, r10)
            java.lang.String r4 = "key_replace_map_color_space"
            r3.put(r4, r11)
            if (r12 == 0) goto L_0x0085
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = r12.length
            r1.<init>(r4)
            int r4 = r12.length
        L_0x006f:
            if (r2 >= r4) goto L_0x0081
            r5 = r12[r2]
            int r5 = com.oplus.aiunit.vision.a42.o(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.add(r5)
            int r2 = r2 + 1
            goto L_0x006f
        L_0x0081:
            int[] r1 = kotlin.collections.CollectionsKt.toIntArray(r1)
        L_0x0085:
            java.lang.String r2 = "key_replace_map_format"
            r3.put(r2, r1)
            java.lang.String r1 = "key_replace_source_hdr_info"
            r3.put(r1, r13)
            java.lang.String r1 = "key_replace_respond_parameter_color_space"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r14)
            r3.put(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r1 = 0
            r2 = 12
            r6.<init>(r15, r3, r1, r2)
            r6.i = r7
            r6.j = r8
            r6.k = r9
            r6.l = r10
            r6.m = r11
            r6.n = r12
            r6.o = r13
            r6.p = r0
            r6.q = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jxa.<init>(java.lang.Integer, java.lang.Integer, int[], int[], android.graphics.ColorSpace[], android.graphics.Bitmap$Config[], java.util.Map, boolean, int):void");
    }
}
