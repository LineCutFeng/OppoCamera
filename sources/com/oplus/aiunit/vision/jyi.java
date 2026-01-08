package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import com.heytap.addon.os.OplusUsbEnvironment;
import com.oplus.aiunit.vision.ehj;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ResourcingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class jyi extends fl implements dka {
    public final Context b;
    public final jyi c = this;
    public br7 d;
    public h7a e;
    public g5a f;
    public c7a g;
    public fqa h;

    /* compiled from: ResourcingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sxi $resourceKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sxi sxi) {
            super(0);
            this.$resourceKey = sxi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[getBitmapRequester] Not support mime type "), ((s7n) this.$resourceKey).c, " for UriMediaResourceKey.");
        }
    }

    /* compiled from: ResourcingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ swb $resourceKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(swb swb) {
            super(0);
            this.$resourceKey = swb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getLocalBitmapRequester: Not support the mimeType " + this.$resourceKey.f() + " for LocalMediaResourceKey.";
        }
    }

    /* compiled from: ResourcingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestBitmap] failed to requestBitmap, msg=" + this.$it;
        }
    }

    public jyi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.dka
    public final Bitmap A6(sxi sxi, Intent intent, byi byi) {
        Intrinsics.checkNotNullParameter(sxi, "key");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(byi, "options");
        if (sxi instanceof swb) {
            br7 br7 = this.d;
            if (br7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastCaptureManager");
                br7 = null;
            }
            swb swb = (swb) sxi;
            br7.getClass();
            Intrinsics.checkNotNullParameter(swb, "resourceKey");
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            Intrinsics.checkNotNullParameter(byi, "options");
            synchronized (br7.f2477a) {
                zu2 zu2 = new zu2(m6m.b(), StorageType.MEMORY_ONLY, null, 0, 0.0f, 28);
                kg8.i("FastCaptureManager", new hr7(swb), 2);
                Bitmap d = br7.d(swb, intent);
                if (d == null && (d = br7.e(swb, intent, zu2)) == null && (d = br7.f(intent)) == null) {
                    kg8.i("FastCaptureManager", jr7.INSTANCE, 2);
                    intent.removeExtra("SharedElementThumb");
                    intent.removeExtra(ExifInterface.TAG_ORIENTATION);
                    intent.removeExtra("key_camera_transfer_bitmap_to_gallery");
                    intent.setClipData(null);
                    return null;
                }
                if (bi8.P()) {
                    if (!d.isMutable()) {
                        d = d.copy(a42.f(d), true);
                    }
                    Intrinsics.checkNotNull(d);
                    i32.c(d, 2, "QuickFromIntent");
                }
                intent.removeExtra("SharedElementThumb");
                intent.removeExtra(ExifInterface.TAG_ORIENTATION);
                intent.removeExtra("key_camera_transfer_bitmap_to_gallery");
                intent.setClipData(null);
                if (!byi.f2589a.isEmpty()) {
                    zu2.f13138a = (RangesKt.coerceAtMost(RangesKt.coerceAtLeast(d.getWidth(), d.getHeight()), byi.f2589a.get(0).intValue()) << 6) | 10;
                }
                boolean b2 = br7.b(swb, d, zu2);
                m6m.h = zu2.f13138a;
                kg8.i("FastCaptureManager", new ir7(b2), 2);
                return d;
            }
        }
        kg8.i("ResourcingAbilityImpl", new kyi(sxi), 2);
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.dka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa E5(com.oplus.aiunit.vision.sxi r14, com.oplus.aiunit.vision.cy2 r15) {
        /*
        // Method dump skipped, instructions count: 353
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jyi.E5(com.oplus.aiunit.vision.sxi, com.oplus.aiunit.vision.cy2):com.oplus.aiunit.vision.pxa");
    }

    @Override // com.oplus.aiunit.vision.dka
    public final pxa F7(sxi sxi, rxi rxi, Class cls) {
        bka bka;
        pxa pxa;
        Intrinsics.checkNotNullParameter(sxi, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        if (Intrinsics.areEqual(cls, up9.class)) {
            bka = new bq9(this.b, sxi, rxi);
        } else if (Intrinsics.areEqual(cls, hod.class)) {
            bka = new tod(this.b, sxi, rxi, this.f, this.h);
        } else {
            bka = null;
        }
        if (bka != null) {
            pxa = (pxa) bka.request();
        } else {
            pxa = null;
        }
        if (pxa instanceof pxa) {
            return pxa;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        String str = OplusEnvironment.f14065a;
        Context context = zt4.f13129a;
        String str2 = n8n.f7492a;
        Intrinsics.checkNotNullParameter(context, "context");
        ehj.f3693a = OplusUsbEnvironment.getExternalSdState(context);
        synchronized (ehj.class) {
            if (ehj.b == null) {
                ehj.b = new ehj.a();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_EJECT");
                intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
                intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter.addDataScheme(BusinessConstants.AI_RECALL_RESOURCE_FILE);
                nf2 nf2 = nf2.f7573a;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                ehj.a aVar = ehj.b;
                nf2.getClass();
                nf2.h(context2, aVar, intentFilter);
            }
        }
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        this.d = new br7(this.b, appAbilityBrokerImpl);
        this.e = (h7a) appAbilityBrokerImpl.c(h7a.class);
        this.f = (g5a) appAbilityBrokerImpl.c(g5a.class);
        this.g = (c7a) appAbilityBrokerImpl.c(c7a.class);
        this.h = (fqa) appAbilityBrokerImpl.c(fqa.class);
    }

    @Override // com.oplus.aiunit.vision.dka
    public final pxa<Bitmap> I(sxi sxi, rxi rxi, k5a k5a, Lifecycle lifecycle) {
        Object obj;
        pxa pxa;
        Boolean l6;
        Intrinsics.checkNotNullParameter(sxi, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        pxa<Bitmap> pxa2 = null;
        try {
            Result.Companion companion = Result.Companion;
            h7a h7a = this.e;
            boolean z = false;
            if (!(h7a == null || (l6 = h7a.l6("single_dolby_codec_devices", false)) == null)) {
                z = l6.booleanValue();
            }
            rxi.j = z;
            p4a a1 = a1(sxi, rxi, k5a, lifecycle);
            if (a1 != null) {
                pxa = a1.request();
            } else {
                pxa = null;
            }
            obj = Result.m99constructorimpl(pxa);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.q("ResourcingAbilityImpl", r5, new c(r5));
        }
        if (!Result.m105isFailureimpl(obj)) {
            pxa2 = obj;
        }
        return pxa2;
    }

    @Override // com.oplus.aiunit.vision.dka
    public final AVPlayer M1(sxi sxi, vh1 vh1, cy2 cy2) {
        bka bka;
        Intrinsics.checkNotNullParameter(sxi, "key");
        Intrinsics.checkNotNullParameter(vh1, "options");
        boolean z = sxi instanceof swb;
        Context context = this.b;
        if (z) {
            bka = new dk(context, (swb) sxi, vh1, cy2);
        } else if (sxi instanceof qik) {
            bka = new mbk(context, (qik) sxi, vh1, cy2);
        } else {
            kg8.o("ResourcingAbilityImpl", "resourceKey not supported when request AVPlayer.", null);
            bka = null;
        }
        if (bka != null) {
            return (AVPlayer) bka.request();
        }
        return null;
    }

    @VisibleForTesting(otherwise = 2)
    public final com.oplus.gallery.business_lib.model.data.fastcapture.a Y0(swb swb) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        br7 br7 = this.d;
        if (br7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastCaptureManager");
            br7 = null;
        }
        br7.getClass();
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        String c2 = swb.c();
        if (c2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        qwb qwb = swb.f10117a;
        if (z) {
            qlc i = fwb.i(qwb.b, false, false);
            if (i != null) {
                c2 = i.w();
            } else {
                c2 = null;
            }
        }
        if (c2 != null) {
            if (StringsKt__StringsKt.contains$default(c2, ".trashed-", false, 2, (Object) null)) {
                c2 = com.oplus.gallery.standard_lib.file.utils.a.H(c2);
            }
            str = c2;
        } else {
            str = null;
        }
        if (str == null) {
            kg8.i("FastCaptureManager", new er7(swb), 2);
            return null;
        }
        com.oplus.gallery.business_lib.model.data.fastcapture.a aVar = new com.oplus.gallery.business_lib.model.data.fastcapture.a(str, 0, qwb.x(), qwb.R(), qwb.y(), qwb.Q(), 2);
        aVar.a();
        if (aVar.e()) {
            return aVar;
        }
        return null;
    }

    @VisibleForTesting(otherwise = 2)
    public final p4a a1(sxi sxi, rxi rxi, k5a k5a, Lifecycle lifecycle) {
        swb swb;
        gm q1;
        boolean z;
        p4a ll3;
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        if (sxi instanceof dmh) {
            return new wlh(this.b, (dmh) sxi, rxi, U0(), k5a);
        }
        if (sxi instanceof uwb) {
            return new s8o(this.b, (uwb) sxi, rxi, U0(), this.f, this.g, k5a);
        }
        if (sxi instanceof swb) {
            swb swb2 = (swb) sxi;
            com.oplus.gallery.business_lib.model.data.fastcapture.a Y0 = Y0(swb2);
            if (Y0 != null) {
                ll3 = new zp7(this.b, swb2, rxi, U0(), this.f, this.g, Y0, k5a);
            } else {
                int d = swb2.d();
                Pattern pattern = m65.f7057a;
                boolean z2 = false;
                if (d > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    qwb qwb = swb2.f10117a;
                    if (qwb.w() != null) {
                        z2 = new tt7(qwb.w()).e();
                    }
                    if (!z2) {
                        if (qwb.S()) {
                            ll3 = new ll3(this.b, swb2, rxi, U0(), this.f, this.g, k5a, lifecycle);
                        } else {
                            kg8.o("ResourcingAbilityImpl", "[getBitmapRequester] Not support not exist local or cloud", null);
                            return null;
                        }
                    }
                }
                return q1(swb2, rxi, k5a);
            }
            return ll3;
        } else if (sxi instanceof ho7) {
            if (rxi.f9686a == 8) {
                return new eo7((ho7) sxi, rxi, U0(), k5a);
            }
            sxi b2 = txi.b(((ho7) sxi).f5155a.l0());
            if (b2 instanceof swb) {
                swb = (swb) b2;
            } else {
                swb = null;
            }
            if (swb != null && (q1 = q1(swb, rxi, k5a)) != null) {
                return q1;
            }
            kg8.o("ResourcingAbilityImpl", "[getBitmapRequester] Not support type of refItem", null);
            return null;
        } else if (sxi instanceof rad) {
            return new mad((rad) sxi, rxi, k5a);
        } else {
            if (sxi instanceof s7n) {
                s7n s7n = (s7n) sxi;
                if (t0d.j(s7n.c)) {
                    return new j7n(s7n, rxi, k5a);
                }
                if (t0d.n(s7n.c)) {
                    return new y7n(s7n, rxi, k5a);
                }
                kg8.u("ResourcingAbilityImpl", null, new a(sxi), 2);
                return null;
            } else if (sxi instanceof x8m) {
                return new f7m((x8m) sxi, rxi, U0());
            } else {
                if (sxi instanceof qik) {
                    return new lik(this.b, (qik) sxi, rxi, U0(), this.f, this.g, k5a);
                }
                if (sxi instanceof fjk) {
                    return new cjk((fjk) sxi, rxi, U0());
                }
                kg8.o("ResourcingAbilityImpl", "[getBitmapRequester] Not support the resource key when request bitmap.", null);
                return null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    public final gm q1(swb swb, rxi rxi, k5a k5a) {
        gm gmVar;
        if (!t0d.j(swb.f())) {
            rue rue = z1n.f12811a;
            qwb qwb = swb.f10117a;
            if (!z1n.i(qwb.b)) {
                if (t0d.n(swb.f()) || z1n.j(qwb.b)) {
                    gmVar = new txb(this.b, swb, rxi, U0(), this.f, this.g, k5a);
                    return gmVar;
                }
                kg8.u("ResourcingAbilityImpl", null, new b(swb), 2);
                return null;
            }
        }
        gmVar = new vvb(this.b, swb, rxi, U0(), this.f, this.g, k5a);
        return gmVar;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        synchronized (ehj.class) {
            ehj.a aVar = ehj.b;
            if (aVar != null) {
                nf2 nf2 = nf2.f7573a;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                nf2.getClass();
                nf2.i(context, aVar);
                ehj.b = null;
            }
        }
        br7 br7 = this.d;
        if (br7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastCaptureManager");
            br7 = null;
        }
        g5a g5a = (g5a) br7.b.getValue();
        if (g5a != null) {
            g5a.close();
        }
        h7a h7a = this.e;
        if (h7a != null) {
            h7a.close();
        }
        this.e = null;
        g5a g5a2 = this.f;
        if (g5a2 != null) {
            g5a2.close();
        }
        this.f = null;
        c7a c7a = this.g;
        if (c7a != null) {
            c7a.close();
        }
        this.g = null;
        fqa fqa = this.h;
        if (fqa != null) {
            fqa.close();
        }
        this.h = null;
    }

    @Override // com.oplus.aiunit.vision.dka
    public final qja t2(sxi sxi, rxi rxi, k5a k5a) {
        bka bka;
        boolean z;
        Intrinsics.checkNotNullParameter(sxi, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        if (sxi instanceof swb) {
            swb swb = (swb) sxi;
            int d = swb.d();
            Pattern pattern = m65.f7057a;
            if (d > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.e("ResourcingAbilityImpl", "getRegionDecoderRequester, file not exit or not ready return null", null);
            } else if (Y0(swb) != null) {
                kg8.e("ResourcingAbilityImpl", "getRegionDecoderRequester, fastCapture not supported when request RegionDecoder.", null);
            } else {
                bka = new wvb(this.b, swb, U0());
            }
            bka = null;
        } else if (sxi instanceof s7n) {
            bka = new k7n((s7n) sxi, k5a);
        } else if (sxi instanceof rad) {
            bka = new nad((rad) sxi);
        } else if (sxi instanceof qik) {
            bka = new kik((qik) sxi);
        } else if (sxi instanceof ph2) {
            bka = new oh2((ph2) sxi);
        } else {
            kg8.o("ResourcingAbilityImpl", "getRegionDecoderRequester, Not support resource key when request RegionDecoder.", null);
            bka = null;
        }
        if (bka != null) {
            return (qja) bka.request();
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
