package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraConfigHandler.kt */
/* loaded from: classes9.dex */
public final class nx2 implements yp4<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final String f7821a = "camera_config_expiry";

    public nx2() {
        Intrinsics.checkNotNullParameter("camera_config_expiry", "configName");
    }

    @Override // com.oplus.aiunit.vision.yp4
    public final String getConfigName() {
        return this.f7821a;
    }
}
