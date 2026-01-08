package com.oplus.gallery.foundation.ui.notification;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.bmd;
import com.oplus.aiunit.vision.c4b;
import com.oplus.aiunit.vision.cl2;
import com.oplus.aiunit.vision.d4b;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.ih0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw4;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.muj;
import com.oplus.aiunit.vision.utb;
import com.oplus.aiunit.vision.yld;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$layout;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.ui.notification.a;
import com.oplus.gallery.foundation.ui.widget.DialogRootLayout;
import com.support.dialog.R$style;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: NotificationDisplayManager.kt */
@SourceDebugExtension({"SMAP\nNotificationDisplayManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationDisplayManager.kt\ncom/oplus/gallery/foundation/ui/notification/NotificationDisplayManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1#2:377\n*E\n"})
/* loaded from: classes9.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f14007a;
    public h6i b;
    public mtb c;
    public long d;
    public final Lazy e = LazyKt.lazy(new c(this));

    /* compiled from: NotificationDisplayManager.kt */
    /* renamed from: com.oplus.gallery.foundation.ui.notification.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public final class View$OnLayoutChangeListenerC0772a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final Window f14008a;
        public final RectF b;
        public final int c;
        public final int d;
        public int e;
        public int f;
        public final /* synthetic */ a g;

        public View$OnLayoutChangeListenerC0772a(a aVar, Window window, RectF rectF, int i, int i2) {
            Intrinsics.checkNotNullParameter(window, "window");
            this.g = aVar;
            this.f14008a = window;
            this.b = rectF;
            this.c = i;
            this.d = i2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            RectF rectF = this.b;
            if (rectF == null) {
                kg8.K("NotificationDisplayManager", "[onLayoutChange], displayRect is null", null);
                return;
            }
            int centerX = ((int) rectF.centerX()) - (this.c / 2);
            int centerY = ((int) rectF.centerY()) - (this.d / 2);
            if (centerX != this.e || centerY != this.f) {
                this.e = centerX;
                this.f = centerY;
                if (view != null) {
                    view.post(new bmd(view, this.g, this));
                }
            }
        }
    }

    /* compiled from: NotificationDisplayManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14009a;

        static {
            int[] iArr = new int[NotificationAction.ToastAction.Duration.values().length];
            try {
                iArr[NotificationAction.ToastAction.Duration.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationAction.ToastAction.Duration.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14009a = iArr;
        }
    }

    /* compiled from: NotificationDisplayManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<HandlerC0773a> {
        final /* synthetic */ a this$0;

        /* compiled from: NotificationDisplayManager.kt */
        /* renamed from: com.oplus.gallery.foundation.ui.notification.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class HandlerC0773a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f14010a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0773a(a aVar, Looper looper) {
                super(looper);
                this.f14010a = aVar;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                int i = message.what;
                a aVar = this.f14010a;
                if (i == 1) {
                    Activity activity = aVar.f14007a;
                    Object obj = message.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.notification.NotificationAction.LoadingDialogAction");
                    aVar.c(activity, (NotificationAction.f) obj);
                } else if (i != 2) {
                    kg8.K("NotificationDisplayManager", "[handleMessage] unknown message: " + message.what, null);
                } else {
                    mtb mtb = aVar.c;
                    if (mtb != null) {
                        mtb.b();
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0773a invoke() {
            return new HandlerC0773a(this.this$0, Looper.getMainLooper());
        }
    }

    /* compiled from: NotificationDisplayManager.kt */
    /* loaded from: classes9.dex */
    public static final class d implements DialogInterface.OnKeyListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ NotificationAction.f f14011a;

        public d(NotificationAction.f fVar) {
            this.f14011a = fVar;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            boolean z;
            if (i == 4) {
                if (keyEvent == null || keyEvent.getAction() != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && this.f14011a.n) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: NotificationDisplayManager.kt */
    /* loaded from: classes9.dex */
    public static final class e implements DialogInterface.OnKeyListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ NotificationAction.g f14012a;

        public e(NotificationAction.g gVar) {
            this.f14012a = gVar;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            boolean z;
            if (i == 4) {
                if (keyEvent == null || keyEvent.getAction() != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                    NotificationAction.e eVar = this.f14012a.k;
                    if (eVar != null) {
                        eVar.a();
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f14007a = activity;
    }

    public static void d(NotificationAction.ToastAction toastAction) {
        Integer num = toastAction.f14004a;
        NotificationAction.ToastAction.Duration duration = toastAction.b;
        if (num != null) {
            int intValue = num.intValue();
            int i = b.f14009a[duration.ordinal()];
            if (i == 1) {
                kim.g(intValue);
            } else if (i == 2) {
                kim.c(intValue);
            }
            num.intValue();
            return;
        }
        String str = toastAction.c;
        if (str != null) {
            int i2 = b.f14009a[duration.ordinal()];
            if (i2 == 1) {
                kim.h(str);
            } else if (i2 == 2) {
                kim.d(str);
            }
        }
    }

    public static void g(Window window, RectF rectF, int i, int i2) {
        if (rectF == null) {
            kg8.K("NotificationDisplayManager", "[updateWindowLayoutParams], displayRect is null", null);
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 51;
        attributes.x = ((int) rectF.centerX()) - (i / 2);
        attributes.y = ((int) rectF.centerY()) - (i2 / 2);
        window.setAttributes(attributes);
    }

    public final Handler a() {
        return (Handler) this.e.getValue();
    }

    public void b(Activity activity, NotificationAction notificationAction) {
        kw4.a aVar;
        long j;
        long j2;
        er4.a aVar2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        Button button = null;
        kg8.e("NotificationDisplayManager", "[onUpdate] notificationAction: " + notificationAction, null);
        if (notificationAction instanceof NotificationAction.ToastAction) {
            d((NotificationAction.ToastAction) notificationAction);
        } else if (notificationAction instanceof NotificationAction.b) {
            NotificationAction.b bVar = (NotificationAction.b) notificationAction;
            Integer num = bVar.f14005a;
            if (num != null) {
                aVar2 = new er4.a(num.intValue(), activity, bVar.f);
            } else {
                aVar2 = new er4.a(activity);
            }
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
            cOUIAlertDialogBuilder.setHasMessageMerge(true);
            Integer num2 = bVar.g;
            if (num2 != null) {
                aVar2.p(num2.intValue(), new DialogInterface.OnClickListener(activity, bVar) { // from class: com.oplus.aiunit.vision.zld

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ NotificationAction.b f13048a;
                    public final /* synthetic */ Activity b;

                    {
                        this.f13048a = r2;
                        this.b = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        NotificationAction.b bVar2 = this.f13048a;
                        Intrinsics.checkNotNullParameter(bVar2, "$action");
                        Activity activity2 = this.b;
                        Intrinsics.checkNotNullParameter(activity2, "$activity");
                        bVar2.j.d(activity2);
                    }
                });
            }
            Integer num3 = bVar.h;
            if (num3 != null) {
                aVar2.n(num3.intValue(), new utb(bVar, 1));
            }
            Integer num4 = bVar.i;
            if (num4 != null) {
                cOUIAlertDialogBuilder.setNeutralButton(num4.intValue(), (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.amd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        NotificationAction.b bVar2 = NotificationAction.b.this;
                        Intrinsics.checkNotNullParameter(bVar2, "$action");
                        bVar2.j.c();
                    }
                });
            }
            Integer num5 = bVar.b;
            if (num5 != null) {
                aVar2.i(num5.intValue());
            }
            String str = bVar.k;
            if (str != null) {
                aVar2.j(str);
            }
            Integer num6 = bVar.c;
            if (num6 != null) {
                aVar2.l(num6.intValue());
            }
            String str2 = bVar.l;
            if (str2 != null) {
                aVar2.m(str2);
            }
            aVar2.e(bVar.d);
            aVar2.a().k();
        } else if (notificationAction instanceof NotificationAction.g) {
            f(activity, (NotificationAction.g) notificationAction);
        } else if (notificationAction instanceof NotificationAction.f) {
            NotificationAction.f fVar = (NotificationAction.f) notificationAction;
            a().removeMessages(1);
            a().removeMessages(2);
            mtb mtb = this.c;
            if (mtb == null && fVar.g) {
                long j3 = fVar.h;
                if (j3 == 0) {
                    c(activity, fVar);
                } else {
                    a().sendMessageDelayed(a().obtainMessage(1, fVar), j3);
                }
            } else if (mtb == null || fVar.g) {
                kg8.K("NotificationDisplayManager", "[updateLoadingDialog] do nothing", null);
            } else {
                long coerceAtLeast = RangesKt.coerceAtLeast(Math.max(fVar.h, fVar.i - (System.currentTimeMillis() - this.d)), 0L);
                if (coerceAtLeast == 0) {
                    mtb mtb2 = this.c;
                    if (mtb2 != null) {
                        mtb2.b();
                        return;
                    }
                    return;
                }
                a().sendMessageDelayed(a().obtainMessage(2), coerceAtLeast);
            }
        } else if (notificationAction instanceof NotificationAction.d) {
            kg8.b("NotificationDisplayManager", 3, "[downloadFail] ");
            d(new NotificationAction.ToastAction(null, null, ((NotificationAction.d) notificationAction).f14006a, 3));
            f(activity, new NotificationAction.g(null, null, false, 0, null, null, null, 123));
        } else if (notificationAction instanceof NotificationAction.c) {
            NotificationAction.c cVar = (NotificationAction.c) notificationAction;
            Integer num7 = cVar.f14005a;
            if (num7 != null) {
                aVar = new kw4.a(activity, num7.intValue());
            } else {
                Intrinsics.checkNotNullParameter(activity, "context");
                aVar = new kw4.a(activity, R$style.COUIAlertDialog_BottomWarning);
            }
            COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = aVar.f8573a;
            cOUIAlertDialogBuilder2.setHasMessageMerge(true);
            Integer num8 = cVar.h;
            if (num8 != null) {
                cOUIAlertDialogBuilder2.setPositiveButton(num8.intValue(), (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, cVar) { // from class: com.oplus.aiunit.vision.uld

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ NotificationAction.c f10853a;
                    public final /* synthetic */ Activity b;

                    {
                        this.f10853a = r2;
                        this.b = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        NotificationAction.c cVar2 = this.f10853a;
                        Intrinsics.checkNotNullParameter(cVar2, "$action");
                        Activity activity2 = this.b;
                        Intrinsics.checkNotNullParameter(activity2, "$activity");
                        cVar2.j.d(activity2);
                    }
                }, true);
            }
            Integer num9 = cVar.i;
            if (num9 != null) {
                cOUIAlertDialogBuilder2.setNegativeButton(num9.intValue(), (DialogInterface.OnClickListener) new muj(cVar, 2));
            }
            Integer num10 = cVar.b;
            if (num10 != null) {
                aVar.i(num10.intValue());
            }
            Integer num11 = cVar.c;
            if (num11 != null) {
                cOUIAlertDialogBuilder2.setMessage(num11.intValue());
            }
            aVar.e(cVar.d);
            kw4 kw4 = new kw4(aVar);
            kw4.k();
            long j4 = 4000;
            Long l = cVar.f;
            if (l != null) {
                j = l.longValue();
            } else {
                j = 4000;
            }
            if (j > 0) {
                j4 = j;
            }
            kw4.h = j4;
            long j5 = 1000;
            Long l2 = cVar.g;
            if (l2 != null) {
                j2 = l2.longValue();
            } else {
                j2 = 1000;
            }
            if (j2 > 0) {
                j5 = j2;
            }
            kw4.i = j5;
            kw4.j(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.vld
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    NotificationAction.c cVar2 = NotificationAction.c.this;
                    Intrinsics.checkNotNullParameter(cVar2, "$action");
                    cVar2.j.onDismiss();
                }
            });
            AlertDialog alertDialog = kw4.b;
            if (alertDialog != null) {
                button = alertDialog.getButton(-1);
            }
            if (button != null) {
                button.post(new cl2(4, button, activity));
            }
        } else {
            kg8.K("NotificationDisplayManager", "[onProcessUpdate] unknown action: " + notificationAction, null);
        }
    }

    public final void c(Activity activity, NotificationAction.f fVar) {
        boolean z;
        mtb.a aVar;
        this.d = System.currentTimeMillis();
        Integer num = fVar.b;
        boolean z2 = false;
        Integer num2 = fVar.f;
        if (num == null && num2 == null) {
            z = true;
        } else {
            z = false;
        }
        Integer num3 = fVar.l;
        if (z) {
            aVar = new mtb.a(activity, com.oplus.gallery.foundation.ui.R$style.Common_Custom_LoadingDialogStyle);
        } else {
            if (num3 != null) {
                z2 = true;
            }
            aVar = new mtb.a(activity, z2);
        }
        Integer num4 = fVar.b;
        if (num4 != null) {
            aVar.i(num4.intValue());
        }
        if (num2 != null) {
            aVar.k(num2.intValue());
        }
        if (num3 != null) {
            aVar.f8573a.setNegativeButton(num3.intValue(), (DialogInterface.OnClickListener) new c4b(fVar, 1));
        }
        aVar.g(new d4b(fVar, 1));
        aVar.f(fVar.e);
        aVar.e(fVar.d);
        aVar.c = new DialogInterface.OnDismissListener(this) { // from class: com.oplus.aiunit.vision.wld
            public final /* synthetic */ a b;

            {
                this.b = r2;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                NotificationAction.f fVar2 = NotificationAction.f.this;
                Intrinsics.checkNotNullParameter(fVar2, "$action");
                a aVar2 = this.b;
                Intrinsics.checkNotNullParameter(aVar2, "this$0");
                Function0<Unit> function0 = fVar2.k;
                if (function0 != null) {
                    function0.invoke();
                }
                mtb mtb = aVar2.c;
                if (mtb != null) {
                    mtb.j(null);
                }
                aVar2.c = null;
            }
        };
        aVar.h(new d(fVar));
        mtb mtb = (mtb) aVar.a();
        mtb.k();
        COUIThemeOverlay.getInstance().applyThemeOverlays(mtb.d());
        if (z) {
            RectF rectF = fVar.j;
            kg8.e("NotificationDisplayManager", "setLoadingDialogCustomView: " + mtb + ' ' + rectF, null);
            Window e2 = mtb.e();
            if (e2 == null) {
                kg8.K("NotificationDisplayManager", "[setLoadingDialogCustomView], window is null", null);
            } else {
                e2.setContentView(R$layout.common_custom_dialog_loading);
                int dimensionPixelSize = mtb.d().getResources().getDimensionPixelSize(R$dimen.common_custom_loading_dialog_width);
                int dimensionPixelSize2 = mtb.d().getResources().getDimensionPixelSize(R$dimen.common_custom_loading_dialog_height);
                ((DialogRootLayout) e2.findViewById(R$id.root_dialog)).setLayoutChangeListener(new View$OnLayoutChangeListenerC0772a(this, e2, rectF, dimensionPixelSize, dimensionPixelSize2));
                g(e2, rectF, dimensionPixelSize, dimensionPixelSize2);
            }
        }
        this.c = mtb;
    }

    public final void e(NotificationAction notificationAction) {
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        b(this.f14007a, notificationAction);
    }

    public final void f(Activity activity, NotificationAction.g gVar) {
        h6i h6i = this.b;
        if (h6i == null && gVar.g) {
            h6i.a aVar = new h6i.a(activity, true);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            Integer num = gVar.i;
            if (num != null) {
                cOUIAlertDialogBuilder.setNegativeButton(num.intValue(), (DialogInterface.OnClickListener) new ih0(gVar, 1));
            }
            Integer num2 = gVar.j;
            if (num2 != null) {
                cOUIAlertDialogBuilder.setPositiveButton(num2.intValue(), (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, gVar) { // from class: com.oplus.aiunit.vision.xld

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ NotificationAction.g f12173a;
                    public final /* synthetic */ Activity b;

                    {
                        this.f12173a = r2;
                        this.b = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        NotificationAction.g gVar2 = this.f12173a;
                        Intrinsics.checkNotNullParameter(gVar2, "$action");
                        Activity activity2 = this.b;
                        Intrinsics.checkNotNullParameter(activity2, "$activity");
                        NotificationAction.e eVar = gVar2.k;
                        if (eVar != null) {
                            eVar.d(activity2);
                        }
                    }
                });
            }
            Integer num3 = gVar.b;
            if (num3 != null) {
                aVar.i(num3.intValue());
            }
            String str = gVar.f;
            if (str != null) {
                aVar.j(str);
            }
            aVar.f(false);
            aVar.e(false);
            aVar.c = new yld(this, 0);
            aVar.h(new e(gVar));
            h6i k = aVar.a();
            k.k();
            this.b = k;
        } else if (h6i != null && !gVar.g) {
            h6i.b();
        } else if (h6i != null) {
            String str2 = gVar.f;
            if (str2 != null) {
                AlertDialog alertDialog = h6i.b;
                if (alertDialog != null) {
                    alertDialog.setTitle(str2);
                }
                h6i.f10411a.j(str2);
            }
            h6i.o(gVar.h);
        }
    }
}
