package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.os.Looper;
import android.os.Message;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class jen {

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f5870a;
    public final boolean b;
    public final oic c;
    public final kk9 d;
    public final zen e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public MediaMuxer l;
    public gs7 m;
    public boolean o;
    public final hen p;
    public yen f = new yen(null, null, null, 31);
    public int k = -1;
    public final Lazy n = LazyKt.lazy(new ien(this));

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyEndReached] already notified eof";
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release] already released";
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop] already stopped";
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[stop] mediaMuxer stop exception: ", this.$it);
        }
    }

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[stop] videoEncoder stop exception: ", this.$it);
        }
    }

    public jen(Context context, xj9 xj9, boolean z, oic oic, kk9 kk9, d04 d04) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xj9, "exportRuntime");
        Intrinsics.checkNotNullParameter(oic, "videoEncoder");
        Intrinsics.checkNotNullParameter(kk9, "gxExecutor");
        Intrinsics.checkNotNullParameter(d04, "eventPort");
        this.f5870a = xj9;
        this.b = z;
        this.c = oic;
        this.d = kk9;
        this.e = d04;
        Looper looper = oic.f.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.p = new hen(this, looper);
    }

    public final void a() {
        if (this.g) {
            cj.g("VideoExporterImpl", null, a.INSTANCE);
            return;
        }
        this.g = true;
        d(4, null);
    }

    public final void b() {
        if (this.j) {
            cj.g("VideoExporterImpl", null, b.INSTANCE);
            return;
        }
        this.j = true;
        d(5, null);
    }

    public final void c(ExportErrorCode exportErrorCode) {
        zh7 zh7;
        if (exportErrorCode != ExportErrorCode.NO_ERROR) {
            zh7 = new zh7(exportErrorCode);
        } else {
            zh7 = null;
        }
        d(3, zh7);
    }

    public final void d(int i, Object obj) {
        hen hen = this.p;
        if (obj == null) {
            hen.sendEmptyMessage(i);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        hen.sendMessage(obtain);
    }

    public final void e() {
        Object obj;
        Object obj2;
        Unit unit;
        Unit unit2;
        if (this.i) {
            cj.g("VideoExporterImpl", null, c.INSTANCE);
            return;
        }
        this.i = true;
        try {
            Result.Companion companion = Result.Companion;
            MediaMuxer mediaMuxer = this.l;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            obj = Result.m99constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            cj.g("VideoExporterImpl", null, new d(r0));
        }
        try {
            MediaCodec mediaCodec = this.c.c;
            if (mediaCodec != null) {
                mediaCodec.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj2 = Result.m99constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
        if (r4 != null) {
            cj.g("VideoExporterImpl", null, new e(r4));
        }
    }
}
