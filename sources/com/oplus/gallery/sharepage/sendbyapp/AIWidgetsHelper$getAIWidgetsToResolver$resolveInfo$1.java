package com.oplus.gallery.sharepage.sendbyapp;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWidgetsHelper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1", "Landroid/content/pm/ResolveInfo;", "Landroid/content/pm/PackageManager;", "pm", "", "loadLabel", "Landroid/graphics/drawable/Drawable;", "loadIcon", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIWidgetsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,361:1\n28#2:362\n*S KotlinDebug\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1\n*L\n340#1:362\n*E\n"})
/* loaded from: classes10.dex */
public final class AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1 extends ResolveInfo {
    final /* synthetic */ AIWidgetInfo $aiWidget;
    final /* synthetic */ Context $context;

    public AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1(AIWidgetInfo aIWidgetInfo, Context context) {
        this.$aiWidget = aIWidgetInfo;
        this.$context = context;
    }

    @Override // android.content.pm.ResolveInfo
    public Drawable loadIcon(PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "pm");
        Bitmap aiWidgetIconImage = this.$aiWidget.getWidgetIcon().getAiWidgetIconImage();
        Resources resources = this.$context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new BitmapDrawable(resources, aiWidgetIconImage);
    }

    @Override // android.content.pm.ResolveInfo
    public CharSequence loadLabel(PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "pm");
        return this.$aiWidget.getWidgetIcon().getAiWidgetIconTitle();
    }
}
