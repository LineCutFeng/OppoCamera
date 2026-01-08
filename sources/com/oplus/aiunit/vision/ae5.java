package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import com.oplus.aiunit.vision.ae5;
import com.oplus.aiunit.vision.hy0;
import com.oplus.aiunit.vision.ky0;
import com.oplus.aiunit.vision.ywc;
import com.oplus.anim.EffectiveAnimationView;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ae5 {
    public static final Lazy<Boolean> q = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public EffectiveAnimationView f1890a;
    public MenuItem b;
    public boolean c;
    public ie5 d;
    public ywc.a e;
    public twc f;
    public String g;
    public hy0 h;
    public hy0 i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public final Map<hy0, Integer> n;
    public final Map<ky0, i68> o;
    public final Map<hy0, Set<ky0>> p;

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.photopage.detail.info", false));
        }
    }

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static boolean a() {
            return ae5.q.getValue().booleanValue();
        }
    }

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needResetAssetName;
        final /* synthetic */ String $newAssetName;
        final /* synthetic */ ae5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, ae5 ae5, String str) {
            super(0);
            this.$needResetAssetName = z;
            this.this$0 = ae5;
            this.$newAssetName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resetAssetName needReset:" + this.$needResetAssetName + ",assetName:" + this.this$0.g + ",newAssetName:" + this.$newAssetName;
        }
    }

    /* compiled from: DetailInfoViewWrapper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needResetListener;
        final /* synthetic */ String $newAssetName;
        final /* synthetic */ ae5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, ae5 ae5, String str) {
            super(0);
            this.$needResetListener = z;
            this.this$0 = ae5;
            this.$newAssetName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAnimationViewAndAssetName needResetListener:" + this.$needResetListener + ",assetName:" + this.this$0.g + ",newAssetName:" + this.$newAssetName;
        }
    }

    public ae5() {
        hy0.e eVar = hy0.e.f5262a;
        this.h = eVar;
        this.i = eVar;
        Pair pair = TuplesKt.to(eVar, 0);
        hy0.a aVar = hy0.a.f5258a;
        Pair pair2 = TuplesKt.to(aVar, 30);
        hy0.c cVar = hy0.c.f5260a;
        Pair pair3 = TuplesKt.to(cVar, 60);
        hy0.b bVar = hy0.b.f5259a;
        Pair pair4 = TuplesKt.to(bVar, 90);
        hy0.f fVar = hy0.f.f5263a;
        this.n = MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(fVar, 120));
        ky0.k kVar = ky0.k.f6524a;
        Pair pair5 = TuplesKt.to(kVar, new i68(0, 60, true));
        ky0.m mVar = ky0.m.f6526a;
        Pair pair6 = TuplesKt.to(mVar, new i68(120, 150, false));
        ky0.j jVar = ky0.j.f6523a;
        Pair pair7 = TuplesKt.to(jVar, new i68(0, 90, true));
        ky0.l lVar = ky0.l.f6525a;
        Pair pair8 = TuplesKt.to(lVar, new i68(0, 0, true));
        ky0.h hVar = ky0.h.f6521a;
        Pair pair9 = TuplesKt.to(hVar, new i68(30, 60, true));
        ky0.g gVar = ky0.g.f6520a;
        Pair pair10 = TuplesKt.to(gVar, new i68(30, 30, true));
        ky0.d dVar = ky0.d.f6517a;
        Pair pair11 = TuplesKt.to(dVar, new i68(60, 90, true));
        ky0.f fVar2 = ky0.f.f6519a;
        Pair pair12 = TuplesKt.to(fVar2, new i68(150, 180, false));
        ky0.e eVar2 = ky0.e.f6518a;
        Pair pair13 = TuplesKt.to(eVar2, new i68(60, 60, true));
        ky0.c cVar2 = ky0.c.f6516a;
        Pair pair14 = TuplesKt.to(cVar2, new i68(90, 120, true));
        ky0.b bVar2 = ky0.b.f6515a;
        Pair pair15 = TuplesKt.to(bVar2, new i68(60, 90, false));
        ky0.a aVar2 = ky0.a.f6514a;
        Pair pair16 = TuplesKt.to(aVar2, new i68(90, 90, true));
        ky0.o oVar = ky0.o.f6528a;
        Pair pair17 = TuplesKt.to(oVar, new i68(120, 150, true));
        ky0.n nVar = ky0.n.f6527a;
        Pair pair18 = TuplesKt.to(nVar, new i68(90, 120, false));
        ky0.p pVar = ky0.p.f6529a;
        this.o = MapsKt.mapOf(pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, TuplesKt.to(pVar, new i68(120, 120, true)));
        this.p = MapsKt.mapOf(TuplesKt.to(eVar, SetsKt.setOf((Object[]) new ky0[]{kVar, mVar, jVar, lVar})), TuplesKt.to(aVar, SetsKt.setOf((Object[]) new ky0[]{hVar, gVar})), TuplesKt.to(cVar, SetsKt.setOf((Object[]) new ky0[]{dVar, fVar2, eVar2})), TuplesKt.to(bVar, SetsKt.setOf((Object[]) new ky0[]{cVar2, bVar2, aVar2})), TuplesKt.to(fVar, SetsKt.setOf((Object[]) new ky0[]{oVar, nVar, pVar})));
    }

    public final void a(String str) {
        boolean z = !Intrinsics.areEqual(str, this.g);
        if (b.a()) {
            kg8.c("DetailInfoViewWrapper", 3, new c(z, this, str));
        }
        this.g = str;
        if (z) {
            EffectiveAnimationView effectiveAnimationView = this.f1890a;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.pauseAnimation();
            }
            EffectiveAnimationView effectiveAnimationView2 = this.f1890a;
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.setAnimation(str);
            }
        }
    }

    public final void b(EffectiveAnimationView effectiveAnimationView, String str) {
        Intrinsics.checkNotNullParameter(effectiveAnimationView, "newAnimationView");
        Intrinsics.checkNotNullParameter(str, "newAssetName");
        boolean z = !Intrinsics.areEqual(effectiveAnimationView, this.f1890a);
        if (z) {
            EffectiveAnimationView effectiveAnimationView2 = this.f1890a;
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.cancelAnimation();
                effectiveAnimationView2.removeAllAnimatorListeners();
                effectiveAnimationView2.removeAllUpdateListeners();
                effectiveAnimationView2.removeAllEffectiveOnCompositionLoadedListener();
                effectiveAnimationView2.removeAnimatorPauseListener(this.d);
            }
            this.f1890a = effectiveAnimationView;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.addAnimatorListener(new fe5(this));
            }
            EffectiveAnimationView effectiveAnimationView3 = this.f1890a;
            if (effectiveAnimationView3 != null) {
                effectiveAnimationView3.addEffectiveOnCompositionLoadedListener(new yz6() { // from class: com.oplus.aiunit.vision.zd5
                    @Override // com.oplus.aiunit.vision.yz6
                    public final void a(ky6 ky6) {
                        Drawable drawable;
                        MenuItem menuItem;
                        ae5 ae5 = ae5.this;
                        Intrinsics.checkNotNullParameter(ae5, "this$0");
                        if (ae5.c) {
                            MenuItem menuItem2 = ae5.b;
                            if (menuItem2 != null) {
                                drawable = menuItem2.getIcon();
                            } else {
                                drawable = null;
                            }
                            if (!(drawable == null || (menuItem = ae5.b) == null)) {
                                menuItem.setIcon((Drawable) null);
                            }
                        }
                        int i = (int) ky6.l;
                        ae5.j = i;
                        int i2 = (int) ky6.k;
                        ae5.k = i2;
                        ae5.l = (i - i2) + 1;
                        Lazy<Boolean> lazy = ae5.q;
                        if (ae5.b.a()) {
                            kg8.c("DetailInfoViewWrapper", 3, new ge5(ae5));
                        }
                    }
                });
            }
            if (b.a()) {
                EffectiveAnimationView effectiveAnimationView4 = this.f1890a;
                if (effectiveAnimationView4 != null) {
                    effectiveAnimationView4.addAnimatorUpdateListener(new qye(this, 1));
                }
                ie5 ie5 = new ie5(this);
                this.d = ie5;
                EffectiveAnimationView effectiveAnimationView5 = this.f1890a;
                if (effectiveAnimationView5 != null) {
                    effectiveAnimationView5.addAnimatorPauseListener(ie5);
                }
            }
        }
        if (b.a()) {
            kg8.c("DetailInfoViewWrapper", 3, new d(z, this, str));
        }
        a(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0149  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r17, android.view.MenuItem r18, com.oplus.aiunit.vision.ywc.a r19, com.oplus.aiunit.vision.twc r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 629
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ae5.c(java.lang.String, android.view.MenuItem, com.oplus.aiunit.vision.ywc$a, com.oplus.aiunit.vision.twc, boolean):void");
    }
}
