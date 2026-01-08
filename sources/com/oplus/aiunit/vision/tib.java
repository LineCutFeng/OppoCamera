package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelItemPathListConvert.kt */
/* loaded from: classes8.dex */
public final class tib implements s7a<Cursor, List<fue>> {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f10361a = {"_id", "media_type", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken"};

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<fue> convert(Cursor cursor) {
        fue fue;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 == null) {
            kg8.o("LabelItemPathListConvert", "convert cursor is null!", null);
        } else if (cursor2.getCount() <= 0) {
            kg8.K("LabelItemPathListConvert", "convert cursor is empty!", null);
        } else {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                if (cursor2.getInt(1) == 1) {
                    fue = uvb.q0.c(i);
                } else {
                    fue = lxb.n0.c(i);
                }
                Intrinsics.checkNotNull(fue);
                arrayList.add(fue);
            }
        }
        return arrayList;
    }
}
