package com.oplus.aiunit.vision;

import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes6.dex */
public final class q7i {

    /* renamed from: a  reason: collision with root package name */
    public final BufferedSink f8841a;

    public q7i(BufferedSink bufferedSink) {
        this.f8841a = bufferedSink;
    }

    public static int a(int i) {
        if ((i & -128) == 0) {
            return 1;
        }
        if ((i & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i) == 0) {
            return 3;
        }
        if ((i & -268435456) == 0) {
            return 4;
        }
        return 5;
    }

    public static int b(long j) {
        if ((-128 & j) == 0) {
            return 1;
        }
        if ((-16384 & j) == 0) {
            return 2;
        }
        if ((-2097152 & j) == 0) {
            return 3;
        }
        if ((-268435456 & j) == 0) {
            return 4;
        }
        if ((-34359738368L & j) == 0) {
            return 5;
        }
        if ((-4398046511104L & j) == 0) {
            return 6;
        }
        if ((-562949953421312L & j) == 0) {
            return 7;
        }
        if ((-72057594037927936L & j) == 0) {
            return 8;
        }
        if ((j & Long.MIN_VALUE) == 0) {
            return 9;
        }
        return 10;
    }

    public final void c(ByteString byteString) {
        this.f8841a.write(byteString);
    }

    public final void d(int i) {
        while (true) {
            int i2 = i & -128;
            BufferedSink bufferedSink = this.f8841a;
            if (i2 != 0) {
                bufferedSink.writeByte((i & 127) | 128);
                i >>>= 7;
            } else {
                bufferedSink.writeByte(i);
                return;
            }
        }
    }

    public final void e(long j) {
        while (true) {
            int i = ((-128 & j) > 0 ? 1 : ((-128 & j) == 0 ? 0 : -1));
            BufferedSink bufferedSink = this.f8841a;
            if (i != 0) {
                bufferedSink.writeByte((((int) j) & 127) | 128);
                j >>>= 7;
            } else {
                bufferedSink.writeByte((int) j);
                return;
            }
        }
    }
}
