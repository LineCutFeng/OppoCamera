package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.collection.ArraySet;
import com.oplus.cutoutEffect.Sprite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSEffectImpl.kt */
@SourceDebugExtension({"SMAP\nLnSEffectImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl$clickItems$2$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1082:1\n777#2:1083\n788#2:1084\n1864#2,2:1085\n789#2,2:1087\n1866#2:1089\n791#2:1090\n1855#2,2:1091\n777#2:1093\n788#2:1094\n1864#2,2:1095\n789#2,2:1097\n1866#2:1099\n791#2:1100\n1855#2,2:1101\n777#2:1103\n788#2:1104\n1864#2,2:1105\n789#2,2:1107\n1866#2:1109\n791#2:1110\n1855#2,2:1111\n*S KotlinDebug\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl$clickItems$2$2\n*L\n589#1:1083\n589#1:1084\n589#1:1085,2\n589#1:1087,2\n589#1:1089\n589#1:1090\n589#1:1091,2\n601#1:1093\n601#1:1094\n601#1:1095,2\n601#1:1097,2\n601#1:1099\n601#1:1100\n601#1:1101,2\n615#1:1103\n615#1:1104\n615#1:1105,2\n615#1:1107,2\n615#1:1109\n615#1:1110\n615#1:1111,2\n*E\n"})
/* loaded from: classes9.dex */
public final class jqb extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f6000a;
    public final /* synthetic */ Set<Integer> b;
    public final /* synthetic */ boolean c;

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Set<Integer> $itemIndexSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<Integer> set) {
            super(0);
            this.$itemIndexSet = set;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clickItems] onAnimationCancel=" + this.$itemIndexSet;
        }
    }

    public jqb(rqb rqb, ArraySet arraySet, boolean z) {
        this.f6000a = rqb;
        this.b = arraySet;
        this.c = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Set<Integer> set = this.b;
        kg8.i("LnSEffectImpl_Domestic", new a(set), 2);
        ArrayList<Sprite> arrayList = this.f6000a.b;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite = (Sprite) obj;
                if (set.contains(Integer.valueOf(i))) {
                    arrayList2.add(obj);
                }
                i = i2;
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Sprite sprite2 = (Sprite) it.next();
                if (this.c) {
                    sprite2.l = 0.7f;
                    sprite2.g = Sprite.a(0.0f);
                    sprite2.c(0.5f);
                } else {
                    sprite2.l = 0.0f;
                    sprite2.g = Sprite.a(1.0f);
                    sprite2.c(1.0f);
                }
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        ArrayList<Sprite> arrayList = this.f6000a.b;
        if (arrayList != null) {
            ArrayList<Sprite> arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite = (Sprite) obj;
                if (this.b.contains(Integer.valueOf(i))) {
                    arrayList2.add(obj);
                }
                i = i2;
            }
            for (Sprite sprite2 : arrayList2) {
                if (this.c) {
                    sprite2.j = false;
                    sprite2.k = true;
                } else {
                    sprite2.j = true;
                    sprite2.k = false;
                }
                sprite2.e();
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        ArrayList<Sprite> arrayList = this.f6000a.b;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Sprite sprite = (Sprite) obj;
                if (this.b.contains(Integer.valueOf(i))) {
                    arrayList2.add(obj);
                }
                i = i2;
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Sprite sprite2 = (Sprite) it.next();
                sprite2.f13285a = Sprite.a(0.0f);
                if (this.c) {
                    sprite2.k = true;
                } else {
                    sprite2.j = true;
                }
            }
        }
    }
}
