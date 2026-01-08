package com.oplus.aiunit.vision;

import java.io.Closeable;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class f4n implements IOConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3992a;
    public final /* synthetic */ Closeable b;

    public /* synthetic */ f4n(Closeable closeable, int i) {
        this.f3992a = i;
        this.b = closeable;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) {
        int i = this.f3992a;
        Closeable closeable = this.b;
        switch (i) {
            case 0:
                ((UncheckedBufferedReader) closeable).lambda$mark$1(((Integer) obj).intValue());
                return;
            default:
                ((UncheckedFilterWriter) closeable).lambda$write$8((String) obj);
                return;
        }
    }
}
