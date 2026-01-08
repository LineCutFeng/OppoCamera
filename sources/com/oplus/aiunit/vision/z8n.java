package com.oplus.aiunit.vision;

import android.os.UserHandle;
import androidx.annotation.RequiresApi;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;
import com.oplus.utils.reflect.RefObject;

/* compiled from: UserHandleNative.java */
/* loaded from: classes7.dex */
public final class z8n {

    /* compiled from: UserHandleNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        private static RefObject<UserHandle> OWNER;
        private static RefObject<UserHandle> SYSTEM;
        private static RefMethod<Integer> getIdentifier;
        private static RefMethod<Integer> myUserId;

        static {
            RefClass.load(a.class, UserHandle.class);
        }
    }

    static {
        int i = kbn.f6254a;
        UserHandle userHandle = (UserHandle) a.SYSTEM.get(null);
        UserHandle userHandle2 = (UserHandle) a.OWNER.get(null);
        UserHandle userHandle3 = UserHandle.CURRENT;
    }

    @RequiresApi(api = 21)
    public static int a() {
        int i = kbn.f6254a;
        return ((Integer) a.myUserId.call(null, new Object[0])).intValue();
    }
}
