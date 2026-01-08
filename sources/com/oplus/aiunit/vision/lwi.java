package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Process;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.resolver.OplusGalleryLoadIconHelper;
import com.oplus.widget.OplusItem;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResolveInfoLoader.kt */
/* loaded from: classes10.dex */
public final class lwi {

    /* renamed from: a  reason: collision with root package name */
    public final wsb f6949a;
    public final iwh b;

    /* compiled from: ResolveInfoLoader.kt */
    /* loaded from: classes10.dex */
    public final class a implements ecb<ys> {

        /* renamed from: a  reason: collision with root package name */
        public final Intent f6950a;
        public final ResolveInfo b;
        public final /* synthetic */ lwi c;

        public a(lwi lwi, Intent intent, ResolveInfo resolveInfo) {
            Intrinsics.checkNotNullParameter(intent, "originIntent");
            Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
            this.c = lwi;
            this.f6950a = intent;
            this.b = resolveInfo;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final ys e(fcb fcb) {
            OplusItem oplusItem;
            BitmapDrawable bitmapDrawable;
            CharSequence charSequence;
            String str;
            String str2;
            PackageManager packageManager;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            qi8.d("getIconItem");
            int threadPriority = Process.getThreadPriority(Process.myTid());
            Process.setThreadPriority(-2);
            ResolveInfo resolveInfo = this.b;
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            String str3 = activityInfo.applicationInfo.packageName + activityInfo.name;
            wsb wsb = this.c.f6949a;
            ys ysVar = null;
            if (wsb != null) {
                Intrinsics.checkNotNullParameter(resolveInfo, "info");
                Intrinsics.checkNotNullParameter(str3, TriggerEvent.NOTIFICATION_TAG);
                Context context = wsb.f11836a;
                OplusGalleryLoadIconHelper oplusGalleryLoadIconHelper = wsb.b;
                if (oplusGalleryLoadIconHelper != null) {
                    if (context != null) {
                        packageManager = context.getPackageManager();
                    } else {
                        packageManager = null;
                    }
                    oplusItem = oplusGalleryLoadIconHelper.getOplusItem(this.f6950a, resolveInfo, packageManager);
                } else {
                    oplusItem = null;
                }
                if (!(oplusItem == null || context == null)) {
                    String str4 = resolveInfo.activityInfo.packageName;
                    boolean containsKey = k6k.b.containsKey(str4);
                    try {
                        bitmapDrawable = context.getPackageManager().getApplicationIcon(str4);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bitmapDrawable = oplusItem.getIcon();
                    }
                    Drawable icon = oplusItem.getIcon();
                    Lazy lazy = wsb.c;
                    Bitmap m = w52.m(icon, ((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue());
                    try {
                        charSequence = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str4, 0));
                        Intrinsics.checkNotNull(charSequence);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        charSequence = oplusItem.getText();
                        Intrinsics.checkNotNull(charSequence);
                    }
                    if (m != null) {
                        String label = oplusItem.getLabel();
                        if (containsKey) {
                            str2 = charSequence.toString();
                        } else {
                            str2 = oplusItem.getText();
                        }
                        if (!containsKey) {
                            bitmapDrawable = new BitmapDrawable(context.getResources(), m);
                        }
                        ysVar = new ys(label, str2, bitmapDrawable, str3, resolveInfo);
                    } else {
                        String label2 = oplusItem.getLabel();
                        if (containsKey) {
                            str = charSequence.toString();
                        } else {
                            str = oplusItem.getText();
                        }
                        if (!containsKey) {
                            bitmapDrawable = oplusItem.getIcon();
                        }
                        ysVar = new ys(label2, str, bitmapDrawable, str3, resolveInfo);
                    }
                }
            }
            Process.setThreadPriority(threadPriority);
            qi8.g();
            return ysVar;
        }
    }

    public lwi(Context context) {
        this.f6949a = new wsb(context);
        iwh d = hwh.d(ShareUtils.d, 3, null, 2);
        this.b = d;
        d.f7848a = "ResolverInfoLoader";
        d.m();
    }

    public final void a(Intent intent, ResolveInfo resolveInfo, wd8<ys> wd8) {
        Intrinsics.checkNotNullParameter(intent, "originIntent");
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(wd8, "futureListener");
        this.b.i(new a(this, intent, resolveInfo), wd8);
    }
}
