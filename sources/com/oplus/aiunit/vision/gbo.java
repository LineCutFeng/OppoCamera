package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.oplus.aiunit.vision.gbo;
import com.oplus.aiunit.vision.gv0;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class gbo implements gv0 {
    public final Context c;
    public final wod d;
    public final Lazy e = LazyKt.lazy(new Function0<Boolean>() { // from class: com.oplus.gallery.olive_decoder_android.a$b
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            boolean z;
            int i = gv0.f4761a;
            Context context = gbo.this.c;
            Intrinsics.checkNotNullParameter(context, "context");
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z = false;
            } else {
                z = packageManager.hasSystemFeature("oplus.software.gallery.olive");
            }
            return Boolean.valueOf(z);
        }
    });
    public final Lazy f = LazyKt.lazy(new Function0<String>() { // from class: com.oplus.gallery.olive_decoder_android.a$a
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public String invoke() {
            File externalCacheDir = gbo.this.c.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(externalCacheDir.getAbsolutePath());
            String str = File.separator;
            sb.append((Object) str);
            sb.append("oplus_live");
            sb.append((Object) str);
            return sb.toString();
        }
    });

    public gbo(Context context, xod xod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xod, "oliveDecode");
        this.c = context;
        this.d = xod;
    }

    @Override // com.oplus.aiunit.vision.wod
    public final boolean a() {
        if (!k()) {
            return false;
        }
        return this.d.a();
    }

    @Override // com.oplus.aiunit.vision.wod
    public final npd b() {
        if (!k()) {
            return null;
        }
        return this.d.b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0120, code lost:
        if (r3.getTrackCount() != 0) goto L_0x0124;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x00bd, TRY_LEAVE, TryCatch #5 {all -> 0x00bd, blocks: (B:14:0x006c, B:17:0x0075, B:22:0x0081, B:25:0x0088, B:26:0x008b, B:28:0x0091, B:37:0x00ab, B:29:0x0097, B:36:0x00a8, B:31:0x009d), top: B:69:0x006c }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0097 A[Catch: all -> 0x00b6, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00bd, blocks: (B:14:0x006c, B:17:0x0075, B:22:0x0081, B:25:0x0088, B:26:0x008b, B:28:0x0091, B:37:0x00ab, B:29:0x0097, B:36:0x00a8, B:31:0x009d), top: B:69:0x006c }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.wod
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream c() {
        /*
        // Method dump skipped, instructions count: 309
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gbo.c():java.io.InputStream");
    }

    @Override // com.oplus.aiunit.vision.wod
    public final InputStream e() {
        if (!k()) {
            return null;
        }
        return this.d.e();
    }

    @Override // com.oplus.aiunit.vision.wod
    public final boolean f(File file) {
        Intrinsics.checkNotNullParameter(file, "targetFile");
        if (!k()) {
            return false;
        }
        return this.d.f(file);
    }

    @Override // com.oplus.aiunit.vision.wod
    public final InputStream h() {
        if (!k()) {
            return null;
        }
        return this.d.h();
    }

    @Override // com.oplus.aiunit.vision.gv0
    public final void i() {
        File[] listFiles;
        Lazy lazy = this.f;
        if (((String) lazy.getValue()) == null) {
            Log.e("AndroidOliveDecodeImpl", "[cleanLiveCacheFiles] path is null, no need to clean");
            return;
        }
        File file = new File((String) lazy.getValue());
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            int length = listFiles.length;
            int i = 0;
            while (i < length) {
                File file2 = listFiles[i];
                i++;
                if (file2.isFile()) {
                    file2.delete();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wod
    @Deprecated(message = "repeat interface", replaceWith = @ReplaceWith(expression = "getVideoStream", imports = {}))
    public final boolean j(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        if (!k()) {
            return false;
        }
        return this.d.j(outputStream);
    }

    public final boolean k() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }
}
