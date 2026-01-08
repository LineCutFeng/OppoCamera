package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.download.api.AIDownload;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIUnitFeatureConfigHelper.kt */
@SourceDebugExtension({"SMAP\nAIUnitFeatureConfigHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitFeatureConfigHelper.kt\ncom/oplus/gallery/business_lib/aiunitdownload/AIUnitFeatureConfigHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,190:1\n29#2:191\n29#2:193\n29#2:195\n29#2:197\n29#2:199\n29#2:201\n29#2:203\n29#2:205\n81#3:192\n81#3:194\n81#3:196\n81#3:198\n81#3:200\n81#3:202\n81#3:204\n81#3:206\n*S KotlinDebug\n*F\n+ 1 AIUnitFeatureConfigHelper.kt\ncom/oplus/gallery/business_lib/aiunitdownload/AIUnitFeatureConfigHelper\n*L\n61#1:191\n74#1:193\n94#1:195\n98#1:197\n115#1:199\n132#1:201\n143#1:203\n151#1:205\n61#1:192\n74#1:194\n94#1:196\n98#1:198\n115#1:200\n132#1:202\n143#1:204\n151#1:206\n*E\n"})
/* loaded from: classes8.dex */
public final class mh {

    /* compiled from: AIUnitFeatureConfigHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isGlobalDepSupported;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isGlobalDepSupported = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<writeAIGroupPhotoDownloadConfig> isGlobalDepSupported=" + this.$isGlobalDepSupported;
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    @JvmStatic
    public static final void a(Context context) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        th = 0;
        int state = AISettings.getDetectData$default(context, "aigc_segmentation", th, 4, th).getState();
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
                yla.n4(state);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        StringBuilder a2 = be8.a("[writeAIEliminateDetectState] state:", state, ", cost time:");
        kg8 kg8 = kg8.f6299a;
        wy5.a(currentTimeMillis, a2, "ms", "AIUnitFeatureConfigHelper", th);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    @JvmStatic
    public static final void b(Context context) {
        String str;
        DownloadType downloadType;
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (bq4.e("is_support_passers_eliminate", false, 6)) {
            str = SceneName.AI_INTERACT_SEGMENT;
        } else {
            str = SceneName.CLOUD_AI_REMOVE;
        }
        th = 0;
        SceneData sceneData$default = AISettings.getSceneData$default(context, str, th, 4, th);
        if (sceneData$default != null) {
            downloadType = sceneData$default.getDownloadType();
        } else {
            downloadType = th;
        }
        if (downloadType == DownloadType.DOWNLOAD_LOST) {
            z = true;
        } else {
            z = false;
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
                yla.o3(z);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        if (downloadType == DownloadType.DOWNLOAD_NEW) {
            z2 = true;
        }
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication2 = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication2 = th;
        }
        if (galleryApplication2 != null) {
            autoCloseable2 = galleryApplication2.a(yla.class);
        } else {
            autoCloseable2 = th;
        }
        yla = (yla) autoCloseable2;
        if (yla != null) {
            try {
                yla.p8(z2);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        StringBuilder sb = new StringBuilder("[writePasserbyDownloadConfig] detectName:");
        sb.append(str);
        sb.append(", downloadType:");
        sb.append(downloadType);
        sb.append(", needDownload:");
        cm0.b(sb, z, ", needUpdate:", z2, ", cost time:");
        kg8 kg8 = kg8.f6299a;
        wy5.a(currentTimeMillis, sb, "ms", "AIUnitFeatureConfigHelper", th);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    @JvmStatic
    public static final void c(Context context) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        yla yla;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        GalleryApplication galleryApplication3;
        AutoCloseable autoCloseable3;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        boolean isGlobalDepSupported = AISettings.isGlobalDepSupported(context);
        kg8.c("AIUnitFeatureConfigHelper", 3, new a(isGlobalDepSupported));
        boolean z2 = false;
        th = 0;
        if (!isGlobalDepSupported) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication3 = (GalleryApplication) applicationContext;
            } else {
                galleryApplication3 = th;
            }
            if (galleryApplication3 != null) {
                autoCloseable3 = galleryApplication3.a(yla.class);
            } else {
                autoCloseable3 = th;
            }
            yla = (yla) autoCloseable3;
            if (yla != null) {
                try {
                    yla.p4(false);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        } else {
            DetectData detectData$default = AISettings.getDetectData$default(context, GroupPhotoDetectorConstant.DETECT_NAME, th, 4, th);
            if (detectData$default.getState() == 4 || detectData$default.getState() == 6) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Context applicationContext2 = context.getApplicationContext();
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication2 = th;
                }
                if (galleryApplication2 != null) {
                    autoCloseable2 = galleryApplication2.a(yla.class);
                } else {
                    autoCloseable2 = th;
                }
                yla = (yla) autoCloseable2;
                if (yla != null) {
                    try {
                        yla.p4(false);
                        Unit unit2 = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            } else {
                boolean isDownloadSupport = AIDownload.isDownloadSupport(context);
                if (isDownloadSupport && z) {
                    z2 = true;
                }
                Context applicationContext3 = context.getApplicationContext();
                if (applicationContext3 instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext3;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.p4(z2);
                        Unit unit3 = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                StringBuilder b = nx9.b("[writeAIGroupPhotoDownloadConfig] detectName:best_face, isGlobalDepSupported=", isGlobalDepSupported, ", needDownloadModel:", z, ", isDownloadSupport=");
                b.append(isDownloadSupport);
                b.append(" isNeedDownloadResult=");
                b.append(z2);
                b.append(" cost time:");
                b.append(System.currentTimeMillis() - currentTimeMillis);
                zr2.e(b, "ms", "AIUnitFeatureConfigHelper", th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    @JvmStatic
    public static final void d(Context context) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        th = 0;
        boolean isSupport = AISettings.getDetectData$default(context, DetectName.VISION_IMAGE_PASSERBY_RECOGNITION, th, 4, th).isSupport();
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
                yla.c8(isSupport);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        StringBuilder a2 = ddo.a("[writePasserbyConfig] isSupportPassersEliminate:", isSupport, ", cost time:");
        kg8 kg8 = kg8.f6299a;
        wy5.a(currentTimeMillis, a2, "ms", "AIUnitFeatureConfigHelper", th);
    }
}
