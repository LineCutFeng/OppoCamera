package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IPluginFileMetadataAccessor {
    @Nullable
    Map<String, Object> getMetadata(@NonNull String str, @NonNull FileMetadataType fileMetadataType);

    @Nullable
    byte[] getMetadataBytes(@NonNull String str, @NonNull FileMetadataType fileMetadataType);

    @Nullable
    Object getMetadataObj(@NonNull String str, @NonNull FileMetadataType fileMetadataType);
}
