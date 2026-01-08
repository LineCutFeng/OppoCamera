package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoBaseSheet.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoBaseSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoBaseSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/AiIDPhotoBaseSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
/* loaded from: classes10.dex */
public abstract class m40 extends ljk {
    public static void d0(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            if (((BeautyEntry) entry.getKey()).m == BeautyEntry.BeautyState.DISABLE) {
                BeautyEntry beautyEntry = (BeautyEntry) entry.getKey();
                entry.setValue(Integer.valueOf(beautyEntry.a(beautyEntry.e)));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void G() {
        lzl a2;
        kae kae;
        super.G();
        p40 b0 = b0();
        if (b0 != null && (a2 = b0.a()) != null) {
            synchronized (a2) {
                kae = a2.f;
            }
            if (!Intrinsics.areEqual(kae, this)) {
                a2 = null;
            }
            if (a2 != null) {
                a2.g(null);
            }
        }
    }

    public final void a0(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "effect");
        yyl yyl = this.d.q;
        if (yyl != null) {
            yyl.i();
        }
        yyl yyl2 = new yyl(bitmap);
        this.d.d0(yyl2);
        vn6 vn6 = this.c;
        if (vn6 != null) {
            vn6.s(yyl2);
        }
        this.c.b.f = yyl2;
    }

    public p40 b0() {
        yb6 yb6;
        zd6 zd6 = this.e;
        if (zd6 instanceof yb6) {
            yb6 = (yb6) zd6;
        } else {
            yb6 = null;
        }
        if (yb6 != null) {
            return yb6.r;
        }
        return null;
    }

    public final y40 c0() {
        vn6.g gVar;
        vn6 vn6 = this.c;
        if (vn6 == null || (gVar = vn6.b) == null) {
            return null;
        }
        sua sua = gVar.f11340a;
        if (sua instanceof y40) {
            Intrinsics.checkNotNull(sua, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.AiIDPhotoImagePack");
            return (y40) sua;
        } else if (sua != null) {
            return new y40(sua.a(), null, null, null, null);
        } else {
            kg8.e("AiIDPhotoBaseSheet", "imagePack is null", null);
            return null;
        }
    }
}
