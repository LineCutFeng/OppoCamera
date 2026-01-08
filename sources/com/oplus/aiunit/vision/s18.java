package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVMKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1379:1\n1855#2,2:1380\n1855#2:1382\n1856#2:1384\n350#2,7:1385\n1#3:1383\n*S KotlinDebug\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVMKt\n*L\n1000#1:1380,2\n1012#1:1382\n1012#1:1384\n1070#1:1385,7\n*E\n"})
/* loaded from: classes10.dex */
public final class s18 {
    public static final c08 a(yde yde) {
        String str;
        String str2;
        Float f;
        Float f2;
        Float f3;
        Rect[] rectArr;
        Intrinsics.checkNotNullParameter(yde, "<this>");
        String valueOf = String.valueOf(yde.d().get(Constants.GLOBAL_KEY_EXECUTE_COMMAND));
        Iterator<T> it = xy7.f12325a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), valueOf)) {
                str = (String) entry.getKey();
                continue;
            } else {
                str = null;
                continue;
            }
            if (str != null) {
                break;
            }
        }
        if (str == null) {
            str2 = valueOf;
        } else {
            str2 = str;
        }
        Object obj = yde.d().get(str2);
        if (obj == null) {
            obj = Float.valueOf(1.0f);
        }
        float floatValue = ((Number) obj).floatValue();
        int i = yde.d().get(Const.SOFT_LIGHT_TYPE);
        if (i == null) {
            i = -1;
        }
        int intValue = ((Number) i).intValue();
        Object obj2 = yde.d().get(Const.COLOR_TEMPERATURE);
        if (obj2 instanceof Float) {
            f = (Float) obj2;
        } else {
            f = null;
        }
        Object obj3 = yde.d().get(Const.LUX_INDEX);
        if (obj3 instanceof Float) {
            f2 = (Float) obj3;
        } else {
            f2 = null;
        }
        Object obj4 = yde.d().get(Const.FILTER_SATURATION);
        if (obj4 instanceof Float) {
            f3 = (Float) obj4;
        } else {
            f3 = null;
        }
        Object obj5 = yde.d().get(Const.FACE_LIST);
        if (obj5 instanceof Rect[]) {
            rectArr = (Rect[]) obj5;
        } else {
            rectArr = null;
        }
        return new c08(valueOf, str2, floatValue, (String) null, 0.0f, intValue, false, f, f2, f3, rectArr, (hz1) null, 4312);
    }

    public static final gz7 b(float f, float f2) {
        float f3 = (f + f2) / 2.0f;
        int i = (int) (f2 * 100.0f);
        return new gz7(f, f2, f3, f2, (int) (f * 100.0f), i, (int) (100.0f * f3), i);
    }

    public static final sl6 c(int i, String str) {
        return new sl6(0, true, true, false, 0, str, 0, -1, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, i, null, null, 14679553, null);
    }
}
