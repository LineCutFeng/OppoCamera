package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.utils.reflect.MethodName;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;

/* compiled from: ViewNative.java */
/* loaded from: classes7.dex */
public final class lmn {

    /* compiled from: ViewNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        @MethodName(name = "isVisibleToUser", params = {})
        private static RefMethod<Boolean> isVisibleToUser;

        static {
            RefClass.load(a.class, View.class);
        }
    }

    @RequiresApi(api = 25)
    public static boolean a(@NonNull View view) {
        int i = kbn.f6254a;
        return ((Boolean) a.isVisibleToUser.call(view, new Object[0])).booleanValue();
    }
}
