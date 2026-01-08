package com.oplus.gallery.frameextractor_lib;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MetadataExtractor.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/MetadataExtractor;", "Lcom/oplus/gallery/frameextractor_lib/IMetadataExtractor;", "retriever", "Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;", "(Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;)V", "extractMetadata", "", "keyCode", "", "mappingKeyCode", "Companion", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class MetadataExtractor implements IMetadataExtractor {
    public static final Companion Companion = new Companion(null);
    private static final int METADATA_KEY_CAPTURE_FRAMERATE = 4;
    private static final int METADATA_KEY_DURATION = 1;
    private static final int METADATA_KEY_VIDEO_FRAME_COUNT = 5;
    private static final int METADATA_KEY_VIDEO_HEIGHT = 3;
    private static final int METADATA_KEY_VIDEO_WIDTH = 2;
    private final IMediaMetadataRetriever retriever;

    /* compiled from: MetadataExtractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/MetadataExtractor$Companion;", "", "()V", "METADATA_KEY_CAPTURE_FRAMERATE", "", "METADATA_KEY_DURATION", "METADATA_KEY_VIDEO_FRAME_COUNT", "METADATA_KEY_VIDEO_HEIGHT", "METADATA_KEY_VIDEO_WIDTH", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MetadataExtractor(IMediaMetadataRetriever iMediaMetadataRetriever) {
        Intrinsics.checkNotNullParameter(iMediaMetadataRetriever, "retriever");
        this.retriever = iMediaMetadataRetriever;
    }

    private final int mappingKeyCode(int i) {
        if (i == 1) {
            return 9;
        }
        if (i == 2) {
            return 18;
        }
        if (i == 3) {
            return 19;
        }
        if (i == 4) {
            return 25;
        }
        if (i != 5) {
            return 9;
        }
        return 32;
    }

    @Override // com.oplus.gallery.frameextractor_lib.IMetadataExtractor
    public String extractMetadata(int i) {
        return this.retriever.extractMetadata(mappingKeyCode(i));
    }
}
