package com.oplus.aiunit.vision;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class kpc implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6418a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ kpc(Object obj, Serializable serializable, int i) {
        this.f6418a = i;
        this.b = obj;
        this.c = serializable;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f6418a;
        Serializable serializable = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                mpc mpc = (mpc) obj2;
                ArrayList arrayList = (ArrayList) serializable;
                Long l = (Long) obj;
                mpc.getClass();
                if (l.longValue() >= mpc.c && l.longValue() <= mpc.d) {
                    arrayList.add(l);
                    return;
                }
                return;
            default:
                FileAlterationObserver.lambda$fireOnChange$2((FileEntry) obj2, (File) serializable, (FileAlterationListener) obj);
                return;
        }
    }
}
