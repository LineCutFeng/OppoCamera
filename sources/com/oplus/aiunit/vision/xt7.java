package com.oplus.aiunit.vision;

import java.util.function.Consumer;
import org.apache.commons.io.monitor.FileAlterationObserver;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class xt7 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((FileAlterationObserver) obj).checkAndNotify();
    }
}
