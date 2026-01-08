package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.oplus.touchnode.OplusTouchNodeManager;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IPESettingManager.kt */
/* loaded from: classes4.dex */
public final class eha {

    /* compiled from: IPESettingManager.kt */
    /* loaded from: classes4.dex */
    public interface a {
        void onStylusConnectionChange();
    }

    /* compiled from: IPESettingManager.kt */
    /* loaded from: classes4.dex */
    public static final class b extends ContentObserver {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<a> f3686a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "listener");
            this.f3686a = new WeakReference<>(aVar);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            a aVar = this.f3686a.get();
            if (aVar != null) {
                aVar.onStylusConnectionChange();
            }
        }
    }

    public static boolean a(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = Settings.Global.getInt(context.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY, -1);
        zr2.c("mode: ", i2, Toolkit.TAG);
        if (i2 == -1) {
            return true;
        }
        if (i2 == 1) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            Log.i(Toolkit.TAG, "get stylus status with touch node: " + i);
            Class<?> cls = Class.forName("com.oplus.touchnode.OplusTouchNodeManager");
            Class<?> cls2 = Integer.TYPE;
            Object invoke = cls.getDeclaredMethod("readNodeFileByDevice", cls2, cls2).invoke(OplusTouchNodeManager.getInstance(), Integer.valueOf(i), 32);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            String str = (String) invoke;
            Log.d(Toolkit.TAG, "status: " + str);
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), "1")) {
                return true;
            }
        } catch (Exception unused) {
            Log.e(Toolkit.TAG, "get OplusTouchNodeManager class or readNodeFileByDevice method failed");
        }
        Log.d(Toolkit.TAG, "current screen not supported");
        return false;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Log.i(Toolkit.TAG, "get stylus status with ipe_pencil_connect_state");
        if (Settings.Global.getInt(context.getContentResolver(), "ipe_pencil_connect_state", 0) == 2) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context) {
        if (context != null) {
            if (TextUtils.isEmpty("com.oplus.ipemanager.action.pencil_setting_from_notes")) {
                Log.e(Toolkit.TAG, "checkActionIsSupport input param error!");
            } else {
                try {
                    if (new Intent("com.oplus.ipemanager.action.pencil_setting_from_notes").resolveActivity(context.getApplicationContext().getPackageManager()) != null) {
                        return true;
                    }
                } catch (Exception e) {
                    df1.a(e, new StringBuilder("checkActionIsSupport failed: "), Toolkit.TAG);
                }
            }
        }
        return false;
    }

    public static void d(Context context) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("com.oplus.ipemanager.action.pencil_setting_from_notes");
            intent.setPackage("com.oplus.ipemanager");
            if (context != null) {
                context.startActivity(intent);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            Log.e(Toolkit.TAG, "turnToQuickPaintSettingPage failed: " + r2.getMessage());
        }
    }
}
