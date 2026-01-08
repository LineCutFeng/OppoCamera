package com.oplus.aiunit.vision;

import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class xfa implements IOConsumer {
    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        IOUtils.close((Closeable) obj);
    }
}
