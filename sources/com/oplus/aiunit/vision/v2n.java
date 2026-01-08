package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UHdrImageExtendedDataReader.kt */
@SourceDebugExtension({"SMAP\nUHdrImageExtendedDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UHdrImageExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/UHdrImageExtendedDataReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1#2:65\n1855#3,2:66\n*S KotlinDebug\n*F\n+ 1 UHdrImageExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/UHdrImageExtendedDataReader\n*L\n44#1:66,2\n*E\n"})
/* loaded from: classes9.dex */
public final class v2n {

    /* renamed from: a  reason: collision with root package name */
    public final Application f11078a;
    public final Uri b;
    public final HashMap<String, Pair<Bitmap, UltraHdrInfo>> c = new HashMap<>();

    public v2n(Application application, Uri uri) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        this.f11078a = application;
        this.b = uri;
    }

    public final synchronized Object a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        Pair<Bitmap, UltraHdrInfo> b = ro9.b(this.f11078a, this.b, 1);
        if (b == null) {
            f96.b(kg8.f6299a, "Codec#UHdrImageExtendedDataReader", new t2n(this));
            b = null;
        }
        this.c.put(str, b);
        return b;
    }
}
