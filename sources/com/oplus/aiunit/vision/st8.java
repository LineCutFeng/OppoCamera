package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.kh5;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryStoreDbCapturer.kt */
@SourceDebugExtension({"SMAP\nGalleryStoreDbCapturer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStoreDbCapturer.kt\ncom/oplus/gallery/settingpage/dev/capture/task/GalleryStoreDbCapturer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
/* loaded from: classes10.dex */
public final class st8 implements kh5.a {
    public static boolean b(tt7 tt7, tt7 tt72) {
        if (!tt7.p()) {
            return false;
        }
        if (!tt72.e()) {
            tt72.w();
        }
        tt7[] u = tt7.u();
        Intrinsics.checkNotNull(u);
        for (tt7 tt73 : u) {
            StringBuilder sb = new StringBuilder();
            sb.append(tt7.f());
            String str = tt7.c;
            sb.append(str);
            sb.append(tt73.j());
            String sb2 = sb.toString();
            String str2 = tt72.f() + str + tt73.j();
            if (tt73.p()) {
                b(new tt7(sb2), new tt7(str2));
            }
            if (tt73.q()) {
                FileInputStream fileInputStream = new FileInputStream(sb2);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                byte[] bArr = new byte[40960];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileInputStream.close();
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.kh5.a
    public final tt7 a(String str) {
        Intrinsics.checkNotNullParameter(str, "parentDir");
        tt7 tt7 = new tt7(eq.a(str, "/galleryStore"));
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getDataDir().getAbsolutePath());
        sb.append("/databases");
        if (!b(new tt7(sb.toString()), tt7)) {
            return null;
        }
        return tt7;
    }
}
