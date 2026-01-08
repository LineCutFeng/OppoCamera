package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.UiThread;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmoothProgressDialog.kt */
/* loaded from: classes8.dex */
public final class czk implements Handler.Callback {
    public final h6i b;
    public long c;
    public a d;
    public DialogInterface.OnCancelListener e;
    public boolean g;

    /* renamed from: a  reason: collision with root package name */
    public final Handler f3062a = new Handler(Looper.getMainLooper(), this);
    public int f = 2;

    /* compiled from: SmoothProgressDialog.kt */
    /* loaded from: classes8.dex */
    public interface a {
    }

    public czk(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        h6i.a aVar = new h6i.a(activity, true);
        aVar.f8573a.setPositiveButton(activity.getText(R$string.common_cancel), (DialogInterface.OnClickListener) new azk(this, 0));
        aVar.e(false);
        aVar.h(new bzk(this, 0));
        this.b = aVar.a();
    }

    @UiThread
    public final void a(boolean z) {
        Handler handler = this.f3062a;
        handler.removeMessages(1);
        handler.removeMessages(2);
        h6i h6i = this.b;
        if (!h6i.f()) {
            return;
        }
        if (z) {
            this.g = true;
            handler.sendEmptyMessage(2);
            return;
        }
        h6i.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i = message.what;
        Handler handler = this.f3062a;
        h6i h6i = this.b;
        if (i == 1) {
            a aVar = this.d;
            if (aVar == null) {
                return true;
            }
            int m = h6i.m();
            qje qje = (qje) ((uj3) aVar).f10832a;
            Intrinsics.checkNotNullParameter(qje, "this$0");
            if (m < qje.j) {
                h6i.o(h6i.m() + this.f);
            }
            if (h6i.m() < 100) {
                handler.removeMessages(1);
                handler.sendEmptyMessageDelayed(1, 20);
                return true;
            } else if (this.g) {
                handler.removeMessages(2);
                handler.sendEmptyMessageDelayed(2, 20);
                return true;
            } else {
                kg8.e("SmoothProgressDialog", "handleMessage, do nothing", null);
                return true;
            }
        } else if (i == 2) {
            kg8.e("SmoothProgressDialog", "[handleMessage] MSG_DISMISS_WITH_LISTENER", null);
            long currentTimeMillis = System.currentTimeMillis();
            handler.removeMessages(2);
            if (currentTimeMillis - this.c <= 500 || h6i.m() < 100) {
                kg8.e("SmoothProgressDialog", "[handleMessage] MSG_DISMISS_WITH_LISTENER continue update " + (currentTimeMillis - this.c), null);
                this.f = 10;
                handler.removeMessages(1);
                handler.sendEmptyMessageDelayed(1, 20);
                return true;
            }
            kg8.A("SmoothProgressDialog", "[handleMessage] MSG_DISMISS_WITH_LISTENER dismiss and invoke finish callback");
            h6i.b();
            return true;
        } else if (i != 3) {
            return false;
        } else {
            kg8.e("SmoothProgressDialog", "[handleMessage] MSG_LOADING_DIALOG_SHOW", null);
            h6i.k();
            this.c = System.currentTimeMillis();
            h6i.o(0);
            handler.sendEmptyMessageDelayed(1, 20);
            return true;
        }
    }
}
