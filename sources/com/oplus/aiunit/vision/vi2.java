package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.COEParse;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: COELoader.kt */
/* loaded from: classes4.dex */
public abstract class vi2 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11273a;
    public final String b = "VFX:COELoader";

    public vi2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11273a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    public final void a(boolean z, boolean z2) {
        COEData cOEData;
        Intrinsics.checkNotNullParameter("collage/popout/popout_disturbance_animation.coz", "assetFile");
        th = 0;
        if (z2) {
            Lazy lazy = qi2.f8999a;
            Intrinsics.checkNotNullParameter("collage/popout/popout_disturbance_animation.coz", "key");
            cOEData = (COEData) ((ConcurrentHashMap) qi2.f8999a.getValue()).get("collage/popout/popout_disturbance_animation.coz");
        } else {
            cOEData = th;
        }
        if (cOEData == null) {
            InputStream open = this.f11273a.getAssets().open("collage/popout/popout_disturbance_animation.coz");
            try {
                Log.i(this.b, "load assetFile:collage/popout/popout_disturbance_animation.coz");
                Intrinsics.checkNotNull(open);
                b(ByteStreamsKt.readBytes(open), z, z2);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(open, th);
                }
            }
        } else {
            c(cOEData, z, z2);
        }
    }

    public final void b(byte[] bArr, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter("collage/popout/popout_disturbance_animation.coz", "cacheKey");
        Intrinsics.checkNotNullParameter(bArr, "content");
        Lazy lazy = qi2.f8999a;
        Intrinsics.checkNotNullParameter("collage/popout/popout_disturbance_animation.coz", "key");
        Lazy lazy2 = qi2.f8999a;
        COEData cOEData = (COEData) ((ConcurrentHashMap) lazy2.getValue()).get("collage/popout/popout_disturbance_animation.coz");
        if (cOEData == null) {
            cOEData = new COEParse().parse(bArr, StringsKt__StringsJVMKt.endsWith$default("collage/popout/popout_disturbance_animation.coz", ".coz", false, 2, null));
        }
        if (z2) {
            Intrinsics.checkNotNullParameter("collage/popout/popout_disturbance_animation.coz", "key");
            Intrinsics.checkNotNullParameter(cOEData, "coeData");
            ((ConcurrentHashMap) lazy2.getValue()).put("collage/popout/popout_disturbance_animation.coz", cOEData);
        }
        c(cOEData, z, z2);
    }

    public abstract void c(COEData cOEData, boolean z, boolean z2);
}
