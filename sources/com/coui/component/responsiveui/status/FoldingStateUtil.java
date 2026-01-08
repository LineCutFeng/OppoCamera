package com.coui.component.responsiveui.status;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.coui.component.responsiveui.ResponsiveUILog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FoldingStateUtil.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\r"}, d2 = {"Lcom/coui/component/responsiveui/status/FoldingStateUtil;", "", "Landroid/content/Context;", "context", "Landroid/database/ContentObserver;", "observer", "", "registerFoldingStateObserver", "unregisterFoldingStateObserver", "Lcom/coui/component/responsiveui/status/FoldingState;", "getFoldingState", "<init>", "()V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FoldingStateUtil {
    public static final FoldingStateUtil INSTANCE = new FoldingStateUtil();

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1344a;

    static {
        boolean z;
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        if (responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("FoldingStateUtil", 3)) {
            z = true;
        } else {
            z = false;
        }
        f1344a = z;
    }

    @JvmStatic
    public static final FoldingState getFoldingState(Context context) {
        FoldingState foldingState;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = Settings.Global.getInt(context.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY, -1);
        if (i == 0) {
            foldingState = FoldingState.FOLD;
        } else if (i != 1) {
            foldingState = FoldingState.UNKNOWN;
        } else {
            foldingState = FoldingState.UNFOLD;
        }
        if (f1344a) {
            Log.d("FoldingStateUtil", "[getFoldingState]: " + foldingState);
        }
        return foldingState;
    }

    @JvmStatic
    public static final void registerFoldingStateObserver(Context context, ContentObserver contentObserver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentObserver, "observer");
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY), false, contentObserver);
    }

    @JvmStatic
    public static final void unregisterFoldingStateObserver(Context context, ContentObserver contentObserver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentObserver, "observer");
        context.getContentResolver().unregisterContentObserver(contentObserver);
    }
}
