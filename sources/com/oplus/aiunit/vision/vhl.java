package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.gjl;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.interfaces.SelectTextType;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextController.kt */
@SourceDebugExtension({"SMAP\nSuperTextController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextController.kt\ncom/oplus/supertext/core/view/supertext/SuperTextController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,395:1\n1#2:396\n1855#3,2:397\n1855#3,2:399\n1855#3,2:401\n1855#3,2:403\n*S KotlinDebug\n*F\n+ 1 SuperTextController.kt\ncom/oplus/supertext/core/view/supertext/SuperTextController\n*L\n198#1:397,2\n218#1:399,2\n237#1:401,2\n257#1:403,2\n*E\n"})
/* loaded from: classes5.dex */
public final class vhl {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11267a;
    public final thl b;
    public final uhl c;
    public final int h;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean w;
    public boolean x;
    public final String d = vhl.class.getSimpleName();
    public final PointF e = new PointF();
    public final PointF f = new PointF();
    public final PointF g = new PointF();
    public int i = ViewConfiguration.getLongPressTimeout() - 100;
    public final Handler j = new Handler(Looper.getMainLooper());
    public final b k = new b();
    public final a l = new a();
    public boolean u = true;
    public boolean v = true;

    /* compiled from: SuperTextController.kt */
    /* loaded from: classes5.dex */
    public final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public int f11268a = -1;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.f11268a;
            vhl vhl = vhl.this;
            thl thl = vhl.b;
            if (thl.f(i)) {
                uhl uhl = vhl.c;
                uhl.setLinkMenuStatus(true);
                Pair<Integer, Integer> e = thl.e(i);
                if (!(e.getFirst().intValue() == -1 || e.getSecond().intValue() == -1)) {
                    vhl.e(e.getFirst().intValue(), e.getSecond().intValue(), true);
                    for (cil cil : uhl.getSuperTextEventListeners()) {
                        cil.j(SelectTextType.CLICK_LINK);
                    }
                }
                thl.g(i);
            }
        }
    }

    /* compiled from: SuperTextController.kt */
    /* loaded from: classes5.dex */
    public final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public int f11269a = -1;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.f11269a;
            vhl vhl = vhl.this;
            Pair<Integer, Integer> e = vhl.b.e(i);
            int intValue = e.getFirst().intValue();
            Context context = vhl.f11267a;
            uhl uhl = vhl.c;
            if (intValue == -1 || e.getSecond().intValue() == -1) {
                if (vhl.t) {
                    uhl.h();
                }
                if (vhl.v) {
                    lbn.f6702a.getClass();
                    lbn.a(context);
                }
                vhl.e(i, i, false);
                vhl.j.post(new eem(i, 2, vhl));
            } else {
                vhl.s = true;
                if (vhl.u) {
                    lbn.f6702a.getClass();
                    lbn.a(context);
                }
                vhl.e(e.getFirst().intValue(), e.getSecond().intValue(), false);
            }
            for (cil cil : uhl.getSuperTextEventListeners()) {
                cil.j(SelectTextType.LONG_PRESS);
            }
            vhl.q = false;
            vhl.o = true;
            vhl.t = false;
        }
    }

    public vhl(Context context, xil xil, uhl uhl) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(xil, "mModel");
        Intrinsics.checkNotNullParameter(uhl, "mView");
        this.f11267a = context;
        this.b = xil;
        this.c = uhl;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final boolean a() {
        if (this.o || this.p) {
            return true;
        }
        return false;
    }

    public final void b(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String stringExtra = intent.getStringExtra("intent_extra_select_text");
        thl thl = this.b;
        if (stringExtra == null) {
            stringExtra = thl.d();
        }
        Intrinsics.checkNotNull(stringExtra);
        String str = this.d;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        c0c.c(str, "action = " + intent.getAction() + ", message = true");
        Context context2 = xhl.f12126a;
        String valueOf = String.valueOf(intent.getAction());
        uhl uhl = this.c;
        LinkType a2 = uhl.getDeepLinkManager().a(stringExtra);
        Intrinsics.checkNotNullParameter(valueOf, TrackHelper.KEY_ACTION_NAME);
        Intrinsics.checkNotNullParameter(a2, "linkType");
        if (xhl.a()) {
            Context context3 = gjl.f4611a;
            Context context4 = xhl.f12126a;
            Intrinsics.checkNotNullParameter(valueOf, TrackHelper.KEY_ACTION_NAME);
            Intrinsics.checkNotNullParameter(a2, "linkType");
            if (context4 != null) {
                switch (valueOf.hashCode()) {
                    case -493339875:
                        if (valueOf.equals("com.oplus.intent.action.SELECT_ALL_FOR_TEXT_SWIPE_VIEW")) {
                            gjl.d = "select_all";
                            break;
                        }
                        break;
                    case -145288364:
                        if (valueOf.equals("com.oplus.intent.action.COPY_FOR_TEXT_SWIPE_VIEW")) {
                            gjl.d = "copy";
                            break;
                        }
                        break;
                    case 556687918:
                        if (valueOf.equals("com.oplus.intent.action.SHARE_FOR_TEXT_SWIPE_VIEW")) {
                            gjl.d = "share";
                            break;
                        }
                        break;
                    case 1711644679:
                        if (valueOf.equals("com.oplus.intent.action.SEARCH_FOR_TEXT_SWIPE_VIEW")) {
                            gjl.d = "search";
                            break;
                        }
                        break;
                }
                int i = gjl.a.f4612a[a2.ordinal()];
                if (i == 1) {
                    gjl.d(context4, NotificationCompat.CATEGORY_EMAIL, gjl.d);
                    gjl.f(valueOf);
                } else if (i == 2) {
                    gjl.d(context4, "web_url", gjl.d);
                    gjl.f(valueOf);
                } else if (i != 3) {
                    gjl.d(context4, "pure_text", gjl.d);
                    switch (valueOf.hashCode()) {
                        case -493339875:
                            if (valueOf.equals("com.oplus.intent.action.SELECT_ALL_FOR_TEXT_SWIPE_VIEW")) {
                                gjl.e(0, "d", "e3", false);
                                break;
                            }
                            break;
                        case -145288364:
                            if (valueOf.equals("com.oplus.intent.action.COPY_FOR_TEXT_SWIPE_VIEW")) {
                                gjl.e(0, "d", "e1", false);
                                break;
                            }
                            break;
                        case 556687918:
                            if (valueOf.equals("com.oplus.intent.action.SHARE_FOR_TEXT_SWIPE_VIEW")) {
                                gjl.e(0, "d", "e2", false);
                                break;
                            }
                            break;
                        case 1711644679:
                            if (valueOf.equals("com.oplus.intent.action.SEARCH_FOR_TEXT_SWIPE_VIEW")) {
                                gjl.e(0, "d", "e4", false);
                                break;
                            }
                            break;
                    }
                } else {
                    gjl.d(context4, "phone_number", gjl.d);
                    gjl.f(valueOf);
                }
            }
        }
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -493339875:
                    if (action.equals("com.oplus.intent.action.SELECT_ALL_FOR_TEXT_SWIPE_VIEW")) {
                        uhl.k();
                        e(0, thl.k(), false);
                        uhl.f(true);
                        this.j.postDelayed(new v92(this, 8), 300);
                        return;
                    }
                    return;
                case -145288364:
                    if (!action.equals("com.oplus.intent.action.COPY_FOR_TEXT_SWIPE_VIEW")) {
                        return;
                    }
                    break;
                case 556687918:
                    if (!action.equals("com.oplus.intent.action.SHARE_FOR_TEXT_SWIPE_VIEW")) {
                        return;
                    }
                    break;
                case 1711644679:
                    if (action.equals("com.oplus.intent.action.SEARCH_FOR_TEXT_SWIPE_VIEW")) {
                        Intent intent2 = new Intent("android.intent.action.WEB_SEARCH");
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        c0c.c(str, "searchText = ".concat(stringExtra));
                        if (TextUtils.isEmpty(stringExtra)) {
                            String m = thl.m();
                            if (m == null) {
                                m = "";
                            }
                            intent2.putExtra(AIAskManager.KEY_QUERY, m);
                        } else {
                            intent2.putExtra(AIAskManager.KEY_QUERY, stringExtra);
                        }
                        intent2.addFlags(536870912);
                        ComponentName resolveActivity = intent2.resolveActivity(this.f11267a.getPackageManager());
                        if (resolveActivity != null) {
                            Intrinsics.checkNotNull(resolveActivity);
                            if (this.w) {
                                ru.b(context, intent2);
                            } else {
                                context.startActivity(intent2);
                            }
                        }
                        e(-1, -1, false);
                        uhl.h();
                        uhl.k();
                        return;
                    }
                    return;
                default:
                    return;
            }
            e(-1, -1, false);
            uhl.h();
            uhl.k();
        }
    }

    public final void c(PointF pointF, boolean z) {
        if (this.x) {
            this.x = false;
            for (cil cil : this.c.getSuperTextEventListeners()) {
                cil.j(SelectTextType.SWIPE);
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        thl thl = this.b;
        int s = thl.s(pointF);
        intRef.element = s;
        if (s < 0) {
            intRef.element = thl.j(pointF, z);
        }
        if (intRef.element >= 0) {
            if (z) {
                int b2 = thl.b();
                if (b2 < 0) {
                    b2 = intRef.element;
                }
                e(intRef.element, b2, false);
            } else {
                int n = thl.n();
                if (n < 0) {
                    n = intRef.element;
                }
                e(n, intRef.element, false);
            }
            this.j.post(new k08(2, this, pointF, intRef));
        }
    }

    public final void d(long j) {
        if (j > 0) {
            this.i = (int) j;
        }
    }

    public final boolean e(int i, int i2, boolean z) {
        thl thl = this.b;
        if (!thl.q()) {
            this.c.getSuperTextTouchEventCallback();
        }
        thl.h(i, i2, z);
        return true;
    }

    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        Pair<Integer, Integer> pair;
        boolean z2;
        boolean z3 = true;
        if (motionEvent == null) {
            return true;
        }
        PointF pointF = this.e;
        pointF.set(motionEvent.getX(), motionEvent.getY());
        PointF pointF2 = this.f;
        pointF2.set(pointF);
        thl thl = this.b;
        thl.r(pointF2);
        uhl uhl = this.c;
        if (uhl.isStatic() && thl.q() && !thl.i(pointF)) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.j;
        PointF pointF3 = this.g;
        b bVar = this.k;
        if (actionMasked != 0) {
            a aVar = this.l;
            if (actionMasked == 1) {
                uhl.a();
                handler.removeCallbacks(bVar);
                if (this.r) {
                    this.r = false;
                    e(thl.n(), thl.b(), true);
                    uhl.getSuperTextTouchEventCallback();
                    if (thl.l(thl.d())) {
                        thl.g(thl.s(pointF2));
                    } else {
                        thl.c();
                    }
                } else {
                    if (this.q) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int s = thl.s(pointF2);
                        if (Math.abs(elapsedRealtime - this.m) < 200) {
                            handler.removeCallbacks(aVar);
                            if (uhl.getDoubleClickEnable()) {
                                if (thl.f(s)) {
                                    pair = thl.e(s);
                                } else {
                                    pair = thl.a(s, this.f11267a);
                                }
                                if (pair.getFirst().intValue() == -1 || pair.getSecond().intValue() == -1) {
                                    e(s, s, true);
                                } else {
                                    e(pair.getFirst().intValue(), pair.getSecond().intValue(), true);
                                }
                                uhl.getSuperTextTouchEventCallback();
                                thl.c();
                                for (cil cil : uhl.getSuperTextEventListeners()) {
                                    cil.j(SelectTextType.DOUBLE_CLICK);
                                }
                            }
                        } else {
                            aVar.f11268a = s;
                            handler.postDelayed(aVar, 200);
                        }
                        this.m = elapsedRealtime;
                    } else if (this.o || this.p) {
                        this.o = false;
                        this.p = false;
                        z3 = true;
                        uhl.f(true);
                        uhl.getSuperTextTouchEventCallback();
                        thl.c();
                    }
                    z3 = true;
                }
                this.o = false;
                this.s = false;
                this.p = false;
                this.q = z3;
                this.x = false;
                return true;
            } else if (actionMasked != 2) {
                uhl.a();
                if (thl.q()) {
                    e(thl.n(), thl.b(), true);
                } else {
                    uhl.k();
                }
                handler.removeCallbacks(aVar);
                handler.removeCallbacks(bVar);
                this.o = false;
                this.s = false;
                this.p = false;
                this.q = true;
                this.x = false;
                return true;
            } else {
                float abs = Math.abs(pointF.x - pointF3.x);
                float f = (float) this.h;
                if (abs > f || Math.abs(pointF.y - pointF3.y) > f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return true;
                }
                handler.removeCallbacks(bVar);
                this.q = false;
                if (this.s) {
                    return true;
                }
                if (!(this.o || this.p)) {
                    return true;
                }
                c(pointF2, false);
                return true;
            }
        } else {
            int s2 = thl.s(pointF2);
            if (s2 >= 0) {
                z = true;
            } else {
                z = false;
            }
            uhl.getSuperTextTouchEventCallback();
            if (thl.q() && z) {
                boolean i = thl.i(pointF2);
                this.r = i;
                this.t = !i;
                if (i) {
                    return z;
                }
            }
            this.o = false;
            this.s = false;
            this.p = false;
            this.q = true;
            this.x = false;
            if (z) {
                pointF3.set(pointF);
                bVar.f11269a = s2;
                handler.postDelayed(bVar, (long) this.i);
                if (this.n) {
                    e(-1, -1, false);
                    if (this.t) {
                        uhl.h();
                    }
                    this.x = true;
                    this.p = true;
                    this.t = false;
                }
            }
            return z;
        }
    }
}
