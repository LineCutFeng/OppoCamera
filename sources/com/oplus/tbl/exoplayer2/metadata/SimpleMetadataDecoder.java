package com.oplus.tbl.exoplayer2.metadata;

import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    @Override // com.oplus.tbl.exoplayer2.metadata.MetadataDecoder
    @Nullable
    public final Metadata decode(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(metadataInputBuffer.data);
        Assertions.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (metadataInputBuffer.isDecodeOnly()) {
            return null;
        }
        return decode(metadataInputBuffer, byteBuffer);
    }

    @Nullable
    public abstract Metadata decode(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);
}
