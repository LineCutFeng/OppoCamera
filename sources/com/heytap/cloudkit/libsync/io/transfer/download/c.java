package com.heytap.cloudkit.libsync.io.transfer.download;

import com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil;
import java.io.File;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class c implements CloudDownloadCacheUtil.IDeleteDownloadCacheFile {
    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil.IDeleteDownloadCacheFile
    public final boolean isDelete(File file) {
        return CloudDownloadCacheUtil.lambda$deleteAllDownloadCacheFile$0(file);
    }
}
