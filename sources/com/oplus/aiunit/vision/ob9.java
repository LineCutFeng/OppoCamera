package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoEntranceHelper.kt */
/* loaded from: classes8.dex */
public final class ob9 extends sve {
    public final Context d;
    public rb7 e;
    public final jb9 f = new jb9(this);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ob9(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.d = fragmentActivity;
    }
}
