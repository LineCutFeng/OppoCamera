package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import java.util.HashMap;

/* compiled from: IFragmentStack.kt */
/* loaded from: classes8.dex */
public interface uaa {

    /* compiled from: IFragmentStack.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static /* synthetic */ boolean b(uaa uaa, String str, int i, boolean z, boolean z2, int i2) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                z2 = true;
            }
            return uaa.p(i, z, str, z2);
        }
    }

    StackEntry c(int i);

    HashMap<String, l58> d();

    int j();

    StackEntry o(String str);

    boolean p(int i, boolean z, String str, boolean z2);

    void s(StackEntry stackEntry);

    boolean u(int i, String str);
}
