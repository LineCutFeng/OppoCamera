package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.editingability.asset.FrameProvider;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: AssetMetadataAccessor.kt */
@SourceDebugExtension({"SMAP\nAssetMetadataAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetMetadataAccessor.kt\ncom/oplus/gallery/framework/editingability/pipeline/accessor/AssetMetadataAccessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
/* loaded from: classes9.dex */
public final class o71 {
    public static final String[] b = {"Oplus_", "oppo_"};

    /* renamed from: a  reason: collision with root package name */
    public final tg1 f7916a;

    public o71(tg1 tg1) {
        Intrinsics.checkNotNullParameter(tg1, "avAssetManager");
        this.f7916a = tg1;
    }

    public final int a(sg1 sg1) {
        String str;
        int i;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Object b2 = b(sg1, MetadataType.EXIF, ExifInterface.TAG_ORIENTATION);
        if (b2 instanceof String) {
            str = (String) b2;
        } else {
            str = null;
        }
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            i = 1;
        } else {
            i = intOrNull.intValue();
        }
        return h21.b(i);
    }

    public final Object b(sg1 sg1, MetadataType metadataType, String str) {
        FrameProvider a2 = this.f7916a.a(sg1);
        Intrinsics.checkNotNullParameter(metadataType, "type");
        Intrinsics.checkNotNullParameter(str, "key");
        Object c = a2.b.b().c(metadataType, str);
        tg1 tg1 = this.f7916a;
        tg1.getClass();
        Intrinsics.checkNotNullParameter(a2, "frameProvider");
        ab8 ab8 = tg1.b;
        synchronized (ab8) {
            Intrinsics.checkNotNullParameter(a2, "frameProvider");
            a2.f = true;
            ab8.b();
        }
        return c;
    }

    public final Pair<Bitmap, UltraHdrInfo> c(sg1 sg1) {
        Pair<Bitmap, UltraHdrInfo> pair;
        if (!h01.c()) {
            kg8.b("Pipe#AssetMetadataAccessor", 5, "[getUltraHdrMetadata] unsupport UtralHdr, must at least android u");
            return null;
        }
        Object b2 = b(sg1, MetadataType.EXTENDED, "ultra.hdr.info");
        if (b2 == null) {
            return null;
        }
        fm7.f4205a.getClass();
        Intrinsics.checkNotNullParameter(b2, "data");
        if (b2 instanceof Pair) {
            pair = (Pair) b2;
        } else {
            pair = null;
        }
        if (pair != null) {
            return pair;
        }
        f96.b(kg8.f6299a, "Pipe#AssetMetadataAccessor", new gm7(b2));
        return null;
    }

    public final boolean d(sg1 sg1) {
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Pair<Bitmap, UltraHdrInfo> c = c(sg1);
        if (c == null || c.getFirst().getConfig() != Bitmap.Config.ARGB_8888) {
            return false;
        }
        return true;
    }

    public final boolean e(sg1 sg1) {
        String str;
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Object b2 = b(sg1, MetadataType.EXIF, ExifInterface.TAG_USER_COMMENT);
        if (b2 instanceof String) {
            str = (String) b2;
        } else {
            str = null;
        }
        long c = ae7.c(str, b);
        if (c != -1 && (c & 262144) == 262144) {
            return true;
        }
        return false;
    }

    public final boolean f(sg1 sg1) {
        Intrinsics.checkNotNullParameter(sg1, "asset");
        if (c(sg1) != null) {
            return true;
        }
        return false;
    }
}
