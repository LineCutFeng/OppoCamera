package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.widget.ImportStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ImportVideoDialog.kt */
@SourceDebugExtension({"SMAP\nImportVideoDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImportVideoDialog.kt\ncom/oplus/gallery/videoeditorpage/widget/ImportVideoDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,418:1\n1#2:419\n*E\n"})
/* loaded from: classes11.dex */
public final class e0b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3495a;
    public xza b;
    public int c;
    public volatile boolean d;
    public h6i e;
    public float f;
    public boolean g;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public final f0b k = new f0b(this, Looper.getMainLooper());

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3496a;

        static {
            int[] iArr = new int[ImportStatus.values().length];
            try {
                iArr[ImportStatus.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImportStatus.FINISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3496a = iArr;
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[destroy] is not working, return";
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ e0b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e0b e0b) {
            super(0);
            this.this$0 = e0b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[destroy] dialog is showing? ");
            h6i h6i = this.this$0.e;
            sb.append(h6i != null ? Boolean.valueOf(h6i.f()) : null);
            return sb.toString();
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[finishIfNeed] is not working, return";
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ e0b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(e0b e0b) {
            super(0);
            this.this$0 = e0b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[finishIfNeed] dialog is showing? ");
            h6i h6i = this.this$0.e;
            sb.append(h6i != null ? Boolean.valueOf(h6i.f()) : null);
            return sb.toString();
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release]";
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showIfNeed] has messages";
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ImportStatus $status;
        final /* synthetic */ e0b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ImportStatus importStatus, e0b e0b) {
            super(0);
            this.$status = importStatus;
            this.this$0 = e0b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[start] status: " + this.$status + ", remainingDuration: " + this.this$0.f;
        }
    }

    /* compiled from: ImportVideoDialog.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startProgressByType] has messages";
        }
    }

    public e0b(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.f3495a = baseActivity;
    }

    public final synchronized void a(boolean z) {
        if (!this.d) {
            kg8.x("ImportVideoDialog", 3, b.INSTANCE);
            if (z) {
                h6i h6i = this.e;
                if (h6i != null) {
                    h6i.b();
                }
                d();
            }
            return;
        }
        this.d = false;
        kg8.c("ImportVideoDialog", 3, new c(this));
        h6i h6i2 = this.e;
        if (h6i2 != null) {
            h6i2.b();
        }
        d();
    }

    public final void b() {
        this.h = -1;
        this.i = -1;
        this.j = -1;
    }

    public final synchronized void c() {
        if (!this.d) {
            kg8.x("ImportVideoDialog", 3, d.INSTANCE);
            return;
        }
        boolean z = false;
        this.d = false;
        kg8.c("ImportVideoDialog", 3, new e(this));
        h6i h6i = this.e;
        if (h6i != null && h6i.f()) {
            z = true;
        }
        if (z) {
            g(ImportStatus.FINISH);
        } else {
            xza xza = this.b;
            if (xza != null) {
                xza.onFinished();
            }
            this.k.post(new c0b(this.c, this));
            d();
        }
    }

    public final synchronized void d() {
        kg8.c("ImportVideoDialog", 3, f.INSTANCE);
        if (this.k.hasMessages(1)) {
            this.k.removeMessages(1);
        }
        if (this.k.hasMessages(2)) {
            this.k.removeMessages(2);
        }
        this.e = null;
        this.b = null;
        this.f = 0.0f;
        this.g = false;
        this.c = 0;
    }

    public final void e(mom mom) {
        int i2;
        h6i h6i = this.e;
        if (h6i != null) {
            i2 = h6i.m();
        } else {
            i2 = 0;
        }
        this.i = i2;
        if (mom != null) {
            long j = mom.b;
            if (j > 0) {
                long j2 = mom.c;
                if (j2 > 0) {
                    this.j = (int) ((((long) 100) * j) / j2);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(boolean r10, java.lang.Long r11) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = 0
            r4 = 1
            if (r11 == 0) goto L_0x0026
            long r5 = r11.longValue()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0011
            r5 = r4
            goto L_0x0012
        L_0x0011:
            r5 = r1
        L_0x0012:
            if (r5 == 0) goto L_0x0016
            r5 = r11
            goto L_0x0017
        L_0x0016:
            r5 = r0
        L_0x0017:
            if (r5 == 0) goto L_0x0026
            r5.longValue()
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r11.longValue()
            long r5 = r5 - r7
            goto L_0x0027
        L_0x0026:
            r5 = r2
        L_0x0027:
            r7 = 150(0x96, double:7.4E-322)
            long r7 = r7 - r5
            java.lang.Long r11 = java.lang.Long.valueOf(r7)
            long r5 = r11.longValue()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0037
            r1 = r4
        L_0x0037:
            if (r1 == 0) goto L_0x003a
            r0 = r11
        L_0x003a:
            if (r0 == 0) goto L_0x0040
            long r2 = r0.longValue()
        L_0x0040:
            r9.d = r4
            com.oplus.aiunit.vision.f0b r11 = r9.k
            boolean r11 = r11.hasMessages(r4)
            if (r11 == 0) goto L_0x0057
            com.oplus.aiunit.vision.e0b$g r11 = com.oplus.aiunit.vision.e0b.g.INSTANCE
            java.lang.String r0 = "ImportVideoDialog"
            r1 = 3
            com.oplus.aiunit.vision.kg8.H(r0, r1, r11)
            com.oplus.aiunit.vision.f0b r11 = r9.k
            r11.removeMessages(r4)
        L_0x0057:
            com.oplus.aiunit.vision.f0b r9 = r9.k
            android.os.Message r11 = new android.os.Message
            r11.<init>()
            r11.what = r4
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r11.obj = r10
            r9.sendMessageDelayed(r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e0b.f(boolean, java.lang.Long):void");
    }

    public final void g(ImportStatus importStatus) {
        kg8.c("ImportVideoDialog", 3, new h(importStatus, this));
        int i2 = a.f3496a[importStatus.ordinal()];
        if (i2 == 1) {
            this.f = 10000.0f;
            h(0, 0);
        } else if (i2 == 2) {
            this.g = true;
            float f2 = this.f;
            float f3 = 100.0f;
            int i3 = 100;
            if (f2 <= 100.0f) {
                h(100, 0);
                return;
            }
            float f4 = 10000.0f - f2;
            if (f4 <= 1000.0f) {
                f3 = RangesKt.coerceAtLeast(1000.0f - f4, 100.0f);
            }
            this.f = f3;
            h6i h6i = this.e;
            if (h6i != null) {
                i3 = h6i.m();
            }
            h(i3, 0);
        }
    }

    public final void h(int i2, long j) {
        f0b f0b = this.k;
        if (f0b.hasMessages(2)) {
            kg8.H("ImportVideoDialog", 3, i.INSTANCE);
            f0b.removeMessages(2);
        }
        Message message = new Message();
        message.what = 2;
        message.arg1 = i2;
        f0b.sendMessageDelayed(message, j);
    }
}
