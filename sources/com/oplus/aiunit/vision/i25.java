package com.oplus.aiunit.vision;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.IOFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class i25 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5324a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i25(Object obj, int i) {
        this.f5324a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f5324a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                List list = (List) obj2;
                int d = zhb.d((String) obj);
                if (d > 0) {
                    list.add(Integer.valueOf(d));
                    return;
                }
                return;
            case 1:
                ((IOException) obj2).addSuppressed((IOException) obj);
                return;
            default:
                ((AndFileFilter) obj2).addFileFilter((IOFileFilter) obj);
                return;
        }
    }
}
