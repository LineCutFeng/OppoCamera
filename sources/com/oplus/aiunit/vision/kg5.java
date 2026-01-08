package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DetectData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitDetectDataHandler.kt */
/* loaded from: classes9.dex */
public final class kg5 extends dg5 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kg5(String str, String str2) {
        super(str, str2);
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "detectName");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.m7a, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.yp4
    public final void a(m7a m7a, DetectData detectData) {
        boolean z;
        DetectData detectData2 = detectData;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(detectData2, "data");
        if (bi8.f2380a) {
            z = ((Boolean) ci8.J2.getValue()).booleanValue();
        } else {
            z = false;
        }
        String str = this.f3256a;
        if (z) {
            int j = fo7.j("debug.aiunit.state." + str, 0);
            StringBuilder b = xr4.b("[write] config:", str, ", state from debug:", j, ", origin state is ");
            b.append(detectData2.getState());
            b.append(", ");
            kg8.e("DetectStateConfig", b.toString(), null);
            m7a.z1(j, str);
            return;
        }
        StringBuilder a2 = yxh.a("[write] config:", str, ", state:");
        a2.append(detectData2.getState());
        kg8.e("DetectStateConfig", a2.toString(), null);
        m7a.z1(detectData2.getState(), str);
    }
}
