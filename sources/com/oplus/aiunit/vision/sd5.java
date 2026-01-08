package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.session.SessionResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class sd5 implements Bundleable.Creator, o35 {
    public static String a(StringBuilder sb, String str, char c, String str2) {
        sb.append(str);
        sb.append(c);
        sb.append(str2);
        return sb.toString();
    }

    public static void b(String str, String str2, String str3, String str4, Object[] objArr, String str5) {
        Intrinsics.checkParameterIsNotNull(str, str2);
        Intrinsics.checkParameterIsNotNull(str3, str4);
        Intrinsics.checkParameterIsNotNull(objArr, str5);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return SessionResult.fromBundle(bundle);
    }

    @Override // com.oplus.aiunit.vision.o35
    public void onResult(int i) {
        nu0.e.b.i.h = true;
    }
}
