package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: UriImageBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nUriImageBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriImageBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/UriImageBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
/* loaded from: classes9.dex */
public final class j7n extends c7n implements p4a {
    public final k5a l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j7n(s7n s7n, rxi rxi, k5a k5a) {
        super(s7n.b, rxi, s7n.c, s7n.f9791a);
        Intrinsics.checkNotNullParameter(s7n, "originalResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        this.l = k5a;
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
                n4c.b(r0, new StringBuilder("updateRotationIfNeed catch exception "), "UriImageRequest", null);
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
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                n4c.b(r9, new StringBuilder("getOptions e="), "UriImageRequest", null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final int i() {
        return m6m.e(this.f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        Bitmap bitmap;
        dsa c = c(new lyi(this.l));
        if (c == null || (bitmap = c.f) == null) {
            return null;
        }
        return new pxa<>(bitmap, false);
    }
}
