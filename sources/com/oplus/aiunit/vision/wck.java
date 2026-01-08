package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: HistoryContactsConvert.kt */
/* loaded from: classes10.dex */
public final class wck implements s7a<Cursor, List<? extends hz9>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<? extends hz9> convert(Cursor cursor) {
        Object obj;
        String str;
        Cursor cursor2 = cursor;
        if (cursor2 == null || cursor2.getCount() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor2.getColumnIndex("_id");
        int columnIndex2 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_DISPLAY_NAME);
        while (cursor2.moveToNext()) {
            String string = cursor2.getString(columnIndex);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            byte[] bArr = vik.f11282a;
            Intrinsics.checkNotNullParameter(string, "data");
            Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
            byte[] b = qpj.b(string);
            Intrinsics.checkNotNullExpressionValue(b, "hexToBin(...)");
            Intrinsics.checkNotNullParameter(b, "data");
            Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
            Intrinsics.checkNotNullParameter(b, "data");
            Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
            try {
                Result.Companion companion = Result.Companion;
                byte[] copyOf = Arrays.copyOf(b, 16);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                byte[] copyOfRange = ArraysKt.copyOfRange(b, 16, b.length);
                Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
                instance.init(2, uik.a(), new IvParameterSpec(copyOf));
                obj = Result.m99constructorimpl(instance.doFinal(copyOfRange));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.o("SharedSecurityUtils", "decryptWithKeyStore error:", r4);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            byte[] bArr2 = (byte[]) obj;
            if (bArr2 != null) {
                str = new String(bArr2, Charsets.UTF_8);
            } else {
                str = null;
            }
            if (str == null) {
                kg8.o("SharedAlbumHistoryContactsConvert", "convert photo is null!", null);
                str = "";
            }
            arrayList.add(new hz9(str, cursor2.getString(columnIndex2)));
        }
        return arrayList;
    }
}
