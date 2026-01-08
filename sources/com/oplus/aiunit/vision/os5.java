package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.util.Base64;
import com.heytap.baselib.database.utils.SQLiteDowngradeException;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DowngradeCallback.kt */
/* loaded from: classes6.dex */
public class os5 implements s7a {
    public static ContentValues a(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, VideoUtils.STRING_VIDEO_ASPECT_RATIO_ORIGINAL);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", sharedAlbumResponse.getAlbumId());
        contentValues.put("album_name", sharedAlbumResponse.getAlbumName());
        contentValues.put("album_creator", ydb.h(sharedAlbumResponse.getOwner()));
        contentValues.put("is_album_creator", Integer.valueOf(sharedAlbumResponse.getMaster() ? 1 : 0));
        contentValues.put("album_type", Integer.valueOf(sharedAlbumResponse.getType()));
        contentValues.put("album_cover_file", ydb.h(sharedAlbumResponse.getCoverFile()));
        contentValues.put("album_count_map", ydb.h(sharedAlbumResponse.getCounts()));
        contentValues.put("album_file_count", Integer.valueOf(sharedAlbumResponse.getAllCount()));
        contentValues.put("change_name", Integer.valueOf(sharedAlbumResponse.getChangeName()));
        contentValues.put("change_cover", Integer.valueOf(sharedAlbumResponse.getChangeCover()));
        contentValues.put("invite_other", Integer.valueOf(sharedAlbumResponse.getInviteOther()));
        contentValues.put("upload_file", Integer.valueOf(sharedAlbumResponse.getUploadFile()));
        contentValues.put("save_time", sharedAlbumResponse.getExtSaveTime());
        contentValues.put(IMediaFormat.KEY_PRIORITY, (Integer) 1);
        return contentValues;
    }

    public static boolean b(String str, String str2) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDpgSW5VkZ6/xvh+wMXezrOokNdiupuvuMj4RVJy44byWDupl4H37z907A26RVdFzMeyLUQB4rsDIaXdxCODlljWW+/K96uF5MsDtOFUBw7VlOclIjcYTv/YDQEul8JoXoOuy1Yf3b5sbTpTuVTcl97tAuLJ8PoGe2K7N3B1eUQqQIDAQAB", 2)));
            Signature instance = Signature.getInstance("SHA1WithRSA");
            instance.initVerify(generatePublic);
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            return instance.verify(Base64.decode(str2, 2));
        } catch (Exception e) {
            jn3.a("RsaCoder", e.toString());
            return false;
        }
    }

    public void c(int i, int i2) {
        throw new SQLiteDowngradeException(cfi.a("Can't downgrade database from version ", i, " to ", i2));
    }

    @Override // com.oplus.aiunit.vision.s7a
    public /* bridge */ /* synthetic */ Object convert(Object obj) {
        return a((SharedAlbumResponse) obj);
    }
}
