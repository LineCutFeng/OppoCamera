package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfoCreator.kt */
/* loaded from: classes9.dex */
public final class qnl extends Lambda implements Function0<String> {
    final /* synthetic */ int $downloadResult;
    final /* synthetic */ boolean $hasDownloading;
    final /* synthetic */ boolean $hasUploading;
    final /* synthetic */ p6n $info;
    final /* synthetic */ boolean $isDownloadOrigin;
    final /* synthetic */ int $metaDataSyncState;
    final /* synthetic */ boolean $showDownloading;
    final /* synthetic */ boolean $showUploading;
    final /* synthetic */ int $uploadResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qnl(int i, int i2, int i3, p6n p6n, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(0);
        this.$metaDataSyncState = i;
        this.$uploadResult = i2;
        this.$downloadResult = i3;
        this.$info = p6n;
        this.$showUploading = z;
        this.$showDownloading = z2;
        this.$hasUploading = z3;
        this.$hasDownloading = z4;
        this.$isDownloadOrigin = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createSyncStateInfo, metaDataSyncState:" + this.$metaDataSyncState + ", uploadResult:" + this.$uploadResult + ", downloadResult:" + this.$downloadResult + ", isUploading:" + this.$info.c + ", isDownloading:" + this.$info.d + ", showUploading:" + this.$showUploading + ", showDownloading:" + this.$showDownloading + ", hasUploading:" + this.$hasUploading + ", hasDownloading:" + this.$hasDownloading + ", isDownloadOrigin:" + this.$isDownloadOrigin;
    }
}
