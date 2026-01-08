package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DetectData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitDetectDataHandler.kt */
/* loaded from: classes9.dex */
public final class ii extends dg5 {
    public final Function0<Boolean> c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ii(String str, String str2) {
        super(str, str2);
        gi giVar = gi.INSTANCE;
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "detectName");
        Intrinsics.checkNotNullParameter(giVar, "localConfig");
        this.c = giVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.m7a, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.yp4
    public final void a(m7a m7a, DetectData detectData) {
        boolean z;
        DetectData detectData2 = detectData;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(detectData2, "data");
        boolean booleanValue = this.c.invoke().booleanValue();
        if (!detectData2.isSupport() || !booleanValue) {
            z = false;
        } else {
            z = true;
        }
        kg8.i("AIUnitSupportConfig", new hi(this, z, detectData2, booleanValue), 2);
        m7a.w2(this.f3256a, z);
    }
}
