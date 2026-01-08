package com.oplus.aiunit.vision;

import java.util.BitSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: CPUCoreBindUtils.kt */
/* loaded from: classes9.dex */
public final class wm2 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f11757a = Runtime.getRuntime().availableProcessors();
    public static int b = -1;

    @JvmStatic
    public static final void a(int i) {
        Object obj;
        if (b != i) {
            qi8.d("bindBgCore");
            b = i;
            int i2 = f11757a;
            BitSet bitSet = new BitSet(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                if (((1 << i3) & 31) > 0) {
                    bitSet.set(i3);
                }
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Class.forName("android.os.Process").getMethod("setThreadAffinity", Integer.TYPE, byte[].class).invoke(null, Integer.valueOf(i), bitSet.toByteArray()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                jq.a("SZNP_setThreadAffinity error: ", r9, "CPUCoreBindUtils", null);
            }
            qi8.g();
        }
    }
}
