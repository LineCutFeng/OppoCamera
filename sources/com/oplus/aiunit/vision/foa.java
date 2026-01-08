package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.coa;

/* compiled from: ITaskManager.kt */
/* loaded from: classes8.dex */
public interface foa<T extends coa> {

    /* compiled from: ITaskManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static /* synthetic */ void a(qtl qtl, int i, ax1 ax1, int i2) {
            if ((i2 & 1) != 0) {
                i = -1;
            }
            if ((i2 & 2) != 0) {
                ax1 = null;
            }
            qtl.b(i, ax1);
        }
    }

    void a(int i, T t);

    void b(int i, T t);

    T c();

    boolean isEmpty();

    int size();
}
