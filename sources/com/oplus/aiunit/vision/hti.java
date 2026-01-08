package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.empty.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RepairVM.kt */
@SourceDebugExtension({"SMAP\nRepairVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/repair/RepairRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,486:1\n22#2:487\n478#3,7:488\n*S KotlinDebug\n*F\n+ 1 RepairVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/repair/RepairRecord\n*L\n467#1:487\n478#1:488,7\n*E\n"})
/* loaded from: classes10.dex */
public final class hti extends ald {
    public final Bitmap i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public hti(android.graphics.Bitmap r5) {
        /*
            r4 = this;
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$d0 r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.d0.f14099a
            r0.getClass()
            java.lang.String r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.d0.b
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap
            r1.<init>()
            java.lang.String r2 = "global_key_execute_command"
            java.lang.String r3 = "cmd_pass_through"
            r1.put(r2, r3)
            java.lang.String r2 = "key_new_bitmap"
            r1.put(r2, r5)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r4.<init>(r1, r0)
            r4.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hti.<init>(android.graphics.Bitmap):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, Const.EMPTY_KEY_NEW_BITMAP)) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hti) && Intrinsics.areEqual(this.i, ((hti) obj).i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        d().clear();
        d().putAll((Map<? extends String, ? extends Object>) yde.d());
    }

    public final String toString() {
        return lg2.b(new StringBuilder("RepairRecord(bitmap="), this.i, ')');
    }
}
