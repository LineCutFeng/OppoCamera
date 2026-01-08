package com.coui.appcompat.baseview.util;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.coui.appcompat.log.COUILog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FoldSettingsHelper.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX.¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/coui/appcompat/baseview/util/FoldSettingsHelper;", "", "()V", "SYSTEM_FOLDING_MODE_CLOSE", "", "SYSTEM_FOLDING_MODE_KEY", "", "SYSTEM_FOLDING_MODE_OPEN", "SYSTEM_FOLDING_MODE_UNSUPPORTED", "TAG", "appContext", "Landroid/content/Context;", "foldObservers", "Ljava/util/ArrayList;", "Lcom/coui/appcompat/baseview/util/FoldSettingsHelper$FoldSettingsObserver;", "Lkotlin/collections/ArrayList;", "foldStatus", "getFoldStatus", "()I", "setFoldStatus", "(I)V", "isSupportFoldScreen", "", "()Z", "observer", "Landroid/database/ContentObserver;", "init", "", "context", "registerFoldObserver", "unregisterFoldObserver", "FoldSettingsObserver", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FoldSettingsHelper {
    public static final int SYSTEM_FOLDING_MODE_CLOSE = 0;
    public static final String SYSTEM_FOLDING_MODE_KEY = "oplus_system_folding_mode";
    public static final int SYSTEM_FOLDING_MODE_OPEN = 1;
    public static final int SYSTEM_FOLDING_MODE_UNSUPPORTED = -1;
    private static final String TAG = "FoldSettingsHelper";
    private static Context appContext;
    private static ContentObserver observer;
    public static final FoldSettingsHelper INSTANCE = new FoldSettingsHelper();
    private static int foldStatus = -1;
    private static final ArrayList<FoldSettingsObserver> foldObservers = new ArrayList<>();

    /* compiled from: FoldSettingsHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/coui/appcompat/baseview/util/FoldSettingsHelper$FoldSettingsObserver;", "", "observe", "", "foldStatus", "", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface FoldSettingsObserver {
        void observe(int i);
    }

    private FoldSettingsHelper() {
    }

    public final int getFoldStatus() {
        return foldStatus;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        appContext = applicationContext;
        if (applicationContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            applicationContext = null;
        }
        foldStatus = Settings.Global.getInt(applicationContext.getContentResolver(), SYSTEM_FOLDING_MODE_KEY, -1);
    }

    public final boolean isSupportFoldScreen() {
        if (foldStatus != -1) {
            return true;
        }
        return false;
    }

    public final void registerFoldObserver(FoldSettingsObserver foldSettingsObserver) {
        Intrinsics.checkNotNullParameter(foldSettingsObserver, "observer");
        if (observer == null) {
            FoldSettingsHelper$registerFoldObserver$1 foldSettingsHelper$registerFoldObserver$1 = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.coui.appcompat.baseview.util.FoldSettingsHelper$registerFoldObserver$1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    super.onChange(z);
                    FoldSettingsHelper foldSettingsHelper = FoldSettingsHelper.INSTANCE;
                    Context context = FoldSettingsHelper.appContext;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context = null;
                    }
                    foldSettingsHelper.setFoldStatus(Settings.Global.getInt(context.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY, -1));
                    COUILog.d("FoldSettingsHelper", "FoldSettings.onChange=" + foldSettingsHelper.getFoldStatus());
                    for (FoldSettingsHelper.FoldSettingsObserver foldSettingsObserver2 : FoldSettingsHelper.foldObservers) {
                        foldSettingsObserver2.observe(FoldSettingsHelper.INSTANCE.getFoldStatus());
                    }
                }
            };
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(SYSTEM_FOLDING_MODE_KEY), false, foldSettingsHelper$registerFoldObserver$1);
            observer = foldSettingsHelper$registerFoldObserver$1;
        }
        foldObservers.add(foldSettingsObserver);
    }

    public final void setFoldStatus(int i) {
        foldStatus = i;
    }

    public final void unregisterFoldObserver(FoldSettingsObserver foldSettingsObserver) {
        Intrinsics.checkNotNullParameter(foldSettingsObserver, "observer");
        ArrayList<FoldSettingsObserver> arrayList = foldObservers;
        arrayList.remove(foldSettingsObserver);
        if (arrayList.isEmpty()) {
            ContentObserver contentObserver = observer;
            if (contentObserver != null) {
                Context context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                context.getContentResolver().unregisterContentObserver(contentObserver);
            }
            observer = null;
        }
    }
}
