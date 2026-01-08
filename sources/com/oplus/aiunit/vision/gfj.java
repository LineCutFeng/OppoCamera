package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.SceneData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitSceneDataHandler.kt */
/* loaded from: classes9.dex */
public abstract class gfj implements yp4<SceneData> {

    /* renamed from: a  reason: collision with root package name */
    public final String f4565a;
    public final String b;

    public gfj(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "sceneName");
        this.f4565a = str;
        this.b = str2;
    }

    @Override // com.oplus.aiunit.vision.yp4
    public final String getConfigName() {
        return this.f4565a;
    }
}
