package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonFaceAlbum.kt */
/* loaded from: classes8.dex */
public final class wxe extends uwe {

    /* compiled from: PersonFaceAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a implements s7a<Cursor, List<? extends fue>> {

        /* renamed from: a  reason: collision with root package name */
        public static final String[] f11898a = {"scan_face._id", "scan_face.media_type"};

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final List<? extends fue> convert(Cursor cursor) {
            fue fue;
            Cursor cursor2 = cursor;
            ArrayList a2 = pf0.a(cursor2, VideoUtils.STRING_VIDEO_ASPECT_RATIO_ORIGINAL);
            if (cursor2.getCount() <= 0) {
                kg8.K("FaceItemPathConvert", "convert cursor is empty!", null);
            } else {
                while (cursor2.moveToNext()) {
                    int i = cursor2.getInt(0);
                    if (cursor2.getInt(1) == 1) {
                        fue = v1l.f.c(i);
                    } else {
                        fue = v1l.g.c(i);
                    }
                    Intrinsics.checkNotNull(fue);
                    a2.add(fue);
                }
            }
            return a2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wxe(fue fue) {
        super(fue);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.uwe, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = J0(i, i2, this.y, H(), a.f11898a);
        aVar.g = null;
        aVar.h = new a();
        Object a2 = aVar.a().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return (List) a2;
    }

    @Override // com.oplus.aiunit.vision.uwe, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PersonFaceAlbum";
    }
}
