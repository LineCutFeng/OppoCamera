package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: DragHelper.kt */
/* loaded from: classes8.dex */
public final class yu5 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f12717a;
    public final /* synthetic */ Function1<List<fue>, Unit> b;
    public final /* synthetic */ List<fue> c;

    public yu5(FragmentActivity fragmentActivity, Function1 function1, List list) {
        this.f12717a = fragmentActivity;
        this.b = function1;
        this.c = list;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        StringBuilder sb = new StringBuilder("[onFinished] success: ");
        sb.append(z);
        sb.append(" errCode: ");
        sb.append(i);
        sb.append(" errMsg: ");
        zr2.e(sb, str, "DragHelper", null);
        if (z) {
            Activity activity = this.f12717a;
            if (activity.isFinishing() || activity.isDestroyed()) {
                kg8.K("DragHelper", "[onFinished] activity is invalid!", null);
                return;
            }
            Function1<List<fue>, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(this.c);
            }
        }
    }
}
