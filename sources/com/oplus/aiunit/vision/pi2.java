package com.oplus.aiunit.vision;

import androidx.annotation.RequiresApi;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.UniformValue;
import com.oplus.vfxsdk.common.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COEAnimatorTool.kt */
@RequiresApi(33)
@SourceDebugExtension({"SMAP\nCOEAnimatorTool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEAnimatorTool.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/COEAnimatorTool\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,93:1\n215#2,2:94\n13309#3:96\n13309#3:97\n11115#3:98\n11450#3,3:99\n13310#3:104\n13310#3:105\n37#4,2:102\n*S KotlinDebug\n*F\n+ 1 COEAnimatorTool.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/COEAnimatorTool\n*L\n75#1:94,2\n83#1:96\n84#1:97\n86#1:98\n86#1:99,3\n84#1:104\n83#1:105\n86#1:102,2\n*E\n"})
/* loaded from: classes10.dex */
public final class pi2 {
    public static void a(e eVar, String str, float... fArr) {
        HashMap<String, PassParams[]> allTrigers;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "value");
        if (!(eVar == null || (allTrigers = eVar.getAllTrigers()) == null)) {
            for (Map.Entry<String, PassParams[]> entry : allTrigers.entrySet()) {
                entry.getValue();
                float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                PassParams[] triger = eVar.getTriger(entry.getKey());
                if (triger != null) {
                    int length = triger.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            UniformValue[] uniformPrams = triger[i].getUniformPrams();
                            for (UniformValue uniformValue : uniformPrams) {
                                if (Intrinsics.areEqual(uniformValue.getName(), str)) {
                                    ArrayList arrayList = new ArrayList(copyOf.length);
                                    for (float f : copyOf) {
                                        arrayList.add(Float.valueOf(f));
                                    }
                                    uniformValue.setValues(arrayList.toArray(new Object[0]));
                                }
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }
}
