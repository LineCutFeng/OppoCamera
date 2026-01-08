package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Size;
import android.util.SparseArray;
import androidx.collection.ArrayMapKt;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.aibesttake.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeRecord\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,2043:1\n1855#2:2044\n1856#2:2048\n344#3,3:2045\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeRecord\n*L\n1989#1:2044\n1989#1:2048\n1996#1:2045,3\n*E\n"})
/* loaded from: classes10.dex */
public final class l4 extends ald {
    public final ArrayList i = new ArrayList();
    public final SparseArray<float[]> j = new SparseArray<>();
    public boolean k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l4() {
        super(ArrayMapKt.arrayMapOf(TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, Const.CMD_BEST_TAKE_REPLACE)), AvEffect.d.b);
        Intrinsics.checkNotNullParameter(Const.CMD_BEST_TAKE_REPLACE, "command");
        AvEffect.d.f14098a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.a(list));
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y15 y15 = (y15) it.next();
            Bitmap e = p1.e(y15);
            if (e == null) {
                e = p1.f(y15);
            }
            if (e != null) {
                kg8.c("AIBestTakeRecord", 3, new k4(e, y15));
                Object obj = d().get(Const.PARAM_KEY_ORIGIN_IMAGE_WIDTH);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj).intValue();
                Object obj2 = d().get(Const.PARAM_KEY_ORIGIN_IMAGE_HEIGHT);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                RectF b = z15.b(y15, new Size(intValue, ((Integer) obj2).intValue()));
                Rect rect = new Rect();
                b.roundOut(rect);
                Intrinsics.checkNotNullParameter(rect, "rect");
                float f = (float) rect.left;
                float f2 = (float) rect.right;
                float f3 = (float) rect.top;
                float f4 = (float) rect.bottom;
                float[] fArr = {f, f3, f2, f3, f, f4, f2, f4, rect.exactCenterX(), rect.exactCenterY()};
                float[] fArr2 = new float[10];
                new Matrix().mapPoints(fArr2, fArr);
                SparseArray<float[]> sparseArray = this.j;
                float[] fArr3 = sparseArray.get(Arrays.hashCode(fArr2));
                if (fArr3 != null) {
                    fArr2 = fArr3;
                } else {
                    sparseArray.put(Arrays.hashCode(fArr2), fArr2);
                }
                arrayList2.add(new Pair(e, fArr2));
            }
        }
        linkedHashMap.put(Const.PARAM_KEY_BEST_TAKE_FACES, CollectionsKt.toList(arrayList2));
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
    }

    public final void o(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        d().put(str, obj);
    }
}
