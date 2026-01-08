package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.photoframe.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BorderVM.kt */
@SourceDebugExtension({"SMAP\nBorderVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/BorderRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,282:1\n22#2:283\n478#3,7:284\n*S KotlinDebug\n*F\n+ 1 BorderVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/BorderRecord\n*L\n268#1:283\n278#1:284,7\n*E\n"})
/* loaded from: classes10.dex */
public final class k92 extends ald {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k92(int r5) {
        /*
            r4 = this;
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$q r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.q.f14119a
            r0.getClass()
            java.lang.String r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.q.b
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap
            r1.<init>()
            java.lang.String r2 = "global_key_execute_command"
            java.lang.String r3 = "cmd_getframe"
            r1.put(r2, r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r2 = "key_padding_height"
            r1.put(r2, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r4.<init>(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k92.<init>(int):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, Const.KEY_PADDING_HEIGHT)) {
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
}
