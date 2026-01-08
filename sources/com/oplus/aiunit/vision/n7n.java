package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.oplus.gallery.foundation.exif.raw.b;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: UriImageRequest.kt */
/* loaded from: classes8.dex */
public final class n7n extends c7n implements ecb<dsa> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7n(Context context, t5o t5o, fue fue, Uri uri, rxi rxi, String str, cy1 cy1) {
        super(context, t5o, uri, rxi, str, cy1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(str, "contentType");
        Intrinsics.checkNotNullParameter(cy1, "uriItem");
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final dsa b(fcb fcb, int i) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        boolean d = d();
        cy1 cy1 = this.e;
        if (d) {
            String path = this.c.getPath();
            Uri uri = this.c;
            int i2 = this.f;
            return q64.d(fcb, path, uri, null, i, i2, cy1.Z(i2), cy1.m, true);
        }
        ParcelFileDescriptor parcelFileDescriptor = this.i;
        int i3 = this.f;
        return q64.c(fcb, parcelFileDescriptor, null, i, i3, null, false, cy1.Z(i3), cy1.m, true);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final dsa e(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        return c(fcb);
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final void h() {
        Object obj;
        Object obj2;
        boolean z = StringsKt__StringsJVMKt.equals("image/jpeg", this.d, true);
        Uri uri = this.c;
        Context context = this.f2675a;
        cy1 cy1 = this.e;
        if (z && cy1.q == -1) {
            try {
                Result.Companion companion = Result.Companion;
                InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                cy1.c0(b.j(openInputStream));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(openInputStream, null);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                kg8.s("UriImageRequest", 3, null, new m7n(r0), 4);
            }
        }
        if ((StringsKt__StringsJVMKt.equals("image/jpeg", this.d, true)) && cy1.V) {
            try {
                Result.Companion companion3 = Result.Companion;
                InputStream openInputStream2 = context.getContentResolver().openInputStream(uri);
                String str = w85.i(openInputStream2).outMimeType;
                if (TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.d = str;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(openInputStream2, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                kg8.s("UriImageRequest", 3, null, new l7n(r11), 4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final int i() {
        return m6m.e(this.f);
    }
}
