package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OplusUhdrExtendedDataReader.kt */
@SourceDebugExtension({"SMAP\nOplusUhdrExtendedDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusUhdrExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/OplusUhdrExtendedDataReader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1855#2,2:64\n*S KotlinDebug\n*F\n+ 1 OplusUhdrExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/OplusUhdrExtendedDataReader\n*L\n46#1:64,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hie {

    /* renamed from: a  reason: collision with root package name */
    public final Application f5092a;
    public final Uri b;
    public final HashMap<String, Pair<Bitmap, UltraHdrInfo>> c = new HashMap<>();

    public hie(Application application, Uri uri) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        this.f5092a = application;
        this.b = uri;
    }

    public final synchronized Pair a(String str) {
        Pair<Bitmap, UltraHdrInfo> pair;
        Intrinsics.checkNotNullParameter(str, "key");
        pair = this.c.get(str);
        if (pair == null) {
            pair = ro9.a(this.f5092a, this.b, "");
            this.c.put(str, pair);
        }
        return pair;
    }
}
