package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackEntity.kt */
/* loaded from: classes9.dex */
public final class uml extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumBackupCount;
    final /* synthetic */ int $albumRecoveryCount;
    final /* synthetic */ int $downloadCompressCount;
    final /* synthetic */ int $downloadImageOriginCount;
    final /* synthetic */ int $downloadThumbCount;
    final /* synthetic */ int $downloadVideoOriginCount;
    final /* synthetic */ int $fileDataBackupCount;
    final /* synthetic */ int $fileDataRecoveryCount;
    final /* synthetic */ boolean $result;
    final /* synthetic */ int $uploadImageCount;
    final /* synthetic */ int $uploadVideoCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uml(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        super(0);
        this.$result = z;
        this.$fileDataRecoveryCount = i;
        this.$fileDataBackupCount = i2;
        this.$albumRecoveryCount = i3;
        this.$albumBackupCount = i4;
        this.$uploadImageCount = i5;
        this.$uploadVideoCount = i6;
        this.$downloadThumbCount = i7;
        this.$downloadCompressCount = i8;
        this.$downloadImageOriginCount = i9;
        this.$downloadVideoOriginCount = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isProcessData, result=" + this.$result + ", fileDataRecoveryCount=" + this.$fileDataRecoveryCount + ", fileDataBackupCount=" + this.$fileDataBackupCount + ", albumRecoveryCount=" + this.$albumRecoveryCount + ", albumBackupCount=" + this.$albumBackupCount + ", uploadImageCount=" + this.$uploadImageCount + ", uploadVideoCount=" + this.$uploadVideoCount + ", downloadThumbCount=" + this.$downloadThumbCount + ", downloadCompressCount=" + this.$downloadCompressCount + ", downloadImageOriginCount=" + this.$downloadImageOriginCount + ", downloadVideoOriginCount=" + this.$downloadVideoOriginCount;
    }
}
