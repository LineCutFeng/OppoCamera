package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoMosaicConfigHelper.kt */
@SourceDebugExtension({"SMAP\nAutoMosaicConfigHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoMosaicConfigHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/mosaic/AutoMosaicConfigHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,63:1\n29#2:64\n81#3:65\n*S KotlinDebug\n*F\n+ 1 AutoMosaicConfigHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/mosaic/AutoMosaicConfigHelper\n*L\n53#1:64\n53#1:65\n*E\n"})
/* loaded from: classes10.dex */
public final class yf1 {

    /* compiled from: AutoMosaicConfigHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ DownloadType $downloadType;
        final /* synthetic */ Integer $isSupport;
        final /* synthetic */ boolean $needDownload;
        final /* synthetic */ boolean $needUpdate;
        final /* synthetic */ boolean $privacyAvailable;
        final /* synthetic */ boolean $realSupport;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(DownloadType downloadType, Integer num, boolean z, boolean z2, boolean z3, boolean z4, long j) {
            super(0);
            this.$downloadType = downloadType;
            this.$isSupport = num;
            this.$privacyAvailable = z;
            this.$realSupport = z2;
            this.$needDownload = z3;
            this.$needUpdate = z4;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[writeAutoMosaicDownloadConfig] downloadType:");
            sb.append(this.$downloadType);
            sb.append(", support:");
            sb.append(this.$isSupport);
            sb.append(", privacyAvailable:");
            sb.append(this.$privacyAvailable);
            sb.append(", realSupport：");
            sb.append(this.$realSupport);
            sb.append(", needDownload:");
            sb.append(this.$needDownload);
            sb.append(", needUpdate:");
            sb.append(this.$needUpdate);
            sb.append(", cost time:");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    @JvmStatic
    public static final void a(Context context) {
        Integer num;
        DownloadType downloadType;
        boolean z;
        boolean z2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        th = 0;
        SceneData sceneData$default = AISettings.getSceneData$default(context, SceneName.AI_PRIVACY_MOSAIC, th, 4, th);
        if (sceneData$default != null) {
            num = Integer.valueOf(sceneData$default.getSupport());
        } else {
            num = th;
        }
        if (sceneData$default != null) {
            downloadType = sceneData$default.getDownloadType();
        } else {
            downloadType = th;
        }
        boolean z3 = false;
        boolean e = bq4.e("is_agree_ai_unit_privacy", false, 4);
        if (downloadType == DownloadType.DOWNLOAD_LOST || ((num == null || num.intValue() != 1) && !e)) {
            z = true;
        } else {
            z = false;
        }
        if (downloadType == DownloadType.DOWNLOAD_NEW) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((num != null && num.intValue() == 1) || ((num == null || num.intValue() != 1) && !e)) {
            z3 = true;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.k0(z3);
                yla.f7(z);
                yla.C4(z2);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.i("AutoMosaicConfigHelper", new a(downloadType, num, e, z3, z, z2, currentTimeMillis), 2);
    }
}
