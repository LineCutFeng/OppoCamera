package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.oplus.aiunit.vision.iqa;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.util.WatermarkStyleDataProcessor;
import com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkCameraSettingOperator.kt */
@SourceDebugExtension({"SMAP\nWatermarkCameraSettingOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkCameraSettingOperator.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSettingOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,472:1\n1#2:473\n1855#3,2:474\n1855#3,2:476\n*S KotlinDebug\n*F\n+ 1 WatermarkCameraSettingOperator.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkCamera/WatermarkCameraSettingOperator\n*L\n446#1:474,2\n449#1:476,2\n*E\n"})
/* loaded from: classes10.dex */
public final class zon {

    /* renamed from: a  reason: collision with root package name */
    public final Application f13085a;
    public final boolean b;
    public final iqa.a c;
    public final WatermarkMasterStyle d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final ArrayList<Uri> f = new ArrayList<>();
    public final ArrayList<String> g = new ArrayList<>();

    /* compiled from: WatermarkCameraSettingOperator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addFilePathResourceToMap fail: " + this.$it;
        }
    }

    /* compiled from: WatermarkCameraSettingOperator.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "copyFileByPath fail: " + this.$it;
        }
    }

    /* compiled from: WatermarkCameraSettingOperator.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ zon this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zon zon) {
            super(0);
            this.this$0 = zon;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "MasterStyleDebug:[getUriAndMd5List]: uris:" + this.this$0.f + ", md5List:" + this.this$0.g;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.String] */
    public zon(Application application, WatermarkMasterStyle watermarkMasterStyle, boolean z, boolean z2) {
        GalleryApplication galleryApplication;
        fqa fqa;
        boolean z3;
        Intrinsics.checkNotNullParameter(application, "app");
        Intrinsics.checkNotNullParameter(watermarkMasterStyle, "masterStyle");
        this.f13085a = application;
        this.b = z;
        Context applicationContext = application.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null && (fqa = (fqa) galleryApplication.a(fqa.class)) != null) {
            try {
                WatermarkStyleOperatorImpl E = fqa.E(watermarkMasterStyle.deepCopy());
                E.getClass();
                WatermarkStyleOperatorImpl.a aVar = new WatermarkStyleOperatorImpl.a();
                this.c = aVar;
                WatermarkMasterStyle watermarkMasterStyle2 = E.c;
                this.d = watermarkMasterStyle2;
                if (watermarkMasterStyle2 != null) {
                    z3 = watermarkMasterStyle2.isSupportP3ColorGamut(z);
                } else {
                    z3 = false;
                }
                this.b = z3;
                String i = bq4.i("market_name", th);
                i = i == null ? Build.MODEL : i;
                Intrinsics.checkNotNull(i);
                String b2 = atn.b(i);
                if (b2 != null) {
                    WatermarkStyleDataProcessor.a(E, b2);
                }
                if (z2) {
                    WatermarkStyleDataProcessor.g(watermarkMasterStyle2, E, aVar, true);
                }
                WatermarkStyleDataProcessor watermarkStyleDataProcessor = WatermarkStyleDataProcessor.f14241a;
                E.x();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(fqa, th);
                }
            }
        }
    }

    public static boolean b(String str, String str2) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            CloseableKt.closeFinally(fileInputStream, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            return true;
        }
        kg8.l("WatermarkCameraSettingOperator", 3, "[copyFile] failed:" + r4.getMessage(), null);
        return false;
    }

    public final void a(String str, Function1<? super File, Unit> function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            File file = new File(str);
            String b2 = mhc.b(file);
            LinkedHashMap linkedHashMap = this.e;
            Intrinsics.checkNotNull(b2);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            linkedHashMap.put(b2, absolutePath);
            function1.invoke(file);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s("WatermarkCameraSettingOperator", 5, null, new a(r3), 4);
        }
    }

    public final void c(String str, String str2, Function1<? super File, Unit> function1) {
        Object obj;
        String str3;
        try {
            Result.Companion companion = Result.Companion;
            File file = new File(str);
            String b2 = mhc.b(file);
            File file2 = new File(this.f13085a.getFilesDir(), str2);
            boolean exists = file2.exists();
            LinkedHashMap linkedHashMap = this.e;
            if (exists) {
                String b3 = mhc.b(file2);
                if (Intrinsics.areEqual(b2, b3)) {
                    Intrinsics.checkNotNull(b3);
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    linkedHashMap.put(b3, absolutePath);
                    WatermarkMasterStyle.Companion companion2 = WatermarkMasterStyle.Companion;
                    WatermarkMasterStyle watermarkMasterStyle = this.d;
                    if (watermarkMasterStyle != null) {
                        str3 = watermarkMasterStyle.getStyleId();
                    } else {
                        str3 = null;
                    }
                    if (companion2.isRestrictStyle(str3)) {
                        function1.invoke(file2);
                        return;
                    }
                    return;
                }
                String absolutePath2 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                String absolutePath3 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                if (b(absolutePath2, absolutePath3)) {
                    String b4 = mhc.b(file2);
                    Intrinsics.checkNotNull(b4);
                    String absolutePath4 = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                    linkedHashMap.put(b4, absolutePath4);
                    function1.invoke(file2);
                    return;
                }
            } else if (file2.createNewFile()) {
                String absolutePath5 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath5, "getAbsolutePath(...)");
                String absolutePath6 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath6, "getAbsolutePath(...)");
                if (b(absolutePath5, absolutePath6)) {
                    String b5 = mhc.b(file2);
                    Intrinsics.checkNotNull(b5);
                    String absolutePath7 = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath7, "getAbsolutePath(...)");
                    linkedHashMap.put(b5, absolutePath7);
                    function1.invoke(file2);
                    return;
                }
            } else {
                return;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("WatermarkCameraSettingOperator", 5, null, new b(r5), 4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02ba  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x03e4  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0437  */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x052c A[LOOP:2: B:285:0x0524->B:287:0x052c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x0553 A[LOOP:3: B:289:0x054b->B:291:0x0553, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0563  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x0543 A[EDGE_INSN: B:342:0x0543->B:288:0x0543 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x055d A[EDGE_INSN: B:343:0x055d->B:292:0x055d ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.util.ArrayList<android.net.Uri>, java.util.ArrayList<java.lang.String>> d() {
        /*
        // Method dump skipped, instructions count: 1394
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zon.d():kotlin.Pair");
    }
}
