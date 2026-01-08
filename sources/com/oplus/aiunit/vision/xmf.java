package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import android.util.Rational;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoDetails.kt */
@SourceDebugExtension({"SMAP\nPhotoDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetails.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1785:1\n1855#2,2:1786\n1855#2,2:1789\n1855#2,2:1791\n1855#2,2:1793\n1855#2,2:1795\n1#3:1788\n*S KotlinDebug\n*F\n+ 1 PhotoDetails.kt\ncom/oplus/gallery/photo_page/viewmodel/details/PhotoDetails\n*L\n711#1:1786,2\n805#1:1789,2\n812#1:1791,2\n1395#1:1793,2\n1402#1:1795,2\n*E\n"})
/* loaded from: classes7.dex */
public final class xmf {
    public static final List<Long> h = CollectionsKt.listOf((Object[]) new Long[]{1048576L, 128L, 134217728L, 64L, 2L, 536870912L});
    public static final List<Long> i = CollectionsKt.listOf((Object[]) new Long[]{8192L, 1024L, 2048L});

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f12187a;
    public PhotoItemViewData b;
    public final CoroutineScope c;
    public final Application d;
    public qlc e;
    public final arf f;
    public jae g;

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getItemActualFocalLength> fovFocalLength is empty: " + this.this$0.e.b;
        }
    }

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getItemActualFocalLength> fovFocalLength is error: " + this.this$0.e.b;
        }
    }

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getItemFromAlbumName> path is null: " + this.this$0.e.b;
        }
    }

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getItemParentPath> filePath is null: " + this.this$0.e.b;
        }
    }

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getItemShootingInfo> model is empty: " + this.this$0.e.b;
        }
    }

    /* compiled from: PhotoDetails.kt */
    /* loaded from: classes7.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ xmf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(xmf xmf) {
            super(0);
            this.this$0 = xmf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<loadPhotoDetails> mediaItem is not loaded: " + this.this$0.e.b;
        }
    }

    static {
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath();
        char c2 = File.separatorChar;
    }

    public xmf(PhotoViewModel photoViewModel, PhotoItemViewData photoItemViewData, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        Intrinsics.checkNotNullParameter(coroutineScope, "viewModelScope");
        this.f12187a = photoViewModel;
        this.b = photoItemViewData;
        this.c = coroutineScope;
        this.d = photoViewModel.f14556a;
        j H = photoViewModel.H();
        PhotoItemViewData photoItemViewData2 = this.b;
        H.getClass();
        qlc u = j.u(photoItemViewData2);
        if (u == null) {
            u = qlc.U;
            Intrinsics.checkNotNullExpressionValue(u, "EMPTY_ITEM");
        }
        this.e = u;
        this.f = new arf();
        u(null);
    }

    public static final String a(xmf xmf, vjc vjc) {
        String str;
        xmf.getClass();
        Object d2 = vjc.d(103);
        if (d2 instanceof String) {
            str = (String) d2;
        } else {
            str = null;
        }
        if (str == null) {
            kg8.H("PhotoDetails", 3, new smf(xmf));
            return "-";
        }
        String c2 = jyl.c(StringsKt__StringsJVMKt.replace$default(i(Double.parseDouble(str)), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "", false, 4, (Object) null));
        if (Intrinsics.areEqual(c2, "-")) {
            return "-";
        }
        return lda.b("​f ", c2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a2, code lost:
        if (r8 == null) goto L_0x00ad;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String b(com.oplus.aiunit.vision.xmf r8, com.oplus.aiunit.vision.vjc r9) {
        /*
            java.lang.Double r0 = r8.l(r9)
            r1 = 1
            r2 = 3
            java.lang.String r3 = "PhotoDetails"
            r4 = 0
            java.lang.String r5 = "-"
            if (r0 == 0) goto L_0x0032
            java.lang.String r9 = r0.toString()     // Catch: NumberFormatException -> 0x0027
            java.lang.String r6 = " "
            java.lang.String r7 = ""
            java.lang.String r9 = kotlin.text.StringsKt.C(r9, r6, r7)     // Catch: NumberFormatException -> 0x0027
            double r6 = java.lang.Double.parseDouble(r9)     // Catch: NumberFormatException -> 0x0027
            java.lang.Double r9 = java.lang.Double.valueOf(r6)     // Catch: NumberFormatException -> 0x0027
            java.lang.String r8 = j(r9)     // Catch: NumberFormatException -> 0x0027
            goto L_0x00ae
        L_0x0027:
            r9 = move-exception
            com.oplus.aiunit.vision.tmf r6 = new com.oplus.aiunit.vision.tmf
            r6.<init>(r8, r0)
            com.oplus.aiunit.vision.kg8.m(r3, r2, r9, r6)
            goto L_0x00ad
        L_0x0032:
            r0 = 102(0x66, float:1.43E-43)
            java.lang.Object r6 = r9.d(r0)
            if (r6 == 0) goto L_0x004d
            java.lang.String r6 = r6.toString()
            if (r6 == 0) goto L_0x004d
            int r6 = r6.length()
            if (r6 <= 0) goto L_0x0048
            r6 = r1
            goto L_0x0049
        L_0x0048:
            r6 = r4
        L_0x0049:
            if (r6 != r1) goto L_0x004d
            r6 = r1
            goto L_0x004e
        L_0x004d:
            r6 = r4
        L_0x004e:
            if (r6 == 0) goto L_0x00a5
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x007f
            java.lang.Object r9 = r9.d(r0)     // Catch: all -> 0x007f
            java.lang.String r9 = r9.toString()     // Catch: all -> 0x007f
            android.util.Rational r0 = android.util.Rational.parseRational(r9)     // Catch: all -> 0x007f
            int r6 = r0.getDenominator()     // Catch: all -> 0x007f
            if (r6 != 0) goto L_0x006e
            com.oplus.aiunit.vision.umf r0 = new com.oplus.aiunit.vision.umf     // Catch: all -> 0x007f
            r0.<init>(r8, r9)     // Catch: all -> 0x007f
            com.oplus.aiunit.vision.kg8.H(r3, r2, r0)     // Catch: all -> 0x007f
            r9 = r5
            goto L_0x007a
        L_0x006e:
            double r6 = r0.doubleValue()     // Catch: all -> 0x007f
            java.lang.Double r9 = java.lang.Double.valueOf(r6)     // Catch: all -> 0x007f
            java.lang.String r9 = j(r9)     // Catch: all -> 0x007f
        L_0x007a:
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x007f
            goto L_0x008a
        L_0x007f:
            r9 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x008a:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r0 == 0) goto L_0x0098
            com.oplus.aiunit.vision.vmf r6 = new com.oplus.aiunit.vision.vmf
            r6.<init>(r8)
            com.oplus.aiunit.vision.kg8.m(r3, r2, r0, r6)
        L_0x0098:
            boolean r8 = kotlin.Result.m105isFailureimpl(r9)
            if (r8 == 0) goto L_0x009f
            r9 = 0
        L_0x009f:
            r8 = r9
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L_0x00ae
            goto L_0x00ad
        L_0x00a5:
            com.oplus.aiunit.vision.wmf r9 = new com.oplus.aiunit.vision.wmf
            r9.<init>(r8)
            com.oplus.aiunit.vision.kg8.H(r3, r2, r9)
        L_0x00ad:
            r8 = r5
        L_0x00ae:
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r9 != 0) goto L_0x00c5
            int r9 = r8.length()
            if (r9 != 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            r1 = r4
        L_0x00bc:
            if (r1 == 0) goto L_0x00bf
            goto L_0x00c5
        L_0x00bf:
            java.lang.String r9 = " mm"
            java.lang.String r5 = r8.concat(r9)
        L_0x00c5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xmf.b(com.oplus.aiunit.vision.xmf, com.oplus.aiunit.vision.vjc):java.lang.String");
    }

    public static final String c(xmf xmf, vjc vjc) {
        String str;
        boolean z;
        boolean z2;
        xmf.getClass();
        Object d2 = vjc.d(110);
        String str2 = null;
        if (d2 instanceof String) {
            str = (String) d2;
        } else {
            str = null;
        }
        boolean z3 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("PhotoDetails", 3, new ymf(xmf));
        } else {
            String str3 = "front";
            if (!(StringsKt__StringsKt.contains$default(str, str3, false, 2, (Object) null))) {
                str3 = "micro";
                if (!(StringsKt__StringsKt.contains$default(str, str3, false, 2, (Object) null))) {
                    str3 = "macro";
                    if (!(StringsKt__StringsKt.contains$default(str, str3, false, 2, (Object) null))) {
                        str3 = "ultra wide";
                        if (!(StringsKt__StringsKt.contains$default(str, str3, false, 2, (Object) null))) {
                            if (StringsKt__StringsKt.contains$default(str, "wide", false, 2, (Object) null)) {
                                return "wide";
                            }
                            if (!(StringsKt__StringsKt.contains$default(str, "tele", false, 2, (Object) null))) {
                                if (StringsKt__StringsKt.contains$default(str, "back", false, 2, (Object) null)) {
                                    Double m = xmf.m(vjc);
                                    if (m == null || !xmf.t()) {
                                        kg8.H("PhotoDetails", 3, new zmf(xmf));
                                    } else if (m.doubleValue() >= 0.0d) {
                                        if (m.doubleValue() >= 20.0d) {
                                            if (m.doubleValue() < 40.0d) {
                                                return "wide";
                                            }
                                        }
                                    }
                                    return "back";
                                }
                                Object d3 = vjc.d(114);
                                if (d3 instanceof String) {
                                    str2 = (String) d3;
                                }
                                if (str2 == null || str2.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2 || (!(StringsKt__StringsKt.contains$default(str2, ProductBrand.OPPO_BRAND.getBrand(), false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str2, ProductBrand.ONEPLUS_BRAND.getBrand(), false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str2, ProductBrand.REALME_BRAND.getBrand(), false, 2, (Object) null)))) {
                                    z3 = false;
                                }
                                if (!z3) {
                                    return "has_info";
                                }
                            }
                            return "tele";
                        }
                    }
                }
            }
            return str3;
        }
        return "none";
    }

    public static final String d(xmf xmf, vjc vjc) {
        String str;
        String str2;
        xmf.getClass();
        boolean z = true;
        if (!h01.d()) {
            kg8.H("PhotoDetails", 3, cnf.INSTANCE);
            return "-";
        }
        Object d2 = vjc.d(109);
        Double d3 = null;
        if (d2 instanceof String) {
            str = (String) d2;
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0)) {
            z = false;
        }
        if (z) {
            kg8.H("PhotoDetails", 3, new dnf(xmf));
            return "-";
        }
        Rational parseRational = Rational.parseRational(str);
        if (parseRational != null) {
            d3 = Double.valueOf(parseRational.doubleValue());
        }
        if (d3 != null) {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0.0");
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                str2 = decimalFormat.format(d3.doubleValue());
            } catch (NumberFormatException unused) {
                str2 = "-";
            }
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "-";
        }
        String str3 = StringsKt__StringsJVMKt.replace$default(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "", false, 4, (Object) null);
        if (Intrinsics.areEqual(str3, "-")) {
            return "-";
        }
        return "ev " + jyl.c(str3);
    }

    public static final String e(xmf xmf, vjc vjc) {
        String str;
        boolean z;
        String str2;
        xmf.getClass();
        Object d2 = vjc.d(104);
        if (d2 instanceof String) {
            str = (String) d2;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("PhotoDetails", 3, new inf(xmf));
            return "-";
        }
        String str3 = StringsKt__StringsJVMKt.replace$default(str, ",", ".", false, 4, (Object) null);
        try {
            String c2 = jyl.c(str3);
            Intrinsics.checkNotNullExpressionValue(c2, "decimalFormat(...)");
            int parseInt = Integer.parseInt(c2);
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0");
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                str2 = decimalFormat.format(Integer.valueOf(parseInt));
                Intrinsics.checkNotNull(str2);
            } catch (NumberFormatException unused) {
                str2 = "-";
            }
            String str4 = StringsKt__StringsJVMKt.replace$default(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "", false, 4, (Object) null);
            if (Intrinsics.areEqual(str4, "-")) {
                return "-";
            }
            return "ISO " + str4;
        } catch (NumberFormatException unused2) {
            return lda.b("ISO ", str3);
        }
    }

    public static final String f(xmf xmf, vjc vjc) {
        String str;
        boolean z;
        String str2;
        xmf.getClass();
        Object d2 = vjc.d(108);
        Context context = null;
        if (d2 instanceof String) {
            str = (String) d2;
        } else {
            str = null;
        }
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("PhotoDetails", 3, new pnf(xmf));
            return "-";
        }
        try {
            double parseDouble = Double.parseDouble(str);
            if (parseDouble > 0.25d || parseDouble <= 0.0d) {
                if (parseDouble % ((double) 1) == 0.0d) {
                    z2 = true;
                }
                if (z2) {
                    str2 = String.valueOf((int) parseDouble);
                } else {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    NumberFormat numberInstance = NumberFormat.getNumberInstance(xxb.a(context));
                    numberInstance.setMaximumFractionDigits(1);
                    str2 = numberInstance.format(parseDouble);
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                }
            } else {
                StringBuilder sb = new StringBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                String format = String.format(xxb.a(context3), TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                sb.append(format);
                Context context4 = zt4.f13129a;
                if (context4 != null) {
                    context = context4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                String format2 = String.format(xxb.a(context), "/%d", Arrays.copyOf(new Object[]{Integer.valueOf((int) ((((double) 1.0f) / parseDouble) + ((double) 0.5f)))}, 1));
                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                sb.append(format2);
                str2 = sb.toString();
            }
            return StringsKt__StringsJVMKt.replace$default(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "", false, 4, (Object) null) + " s";
        } catch (NumberFormatException e2) {
            kg8.G(3, "PhotoDetails", "[getItemShutterSpeed]case:INDEX_EXPOSURE_TIME：" + e2);
            return "- s";
        }
    }

    public static String g(String str) {
        int i2;
        if ((!(StringsKt__StringsJVMKt.startsWith$default(str, "Screenshot_", false, 2, null)) && !(StringsKt__StringsJVMKt.startsWith$default(str, "Record_", false, 2, null))) || (i2 = StringsKt__StringsKt.lastIndexOf$default(str, "_", 0, false, 6, (Object) null)) <= 10) {
            return str;
        }
        String substring = str.substring(0, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static String h(String str, String str2, String str3) {
        int i2 = StringsKt__StringsKt.lastIndexOf$default(str, str2, 0, false, 6, (Object) null);
        if (i2 < 0 || i2 >= str.length()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (Intrinsics.areEqual(str3, TtmlNode.RUBY_BEFORE)) {
            while (true) {
                i2--;
                if (i2 < 0 || (!Character.isDigit(str.charAt(i2)) && !Intrinsics.areEqual(String.valueOf(str.charAt(i2)), "."))) {
                    break;
                }
                sb.insert(0, str.charAt(i2));
            }
        } else {
            int length = str2.length() + i2;
            while (length < str.length() && (Character.isDigit(str.charAt(length)) || Intrinsics.areEqual(String.valueOf(str.charAt(length)), "."))) {
                sb.append(str.charAt(length));
                length++;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static String i(double d2) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat("#0.0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            String format = decimalFormat.format(d2);
            Intrinsics.checkNotNull(format);
            return format;
        } catch (NumberFormatException unused) {
            return "";
        }
    }

    public static String j(Double d2) {
        String str = "";
        if (d2 != null) {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0");
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                str = decimalFormat.format(d2.doubleValue());
            } catch (NumberFormatException unused) {
            }
            Intrinsics.checkNotNull(str);
        }
        return str;
    }

    public static String k(long j) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat("#0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            String format = decimalFormat.format(j);
            Intrinsics.checkNotNull(format);
            return format;
        } catch (NumberFormatException unused) {
            return "-";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020 A[Catch: NumberFormatException -> 0x003e, TryCatch #0 {NumberFormatException -> 0x003e, blocks: (B:4:0x000c, B:7:0x0014, B:13:0x0020, B:14:0x0035), top: B:17:0x000c }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035 A[Catch: NumberFormatException -> 0x003e, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x003e, blocks: (B:4:0x000c, B:7:0x0014, B:13:0x0020, B:14:0x0035), top: B:17:0x000c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Double l(com.oplus.aiunit.vision.vjc r6) {
        /*
            r5 = this;
            r0 = 112(0x70, float:1.57E-43)
            java.lang.Object r6 = r6.d(r0)
            r0 = 3
            java.lang.String r1 = "PhotoDetails"
            r2 = 0
            if (r6 == 0) goto L_0x0011
            java.lang.String r3 = r6.toString()     // Catch: NumberFormatException -> 0x003e
            goto L_0x0012
        L_0x0011:
            r3 = r2
        L_0x0012:
            if (r3 == 0) goto L_0x001d
            int r3 = r3.length()     // Catch: NumberFormatException -> 0x003e
            if (r3 != 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r3 = 0
            goto L_0x001e
        L_0x001d:
            r3 = 1
        L_0x001e:
            if (r3 != 0) goto L_0x0035
            java.lang.String r6 = r6.toString()     // Catch: NumberFormatException -> 0x003e
            java.lang.String r3 = " "
            java.lang.String r4 = ""
            java.lang.String r6 = kotlin.text.StringsKt.C(r6, r3, r4)     // Catch: NumberFormatException -> 0x003e
            double r3 = java.lang.Double.parseDouble(r6)     // Catch: NumberFormatException -> 0x003e
            java.lang.Double r2 = java.lang.Double.valueOf(r3)     // Catch: NumberFormatException -> 0x003e
            goto L_0x0046
        L_0x0035:
            com.oplus.aiunit.vision.xmf$a r6 = new com.oplus.aiunit.vision.xmf$a     // Catch: NumberFormatException -> 0x003e
            r6.<init>(r5)     // Catch: NumberFormatException -> 0x003e
            com.oplus.aiunit.vision.kg8.H(r1, r0, r6)     // Catch: NumberFormatException -> 0x003e
            goto L_0x0046
        L_0x003e:
            com.oplus.aiunit.vision.xmf$b r6 = new com.oplus.aiunit.vision.xmf$b
            r6.<init>(r5)
            com.oplus.aiunit.vision.kg8.H(r1, r0, r6)
        L_0x0046:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xmf.l(com.oplus.aiunit.vision.vjc):java.lang.Double");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0027 A[Catch: NumberFormatException -> 0x00dc, TryCatch #0 {NumberFormatException -> 0x00dc, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0015, B:10:0x001b, B:16:0x0027, B:18:0x002f, B:21:0x003c, B:27:0x0048, B:29:0x0052, B:31:0x0056, B:33:0x0060, B:36:0x0066, B:42:0x0072, B:44:0x007e, B:46:0x008a, B:53:0x009f, B:59:0x00ab, B:66:0x00b9, B:68:0x00c1, B:70:0x00cb, B:74:0x00d4), top: B:77:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0048 A[Catch: NumberFormatException -> 0x00dc, TryCatch #0 {NumberFormatException -> 0x00dc, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0015, B:10:0x001b, B:16:0x0027, B:18:0x002f, B:21:0x003c, B:27:0x0048, B:29:0x0052, B:31:0x0056, B:33:0x0060, B:36:0x0066, B:42:0x0072, B:44:0x007e, B:46:0x008a, B:53:0x009f, B:59:0x00ab, B:66:0x00b9, B:68:0x00c1, B:70:0x00cb, B:74:0x00d4), top: B:77:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00c1 A[Catch: NumberFormatException -> 0x00dc, TryCatch #0 {NumberFormatException -> 0x00dc, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0015, B:10:0x001b, B:16:0x0027, B:18:0x002f, B:21:0x003c, B:27:0x0048, B:29:0x0052, B:31:0x0056, B:33:0x0060, B:36:0x0066, B:42:0x0072, B:44:0x007e, B:46:0x008a, B:53:0x009f, B:59:0x00ab, B:66:0x00b9, B:68:0x00c1, B:70:0x00cb, B:74:0x00d4), top: B:77:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d2 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Double m(com.oplus.aiunit.vision.vjc r10) {
        /*
        // Method dump skipped, instructions count: 221
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xmf.m(com.oplus.aiunit.vision.vjc):java.lang.Double");
    }

    public final String n() {
        boolean z;
        int e2;
        String str;
        if (this.e.b == null) {
            kg8.H("PhotoDetails", 3, new c(this));
            return "";
        }
        fue o = o();
        if (Intrinsics.areEqual(o, t1l.G1)) {
            String string = this.d.getResources().getString(R$string.main_title_card_case);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (Intrinsics.areEqual(o, t1l.T0)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(o, t1l.i0);
        }
        if (!z || (e2 = com.oplus.gallery.standard_lib.file.utils.a.e(p())) == -1) {
            return "";
        }
        wmc r = r(e2);
        String i2 = com.oplus.gallery.standard_lib.file.utils.a.i(p());
        Intrinsics.checkNotNullExpressionValue(i2, "getBucketNameByBucketPath(...)");
        if (r != null) {
            str = r.E();
        } else {
            str = null;
        }
        if (str == null) {
            return i2;
        }
        return str;
    }

    public final fue o() {
        String t = com.oplus.gallery.standard_lib.file.utils.a.t(p(), true);
        if (Intrinsics.areEqual(t, oj5.i.f())) {
            return t1l.T0;
        }
        if (Intrinsics.areEqual(t, or4.a().f())) {
            return t1l.G1;
        }
        if (Intrinsics.areEqual(t, ((oj5) or4.c.getValue()).f())) {
            return t1l.G1;
        }
        return t1l.i0;
    }

    public final String p() {
        boolean z;
        int i2;
        String w = this.e.w();
        if (w == null || w.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("PhotoDetails", 3, new d(this));
            return null;
        }
        if (vlc.i(this.e)) {
            String w2 = this.e.w();
            Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
            i2 = StringsKt__StringsKt.lastIndexOf$default(w2, File.separatorChar + "Cshot", 0, false, 6, (Object) null);
        } else {
            String w3 = this.e.w();
            Intrinsics.checkNotNullExpressionValue(w3, "getFilePath(...)");
            i2 = StringsKt__StringsKt.lastIndexOf$default(w3, String.valueOf(File.separatorChar), 0, false, 6, (Object) null);
        }
        String w4 = this.e.w();
        Intrinsics.checkNotNullExpressionValue(w4, "getFilePath(...)");
        String substring = w4.substring(0, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public final String q(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return str;
        }
        kg8.H("PhotoDetails", 3, new e(this));
        return "";
    }

    public final wmc r(int i2) {
        fue fue;
        fue fue2;
        fue fue3 = this.e.b;
        while (true) {
            if (fue3 != null) {
                fue = fue3.g();
            } else {
                fue = null;
            }
            if (fue == null) {
                break;
            }
            fue3 = fue3.g();
        }
        String fue4 = t1l.i0.toString();
        Intrinsics.checkNotNullExpressionValue(fue4, "toString(...)");
        String substring = fue4.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        for (String str : StringsKt__StringsKt.split$default(substring, new String[]{"/"}, false, 0, 6, (Object) null)) {
            if (fue3 != null) {
                fue3 = fue3.e(str);
            } else {
                fue3 = null;
            }
        }
        if (fue3 != null) {
            fue2 = fue3.c(i2);
        } else {
            fue2 = null;
        }
        if (fue2 != null) {
            return j45.h(fue2);
        }
        return null;
    }

    public final boolean s() {
        return vlc.x(this.e);
    }

    public final boolean t() {
        arf arf = this.f;
        if (Intrinsics.areEqual(arf.i, "- mm") || Intrinsics.areEqual(arf.i, "-") || Intrinsics.areEqual(arf.j, "f -") || Intrinsics.areEqual(arf.j, "-")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.oplus.aiunit.vision.lf5] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.arf u(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r13) {
        /*
        // Method dump skipped, instructions count: 379
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xmf.u(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData):com.oplus.aiunit.vision.arf");
    }
}
