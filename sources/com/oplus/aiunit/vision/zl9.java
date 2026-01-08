package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.aiunit.vision.rc5;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.codec.extend.VideoTransformStruct;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformStorage;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.Date;
import kotlin.Lazy;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: HDRVideoTransformImpl.java */
/* loaded from: classes6.dex */
public final class zl9 implements tpa {

    /* renamed from: a  reason: collision with root package name */
    public final wl9 f13046a;
    public tt7 b;
    public tt7 c;
    public String d;
    public String e;
    public Uri f;
    public String g;
    public final Context h;
    public final TransformMode i;
    public final Boolean j;

    public zl9(Context context, eu9 eu9, TransformMode transformMode, Boolean bool) {
        boolean z;
        this.h = context;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        this.j = Boolean.valueOf(z);
        this.f13046a = new wl9(context, eu9);
        this.i = transformMode;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(17:135|71|72|(3:147|73|(1:75)(2:76|77))|(6:149|78|(1:80)(1:81)|82|(1:84)(1:85)|86)|137|95|98|(1:100)|101|(1:103)|(1:105)|106|(1:108)(1:109)|110|(1:112)|113) */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0348, code lost:
        if (r20 == false) goto L_0x038a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x027b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x027c, code lost:
        com.oplus.aiunit.vision.kg8.o("VideoMediaStoreUtils", r4, r0);
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02dc  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02fe  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0300  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01a1  */
    @Override // com.oplus.aiunit.vision.tpa
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Boolean, android.net.Uri> a(long r30) {
        /*
        // Method dump skipped, instructions count: 934
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zl9.a(long):kotlin.Pair");
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void b() {
        try {
            if (!TextUtils.isEmpty(this.d) && this.c != null) {
                tt7 tt7 = new tt7(this.c, this.d);
                kg8.d("HDRVideoTransformImpl", "deleteSavedVideoIfNeed, delete file.");
                rc5.a aVar = new rc5.a();
                aVar.f9367a = tt7;
                aVar.c = this.f;
                aVar.b = Boolean.FALSE;
                if (!ut7.j().d(this.h, new rc5(aVar))) {
                    kg8.I("HDRVideoTransformImpl", "deleteSavedVideoIfNeed, delete file failed. mediaFile = " + tt7);
                }
            }
        } catch (Exception e) {
            kg8.K("HDRVideoTransformImpl", "deleteSavedVideoIfNeed, Exception:", e);
        }
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void c(nq nqVar) {
        MediaStoreScannerHelper.g(this.h, this.c + "/" + this.d, nqVar);
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void clear() {
        NvsStreamingContext nvsStreamingContext;
        wl9 wl9 = this.f13046a;
        if (wl9 != null && (nvsStreamingContext = wl9.b) != null) {
            nvsStreamingContext.removeTimeline(wl9.c);
        }
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final boolean d(@Nullable String str, @Nullable String str2, ok7 ok7) {
        boolean z;
        boolean z2;
        NvsVideoTrack nvsVideoTrack;
        this.g = str2;
        wl9 wl9 = this.f13046a;
        if (!wl9.c(str, ok7)) {
            z = false;
        } else {
            z = wl9.b();
        }
        if (!z) {
            return false;
        }
        if (str == null || (nvsVideoTrack = wl9.d) == null) {
            kg8.d("HDRVideoTransformEngine", "mediaPath or mVideoTrack is null.");
        } else {
            wl9.e = nvsVideoTrack.appendClip(str);
        }
        ColorSpace colorSpace = wl9.j;
        int i = wl9.k;
        if (!h01.c() || str == null || colorSpace == null || !yk4.l(colorSpace) || i != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb = new StringBuilder("beforeTransform, isTryReadGamma=");
        sb.append(z2);
        sb.append(", videoColorSpace=");
        sb.append(colorSpace);
        sb.append(", videoHDRType=");
        ij8.b(sb, i, "HDRVideoTransformImpl", 3);
        if (z2) {
            Lazy<int[]> lazy = HdrTransformDataStruct.r;
            HdrTransformData b = HdrTransformDataStruct.c.b();
            ujn ujn = (ujn) am7.a(Uri.parse(str), "video.hdr.transform.data", VideoTransformStruct.class);
            if (ujn != null) {
                upm upm = new upm(false, null, 7);
                upm.f10933a = true;
                HdrTransformData copyWithGamma = b.copyWithGamma(ujn.f10839a, ujn.b);
                kg8.b("HDRVideoTransformImpl", 3, "beforeTransform, data=" + copyWithGamma);
                wl9.a(new f0e(copyWithGamma, upm), null);
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final boolean e(long j, opm opm) {
        tt7 tt7 = null;
        if (g()) {
            OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
            if (!StorageLimitHelper.f(storageType, j)) {
                this.b = null;
                if (opm != null) {
                    opm.c(storageType);
                }
            } else {
                this.b = StorageLimitHelper.b(this.h);
            }
        } else {
            OplusEnvironment.StorageType storageType2 = OplusEnvironment.StorageType.PHONE_STORAGE;
            tt7 h = pv7.h(storageType2, null);
            if (!StorageLimitHelper.f(storageType2, j)) {
                if (!OplusEnvironment.n()) {
                    kg8.I("HDRVideoTransformImpl", "checkStorageEnough show phone storage no space dialog.");
                    if (opm != null) {
                        opm.c(storageType2);
                    }
                }
                OplusEnvironment.StorageType storageType3 = OplusEnvironment.StorageType.SDCARD_STORAGE;
                tt7 h2 = pv7.h(storageType3, null);
                if (!StorageLimitHelper.f(storageType3, j)) {
                    kg8.I("HDRVideoTransformImpl", "checkStorageEnough show sdcard storage no space dialog.");
                    if (opm != null) {
                        opm.c(storageType2);
                    }
                } else {
                    tt7 = h2;
                }
            } else {
                tt7 = h;
            }
            this.b = tt7;
        }
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final boolean f(long j) {
        Uri uri;
        Uri uri2 = null;
        String format = uam.d("yyyyMMddHHmmssSSS", null).format(new Date(System.currentTimeMillis()));
        if (TextUtils.isEmpty(format)) {
            kg8.K("HDRVideoTransformImpl", "createVideoFile dateTime is null", null);
            return false;
        }
        Context context = this.h;
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new yl9(0, this, npm.c(context)));
        if (this.b == null) {
            kg8.K("HDRVideoTransformImpl", "[createVideoFile] mCurSaveParentDir is null", null);
            return false;
        }
        boolean g = g();
        boolean z = true;
        TransformMode transformMode = this.i;
        if (g) {
            this.c = new tt7(this.b, "hdrshare");
            this.d = if3.a("VID_", format, ".videotransform");
        } else {
            if (transformMode.getStorage() == TransformStorage.HIDDEN_DIR) {
                tt7 tt7 = new tt7(this.b, j21.a());
                this.c = tt7;
                if (!tt7.e()) {
                    this.c.w();
                    l0d.a(this.c.o());
                }
            } else {
                this.c = new tt7(this.b, a.t(this.g, true));
            }
            this.d = if3.a("VID_", format, ".mp4");
        }
        r8j.l(context, null, "key_hdr_transform_temp_save_name_pref", this.d);
        tt7 J = a.J(new tt7(this.c, this.d), Boolean.FALSE);
        r8j.l(context, null, "key_hdr_transform_temp_save_dir_pref", J.l());
        kg8.e("HDRVideoTransformImpl", "createVideoFile, mVideoFileName = " + this.d + ", file = " + J, null);
        CpuFrequencyManager.a(CpuFrequencyManager.Action.STORAGE_BOOST, CloudConfigCtrl.MIN_UPDATE_INTERVAL);
        boolean g2 = g();
        wl9 wl9 = this.f13046a;
        if (!g2) {
            if (transformMode.getStorage() == TransformStorage.HIDDEN_DIR) {
                wl9.e(j, J.f());
                uri = MediaStoreScannerHelper.f(context, J.f(), 3000);
            } else {
                String str = this.d;
                long currentTimeMillis = System.currentTimeMillis();
                String f = J.f();
                Uri d = wnc.d(f, false);
                if (d != null) {
                    long j2 = currentTimeMillis / 1000;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("title", str.replace(".mp4", ""));
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, str);
                    contentValues.put("mime_type", "video/mp4");
                    contentValues.put("datetaken", Long.valueOf(currentTimeMillis));
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j2));
                    contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j2));
                    z = true;
                    contentValues.put("relative_path", a.t(f, true));
                    contentValues.put("is_pending", (Integer) 1);
                    Uri insert = context.getContentResolver().insert(d, contentValues);
                    ngn.a(contentValues, insert, J);
                    uri2 = insert;
                }
                wl9.e(j, J.f());
                uri = uri2;
            }
            if (uri != null) {
                this.f = uri;
                r8j.l(context, null, "key_hdr_transform_temp_save_uri_pref", uri.toString());
            }
            kg8.b("HDRVideoTransformImpl", 3, "createVideoFile, save uri  = " + this.f);
        } else {
            wl9.e(j, J.f());
        }
        return z;
    }

    public final boolean g() {
        if (this.i.getStorage() == TransformStorage.APP_PRIV_CACHE) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void release() {
        wl9 wl9 = this.f13046a;
        if (wl9 != null) {
            wl9.d();
        }
    }
}
