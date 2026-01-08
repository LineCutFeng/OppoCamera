package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.Const;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextureBlendRecord.kt */
@SourceDebugExtension({"SMAP\nTextureBlendRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextureBlendRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/TextureBlendRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,58:1\n22#2:59\n478#3,7:60\n*S KotlinDebug\n*F\n+ 1 TextureBlendRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/TextureBlendRecord\n*L\n37#1:59\n49#1:60,7\n*E\n"})
/* loaded from: classes10.dex */
public abstract class zyl extends ald {
    public final String i;
    public final int j;
    public final boolean k;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zyl(java.lang.String r3, int r4, boolean r5, java.lang.Float r6, int r7) {
        /*
            r2 = this;
            r0 = r7 & 4
            if (r0 == 0) goto L_0x0005
            r5 = 0
        L_0x0005:
            r7 = r7 & 8
            if (r7 == 0) goto L_0x000f
            r6 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
        L_0x000f:
            java.lang.String r7 = "cmd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            androidx.collection.ArrayMap r7 = new androidx.collection.ArrayMap
            r7.<init>()
            java.lang.String r0 = "global_key_execute_command"
            java.lang.String r1 = "cmd_texture_blend"
            r7.put(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = "key_overlay"
            r7.put(r1, r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "key_texture_blend_id"
            r7.put(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.lang.String r1 = "key_pre_multiply"
            r7.put(r1, r0)
            java.lang.String r0 = "key_mix_ratio"
            r7.put(r0, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r2.<init>(r7, r3)
            r2.i = r3
            r2.j = r4
            r2.k = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zyl.<init>(java.lang.String, int, boolean, java.lang.Float, int):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, Const.PARAM_KEY_OVERLAY) || Intrinsics.areEqual(key, "key_texture_blend_id") || Intrinsics.areEqual(key, Const.PARAM_KEY_PRE_MULTIPLY) || Intrinsics.areEqual(key, Const.PARAM_KEY_MIX_RATIO)) {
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
    public final boolean i() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append("(textureId=");
        sb.append(this.j);
        sb.append(", preMultiply=");
        return lg2.c(sb, this.k, ')');
    }
}
