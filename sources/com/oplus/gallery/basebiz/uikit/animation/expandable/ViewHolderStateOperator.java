package com.oplus.gallery.basebiz.uikit.animation.expandable;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kv0;
import com.oplus.aiunit.vision.nv0;
import com.oplus.aiunit.vision.smn;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewHolderStateOperator.kt */
@SourceDebugExtension({"SMAP\nViewHolderStateOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHolderStateOperator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,215:1\n1855#2:216\n1856#2:219\n368#3:217\n350#3:218\n*S KotlinDebug\n*F\n+ 1 ViewHolderStateOperator.kt\ncom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator\n*L\n185#1:216\n185#1:219\n187#1:217\n187#1:218\n*E\n"})
/* loaded from: classes8.dex */
public final class ViewHolderStateOperator {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView.ViewHolder f13491a;
    public final View b;
    public final smn c;
    public final nv0 d;

    /* compiled from: ViewHolderStateOperator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/animation/expandable/ViewHolderStateOperator$AnimateType;", "", "(Ljava/lang/String;I)V", "ADD", "REMOVE", "MOVE", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AnimateType extends Enum<AnimateType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimateType[] $VALUES;
        public static final AnimateType ADD = new AnimateType("ADD", 0);
        public static final AnimateType REMOVE = new AnimateType("REMOVE", 1);
        public static final AnimateType MOVE = new AnimateType("MOVE", 2);

        private static final /* synthetic */ AnimateType[] $values() {
            return new AnimateType[]{ADD, REMOVE, MOVE};
        }

        static {
            AnimateType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AnimateType(String str, int i) {
        }

        public static EnumEntries<AnimateType> getEntries() {
            return $ENTRIES;
        }

        public static AnimateType valueOf(String str) {
            return (AnimateType) Enum.valueOf(AnimateType.class, str);
        }

        public static AnimateType[] values() {
            return (AnimateType[]) $VALUES.clone();
        }
    }

    /* compiled from: ViewHolderStateOperator.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13492a;

        static {
            int[] iArr = new int[AnimateType.values().length];
            try {
                iArr[AnimateType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimateType.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimateType.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13492a = iArr;
        }
    }

    public ViewHolderStateOperator(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        this.f13491a = viewHolder;
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        this.b = view;
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        boolean clipToOutline = viewHolder.itemView.getClipToOutline();
        ViewOutlineProvider outlineProvider = viewHolder.itemView.getOutlineProvider();
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        smn smn = new smn(clipToOutline, outlineProvider, translationX, translationY);
        this.c = smn;
        Intrinsics.checkNotNullParameter(smn, "viewState");
        this.d = new nv0(clipToOutline, outlineProvider, new kv0(Float.valueOf(translationX), Float.valueOf(translationX)), new kv0(Float.valueOf(translationY), Float.valueOf(translationY)));
    }

    public static void a(ViewHolderSet viewHolderSet, AnimateType animateType) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewHolderStateOperator first = viewHolderSet.first();
        Iterator<ViewHolderStateOperator> it = viewHolderSet.iterator();
        while (it.hasNext()) {
            ViewHolderStateOperator next = it.next();
            int bottom = next.f13491a.itemView.getBottom();
            View view = next.f13491a.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            int i2 = 0;
            if (marginLayoutParams != null) {
                i = marginLayoutParams.bottomMargin;
            } else {
                i = 0;
            }
            int i3 = bottom + i;
            int top = first.f13491a.itemView.getTop();
            RecyclerView.ViewHolder viewHolder = first.f13491a;
            View view2 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (marginLayoutParams2 != null) {
                i2 = marginLayoutParams2.topMargin;
            }
            next.b(animateType, i3 - (top + i2), viewHolder.itemView.getTop());
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.Float, T] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator.AnimateType r6, int r7, int r8) {
        /*
            r5 = this;
            int[] r0 = com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator.a.f13492a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            com.oplus.aiunit.vision.nv0 r0 = r5.d
            r1 = 1
            com.oplus.aiunit.vision.smn r2 = r5.c
            if (r6 == r1) goto L_0x003c
            r3 = 2
            if (r6 == r3) goto L_0x0013
            goto L_0x0064
        L_0x0013:
            com.oplus.aiunit.vision.kv0<java.lang.Float> r6 = r0.d
            float r3 = r2.d
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r6.f6478a = r3
            float r6 = r2.d
            float r2 = (float) r7
            float r6 = r6 - r2
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            com.oplus.aiunit.vision.kv0<java.lang.Float> r2 = r0.d
            r2.b = r6
            r0.f7786a = r1
            T r6 = r2.b
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            int r8 = r8 + r7
            com.oplus.aiunit.vision.imn r7 = new com.oplus.aiunit.vision.imn
            r7.<init>(r6, r5, r8)
            r0.b = r7
            goto L_0x0064
        L_0x003c:
            com.oplus.aiunit.vision.kv0<java.lang.Float> r6 = r0.d
            float r3 = r2.d
            float r4 = (float) r7
            float r3 = r3 - r4
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r6.f6478a = r3
            float r6 = r2.d
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            com.oplus.aiunit.vision.kv0<java.lang.Float> r2 = r0.d
            r2.b = r6
            r0.f7786a = r1
            T r6 = r2.f6478a
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            int r8 = r8 + r7
            com.oplus.aiunit.vision.imn r7 = new com.oplus.aiunit.vision.imn
            r7.<init>(r6, r5, r8)
            r0.b = r7
        L_0x0064:
            android.view.View r5 = r5.b
            r6 = 0
            r5.setClickable(r6)
            boolean r6 = r0.f7786a
            r5.setClipToOutline(r6)
            android.view.ViewOutlineProvider r6 = r0.b
            r5.setOutlineProvider(r6)
            com.oplus.aiunit.vision.kv0<java.lang.Float> r6 = r0.c
            T r6 = r6.f6478a
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r5.setTranslationX(r6)
            com.oplus.aiunit.vision.kv0<java.lang.Float> r6 = r0.d
            T r6 = r6.f6478a
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r5.setTranslationY(r6)
            r5.invalidateOutline()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator.b(com.oplus.gallery.basebiz.uikit.animation.expandable.ViewHolderStateOperator$AnimateType, int, int):void");
    }

    public final void c() {
        View view = this.b;
        view.setVisibility(0);
        view.setAlpha(1.0f);
        view.setClickable(true);
        View view2 = this.f13491a.itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        smn smn = this.c;
        smn.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setClipToOutline(smn.f9998a);
        view2.setOutlineProvider(smn.b);
        view2.setTranslationX(smn.c);
        view2.setTranslationY(smn.d);
    }
}
