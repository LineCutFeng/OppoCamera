package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Rect;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetItem.kt */
/* loaded from: classes8.dex */
public final class h4f extends co7 {
    public static final String[] z0 = {"pet_view._id", "pet_view.media_id", "pet_view.group_id", "pet_view.date_modified", "pet_view.thumb_width", "pet_view.thumb_height", "pet_view.rect_left", "pet_view.rect_top", "pet_view.rect_right", "pet_view.rect_bottom", "pet_view.media_type", "pet_view.crop_rect", "pet_view.codec_type", "pet_view.final_score"};

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h4f(fue fue) {
        super(fue);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.co7, com.oplus.aiunit.vision.qlc
    public final int R() {
        if (this.u0 == null) {
            return this.x;
        }
        return super.R();
    }

    @Override // com.oplus.aiunit.vision.co7, com.oplus.aiunit.vision.qwb
    public final boolean k0(Cursor cursor) {
        long j;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        d6n d6n = new d6n();
        boolean z = false;
        Object a2 = d6n.a(Integer.valueOf(this.n0), Integer.valueOf(cursor.getInt(0)));
        Intrinsics.checkNotNullExpressionValue(a2, "update(...)");
        this.n0 = ((Number) a2).intValue();
        Object a3 = d6n.a(Integer.valueOf(this.o0), Integer.valueOf(cursor.getInt(1)));
        Intrinsics.checkNotNullExpressionValue(a3, "update(...)");
        this.o0 = ((Number) a3).intValue();
        this.p0 = cursor.getInt(10);
        Object a4 = d6n.a(Long.valueOf(this.q0), Long.valueOf(cursor.getLong(2)));
        Intrinsics.checkNotNullExpressionValue(a4, "update(...)");
        this.q0 = ((Number) a4).longValue();
        Object a5 = d6n.a(Long.valueOf(this.v0), Long.valueOf(cursor.getLong(3)));
        Intrinsics.checkNotNullExpressionValue(a5, "update(...)");
        this.v0 = ((Number) a5).longValue();
        Object a6 = d6n.a(Integer.valueOf(this.s0), Integer.valueOf(cursor.getInt(4)));
        Intrinsics.checkNotNullExpressionValue(a6, "update(...)");
        this.s0 = ((Number) a6).intValue();
        Object a7 = d6n.a(Integer.valueOf(this.t0), Integer.valueOf(cursor.getInt(5)));
        Intrinsics.checkNotNullExpressionValue(a7, "update(...)");
        this.t0 = ((Number) a7).intValue();
        this.u0 = (Rect) d6n.a(this.u0, new Rect(cursor.getInt(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9)));
        this.F = (String) d6n.a(this.F, cursor.getString(12));
        qwb qwb = this.r0;
        if (qwb != null) {
            j = qwb.f13572a;
        } else {
            j = this.w0;
        }
        if (j != this.w0) {
            z = true;
        }
        this.b0 = (String) d6n.a(this.b0, cursor.getString(11));
        if (d6n.f3137a || z) {
            this.f13572a = MediaObject.k();
            if (z) {
                this.w0 = j;
            }
        }
        this.j0 = 1;
        return d6n.f3137a;
    }

    @Override // com.oplus.aiunit.vision.co7
    public final void m0(Cursor cursor, Boolean bool) {
        boolean booleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.n0 = cursor.getInt(0);
        this.o0 = cursor.getInt(1);
        this.p0 = cursor.getInt(10);
        this.q0 = cursor.getLong(2);
        this.v0 = cursor.getLong(3);
        this.s0 = cursor.getInt(4);
        this.t0 = cursor.getInt(5);
        this.u0 = new Rect(cursor.getInt(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9));
        this.b0 = cursor.getString(11);
        this.F = cursor.getString(12);
        if (booleanValue) {
            this.r0 = l0();
        }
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
        if (this.u0 == null) {
            return this.y;
        }
        return super.y();
    }
}
