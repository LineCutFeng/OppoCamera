package com.oplus.vfxsdk.naive.coe.engine;

import com.oplus.vfxsdk.common.perf.Stat;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: NativePerf.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/engine/NativePerf;", "", "<init>", "()V", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class NativePerf {
    static {
        NativeObject.loadLibrary();
    }

    @JvmStatic
    public static final native void addStat(long j, String str, Stat stat);

    @JvmStatic
    public static final native void deserialize(ByteBuffer byteBuffer);

    @JvmStatic
    public static final native Stat getStat(long j, String str);

    @JvmStatic
    public static final native byte[] serialize();
}
