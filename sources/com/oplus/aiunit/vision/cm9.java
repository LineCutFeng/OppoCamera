package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import android.os.Message;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HDRVideoTransformOperation.kt */
/* loaded from: classes8.dex */
public final class cm9 implements opm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dm9 f2896a;
    public final /* synthetic */ Activity b;

    public cm9(dm9 dm9, Activity activity) {
        this.f2896a = dm9;
        this.b = activity;
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void a(HashMap hashMap, AbstractMap abstractMap) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
        Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
        kg8.e("HDRVideoTransformOperation", "onResult. " + abstractMap.size() + ", " + hashMap, null);
        Pair pair = (Pair) hashMap.get("hdr_video_key");
        if (pair == null || (str2 = (String) pair.getFirst()) == null) {
            z = false;
        } else {
            z = Intrinsics.areEqual(str2, "1");
        }
        dm9 dm9 = this.f2896a;
        if (z) {
            qlc qlc = dm9.j;
            if (qlc != null) {
                str = qlc.w();
            } else {
                str = null;
            }
            if (str != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("itemPath", str);
                Uri uri = (Uri) abstractMap.get(str);
                if (uri != null) {
                    linkedHashMap.put("uri", uri);
                    dm9.l("result_success", linkedHashMap, new gxc.c("success", null), false);
                    ypc.c().e(dm9);
                    dm9.m = null;
                    return;
                }
                return;
            }
            return;
        }
        dm9.o(dm9, "result_failed", new gxc.c("failed_unknown", null), 10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (com.oplus.aiunit.vision.vlc.n(r4) == true) goto L_0x001a;
     */
    @Override // com.oplus.aiunit.vision.opm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r4) {
        /*
            r3 = this;
            java.lang.String r0 = "onFinish. "
            r1 = 0
            java.lang.String r2 = "HDRVideoTransformOperation"
            com.oplus.aiunit.vision.nl.f(r0, r4, r2, r1)
            com.oplus.aiunit.vision.dm9 r3 = r3.f2896a
            if (r4 != 0) goto L_0x0024
            com.oplus.aiunit.vision.qlc r4 = r3.j
            if (r4 == 0) goto L_0x0019
            boolean r4 = com.oplus.aiunit.vision.vlc.n(r4)
            r0 = 1
            if (r4 != r0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            if (r0 == 0) goto L_0x001f
            int r4 = com.oplus.gallery.basebiz.R$string.base_toast_HDR_transform_compatible_done
            goto L_0x0021
        L_0x001f:
            int r4 = com.oplus.gallery.basebiz.R$string.base_toast_HDR_transform_done
        L_0x0021:
            com.oplus.aiunit.vision.kim.g(r4)
        L_0x0024:
            com.oplus.aiunit.vision.di5 r3 = r3.l
            if (r3 == 0) goto L_0x002b
            r3.b()
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cm9.b(boolean):void");
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void c(OplusEnvironment.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "type");
        kg8.l("HDRVideoTransformOperation", 3, "submitConvertTask. onNoStorage", null);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onError(int i) {
        bm9.a("submitConvertTask. onError: code = ", i, "HDRVideoTransformOperation", null);
        kim.h(this.b.getString(R$string.base_toast_HDR_transform_failed));
        di5 di5 = this.f2896a.l;
        if (di5 != null) {
            di5.b();
        }
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onProgress(int i) {
        di5 di5 = this.f2896a.l;
        if (di5 != null) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.arg1 = i;
            di5.sendMessage(obtain);
        }
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onStart() {
        di5 di5 = this.f2896a.l;
        if (di5 != null) {
            di5.c();
        }
    }
}
