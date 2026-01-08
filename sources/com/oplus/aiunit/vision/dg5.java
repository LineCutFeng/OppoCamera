package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DetectData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitDetectDataHandler.kt */
/* loaded from: classes9.dex */
public abstract class dg5 implements yp4<DetectData> {

    /* renamed from: a  reason: collision with root package name */
    public final String f3256a;
    public final String b;

    public dg5(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "detectName");
        this.f3256a = str;
        this.b = str2;
    }

    @Override // com.oplus.aiunit.vision.yp4
    public final String getConfigName() {
        return this.f3256a;
    }
}
