package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d05 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3067a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d05(int i, Object obj, Object obj2) {
        this.f3067a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3067a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                Context context = (Context) obj;
                if (str != null) {
                    context.deleteSharedPreferences(str);
                    return;
                }
                return;
            default:
                w9d w9d = (w9d) obj2;
                HashMap hashMap = (HashMap) obj;
                Intrinsics.checkNotNullParameter(w9d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(w9d, "result_success", hashMap, null, false, 12);
                return;
        }
    }
}
