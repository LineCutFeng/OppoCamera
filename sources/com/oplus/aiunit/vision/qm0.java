package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumStartTrackRecordManager.kt */
@SourceDebugExtension({"SMAP\nAlbumStartTrackRecordManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumStartTrackRecordManager.kt\ncom/oplus/gallery/foundation/tracing/utils/AlbumStartTrackRecordManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1855#2,2:66\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 AlbumStartTrackRecordManager.kt\ncom/oplus/gallery/foundation/tracing/utils/AlbumStartTrackRecordManager\n*L\n34#1:66,2\n56#1:68,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qm0 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Integer> f9055a;

    public qm0() {
        Map<String, Integer> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("1", 0), TuplesKt.to("2", 0), TuplesKt.to("3", 0), TuplesKt.to("4", 0));
        for (String str : mutableMapOf.keySet()) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            mutableMapOf.put(str, Integer.valueOf(r8j.d(context, "pref_album_start_record", str, 0)));
        }
        this.f9055a = mutableMapOf;
    }
}
