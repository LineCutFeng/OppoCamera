package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: IWatermarkStyleLoader.kt */
/* loaded from: classes9.dex */
public interface hqa {

    /* compiled from: IWatermarkStyleLoader.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ Pair a(hqa hqa, szn szn, boolean z, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            return hqa.a(szn, z, false);
        }
    }

    Pair<WatermarkMasterStyle, iqa> a(szn szn, boolean z, boolean z2);

    void b(boolean z, g.b0 b0Var);

    void c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Function1 function1);

    void d(szn szn, boolean z, Function2 function2, boolean z2);

    LinkedHashMap e(boolean z);
}
