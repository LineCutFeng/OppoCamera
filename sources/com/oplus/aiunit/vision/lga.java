package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IOperatingStackOperator.kt */
/* loaded from: classes10.dex */
public interface lga {

    /* compiled from: IOperatingStackOperator.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static /* synthetic */ void a(lga lga, yde yde, OperatingType operatingType, boolean z, int i) {
            if ((i & 2) != 0) {
                operatingType = OperatingType.RECORD_AND_EFFECT;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            lga.a(yde, operatingType, z, null);
        }
    }

    void a(yde yde, OperatingType operatingType, boolean z, Function1<? super d4a, Unit> function1);

    void b(sy syVar, boolean z);

    void c(yde yde, boolean z);
}
