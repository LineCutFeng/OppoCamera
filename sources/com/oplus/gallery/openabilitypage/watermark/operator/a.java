package com.oplus.gallery.openabilitypage.watermark.operator;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.core.provider.FontsContractCompat;
import com.oplus.aiunit.vision.b9e;
import com.oplus.aiunit.vision.brn;
import com.oplus.aiunit.vision.gqa;
import com.oplus.aiunit.vision.jz9;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m9h;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.qh2;
import com.oplus.aiunit.vision.tv7;
import com.oplus.aiunit.vision.xod;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yrn;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser;
import com.oplus.gallery.openabilitypage.watermark.operator.VideoWatermarkOperator;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nOliveWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,729:1\n1#2:730\n36#3:731\n36#3:732\n36#3:733\n36#3:734\n36#3:735\n36#3:736\n36#3:737\n36#3:738\n13309#4,2:739\n*S KotlinDebug\n*F\n+ 1 OliveWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/OliveWatermarkOperator\n*L\n193#1:731\n237#1:732\n348#1:733\n371#1:734\n414#1:735\n447#1:736\n545#1:737\n564#1:738\n677#1:739,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a implements gqa {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14306a = LazyKt.lazy(C0833a.INSTANCE);
    public final Lazy b = LazyKt.lazy(j.INSTANCE);
    public final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: OliveWatermarkOperator.kt */
    /* renamed from: com.oplus.gallery.openabilitypage.watermark.operator.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0833a extends Lambda implements Function0<m9h> {
        public static final C0833a INSTANCE = new C0833a();

        public C0833a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final m9h invoke() {
            return new m9h();
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeOlive] decode result is null";
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<yrn> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yrn invoke() {
            return new yrn();
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $dstUri;
        final /* synthetic */ Bundle $result;
        final /* synthetic */ Uri $srcUri;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, Bundle bundle, Uri uri, Uri uri2) {
            super(0);
            this.$startTime = j;
            this.$result = bundle;
            this.$srcUri = uri;
            this.$dstUri = uri2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeWatermark] finish. cost = ");
            mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, result_code = ");
            sb.append(jz9.g(this.$result.getInt(FontsContractCompat.Columns.RESULT_CODE, -1)));
            sb.append(", src_uri = ");
            sb.append(this.$srcUri);
            sb.append(", dst_uri = ");
            sb.append(this.$dstUri);
            return sb.toString();
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] dst_uri is not Uri";
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] unsupported op";
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark.REMOVEWATERMARK_VIDEO_ONLYVIDEO] microVideo is null";
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] src_uri is not Uri";
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.$it = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] targetOperation = " + this.$it;
        }
    }

    /* compiled from: OliveWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<VideoWatermarkOperator> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final VideoWatermarkOperator invoke() {
            return new VideoWatermarkOperator();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, com.oplus.aiunit.vision.npd] */
    public static npd c(Uri uri) {
        String a2 = WaterMarkUriParser.a(new WaterMarkUriParser(), uri);
        if (a2 == null) {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            ParcelFileDescriptor d2 = oc7.d(context, uri, "r", "OliveWatermarkOperator");
            if (d2 != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(d2.getFileDescriptor());
                    byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
                    CloseableKt.closeFinally(fileInputStream, th);
                    Intrinsics.checkNotNullParameter(readBytes, "fileBytes");
                    npd b2 = new xod(new qh2(readBytes)).b();
                    if (b2 != null) {
                        return b2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        CloseableKt.closeFinally(d2, th);
                    }
                }
            }
            kg8.s("OliveWatermarkOperator", 3, th, b.INSTANCE, 4);
            return th;
        }
        Intrinsics.checkNotNullParameter(a2, "filePath");
        return new xod(new tv7(a2)).b();
    }

    public static void d(File... fileArr) {
        for (File file : fileArr) {
            if (file != null) {
                brn.f2488a.d(file);
            }
        }
    }

    public static void g(Function0 function0, Function0 function02, Function1 function1) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b9e(function02, function1, function0, null), 2, null);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x03de  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x044a  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x044f  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x045a  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0482  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0490  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0495  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x049e  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x04cb  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x04d5 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x04f5  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x0546  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0563  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x05d0  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x05d5  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x05df  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x05f0  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x0610  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x064f  */
    @Override // com.oplus.aiunit.vision.gqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle a(android.os.Bundle r56) {
        /*
        // Method dump skipped, instructions count: 2184
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.watermark.operator.a.a(android.os.Bundle):android.os.Bundle");
    }

    @Override // com.oplus.aiunit.vision.gqa
    public final Bundle b(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "input");
        Bundle b2 = ((m9h) this.f14306a.getValue()).b(bundle);
        if (b2.getInt(FontsContractCompat.Columns.RESULT_CODE, -1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || b2.getBoolean("watermark_result")) {
            return b2;
        }
        return ((VideoWatermarkOperator) this.b.getValue()).b(bundle);
    }

    public final Bundle e(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("src_uri", uri);
        bundle.putParcelable("dst_uri", uri2);
        return ((m9h) this.f14306a.getValue()).a(bundle);
    }

    public final Bundle f(Uri uri, Uri uri2, VideoWatermarkOperator.VideoInfo videoInfo) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("video_info", videoInfo);
        bundle.putParcelable("src_uri", uri);
        bundle.putParcelable("dst_uri", uri2);
        return ((VideoWatermarkOperator) this.b.getValue()).a(bundle);
    }
}
