package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.r7l;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.Stack;

/* compiled from: ActivityState.java */
/* loaded from: classes10.dex */
public abstract class au implements gao.b {
    public static int q;
    public static int r;
    public q8h b;
    public BaseActivity c;
    public Window d;
    public b e;
    public b f;
    public CharSequence i;
    public gao p;

    /* renamed from: a  reason: collision with root package name */
    public boolean f2081a = false;
    public int g = -1;
    public boolean h = false;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public int o = -1;

    /* compiled from: ActivityState.java */
    /* loaded from: classes10.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                boolean z = false;
                if (intent.getIntExtra("plugged", 0) != 0) {
                    z = true;
                }
                au auVar = au.this;
                if (z != auVar.l) {
                    auVar.l = z;
                    qi8.d("ActivityState.setScreenOnFlags");
                    WindowManager.LayoutParams attributes = auVar.d.getAttributes();
                    attributes.flags &= -129;
                    auVar.d.setAttributes(attributes);
                    qi8.g();
                }
            }
        }
    }

    /* compiled from: ActivityState.java */
    /* loaded from: classes10.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f2083a;
        public int b = 0;
        public Intent c;
    }

    public au() {
        new a();
    }

    /* access modifiers changed from: package-private */
    public final void a() {
        if (!this.k) {
            q--;
            kg8.B("ActivityState", "destroy\t stateC = " + q);
            this.k = true;
            gao gao = this.p;
            if (gao != null) {
                gao.f(this);
            }
            h();
        }
    }

    public void b() {
        q8h q8h = this.b;
        if (q8h != null) {
            r7l a1 = q8h.a1();
            if (a1 != null) {
                a1.b(this);
            } else {
                kg8.I("ActivityState", "finish. state manager is null!");
            }
        } else {
            kg8.I("ActivityState", "finish, mActivity is null!");
        }
    }

    public void f() {
        this.b.a1().b(this);
    }

    public void g(Bundle bundle) {
        bundle.getBoolean("get-content", false);
        bundle.getBoolean("get-album", false);
        bundle.getString("set-title");
        this.i = bundle.getCharSequence("navigate_title_text");
        this.j = bundle.getBoolean("show_back_title");
        gao D0 = this.b.D0();
        this.p = D0;
        if (D0 != null) {
            D0.e(this);
        }
    }

    /* access modifiers changed from: package-private */
    public final void n() {
        if (this.m) {
            this.m = false;
            r--;
            kg8.B("ActivityState", "pause\t stateActivityC = " + r + ", " + this);
            zaa V0 = this.b.V0();
            if (V0 == null) {
                this.o = -1;
            } else if (V0.getVisibility() == 0) {
                this.o = 0;
            } else {
                this.o = 1;
            }
            i();
        }
    }

    /* access modifiers changed from: package-private */
    public final void o() {
        boolean z;
        boolean z2;
        boolean z3;
        if (!this.m) {
            b bVar = this.e;
            if (bVar != null) {
                this.e = null;
                au d = this.b.a1().d();
                l(bVar.f2083a, bVar.b, bVar.c);
                r7l a1 = this.b.a1();
                if (d == null) {
                    a1.getClass();
                    z3 = false;
                } else {
                    z3 = d.equals(a1.d());
                }
                if (!z3) {
                    return;
                }
            }
            this.m = true;
            r++;
            kg8.F("ActivityState", "resume\t stateActivityC = " + r + ", " + this);
            Stack<r7l.a> stack = this.b.a1().c;
            if (stack.isEmpty() || stack.peek().b != this) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                qi8.d("ActivityState.updateActionNavigationMode");
                zaa V0 = this.b.V0();
                V0.g();
                int i = this.g;
                if (i == 0) {
                    kg8.F("ActivityState", "[updateActionNavigationMode] mActionFlags is ACTION_FLAG_STANDARD");
                    V0.d(true);
                    p();
                } else if (i != 2) {
                    kg8.F("ActivityState", "[updateActionNavigationMode] mActionFlags is " + this.g);
                } else {
                    kg8.F("ActivityState", "[updateActionNavigationMode] mActionFlags is ACTION_FLAG_ACTION_MODE");
                    V0.d(false);
                }
                qi8.g();
                qi8.d("ActivityState.updateMyActionBarState");
                zaa V02 = this.b.V0();
                if (V02 != null) {
                    Stack<r7l.a> stack2 = this.b.a1().c;
                    if (stack2.isEmpty() || stack2.peek().b != this) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        int i2 = this.o;
                        if (i2 == -1) {
                            V02.setVisibility(0);
                            this.c.J();
                        } else if (i2 == 0) {
                            V02.setVisibility(0);
                            this.c.J();
                        } else if (i2 == 1) {
                            V02.setVisibility(1);
                            this.c.t();
                        } else {
                            throw new IllegalArgumentException("error tab visibility state!");
                        }
                        qi8.g();
                    }
                }
            }
            if (!(this instanceof r86)) {
                this.c.setRequestedOrientation(1);
            }
            qi8.d("ActivityState.setScreenOnFlags");
            WindowManager.LayoutParams attributes = this.d.getAttributes();
            attributes.flags &= -129;
            this.d.setAttributes(attributes);
            qi8.g();
            this.b.e1().c();
            j();
            this.b.c1();
            this.b.z().f9190a.clear();
        }
    }

    public final void p() {
        Intent intent = this.c.getIntent();
        String action = intent.getAction();
        zaa V0 = this.b.V0();
        if (V0 == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.i)) {
            V0.c();
        } else if (this.i != null || action == "android.intent.action.MAIN" || this.j) {
            V0.a();
        } else {
            BaseActivity baseActivity = this.c;
            String str = null;
            Context context = null;
            str = null;
            if (baseActivity != null) {
                int intExtra = intent.getIntExtra("navigate_title_id", 0);
                sum.a("getContentDescriptonById: id = ", intExtra, "GLActionBarHelper", null);
                if (intExtra != 0) {
                    String stringExtra = intent.getStringExtra("navigate_parent_package");
                    if (TextUtils.isEmpty(stringExtra) || stringExtra.equals(baseActivity.getPackageName())) {
                        str = fe8.h(intExtra, baseActivity);
                    } else {
                        try {
                            context = baseActivity.createPackageContext(stringExtra, 3);
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        str = fe8.h(intExtra, context);
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                V0.d(false);
            } else {
                V0.c();
            }
        }
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    public void m() {
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
    }

    public void d(boolean z) {
    }

    public void e(AppUiResponder.b bVar) {
    }

    public void l(int i, int i2, Intent intent) {
    }
}
