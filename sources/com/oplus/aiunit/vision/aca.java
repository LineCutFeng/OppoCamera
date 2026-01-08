package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: IIPCAbility.kt */
/* loaded from: classes9.dex */
public interface aca extends AutoCloseable {

    /* compiled from: IIPCAbility.kt */
    /* loaded from: classes9.dex */
    public interface a extends AutoCloseable {

        /* compiled from: IIPCAbility.kt */
        /* renamed from: com.oplus.aiunit.vision.aca$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0088a {

            /* renamed from: a  reason: collision with root package name */
            public final int f1863a = 1;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0088a) && this.f1863a == ((C0088a) obj).f1863a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f1863a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("CameraResult(value="), this.f1863a, ')');
            }
        }

        void A7(Context context);

        void C2(Context context, boolean z);

        void G2(String str, int i, Context context, int i2, long j);

        void K4(Context context, int i, long j, boolean z, ArrayList arrayList, long j2);

        void K5(Application application);

        void N6(Application application);

        void T4(Context context);

        Rect W5(Context context);

        C0088a X2(Context context, ArrayList arrayList, int i);

        void Z2(Context context, int i, ArrayList<Integer> arrayList);

        void e7(Context context, Bundle bundle);

        void o7(Context context, int i, boolean z, ArrayList<Integer> arrayList, boolean z2, long j);

        void q7(Context context, int i, int i2);

        void q8(Context context, int i, int i2);

        void v0(Context context, int i, long j);

        void v2(Context context, Rect rect);
    }

    a J0();
}
