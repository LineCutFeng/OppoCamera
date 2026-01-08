package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.IAppDM;
import com.oplus.gallery.business_lib.api.ICloudSyncPageDM;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.api.IMainDM;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import com.oplus.gallery.business_lib.api.IPushDM;
import com.oplus.gallery.business_lib.api.IRecycleBinDM;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.api.ISettingDM;
import com.oplus.gallery.business_lib.api.ISharedAlbumPageDM;
import com.oplus.gallery.business_lib.api.ISharedSyncDM;
import com.oplus.gallery.business_lib.api.IStickerDM;
import com.oplus.gallery.business_lib.api.ISynergyDM;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import java.io.File;
import kotlin.jvm.JvmStatic;

/* compiled from: ApiDmManager.kt */
/* loaded from: classes8.dex */
public final class e01 {
    public static File a(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @JvmStatic
    public static final IAppDM b() {
        return (IAppDM) tn4.c(u6j.b, IAppDM.class);
    }

    @JvmStatic
    public static final ICloudSyncProxyDM c() {
        return (ICloudSyncProxyDM) tn4.c(u6j.b, ICloudSyncProxyDM.class);
    }

    @JvmStatic
    public static final ICloudSyncPageDM d() {
        return (ICloudSyncPageDM) tn4.c(u6j.b, ICloudSyncPageDM.class);
    }

    @JvmStatic
    public static final IMainDM e() {
        return (IMainDM) tn4.c(u6j.b, IMainDM.class);
    }

    @JvmStatic
    public static final IMediaDBSyncDM f() {
        return (IMediaDBSyncDM) tn4.c(u6j.b, IMediaDBSyncDM.class);
    }

    @JvmStatic
    public static final IPushDM g() {
        return (IPushDM) tn4.c(u6j.b, IPushDM.class);
    }

    @JvmStatic
    public static final IRecycleBinDM h() {
        return (IRecycleBinDM) tn4.c(u6j.b, IRecycleBinDM.class);
    }

    @JvmStatic
    public static final IScanDM i() {
        return (IScanDM) tn4.c(u6j.b, IScanDM.class);
    }

    @JvmStatic
    public static final ISettingDM j() {
        return (ISettingDM) tn4.c(u6j.b, ISettingDM.class);
    }

    @JvmStatic
    public static final ISharedAlbumPageDM k() {
        return (ISharedAlbumPageDM) tn4.c(u6j.b, ISharedAlbumPageDM.class);
    }

    @JvmStatic
    public static final ISharedSyncDM l() {
        return (ISharedSyncDM) tn4.c(u6j.b, ISharedSyncDM.class);
    }

    @JvmStatic
    public static final IStickerDM m() {
        return (IStickerDM) tn4.c(u6j.b, IStickerDM.class);
    }

    @JvmStatic
    public static final ISynergyDM n() {
        return (ISynergyDM) tn4.c(u6j.b, ISynergyDM.class);
    }

    @JvmStatic
    public static final IWidgetDM o() {
        return (IWidgetDM) tn4.c(u6j.b, IWidgetDM.class);
    }
}
