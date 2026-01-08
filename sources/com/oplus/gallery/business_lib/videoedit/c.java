package com.oplus.gallery.business_lib.videoedit;

import android.os.SystemClock;
import android.util.Size;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xc3;
import com.oplus.gallery.business_lib.videoedit.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function1<NvsStreamingContext, Boolean> {
    final /* synthetic */ String $path;
    final /* synthetic */ b this$0;

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ b.a $fileInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b.a aVar) {
            super(0);
            this.$fileInfo = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkVideoSpec] fileInfo: " + this.$fileInfo;
        }
    }

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkVideoSpec] exceed platform abilities";
        }
    }

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* renamed from: com.oplus.gallery.business_lib.videoedit.c$c  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0698c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSpecificationValid;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0698c(boolean z, long j) {
            super(0);
            this.$isSpecificationValid = z;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkVideoSpec] isSpecificationValid: ");
            sb.append(this.$isSpecificationValid);
            sb.append(", time used: ");
            return gg8.a(SystemClock.elapsedRealtime(), this.$time, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, String str) {
        super(1);
        this.this$0 = bVar;
        this.$path = str;
    }

    public final Boolean invoke(NvsStreamingContext nvsStreamingContext) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        b.a d = b.d(this.this$0, nvsStreamingContext, this.$path);
        if (d == null) {
            return Boolean.FALSE;
        }
        kg8.c("MeicamVideoEditSpecEngine", 3, new a(d));
        Size size = d.f13723a;
        fin fin = new fin(size.getWidth(), size.getHeight(), d.b, null);
        fin fin2 = com.oplus.gallery.videoeditor.utils.a.f15600a.a(d.c, fin, xc3.c);
        if (fin2 == null) {
            kg8.H("MeicamVideoEditSpecEngine", 3, b.INSTANCE);
            return Boolean.FALSE;
        }
        boolean areEqual = Intrinsics.areEqual(fin2, fin);
        kg8.c("MeicamVideoEditSpecEngine", 3, new C0698c(areEqual, elapsedRealtime));
        return Boolean.valueOf(areEqual);
    }
}
