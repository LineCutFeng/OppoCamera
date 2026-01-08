package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopupWindowExt.kt */
/* loaded from: classes9.dex */
public final class mjh {
    public static void a(COUIPopupListWindow cOUIPopupListWindow, View view, ArrayList arrayList, Function2 function2) {
        Activity activity;
        boolean z;
        kjh kjh = kjh.INSTANCE;
        Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "<this>");
        Intrinsics.checkNotNullParameter(view, "anchor");
        Intrinsics.checkNotNullParameter(arrayList, "items");
        Intrinsics.checkNotNullParameter(kjh, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "onItemClick");
        cOUIPopupListWindow.setItemList(arrayList);
        cOUIPopupListWindow.setOnItemClickListener(new zd0(1, function2, arrayList));
        cOUIPopupListWindow.setOnDismissListener(new ijh(kjh, 0));
        Context context = view.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            if (context instanceof ContextThemeWrapper) {
                Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                }
            }
            activity = null;
        }
        if (activity == null || yt4.a(activity)) {
            kg8.H("PopupWindow", 3, ljh.INSTANCE);
            return;
        }
        cOUIPopupListWindow.show(view);
        cOUIPopupListWindow.setAttachedInDecor(false);
        if (cOUIPopupListWindow.getHeight() > Integer.MAX_VALUE) {
            cOUIPopupListWindow.getListView().setVerticalScrollBarEnabled(true);
            z = true;
        } else {
            z = false;
        }
        if (cOUIPopupListWindow.getWidth() > Integer.MAX_VALUE) {
            cOUIPopupListWindow.getListView().setHorizontalScrollBarEnabled(true);
            z = true;
        }
        if (z) {
            cOUIPopupListWindow.update(view, ((Number) tgc.s(Integer.MAX_VALUE, Integer.valueOf(cOUIPopupListWindow.getWidth()))).intValue(), ((Number) tgc.s(Integer.MAX_VALUE, Integer.valueOf(cOUIPopupListWindow.getHeight()))).intValue());
        }
    }
}
