package com.oplus.gallery.business_lib.model.data.fastcapture;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.wq7;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.business_lib.model.data.fastcapture.FastCaptureType;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.File;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: FastCaptureDetector.kt */
@SourceDebugExtension({"SMAP\nFastCaptureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastCaptureDetector.kt\ncom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureDetector\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,601:1\n29#2:602\n29#2:603\n*S KotlinDebug\n*F\n+ 1 FastCaptureDetector.kt\ncom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureDetector\n*L\n549#1:602\n556#1:603\n*E\n"})
/* loaded from: classes8.dex */
public final class a {
    public static final String k;

    /* renamed from: a  reason: collision with root package name */
    public final String f13583a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public String g;
    public FastCaptureType h;
    public boolean i;
    public Uri j;

    /* compiled from: FastCaptureDetector.kt */
    /* renamed from: com.oplus.gallery.business_lib.model.data.fastcapture.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0664a {
        public static String a(String str) {
            Intrinsics.checkNotNullParameter(str, "title");
            return str + '_' + FastCaptureFormat.QUICK.getSuffix();
        }
    }

    static {
        boolean z;
        String str;
        if (y11.f.c().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "/external-cache-path/";
        } else {
            str = "/wallpaper/cache/";
        }
        k = vdo.a(new StringBuilder(UriUtils.CONTENT_PREFIX), (String) y11.c.c.getValue(), str);
    }

    @JvmOverloads
    public a(String str, long j, long j2, int i, int i2, long j3) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f13583a = str;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        this.f = j3;
        this.g = "";
        this.h = FastCaptureType.ORIGINAL;
    }

    public final void a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        int i;
        String str2 = this.f13583a;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("FastCaptureDetector", "detector, filePath is null or empty", null);
            return;
        }
        if (m65.I(this.b)) {
            if (!m65.c.matcher(str2).find()) {
                kg8.o("FastCaptureDetector", "detector, filePath is not under [dcim/camera/cshot]", null);
                return;
            }
            z2 = true;
        } else if (m65.f7057a.matcher(str2).find()) {
            z2 = false;
        } else {
            return;
        }
        this.i = z2;
        int i2 = StringsKt__StringsKt.lastIndexOf$default(str2, ".", 0, false, 6, (Object) null);
        if (i2 <= 0) {
            kg8.o("FastCaptureDetector", "parseFilePath, filePath is empty or not contains dot.", null);
            return;
        }
        String substring = str2.substring(StringsKt__StringsKt.lastIndexOf$default(str2, String.valueOf(tt7.d), 0, false, 6, (Object) null) + 1, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        this.g = substring;
        if (substring.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            FastCaptureType.a aVar = FastCaptureType.Companion;
            String str3 = this.g;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str3, "title");
            FastCaptureType fastCaptureType = FastCaptureType.ORIGINAL;
            int length = str3.length() - 1;
            FastCaptureType[] values = FastCaptureType.values();
            for (FastCaptureType fastCaptureType2 : values) {
                FastCaptureType.Companion.getClass();
                if (fastCaptureType2.getCaptureMode().getShortModelName().length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String str4 = "";
                if (z4) {
                    str = "_" + fastCaptureType2.getCaptureMode().getShortModelName();
                } else {
                    str = str4;
                }
                StringBuilder a2 = wdo.a(str);
                if (fastCaptureType2.getCaptureFormat().getSuffix().length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str4 = "_" + fastCaptureType2.getCaptureFormat().getSuffix();
                }
                a2.append(str4);
                String sb = a2.toString();
                if (!StringsKt.endsWith(str3, sb, true)) {
                    sb = null;
                }
                if (sb != null && (i = StringsKt__StringsKt.lastIndexOf$default(str3, sb, 0, false, 6, (Object) null)) < length) {
                    fastCaptureType = fastCaptureType2;
                    length = i;
                }
            }
            this.h = fastCaptureType;
        }
    }

    public final Uri b(Context context) {
        boolean z;
        Uri uri;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!e()) {
            Uri uri2 = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(uri2, "EMPTY");
            return uri2;
        }
        Uri uri3 = this.j;
        if (uri3 != null) {
            return uri3;
        }
        boolean z3 = false;
        if (y11.f.c().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (g()) {
                if (Build.VERSION.SDK_INT >= 35) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    File file = new File("/sdcard/Pictures/.camera_cache", C0664a.a(this.g) + ".jpg");
                    if (file.exists() && file.length() > 0) {
                        uri = Uri.fromFile(file);
                        Intrinsics.checkNotNullExpressionValue(uri, "fromFile(...)");
                    }
                }
            }
            Uri parse = Uri.parse(k + this.g + ".jpg");
            String str = (String) qi8.b(zxh.a("FastCaptureDetector.getFastCaptureFileUri:", parse), new wq7(context, parse));
            if (str == null || str.length() == 0) {
                z3 = true;
            }
            if (z3) {
                uri = Uri.EMPTY;
                Intrinsics.checkNotNull(uri);
            } else {
                uri = Uri.parse(str);
            }
        } else {
            uri = Uri.EMPTY;
        }
        this.j = uri;
        if (uri != null) {
            return uri;
        }
        Uri uri4 = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri4, "EMPTY");
        return uri4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(android.content.Context r11) {
        /*
            r10 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r1 = r10.i
            r2 = 0
            if (r1 == 0) goto L_0x0095
            com.oplus.aiunit.vision.fo2 r1 = com.oplus.aiunit.vision.fo2.f4221a
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r0 = 1
            java.lang.String r10 = r10.f13583a
            if (r10 != 0) goto L_0x001a
        L_0x0017:
            r10 = r2
            goto L_0x0092
        L_0x001a:
            int r1 = r10.length()
            if (r1 != 0) goto L_0x0022
            r1 = r0
            goto L_0x0023
        L_0x0022:
            r1 = r2
        L_0x0023:
            java.lang.String r3 = "CShotFastCapture"
            r4 = 0
            if (r1 == 0) goto L_0x002a
            goto L_0x006b
        L_0x002a:
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0054
            kotlin.text.Regex r1 = new kotlin.text.Regex     // Catch: all -> 0x0054
            java.lang.String r6 = "/"
            r1.<init>(r6)     // Catch: all -> 0x0054
            java.util.List r10 = r1.split(r10, r2)     // Catch: all -> 0x0054
            java.util.Collection r10 = (java.util.Collection) r10     // Catch: all -> 0x0054
            java.lang.String[] r1 = new java.lang.String[r2]     // Catch: all -> 0x0054
            java.lang.Object[] r10 = r10.toArray(r1)     // Catch: all -> 0x0054
            java.lang.String[] r10 = (java.lang.String[]) r10     // Catch: all -> 0x0054
            int r1 = r10.length     // Catch: all -> 0x0054
            if (r1 <= r0) goto L_0x004d
            int r1 = r10.length     // Catch: all -> 0x0054
            int r1 = r1 + -2
            r10 = r10[r1]     // Catch: all -> 0x0054
            long r4 = java.lang.Long.parseLong(r10)     // Catch: all -> 0x0054
        L_0x004d:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0054
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x0054
            goto L_0x005f
        L_0x0054:
            r10 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x005f:
            java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r10)
            if (r10 == 0) goto L_0x006b
            java.lang.String r1 = "parseCShotFileTime failed "
            com.oplus.aiunit.vision.kg8.o(r3, r1, r10)
        L_0x006b:
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            long r6 = java.lang.Math.abs(r6)
            r8 = 10000(0x2710, double:4.9407E-320)
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 <= 0) goto L_0x007b
            goto L_0x0017
        L_0x007b:
            com.oplus.aiunit.vision.eo2 r10 = new com.oplus.aiunit.vision.eo2
            r10.<init>(r4, r11)
            java.lang.String r11 = "isCShotTemporaryWhenSandbox"
            java.lang.String r1 = "getType"
            java.lang.Object r10 = com.oplus.aiunit.vision.kg8.a(r3, r11, r1, r10)
            java.lang.String r10 = (java.lang.String) r10
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L_0x0091
            goto L_0x0017
        L_0x0091:
            r10 = r0
        L_0x0092:
            if (r10 == 0) goto L_0x0095
            r2 = r0
        L_0x0095:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.fastcapture.a.c(android.content.Context):boolean");
    }

    public final boolean d() {
        if (this.c > 0 || this.d > 0 || this.e > 0) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if ((!this.h.getCaptureFormat().isFastCapture() || !d()) && !f()) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        if (!((Boolean) ps7.G0.getValue()).booleanValue() || (this.f & 268435456) == 0) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "目前看业务还有使用此接口，先保留保障业务旧替换后编译通过", replaceWith = @ReplaceWith(expression = "快拍sdk不提供此接口，删除此接口，原业务统一流程，不区分是那种缩图类型", imports = {}))
    public final boolean g() {
        if ((!this.h.getCaptureFormat().isQuick() || !d()) && !f()) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "目前看业务还有使用此接口，先保留保障业务旧替换后编译通过", replaceWith = @ReplaceWith(expression = "快拍sdk不提供此接口，删除此接口，原业务统一流程，不区分是那种缩图类型", imports = {}))
    public final boolean h() {
        if (!this.h.getCaptureFormat().isTmp() || !d()) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FastCaptureDetector(path=");
        xr4.c(que.b, this.f13583a, sb, " fastCaptureType=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ a(String str, long j, long j2, int i, int i2, long j3, int i3) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : j, (i3 & 4) != 0 ? 0 : j2, (i3 & 8) != 0 ? 0 : i, (i3 & 16) == 0 ? i2 : 0, (i3 & 32) == 0 ? j3 : 0);
    }
}
