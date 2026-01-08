package com.color.widget;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.oplus.aiunit.vision.kg8;

/* loaded from: classes5.dex */
public class ColorGalleryLoadIconHelper {
    private static final String TAG = "ColorGalleryLoadIconHelper";

    private ColorGalleryLoadIconHelper(Context context) {
    }

    public static ColorGalleryLoadIconHelper getInstance(Context context) {
        kg8.n(TAG, "getInstance,No ColorGalleryLoadIconHelper in system");
        return null;
    }

    private boolean isMultiApp(ResolveInfo resolveInfo) {
        return false;
    }

    public ColorItem getColorItem(ResolveInfo resolveInfo) {
        return null;
    }

    public Drawable loadUxIcon(ResolveInfo resolveInfo) {
        return null;
    }

    public void updateUserHandle(UserHandle userHandle) {
    }
}
