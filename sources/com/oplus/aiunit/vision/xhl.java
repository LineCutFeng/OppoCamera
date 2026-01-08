package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.supertext.interfaces.ToolbarItem;
import java.util.HashMap;

/* compiled from: SuperTextDI.kt */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes5.dex */
public final class xhl {

    /* renamed from: a  reason: collision with root package name */
    public static Context f12126a;
    public static final HashMap<ToolbarItem, String> b;

    static {
        HashMap<ToolbarItem, String> hashMap = new HashMap<>();
        hashMap.put(ToolbarItem.COPY, "copy");
        hashMap.put(ToolbarItem.SHARE, "share");
        hashMap.put(ToolbarItem.SELECT_ALL, "select_all");
        hashMap.put(ToolbarItem.SEARCH, "search");
        hashMap.put(ToolbarItem.OPEN_URL, "open");
        hashMap.put(ToolbarItem.DIAL, NotificationCompat.CATEGORY_CALL);
        hashMap.put(ToolbarItem.SEND_EMAIL, "send_email");
        hashMap.put(ToolbarItem.SAVE_CONTACT, "add");
        hashMap.put(ToolbarItem.SEND_MESSAGE, "send_message");
        b = hashMap;
    }

    public static boolean a() {
        if (f12126a != null) {
            return true;
        }
        return false;
    }
}
