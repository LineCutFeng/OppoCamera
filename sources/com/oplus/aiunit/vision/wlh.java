package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PredecodeBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nPredecodeBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredecodeBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/PredecodeBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
/* loaded from: classes9.dex */
public final class wlh implements p4a {
    public static final Object f = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Context f11749a;
    public final dmh b;
    public final rxi c;
    public final z1a d;
    public final k5a e;

    /* compiled from: PredecodeBitmapRequester.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes9.dex */
    public interface a {
        Bitmap load();
    }

    /* compiled from: PredecodeBitmapRequester.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes9.dex */
    public static final class b implements a {

        /* renamed from: a  reason: collision with root package name */
        public final fcb f11750a;
        public final dmh b;
        public final rxi c;
        public final int d;

        public b(dmh dmh, rxi rxi, int i) {
            gcb gcb = gcb.f4527a;
            Intrinsics.checkNotNullParameter(gcb, "jobContext");
            Intrinsics.checkNotNullParameter(dmh, "resourcingKey");
            Intrinsics.checkNotNullParameter(rxi, "options");
            this.f11750a = gcb;
            this.b = dmh;
            this.c = rxi;
            this.d = i;
        }

        @Override // com.oplus.aiunit.vision.wlh.a
        public final Bitmap load() {
            MediaObject mediaObject;
            qlc qlc;
            Long l;
            boolean z;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            fcb fcb = this.f11750a;
            dmh dmh = this.b;
            String str = dmh.b;
            Uri uri = dmh.f3335a;
            int i = this.d;
            int i2 = this.c.f9686a;
            Object obj = wlh.f;
            fue fue = (fue) dmh.f.getValue();
            if (fue != null) {
                mediaObject = fue.f();
            } else {
                mediaObject = null;
            }
            if (mediaObject instanceof qlc) {
                qlc = (qlc) mediaObject;
            } else {
                qlc = null;
            }
            if (qlc != null) {
                l = Long.valueOf(qlc.O(4));
            } else {
                l = null;
            }
            if (l != null && l.longValue() == 4) {
                z = true;
            } else {
                z = false;
            }
            dsa d = q64.d(fcb, str, uri, options, i, i2, z, dmh.c, true);
            if (d != null) {
                return d.f;
            }
            return null;
        }
    }

    /* compiled from: PredecodeBitmapRequester.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes9.dex */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f11751a;
        public final dmh b;
        public final int c;
        public final z1a d;
        public final Lazy e = LazyKt.lazy(new C0538c(this));
        public final Lazy f = LazyKt.lazy(new b(this));
        public final Lazy g = LazyKt.lazy(new a(this));

        /* compiled from: PredecodeBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                h7a h7a = (h7a) this.this$0.d.c(h7a.class);
                boolean z = false;
                if (h7a != null) {
                    try {
                        Boolean l6 = h7a.l6("feature_is_p010_model_platform", false);
                        th = null;
                        if (l6 != null) {
                            z = l6.booleanValue();
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: PredecodeBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                h7a h7a = (h7a) this.this$0.d.c(h7a.class);
                boolean z = false;
                if (h7a != null) {
                    try {
                        Boolean l6 = h7a.l6("is_support_dolby_gpu_decode", false);
                        th = null;
                        if (l6 != null) {
                            z = l6.booleanValue();
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: PredecodeBitmapRequester.kt */
        /* renamed from: com.oplus.aiunit.vision.wlh$c$c  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0538c extends Lambda implements Function0<Boolean> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0538c(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                h7a h7a = (h7a) this.this$0.d.c(h7a.class);
                boolean z = false;
                if (h7a != null) {
                    try {
                        Boolean l6 = h7a.l6("feature_is_support_dolby_video_hardware_decoder", false);
                        th = null;
                        if (l6 != null) {
                            z = l6.booleanValue();
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }

        public c(Context context, dmh dmh, int i, z1a z1a) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dmh, "resourcingKey");
            Intrinsics.checkNotNullParameter(z1a, "abilityBus");
            this.f11751a = context;
            this.b = dmh;
            this.c = i;
            this.d = z1a;
        }

        public final uin a() {
            z85 z85;
            boolean z;
            String str = this.b.e;
            Lazy lazy = this.e;
            boolean booleanValue = ((Boolean) lazy.getValue()).booleanValue();
            Lazy lazy2 = e5m.f3553a;
            if (!t0d.g(str)) {
                z85 = vin.f;
            } else if (booleanValue) {
                z85 = vin.b;
            } else {
                z85 = vin.e;
            }
            boolean booleanValue2 = ((Boolean) lazy.getValue()).booleanValue();
            boolean booleanValue3 = ((Boolean) this.f.getValue()).booleanValue();
            boolean booleanValue4 = ((Boolean) this.g.getValue()).booleanValue();
            if (!booleanValue2 || !booleanValue3 || !booleanValue4) {
                z = false;
            } else {
                z = true;
            }
            return vin.a(e5m.b(z85, new wn9(booleanValue2, booleanValue3, z)), false);
        }

        @Override // com.oplus.aiunit.vision.wlh.a
        public final Bitmap load() {
            Object obj;
            Bitmap bitmap;
            Bitmap bitmap2 = null;
            try {
                Result.Companion companion = Result.Companion;
                uin a2 = a();
                a2.setDataSource(this.f11751a, this.b.f3335a);
                a2.n(this.c);
                dsa c = a2.c(-1, 0);
                if (c != null) {
                    bitmap = c.f;
                } else {
                    bitmap = null;
                }
                CloseableKt.closeFinally(a2, null);
                obj = Result.m99constructorimpl(bitmap);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("PredecodeBitmapRequester", "load, error", r1);
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap2 = obj;
            }
            return bitmap2;
        }
    }

    public wlh(Context context, dmh dmh, rxi rxi, z1a z1a, k5a k5a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dmh, "resourcingKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f11749a = context;
        this.b = dmh;
        this.c = rxi;
        this.d = z1a;
        this.e = k5a;
    }

    public static final boolean a(wlh wlh) {
        k5a k5a = wlh.e;
        if (k5a == null || !k5a.isCancelled()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    public static final Bitmap b(wlh wlh) {
        g5a g5a = (g5a) wlh.d.c(g5a.class);
        th = 0;
        if (g5a == null) {
            return th;
        }
        try {
            g5a.b F3 = g5a.F3();
            if (F3 == null) {
                return th;
            }
            lu2 a2 = mu2.a(wlh.b, j93.f5809a);
            if (a2 == null) {
                return th;
            }
            return F3.a(a2, new zu2(wlh.c.f9686a, StorageType.MEMORY_AND_DISK, StorageQuality.LOSSLESS, 0, 0.0f, 24));
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(g5a, th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    public static final Bitmap c(wlh wlh, int i) {
        g5a g5a = (g5a) wlh.d.c(g5a.class);
        th = 0;
        if (g5a == null) {
            return th;
        }
        try {
            g5a.b F3 = g5a.F3();
            if (F3 == null) {
                return th;
            }
            lu2 a2 = mu2.a(wlh.b, j93.f5809a);
            if (a2 == null) {
                return th;
            }
            return F3.a(a2, new zu2(i, StorageType.MEMORY_AND_DISK, StorageQuality.LOSSLESS, 0, 0.0f, 24));
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(g5a, th);
            }
        }
    }

    public static final Bitmap d(wlh wlh, Bitmap bitmap, boolean z) {
        Bitmap bitmap2;
        qlc qlc = (qlc) qi8.b("PredecodeBitmapRequester.getLocalMediaItem", new zlh(wlh.b.f3335a));
        if (qlc != null) {
            bitmap2 = w52.C(bitmap, vlc.g(qlc), z);
        } else {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        return bitmap2;
    }

    public static final void e(wlh wlh, Bitmap bitmap) {
        boolean z;
        StorageQuality storageQuality;
        long j;
        fue fue = (fue) wlh.b.f.getValue();
        Intrinsics.checkNotNullParameter(fue, "path");
        String str = wlh.b.b;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str2 = StringsKt__StringsJVMKt.replace$default(str, "_tmp", "", false, 4, (Object) null);
            File file = new File(str);
            if (file.exists()) {
                j = file.length();
            } else {
                j = 0;
            }
            fue.d = str2 + j;
        }
        g5a g5a = (g5a) wlh.d.c(g5a.class);
        if (g5a != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (f) {
                    g5a.b F3 = g5a.F3();
                    th = null;
                    if (F3 != null) {
                        lu2 a2 = mu2.a(wlh.b, wlh.c.f);
                        if (a2 != null) {
                            boolean e = qf0.e(t0d.c(wlh.f11749a, wlh.b.f3335a));
                            int i = wlh.c.f9686a;
                            if (e) {
                                storageQuality = StorageQuality.LOSSLESS;
                            } else {
                                storageQuality = StorageQuality.HIGH_QUALITY;
                            }
                            zu2 zu2 = new zu2(i, StorageType.DISK_ONLY, storageQuality, 0, 0.0f, 24);
                            if (bse.g(wlh.c.f)) {
                                F3.b(a2, bitmap, zu2);
                            } else {
                                g5a.e n8 = g5a.n8();
                                if (n8 != null) {
                                    n8.b(a2, bitmap, zu2);
                                }
                            }
                            kg8.e("PredecodeBitmapRequester", "saveToCache, isLosslessCache = " + e + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", th);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(g5a, th);
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.bka
    public final pxa<Bitmap> request() {
        return (pxa) qi8.c(xlh.INSTANCE, new ylh(this));
    }
}
