package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedMediaItemRequest.kt */
@SourceDebugExtension({"SMAP\nSharedMediaItemRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedMediaItemRequest.kt\ncom/oplus/gallery/business_lib/cache/imagerequest/SharedMediaItemRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes8.dex */
public final class pik implements ecb<dsa> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8519a;
    public final t5o b;
    public final rxi c;
    public final nik d;
    public final wn9 e;
    public final int f;

    public pik(Context context, t5o t5o, rxi rxi, nik nik, wn9 wn9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(nik, "mediaItem");
        Intrinsics.checkNotNullParameter(wn9, "hardwareDecoderConfig");
        this.f8519a = context;
        this.b = t5o;
        this.c = rxi;
        this.d = nik;
        this.e = wn9;
        this.f = rxi.f9686a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final dsa e(fcb fcb) {
        boolean z;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        nik nik = this.d;
        boolean S = nik.S();
        int i = this.f;
        dsa dsa = null;
        if (S) {
            String str = nik.c0;
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.e("SharedMediaItemRequest", "call thumbnail", null);
                ai2 a2 = bi2.a(0);
                try {
                    fue e = a2l.c.e(str);
                    Intrinsics.checkNotNullExpressionValue(e, "getChild(...)");
                    if (bl5.g(new ora(e, CacheType.IMAGE_BLOB_CACHE, 1, 0), a2)) {
                        byte[] bArr = a2.c;
                        int i2 = a2.b;
                        int i3 = a2.f1940a;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = w85.f11599a;
                        Unit unit = Unit.INSTANCE;
                        Bitmap f = q64.f(fcb, bArr, i2, i3, options, m6m.e(i), this.f);
                        if (f != null) {
                            dsa = new dsa(f, null);
                        }
                    }
                    return dsa;
                } finally {
                    bi2.c(a2);
                }
            } else {
                kg8.e("SharedMediaItemRequest", "call null", null);
                return null;
            }
        } else if (nik.w == 3) {
            kg8.e("SharedMediaItemRequest", "call local video", null);
            lxb g0 = nik.g0();
            if (g0 != null) {
                return new uxb(this.f8519a, this.b, this.c, g0, this.e).e(fcb);
            }
            return null;
        } else {
            kg8.e("SharedMediaItemRequest", "call local image", null);
            String w = nik.w();
            Uri z2 = new tt7(w).z();
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inPreferredConfig = Bitmap.Config.RGB_565;
            Unit unit2 = Unit.INSTANCE;
            return q64.d(fcb, w, z2, options2, m6m.e(i), this.f, false, nik.n, false);
        }
    }
}
