package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ap7 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2019a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ap7(Object obj, int i) {
        this.f2019a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f2019a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r3 = (Void) obj;
                return (ContentValues) obj2;
            case 1:
                ywj ywj = (ywj) obj2;
                Void r32 = (Void) obj;
                qxj qxj = qxj.f9206a;
                Intrinsics.checkNotNullParameter(ywj, "$seniorMediaInfo");
                ywj.k.getClass();
                Intrinsics.checkNotNullParameter(ywj, "info");
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", ywj.f12752a);
                contentValues.put(GalleryOpenProvider.COLUMN_SENIOR_SCORE, ywj.c);
                contentValues.put("similar_group_id", Integer.valueOf(ywj.g));
                contentValues.put("version", Integer.valueOf(ywj.b));
                contentValues.put("ssa_quality_score", Float.valueOf(ywj.d));
                contentValues.put("senior_top_label_id", Integer.valueOf(ywj.f));
                contentValues.put("ssa_quality_score_version", Integer.valueOf(ywj.e));
                contentValues.put("senior_result", ywj.h);
                contentValues.put("senior_result_version", ywj.i);
                return contentValues;
            default:
                wh0 wh0 = (wh0) obj2;
                Void r33 = (Void) obj;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("custom_name", wh0.b);
                contentValues2.put("rename_time", Long.valueOf(wh0.c));
                return contentValues2;
        }
    }
}
