package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisplayUtils.kt */
/* loaded from: classes4.dex */
public final class km5 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6378a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;

    public km5(Context context) {
        this.f6378a = context;
    }

    public final void a() {
        Object obj;
        boolean z;
        Context context = this.f6378a;
        if (context == null) {
            Log.e("PAINT:DisplayUtils", "mContext is null");
        }
        if (context != null) {
            obj = context.getSystemService(IndexProtocol.CONFIG_DISPLAY);
        } else {
            obj = null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        Display display = ((DisplayManager) obj).getDisplay(0);
        Intrinsics.checkNotNullExpressionValue(display, "displayManager.getDisplay(DEFAULT_DISPLAY)");
        Display.Mode[] supportedModes = display.getSupportedModes();
        Intrinsics.checkNotNullExpressionValue(supportedModes, "modes");
        if (supportedModes.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b = supportedModes[0].getPhysicalWidth();
            this.c = supportedModes[0].getPhysicalHeight();
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            this.b = displayMetrics.widthPixels;
            this.c = displayMetrics.heightPixels;
        }
        this.f = display.getRefreshRate();
        StringBuilder sb = new StringBuilder("surface resolution: ");
        sb.append(this.b);
        sb.append(' ');
        ci5.a(sb, this.c, "PAINT:DisplayUtils");
        int i = this.b;
        int i2 = this.c;
        if (i > i2) {
            this.d = i2;
            this.e = i;
            return;
        }
        this.d = i;
        this.e = i2;
    }
}
