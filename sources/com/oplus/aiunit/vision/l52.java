package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import com.oplus.camera.jni.IccProfile;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapSaveUtils.kt */
@SourceDebugExtension({"SMAP\nBitmapSaveUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapSaveUtils.kt\ncom/oplus/gallery/foundation/util/graphic/BitmapSaveUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes9.dex */
public final class l52 {

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveBitmap, some param is error";
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ColorSpace $colorSpace;
        final /* synthetic */ ColorSpace $displayP3;
        final /* synthetic */ boolean $hasGainmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ColorSpace colorSpace, ColorSpace colorSpace2, boolean z) {
            super(0);
            this.$colorSpace = colorSpace;
            this.$displayP3 = colorSpace2;
            this.$hasGainmap = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveBitmap. colorSpace: " + this.$colorSpace + ", displayP3 = " + this.$displayP3 + ", hasGainmap: " + this.$hasGainmap;
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("saveBitmap: origin compress, cost = "));
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("saveBitmap: compressBitmapToFileForJpegr, cost = "));
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("saveBitmap: compressBitmapToFile, cost = "));
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ tt7 $file;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(tt7 tt7) {
            super(0);
            this.$file = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveBitmap, Saving bitmap failed, delete pre-created file: " + this.$file;
        }
    }

    /* compiled from: BitmapSaveUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveBitmap, delete file failed!";
        }
    }

    @JvmStatic
    public static final tt7 a(Bitmap bitmap, ColorSpace colorSpace, tt7 tt7, Bitmap.CompressFormat compressFormat, int i) {
        Object obj;
        boolean z;
        boolean z2;
        Bitmap bitmap2;
        boolean z3;
        boolean z4;
        float f2;
        Gainmap gainmap;
        if (bitmap == null || tt7 == null || compressFormat == null) {
            kg8.H("BitmapSaveUtils", 3, a.INSTANCE);
            return null;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long currentTimeMillis = System.currentTimeMillis();
        boolean z5 = true;
        try {
            Result.Companion companion = Result.Companion;
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
            if (!h01.c() || bitmap.getGainmap() == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            kg8.c("BitmapSaveUtils", 3, new b(colorSpace, colorSpace2, z2));
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                bitmap2 = bitmap.copy(config2, true);
                Intrinsics.checkNotNullExpressionValue(bitmap2, "copy(...)");
                if (h01.c() && bitmap.getGainmap() != null) {
                    bitmap2.setGainmap(ihe.c(bitmap.getGainmap()));
                }
                bitmap.recycle();
            } else {
                bitmap2 = bitmap;
            }
            if (!Intrinsics.areEqual(colorSpace, colorSpace2)) {
                mk4.f7211a.getClass();
                if (mk4.c()) {
                    mk4.b(colorSpace, bitmap2);
                } else {
                    w52.I(bitmap2, colorSpace, "BitmapSaveUtils#saveBitmap");
                }
                FileOutputStream fileOutputStream = new FileOutputStream(tt7.i());
                Boolean valueOf = Boolean.valueOf(bitmap2.compress(compressFormat, i, fileOutputStream));
                CloseableKt.closeFinally(fileOutputStream, null);
                valueOf.booleanValue();
                kg8.c("BitmapSaveUtils", 3, new c(currentTimeMillis));
                z3 = valueOf.booleanValue();
            } else if (z2) {
                w52.I(bitmap2, colorSpace, "BitmapSaveUtils#saveBitmap");
                if (!h01.c() || (gainmap = bitmap2.getGainmap()) == null) {
                    f2 = -1.0f;
                } else {
                    Intrinsics.checkNotNull(gainmap);
                    f2 = com.oplus.gallery.addon.graphics.a.b(gainmap);
                }
                if (IccProfile.compressBitmapToFileForJpegr(bitmap2, i, f2, tt7.f()) == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kg8.c("BitmapSaveUtils", 3, new d(currentTimeMillis));
            } else {
                w52.I(bitmap2, colorSpace, "BitmapSaveUtils#saveBitmap");
                if (IccProfile.compressBitmapToFile(bitmap2, i, tt7.f()) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Boolean valueOf2 = Boolean.valueOf(z4);
                valueOf2.booleanValue();
                kg8.c("BitmapSaveUtils", 3, new e(currentTimeMillis));
                z3 = valueOf2.booleanValue();
            }
            booleanRef.element = z3;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.K("BitmapSaveUtils", "saveBitmap, onFailure", r0);
            z5 = false;
        }
        if (!booleanRef.element) {
            kg8.s("BitmapSaveUtils", 3, null, new f(tt7), 4);
            if (tt7.e() && tt7.q() && !tt7.d()) {
                kg8.H("BitmapSaveUtils", 3, g.INSTANCE);
            }
            z = false;
        } else {
            z = z5;
        }
        if (z) {
            return tt7;
        }
        throw new FileNotFoundException("saveBitmap, file is not exist!");
    }
}
