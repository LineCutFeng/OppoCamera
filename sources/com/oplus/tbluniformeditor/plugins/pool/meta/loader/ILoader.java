package com.oplus.tbluniformeditor.plugins.pool.meta.loader;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.io.InputStream;

/* loaded from: classes3.dex */
public interface ILoader {
    @WorkerThread
    InputStream load(@NonNull String str);
}
