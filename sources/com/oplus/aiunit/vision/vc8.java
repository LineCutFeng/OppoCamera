package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mim;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncFadeAnimator.kt */
@SourceDebugExtension({"SMAP\nFuncFadeAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncFadeAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/FuncFadeAnimator$onAnimationEndListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1855#2,2:208\n1855#2,2:210\n*S KotlinDebug\n*F\n+ 1 FuncFadeAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/anim/FuncFadeAnimator$onAnimationEndListener$1\n*L\n81#1:208,2\n88#1:210,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vc8 implements mim.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tc8 f11187a;

    /* compiled from: FuncFadeAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAnimEnd], AnimEnd callback";
        }
    }

    public vc8(tc8 tc8) {
        this.f11187a = tc8;
    }

    @Override // com.oplus.aiunit.vision.mim.a
    public final void a() {
        kg8.c("FuncFadeAnimator", 3, a.INSTANCE);
        tc8 tc8 = this.f11187a;
        Iterator it = tc8.e.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        tc8.e.clear();
        tc8.c.set(false);
    }

    @Override // com.oplus.aiunit.vision.mim.a
    public final void b() {
        tc8 tc8 = this.f11187a;
        Iterator it = tc8.d.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        tc8.d.clear();
    }
}
