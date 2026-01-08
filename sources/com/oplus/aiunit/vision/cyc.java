package com.oplus.aiunit.vision;

import com.coui.appcompat.bottomfloatingtoolbar.MenuViewAnimatorImpl;
import com.customer.feedback.sdk.activity.FeedbackActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cyc implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3044a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cyc(int i, Object obj, boolean z) {
        this.f3044a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3044a;
        boolean z = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((MenuViewAnimatorImpl) obj).lambda$updateAttachState$2(z);
                return;
            default:
                ((FeedbackActivity) ((veo) obj).f11214a).enableStatusBarPadding(z);
                return;
        }
    }
}
