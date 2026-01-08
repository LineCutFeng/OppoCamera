package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IBaseBRComponent.kt */
/* loaded from: classes9.dex */
public interface i4a {

    /* compiled from: IBaseBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static aj1 a() {
            return new aj1(0, 1);
        }

        public static aj1 b(String str, AbstractPlugin abstractPlugin) {
            Intrinsics.checkNotNullParameter(str, "rootPath");
            Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
            return new aj1(0, 1);
        }
    }

    String a(Context context, AbstractPlugin abstractPlugin, String str);

    String b(Context context, AbstractPlugin abstractPlugin, String str);

    aj1 c(AbstractPlugin abstractPlugin, String str);

    aj1 d();

    void onCancel();
}
