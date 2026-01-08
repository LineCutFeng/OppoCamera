package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.rc5;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PhotoSaveImageHelper.kt */
@Deprecated(message = "老大图保存图片到本地时的逻辑，放在此处，后续需要由服务提供保存的能力", replaceWith = @ReplaceWith(expression = "Marked by lichengli", imports = {}))
/* loaded from: classes8.dex */
public final class stg {
    public static final String c;
    public static final String d;
    public static final Map<String, String> e = MapsKt.mapOf(TuplesKt.to("jpg", "image/jpeg"), TuplesKt.to(NveEffectUtil.FILTER_PNG_SUFFIX, "image/png"), TuplesKt.to("gif", "image/gif"), TuplesKt.to("bmp", "image/bmp"), TuplesKt.to("cal", "image/x-cals"), TuplesKt.to("cod", "image/cis-cod"), TuplesKt.to("dcx", "image/x-dcx"), TuplesKt.to("eri", "image/x-eri"), TuplesKt.to("fh4", "image/x-freehand"), TuplesKt.to("fh5", "image/x-freehand"), TuplesKt.to("fhc", "image/x-freehand"), TuplesKt.to("fif", "image/fif"), TuplesKt.to("fpx", "image/x-fpx"), TuplesKt.to("ief", "image/ief"), TuplesKt.to("ifm", "image/gif"), TuplesKt.to("ifs", "image/ifs"), TuplesKt.to("j2k", "image/j2k"), TuplesKt.to("mil", "image/x-cals"), TuplesKt.to("nbmp", "image/nbmp"), TuplesKt.to("nokia-op-logo", "image/vnd.nok-oplogo-color"), TuplesKt.to("pbm", "image/x-portable-bitmap"), TuplesKt.to("pcx", "image/x-pcx"), TuplesKt.to("pda", "image/x-pda"), TuplesKt.to("pgm", "image/x-portable-graymap"), TuplesKt.to("pict", "image/x-pict"), TuplesKt.to("pnm", "image/x-portable-anymap"), TuplesKt.to("ppm", "image/x-portable-pixmap"), TuplesKt.to("qti", "image/x-quicktime"), TuplesKt.to("qtif", "image/x-quicktime"), TuplesKt.to("ras", "image/x-cmu-raster"), TuplesKt.to("rf", "image/vnd.rn-realflash"), TuplesKt.to("rgb", "image/x-rgb"), TuplesKt.to("rp", "image/vnd.rn-realpix"), TuplesKt.to("si6", "image/si6"), TuplesKt.to("si7", "image/vnd.stiwap.sis"), TuplesKt.to("si9", "image/vnd.lgtwap.sis"), TuplesKt.to("svf", "image/vnd"), TuplesKt.to("svg", "image/svg-xml"), TuplesKt.to("svh", "image/svh"), TuplesKt.to("tif", "image/tiff"), TuplesKt.to("tiff", "image/tiff"), TuplesKt.to("toy", "image/toy"), TuplesKt.to("wbmp", "image/vnd.wap.wbmp"), TuplesKt.to("wi", "image/wavelet"), TuplesKt.to("wpng", "image/x-up-wpng"), TuplesKt.to("xbm", "image/x-xbitmap"), TuplesKt.to("xpm", "image/x-xpixmap"), TuplesKt.to("xwd", "image/x-xwindowdump"), TuplesKt.to("heif", "image/heif"), TuplesKt.to("heic", "image/heic"), TuplesKt.to("dng", "image/x-adobe-dng"));

    /* renamed from: a  reason: collision with root package name */
    public final ska f10072a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: PhotoSaveImageHelper.kt */
    @SourceDebugExtension({"SMAP\nPhotoSaveImageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSaveImageHelper.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/PhotoSaveImageHelper$SaveJob\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,314:1\n1#2:315\n215#3,2:316\n*S KotlinDebug\n*F\n+ 1 PhotoSaveImageHelper.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/PhotoSaveImageHelper$SaveJob\n*L\n290#1:316,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements ecb<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f10073a;
        public final qlc b;
        public final String c;
        public boolean d;
        public final ska e;

        public a(Context context, qlc qlc, String str, boolean z, ska ska) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f10073a = context;
            this.b = qlc;
            this.c = str;
            this.d = z;
            this.e = ska;
        }

        public static String c(int i) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(tt7.c);
            sb.append("export");
            sb.append(System.currentTimeMillis());
            if (i > 0) {
                str = bic.a("_", i);
            } else {
                str = "";
            }
            sb.append(str);
            return sb.toString();
        }

        public static void d(tt7 tt7, Uri uri) {
            if (uri != null) {
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.d = com.oplus.gallery.standard_lib.file.utils.a.q(tt7.f());
                aVar.f = new g4h(tt7, 2);
                x2b x2b = new x2b(aVar);
                ufi ufi = j35.b.f5733a;
                ufi.getClass();
                ufi.a(x2b.f6622a).c(x2b);
            }
        }

        public final void a(Uri uri, String str) {
            boolean z;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                tt7 tt7 = new tt7(str);
                if (tt7.e()) {
                    rc5.a aVar = new rc5.a();
                    aVar.f9367a = tt7;
                    aVar.b = Boolean.TRUE;
                    aVar.c = uri;
                    if (!ut7.j().d(this.f10073a, new rc5(aVar))) {
                        kg8.o("ShareUriItemSaveAction", "run delete file failed", null);
                    }
                }
            }
        }

        public final String b() {
            qlc qlc = this.b;
            if (qlc == null) {
                return "";
            }
            for (Map.Entry<String, String> entry : stg.e.entrySet()) {
                String key = entry.getKey();
                String H = qlc.H();
                Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(entry.getValue(), H, false, 2, null)) {
                    return lda.b(".", key);
                }
            }
            return "";
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:85:0x017a */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x0171 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:78:0x016b */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:97:0x01a8 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [com.oplus.gallery.business_lib.model.data.base.MediaObject, com.oplus.aiunit.vision.qlc] */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8, types: [java.io.Closeable, java.io.FileInputStream] */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x013e  */
        /* JADX WARNING: Removed duplicated region for block: B:77:0x0168 A[Catch: Exception -> 0x0171, all -> 0x01a8, TryCatch #4 {all -> 0x01a8, blocks: (B:61:0x0128, B:69:0x0140, B:70:0x0142, B:72:0x0149, B:74:0x014f, B:75:0x0164, B:77:0x0168, B:79:0x016d, B:92:0x0185, B:94:0x018a, B:95:0x018d), top: B:106:0x0064 }] */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x016d A[Catch: Exception -> 0x0171, all -> 0x01a8, TRY_LEAVE, TryCatch #4 {all -> 0x01a8, blocks: (B:61:0x0128, B:69:0x0140, B:70:0x0142, B:72:0x0149, B:74:0x014f, B:75:0x0164, B:77:0x0168, B:79:0x016d, B:92:0x0185, B:94:0x018a, B:95:0x018d), top: B:106:0x0064 }] */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x018a A[Catch: all -> 0x01a8, TryCatch #4 {all -> 0x01a8, blocks: (B:61:0x0128, B:69:0x0140, B:70:0x0142, B:72:0x0149, B:74:0x014f, B:75:0x0164, B:77:0x0168, B:79:0x016d, B:92:0x0185, B:94:0x018a, B:95:0x018d), top: B:106:0x0064 }] */
        /* JADX WARNING: Unknown variable types count: 2 */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Void e(com.oplus.aiunit.vision.fcb r13) {
            /*
            // Method dump skipped, instructions count: 437
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.stg.a.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }

        public final void f(int i) {
            bm9.a("saveErrorCallback, code = ", i, "ShareUriItemSaveAction", null);
            ska ska = this.e;
            if (ska != null) {
                ska.a();
            }
        }

        public final void g(String str) {
            kg8.e("ShareUriItemSaveAction", "saveSuccessCallBack, saveFilePath = ".concat(str), null);
            ska ska = this.e;
            if (ska != null) {
                ska.b(str);
            }
        }
    }

    /* compiled from: PhotoSaveImageHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<rtb> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final rtb invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new rtb(context, R$string.common_msg_saving);
        }
    }

    /* compiled from: PhotoSaveImageHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c implements wd8<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ stg f10074a;

        public c(stg stg) {
            this.f10074a = stg;
        }

        @Override // com.oplus.aiunit.vision.wd8
        public final void a(Future<Void> future) {
            Intrinsics.checkNotNullParameter(future, "future");
            ((rtb) this.f10074a.b.getValue()).a(300);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        String str = tt7.c;
        c = o58.a(sb, str, "Download", str);
        d = v83.a(str, "Gallery", str, ".ShareCache");
    }

    public stg(ska ska) {
        this.f10072a = ska;
    }

    public final void a(t5o t5o, qlc qlc, String str, boolean z) {
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(str, "dirPath");
        ((rtb) this.b.getValue()).e(500);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        t5o.i(new a(context, qlc, str, z, this.f10072a), new c(this));
    }
}
