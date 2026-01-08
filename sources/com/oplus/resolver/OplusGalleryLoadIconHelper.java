package com.oplus.resolver;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.oplus.aiunit.vision.kg8;
import com.oplus.widget.OplusItem;

/* loaded from: classes11.dex */
public class OplusGalleryLoadIconHelper {
    private static final String TAG = "OplusGalleryLoadIconHelper";

    private OplusGalleryLoadIconHelper(Context context) {
    }

    public static OplusGalleryLoadIconHelper getInstance(Context context) {
        kg8.n(TAG, "getInstance():No OplusGalleryLoadIconHelper in system");
        return null;
    }

    public OplusItem getOplusItem(Intent intent, ResolveInfo resolveInfo, PackageManager packageManager) {
        return null;
    }

    public Drawable loadUxIcon(Intent intent, ResolveInfo resolveInfo) {
        return null;
    }

    public void updateUserHandle(UserHandle userHandle) {
    }
}
