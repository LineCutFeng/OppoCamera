package com.oplus.aiunit.vision;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AdapterView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ActivityExt.kt */
@SourceDebugExtension({"SMAP\nActivityExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityExt.kt\ncom/oplus/gallery/sharepage/moreshare/ext/ActivityExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1855#2,2:64\n*S KotlinDebug\n*F\n+ 1 ActivityExt.kt\ncom/oplus/gallery/sharepage/moreshare/ext/ActivityExtKt\n*L\n35#1:64,2\n*E\n"})
/* loaded from: classes10.dex */
public final class et {
    public static final COUIPopupListWindow a(FragmentActivity fragmentActivity, ResolveInfo resolveInfo, View view, Function1 function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        String str = null;
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = fragmentActivity.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        ColorStateList valueOf = ColorStateList.valueOf(ContextCompat.getColor(fragmentActivity, R$color.coui_color_label_primary));
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        HashMap hashMap = k6k.b;
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo != null) {
            str = activityInfo.packageName;
        }
        List<ResolveInfo> list = (List) hashMap.get(str);
        if (list != null) {
            for (ResolveInfo resolveInfo2 : list) {
                CharSequence loadLabel = resolveInfo2.loadLabel(packageManager);
                Intrinsics.checkNotNullExpressionValue(loadLabel, "loadLabel(...)");
                Drawable loadIcon = resolveInfo2.loadIcon(packageManager);
                if (loadLabel.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && loadIcon != null) {
                    PopupListItem build = new PopupListItem.Builder().setTitle(loadLabel.toString()).setIcon(loadIcon).setForceTint(0).build();
                    build.setTitleColorList(valueOf);
                    Intrinsics.checkNotNull(build);
                    arrayList.add(build);
                }
            }
        }
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(fragmentActivity);
        cOUIPopupListWindow.setItemList(arrayList);
        cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(cOUIPopupListWindow) { // from class: com.oplus.aiunit.vision.dt
            public final /* synthetic */ COUIPopupListWindow b;

            {
                this.b = r2;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                Function1 function12 = Function1.this;
                Intrinsics.checkNotNullParameter(function12, "$onItemClick");
                COUIPopupListWindow cOUIPopupListWindow2 = this.b;
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow2, "$this_apply");
                function12.invoke(Integer.valueOf(i));
                cOUIPopupListWindow2.dismiss();
            }
        });
        if (cOUIPopupListWindow.isShowing()) {
            cOUIPopupListWindow.dismiss();
        }
        cOUIPopupListWindow.show(view);
        return cOUIPopupListWindow;
    }
}
