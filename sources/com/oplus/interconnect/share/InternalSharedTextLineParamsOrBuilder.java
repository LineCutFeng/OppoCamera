package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface InternalSharedTextLineParamsOrBuilder extends MessageLiteOrBuilder {
    String getAlignment();

    ByteString getAlignmentBytes();

    String getContent();

    ByteString getContentBytes();

    InternalThumbnailParams getIcon();

    String getLineType();

    ByteString getLineTypeBytes();

    boolean hasIcon();
}
