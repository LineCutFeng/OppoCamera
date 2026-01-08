package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.FileOutputStream;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SourceConverter.kt */
/* loaded from: classes9.dex */
public final class e2l {
    public static final Bitmap.CompressFormat b = Bitmap.CompressFormat.JPEG;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f3521a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SourceConverter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            sb.append(context.getCacheDir().getPath());
            String a2 = vdo.a(sb, tt7.c, "projection");
            tt7 tt7 = new tt7(a2);
            if (!tt7.e()) {
                tt7.x();
            }
            return a2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.o1l b(com.oplus.aiunit.vision.y5a r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.oplus.aiunit.vision.t0d.n(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0013
            boolean r0 = com.oplus.aiunit.vision.t0d.j(r6)
            if (r0 != 0) goto L_0x0013
            return r1
        L_0x0013:
            java.lang.String r0 = r5.getFilePath()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0028
            int r4 = r0.length()
            if (r4 != 0) goto L_0x0023
            r4 = r3
            goto L_0x0024
        L_0x0023:
            r4 = r2
        L_0x0024:
            if (r4 != 0) goto L_0x0028
            r4 = r3
            goto L_0x0029
        L_0x0028:
            r4 = r2
        L_0x0029:
            if (r4 == 0) goto L_0x007d
            com.oplus.aiunit.vision.o1l r1 = new com.oplus.aiunit.vision.o1l
            r1.<init>()
            android.net.Uri r5 = r5.b(r2)
            r1.f7870a = r5
            boolean r5 = com.oplus.aiunit.vision.t0d.j(r6)
            if (r5 == 0) goto L_0x003e
            r5 = r3
            goto L_0x003f
        L_0x003e:
            r5 = 3
        L_0x003f:
            r1.b = r5
            r1.c = r6
            java.lang.String r5 = com.oplus.gallery.standard_lib.file.utils.a.m(r0)
            r1.d = r5
            java.util.regex.Pattern r5 = com.oplus.aiunit.vision.jyl.f6094a
            if (r0 == 0) goto L_0x0079
            int r5 = r0.length()
            if (r5 <= r3) goto L_0x0079
            java.lang.String r6 = java.io.File.separator
            int r6 = r0.lastIndexOf(r6)
            int r5 = r5 - r3
            if (r6 >= r5) goto L_0x0079
            if (r6 >= 0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r2 = r6
        L_0x0060:
            int r2 = r2 + r3
            java.lang.String r5 = r0.substring(r2)
            java.lang.String r6 = "."
            int r6 = r5.lastIndexOf(r6)
            if (r6 <= 0) goto L_0x0079
            int r0 = r5.length()
            if (r0 <= r3) goto L_0x0079
            int r6 = r6 + r3
            java.lang.String r5 = r5.substring(r6)
            goto L_0x007b
        L_0x0079:
            java.lang.String r5 = ""
        L_0x007b:
            r1.e = r5
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e2l.b(com.oplus.aiunit.vision.y5a, java.lang.String):com.oplus.aiunit.vision.o1l");
    }

    public final o1l a(o42 o42, Function1<? super tt7, ? extends Uri> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "grantBitmapUriCallback");
        if (o42 == null || !o42.a()) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String a2 = dob.a(new Object[]{Integer.valueOf(o42.b.hashCode()), Long.valueOf(o42.c)}, 2, Locale.ENGLISH, "%d-%d", "format(...)");
        StringBuilder sb = new StringBuilder();
        Lazy lazy = this.f3521a;
        sb.append((String) lazy.getValue());
        tt7 tt7 = new tt7(o58.a(sb, tt7.c, a2, ".jpg"));
        tt7 tt72 = new tt7((String) lazy.getValue());
        if (!tt72.e()) {
            boolean x = tt72.x();
            kg8.e("SourceConverter", "getBitmapMediaSource, tempDirFile is not exist, and mkSuccess:" + x, null);
            if (!tt72.e()) {
                return null;
            }
        }
        if (!tt7.e()) {
            try {
                Result.Companion companion = Result.Companion;
                FileOutputStream fileOutputStream = new FileOutputStream(tt7.b);
                o42.f7882a.compress(b, 90, fileOutputStream);
                fileOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.o("SourceConverter", "getBitmapMediaSource", r7);
            }
        }
        o1l o1l = new o1l();
        o1l.b = 1;
        o1l.c = "image/jpeg";
        o1l.e = "jpg";
        o1l.d = a2;
        o1l.f7870a = (Uri) function1.invoke(tt7);
        return o1l;
    }
}
