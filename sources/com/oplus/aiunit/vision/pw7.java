package com.oplus.aiunit.vision;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw7 implements IOConsumer {
    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        FileUtils.forceDelete((File) obj);
    }
}
