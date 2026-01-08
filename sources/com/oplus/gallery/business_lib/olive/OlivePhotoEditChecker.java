package com.oplus.gallery.business_lib.olive;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.aaj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e7c;
import com.oplus.aiunit.vision.e7n;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.i0d;
import com.oplus.aiunit.vision.kb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.oc7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.tv7;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.xod;
import com.oplus.aiunit.vision.xpc;
import com.oplus.aiunit.vision.y0e;
import com.oplus.aiunit.vision.z0e;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.business_lib.videoedit.b;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OlivePhotoEditChecker.kt */
/* loaded from: classes8.dex */
public final class OlivePhotoEditChecker {

    /* compiled from: OlivePhotoEditChecker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/olive/OlivePhotoEditChecker$CheckResult;", "", "(Ljava/lang/String;I)V", "Pass", "Fail", "Error", "OVERTIME", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class CheckResult extends Enum<CheckResult> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CheckResult[] $VALUES;
        public static final CheckResult Pass = new CheckResult("Pass", 0);
        public static final CheckResult Fail = new CheckResult("Fail", 1);
        public static final CheckResult Error = new CheckResult("Error", 2);
        public static final CheckResult OVERTIME = new CheckResult("OVERTIME", 3);

        private static final /* synthetic */ CheckResult[] $values() {
            return new CheckResult[]{Pass, Fail, Error, OVERTIME};
        }

        static {
            CheckResult[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CheckResult(String str, int i) {
        }

        public static EnumEntries<CheckResult> getEntries() {
            return $ENTRIES;
        }

        public static CheckResult valueOf(String str) {
            return (CheckResult) Enum.valueOf(CheckResult.class, str);
        }

        public static CheckResult[] values() {
            return (CheckResult[]) $VALUES.clone();
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ i0d $oliveVideo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(i0d i0d) {
            super(0);
            this.$oliveVideo = i0d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] video is invalid, offset: " + this.$oliveVideo.b + ", length: " + this.$oliveVideo.c;
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] video is invalid, nvsFileInfo is null";
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] checkSpecValidOnPlatform failed";
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] checkSupportedByEditor failed";
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] isDolbyVideoOlive is false";
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ b.a $nvsFileInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(b.a aVar) {
            super(0);
            this.$nvsFileInfo = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] olive duration is over 10s, duration: " + this.$nvsFileInfo.d;
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $timeStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$timeStart = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(SystemClock.elapsedRealtime(), this.$timeStart, new StringBuilder("[checkOlivePhoto] Olive check finished, time used: "));
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] isDolbyVideoOlive is null";
        }
    }

    /* compiled from: OlivePhotoEditChecker.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOlivePhoto] failed to open olive file, mediaId: " + this.$mediaItem.F();
        }
    }

    @WorkerThread
    public static CheckResult a(VideoEditSpecHelper videoEditSpecHelper, qlc qlc, Context context) {
        xod xod;
        npd b2;
        i0d i0d;
        Boolean bool;
        int i2;
        Intrinsics.checkNotNullParameter(videoEditSpecHelper, "specHelper");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(context, "context");
        long micros = TimeUnit.SECONDS.toMicros((long) bq4.f("editor_olive_to_gif_max_duration", 0));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String w = qlc.w();
        Uri e2 = qlc.e();
        if (w != null) {
            Intrinsics.checkNotNullParameter(w, "filePath");
            xod = new xod(new tv7(w));
        } else if (e2 == null || !aaj.c(e2)) {
            xod = null;
        } else {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            xod = new xod(new e7n(applicationContext, e2));
        }
        if (xod == null || (b2 = xod.b()) == null || (i0d = b2.h) == null) {
            kg8.s("OlivePhotoEditChecker", 3, null, new i(qlc), 4);
            return CheckResult.Error;
        } else if (i0d.b <= 0 || i0d.c <= 0) {
            kg8.s("OlivePhotoEditChecker", 3, null, new a(i0d), 4);
            return CheckResult.Error;
        } else {
            Uri e3 = qlc.e();
            Intrinsics.checkNotNullExpressionValue(e3, "getContentUri(...)");
            String b3 = xpc.b(e3, i0d.b, i0d.c);
            videoEditSpecHelper.getClass();
            Intrinsics.checkNotNullParameter(b3, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            com.oplus.gallery.business_lib.videoedit.a aVar = videoEditSpecHelper.f13721a;
            b.a c2 = aVar.c(context, b3);
            if (c2 == null) {
                kg8.s("OlivePhotoEditChecker", 3, null, b.INSTANCE, 4);
                return CheckResult.Pass;
            }
            Intrinsics.checkNotNullParameter(b3, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            if (!aVar.b(context, b3)) {
                kg8.H("OlivePhotoEditChecker", 3, c.INSTANCE);
                return CheckResult.Fail;
            }
            Intrinsics.checkNotNullParameter(b3, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            if (!aVar.a(context, b3)) {
                kg8.H("OlivePhotoEditChecker", 3, d.INSTANCE);
                return CheckResult.Fail;
            }
            long j = i0d.b;
            long j2 = i0d.c;
            qlc.c v = qlc.v();
            if (v != null) {
                bool = Boolean.valueOf(vlc.k(v));
                i2 = 3;
            } else {
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                Uri e4 = qlc.e();
                Intrinsics.checkNotNullExpressionValue(e4, "getContentUri(...)");
                ParcelFileDescriptor d2 = oc7.d(context, e4, OpenFileMode.MODE_READ.getMode(), "OlivePhotoEditChecker");
                if (d2 != null) {
                    try {
                        bool = Boolean.valueOf(t0d.g(e7c.b(new kb5().a(CollectionsKt.listOf(7), d2.getFileDescriptor(), new Pair<>(Long.valueOf(j), Long.valueOf(j2))), 7)));
                        th = null;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    bool = null;
                }
                i2 = 3;
                kg8.c("OlivePhotoEditChecker", 3, new y0e(bool, elapsedRealtime2));
                if (bool == null) {
                    kg8.s("OlivePhotoEditChecker", 3, null, z0e.INSTANCE, 4);
                    bool = null;
                }
            }
            if (bool == null) {
                kg8.s("OlivePhotoEditChecker", i2, null, h.INSTANCE, 4);
                return CheckResult.Error;
            } else if (bool.booleanValue()) {
                kg8.H("OlivePhotoEditChecker", i2, e.INSTANCE);
                return CheckResult.Fail;
            } else if (c2.d > micros) {
                kg8.H("OlivePhotoEditChecker", i2, new f(c2));
                return CheckResult.OVERTIME;
            } else {
                kg8.c("OlivePhotoEditChecker", i2, new g(elapsedRealtime));
                return CheckResult.Pass;
            }
        }
    }
}
