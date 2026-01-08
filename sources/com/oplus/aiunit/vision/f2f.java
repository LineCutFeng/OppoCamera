package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Rect;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetGroupItem.kt */
/* loaded from: classes8.dex */
public final class f2f extends co7 {
    public static final String[] z0 = {"person_pet_group_detail_view._id", "person_pet_group_detail_view.media_id", "person_pet_group_detail_view.merge_group_id", "person_pet_group_detail_view.date_modified", "person_pet_group_detail_view.media_type", "person_pet_group_detail_view.crop_rect", "person_pet_group_detail_view.codec_type", "person_pet_group_detail_view.score", "person_pet_group_detail_view.thumb_width", "person_pet_group_detail_view.thumb_height", "person_pet_group_detail_view.rect_left", "person_pet_group_detail_view.rect_top", "person_pet_group_detail_view.rect_right", "person_pet_group_detail_view.rect_bottom"};

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f2f(fue fue) {
        super(fue);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.co7, com.oplus.aiunit.vision.qlc
    public final int R() {
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.co7, com.oplus.aiunit.vision.qwb
    public final boolean k0(Cursor cursor) {
        long j;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Integer valueOf = Integer.valueOf(this.n0);
        boolean z = false;
        Integer valueOf2 = Integer.valueOf(cursor.getInt(0));
        boolean equals = Objects.equals(valueOf, valueOf2);
        if (!equals) {
            valueOf = valueOf2;
        }
        boolean z2 = !equals;
        Intrinsics.checkNotNullExpressionValue(valueOf, "update(...)");
        this.n0 = valueOf.intValue();
        Integer valueOf3 = Integer.valueOf(this.o0);
        Integer valueOf4 = Integer.valueOf(cursor.getInt(1));
        if (!Objects.equals(valueOf3, valueOf4)) {
            z2 = true;
            valueOf3 = valueOf4;
        }
        Intrinsics.checkNotNullExpressionValue(valueOf3, "update(...)");
        this.o0 = valueOf3.intValue();
        this.p0 = cursor.getInt(4);
        Long valueOf5 = Long.valueOf(this.q0);
        Long valueOf6 = Long.valueOf(cursor.getLong(2));
        if (!Objects.equals(valueOf5, valueOf6)) {
            z2 = true;
            valueOf5 = valueOf6;
        }
        Intrinsics.checkNotNullExpressionValue(valueOf5, "update(...)");
        this.q0 = valueOf5.longValue();
        Long valueOf7 = Long.valueOf(this.v0);
        Long valueOf8 = Long.valueOf(cursor.getLong(3));
        if (!Objects.equals(valueOf7, valueOf8)) {
            z2 = true;
            valueOf7 = valueOf8;
        }
        Intrinsics.checkNotNullExpressionValue(valueOf7, "update(...)");
        this.v0 = valueOf7.longValue();
        String str = this.F;
        String string = cursor.getString(6);
        if (!Objects.equals(str, string)) {
            z2 = true;
            str = string;
        }
        this.F = str;
        qwb qwb = this.r0;
        if (qwb != null) {
            j = qwb.f13572a;
        } else {
            j = this.w0;
        }
        if (j != this.w0) {
            z = true;
        }
        String str2 = this.b0;
        String string2 = cursor.getString(5);
        if (!Objects.equals(str2, string2)) {
            str2 = string2;
            z2 = true;
        }
        this.b0 = str2;
        if (z2 || z) {
            this.f13572a = MediaObject.k();
            if (z) {
                this.w0 = j;
            }
        }
        this.j0 = 1;
        return z2;
    }

    @Override // com.oplus.aiunit.vision.co7
    public final void m0(Cursor cursor, Boolean bool) {
        boolean booleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        int columnIndex4 = cursor.getColumnIndex("media_type");
        int columnIndex5 = cursor.getColumnIndex("crop_rect");
        int columnIndex6 = cursor.getColumnIndex("codec_type");
        int columnIndex7 = cursor.getColumnIndex("merge_group_id");
        int columnIndex8 = cursor.getColumnIndex("thumb_width");
        int columnIndex9 = cursor.getColumnIndex("thumb_height");
        int columnIndex10 = cursor.getColumnIndex("rect_left");
        int columnIndex11 = cursor.getColumnIndex("rect_top");
        int columnIndex12 = cursor.getColumnIndex("rect_right");
        int columnIndex13 = cursor.getColumnIndex("rect_bottom");
        this.n0 = cursor.getInt(columnIndex);
        this.o0 = cursor.getInt(columnIndex2);
        this.v0 = cursor.getLong(columnIndex3);
        this.p0 = cursor.getInt(columnIndex4);
        this.b0 = cursor.getString(columnIndex5);
        this.F = cursor.getString(columnIndex6);
        this.q0 = cursor.getLong(columnIndex7);
        if (booleanValue) {
            this.r0 = l0();
        }
        this.s0 = cursor.getInt(columnIndex8);
        this.t0 = cursor.getInt(columnIndex9);
        this.u0 = new Rect(cursor.getInt(columnIndex10), cursor.getInt(columnIndex11), cursor.getInt(columnIndex12), cursor.getInt(columnIndex13));
        this.j0 = 1;
    }

    @Override // com.oplus.aiunit.vision.co7
    public final void n0(Cursor cursor, qwb qwb) {
        super.n0(cursor, qwb);
        this.x = qwb.R();
        this.y = qwb.y();
    }

    @Override // com.oplus.aiunit.vision.co7, com.oplus.aiunit.vision.qlc
    public final int y() {
        return this.y;
    }
}
