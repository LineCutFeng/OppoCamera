package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public interface IPluginArgumentsAccessor extends IPluginFrameMetaAccessor, IPluginPipelineAccessor, IPluginFileMetadataAccessor {
    <T> T getArg(@NonNull String str, @Nullable T t);

    <T> void setImmediateArg(@NonNull String str, @NonNull T t);

    <T> void setStoreAbleArg(@NonNull String str, @NonNull T t);

    <T> void setTemporaryArg(@NonNull String str, @NonNull T t);
}
