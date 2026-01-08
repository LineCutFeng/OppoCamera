package com.oplus.aiunit.vision;

import androidx.core.view.ViewCompat;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class u75 extends Lambda implements Function0<List<Integer>> {
    final /* synthetic */ DeToolkitColorPicker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u75(DeToolkitColorPicker deToolkitColorPicker) {
        super(0);
        this.this$0 = deToolkitColorPicker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<Integer> invoke() {
        List list;
        DeToolkitColorPicker deToolkitColorPicker = this.this$0;
        boolean z = DeToolkitColorPicker.E;
        String string = deToolkitColorPicker.getContext().getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0).getString("stable_colors", null);
        if (!(string == null || (list = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (String str : list2) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
            List<Integer> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return CollectionsKt.mutableListOf(-1228736, -100280, -868560, -13389755, -14710019, -6469633, Integer.valueOf((int) ViewCompat.MEASURED_STATE_MASK), -12105913, -1, 0);
    }
}
