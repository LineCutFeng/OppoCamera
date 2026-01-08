package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class a3d extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isModelReady;
    final /* synthetic */ boolean $isRemoteHasNewVersion;
    final /* synthetic */ boolean $needDownload;
    final /* synthetic */ b3d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a3d(boolean z, boolean z2, boolean z3, b3d b3d) {
        super(0);
        this.$needDownload = z;
        this.$isRemoteHasNewVersion = z2;
        this.$isModelReady = z3;
        this.this$0 = b3d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkIfNeedLoadRemoteModel, needDownload=" + this.$needDownload + ", isRemoteVersionNew=" + this.$isRemoteHasNewVersion + ", isModelReady=" + this.$isModelReady + ", remoteVersion=" + this.this$0.n() + ", currentVersion=" + this.this$0.k();
    }
}
