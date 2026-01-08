package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExtLockCameraAlbum.kt */
@SourceDebugExtension({"SMAP\nExtLockCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtLockCameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtLockCameraAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
/* loaded from: classes8.dex */
public final class ml7 extends n8h {
    public static final Uri[] B = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/locked_pictures")};
    public final String A;

    /* compiled from: ExtLockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<String, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return "local_media." + str;
        }
    }

    /* compiled from: ExtLockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<String, CharSequence> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final CharSequence invoke(String str) {
            return lda.b("local_media.", str);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ml7(Context context) {
        super(context, t1l.v0);
        Intrinsics.checkNotNullParameter(context, "context");
        Z(B);
        String string = this.c.getResources().getString(R$string.common_camera_image_folder);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.A = string;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        boolean z;
        Integer valueOf = Integer.valueOf(i2);
        int i3 = 0;
        if (valueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            i3 = valueOf.intValue();
        }
        return (Uri[]) J0("local_media.media_id", new xnc(), i, i3);
    }

    @Override // com.oplus.aiunit.vision.n8h
    public final int[] G0(int i) {
        boolean z;
        int i2;
        Integer num = -1;
        if (num.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            num = null;
        }
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 2500;
        }
        return (int[]) J0("local_media._id", new ukc(), i, i2);
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new w51();
        aVar.f = I0(i, i2, ArraysKt___ArraysKt.joinToString$default(w51.f11559a, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.INSTANCE, 31, (Object) null));
        List<fue> list = (List) cg2.a(aVar);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    public final String I0(int i, int i2, String str) {
        StringBuilder a2 = yxh.a(" SELECT ", str, " FROM locked_pictures INNER JOIN local_media ON locked_pictures.media_id = local_media.media_id WHERE (invalid IN (0,4)) AND ");
        a2.append(m65.q("local_media"));
        a2.append(" ORDER BY ");
        a2.append(H());
        if (i2 > 0) {
            a2.append(" LIMIT ");
            a2.append(i);
            a2.append(",");
            a2.append(i2);
        }
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    public final <Result> Result J0(String str, s7a<Cursor, Result> s7a, int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = s7a;
        aVar.f = I0(i, i2, str);
        return (Result) cg2.a(aVar);
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new wlc();
        String[] h0 = qwb.h0();
        Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
        aVar.f = I0(i, i2, ArraysKt___ArraysKt.joinToString$default(h0, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.INSTANCE, 31, (Object) null));
        List<qlc> list = (List) cg2.a(aVar);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtLockCameraAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1029;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        Pattern pattern = m65.f7057a;
        Intrinsics.checkNotNullExpressionValue("local_media.datetaken DESC, local_media.media_id DESC", "getOrderClauseLockCamera(...)");
        return "local_media.datetaken DESC, local_media.media_id DESC";
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.shc
    public final Integer y0() {
        gfi.a aVar = new gfi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new gw4();
        aVar.f = I0(0, -1, "count(*)");
        Integer num = (Integer) aVar.a().a();
        if (num != null) {
            i = num.intValue();
        }
        return Integer.valueOf(i);
    }
}
