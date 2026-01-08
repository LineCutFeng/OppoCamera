package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import com.oplus.aiunit.vision.is;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lg2 implements is.a, ShareGalleryAdapter.c, IOTriFunction {
    public static String b(StringBuilder sb, Bitmap bitmap, char c) {
        sb.append(bitmap);
        sb.append(c);
        return sb.toString();
    }

    public static String c(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    @Override // com.oplus.gallery.sharepage.ShareGalleryAdapter.c
    public void a(View view) {
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Files.copy((Path) obj, (Path) obj2, (CopyOption[]) obj3);
    }
}
