package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterUtils.kt */
@SourceDebugExtension({"SMAP\nFilterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterUtils.kt\ncom/oplus/gallery/photoeditor/util/FilterUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,358:1\n1#2:359\n45#3,4:360\n45#3,4:364\n*S KotlinDebug\n*F\n+ 1 FilterUtils.kt\ncom/oplus/gallery/photoeditor/util/FilterUtils\n*L\n142#1:360,4\n195#1:364,4\n*E\n"})
/* loaded from: classes10.dex */
public final class b18 {

    /* compiled from: FilterUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getFilterInfo> open file failed, null will be returned.";
        }
    }

    @JvmStatic
    public static final int a(qlc qlc) {
        int i = 0;
        if (qlc == null) {
            return 0;
        }
        if (!t0d.m(qlc.H())) {
            return qlc.K();
        }
        String attribute = new ExifInterface(qlc.w()).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION);
        if (attribute != null) {
            i = h21.b(Integer.parseInt(attribute));
        }
        return qlc.K() - i;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable, com.oplus.aiunit.vision.rz7] */
    @JvmStatic
    public static final rz7 b(Context context, Uri uri) {
        rz7 rz7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        az7 az7 = new az7();
        try {
            boolean z = az7.c(context, uri, OpenFileMode.MODE_READ);
            th = 0;
            if (!z) {
                kg8.H("FilterUtils", 3, a.INSTANCE);
                return th;
            }
            byte[] k = az7.k();
            if (k != null) {
                rz7 = az7.m(k);
            } else {
                rz7 = th;
            }
            return rz7;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
