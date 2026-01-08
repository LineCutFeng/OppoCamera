package com.google.crypto.tink.shaded.protobuf;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public interface MessageInfoFactory {
    boolean isSupported(Class<?> cls);

    MessageInfo messageInfoFor(Class<?> cls);
}
