package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.cutoutEffect.Sprite;
import com.oplus.cutoutEffect.VFXNative;
import com.oplus.cutoutEffect.VFXTextureView;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSEffectImpl.kt */
@SourceDebugExtension({"SMAP\nLnSEffectImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 5 ArraySet.kt\nandroidx/collection/ArraySetKt\n*L\n1#1,1082:1\n1855#2:1083\n1864#2,3:1087\n1856#2:1090\n1864#2,3:1091\n1864#2,3:1094\n1864#2,3:1097\n1864#2,3:1130\n1864#2,3:1148\n1855#2,2:1151\n1864#2,3:1154\n1855#2,2:1157\n1855#2,2:1174\n1864#2,3:1191\n1855#2,2:1194\n1855#2,2:1196\n1855#2,2:1198\n777#2:1200\n788#2:1201\n1864#2,2:1202\n789#2,2:1204\n1866#2:1206\n791#2:1207\n1855#2,2:1208\n1855#2,2:1210\n1855#2,2:1212\n1855#2,2:1214\n1864#2,3:1216\n1864#2,3:1219\n344#3,3:1084\n43#4:1100\n95#4,14:1101\n32#4:1115\n95#4,14:1116\n32#4:1133\n95#4,14:1134\n43#4:1159\n95#4,14:1160\n32#4:1176\n95#4,14:1177\n22#5:1153\n*S KotlinDebug\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl\n*L\n248#1:1083\n256#1:1087,3\n248#1:1090\n267#1:1091,3\n273#1:1094,3\n359#1:1097,3\n400#1:1130,3\n458#1:1148,3\n489#1:1151,2\n527#1:1154,3\n662#1:1157,2\n882#1:1174,2\n343#1:1191,3\n379#1:1194,2\n427#1:1196,2\n474#1:1198,2\n572#1:1200\n572#1:1201\n572#1:1202,2\n572#1:1204,2\n572#1:1206\n572#1:1207\n572#1:1208,2\n695#1:1210,2\n711#1:1212,2\n716#1:1214,2\n767#1:1216,3\n804#1:1219,3\n251#1:1084,3\n375#1:1100\n375#1:1101,14\n384#1:1115\n384#1:1116,14\n437#1:1133\n437#1:1134,14\n721#1:1159\n721#1:1160,14\n931#1:1176\n931#1:1177,14\n526#1:1153\n*E\n"})
/* loaded from: classes9.dex */
public final class rqb {

    /* renamed from: a  reason: collision with root package name */
    public VFXTextureView f9577a;
    public ArrayList<Sprite> b;
    public ArrayList<RectF> c;
    public List<prb> e;
    public ValueAnimator g;
    public ValueAnimator h;
    public ValueAnimator i;
    public ValueAnimator j;
    public ValueAnimator k;
    public ValueAnimator l;
    public ValueAnimator m;
    public ValueAnimator n;
    public ValueAnimator o;
    public dqb r;
    public final ReentrantLock s;
    public final Condition t;
    public tkk u;
    public boolean v;
    public vij w;
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashSet f = new LinkedHashSet();
    public EffectState p = EffectState.UNINIT;
    public fqb q = fqb.LONG_PRESS;

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $heightRatio;
        final /* synthetic */ float $widthRatio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, float f2) {
            super(0);
            this.$widthRatio = f;
            this.$heightRatio = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initSprite] widthRatio=" + this.$widthRatio + " heightRatio=" + this.$heightRatio;
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $start;
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, rqb rqb) {
            super(0);
            this.$start = j;
            this.this$0 = rqb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[initSprite] cost time = ");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " edgeSpeedMap=");
            sb.append(this.this$0.d);
            return sb.toString();
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDragCancel] ";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rqb f9578a;

        /* compiled from: LnSEffectImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rqb this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rqb rqb) {
                super(0);
                this.this$0 = rqb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDragCancel] onAnimationEnd gestureState=" + this.this$0.q + " effectState=" + this.this$0.p;
            }
        }

        public d(rqb rqb) {
            this.f9578a = rqb;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            rqb rqb = this.f9578a;
            kg8.i("LnSEffectImpl_Domestic", new a(rqb), 2);
            if (rqb.p == EffectState.SHOW) {
                rqb.j();
            }
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showAfterInitFinished]";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showAfterInitFinished] initSprite failed,return";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(rqb rqb) {
            super(0);
            this.this$0 = rqb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            rqb rqb = this.this$0;
            if (rqb.q == fqb.HAND_UP) {
                rqb.j();
            }
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ rqb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(rqb rqb) {
            super(0);
            this.this$0 = rqb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startEdgeLightAnimator] effectState=" + this.this$0.p;
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startEdgeLightAnimator] effect view has hide,return";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startEdgeLightAnimator] isRunning=true,return";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startStructureAnimator]";
        }
    }

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $edgeLightAnimatorBlock;
        final /* synthetic */ rqb this$0;

        /* compiled from: LnSEffectImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rqb this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rqb rqb) {
                super(0);
                this.this$0 = rqb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[startStructureAnimator] doOnEnd effectState=" + this.this$0.p + "  gestureState=" + this.this$0.q;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(rqb rqb, Function0<Unit> function0) {
            super(0);
            this.this$0 = rqb;
            this.$edgeLightAnimatorBlock = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function0<Unit> function0;
            kg8.i("LnSEffectImpl_Domestic", new a(this.this$0), 2);
            if (this.this$0.p == EffectState.SHOW && (function0 = this.$edgeLightAnimatorBlock) != null) {
                function0.invoke();
            }
        }
    }

    public rqb() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.s = reentrantLock;
        this.t = reentrantLock.newCondition();
    }

    public static ValueAnimator d(boolean z, LinkedHashSet linkedHashSet, Function0 function0) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(1000L);
        ofFloat.setInterpolator(new PathInterpolator(0.08f, 0.52f, 0.92f, 0.5f));
        ofFloat.addUpdateListener(new twn(linkedHashSet, 2));
        if (z) {
            ofFloat.setStartDelay(200);
        }
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new kqb(function0));
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "also(...)");
        return ofFloat;
    }

    public static void g(ValueAnimator valueAnimator, long j2) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            long totalDuration = valueAnimator.getTotalDuration();
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            long floatValue = (long) (((Float) animatedValue).floatValue() * ((float) totalDuration));
            if (totalDuration - floatValue > j2) {
                valueAnimator.setDuration(floatValue + j2);
            }
        }
    }

    public static void h(ValueAnimator valueAnimator) {
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.cancel();
    }

    public static void k(rqb rqb, long j2, kk2 kk2, int i2) {
        if ((i2 & 1) != 0) {
            j2 = 330;
        }
        if ((i2 & 2) != 0) {
            kk2 = null;
        }
        rqb.getClass();
        Ref.FloatRef floatRef = new Ref.FloatRef();
        ValueAnimator valueAnimator = rqb.k;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            floatRef.element = ((Float) animatedValue).floatValue();
        }
        kg8.i("LnSEffectImpl_Domestic", new frb(rqb, floatRef), 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatRef.element, 1.0f);
        ofFloat.setDuration((long) ((1.0f - floatRef.element) * ((float) j2)));
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(kk2) { // from class: com.oplus.aiunit.vision.bqb
            public final /* synthetic */ ValueAnimator.AnimatorUpdateListener b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                rqb rqb2 = rqb.this;
                Intrinsics.checkNotNullParameter(rqb2, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator2, "animator");
                ArrayList<Sprite> arrayList = rqb2.b;
                if (arrayList != null) {
                    int i3 = 0;
                    for (Object obj : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Sprite sprite = (Sprite) obj;
                        if (rqb2.f.contains(Integer.valueOf(i3))) {
                            Object animatedValue2 = valueAnimator2.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            sprite.f13285a = Sprite.a(((Float) animatedValue2).floatValue());
                            sprite.e();
                        }
                        i3 = i4;
                    }
                }
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.b;
                if (animatorUpdateListener != null) {
                    animatorUpdateListener.onAnimationUpdate(valueAnimator2);
                }
            }
        });
        ofFloat.addListener(new grb(rqb));
        ofFloat.start();
        rqb.j = ofFloat;
    }

    public final void a() {
        VFXTextureView vFXTextureView = this.f9577a;
        if (vFXTextureView != null) {
            vFXTextureView.d = null;
            VFXNative vFXNative = vFXTextureView.f13287a;
            vFXNative.h();
            vFXNative.b();
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            h(valueAnimator);
        }
        this.g = null;
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null) {
            h(valueAnimator2);
        }
        this.j = null;
        ValueAnimator valueAnimator3 = this.m;
        if (valueAnimator3 != null) {
            h(valueAnimator3);
        }
        this.m = null;
        ValueAnimator valueAnimator4 = this.n;
        if (valueAnimator4 != null) {
            h(valueAnimator4);
        }
        this.n = null;
        ValueAnimator valueAnimator5 = this.o;
        if (valueAnimator5 != null) {
            h(valueAnimator5);
        }
        this.o = null;
        ValueAnimator valueAnimator6 = this.l;
        if (valueAnimator6 != null) {
            h(valueAnimator6);
        }
        this.l = null;
        ValueAnimator valueAnimator7 = this.k;
        if (valueAnimator7 != null) {
            h(valueAnimator7);
        }
        this.k = null;
        ValueAnimator valueAnimator8 = this.h;
        if (valueAnimator8 != null) {
            h(valueAnimator8);
        }
        this.h = null;
        ValueAnimator valueAnimator9 = this.i;
        if (valueAnimator9 != null) {
            h(valueAnimator9);
        }
        this.i = null;
    }

    public final void b() {
        this.v = false;
        ArrayList<Sprite> arrayList = this.b;
        if (arrayList != null) {
            for (Sprite sprite : arrayList) {
                sprite.j = false;
                sprite.k = false;
                sprite.e();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        if (r0.isRunning() == true) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(androidx.collection.ArraySet r6) {
        /*
            r5 = this;
            boolean r0 = r6.isEmpty()
            r1 = 2
            if (r0 == 0) goto L_0x0010
            com.oplus.aiunit.vision.iqb r5 = com.oplus.aiunit.vision.iqb.INSTANCE
            r6 = 0
            java.lang.String r0 = "LnSEffectImpl_Domestic"
            com.oplus.aiunit.vision.kg8.P(r0, r6, r5, r1)
            return
        L_0x0010:
            android.animation.ValueAnimator r0 = r5.n
            r2 = 0
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isRunning()
            r3 = 1
            if (r0 != r3) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            if (r3 == 0) goto L_0x0027
            android.animation.ValueAnimator r0 = r5.n
            if (r0 == 0) goto L_0x0027
            r0.cancel()
        L_0x0027:
            java.util.LinkedHashSet r0 = r5.f
            java.lang.Object r2 = kotlin.collections.CollectionsKt.elementAt(r6, r2)
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L_0x0037
            r0.removeAll(r6)
            goto L_0x003a
        L_0x0037:
            r0.addAll(r6)
        L_0x003a:
            float[] r0 = new float[r1]
            r0 = {x006e: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            r3 = 400(0x190, double:1.976E-321)
            r0.setDuration(r3)
            com.coui.appcompat.animation.COUIEaseInterpolator r1 = new com.coui.appcompat.animation.COUIEaseInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            com.oplus.aiunit.vision.cqb r1 = new com.oplus.aiunit.vision.cqb
            r1.<init>(r6, r2)
            r0.addUpdateListener(r1)
            com.oplus.aiunit.vision.jqb r1 = new com.oplus.aiunit.vision.jqb
            r1.<init>(r5, r6, r2)
            r0.addListener(r1)
            r0.start()
            r5.n = r0
            com.oplus.aiunit.vision.vij r5 = r5.w
            if (r5 == 0) goto L_0x006c
            r5.b()
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rqb.c(androidx.collection.ArraySet):void");
    }

    public final boolean e(tkb tkb) {
        List<prb> list;
        boolean z;
        ArrayList<Sprite> arrayList;
        boolean z2;
        LinkedHashMap linkedHashMap;
        int i2;
        int i3;
        Sprite sprite;
        Sprite sprite2;
        float f2;
        Sprite sprite3;
        Integer num;
        Integer num2;
        long currentTimeMillis = System.currentTimeMillis();
        ppb ppb = tkb.c.b;
        if (ppb != null) {
            list = ppb.f8597a;
        } else {
            list = null;
        }
        this.e = list;
        List<prb> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = new StringBuilder("[initSprite] lnSResultList size:");
            List<prb> list3 = this.e;
            if (list3 != null) {
                num2 = Integer.valueOf(list3.size());
            } else {
                num2 = null;
            }
            sb.append(num2);
            sb.append(" return");
            kg8.o("LnSEffectImpl_Domestic", sb.toString(), null);
            return false;
        }
        float[] fArr = new float[9];
        tkb.f10391a.getValues(fArr);
        float f3 = fArr[0];
        float f4 = fArr[4];
        kg8.i("LnSEffectImpl_Domestic", new a(f3, f4), 2);
        ArrayList<w4l> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        this.c = new ArrayList<>();
        List<prb> list4 = this.e;
        Rect rect = tkb.d;
        if (list4 != null) {
            for (Iterator it = list4.iterator(); it.hasNext(); it = it) {
                prb prb = (prb) it.next();
                RectF rectF = prb.b;
                float f5 = (rectF.left * f3) + ((float) rect.left);
                float f6 = (rectF.top * f4) + ((float) rect.top);
                RectF rectF2 = new RectF(f5, f6, (rectF.width() * f3) + f5, (prb.b.height() * f4) + f6);
                arrayList2.add(new w4l(prb.f8628a, tue.a(rectF2)));
                ArrayList<RectF> arrayList4 = this.c;
                if (arrayList4 != null) {
                    arrayList4.add(rectF2);
                }
                List<Point> list5 = prb.c;
                int[] iArr = new int[list5.size() * 2];
                Iterator it2 = list5.iterator();
                int i4 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Point point = (Point) next;
                    int i6 = i4 * 2;
                    float f7 = (float) 2;
                    iArr[i6] = (int) ((((float) point.x) * f3) - (rectF2.width() / f7));
                    iArr[i6 + 1] = (int) ((((float) point.y) * f4) - (rectF2.height() / f7));
                    it2 = it2;
                    i4 = i5;
                }
                arrayList3.add(iArr);
            }
        }
        VFXTextureView vFXTextureView = this.f9577a;
        if (vFXTextureView != null) {
            Intrinsics.checkNotNullParameter(arrayList2, "spritesData");
            arrayList = vFXTextureView.f13287a.a(arrayList2);
        } else {
            arrayList = null;
        }
        this.b = arrayList;
        if (arrayList == null || arrayList2.size() != arrayList.size()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            StringBuilder sb2 = new StringBuilder("size error:list=");
            u4c.b(arrayList2, sb2, " sprites=");
            ArrayList<Sprite> arrayList5 = this.b;
            if (arrayList5 != null) {
                num = Integer.valueOf(arrayList5.size());
            } else {
                num = null;
            }
            sb2.append(num);
            kg8.o("LnSEffectImpl_Domestic", sb2.toString(), null);
            return false;
        }
        int i7 = 0;
        Iterator it3 = arrayList3.iterator();
        int i8 = 0;
        while (true) {
            boolean hasNext = it3.hasNext();
            linkedHashMap = this.d;
            if (!hasNext) {
                break;
            }
            Object next2 = it3.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int[] iArr2 = (int[]) next2;
            ArrayList<Sprite> arrayList6 = this.b;
            if (!(arrayList6 == null || (sprite3 = arrayList6.get(i8)) == null)) {
                sprite3.d(iArr2);
            }
            linkedHashMap.put(Integer.valueOf(i8), Float.valueOf((((float) ((iArr2.length / 2) - 1500)) * 0.2f) + 300.0f));
            i8 = i9;
        }
        ArrayList<Sprite> arrayList7 = this.b;
        if (arrayList7 != null) {
            for (Object obj : arrayList7) {
                int i10 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite4 = (Sprite) obj;
                sprite4.m = 10.0f;
                Float f8 = (Float) linkedHashMap.get(Integer.valueOf(i7));
                if (f8 != null) {
                    f2 = f8.floatValue();
                } else {
                    f2 = 300.0f;
                }
                if (f2 < 0.0f) {
                    sprite4.h = 0.0f;
                } else if (sprite4.h != f2) {
                    sprite4.h = f2;
                }
                i7 = i10;
            }
        }
        float width = ((float) rect.width()) / f3;
        float height = ((float) rect.height()) / f4;
        osb osb = tkb.g;
        float f9 = osb.f8203a * width;
        float f10 = osb.b * height;
        prb prb2 = tkb.b;
        if (prb2 == null) {
            kg8.K("LnSEffectImpl_Domestic", "[setHitSpriteCenterXY] hitSubjectItem is null", null);
        } else {
            List<prb> list6 = this.e;
            if (list6 != null) {
                i3 = list6.indexOf(prb2);
            } else {
                i3 = -1;
            }
            if (i3 == -1) {
                kg8.K("LnSEffectImpl_Domestic", "[setHitSpriteCenterXY] hitIndex is -1", null);
            } else {
                this.f.add(Integer.valueOf(i3));
                RectF rectF3 = prb2.b;
                if (rectF3.contains(f9, f10)) {
                    float width2 = (f9 - rectF3.left) / rectF3.width();
                    float height2 = (f10 - rectF3.top) / rectF3.height();
                    ArrayList<Sprite> arrayList8 = this.b;
                    if (!(arrayList8 == null || (sprite2 = arrayList8.get(i3)) == null)) {
                        sprite2.e = Sprite.a(width2);
                    }
                    ArrayList<Sprite> arrayList9 = this.b;
                    if (!(arrayList9 == null || (sprite = arrayList9.get(i3)) == null)) {
                        sprite.f = Sprite.a(height2);
                    }
                    brb brb = new brb(width2, height2);
                    i2 = 2;
                    kg8.i("LnSEffectImpl_Domestic", brb, 2);
                    kg8.i("LnSEffectImpl_Domestic", new b(currentTimeMillis, this), i2);
                    return true;
                }
            }
        }
        i2 = 2;
        kg8.i("LnSEffectImpl_Domestic", new b(currentTimeMillis, this), i2);
        return true;
    }

    public final void f() {
        boolean z;
        boolean z2;
        kg8.i("LnSEffectImpl_Domestic", c.INSTANCE, 2);
        this.q = fqb.DRAG_CANCEL;
        this.r = null;
        ArrayList<Sprite> arrayList = this.b;
        boolean z3 = true;
        if (arrayList != null) {
            z = false;
            for (Sprite sprite : arrayList) {
                if (!sprite.i) {
                    sprite.i = true;
                    sprite.e();
                }
                if (Float.compare(sprite.f13285a, 0.0f) > 0) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || z) {
            l(new d(this));
            return;
        }
        ValueAnimator valueAnimator2 = this.m;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            z3 = false;
        }
        if (!z3) {
            j();
        }
    }

    public final void i(tkb tkb, boolean z) {
        VFXNative vfxEngine;
        kg8.i("LnSEffectImpl_Domestic", e.INSTANCE, 2);
        try {
            qi8.d("initSprite");
            if (!e(tkb)) {
                kg8.P("LnSEffectImpl_Domestic", null, f.INSTANCE, 2);
                tkk tkk = this.u;
                if (tkk != null) {
                    ((lxf) tkk).a(false);
                }
                return;
            }
            qi8.g();
            this.p = EffectState.SHOW;
            VFXTextureView vFXTextureView = this.f9577a;
            if (!(vFXTextureView == null || (vfxEngine = vFXTextureView.getVfxEngine()) == null)) {
                vfxEngine.g();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.5f);
            ofFloat.setDuration(300L);
            ofFloat.setInterpolator(new PathInterpolator(0.17f, 0.0f, 0.83f, 1.0f));
            ofFloat.addUpdateListener(new tbb(this, 1));
            ofFloat.start();
            this.l = ofFloat;
            g gVar = new g(this);
            if (z) {
                m(gVar);
            } else {
                gVar.invoke();
            }
            if (this.q != fqb.HAND_UP) {
                k(this, 0, null, 3);
            }
            tkk tkk2 = this.u;
            if (tkk2 != null) {
                ((lxf) tkk2).a(true);
            }
        } finally {
            qi8.g();
        }
    }

    public final void j() {
        kg8.i("LnSEffectImpl_Domestic", new h(this), 2);
        if (this.p == EffectState.HIDE) {
            kg8.P("LnSEffectImpl_Domestic", null, i.INSTANCE, 2);
        } else if (this.v) {
            kg8.i("LnSEffectImpl_Domestic", j.INSTANCE, 2);
        } else {
            ArrayList<Sprite> arrayList = this.b;
            if (arrayList != null) {
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Sprite sprite = (Sprite) obj;
                    sprite.g = Sprite.a(0.0f);
                    sprite.l = 0.0f;
                    if (this.f.contains(Integer.valueOf(i2))) {
                        sprite.j = true;
                        sprite.k = false;
                    } else {
                        sprite.j = false;
                        sprite.k = true;
                    }
                    sprite.e();
                    i2 = i3;
                }
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(400L);
            ofFloat.setInterpolator(new COUIEaseInterpolator());
            ofFloat.addUpdateListener(new il2(this, 2));
            ofFloat.start();
            this.v = true;
        }
    }

    public final void l(AnimatorListenerAdapter animatorListenerAdapter) {
        boolean z;
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.i("LnSEffectImpl_Domestic", hrb.INSTANCE, 2);
            return;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 1.0f;
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
            Object animatedValue = valueAnimator2.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            floatRef.element = ((Float) animatedValue).floatValue();
        }
        kg8.i("LnSEffectImpl_Domestic", new irb(floatRef), 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatRef.element, 0.0f);
        ofFloat.setDuration((long) ((floatRef.element - 0.0f) * ((float) 330)));
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        ofFloat.addUpdateListener(new aqb(this, 0));
        ofFloat.addListener(animatorListenerAdapter);
        ofFloat.start();
        this.k = ofFloat;
    }

    public final void m(Function0<Unit> function0) {
        kg8.i("LnSEffectImpl_Domestic", k.INSTANCE, 2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<Sprite> arrayList = this.b;
        if (arrayList != null) {
            int i2 = 0;
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite = (Sprite) obj;
                if (this.f.contains(Integer.valueOf(i2))) {
                    linkedHashSet.add(sprite);
                } else {
                    linkedHashSet2.add(sprite);
                }
                i2 = i3;
            }
        }
        this.g = d(false, linkedHashSet, new l(this, function0));
        if (!linkedHashSet2.isEmpty()) {
            this.h = d(true, linkedHashSet2, null);
        }
    }
}
