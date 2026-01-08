package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface ResumeShareParamsOrBuilder extends MessageLiteOrBuilder {
    InternalShareAgentClient getClient();

    InternalSharedData getData();

    boolean hasClient();

    boolean hasData();
}
