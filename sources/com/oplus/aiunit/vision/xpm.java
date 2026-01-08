package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.collection.ArrayMap;
import androidx.collection.ArrayMapKt;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformCpuRecord.kt */
@SourceDebugExtension({"SMAP\nTransformCpuRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformCpuRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformCpuRecord\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,66:1\n478#2,7:67\n*S KotlinDebug\n*F\n+ 1 TransformCpuRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformCpuRecord\n*L\n58#1:67,7\n*E\n"})
/* loaded from: classes10.dex */
public final class xpm extends ald {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xpm(RectF rectF, RectF rectF2, float[] fArr) {
        super(ArrayMapKt.arrayMapOf(TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "cmd_transform_draw"), TuplesKt.to("key_transform_matrix", fArr), TuplesKt.to("key_transform_clip_rect", rectF2), TuplesKt.to("key_transform_display_bounds", rectF), TuplesKt.to("should_cached_for_user", Boolean.FALSE)), AvEffect.i0.b);
        Intrinsics.checkNotNullParameter(fArr, "matrix");
        Intrinsics.checkNotNullParameter(rectF, "imageRect");
        Intrinsics.checkNotNullParameter(rectF2, "clipRect");
        AvEffect.i0.f14109a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, "key_transform_matrix") || Intrinsics.areEqual(key, "key_transform_clip_rect") || Intrinsics.areEqual(key, "key_transform_display_bounds") || Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND) || Intrinsics.areEqual(key, "should_cached_for_user")) {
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
}
