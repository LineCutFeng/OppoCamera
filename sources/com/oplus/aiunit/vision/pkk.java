package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.service.chooser.ChooserTarget;
import androidx.annotation.Nullable;
import com.oplus.shortcuts.chooser.DisplayResolveInfo;
import com.oplus.shortcuts.chooser.SelectableTargetInfo;
import com.oplus.shortcuts.chooser.TargetInfo;
import com.oplus.wrapper.app.prediction.AppTarget;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: ShortcutSelectionLogic.java */
/* loaded from: classes11.dex */
public final class pkk {

    /* renamed from: a  reason: collision with root package name */
    public final okk f8543a = new okk();

    public static boolean b(TargetInfo targetInfo, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            TargetInfo targetInfo2 = (TargetInfo) arrayList.get(i);
            if (targetInfo.isSimilar(targetInfo2)) {
                if (targetInfo.isPinned() == targetInfo2.isPinned()) {
                    return false;
                } else {
                    arrayList.set(i, targetInfo);
                    return true;
                }
            }
        }
        int size = arrayList.size();
        float modifiedScore = targetInfo.getModifiedScore();
        for (int i2 = 0; i2 < Math.min(size, 12); i2++) {
            TargetInfo targetInfo3 = (TargetInfo) arrayList.get(i2);
            if (targetInfo3 == null) {
                arrayList.set(i2, targetInfo);
                return true;
            } else if (modifiedScore > targetInfo3.getModifiedScore()) {
                arrayList.add(i2, targetInfo);
                return true;
            }
        }
        if (size >= 12) {
            return false;
        }
        arrayList.add(targetInfo);
        return true;
    }

    public final void a(@Nullable DisplayResolveInfo displayResolveInfo, float f, List list, boolean z, HashMap hashMap, HashMap hashMap2, Context context, Intent intent, Intent intent2, ArrayList arrayList) {
        int i;
        ShortcutInfo shortcutInfo;
        Intent intent3;
        ResolveInfo resolveInfo;
        if (!list.isEmpty()) {
            Collections.sort(list, this.f8543a);
            if (z) {
                i = 3;
            } else {
                i = 2;
            }
            int min = Math.min(list.size(), i);
            float f2 = 0.0f;
            for (int i2 = 0; i2 < min; i2++) {
                ChooserTarget chooserTarget = (ChooserTarget) list.get(i2);
                float score = chooserTarget.getScore() * f;
                if (i2 > 0 && score >= f2) {
                    score = 0.95f * f2;
                }
                if (z) {
                    shortcutInfo = (ShortcutInfo) hashMap.get(chooserTarget);
                } else {
                    shortcutInfo = null;
                }
                if (shortcutInfo != null && shortcutInfo.isPinned()) {
                    score += 1000.0f;
                }
                if (displayResolveInfo == null) {
                    Intent intent4 = new Intent(intent);
                    intent4.setComponent(chooserTarget.getComponentName());
                    intent4.putExtras(chooserTarget.getIntentExtras());
                    intent3 = intent4;
                    resolveInfo = context.getPackageManager().resolveActivity(intent4, PackageManager.ResolveInfoFlags.of(128));
                } else {
                    resolveInfo = null;
                    intent3 = displayResolveInfo.getResolvedIntent();
                }
                TargetInfo newSelectableTargetInfo = SelectableTargetInfo.newSelectableTargetInfo(displayResolveInfo, resolveInfo, intent3, chooserTarget.getComponentName(), chooserTarget.getTitle(), chooserTarget.getIcon(), chooserTarget.getIntentExtras(), score, shortcutInfo, (AppTarget) hashMap2.get(chooserTarget), intent2);
                if (newSelectableTargetInfo != null) {
                    b(newSelectableTargetInfo, arrayList);
                    f2 = score;
                }
            }
        }
    }
}
