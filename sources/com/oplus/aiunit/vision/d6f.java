package com.oplus.aiunit.vision;

import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.codec.language.bm.PhoneticEngine;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class d6f implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3128a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d6f(Object obj, int i) {
        this.f3128a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f3128a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhoneticEngine.lambda$encode$2((List) obj2, (String) obj);
                return;
            default:
                ((OrFileFilter) obj2).addFileFilter((IOFileFilter) obj);
                return;
        }
    }
}
