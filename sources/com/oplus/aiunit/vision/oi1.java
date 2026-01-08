package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.mb8;
import com.oplus.aiunit.vision.qnm;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.editor.EditingState;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.editingability.track.RenderMode;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvTrackCompositor.kt */
@SourceDebugExtension({"SMAP\nAvTrackCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvTrackCompositor.kt\ncom/oplus/gallery/framework/editingability/track/AvTrackCompositor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,732:1\n1#2:733\n1855#3,2:734\n1855#3,2:736\n1855#3,2:738\n1855#3,2:740\n*S KotlinDebug\n*F\n+ 1 AvTrackCompositor.kt\ncom/oplus/gallery/framework/editingability/track/AvTrackCompositor\n*L\n554#1:734,2\n563#1:736,2\n596#1:738,2\n603#1:740,2\n*E\n"})
/* loaded from: classes9.dex */
public final class oi1 implements b4a, f4a, Closeable, waa {

    /* renamed from: a  reason: collision with root package name */
    public final ah1 f8063a;
    public final tg1 b;
    public final uh1 c;
    public final ozj d;
    public final f4a e;
    public final c3b f;
    public final ci1 h;
    public boolean g = true;
    public final Lazy i = LazyKt.lazy(pi1.INSTANCE);
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public RenderMode l = RenderMode.MANUAL_RENDER;

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ fh1 $effectUsage;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oi1 oi1, fh1 fh1) {
            super(0);
            this.this$0 = oi1;
            this.$effectUsage = fh1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            uh1 uh1 = this.this$0.c;
            fh1 fh1 = this.$effectUsage;
            uh1.getClass();
            kg8.b("Editor#AvPipelineScheduler", 3, "[cancelExecutingEffect] cancel special effect execution, effectName = " + fh1.f4131a.b());
            jo0 jo0 = uh1.f;
            jo0.getClass();
            Intrinsics.checkNotNullParameter(fh1, "effectUsage");
            io0 io0 = jo0.f5970a.get(fh1.f4131a.b());
            if (io0 != null) {
                yn0 yn0 = io0.d;
                yn0.getClass();
                Intrinsics.checkNotNullParameter(fh1, "accessor");
                yn0.f12620a = fh1;
                io0.b.cancel(yn0);
                return;
            }
            f96.b(kg8.f6299a, "AlgoSourcePool", ko0.INSTANCE);
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(oi1 oi1) {
            super(0);
            this.this$0 = oi1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[immediatelyRendering], sessionName = "), this.this$0.d.f8285a, ", isResponsiveRendering = false, do withRenderingOnce, no need immediatelyRendering");
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(oi1 oi1) {
            super(0);
            this.this$0 = oi1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[immediatelyRendering], sessionName = " + this.this$0.d.f8285a + ", clipSet isEmpty no need immediatelyRendering, isResponsiveRendering = " + this.this$0.g;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ String $sinkDescriptionKey;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(oi1 oi1, int i, String str) {
            super(0);
            this.this$0 = oi1;
            this.$requestCode = i;
            this.$sinkDescriptionKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[immediatelyRendering], sessionName = " + this.this$0.d.f8285a + ", do ---> extractFrameRenderingRequest requestCode = " + this.$requestCode + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $effectUsage;
        final /* synthetic */ boolean $render;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ String $sinkDescriptionKey;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(oi1 oi1, d4a d4a, int i, String str, boolean z) {
            super(0);
            this.this$0 = oi1;
            this.$effectUsage = d4a;
            this.$requestCode = i;
            this.$sinkDescriptionKey = str;
            this.$render = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[modifyEffect], sessionName = " + this.this$0.d.f8285a + ", effect name = " + this.$effectUsage.c().b() + ", requestCode = " + this.$requestCode + ", sinkDescriptionKey = " + this.$sinkDescriptionKey + ", render = " + this.$render;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class f implements e4a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh1 f8064a;

        public f(fh1 fh1) {
            this.f8064a = fh1;
        }

        @Override // com.oplus.aiunit.vision.e4a
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            fh1 fh1 = this.f8064a;
            fh1.getClass();
            Intrinsics.checkNotNullParameter(str, "key");
            synchronized (fh1.d) {
                fh1.g.put(str, obj);
                fh1.b = System.currentTimeMillis();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(oi1 oi1) {
            super(0);
            this.this$0 = oi1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeAsset], sessionName = " + this.this$0.d.f8285a;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $effectUsage;
        final /* synthetic */ boolean $removeCache;
        final /* synthetic */ boolean $render;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ String $sinkDescriptionKey;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(oi1 oi1, d4a d4a, int i, boolean z, String str, boolean z2) {
            super(0);
            this.this$0 = oi1;
            this.$effectUsage = d4a;
            this.$requestCode = i;
            this.$removeCache = z;
            this.$sinkDescriptionKey = str;
            this.$render = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeEffect], sessionName = " + this.this$0.d.f8285a + ", on clip,  effect name = " + this.$effectUsage.c().b() + ", requestCode = " + this.$requestCode + ", removeCache = " + this.$removeCache + ", sinkDescriptionKey = " + this.$sinkDescriptionKey + ", render = " + this.$render;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $cause;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(oi1 oi1, String str) {
            super(0);
            this.this$0 = oi1;
            this.$cause = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[renderingCancel], sessionName = " + this.this$0.d.f8285a + ", cause = " + this.$cause;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $errorCode;
        final /* synthetic */ String $errorMessage;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(oi1 oi1, int i, String str) {
            super(0);
            this.this$0 = oi1;
            this.$errorCode = i;
            this.$errorMessage = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[renderingFailed], sessionName = " + this.this$0.d.f8285a + ", errorCode = " + this.$errorCode + ", errorMessage = " + this.$errorMessage;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(oi1 oi1) {
            super(0);
            this.this$0 = oi1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[renderingSuccess], sessionName = " + this.this$0.d.f8285a;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(oi1 oi1) {
            super(0);
            this.this$0 = oi1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ListIterator<fh1> listIterator = this.this$0.f8063a.g.b.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasNext()) {
                listIterator.next().l();
            }
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ String $sinkDescriptionKey;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(oi1 oi1, String str) {
            super(0);
            this.this$0 = oi1;
            this.$sinkDescriptionKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[withRenderingOnce], sessionName = " + this.this$0.d.f8285a + ", begin isResponsiveRendering = " + this.this$0.g + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
        }
    }

    /* compiled from: AvTrackCompositor.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ String $sinkDescriptionKey;
        final /* synthetic */ oi1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(oi1 oi1, int i, String str) {
            super(0);
            this.this$0 = oi1;
            this.$requestCode = i;
            this.$sinkDescriptionKey = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[withRenderingOnce], sessionName = " + this.this$0.d.f8285a + " end requestCode = " + this.$requestCode + " isResponsiveRendering = " + this.this$0.g + " sinkDescriptionKey = " + this.$sinkDescriptionKey;
        }
    }

    public oi1(ah1 ah1, tg1 tg1, ai1 ai1, uh1 uh1, ozj ozj, c3b c3b) {
        ui1 ui1 = new ui1(ah1);
        Intrinsics.checkNotNullParameter(ah1, "context");
        Intrinsics.checkNotNullParameter(tg1, "assetManager");
        Intrinsics.checkNotNullParameter(ai1, "sinkManager");
        Intrinsics.checkNotNullParameter(uh1, "pipelineScheduler");
        Intrinsics.checkNotNullParameter(ozj, "sessionConfig");
        Intrinsics.checkNotNullParameter(ui1, "avTracker");
        Intrinsics.checkNotNullParameter(c3b, "requestCodeIdGenerator");
        this.f8063a = ah1;
        this.b = tg1;
        this.c = uh1;
        this.d = ozj;
        this.e = ui1;
        this.f = c3b;
        ei1 ei1 = new ei1(this);
        ah1.getClass();
        Intrinsics.checkNotNullParameter(ei1, "<set-?>");
        ah1.c = ei1;
        fi1 fi1 = new fi1(this);
        ai1.getClass();
        Intrinsics.checkNotNullParameter(fi1, "<set-?>");
        ai1.d = fi1;
        ci1 ci1 = new ci1();
        Intrinsics.checkNotNullParameter(new ti1(this), "<set-?>");
        this.h = ci1;
    }

    public final int F2(String str) {
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        int intValue = this.f.a().intValue();
        u2(intValue, str);
        return intValue;
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void G0(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        f96.a(kg8.f6299a, "AvTrackCompositor", new j(this, i2, str));
        q3(null);
    }

    public final void L1(a4a a4a, d4a d4a) {
        wg1 wg1;
        fh1 fh1;
        Intrinsics.checkNotNullParameter(a4a, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Iterator<wg1> it = this.f8063a.f.iterator();
        while (true) {
            if (!it.hasNext()) {
                wg1 = null;
                break;
            }
            wg1 = it.next();
            if (Intrinsics.areEqual(wg1, a4a)) {
                break;
            }
        }
        wg1 wg12 = wg1;
        if (wg12 != null) {
            int intValue = this.f.a().intValue();
            Iterator<fh1> it2 = wg12.d.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    fh1 = null;
                    break;
                }
                fh1 = it2.next();
                if (Intrinsics.areEqual(fh1, d4a)) {
                    break;
                }
            }
            fh1 fh12 = fh1;
            if (fh12 != null) {
                fh12.k = intValue;
                fw4.g(null, new a(this, fh12), 3);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(vdo.a(new StringBuilder("sessionName = "), this.d.f8285a, ", your IAvClip needs to be returned to you by executing addClip"));
    }

    public final int M3(String str, Function1<? super b4a, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "batchEditing");
        this.g = false;
        kg8 kg8 = kg8.f6299a;
        f96.a(kg8, "AvTrackCompositor", new m(this, str));
        RenderMode renderMode = this.l;
        function1.invoke(this);
        RenderMode renderMode2 = RenderMode.AUTOMATIC_RENDER;
        if (renderMode == renderMode2) {
            this.l = renderMode2;
        }
        int intValue = this.f.a().intValue();
        this.g = true;
        f96.a(kg8, "AvTrackCompositor", new n(this, intValue, str));
        u2(intValue, str);
        return intValue;
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final fh1 Q(a4a a4a, int i2, AvEffect avEffect, String str, boolean z, Function1 function1) {
        wg1 wg1;
        int i3;
        Intrinsics.checkNotNullParameter(a4a, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        ah1 ah1 = this.f8063a;
        Iterator<wg1> it = ah1.f.iterator();
        while (true) {
            if (!it.hasNext()) {
                wg1 = null;
                break;
            }
            wg1 = it.next();
            if (Intrinsics.areEqual(wg1, a4a)) {
                break;
            }
        }
        wg1 wg12 = wg1;
        if (wg12 != null) {
            fh1 fh1 = new fh1(avEffect);
            int intValue = this.f.a().intValue();
            kg8 kg8 = kg8.f6299a;
            f96.a(kg8, "AvTrackCompositor", new li1(this, avEffect, intValue, str, z));
            function1.invoke(new mi1(fh1));
            fh1.k = intValue;
            Intrinsics.checkNotNullParameter(fh1, "effectUsage");
            CopyOnWriteArrayList<fh1> copyOnWriteArrayList = wg12.d;
            if (i2 < 0 || i2 > copyOnWriteArrayList.size()) {
                i3 = copyOnWriteArrayList.size();
                f96.f(kg8, "AvClip", new vg1(i2));
            } else {
                i3 = i2;
            }
            copyOnWriteArrayList.add(i3, fh1);
            ah1.g.b(fh1, str, intValue, z);
            return fh1;
        }
        throw new IllegalArgumentException(vdo.a(new StringBuilder("sessionName = "), this.d.f8285a, ", your AvClip needs to be returned to you by executing addClip"));
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final List<wg1> U0(di1 di1, fhm fhm) {
        Intrinsics.checkNotNullParameter(di1, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(fhm, "position");
        return this.e.U0(di1, fhm);
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void X(String str) {
        Intrinsics.checkNotNullParameter(str, "cause");
        f96.a(kg8.f6299a, "AvTrackCompositor", new i(this, str));
        q3(null);
    }

    public final sg1 Y0(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        f96.a(kg8.f6299a, "AvTrackCompositor", new hi1(this));
        String valueOf = String.valueOf(bitmap.hashCode());
        Intrinsics.checkNotNullParameter(valueOf, "key");
        Uri build = new Uri.Builder().scheme("cache").authority("editor").path("bitmap").appendPath(valueOf).appendPath(String.valueOf(System.currentTimeMillis())).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        tg1 tg1 = this.b;
        tg1.getClass();
        Intrinsics.checkNotNullParameter(build, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ah1 ah1 = tg1.f10339a;
        sg1 sg1 = (sg1) ah1.d.get(build);
        if (sg1 != null) {
            return sg1;
        }
        a32 a32 = new a32(ah1.f1927a, build, bitmap);
        ah1.d.put(build, a32);
        tg1.b();
        return a32;
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final Collection<di1> a() {
        return this.e.a();
    }

    public final sg1 a1(Uri uri, String str, IAvAsset.AvAssetType avAssetType) {
        Intrinsics.checkNotNullParameter(uri, "path");
        Intrinsics.checkNotNullParameter(avAssetType, "type");
        f96.a(kg8.f6299a, "AvTrackCompositor", new gi1(this));
        tg1 tg1 = this.b;
        tg1.getClass();
        Intrinsics.checkNotNullParameter(uri, "path");
        Intrinsics.checkNotNullParameter(avAssetType, "type");
        if (avAssetType == IAvAsset.AvAssetType.VIDEO || avAssetType == IAvAsset.AvAssetType.AUDIO || avAssetType == IAvAsset.AvAssetType.SUBTITLE) {
            ah1 ah1 = tg1.f10339a;
            sg1 sg1 = (sg1) ah1.d.get(uri);
            if (sg1 != null) {
                return sg1;
            }
            a7n a7n = new a7n(ah1.f1927a, uri, str, avAssetType);
            ah1.d.put(uri, a7n);
            tg1.b();
            return a7n;
        }
        throw new IllegalArgumentException("Not support AvAssetType: " + avAssetType + "! Can only use VIDEO/AUDIO/SUBTITLE.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0071, code lost:
        if (r8 != false) goto L_0x0075;
     */
    @Override // com.oplus.aiunit.vision.b4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.wg1 c(com.oplus.gallery.framework.abilities.editing.track.IAvTrack r7, com.oplus.gallery.framework.abilities.editing.asset.IAvAsset r8, com.oplus.aiunit.vision.fhm r9, java.lang.String r10) {
        /*
            r6 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "fromAsset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "sinkDescriptionKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.aiunit.vision.kg8 r10 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.ii1 r0 = new com.oplus.aiunit.vision.ii1
            r0.<init>(r6)
            java.lang.String r1 = "AvTrackCompositor"
            com.oplus.aiunit.vision.f96.a(r10, r1, r0)
            com.oplus.aiunit.vision.ah1 r10 = r6.f8063a
            com.oplus.aiunit.vision.ssd<com.oplus.aiunit.vision.di1> r0 = r10.e
            java.util.Iterator r0 = r0.iterator()
        L_0x002b:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x0040
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.oplus.aiunit.vision.di1 r3 = (com.oplus.aiunit.vision.di1) r3
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 == 0) goto L_0x002b
            goto L_0x0041
        L_0x0040:
            r1 = r2
        L_0x0041:
            com.oplus.aiunit.vision.di1 r1 = (com.oplus.aiunit.vision.di1) r1
            if (r1 == 0) goto L_0x00df
            android.net.Uri r7 = r8.getSource()
            com.oplus.gallery.framework.abilities.editing.asset.IAvAsset$AvAssetType r8 = r8.getType()
            com.oplus.aiunit.vision.tg1 r0 = r6.b
            r0.getClass()
            java.lang.String r3 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            java.lang.String r3 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            com.oplus.aiunit.vision.ah1 r0 = r0.f10339a
            java.util.LinkedHashMap r0 = r0.d
            java.lang.Object r7 = r0.get(r7)
            com.oplus.aiunit.vision.sg1 r7 = (com.oplus.aiunit.vision.sg1) r7
            r0 = 1
            if (r7 == 0) goto L_0x0074
            com.oplus.gallery.framework.abilities.editing.asset.IAvAsset$AvAssetType r3 = r7.d
            if (r3 != r8) goto L_0x0070
            r8 = r0
            goto L_0x0071
        L_0x0070:
            r8 = 0
        L_0x0071:
            if (r8 == 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            r7 = r2
        L_0x0075:
            if (r7 == 0) goto L_0x00c7
            com.oplus.aiunit.vision.wg1 r8 = new com.oplus.aiunit.vision.wg1
            com.oplus.aiunit.vision.fhm r3 = new com.oplus.aiunit.vision.fhm
            r4 = 0
            r3.<init>(r4)
            com.oplus.aiunit.vision.fhm r4 = new com.oplus.aiunit.vision.fhm
            com.oplus.aiunit.vision.fhm r5 = r7.e
            r4.<init>(r5)
            com.oplus.aiunit.vision.fhm r5 = new com.oplus.aiunit.vision.fhm
            r5.<init>(r9)
            r8.<init>(r7, r3, r4, r5)
            java.lang.String r7 = "clip"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.util.concurrent.CopyOnWriteArrayList<com.oplus.aiunit.vision.wg1> r7 = r1.d
            java.util.Iterator r9 = r7.iterator()
        L_0x009a:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L_0x00ae
            java.lang.Object r1 = r9.next()
            r3 = r1
            com.oplus.aiunit.vision.wg1 r3 = (com.oplus.aiunit.vision.wg1) r3
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r3 == 0) goto L_0x009a
            r2 = r1
        L_0x00ae:
            com.oplus.aiunit.vision.wg1 r2 = (com.oplus.aiunit.vision.wg1) r2
            if (r2 != 0) goto L_0x00b5
            r7.add(r8)
        L_0x00b5:
            com.oplus.aiunit.vision.c3b r6 = r6.f
            java.lang.Integer r6 = r6.a()
            int r6 = r6.intValue()
            java.lang.String r7 = ""
            com.oplus.aiunit.vision.ssd<com.oplus.aiunit.vision.wg1> r9 = r10.f
            r9.b(r8, r7, r6, r0)
            return r8
        L_0x00c7:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "sessionName = "
            r8.<init>(r9)
            com.oplus.aiunit.vision.ozj r6 = r6.d
            java.lang.String r6 = r6.f8285a
            java.lang.String r9 = ", your fromAsset needs to be returned to you by executing addAsset"
            java.lang.String r6 = com.oplus.aiunit.vision.vdo.a(r8, r6, r9)
            r7.<init>(r6)
            throw r7
        L_0x00df:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "your AvTrack needs to be returned to you by executing addTrack"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oi1.c(com.oplus.gallery.framework.abilities.editing.track.IAvTrack, com.oplus.gallery.framework.abilities.editing.asset.IAvAsset, com.oplus.aiunit.vision.fhm, java.lang.String):com.oplus.aiunit.vision.wg1");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ci1 ci1 = this.h;
        ci1.getClass();
        EditingState editingState = EditingState.STOPPREVIEWING;
        Intrinsics.checkNotNullParameter(editingState, "<set-?>");
        ci1.f2805a = editingState;
        for (mb8 mb8 : m2()) {
            mb8.X("AbortRendering");
        }
        m2().clear();
        this.j.clear();
        this.k.clear();
    }

    public final void e3(IAvAsset iAvAsset) {
        Intrinsics.checkNotNullParameter(iAvAsset, "asset");
        f96.a(kg8.f6299a, "AvTrackCompositor", new g(this));
        Uri source = iAvAsset.getSource();
        tg1 tg1 = this.b;
        tg1.getClass();
        Intrinsics.checkNotNullParameter(source, "path");
        sg1 sg1 = (sg1) tg1.f10339a.d.remove(source);
        if (sg1 != null) {
            tg1.b.a(sg1);
            tg1.b();
        }
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final vi1 k(di1 di1, fhm fhm) {
        Intrinsics.checkNotNullParameter(di1, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(fhm, "position");
        return this.e.k(di1, fhm);
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final int m(a4a a4a, d4a d4a) {
        Object obj;
        wg1 wg1;
        Intrinsics.checkNotNullParameter(a4a, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Iterator<wg1> it = this.f8063a.f.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                wg1 = null;
                break;
            }
            wg1 = it.next();
            if (Intrinsics.areEqual(wg1, a4a)) {
                break;
            }
        }
        wg1 wg12 = wg1;
        if (wg12 != null) {
            CopyOnWriteArrayList<fh1> copyOnWriteArrayList = wg12.d;
            Iterator<T> it2 = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual((fh1) next, d4a)) {
                    obj = next;
                    break;
                }
            }
            fh1 fh1 = (fh1) obj;
            int i2 = -1;
            if (fh1 != null) {
                Intrinsics.checkNotNullParameter(fh1, "effectUsage");
                Iterator<fh1> it3 = copyOnWriteArrayList.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    fh1 next2 = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(next2, fh1)) {
                        i2 = i3;
                    }
                    i3 = i4;
                }
            }
            return i2;
        }
        throw new IllegalArgumentException(vdo.a(new StringBuilder("sessionName = "), this.d.f8285a, ", your IAvClip needs to be returned to you by executing addClip"));
    }

    public final ConcurrentLinkedQueue<mb8> m2() {
        return (ConcurrentLinkedQueue) this.i.getValue();
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void n() {
        f96.a(kg8.f6299a, "AvTrackCompositor", new k(this));
        q3(new l(this));
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final int n0(a4a a4a, d4a d4a, boolean z, String str, boolean z2) {
        fh1 fh1;
        wg1 wg1;
        fh1 fh12;
        Intrinsics.checkNotNullParameter(a4a, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        int intValue = this.f.a().intValue();
        f96.a(kg8.f6299a, "AvTrackCompositor", new h(this, d4a, intValue, z, str, z2));
        Iterator<wg1> it = this.f8063a.f.iterator();
        while (true) {
            fh1 = null;
            if (!it.hasNext()) {
                wg1 = null;
                break;
            }
            wg1 = it.next();
            if (Intrinsics.areEqual(wg1, a4a)) {
                break;
            }
        }
        wg1 wg12 = wg1;
        if (wg12 != null) {
            Iterator<fh1> it2 = wg12.d.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    fh12 = null;
                    break;
                }
                fh12 = it2.next();
                if (Intrinsics.areEqual(fh12, d4a)) {
                    break;
                }
            }
            fh1 fh13 = fh12;
            if (fh13 != null) {
                if (z) {
                    uh1 uh1 = this.c;
                    String str2 = fh13.l;
                    uh1.getClass();
                    if (!TextUtils.isEmpty(str2)) {
                        w8k.a("[removeEffectCache], cacheKey = ", str2, "Editor#AvPipelineScheduler", 3);
                        synchronized (uh1.o) {
                            uh1.o.add(str2);
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(fh13, "effect");
                CopyOnWriteArrayList<fh1> copyOnWriteArrayList = wg12.d;
                Iterator<fh1> it3 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    fh1 next = it3.next();
                    if (Intrinsics.areEqual(next, fh13)) {
                        fh1 = next;
                        break;
                    }
                }
                if (fh1 != null) {
                    copyOnWriteArrayList.remove(fh13);
                }
                ssd<fh1> ssd = this.f8063a.g;
                ssd.getClass();
                Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
                ssd.b.remove(fh13);
                if (z2) {
                    ssd.f10060a.invoke(Integer.valueOf(intValue), str);
                }
            }
        }
        return intValue;
    }

    public final di1 q1(String str, IAvTrack.AvTrackType avTrackType) {
        di1 di1;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(avTrackType, "type");
        f96.a(kg8.f6299a, "AvTrackCompositor", new ni1(this, str));
        ah1 ah1 = this.f8063a;
        Iterator<di1> it = ah1.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                di1 = null;
                break;
            }
            di1 = it.next();
            if (Intrinsics.areEqual(di1.f3285a, str)) {
                break;
            }
        }
        di1 di12 = di1;
        if (di12 != null) {
            return di12;
        }
        di1 di13 = new di1(str, avTrackType);
        ah1.e.b(di13, "", -1, true);
        return di13;
    }

    public final void q3(Function0<Unit> function0) {
        if (function0 != null) {
            function0.invoke();
        }
        if (this.l == RenderMode.AUTOMATIC_RENDER) {
            u2(this.f.a().intValue(), "");
        }
    }

    public final void r3() {
        this.l = RenderMode.MANUAL_RENDER;
        this.c.b("SuspendRendering");
        for (mb8 mb8 : m2()) {
            mb8.X("SuspendRendering");
        }
        m2().clear();
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final void s(d4a d4a, String str, boolean z, Function1<? super e4a, Unit> function1) {
        fh1 fh1;
        Intrinsics.checkNotNullParameter(d4a, "effectUsage");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        int intValue = this.f.a().intValue();
        f96.a(kg8.f6299a, "AvTrackCompositor", new e(this, d4a, intValue, str, z));
        Iterator<fh1> it = this.f8063a.g.iterator();
        while (true) {
            if (!it.hasNext()) {
                fh1 = null;
                break;
            }
            fh1 = it.next();
            if (Intrinsics.areEqual(fh1, d4a)) {
                break;
            }
        }
        fh1 fh12 = fh1;
        if (fh12 != null) {
            fh12.k = intValue;
            function1.invoke(new f(fh12));
            if (z) {
                u2(intValue, str);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.b4a
    public final fh1 t0(a4a a4a, AvEffect avEffect, String str, boolean z, Function1 function1) {
        fh1 fh1;
        wg1 wg1;
        Intrinsics.checkNotNullParameter(a4a, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        Intrinsics.checkNotNullParameter(function1, "effectUsageScope");
        ah1 ah1 = this.f8063a;
        Iterator<wg1> it = ah1.f.iterator();
        while (true) {
            fh1 = null;
            if (!it.hasNext()) {
                wg1 = null;
                break;
            }
            wg1 = it.next();
            if (Intrinsics.areEqual(wg1, a4a)) {
                break;
            }
        }
        wg1 wg12 = wg1;
        if (wg12 != null) {
            fh1 fh12 = new fh1(avEffect);
            int intValue = this.f.a().intValue();
            f96.a(kg8.f6299a, "AvTrackCompositor", new ji1(this, avEffect, intValue, str, z));
            function1.invoke(new ki1(fh12));
            fh12.k = intValue;
            Intrinsics.checkNotNullParameter(fh12, "effect");
            CopyOnWriteArrayList<fh1> copyOnWriteArrayList = wg12.d;
            Iterator<fh1> it2 = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                fh1 next = it2.next();
                if (Intrinsics.areEqual(next, fh12)) {
                    fh1 = next;
                    break;
                }
            }
            if (fh1 == null) {
                copyOnWriteArrayList.add(fh12);
            }
            ah1.g.b(fh12, str, intValue, z);
            return fh12;
        }
        throw new IllegalArgumentException(vdo.a(new StringBuilder("sessionName = "), this.d.f8285a, ", You need to execute add Clip first before you can add Effect"));
    }

    public final void u2(int i2, String str) {
        if (!this.g) {
            f96.f(kg8.f6299a, "AvTrackCompositor", new b(this));
        } else if (this.f8063a.f.isEmpty()) {
            f96.f(kg8.f6299a, "AvTrackCompositor", new c(this));
        } else {
            f96.a(kg8.f6299a, "AvTrackCompositor", new d(this, i2, str));
            ci1 ci1 = this.h;
            ci1.getClass();
            Intrinsics.checkNotNullParameter(ci1, "<this>");
            f4a f4a = this.e;
            Intrinsics.checkNotNullParameter(f4a, "avTracker");
            Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
            Intrinsics.checkNotNullParameter(this, "frameRenderingReply");
            ci1.getClass();
            fhm fhm = new fhm(0);
            mb8.a aVar = new mb8.a();
            Intrinsics.checkNotNullParameter(fhm, AddressInfo.COLUMN_TIMESTAMP);
            aVar.f7106a = new fhm(fhm);
            Intrinsics.checkNotNullParameter(str, "descriptionKey");
            aVar.c = str;
            aVar.b = i2;
            Intrinsics.checkNotNullParameter(this, "renderingReply");
            aVar.d = this;
            EditingState editingState = ci1.f2805a;
            Intrinsics.checkNotNullParameter(editingState, "pipelineState");
            aVar.e = editingState;
            boolean isEmpty = f4a.a().isEmpty();
            ArrayList arrayList = aVar.f;
            if (!isEmpty) {
                for (di1 di1 : f4a.a()) {
                    osi osi = new osi(fhm, f4a, di1);
                    Intrinsics.checkNotNullParameter(osi, "buildScope");
                    qnm.a aVar2 = new qnm.a();
                    osi.invoke((osi) aVar2);
                    if (aVar2.f9079a != null) {
                        ArrayList arrayList2 = aVar2.c;
                        if (!arrayList2.isEmpty()) {
                            arrayList.add(new qnm(arrayList2, aVar2.b));
                        } else {
                            throw new IllegalArgumentException("layerRenderingRequests need to have value");
                        }
                    } else {
                        throw new IllegalArgumentException("The frame PTS must be specified");
                    }
                }
            }
            fhm fhm2 = aVar.f7106a;
            if (fhm2 != null) {
                m2().offer(new mb8(fhm2, aVar.b, aVar.c, arrayList, aVar.e, aVar.d));
                bi8.t();
                mb8 poll = m2().poll();
                uh1 uh1 = this.c;
                if (!uh1.r) {
                    long nanoTime = System.nanoTime();
                    long j2 = uh1.p;
                    if (j2 == 0) {
                        uh1.p = nanoTime;
                        uh1.q = 1;
                    } else {
                        uh1.q = (int) (1.0f / (((float) (nanoTime - j2)) / 1.0E9f));
                        uh1.p = nanoTime;
                    }
                    EditingState editingState2 = poll.e;
                    EditingState editingState3 = EditingState.PREVIEWING;
                    ConcurrentLinkedQueue<mb8> concurrentLinkedQueue = uh1.k;
                    if (editingState2 == editingState3) {
                        kg8.b("Editor#AvPipelineScheduler", 3, "[frameControlStrategy] cache size  = " + concurrentLinkedQueue.size() + ", renderingRequestSendingRate = " + uh1.q);
                        int size = concurrentLinkedQueue.size();
                        if (size <= 5) {
                            concurrentLinkedQueue.offer(poll);
                        } else {
                            int i3 = uh1.q;
                            if (i3 > 120) {
                                uh1.e(3, i3, size);
                            } else if (i3 > 90) {
                                uh1.e(2, i3, size);
                            } else {
                                uh1.e(1, i3, size);
                            }
                            concurrentLinkedQueue.offer(poll);
                        }
                    } else if (editingState2 == EditingState.SEEKING || editingState2 == EditingState.STOPPREVIEWING) {
                        concurrentLinkedQueue.clear();
                        concurrentLinkedQueue.offer(poll);
                    }
                    uh1.a(false);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("The frame PTS must be specified");
        }
    }
}
