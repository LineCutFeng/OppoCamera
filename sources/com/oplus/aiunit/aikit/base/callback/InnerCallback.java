package com.oplus.aiunit.aikit.base.callback;

import com.oplus.aiunit.core.FramePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface InnerCallback extends BaseCallback {

    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static void onDispatch(InnerCallback innerCallback, String str, String str2, FramePackage framePackage) {
            Intrinsics.checkNotNullParameter(str2, "callbackType");
        }
    }

    void onDispatch(String str, String str2, FramePackage framePackage);
}
