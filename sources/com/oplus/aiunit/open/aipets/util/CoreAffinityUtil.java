package com.oplus.aiunit.open.aipets.util;

import android.os.Process;
import java.util.BitSet;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@SourceDebugExtension({"SMAP\nCoreAffinityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreAffinityUtil.kt\ncom/oplus/aiunit/open/aipets/util/CoreAffinityUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1855#2,2:59\n*S KotlinDebug\n*F\n+ 1 CoreAffinityUtil.kt\ncom/oplus/aiunit/open/aipets/util/CoreAffinityUtil\n*L\n48#1:59,2\n*E\n"})
/* loaded from: classes7.dex */
public final class CoreAffinityUtil {
    private static final int ALL_CORES_MASK = 255;
    private static final int E_CORES_MASK = 15;
    public static final CoreAffinityUtil INSTANCE = new CoreAffinityUtil();
    private static final int P_CORES_MASK = 224;

    private CoreAffinityUtil() {
    }

    public final void bindCores(boolean z, boolean z2) {
        if (z && !z2) {
            bindECores();
        } else if (z || !z2) {
            unbindCores();
        } else {
            bindPCores();
        }
    }

    public final void bindECores() {
        setThreadAffinity(getThisTid(), 15);
    }

    public final void bindPCores() {
        setThreadAffinity(getThisTid(), 224);
    }

    public final int getCpuCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    public final int getThisTid() {
        return Process.myTid();
    }

    public final void setThreadAffinity(int i, int i2) {
        BitSet bitSet = new BitSet(getCpuCount());
        Iterator<Integer> it = RangesKt.until(0, INSTANCE.getCpuCount()).iterator();
        while (true) {
            boolean z = true;
            if (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (((1 << nextInt) & i2) == 0) {
                    z = false;
                }
                bitSet.set(nextInt, z);
            } else {
                Class.forName("android.os.Process").getMethod("setThreadAffinity", Integer.TYPE, byte[].class).invoke(null, Integer.valueOf(i), bitSet.toByteArray());
                return;
            }
        }
    }

    public final void unbindCores() {
        setThreadAffinity(getThisTid(), 255);
    }
}
