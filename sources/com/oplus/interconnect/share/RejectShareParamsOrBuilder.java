package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface RejectShareParamsOrBuilder extends MessageLiteOrBuilder {
    InternalShareAgentClient getClient();

    int getCode();

    String getReason();

    ByteString getReasonBytes();

    boolean hasClient();
}
