package com.heytap.cloudkit.libsync.metadata;

import java.io.File;
import java.util.List;

/* loaded from: classes6.dex */
public interface IGetBizMetaDataDbAgent {
    List<File> getAllDbFileList();

    int onCheckAllowToSync();
}
