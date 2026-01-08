package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface InternalSharedRecordOrBuilder extends MessageLiteOrBuilder {
    String getContent();

    ByteString getContentBytes();

    ByteString getExtras();

    String getType();

    ByteString getTypeBytes();

    String getUri();

    ByteString getUriBytes();
}
