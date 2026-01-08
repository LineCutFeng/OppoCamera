package com.oplus.aiunit.vision;

import com.ai.slp.data.CompareParam;
import com.ai.slp.data.VectorData;
import java.io.Closeable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface hpa extends Closeable {

    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ int a(wan wan, VectorData vectorData, ArrayList arrayList, CompareParam compareParam, int i, int i2) {
            if ((i2 & 16) != 0) {
                i = -1;
            }
            return wan.F(vectorData, arrayList, compareParam, 0, i);
        }
    }

    int F(VectorData vectorData, ArrayList arrayList, CompareParam compareParam, int i, int i2);

    int Y2(long j, VectorData vectorData);

    int d(long j);

    void flush();

    int i1();

    boolean isOpen();

    int l8(long j, float[] fArr);

    boolean open();
}
