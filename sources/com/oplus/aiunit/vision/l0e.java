package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveImageRecord.kt */
@SourceDebugExtension({"SMAP\nOliveImageRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveImageRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/record/OliveImageRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,170:1\n22#2:171\n11065#3:172\n11400#3,3:173\n478#4,7:176\n*S KotlinDebug\n*F\n+ 1 OliveImageRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/record/OliveImageRecord\n*L\n89#1:171\n99#1:172\n99#1:173,3\n106#1:176,7\n*E\n"})
/* loaded from: classes10.dex */
public final class l0e extends xse {
    public final int j;
    public final Integer k;
    public final int l;
    public final int[] m;
    public final int[] n;
    public final Map<String, Object> o;
    public final Object p;
    public final HdrImageType q;
    public final boolean r;

    public l0e() {
        this(null, null, null, 2047);
    }

    public static l0e o(l0e l0e, int i, Integer num, int[] iArr, int[] iArr2, ColorSpace[] colorSpaceArr, Bitmap.Config[] configArr) {
        return new l0e(i, num, l0e.l, iArr, iArr2, colorSpaceArr, configArr, l0e.o, l0e.p, l0e.q, l0e.r);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, "coverBitmapHash") || Intrinsics.areEqual(key, "argumentKeyHdrType") || Intrinsics.areEqual(key, "argumentKeyHdrMeta") || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_PRIM) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_GAIN) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_MAP_WIDTH) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_MAP_HEIGHT) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_MAP_COLOR_SPACE) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_MAP_FORMAT) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_SOURCE_HDR_INFO) || Intrinsics.areEqual(key, Const.PARAM_KEY_REPLACE_RESPOND_PARAMETER_COLOR_SPACE)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("OliveImageRecord(textureId=");
        sb.append(this.j);
        sb.append(", gainMapTextureId=");
        sb.append(this.k);
        sb.append(", outputSourceWidthIntArray=");
        String arrays = Arrays.toString(this.m);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", outputSourceHeightIntArray=");
        String arrays2 = Arrays.toString(this.n);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb.append(arrays2);
        sb.append(", coverBitmapHash=");
        sb.append(this.l);
        sb.append(", hdrInfoMap=");
        sb.append(this.o);
        sb.append(", hdrImageType=");
        HdrImageType hdrImageType = this.q;
        if (hdrImageType != null) {
            str = hdrImageType.name();
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",hdrMeta=");
        sb.append(this.p);
        return sb.toString();
    }

    public /* synthetic */ l0e(Map map, Object obj, HdrImageType hdrImageType, int i) {
        this((i & 1) != 0 ? -1 : 0, null, 0, null, null, null, null, (i & 128) != 0 ? null : map, (i & 256) != 0 ? null : obj, (i & 512) != 0 ? null : hdrImageType, (i & 1024) != 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public l0e(int r15, java.lang.Integer r16, int r17, int[] r18, int[] r19, android.graphics.ColorSpace[] r20, android.graphics.Bitmap.Config[] r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22, java.lang.Object r23, com.oplus.gallery.standard_lib.codec.drawable.HdrImageType r24, boolean r25) {
        /*
            r14 = this;
            r0 = r14
            r1 = r16
            r2 = r18
            r3 = r19
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$z r8 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.z.f14127a
            r8.getClass()
            java.lang.String r8 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.z.b
            androidx.collection.ArrayMap r9 = new androidx.collection.ArrayMap
            r9.<init>()
            java.lang.String r10 = "global_key_execute_command"
            java.lang.String r11 = "cmd_image_replace"
            r9.put(r10, r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r17)
            java.lang.String r11 = "coverBitmapHash"
            r9.put(r11, r10)
            java.lang.String r10 = "argumentKeyHdrType"
            r9.put(r10, r7)
            java.lang.String r10 = "argumentKeyHdrMeta"
            r9.put(r10, r6)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r15)
            java.lang.String r11 = "key_replace_primary"
            r9.put(r11, r10)
            java.lang.String r10 = "key_replace_gain"
            r9.put(r10, r1)
            java.lang.String r10 = "key_replace_map_width"
            r9.put(r10, r2)
            java.lang.String r10 = "key_replace_map_height"
            r9.put(r10, r3)
            java.lang.String r10 = "key_replace_map_color_space"
            r11 = r20
            r9.put(r10, r11)
            if (r4 == 0) goto L_0x0075
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r4.length
            r10.<init>(r11)
            int r11 = r4.length
            r12 = 0
        L_0x005e:
            if (r12 >= r11) goto L_0x0070
            r13 = r4[r12]
            int r13 = com.oplus.aiunit.vision.a42.o(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r10.add(r13)
            int r12 = r12 + 1
            goto L_0x005e
        L_0x0070:
            int[] r4 = kotlin.collections.CollectionsKt.toIntArray(r10)
            goto L_0x0076
        L_0x0075:
            r4 = 0
        L_0x0076:
            java.lang.String r10 = "key_replace_map_format"
            r9.put(r10, r4)
            java.lang.String r4 = "key_replace_source_hdr_info"
            r9.put(r4, r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r25)
            java.lang.String r10 = "key_replace_respond_parameter_color_space"
            r9.put(r10, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r4 = 0
            r14.<init>(r8, r9, r4)
            r4 = r15
            r0.j = r4
            r0.k = r1
            r1 = r17
            r0.l = r1
            r0.m = r2
            r0.n = r3
            r0.o = r5
            r0.p = r6
            r0.q = r7
            r1 = r25
            r0.r = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l0e.<init>(int, java.lang.Integer, int, int[], int[], android.graphics.ColorSpace[], android.graphics.Bitmap$Config[], java.util.Map, java.lang.Object, com.oplus.gallery.standard_lib.codec.drawable.HdrImageType, boolean):void");
    }
}
