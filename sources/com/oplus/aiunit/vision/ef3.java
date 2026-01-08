package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.supertext.core.view.InvokeTextView;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ef3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3656a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ef3(int i, Object obj, Object obj2) {
        this.f3656a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3656a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$metaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "recoveryMetaData debug on RECOVERY_SKIP", null);
                bVar.a(CollectionsKt.emptyList(), false, 0, 0);
                jnl.a(new lnl(true, 0));
                return;
            default:
                InvokeTextView invokeTextView = (InvokeTextView) obj2;
                int i2 = InvokeTextView.v;
                Intrinsics.checkNotNullParameter(invokeTextView, "this$0");
                c0c.c("InvokeTextView", "secondClick");
                invokeTextView.onTouchEvent((MotionEvent) obj);
                return;
        }
    }
}
