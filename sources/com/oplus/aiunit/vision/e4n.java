package com.oplus.aiunit.vision;

import java.io.Closeable;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4n implements IORunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3543a;
    public final /* synthetic */ Closeable b;

    public /* synthetic */ e4n(Closeable closeable, int i) {
        this.f3543a = i;
        this.b = closeable;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() {
        int i = this.f3543a;
        Closeable closeable = this.b;
        switch (i) {
            case 0:
                ((UncheckedBufferedReader) closeable).lambda$reset$8();
                return;
            default:
                ((UncheckedFilterWriter) closeable).lambda$close$3();
                return;
        }
    }
}
