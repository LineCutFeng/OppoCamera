package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class nl {
    public static int a(int i, int i2, int i3, int i4) {
        return (i * i2) + i3 + i4;
    }

    public static int b(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static String c(Map map, StringBuilder sb) {
        sb.append(map.size());
        return sb.toString();
    }

    public static KotlinNothingValueException d() {
        FlowKt.noImpl();
        return new KotlinNothingValueException();
    }

    public static void e(RemoteException remoteException, StringBuilder sb, String str) {
        sb.append(remoteException.getMessage());
        LogUtil.e(str, sb.toString());
    }

    public static void f(String str, boolean z, String str2, Throwable th) {
        kg8.e(str2, str + z, th);
    }
}
