package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbum.kt */
/* loaded from: classes8.dex */
public final class kbk extends shc {
    public static final Uri[] C = {Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_media")};
    public SharedAlbumResponse B;
    public final String y = "upload_time ASC ";
    public final String A = this.c.getResources().getString(R$string.model_cloud_default_owner);
    public final String z = this.c.getResources().getString(R$string.model_cloud_note_tip_prefix);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kbk(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
        Z(C);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        TimeNodeType.Companion.getClass();
        String a2 = TimeNodeType.a.a(timeNodeType);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.f = new String[]{a2, "count(*)", " MIN (upload_time)", " MAX (upload_time)"};
        aVar.g = R();
        aVar.k = "upload_time DESC ";
        aVar.i = a2;
        aVar.m = new e93();
        return (Cursor) loi.a(aVar, "exec(...)");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String H() {
        return "upload_time DESC ";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.f = new String[]{"_id", "media_type"};
        aVar.g = R();
        aVar.m = new a65();
        aVar.l = z51.b(i, ", ", i2);
        aVar.k = "upload_time DESC ";
        List<fue> list = (List) qci.a(aVar);
        StringBuilder sb = new StringBuilder("getPaths, count is ");
        nd5.a(list, sb, ", cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("SharedAlbum", sb.toString(), null);
        Intrinsics.checkNotNull(list);
        return list;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r12v4 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r13v4 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cc  */
    @Override // com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> M(int r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "SharedAlbum"
            java.lang.String r1 = "getSubMediaItem,  cost time:"
            java.lang.String r2 = "getSubMediaItem needRevert, start:"
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x00b9
            java.lang.String r3 = "upload_time DESC "
            int r4 = r11.s     // Catch: all -> 0x00b9
            r5 = 2000(0x7d0, float:2.803E-42)
            r6 = 0
            if (r4 < r5) goto L_0x0018
            int r5 = r4 / 2
            if (r12 <= r5) goto L_0x0018
            r5 = 1
            goto L_0x0019
        L_0x0018:
            r5 = r6
        L_0x0019:
            r7 = 0
            if (r5 == 0) goto L_0x0052
            int r4 = r4 - r12
            int r3 = java.lang.Math.min(r4, r13)     // Catch: all -> 0x00b9
            int r4 = r11.s     // Catch: all -> 0x0050
            int r4 = r4 - r12
            int r4 = r4 - r13
            int r12 = java.lang.Math.max(r6, r4)     // Catch: all -> 0x0050
            java.lang.String r13 = r11.y     // Catch: all -> 0x0050
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0050
            r4.<init>(r2)     // Catch: all -> 0x0050
            r4.append(r12)     // Catch: all -> 0x0050
            java.lang.String r2 = ", count:"
            r4.append(r2)     // Catch: all -> 0x0050
            r4.append(r3)     // Catch: all -> 0x0050
            java.lang.String r2 = ", totalCount:"
            r4.append(r2)     // Catch: all -> 0x0050
            int r2 = r11.s     // Catch: all -> 0x0050
            r4.append(r2)     // Catch: all -> 0x0050
            java.lang.String r2 = r4.toString()     // Catch: all -> 0x0050
            com.oplus.aiunit.vision.kg8.e(r0, r2, r7)     // Catch: all -> 0x0050
            r10 = r3
            r3 = r13
            r13 = r10
            goto L_0x0052
        L_0x0050:
            r11 = move-exception
            goto L_0x00bb
        L_0x0052:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.ebi$a r2 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x00b9
            r2.<init>()     // Catch: all -> 0x00b9
            r2.f6623a = r6     // Catch: all -> 0x00b9
            r4 = 29
            r2.b = r4     // Catch: all -> 0x00b9
            r2.f = r7     // Catch: all -> 0x00b9
            java.lang.String r11 = r11.R()     // Catch: all -> 0x00b9
            r2.g = r11     // Catch: all -> 0x00b9
            r2.k = r3     // Catch: all -> 0x00b9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: all -> 0x00b9
            r11.<init>()     // Catch: all -> 0x00b9
            r11.append(r12)     // Catch: all -> 0x00b9
            r3 = 44
            r11.append(r3)     // Catch: all -> 0x00b9
            r11.append(r13)     // Catch: all -> 0x00b9
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x00b9
            r2.l = r11     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.oik r11 = new com.oplus.aiunit.vision.oik     // Catch: all -> 0x00b9
            r11.<init>()     // Catch: all -> 0x00b9
            r2.m = r11     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.ebi r11 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x00b9
            r11.<init>(r2)     // Catch: all -> 0x00b9
            java.lang.Object r11 = r11.a()     // Catch: all -> 0x00b9
            java.util.List r11 = (java.util.List) r11     // Catch: all -> 0x00b9
            if (r11 == 0) goto L_0x00b4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)     // Catch: all -> 0x00b9
            if (r5 == 0) goto L_0x009d
            java.util.Collections.reverse(r11)     // Catch: all -> 0x00b9
        L_0x009d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x00b9
            r2.<init>(r1)     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.kg8 r1 = com.oplus.aiunit.vision.kg8.f6299a     // Catch: all -> 0x00b9
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00b9
            long r3 = r3 - r8
            r2.append(r3)     // Catch: all -> 0x00b9
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.kg8.e(r0, r1, r7)     // Catch: all -> 0x00b9
            return r11
        L_0x00b4:
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x00b9
            goto L_0x00c6
        L_0x00b9:
            r11 = move-exception
            r3 = r13
        L_0x00bb:
            kotlin.Result$Companion r13 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)
            r13 = r3
        L_0x00c6:
            java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x00d9
            java.lang.String r1 = "getSubMediaItem, start: "
            java.lang.String r2 = ", count: "
            java.lang.String r3 = ", error:"
            java.lang.String r12 = com.oplus.aiunit.vision.nx9.a(r1, r12, r2, r13, r3)
            com.oplus.aiunit.vision.kg8.o(r0, r12, r11)
        L_0x00d9:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kbk.M(int, int):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "SharedAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String b = m65.b(vdo.a(new StringBuilder("album_id = '"), this.b.b, "' AND is_delete = 0 "), super.R());
        Intrinsics.checkNotNullExpressionValue(b, "appendSqlWhere(...)");
        return b;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        String str;
        boolean z;
        SharedAlbumFileResponse coverFile;
        ArrayList arrayList = new ArrayList();
        SharedAlbumResponse sharedAlbumResponse = this.B;
        if (sharedAlbumResponse == null) {
            return arrayList;
        }
        if (!sharedAlbumResponse.isCoverThumbnailDownloaded()) {
            return arrayList;
        }
        SharedAlbumFileResponse coverFile2 = sharedAlbumResponse.getCoverFile();
        if (coverFile2 == null || (str = coverFile2.getFileId()) == null) {
            str = "";
        }
        boolean z2 = true;
        int i = 0;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return arrayList;
        }
        fue e = a2l.c.e(str);
        Intrinsics.checkNotNullExpressionValue(e, "getChild(...)");
        MediaObject g = j45.g(e);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        qlc qlc = (qlc) g;
        SharedAlbumFileResponse coverFile3 = sharedAlbumResponse.getCoverFile();
        if (coverFile3 == null || coverFile3.getType() != 103) {
            z2 = false;
        }
        if (!z2 && (coverFile = sharedAlbumResponse.getCoverFile()) != null) {
            i = coverFile.getOrientation();
        }
        qlc.c0(i);
        arrayList.add(qlc);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.f = new String[]{"media_type", "count(*)"};
        aVar.g = R();
        aVar.i = "media_type";
        aVar.m = new iw4();
        int[] iArr = (int[]) qci.a(aVar);
        StringBuilder sb = new StringBuilder("querySubMediaItemTypeCount, time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", counts: ");
        sb.append(Arrays.toString(iArr));
        kg8.e("SharedAlbum", sb.toString(), null);
        return iArr;
    }
}
