package com.oplus.tblplayer.render;

import androidx.annotation.NonNull;
import com.oplus.tbl.exoplayer2.metadata.Metadata;
import com.oplus.tbl.exoplayer2.metadata.MetadataOutput;

/* loaded from: classes8.dex */
public interface IMetadataOutput extends MetadataOutput {
    @Override // com.oplus.tbl.exoplayer2.metadata.MetadataOutput
    void onMetadata(@NonNull Metadata metadata);

    void onMetadataReset();
}
