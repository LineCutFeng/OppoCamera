package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Dialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.annotation.ColorRes;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.jdo;
import com.oplus.sau.common.R$string;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.common.client.SauUpdateAgent;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public abstract class l8b {
    private static final String s = "SauSelfUpdateAgent";
    private static final int t = 0;
    private static final int u = 2;
    private static final int v = 1;
    private static int w;

    /* renamed from: a  reason: collision with root package name */
    private z7b f6656a;
    private Context b;
    private SauUpdateAgent c;
    private jdo d;
    private int e;
    private boolean f;
    private String g;
    private boolean h;
    private String i;
    private Integer j;
    private Float k;
    private Integer l;
    private int m;
    private IBinder n;
    private Handler p;
    private g8b q;
    private boolean o = false;
    private y7b r = new b(this);

    /* loaded from: classes4.dex */
    public static abstract class a {
        private z7b mAction;
        private Context mContext;
        private Float mDimAmount;
        private Integer mFlag;
        private String mPackageName;
        private int mStyle;
        private Integer mTextColorId;
        private String mTitle;
        private int mThreshold = 0;
        private boolean mToCheck = false;
        private int mWindowType = Integer.MIN_VALUE;
        private IBinder mWindowToken = null;

        public a(Context context, int i) {
            this.mContext = context;
            this.mPackageName = context.getPackageName();
            this.mStyle = i;
        }

        public abstract l8b build();

        public a setButtonAction(z7b z7b) {
            this.mAction = z7b;
            return this;
        }

        public a setCheckPackageName(String str) {
            this.mPackageName = str;
            return this;
        }

        public a setDimAmount(float f) {
            this.mDimAmount = Float.valueOf(f);
            return this;
        }

        public a setFlags(int i) {
            this.mFlag = Integer.valueOf(i);
            return this;
        }

        public a setIsToCheck(boolean z) {
            this.mToCheck = z;
            return this;
        }

        public a setPopInterval(int i) {
            this.mThreshold = i;
            return this;
        }

        @Deprecated
        public a setTextColorByRID(@ColorRes int i) {
            this.mTextColorId = Integer.valueOf(this.mContext.getResources().getColor(i));
            return this;
        }

        @Deprecated
        public a setTextColorId(int i) {
            this.mTextColorId = Integer.valueOf(i);
            return this;
        }

        public a setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public a setWindowType(int i) {
            this.mWindowType = i;
            return this;
        }

        public a setWindwoToken(IBinder iBinder) {
            this.mWindowToken = iBinder;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends y7b {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference f6657a;

        public b(l8b l8b) {
            this.f6657a = new WeakReference(l8b);
        }

        public final void a(int i) {
            l8b l8b = (l8b) this.f6657a.get();
            if (l8b != null) {
                z7b z7b = l8b.f6656a;
                if (l8b.b instanceof Activity) {
                    z3l.a(l8b.s, "context is activity context");
                    if (((Activity) l8b.b).isFinishing()) {
                        z3l.b(l8b.s, "activity is finished");
                        return;
                    }
                } else if (l8b.n != null) {
                    z3l.a(l8b.s, "there is custom window token");
                } else if (l8b.b instanceof Service) {
                    z3l.a(l8b.s, "context is service context");
                } else {
                    z3l.a(l8b.s, "context is not activity context or service context,or activity is finished");
                    return;
                }
                try {
                    l8b.p.post(new m8b(l8b, z7b, i));
                    l8b.o = true;
                    z3l.a(l8b.s, "createOnlyInstallSauDialog success!");
                } catch (Exception e) {
                    StringBuilder d = h19.d("create dialog error, the exception message is  ");
                    d.append(e.getMessage());
                    z3l.b(l8b.s, d.toString());
                }
            }
        }

        @Override // com.oplus.aiunit.vision.y7b
        public final void onAppCheckUpdateResult(String str, int i) {
            l8b l8b = (l8b) this.f6657a.get();
            if (l8b == null || l8b.i == null) {
                if (l8b != null) {
                    z3l.c(l8b.s, "some thing error, set observer to null");
                    l8b.c.e = null;
                }
                z3l.c(l8b.s, "agent == null");
            } else if (!l8b.i.equals(str)) {
                StringBuilder a2 = yxh.a("packageName=", str, ", target=");
                a2.append(l8b.i);
                a2.append(", mismatch only return");
                z3l.a(l8b.s, a2.toString());
            } else {
                z7b z7b = l8b.f6656a;
                if (i != 1) {
                    z3l.b(l8b.s, "no new update version");
                } else if (l8b.j()) {
                    z3l.b(l8b.s, "not allow to pop");
                    if (z7b != null) {
                        z7b.onCheckResultBack(i, l8b.c.c(l8b.i), l8b.o);
                    }
                    l8b.c.e = null;
                    return;
                } else {
                    SharedPreferences sharedPreferences = l8b.b.getSharedPreferences("sau_aar_update_dialog_record", 0);
                    int i2 = sharedPreferences.getInt("sp_last_pop_update_dialog", 0) + 1;
                    if (l8b.e == 0) {
                        if (l8b.a()) {
                            l8b.e = 2;
                        } else {
                            l8b.e = 1;
                        }
                    }
                    if (i2 < l8b.e) {
                        sharedPreferences.edit().putInt("sp_last_pop_update_dialog", i2).apply();
                        if (z7b != null) {
                            z7b.onCheckResultBack(i, l8b.c.c(l8b.i), l8b.o);
                        }
                        l8b.c.e = null;
                        z3l.a(l8b.s, "lastPop < threshold ,not pop");
                        return;
                    }
                    sharedPreferences.edit().putInt("sp_last_pop_update_dialog", 0).apply();
                    z3l.a(l8b.s, " pop times set to 0");
                    if (l8b.g()) {
                        z3l.a(l8b.s, "package has finishDownload");
                        a(1);
                    } else if (l8b.i() && l8b.h()) {
                        z3l.a(l8b.s, "package is before download and has notwork connected");
                        a(0);
                    } else if (!l8b.h()) {
                        z3l.b(l8b.s, "has no network");
                    } else {
                        z3l.b(l8b.s, l8b.i + " is downloading");
                    }
                }
                z3l.a(l8b.s, "action = " + z7b);
                if (z7b != null) {
                    z7b.onCheckResultBack(i, l8b.c.c(l8b.i), l8b.o);
                }
                if (!l8b.o) {
                    l8b.c.e = null;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.y7b
        public final void onAppUpdateDownloadSize(String str, long j, long j2, long j3, int i) {
            l8b l8b = (l8b) this.f6657a.get();
            if (l8b != null && l8b.i != null && l8b.i.equals(str) && l8b.f && j != -1 && j != 0 && j == j2) {
                l8b.c.e = null;
                l8b.b();
            }
        }
    }

    public l8b(a aVar) {
        this.b = aVar.mContext;
        this.g = aVar.mTitle;
        this.e = aVar.mThreshold;
        this.f6656a = aVar.mAction;
        this.h = aVar.mToCheck;
        this.i = aVar.mPackageName;
        w = aVar.mStyle;
        this.j = aVar.mTextColorId;
        this.k = aVar.mDimAmount;
        this.l = aVar.mFlag;
        this.m = aVar.mWindowType;
        this.n = aVar.mWindowToken;
        this.c = SauUpdateAgent.e(this.b.getApplicationContext(), null);
        z7b z7b = this.f6656a;
        if (z7b != null) {
            z7b.setSauSelfUpdateAgent(this);
        }
        this.p = new Handler(Looper.getMainLooper());
    }

    public static int getDialogThemeStyle() {
        return w;
    }

    public abstract g8b createSauAlertDialog(Context context);

    public abstract n8b createSauWaitProgressDialog(Context context);

    public void dismissSauDialog() {
        g8b g8b = this.q;
        if (g8b != null) {
            g8b.dismiss();
        }
    }

    public boolean isSupportSau() {
        PackageInfo packageInfo;
        PackageInfo packageInfo2 = null;
        try {
            packageInfo = this.b.getPackageManager().getPackageInfo(caj.c, 0);
        } catch (PackageManager.NameNotFoundException e) {
            z3l.c(s, " not support old sau");
            z3l.a(s, "the errorInfo is " + e.getMessage());
            packageInfo = null;
        }
        try {
            packageInfo2 = this.b.getPackageManager().getPackageInfo("com.oplus.sau", 0);
        } catch (PackageManager.NameNotFoundException e2) {
            z3l.c(s, " not support oplus sau");
            z3l.a(s, "the errorInfo is " + e2.getMessage());
        }
        if (packageInfo == null && packageInfo2 == null) {
            return false;
        }
        return true;
    }

    public boolean isSupportSauRequest() {
        return this.c.b();
    }

    public boolean isSupportSauUpdate() {
        if (isSupportSauRequest() || isSupportSau()) {
            return true;
        }
        return false;
    }

    public void sauCheckSelfUpdate() {
        if (isSupportSauRequest()) {
            a(this.h ? 1 : 0);
        } else if (isSupportSau()) {
            Context context = this.b;
            jdo jdo = new jdo(context, this);
            this.d = jdo;
            String str = this.g;
            int i = this.e;
            String str2 = this.i;
            z7b z7b = this.f6656a;
            Float f = this.k;
            Integer num = this.l;
            jdo.c = str;
            jdo.d = i;
            jdo.e = str2;
            jdo.f = z7b;
            jdo.g = f;
            jdo.h = num;
            if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
                StringBuilder d = h19.d("Activity context SauCheckUpdate , pkg = ");
                d.append(jdo.e);
                Log.i("SauJar", d.toString());
                new jdo.a().execute("SAU");
            } else if (context instanceof Service) {
                StringBuilder d2 = h19.d("Service context SauCheckUpdate , pkg = ");
                d2.append(jdo.e);
                Log.i("SauJar", d2.toString());
                new jdo.a().execute("SAU");
            } else {
                Log.i("SauJar", "context is null or activity context is finishing");
            }
        }
    }

    public void unbindService() {
        this.c.g.obtainMessage(1002).sendToTarget();
    }

    /* access modifiers changed from: private */
    public boolean g() {
        return this.c.f(this.i);
    }

    /* access modifiers changed from: private */
    public boolean h() {
        SauUpdateAgent sauUpdateAgent = this.c;
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) sauUpdateAgent.h.get(this.i);
        if (appUpdateInfo != null) {
            return appUpdateInfo.a();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean i() {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.h.get(this.i);
        int i = -1;
        if ((appUpdateInfo != null ? appUpdateInfo.e : -1) != -1) {
            AppUpdateInfo appUpdateInfo2 = (AppUpdateInfo) this.c.h.get(this.i);
            if (appUpdateInfo2 != null) {
                i = appUpdateInfo2.e;
            }
            if (i != 32) {
                return false;
            }
            AppUpdateInfo appUpdateInfo3 = (AppUpdateInfo) this.c.h.get(this.i);
            if (appUpdateInfo3 != null ? appUpdateInfo3.b() : false) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        if ((r0 != null && r0.b == 1) != false) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j() {
        /*
            r4 = this;
            com.oplusos.sau.common.client.SauUpdateAgent r0 = r4.c
            java.lang.String r1 = r4.i
            android.util.ArrayMap r0 = r0.h
            java.lang.Object r0 = r0.get(r1)
            com.oplusos.sau.aidl.AppUpdateInfo r0 = (com.oplusos.sau.aidl.AppUpdateInfo) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0017
            int r0 = r0.b
            r3 = 2
            if (r0 != r3) goto L_0x0017
            r0 = r1
            goto L_0x0018
        L_0x0017:
            r0 = r2
        L_0x0018:
            if (r0 != 0) goto L_0x0031
            com.oplusos.sau.common.client.SauUpdateAgent r0 = r4.c
            java.lang.String r3 = r4.i
            android.util.ArrayMap r0 = r0.h
            java.lang.Object r0 = r0.get(r3)
            com.oplusos.sau.aidl.AppUpdateInfo r0 = (com.oplusos.sau.aidl.AppUpdateInfo) r0
            if (r0 == 0) goto L_0x002e
            int r0 = r0.b
            if (r0 != r1) goto L_0x002e
            r0 = r1
            goto L_0x002f
        L_0x002e:
            r0 = r2
        L_0x002f:
            if (r0 == 0) goto L_0x0049
        L_0x0031:
            com.oplusos.sau.common.client.SauUpdateAgent r0 = r4.c
            java.lang.String r4 = r4.i
            android.util.ArrayMap r0 = r0.h
            java.lang.Object r4 = r0.get(r4)
            com.oplusos.sau.aidl.AppUpdateInfo r4 = (com.oplusos.sau.aidl.AppUpdateInfo) r4
            if (r4 == 0) goto L_0x0045
            int r4 = r4.c
            if (r4 != r1) goto L_0x0045
            r4 = r1
            goto L_0x0046
        L_0x0045:
            r4 = r2
        L_0x0046:
            if (r4 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r1 = r2
        L_0x004a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l8b.j():boolean");
    }

    private boolean k() {
        SauUpdateAgent sauUpdateAgent = this.c;
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) sauUpdateAgent.h.get(this.i);
        if (appUpdateInfo != null) {
            return appUpdateInfo.c();
        }
        return false;
    }

    private void l() {
        SauUpdateAgent sauUpdateAgent = this.c;
        String str = this.i;
        Message obtainMessage = sauUpdateAgent.g.obtainMessage(2005);
        obtainMessage.obj = str;
        obtainMessage.arg1 = 0;
        obtainMessage.sendToTarget();
    }

    private void m() {
        SauUpdateAgent sauUpdateAgent = this.c;
        String str = this.i;
        Message obtainMessage = sauUpdateAgent.g.obtainMessage(2002);
        obtainMessage.obj = str;
        obtainMessage.arg1 = 2080374784;
        obtainMessage.sendToTarget();
    }

    public String c() {
        qdo qdo;
        if (isSupportSauRequest()) {
            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.h.get(this.i);
            if (appUpdateInfo != null) {
                return appUpdateInfo.m;
            }
            return null;
        } else if (!isSupportSau() || (qdo = this.d.b) == null) {
            return null;
        } else {
            return qdo.e;
        }
    }

    public long d() {
        qdo qdo;
        if (isSupportSauRequest()) {
            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.h.get(this.i);
            if (appUpdateInfo != null) {
                return appUpdateInfo.i;
            }
            return -1;
        } else if (!isSupportSau() || (qdo = this.d.b) == null) {
            return -1;
        } else {
            return (long) qdo.f;
        }
    }

    public int e() {
        qdo qdo;
        if (isSupportSauRequest()) {
            return this.c.c(this.i);
        }
        if (!isSupportSau() || (qdo = this.d.b) == null) {
            return -1;
        }
        return qdo.c;
    }

    public String f() {
        qdo qdo;
        if (isSupportSauRequest()) {
            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.h.get(this.i);
            if (appUpdateInfo != null) {
                return appUpdateInfo.l;
            }
            return null;
        } else if (!isSupportSau() || (qdo = this.d.b) == null) {
            return null;
        } else {
            return qdo.d;
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        Activity activity;
        Context context = this.b;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.finish();
            Toast.makeText(this.b, R$string.sau_dialog_upgrade_installing, 0).show();
        }
    }

    private void a(int i) {
        SauUpdateAgent sauUpdateAgent = this.c;
        sauUpdateAgent.e = this.r;
        sauUpdateAgent.g.sendEmptyMessage(1004);
        SauUpdateAgent sauUpdateAgent2 = this.c;
        String str = this.i;
        Message obtainMessage = sauUpdateAgent2.g.obtainMessage(2001);
        obtainMessage.obj = str;
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }

    public boolean a() {
        qdo qdo;
        if (!isSupportSauRequest()) {
            return isSupportSau() && (qdo = this.d.b) != null && qdo.g == 1;
        }
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.h.get(this.i);
        return appUpdateInfo != null && appUpdateInfo.d == 1;
    }

    /* access modifiers changed from: private */
    public g8b a(z7b z7b, int i) {
        Window window;
        String f = f();
        String c = c();
        String a2 = a(d());
        g8b createSauAlertDialog = createSauAlertDialog(this.b);
        z3l.a(s, "sauAlertDialog =" + createSauAlertDialog);
        if (i == 0) {
            if (k()) {
                createSauAlertDialog.setNetworkPrompt(1);
            } else {
                createSauAlertDialog.setNetworkPrompt(0);
            }
            if (a()) {
                createSauAlertDialog.setButtonType(8);
            } else {
                createSauAlertDialog.setButtonType(9);
            }
        } else {
            createSauAlertDialog.setNetworkPrompt(2);
            if (a()) {
                createSauAlertDialog.setButtonType(6);
            } else {
                createSauAlertDialog.setButtonType(7);
            }
        }
        createSauAlertDialog.setVersionName(f);
        createSauAlertDialog.setSizeStr(a2);
        createSauAlertDialog.setUpdateDescription(c);
        if (this.g != null) {
            z3l.a(s, "setTitle");
            createSauAlertDialog.getDialog().setTitle(this.g);
        }
        createSauAlertDialog.setOnButtonClickListener(new g8b.a(i, z7b, createSauAlertDialog) { // from class: com.oplus.aiunit.vision.j8b
            public final /* synthetic */ int b;
            public final /* synthetic */ z7b c;
            public final /* synthetic */ g8b d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.vision.g8b.a
            public final void onClick(int i2) {
                l8b.this.a(this.b, this.c, this.d, i2);
            }
        });
        createSauAlertDialog.setOnCancelListener(new DialogInterface.OnCancelListener(z7b, i) { // from class: com.oplus.aiunit.vision.k8b
            public final /* synthetic */ int b;
            public final /* synthetic */ z7b c;

            {
                this.b = r3;
                this.c = r2;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                l8b.this.a(this.b, this.c, dialogInterface);
            }
        });
        if (!(this.b instanceof Activity)) {
            Dialog dialog = createSauAlertDialog.getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return null;
            }
            if (this.k != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = this.k.floatValue();
                window.setAttributes(attributes);
            }
            Integer num = this.l;
            if (num != null) {
                window.addFlags(num.intValue());
            }
            if (this.m != Integer.MIN_VALUE) {
                StringBuilder d = h19.d("this app set a custom windoe-type : ");
                d.append(this.m);
                z3l.a(s, d.toString());
                window.setType(this.m);
            } else if (this.n == null) {
                window.setType(2038);
            }
            if (this.n != null) {
                window.getAttributes().token = this.n;
            }
        }
        return createSauAlertDialog;
    }

    /* access modifiers changed from: private */
    public void a(int i, z7b z7b, g8b g8b, int i2) {
        if (i2 == -2) {
            this.c.e = null;
            if (i == 0) {
                if (z7b != null) {
                    z7b.onClickDownloadAndInstallNegativeButton();
                }
            } else if (z7b != null) {
                z7b.onClickOnlyInstallNegativeButton();
            }
            g8b.dismiss();
            if (!a()) {
                Process.killProcess(Process.myPid());
            }
        } else if (i2 == -1) {
            this.b.getSharedPreferences("sau_aar_update_dialog_record", 0).edit().putInt("sp_last_pop_update_dialog", 0).apply();
            if (i == 0) {
                if (z7b != null) {
                    z7b.onClickDownloadAndInstallPositiveButton();
                }
                m();
                n8b createSauWaitProgressDialog = createSauWaitProgressDialog(this.b);
                Context context = this.b;
                if ((context instanceof Activity) && !((Activity) context).isFinishing() && !a() && this.i.equals(this.b.getPackageName())) {
                    createSauWaitProgressDialog.show();
                }
                if (this.i.equals(this.b.getPackageName())) {
                    this.f = true;
                }
                g8b.dismiss();
                return;
            }
            this.c.e = null;
            if (z7b != null) {
                z7b.onClickOnlyInstallPositiveButton();
            }
            l();
            g8b.dismiss();
            if (this.i.equals(this.b.getPackageName())) {
                b();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(int i, z7b z7b, DialogInterface dialogInterface) {
        z3l.a(s, "onCancel");
        this.c.e = null;
        if (i == 0) {
            if (z7b != null) {
                z7b.onClickDownloadAndInstallNegativeButton();
            }
        } else if (z7b != null) {
            z7b.onClickOnlyInstallNegativeButton();
        }
    }

    private String a(long j) {
        String[] strArr = {"B", "KB", "MB", "GB"};
        double d = (double) j;
        int i = 0;
        while (d >= 1024.0d) {
            d /= 1024.0d;
            i++;
        }
        return (((float) Math.round(d * 10.0d)) / 10.0f) + strArr[i];
    }
}
