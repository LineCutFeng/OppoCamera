package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: AssetsPrebuildViewModel.kt */
@SourceDebugExtension({"SMAP\nAssetsPrebuildViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModelKt\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,871:1\n46#2,3:872\n46#2,3:875\n*S KotlinDebug\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModelKt\n*L\n865#1:872,3\n866#1:875,3\n*E\n"})
/* loaded from: classes8.dex */
public final class o91 {
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: com.oplus.aiunit.vision.kb5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Throwable, kotlin.Pair, com.oplus.aiunit.vision.sob] */
    public static final sob a(Context context, qlc qlc) {
        i0d i0d;
        Integer num;
        Integer num2;
        Float f;
        float f2;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        Intrinsics.checkNotNullParameter(context, "appContext");
        Uri e = qlc.e();
        th = 0;
        if (e == null) {
            kg8.s("AssetsPrebuildViewModel", 5, th, m91.INSTANCE, 4);
            return th;
        }
        npd b = gv0.d(context, e).b();
        if (b == null || (i0d = b.h) == null) {
            kg8.s("AssetsPrebuildViewModel", 5, th, new n91(e), 4);
            return th;
        } else if (i0d.b < 0 || i0d.c <= 0) {
            kg8.s("AssetsPrebuildViewModel", 5, th, new l91(i0d, e), 4);
            return th;
        } else {
            kb5 kb5 = new kb5();
            long j = i0d.b;
            long j2 = i0d.c;
            Intrinsics.checkNotNullParameter(kb5, "<this>");
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Uri e2 = qlc.e();
            if (e2 == null) {
                return th;
            }
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            ParcelFileDescriptor d = oc7.d(context2, e2, OpenFileMode.MODE_READ.getMode(), "AssetsPrebuildViewModel");
            if (d == null) {
                return th;
            }
            try {
                Map<Integer, Object> a2 = kb5.a(CollectionsKt.listOf((Object[]) new Integer[]{4, 5, 6, 7, 3}), d.getFileDescriptor(), th);
                Object obj = a2.get(4);
                if (obj == null) {
                    kg8.K("AssetsPrebuildViewModel", "getOrLog: failed to get width is null.", th);
                    obj = th;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = th;
                }
                if (num == null) {
                    return th;
                }
                int intValue = num.intValue();
                Object obj2 = a2.get(5);
                if (obj2 == null) {
                    kg8.K("AssetsPrebuildViewModel", "getOrLog: failed to get height is null.", th);
                    obj2 = th;
                }
                if (obj2 instanceof Integer) {
                    num2 = (Integer) obj2;
                } else {
                    num2 = th;
                }
                if (num2 == null) {
                    return th;
                }
                int intValue2 = num2.intValue();
                Object obj3 = a2.get(6);
                if (obj3 instanceof Float) {
                    f = (Float) obj3;
                } else {
                    f = th;
                }
                if (f != null) {
                    f2 = f.floatValue();
                } else {
                    f2 = 0.0f;
                }
                return new sob(j, j2, f2, intValue, intValue2);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(d, th);
                }
            }
        }
    }

    public static final sob b(qlc qlc) {
        qlc.b bVar;
        Integer c;
        Long l;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        qlc.c v = qlc.v();
        Long l2 = null;
        if (v == null || (c = (bVar = (qlc.b) v).c("4")) == null) {
            return null;
        }
        Intrinsics.checkNotNull(c);
        int intValue = c.intValue();
        Integer c2 = bVar.c(TrackHelper.VALUE_SOURCE_QQ_0);
        if (c2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(c2);
        int intValue2 = c2.intValue();
        Float b = bVar.b(TrackHelper.VALUE_SOURCE_QQ_1);
        if (b == null) {
            b = Float.valueOf(0.0f);
        }
        Intrinsics.checkNotNull(b);
        float floatValue = b.floatValue();
        String a2 = bVar.a(TrackHelper.VALUE_SOURCE_DD);
        if (a2 == null) {
            l = null;
        } else {
            l = StringsKt.toLongOrNull(a2);
        }
        if (l == null) {
            l = 0L;
        }
        Intrinsics.checkNotNull(l);
        long longValue = l.longValue();
        String a3 = bVar.a(TrackHelper.VALUE_SOURCE_WHATSAPP);
        if (a3 != null) {
            l2 = StringsKt.toLongOrNull(a3);
        }
        if (l2 == null) {
            l2 = 0L;
        }
        Intrinsics.checkNotNull(l2);
        return new sob(longValue, l2.longValue(), floatValue, intValue, intValue2);
    }
}
