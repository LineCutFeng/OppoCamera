package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;
import com.oplus.interconnect.share.ShareAgentEvent;

/* loaded from: classes11.dex */
public interface ShareAgentEventOrBuilder extends MessageLiteOrBuilder {
    InternalShareAgentClient getClient();

    ShareAgentEvent.EventType getType();

    int getTypeValue();

    boolean hasClient();
}
