package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TrackFrame.kt */
@SourceDebugExtension({"SMAP\nTrackFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackFrame.kt\ncom/oplus/aiunit/vision/scan/TrackFrame\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public int f2164a;
    public int b;
    public int c;
    public int d;
    public int[] e;

    public static boolean a(int[] iArr, int[] iArr2) {
        if (!(iArr == null && iArr2 == null)) {
            if (iArr == null || iArr2 == null) {
                return false;
            }
            Intrinsics.checkNotNullParameter(iArr, "b1");
            Intrinsics.checkNotNullParameter(iArr2, "b2");
            if (iArr.length != iArr2.length) {
                AILog.e("ByteUtil", " size error");
                return false;
            }
            int length = iArr2.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                double d = (double) ((((float) iArr[i2]) * 1.0f) / ((float) iArr2[i2]));
                if (0.9d <= d && d <= 1.1d) {
                    i++;
                }
            }
            if (((double) ((((float) i) * 1.0f) / (((float) iArr.length) * 1.0f))) <= 0.7d) {
                return false;
            }
        }
        return true;
    }
}
