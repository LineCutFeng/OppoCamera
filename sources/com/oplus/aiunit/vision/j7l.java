package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.heytap.msp.push.mode.MessageStat;
import com.oplus.aiunit.vision.j9i;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class j7l {
    public static final boolean a(DynamicVisibility dynamicVisibility) {
        Intrinsics.checkNotNullParameter(dynamicVisibility, "<this>");
        if (dynamicVisibility == DynamicVisibility.SHOW || dynamicVisibility == DynamicVisibility.SHOW_IMMEDIATELY) {
            return true;
        }
        return false;
    }

    public static boolean b(Context context, List list) {
        boolean z;
        boolean z2;
        LinkedList<MessageStat> linkedList = new LinkedList();
        linkedList.addAll(list);
        StringBuilder sb = new StringBuilder("isSupportStatisticByMcs:");
        j9i j9i = j9i.a.f5815a;
        j9i.getClass();
        String f = j9i.f(context);
        if (!r9n.d(context, f) || r9n.b(context, f) < 1017) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(",list size:");
        sb.append(linkedList.size());
        x7i.a(sb.toString());
        if (linkedList.size() > 0) {
            j9i.getClass();
            String f2 = j9i.f(context);
            if (!r9n.d(context, f2) || r9n.b(context, f2) < 1017) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                try {
                    Intent intent = new Intent();
                    j9i.getClass();
                    intent.setAction(j9i.h(context));
                    intent.setPackage(j9i.f(context));
                    intent.putExtra("appPackage", context.getPackageName());
                    intent.putExtra("type", MessageConstant$CommandId.COMMAND_STATISTIC);
                    intent.putExtra(GalleryOpenProvider.COLUMN_COUNT, linkedList.size());
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (MessageStat messageStat : linkedList) {
                        arrayList.add(messageStat.toJsonObject());
                    }
                    intent.putStringArrayListExtra("list", arrayList);
                    context.startService(intent);
                    return true;
                } catch (Exception e) {
                    x7i.d("statisticMessage--Exception" + e.getMessage());
                }
            }
        }
        return false;
    }
}
