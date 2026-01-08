package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.znc;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaStoring.kt */
@SourceDebugExtension({"SMAP\nMediaStoring.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoring.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/MediaStoring$saveStreamIntoSandbox$collectMetaDataAsContentValues$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n1#2:520\n*E\n"})
/* loaded from: classes8.dex */
public final class aoc extends Lambda implements Function1<znc.d, ContentValues> {
    public static final aoc INSTANCE = new aoc();

    public aoc() {
        super(1);
    }

    public final ContentValues invoke(znc.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "metaData");
        ContentValues contentValues = new ContentValues();
        Long l = dVar.c;
        if (l != null) {
            contentValues.put("datetaken", Long.valueOf(l.longValue()));
        }
        return contentValues;
    }
}
