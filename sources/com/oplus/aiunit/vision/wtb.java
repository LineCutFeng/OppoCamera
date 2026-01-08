package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: LoadingProgressDialogHelper.kt */
@SourceDebugExtension({"SMAP\nLoadingProgressDialogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingProgressDialogHelper.kt\ncom/oplus/gallery/business_lib/menuoperation/helper/LoadingProgressDialogHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
/* loaded from: classes8.dex */
public final class wtb implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11852a;
    public final Handler b = new Handler(Looper.getMainLooper(), this);
    public final h6i c;
    public long d;
    public DialogInterface.OnCancelListener e;
    public Function0<Unit> f;
    public final h6i.a g;

    /* compiled from: LoadingProgressDialogHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Message $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Message message) {
            super(0);
            this.$msg = message;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage] what = " + this.$msg.what;
        }
    }

    public wtb(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        this.f11852a = activity;
        h6i.a aVar = new h6i.a(activity, true);
        aVar.f8573a.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new utb(this, 0));
        aVar.e(false);
        aVar.h(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.vtb
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                wtb wtb = wtb.this;
                Intrinsics.checkNotNullParameter(wtb, "this$0");
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                DialogInterface.OnCancelListener onCancelListener = wtb.e;
                if (onCancelListener == null) {
                    return true;
                }
                onCancelListener.onCancel(dialogInterface);
                return true;
            }
        });
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.dialog.ProgressDialog.Builder");
        this.g = aVar;
        this.c = aVar.a();
    }

    public final boolean a() {
        Activity activity;
        Context context = this.f11852a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        return true;
    }

    public final void b() {
        kg8.e("LoadingProgressDialogHelper", "[handleMessage] MSG_DISMISS_DELAY", null);
        if (a()) {
            h6i h6i = this.c;
            if (h6i.f()) {
                long currentTimeMillis = System.currentTimeMillis();
                Handler handler = this.b;
                handler.removeMessages(2);
                if (currentTimeMillis - this.d <= 1000 || h6i.m() < 100) {
                    kg8.e("LoadingProgressDialogHelper", "[handleMessage] MSG_DISMISS_DELAY continue update " + (currentTimeMillis - this.d), null);
                    h6i.o(100);
                    handler.sendEmptyMessageDelayed(2, 20);
                    return;
                }
                kg8.A("LoadingProgressDialogHelper", "[handleMessage] MSG_DISMISS_DELAY dismiss and invoke finish callback");
                h6i.b();
                Function0<Unit> function0 = this.f;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void c(boolean z) {
        Handler handler = this.b;
        handler.removeMessages(3);
        handler.removeMessages(4);
        handler.removeMessages(2);
        h6i h6i = this.c;
        if (z) {
            if (h6i.f()) {
                handler.sendEmptyMessage(2);
            }
        } else if (h6i.f()) {
            handler.sendEmptyMessage(4);
        }
    }

    public final void d(long j) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.arg1 = 0;
        this.b.sendMessageDelayed(obtain, j);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Long l;
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        kg8.i("LoadingProgressDialogHelper", new a(message), 2);
        int i = message.what;
        h6i h6i = this.c;
        if (i != 1) {
            if (i == 2) {
                b();
                return true;
            } else if (i == 3) {
                kg8.e("LoadingProgressDialogHelper", "[handleMessage] MSG_LOADING_DIALOG_SHOW", null);
                if (!a() || h6i.f()) {
                    return true;
                }
                h6i.k();
                this.d = System.currentTimeMillis();
                h6i.o(message.arg1);
                return true;
            } else if (i != 4) {
                if (i != 5) {
                    return false;
                }
                if (!a() || !h6i.f()) {
                    return true;
                }
                Object obj = message.obj;
                if (obj instanceof Long) {
                    l = (Long) obj;
                } else {
                    l = null;
                }
                if (l != null) {
                    int coerceAtMost = RangesKt.coerceAtMost(MathKt.roundToInt((((float) (System.currentTimeMillis() - this.d)) / ((float) l.longValue())) * ((float) 100)), 100);
                    h6i.o(coerceAtMost);
                    if (coerceAtMost < 100) {
                        this.b.sendMessageDelayed(Message.obtain(message), 20);
                        return true;
                    }
                    b();
                    return true;
                }
                kg8.o("LoadingProgressDialogHelper", "duration is NULL.", null);
                return true;
            } else if (!a() || !h6i.f()) {
                return true;
            } else {
                h6i.b();
                return true;
            }
        } else if (!a() || !h6i.f()) {
            return true;
        } else {
            h6i.o(message.arg1);
            return true;
        }
    }
}
