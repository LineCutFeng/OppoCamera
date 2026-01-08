package com.google.protobuf;

/* access modifiers changed from: package-private */
@CheckReturnValue
/* loaded from: classes6.dex */
public interface MessageInfo {
    MessageLite getDefaultInstance();

    ProtoSyntax getSyntax();

    boolean isMessageSetWireFormat();
}
