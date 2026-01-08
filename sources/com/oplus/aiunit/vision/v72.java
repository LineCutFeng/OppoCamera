package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.blur.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurVM.kt */
@SourceDebugExtension({"SMAP\nBlurVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,495:1\n22#2:496\n478#3,7:497\n1855#4,2:504\n*S KotlinDebug\n*F\n+ 1 BlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurRecord\n*L\n448#1:496\n464#1:497,7\n477#1:504,2\n*E\n"})
/* loaded from: classes10.dex */
public final class v72 extends ald {
    public final int i;
    public final float j;
    public final PointF k;
    public final PointF l;
    public final List<PointF> m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v72(int r4, float r5, android.graphics.PointF r6, android.graphics.PointF r7, java.util.ArrayList r8, int r9) {
        /*
            r3 = this;
            r0 = r9 & 1
            if (r0 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r0 = r9 & 2
            if (r0 == 0) goto L_0x000a
            r5 = 0
        L_0x000a:
            r0 = r9 & 4
            if (r0 == 0) goto L_0x0013
            android.graphics.PointF r6 = new android.graphics.PointF
            r6.<init>()
        L_0x0013:
            r0 = r9 & 8
            if (r0 == 0) goto L_0x001c
            android.graphics.PointF r7 = new android.graphics.PointF
            r7.<init>()
        L_0x001c:
            r9 = r9 & 16
            if (r9 == 0) goto L_0x0024
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0024:
            java.lang.String r9 = "center"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r9)
            java.lang.String r9 = "ellipse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r9)
            java.lang.String r9 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$p r9 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.p.f14118a
            r9.getClass()
            java.lang.String r9 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.p.b
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            java.lang.String r1 = com.oplus.aiunit.vision.y11.e.a()
            java.lang.String r2 = "meicam_licence_file_path"
            r0.put(r2, r1)
            r1 = 1
            if (r4 != r1) goto L_0x004e
            java.lang.String r1 = "cmd_line"
            goto L_0x0050
        L_0x004e:
            java.lang.String r1 = "cmd_circle"
        L_0x0050:
            java.lang.String r2 = "global_key_execute_command"
            r0.put(r2, r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r5)
            java.lang.String r2 = "key_radius"
            r0.put(r2, r1)
            java.lang.String r1 = "key_center"
            r0.put(r1, r6)
            java.lang.String r1 = "key_ellipse"
            r0.put(r1, r7)
            java.lang.String r1 = "key_points"
            r0.put(r1, r8)
            r1 = 1106247680(0x41f00000, float:30.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "key_feather"
            r0.put(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r3.<init>(r0, r9)
            r3.i = r4
            r3.j = r5
            r3.k = r6
            r3.l = r7
            r3.m = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v72.<init>(int, float, android.graphics.PointF, android.graphics.PointF, java.util.ArrayList, int):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, "meicam_licence_file_path") || Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, Const.KEY_BLUR_TYPE_RADIUS) || Intrinsics.areEqual(key, Const.KEY_BLUR_CENTER) || Intrinsics.areEqual(key, Const.KEY_BLUR_ELLIPSE) || Intrinsics.areEqual(key, Const.KEY_BLUR_POINTS) || Intrinsics.areEqual(key, Const.KEY_BLUR_FEATHER)) {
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

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        d().clear();
        d().putAll((Map<? extends String, ? extends Object>) yde.d());
    }

    public final String toString() {
        String str;
        Iterator<T> it = this.m.iterator();
        String str2 = "(";
        while (it.hasNext()) {
            str2 = str2 + ((PointF) it.next()) + ", ";
        }
        String str3 = str2 + ')';
        StringBuilder sb = new StringBuilder("BlurRecord(cmd:");
        if (this.i == 1) {
            str = Const.CMD_BLUR_LINE;
        } else {
            str = Const.CMD_BLUR_CIRCLE;
        }
        sb.append(str);
        sb.append(", center:");
        sb.append(this.k);
        sb.append(", ellipse:");
        sb.append(this.l);
        sb.append(", progress:");
        sb.append(this.j);
        sb.append(", points:");
        sb.append(str3);
        sb.append(')');
        return sb.toString();
    }
}
