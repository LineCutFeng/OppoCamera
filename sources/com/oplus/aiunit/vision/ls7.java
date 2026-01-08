package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureGetter.kt */
/* loaded from: classes9.dex */
public final class ls7 {

    /* renamed from: a  reason: collision with root package name */
    public final h7a f6896a;
    public final haa b;
    public final iaa c;
    public final iaa d;
    public final String e;

    public ls7(Context context, m7a m7a, haa haa, amb amb, iaa iaa, int i) {
        haa = (i & 4) != 0 ? null : haa;
        amb = (i & 8) != 0 ? null : amb;
        iaa = (i & 16) != 0 ? null : iaa;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        this.f6896a = m7a;
        this.b = haa;
        this.c = amb;
        this.d = iaa;
        this.e = null;
    }

    public static boolean a(ls7 ls7) {
        boolean z;
        Boolean bool;
        Boolean bool2;
        iaa iaa = ls7.d;
        haa haa = ls7.b;
        if (haa != null) {
            boolean check = haa.check();
            if (ms7.f7314a) {
                kg8.e("FeatureGetter", "feature " + hma.l(String.valueOf(iaa)) + " basic condition state:" + check, null);
            }
            if (!check) {
                return false;
            }
        }
        boolean z2 = true;
        if (iaa == null || (bool2 = iaa.get()) == null) {
            z = true;
        } else {
            z = bool2.booleanValue();
        }
        boolean z3 = ms7.f7314a;
        if (z3) {
            kg8.e("FeatureGetter", "feature " + hma.l(String.valueOf(iaa)) + " os state:" + z, null);
        }
        if (!z) {
            return false;
        }
        iaa iaa2 = ls7.c;
        if (iaa2 != null) {
            bool = iaa2.get();
        } else {
            bool = null;
        }
        if (z3) {
            kg8.e("FeatureGetter", "feature " + hma.l(String.valueOf(iaa)) + " cloud state:" + bool, null);
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = ls7.e;
        if (str != null) {
            Boolean l6 = ls7.f6896a.l6(str, false);
            if (l6 != null) {
                z2 = l6.booleanValue();
            }
            if (z3) {
                kg8.e("FeatureGetter", "feature " + hma.l(String.valueOf(iaa)) + " local state:" + z2, null);
            }
        }
        return z2;
    }
}
