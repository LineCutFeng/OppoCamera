package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.basebiz.R$string;

/* compiled from: WhiteScreenLoadingHelper.java */
/* loaded from: classes8.dex */
public final class t1o {

    /* renamed from: a  reason: collision with root package name */
    public b31 f10183a;
    public s1o b;
    public final int c;
    public boolean d;
    public final Activity e;
    public final q1o f;
    public mtb g;

    public t1o(FragmentActivity fragmentActivity) {
        this.f10183a = null;
        this.b = null;
        this.c = R$string.common_msg_loading;
        this.d = true;
        this.e = fragmentActivity;
        q1o q1o = new q1o(this, fragmentActivity.getMainLooper());
        this.f = q1o;
        q1o.post(new r1o(this));
    }

    public final synchronized void a() {
        if (this.d) {
            this.f.removeMessages(1);
            this.f.removeMessages(2);
            this.f.sendEmptyMessageDelayed(2, (long) 500);
            this.d = false;
        }
    }

    public final void b(Activity activity) {
        Activity activity2 = this.e;
        if (!activity2.isFinishing() && !activity2.isDestroyed()) {
            mtb mtb = this.g;
            if (mtb == null) {
                mtb.a aVar = new mtb.a((Context) activity, false);
                aVar.k(this.c);
                aVar.h(new DialogInterface.OnKeyListener(activity) { // from class: com.oplus.aiunit.vision.p51

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Activity f8343a;

                    {
                        this.f8343a = r1;
                    }

                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        if (i != 4) {
                            return false;
                        }
                        dialogInterface.dismiss();
                        Activity activity3 = this.f8343a;
                        if (activity3 == null) {
                            return false;
                        }
                        activity3.finish();
                        return false;
                    }
                });
                mtb mtb2 = (mtb) aVar.a();
                mtb2.k();
                this.g = mtb2;
            } else if (!mtb.f()) {
                this.g.k();
            }
        }
    }

    public t1o(FragmentActivity fragmentActivity, int i) {
        this(fragmentActivity);
        this.c = i;
    }
}
