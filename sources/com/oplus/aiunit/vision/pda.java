package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* compiled from: IModuleAccessAbility.kt */
/* loaded from: classes9.dex */
public interface pda extends AutoCloseable {

    /* compiled from: IModuleAccessAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ void b(pda pda, String str, boolean z, boolean z2, Function1 function1, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            pda.K0(str, z, z2, function1);
        }
    }

    Boolean K0(String str, boolean z, boolean z2, Function1<? super Bundle, Bundle> function1);

    void K7(String str);

    Bundle c3(String str, Bundle bundle, boolean z);

    void k2(String str);
}
