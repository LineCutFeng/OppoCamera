package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.jvm.functions.Function1;

/* compiled from: IAiLightingOperator.kt */
/* loaded from: classes10.dex */
public interface t2a {

    /* compiled from: IAiLightingOperator.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static /* synthetic */ void a(t2a t2a, ald ald, OperatingType operatingType, r60 r60, int i) {
            boolean z;
            if ((i & 2) != 0) {
                operatingType = OperatingType.RECORD_AND_EFFECT;
            }
            if ((i & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i & 8) != 0) {
                r60 = null;
            }
            t2a.b(ald, operatingType, z, r60);
        }
    }

    void a(ald ald, boolean z);

    void b(ald ald, OperatingType operatingType, boolean z, Function1 function1);
}
