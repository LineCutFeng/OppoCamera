package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.v8l;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.enums.EncryptionAlgorithmEnum;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo.WrappedParamsRequest;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EncryptProtocol.java */
/* loaded from: classes10.dex */
public final class e87 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3577a = UUID.randomUUID().toString().substring(0, 5);
    public final Context b;
    public a c;
    public WrappedParamsRequest d;

    /* compiled from: EncryptProtocol.java */
    /* loaded from: classes10.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public String f3578a;
        public String b;
    }

    public e87(Context context) {
        this.b = context;
        a();
    }

    public final void a() {
        boolean z;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.b);
        String string = defaultSharedPreferences.getString("pref_algorithm", null);
        String string2 = defaultSharedPreferences.getString("pref_public_key", null);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            z = false;
        } else {
            if (this.c == null) {
                this.c = new a();
            }
            a aVar = this.c;
            aVar.b = string;
            aVar.f3578a = string2;
            z = true;
        }
        if (!z) {
            e(null);
        }
    }

    public final HashMap b() {
        if (this.d == null) {
            kg8.o("EncryptProtocol", "getBuiltinParams. mParamsRequest is null.", null);
            return null;
        }
        HashMap hashMap = new HashMap();
        if (this.d.getHeaders() == null) {
            kg8.o("EncryptProtocol", "getBuiltinParams. mParamsRequest.getHeaders() is null.", null);
            return null;
        }
        for (Map.Entry<String, String> entry : this.d.getHeaders().entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue());
        }
        return hashMap;
    }

    public final int c(byte[] bArr) {
        if (bArr == null) {
            return AnalyticsListener.EVENT_RENDERED_FIRST_FRAME;
        }
        if (this.c == null) {
            return 1025;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Lazy<v8l> lazy = v8l.i;
            String str = v8l.b.a().d;
            Map<String, String> map = lxh.f6957a;
            Intrinsics.checkNotNullParameter(str, "aaid");
            nxh.c("aaid", str);
            this.d = w07.j(EncryptionAlgorithmEnum.getAlgorithmByValue(this.c.b), this.c.f3578a, str, String.valueOf(currentTimeMillis), bArr);
            return 0;
        } catch (Exception e) {
            kg8.o("EncryptProtocol", "initParamsRequest", e);
            return AnalyticsListener.EVENT_VIDEO_SIZE_CHANGED;
        }
    }

    public final boolean d(tq4 tq4) {
        if (tq4 != null && !TextUtils.isEmpty(tq4.a()) && !TextUtils.isEmpty(tq4.b())) {
            if (this.c == null) {
                this.c = new a();
            }
            this.c.b = tq4.a();
            this.c.f3578a = tq4.b();
            if (!TextUtils.isEmpty(tq4.a()) && !TextUtils.isEmpty(tq4.b())) {
                SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(zt4.f13129a).edit();
                edit.putString("pref_algorithm", tq4.a());
                edit.putString("pref_public_key", tq4.b());
                edit.apply();
                return true;
            }
        }
        return false;
    }

    public final void e(v80 v80) {
        d87 d87 = new d87(this, v80);
        Lazy<v8l> lazy = v8l.i;
        String str = v8l.b.a().d;
        if (TextUtils.isEmpty(str)) {
            if (v80 != null) {
                v80.onError(AnalyticsListener.EVENT_DRM_SESSION_MANAGER_ERROR, null);
            }
            kg8.o("EncryptProtocol", "requestProtocol, STDID_IS_NULL", null);
        } else if (fkl.a()) {
            Context context = this.b;
            IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) context.getApplicationContext()).a(IDownloadAbility.class);
            if (iDownloadAbility == null) {
                if (v80 != null) {
                    v80.onError(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, null);
                }
                kg8.o("EncryptProtocol", "requestProtocol, ability is null", null);
                return;
            }
            Map<String, String> map = lxh.f6957a;
            Intrinsics.checkNotNullParameter(str, "aaid");
            nxh.c("aaid", str);
            iDownloadAbility.Y(context, d87, new e90(context, new ghd(), str));
            iDownloadAbility.close();
        } else if (v80 != null) {
            v80.onError(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, null);
        }
    }
}
