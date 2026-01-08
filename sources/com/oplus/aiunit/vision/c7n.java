package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.ps5;
import com.oplus.dmp.sdk.BusinessConstants;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UriCacheRequest.kt */
@SourceDebugExtension({"SMAP\nUriCacheRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriCacheRequest.kt\ncom/oplus/gallery/business_lib/cache/imagerequest/UriCacheRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
/* loaded from: classes8.dex */
public abstract class c7n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2675a;
    public final t5o b;
    public final Uri c;
    public String d;
    public final cy1 e;
    public final int f;
    public long g;
    public ps5.c h;
    public ParcelFileDescriptor i;
    public int j;
    public final Object k;

    /* compiled from: UriCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ c7n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c7n c7n) {
            super(0);
            this.this$0 = c7n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            c7n c7n = this.this$0;
            synchronized (c7n.k) {
                c7n.k.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c7n(android.net.Uri r9, com.oplus.aiunit.vision.rxi r10, java.lang.String r11, com.oplus.aiunit.vision.cy1 r12) {
        /*
            r8 = this;
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x0005
            goto L_0x000b
        L_0x0005:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x000b:
            r2 = r0
            com.oplus.aiunit.vision.ec5 r3 = com.oplus.aiunit.vision.tb5.b
            r1 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c7n.<init>(android.net.Uri, com.oplus.aiunit.vision.rxi, java.lang.String, com.oplus.aiunit.vision.cy1):void");
    }

    public final void a() {
        ParcelFileDescriptor parcelFileDescriptor;
        if (this.e.V && this.j == 2 && (parcelFileDescriptor = this.i) != null) {
            yfa.a(parcelFileDescriptor);
            this.i = null;
        }
        this.j = 0;
    }

    public abstract dsa b(fcb fcb, int i);

    public final dsa c(fcb fcb) {
        tt7 tt7;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        if (!g(fcb)) {
            return null;
        }
        Uri uri = this.c;
        long j = 0;
        if (this.g >= 0) {
            kg8.e("UriCacheRequest", "fetchDateModify already fetch", null);
        } else {
            try {
            } catch (Exception e) {
                kg8.e("UriCacheRequest", "fetchDateModify getFile error:" + e, null);
            }
            if (Intrinsics.areEqual(BusinessConstants.AI_RECALL_RESOURCE_FILE, uri.getScheme())) {
                tt7 = new tt7(uri.getPath());
            } else {
                ps5.c cVar = this.h;
                if (cVar != null) {
                    tt7 = cVar.f8667a;
                }
                tt7 = null;
            }
            if (tt7 != null) {
                j = tt7.r();
            }
            this.g = j;
        }
        int i = i();
        dsa b = b(fcb, i);
        a();
        if (fcb.isCancelled() || b == null || b.f == null) {
            return null;
        }
        if (m6m.j(this.f)) {
            bitmap = w52.t(b.f, i, true);
        } else {
            bitmap = w52.w(b.f, i, true);
        }
        b.i(bitmap);
        if (fcb.isCancelled()) {
            return null;
        }
        return b;
    }

    public final boolean d() {
        return Intrinsics.areEqual(BusinessConstants.AI_RECALL_RESOURCE_FILE, this.c.getScheme());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00fb, code lost:
        if (r11.isCancelled() != false) goto L_0x0145;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0143, code lost:
        if (r11.isCancelled() != false) goto L_0x0145;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0145, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0147, code lost:
        r11 = 2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(com.oplus.aiunit.vision.fcb r11) {
        /*
        // Method dump skipped, instructions count: 356
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c7n.f(com.oplus.aiunit.vision.fcb):void");
    }

    public final boolean g(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        fcb.a(new a(this));
        while (true) {
            synchronized (this.k) {
                if (fcb.isCancelled()) {
                    return false;
                }
                int i = this.j;
                if (i == -1) {
                    return false;
                }
                if (i == 0) {
                    this.j = 1;
                    f(fcb);
                } else if (i == 2) {
                    return true;
                } else {
                    Result.Companion companion = Result.Companion;
                    this.k.wait();
                    Result.m99constructorimpl(Unit.INSTANCE);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public abstract void h();

    public abstract int i();

    public c7n(Context context, t5o t5o, Uri uri, rxi rxi, String str, cy1 cy1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(str, "contentType");
        Intrinsics.checkNotNullParameter(cy1, "uriItem");
        this.f2675a = context;
        this.b = t5o;
        this.c = uri;
        this.d = str;
        this.e = cy1;
        this.f = rxi.f9686a;
        this.g = -1;
        this.k = new Object();
    }
}
