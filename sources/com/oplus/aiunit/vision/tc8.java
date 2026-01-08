package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncFadeAnimator.kt */
@SourceDebugExtension({"SMAP\nFuncFadeAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncFadeAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/FuncFadeAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
/* loaded from: classes9.dex */
public final class tc8 {

    /* renamed from: a  reason: collision with root package name */
    public View f10287a;
    public boolean b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final mim f;
    public final COUISpringForce g;
    public final COUISpringAnimation h;

    /* compiled from: FuncFadeAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fadeInOrOut], animator isRunning";
        }
    }

    /* compiled from: FuncFadeAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFadeIn;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isFadeIn = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fadeInOrOut], doEnd by isValidFadeState is false isFadeIn:" + this.$isFadeIn;
        }
    }

    /* compiled from: FuncFadeAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFadeIn;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$isFadeIn = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[fadeInOrOut], start isFadeIn"), this.$isFadeIn, " animation ");
        }
    }

    public tc8(RecyclerView recyclerView) {
        this.f10287a = recyclerView;
        mim mim = new mim();
        this.f = mim;
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        this.g = cOUISpringForce;
        COUISpringAnimation startVelocity = new COUISpringAnimation(this.f10287a, COUIDynamicAnimation.ALPHA).setStartVelocity(0.0f);
        Intrinsics.checkNotNullExpressionValue(startVelocity, "setStartVelocity(...)");
        this.h = startVelocity;
        mim.a(new vc8(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
        if (r15 == 1.0f) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0052, code lost:
        if (r15 == 0.0f) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
        r12 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0056, code lost:
        r12 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20) {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tc8.a(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
