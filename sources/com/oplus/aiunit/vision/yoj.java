package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.heifwriter.HeifWriter;
import com.heytap.addon.media.OplusHeifConverter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareHEIFService.kt */
/* loaded from: classes8.dex */
public final class yoj extends loj {
    public final boolean b;
    public final Lazy c = LazyKt.lazy(new c(this));

    /* compiled from: SecurityShareHEIFService.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<hla> {
        final /* synthetic */ yoj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(yoj yoj) {
            super(0);
            this.this$0 = yoj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hla invoke() {
            yoj yoj = this.this$0;
            if (yoj.b) {
                return new b();
            }
            return new a();
        }
    }

    public yoj(boolean z) {
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.hla
    public final String d(qlc qlc, boolean z) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return ((hla) this.c.getValue()).d(qlc, z);
    }

    @Override // com.oplus.aiunit.vision.moj, com.oplus.aiunit.vision.hla
    public final boolean e(String str, List list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "cacheFilePath");
        Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
        return ((hla) this.c.getValue()).e(str, list, z, z2);
    }

    /* compiled from: SecurityShareHEIFService.kt */
    /* loaded from: classes8.dex */
    public final class a implements hla {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hla
        public final String d(qlc qlc, boolean z) {
            Object obj;
            Bitmap k;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            long currentTimeMillis = System.currentTimeMillis();
            yoj yoj = yoj.this;
            try {
                Result.Companion companion = Result.Companion;
                yoj.getClass();
                k = loj.k(qlc);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (k != null) {
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                String h = yoj.h(w, z);
                HeifWriter build = new HeifWriter.Builder(h, k.getWidth(), k.getHeight(), 2).setQuality(96).setRotation(qlc.K()).build();
                build.start();
                build.addBitmap(k);
                build.stop(5000);
                AutoCloseableKt.closeFinally(build, null);
                return h;
            }
            obj = Result.m99constructorimpl(null);
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.o("SecurityShareHeifService", "writeCacheFile filePath = " + que.b.a(qlc.w()), r7);
            }
            xn.c(currentTimeMillis, new StringBuilder("writeCacheFile cos time = "), "SecurityShareHeifService", null);
            return null;
        }

        @Override // com.oplus.aiunit.vision.hla
        public final boolean e(String str, List list, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "cacheFilePath");
            Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
            return true;
        }

        @Override // com.oplus.aiunit.vision.hla
        public final void b() {
        }
    }

    /* compiled from: SecurityShareHEIFService.kt */
    /* loaded from: classes8.dex */
    public final class b implements hla {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.hla
        public final String d(qlc qlc, boolean z) {
            String str;
            boolean z2;
            IOException e;
            FileInputStream fileInputStream;
            FileOutputStream fileOutputStream;
            FileInputStream fileInputStream2;
            FileInputStream fileInputStream3;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            String w = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            if (z) {
                str = noj.b() + System.currentTimeMillis() + ".jpg";
            } else {
                str = noj.b() + com.oplus.gallery.standard_lib.file.utils.a.z(w) + ".jpg";
            }
            String b = noj.b();
            if (b != null) {
                tt7 tt7 = new tt7(b);
                if (!tt7.e()) {
                    z2 = tt7.x();
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            FileInputStream fileInputStream4 = null;
            if (!z2) {
                kg8.o("SecurityShareHeifService", "getCacheSaveFilePath !SecurityShareCacheFileUtils.checkCacheExists()", null);
            }
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    fileInputStream2 = new FileInputStream(qlc.w());
                } catch (IOException e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e3) {
                e = e3;
                fileOutputStream = null;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream3 = null;
            }
            try {
                Set<String> set = bx9.f2574a;
                Intrinsics.checkNotNullParameter(fileInputStream2, "inputStream");
                Intrinsics.checkNotNullParameter(fileOutputStream, "outputStream");
                boolean convertHeifToJpegFromStream = OplusHeifConverter.convertHeifToJpegFromStream(fileInputStream2, 95, fileOutputStream);
                if (!convertHeifToJpegFromStream) {
                    yfa.a(fileInputStream2);
                    yfa.a(fileOutputStream);
                    fileInputStream = new FileInputStream(qlc.w());
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                        try {
                            convertHeifToJpegFromStream = BitmapFactory.decodeStream(fileInputStream).compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream2);
                            fileOutputStream = fileOutputStream2;
                            fileInputStream2 = fileInputStream;
                        } catch (IOException e4) {
                            e = e4;
                            fileOutputStream = fileOutputStream2;
                            try {
                                kg8.o("SecurityShareHeifService", "writeCacheFile data = " + que.b.a(qlc.w()) + " to transcode stream: " + e, null);
                                fileInputStream2 = fileInputStream;
                                yfa.a(fileOutputStream);
                                yfa.a(fileInputStream2);
                                return null;
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream4 = fileInputStream;
                                fileInputStream3 = fileInputStream4;
                                fileInputStream4 = fileOutputStream;
                                yfa.a(fileInputStream4);
                                yfa.a(fileInputStream3);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream4 = fileOutputStream2;
                            fileInputStream3 = fileInputStream;
                            yfa.a(fileInputStream4);
                            yfa.a(fileInputStream3);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                    } catch (Throwable th5) {
                        th = th5;
                        fileInputStream4 = fileOutputStream;
                    }
                }
                kg8.e("SecurityShareHeifService", "writeCacheFile result = " + convertHeifToJpegFromStream, null);
                if (convertHeifToJpegFromStream) {
                    yfa.a(fileOutputStream);
                    yfa.a(fileInputStream2);
                    return str;
                }
            } catch (IOException e6) {
                e = e6;
                fileInputStream = fileInputStream2;
            } catch (Throwable th6) {
                th = th6;
                fileInputStream4 = fileInputStream2;
                fileInputStream3 = fileInputStream4;
                fileInputStream4 = fileOutputStream;
                yfa.a(fileInputStream4);
                yfa.a(fileInputStream3);
                throw th;
            }
            yfa.a(fileOutputStream);
            yfa.a(fileInputStream2);
            return null;
        }

        @Override // com.oplus.aiunit.vision.hla
        public final boolean e(String str, List list, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "cacheFilePath");
            Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
            return yoj.this.l(str, list, z, z2);
        }

        @Override // com.oplus.aiunit.vision.hla
        public final void b() {
        }
    }
}
