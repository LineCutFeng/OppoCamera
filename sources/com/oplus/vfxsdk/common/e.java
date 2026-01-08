package com.oplus.vfxsdk.common;

import com.oplus.aiunit.vision.d1;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: IAnimator.kt */
/* loaded from: classes4.dex */
public interface e {

    /* compiled from: IAnimator.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        public static /* synthetic */ void a(e eVar, String str, boolean z, d1.a aVar, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                aVar = null;
            }
            eVar.onTriger(str, z, aVar);
        }
    }

    HashMap<String, PassParams[]> getAllTrigers();

    a getAnimator();

    PassParams[] getTriger(String str);

    void onTriger(String str, boolean z, Function0<Unit> function0);
}
