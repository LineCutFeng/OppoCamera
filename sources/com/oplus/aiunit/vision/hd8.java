package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.dd8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionSwitcherConfig.kt */
/* loaded from: classes8.dex */
public final class hd8 {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f5027a = new ArrayList();

    @JvmStatic
    public static final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "funcId");
        if (TextUtils.isEmpty(str)) {
            kg8.o("FunctionSwitcherConfig", "functionEnable, funcId is empty", null);
            return false;
        }
        Iterator it = f5027a.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, ((dd8.a) it.next()).a())) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str, boolean z) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
    }
}
