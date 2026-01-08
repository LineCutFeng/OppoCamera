package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.Toast;
import com.oplus.supertext.ostatic.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class j50 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5751a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j50(int i, int i2, Object obj) {
        this.f5751a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.f5751a;
        int i3 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                m50 m50 = (m50) obj;
                Intrinsics.checkNotNullParameter(m50, "this$0");
                m50.j0(i3);
                return;
            default:
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                if (i3 == 99) {
                    i = R$string.send_success;
                } else {
                    i = R$string.send_failed;
                }
                Toast.makeText(context, i, 0).show();
                return;
        }
    }
}
