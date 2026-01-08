package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OriginExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class hke implements z9a {

    /* renamed from: a  reason: collision with root package name */
    public y9a f5121a;
    public xod b;
    public final CoroutineScope c = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    public Job d;

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $length;
        final /* synthetic */ long $offset;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ fin $videoSpec;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri, long j, long j2, fin fin) {
            super(0);
            this.$uri = uri;
            this.$offset = j;
            this.$length = j2;
            this.$videoSpec = fin;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] uri=" + this.$uri + ", offset=" + this.$offset + ", length=" + this.$length + ", videoSpec=" + this.$videoSpec;
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] failed to decode video";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] success";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] failed to get file path from uri";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reset]";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ ok7 $options;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, ok7 ok7) {
            super(0);
            this.$filePath = str;
            this.$options = ok7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] filePath=" + this.$filePath + ", options=" + this.$options;
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] export success";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] export failed";
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$e, new StringBuilder("[saveVideo] exception: "));
        }
    }

    /* compiled from: OriginExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] oliveDecode is null, return false!";
        }
    }

    public hke(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final int M2(String str, ok7 ok7, boolean z) {
        Integer num;
        int i2;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(ok7, "options");
        kg8.c("OriginExportVideoEngine", 3, new g(str, ok7));
        xod xod = this.b;
        if (xod == null) {
            kg8.H("OriginExportVideoEngine", 3, k.INSTANCE);
            return 1;
        }
        tt7 tt7 = new tt7(str);
        if (tt7.e()) {
            tt7.d();
        }
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
        this.d = BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new ike(this, null), 3, null);
        try {
            Result.Companion companion = Result.Companion;
            File file = tt7.b;
            Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            boolean j2 = xod.j(fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            Job job2 = this.d;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.d = null;
            if (j2) {
                kg8.c("OriginExportVideoEngine", 3, h.INSTANCE);
                y9a y9a = this.f5121a;
                if (y9a != null) {
                    y9a.onProgress(100);
                }
                y9a y9a2 = this.f5121a;
                if (y9a2 != null) {
                    y9a2.onComplete();
                }
                i2 = 0;
            } else {
                kg8.s("OriginExportVideoEngine", 3, null, i.INSTANCE, 4);
                y9a y9a3 = this.f5121a;
                if (y9a3 != null) {
                    y9a3.a();
                }
                i2 = 3;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(num);
        if (r2 != null) {
            kg8.s("OriginExportVideoEngine", 3, null, new j(r2), 4);
            Job job3 = this.d;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            this.d = null;
            y9a y9a4 = this.f5121a;
            if (y9a4 != null) {
                y9a4.a();
            }
        }
        if (Result.m105isFailureimpl(num)) {
            num = 3;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final boolean a2(Context context, Uri uri, long j2, long j3, fin fin) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fin, "videoSpec");
        kg8.c("OriginExportVideoEngine", 3, new b(uri, j2, j3, fin));
        qlc g2 = fwb.g(uri);
        if (g2 != null) {
            str = g2.w();
        } else {
            str = null;
        }
        if (str == null) {
            kg8.s("OriginExportVideoEngine", 3, null, e.INSTANCE, 4);
            return false;
        }
        Intrinsics.checkNotNullParameter(str, "filePath");
        xod xod = new xod(new tv7(str));
        this.b = xod;
        if (xod.b() == null) {
            kg8.s("OriginExportVideoEngine", 3, null, c.INSTANCE, 4);
            return false;
        }
        kg8.c("OriginExportVideoEngine", 3, d.INSTANCE);
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kg8.c("OriginExportVideoEngine", 3, a.INSTANCE);
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
        this.b = null;
        this.f5121a = null;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void d1(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void d5(ejn ejn) {
        Intrinsics.checkNotNullParameter(ejn, "exportVideoCallback");
        this.f5121a = ejn;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void h8() {
        this.f5121a = null;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void p7(float f2, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "contentRect");
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void reset() {
        kg8.c("OriginExportVideoEngine", 3, f.INSTANCE);
        this.b = null;
        this.f5121a = null;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void x0(Uri uri, long j2, long j3, long j4, long j5) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }
}
