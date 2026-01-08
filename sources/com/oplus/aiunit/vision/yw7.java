package com.oplus.aiunit.vision;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.input.ObservableInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw7 implements IOConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12744a;

    public /* synthetic */ yw7(int i) {
        this.f12744a = i;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        switch (this.f12744a) {
            case 0:
                FileUtils.forceDeleteOnExit((File) obj);
                return;
            case 1:
                IOConsumer.lambda$static$0(obj);
                return;
            default:
                ((ObservableInputStream.Observer) obj).closed();
                return;
        }
    }
}
