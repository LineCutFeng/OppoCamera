package com.google.protobuf;

/* access modifiers changed from: package-private */
@CheckReturnValue
/* loaded from: classes6.dex */
public interface MessageInfoFactory {
    boolean isSupported(Class<?> cls);

    MessageInfo messageInfoFor(Class<?> cls);
}
