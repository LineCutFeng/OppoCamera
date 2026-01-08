package com.oplus.aiunit.vision;

import com.oua.util.OUAFile;
import java.io.Closeable;
import java.util.function.Consumer;
import org.apache.commons.io.IOUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class fsd implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4265a;

    public /* synthetic */ fsd(int i) {
        this.f4265a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f4265a) {
            case 0:
                OUAFile.a((OUAFile.FileEntry) obj);
                return;
            default:
                IOUtils.closeQuietly((Closeable) obj);
                return;
        }
    }
}
