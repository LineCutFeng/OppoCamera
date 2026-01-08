package com.oplus.gallery.albumsetpage.shortcutedit.ui.animator;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.b66;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.animator.EditShortcutItemAnimator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditShortcutItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/ui/animator/EditShortcutItemAnimator;", "Landroidx/recyclerview/widget/SimpleItemAnimator;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditShortcutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutItemAnimator.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/animator/EditShortcutItemAnimator\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,524:1\n494#2,7:525\n1855#3,2:532\n1855#3,2:534\n1855#3,2:536\n1855#3,2:538\n*S KotlinDebug\n*F\n+ 1 EditShortcutItemAnimator.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/ui/animator/EditShortcutItemAnimator\n*L\n153#1:525,7\n475#1:532,2\n478#1:534,2\n481#1:536,2\n484#1:538,2\n*E\n"})
/* loaded from: classes8.dex */
public final class EditShortcutItemAnimator extends SimpleItemAnimator {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<a> f13437a = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<RecyclerView.ViewHolder> b = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<COUISpringAnimation> c = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<RecyclerView.ViewHolder> d = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<COUISpringAnimation, RecyclerView.ViewHolder> e = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<COUISpringAnimation> f = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<b> g = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<RecyclerView.ViewHolder> h = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<COUISpringAnimation> i = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<RecyclerView.ViewHolder> j = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<RecyclerView.ViewHolder> k = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<COUISpringAnimation> l = new CopyOnWriteArrayList<>();

    /* compiled from: EditShortcutItemAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f13438a;
        public final RecyclerView.ViewHolder b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this.f13438a = viewHolder;
            this.b = viewHolder2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13438a, aVar.f13438a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            RecyclerView.ViewHolder viewHolder = this.f13438a;
            if (viewHolder == null) {
                i = 0;
            } else {
                i = viewHolder.hashCode();
            }
            int i3 = i * 31;
            RecyclerView.ViewHolder viewHolder2 = this.b;
            if (viewHolder2 != null) {
                i2 = viewHolder2.hashCode();
            }
            return Integer.hashCode(this.f) + l65.a(this.e, l65.a(this.d, l65.a(this.c, (i3 + i2) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo(oldHolder=");
            sb.append(this.f13438a);
            sb.append(", newHolder=");
            sb.append(this.b);
            sb.append(", fromX=");
            sb.append(this.c);
            sb.append(", fromY=");
            sb.append(this.d);
            sb.append(", toX=");
            sb.append(this.e);
            sb.append(", toY=");
            return kj1.a(sb, this.f, ')');
        }
    }

    /* compiled from: EditShortcutItemAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f13439a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public b(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "holder");
            this.f13439a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13439a, bVar.f13439a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f13439a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(this.f13439a);
            sb.append(", fromX=");
            sb.append(this.b);
            sb.append(", fromY=");
            sb.append(this.c);
            sb.append(", toX=");
            sb.append(this.d);
            sb.append(", toY=");
            return kj1.a(sb, this.e, ')');
        }
    }

    /* compiled from: EditShortcutItemAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchFinishedWhenDone: animation is finished";
        }
    }

    public EditShortcutItemAnimator() {
        setSupportsChangeAnimations(false);
    }

    public final void a() {
        if (isRunning()) {
            for (COUISpringAnimation cOUISpringAnimation : this.f) {
                cOUISpringAnimation.cancel();
            }
            for (COUISpringAnimation cOUISpringAnimation2 : this.i) {
                cOUISpringAnimation2.cancel();
            }
            for (COUISpringAnimation cOUISpringAnimation3 : this.c) {
                cOUISpringAnimation3.cancel();
            }
            for (COUISpringAnimation cOUISpringAnimation4 : this.l) {
                cOUISpringAnimation4.cancel();
            }
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.setAlpha(0.0f);
        viewHolder.itemView.setScaleX(0.8f);
        viewHolder.itemView.setScaleY(0.8f);
        this.j.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "oldHolder");
        Intrinsics.checkNotNullParameter(viewHolder2, "newHolder");
        if (viewHolder == viewHolder2) {
            animateMove(viewHolder, i, i2, i3, i4);
            return true;
        }
        viewHolder2.itemView.setAlpha(0.0f);
        this.f13437a.add(new a(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        View view = viewHolder.itemView;
        view.setTranslationX(-((float) i5));
        view.setTranslationY(-((float) i6));
        view.setElevation(10.0f);
        this.g.add(new b(viewHolder, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.setElevation(0.0f);
        this.d.add(viewHolder);
        return true;
    }

    public final void b(COUISpringAnimation cOUISpringAnimation, RecyclerView.ViewHolder viewHolder) {
        boolean z;
        ConcurrentHashMap<COUISpringAnimation, RecyclerView.ViewHolder> concurrentHashMap = this.e;
        concurrentHashMap.remove(cOUISpringAnimation);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<COUISpringAnimation, RecyclerView.ViewHolder> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue() == viewHolder) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            viewHolder.itemView.setAlpha(1.0f);
            viewHolder.itemView.setScaleX(1.0f);
            viewHolder.itemView.setScaleY(1.0f);
            viewHolder.itemView.setElevation(0.0f);
            dispatchRemoveFinished(viewHolder);
            dispatchFinishedWhenDone();
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (!isRunning()) {
            kg8.c("EditShortcutItemAnimator", 3, c.INSTANCE);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        a();
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.g;
        int size = copyOnWriteArrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                b bVar = copyOnWriteArrayList.get(size);
                Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
                if (bVar.f13439a == viewHolder) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    dispatchMoveFinished(viewHolder);
                    copyOnWriteArrayList.remove(size);
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        if (this.d.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList2 = this.f13437a;
        int size2 = copyOnWriteArrayList2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                a aVar = copyOnWriteArrayList2.get(size2);
                Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
                a aVar2 = aVar;
                dispatchChangeFinished(aVar2.f13438a, true);
                dispatchChangeFinished(aVar2.b, false);
                copyOnWriteArrayList2.remove(size2);
                if (i2 < 0) {
                    break;
                }
                size2 = i2;
            }
        }
        if (this.j.remove(viewHolder)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            dispatchAddFinished(viewHolder);
        }
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        View view;
        CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList = this.d;
        for (int size = copyOnWriteArrayList.size() - 1; -1 < size; size--) {
            dispatchRemoveFinished(copyOnWriteArrayList.get(size));
            copyOnWriteArrayList.remove(size);
        }
        CopyOnWriteArrayList<b> copyOnWriteArrayList2 = this.g;
        for (int size2 = copyOnWriteArrayList2.size() - 1; -1 < size2; size2--) {
            b bVar = copyOnWriteArrayList2.get(size2);
            Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
            b bVar2 = bVar;
            View view2 = bVar2.f13439a.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            dispatchMoveFinished(bVar2.f13439a);
            copyOnWriteArrayList2.remove(size2);
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList3 = this.f13437a;
        for (int size3 = copyOnWriteArrayList3.size() - 1; -1 < size3; size3--) {
            a aVar = copyOnWriteArrayList3.get(size3);
            Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
            a aVar2 = aVar;
            RecyclerView.ViewHolder viewHolder = aVar2.f13438a;
            View view3 = null;
            if (viewHolder != null) {
                view = viewHolder.itemView;
            } else {
                view = null;
            }
            if (view != null) {
                view.setAlpha(0.0f);
            }
            dispatchChangeFinished(aVar2.f13438a, true);
            RecyclerView.ViewHolder viewHolder2 = aVar2.b;
            if (viewHolder2 != null) {
                view3 = viewHolder2.itemView;
            }
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            if (view3 != null) {
                view3.setScaleX(1.0f);
            }
            if (view3 != null) {
                view3.setScaleY(1.0f);
            }
            dispatchChangeFinished(viewHolder2, false);
            copyOnWriteArrayList3.remove(size3);
        }
        CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList4 = this.j;
        for (int size4 = copyOnWriteArrayList4.size() - 1; -1 < size4; size4--) {
            RecyclerView.ViewHolder viewHolder3 = copyOnWriteArrayList4.get(size4);
            viewHolder3.itemView.setAlpha(1.0f);
            viewHolder3.itemView.setScaleX(1.0f);
            viewHolder3.itemView.setScaleY(1.0f);
            dispatchAddFinished(viewHolder3);
            copyOnWriteArrayList4.remove(size4);
        }
        a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if ((!this.d.isEmpty()) || (!this.f.isEmpty()) || (!this.g.isEmpty()) || (!this.i.isEmpty()) || (!this.f13437a.isEmpty()) || (!this.c.isEmpty()) || (!this.j.isEmpty()) || (!this.l.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean z;
        CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList = this.d;
        Iterator<RecyclerView.ViewHolder> it = copyOnWriteArrayList.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            RecyclerView.ViewHolder next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            RecyclerView.ViewHolder viewHolder = next;
            viewHolder.setIsRecyclable(true);
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            dispatchRemoveStarting(viewHolder);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA, 0.0f);
            ConcurrentHashMap<COUISpringAnimation, RecyclerView.ViewHolder> concurrentHashMap = this.e;
            concurrentHashMap.put(cOUISpringAnimation, viewHolder);
            COUISpringForce spring = cOUISpringAnimation.getSpring();
            spring.setResponse(0.25f);
            spring.setBounce(0.0f);
            cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
            cOUISpringAnimation.setStartValue(1.0f);
            cOUISpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(view) { // from class: com.oplus.aiunit.vision.f66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f4007a;

                {
                    this.f4007a = r1;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    View view2 = this.f4007a;
                    Intrinsics.checkNotNullParameter(view2, "$itemView");
                    view2.setAlpha(f);
                }
            });
            cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view, viewHolder, cOUISpringAnimation, this) { // from class: com.oplus.aiunit.vision.g66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f4438a;
                public final /* synthetic */ EditShortcutItemAnimator b;
                public final /* synthetic */ COUISpringAnimation c;
                public final /* synthetic */ RecyclerView.ViewHolder d;

                {
                    this.f4438a = r1;
                    this.b = r4;
                    this.c = r3;
                    this.d = r2;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                    View view2 = this.f4438a;
                    Intrinsics.checkNotNullParameter(view2, "$itemView");
                    EditShortcutItemAnimator editShortcutItemAnimator = this.b;
                    Intrinsics.checkNotNullParameter(editShortcutItemAnimator, "this$0");
                    COUISpringAnimation cOUISpringAnimation2 = this.c;
                    Intrinsics.checkNotNullParameter(cOUISpringAnimation2, "$removeAlphaAnim");
                    RecyclerView.ViewHolder viewHolder2 = this.d;
                    Intrinsics.checkNotNullParameter(viewHolder2, "$holder");
                    view2.setAlpha(0.0f);
                    editShortcutItemAnimator.f.remove(cOUISpringAnimation2);
                    editShortcutItemAnimator.b(cOUISpringAnimation2, viewHolder2);
                }
            });
            cOUISpringAnimation.start();
            CopyOnWriteArrayList<COUISpringAnimation> copyOnWriteArrayList2 = this.f;
            copyOnWriteArrayList2.add(cOUISpringAnimation);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
            concurrentHashMap.put(cOUISpringAnimation2, viewHolder);
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setResponse(0.3f);
            cOUISpringForce.setBounce(0.0f);
            cOUISpringAnimation2.setSpring(cOUISpringForce);
            cOUISpringAnimation2.setMinimumVisibleChange(0.002f);
            cOUISpringAnimation2.setStartValue(1.0f);
            cOUISpringAnimation2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(view) { // from class: com.oplus.aiunit.vision.h66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f4934a;

                {
                    this.f4934a = r1;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    View view2 = this.f4934a;
                    Intrinsics.checkNotNullParameter(view2, "$itemView");
                    view2.setScaleX(f);
                    view2.setScaleY(f);
                }
            });
            cOUISpringAnimation2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view, viewHolder, cOUISpringAnimation2, this) { // from class: com.oplus.aiunit.vision.i66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f5368a;
                public final /* synthetic */ EditShortcutItemAnimator b;
                public final /* synthetic */ COUISpringAnimation c;
                public final /* synthetic */ RecyclerView.ViewHolder d;

                {
                    this.f5368a = r1;
                    this.b = r4;
                    this.c = r3;
                    this.d = r2;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                    View view2 = this.f5368a;
                    Intrinsics.checkNotNullParameter(view2, "$itemView");
                    EditShortcutItemAnimator editShortcutItemAnimator = this.b;
                    Intrinsics.checkNotNullParameter(editShortcutItemAnimator, "this$0");
                    COUISpringAnimation cOUISpringAnimation3 = this.c;
                    Intrinsics.checkNotNullParameter(cOUISpringAnimation3, "$removeScaleAnim");
                    RecyclerView.ViewHolder viewHolder2 = this.d;
                    Intrinsics.checkNotNullParameter(viewHolder2, "$holder");
                    view2.setScaleX(0.8f);
                    view2.setScaleY(0.8f);
                    editShortcutItemAnimator.f.remove(cOUISpringAnimation3);
                    editShortcutItemAnimator.b(cOUISpringAnimation3, viewHolder2);
                }
            });
            cOUISpringAnimation2.animateToFinalPosition(0.8f);
            copyOnWriteArrayList2.add(cOUISpringAnimation2);
        }
        copyOnWriteArrayList.clear();
        CopyOnWriteArrayList<b> copyOnWriteArrayList3 = this.g;
        Iterator<b> it2 = copyOnWriteArrayList3.iterator();
        while (it2.hasNext()) {
            b next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            b bVar = next2;
            RecyclerView.ViewHolder viewHolder2 = bVar.f13439a;
            View view2 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            this.h.add(viewHolder2);
            dispatchMoveStarting(viewHolder2);
            int i = bVar.d - bVar.b;
            int i2 = bVar.e - bVar.c;
            COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce2 = new COUISpringForce();
            cOUISpringForce2.setResponse(0.3f);
            cOUISpringForce2.setBounce(0.0f);
            cOUISpringAnimation3.setSpring(cOUISpringForce2);
            cOUISpringAnimation3.setMinimumVisibleChange(1.0f);
            cOUISpringAnimation3.setStartValue(0.0f);
            cOUISpringAnimation3.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(i, i2, view2) { // from class: com.oplus.aiunit.vision.z56

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f12847a;
                public final /* synthetic */ int b;
                public final /* synthetic */ View c;

                {
                    this.f12847a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    View view3 = this.c;
                    Intrinsics.checkNotNullParameter(view3, "$itemView");
                    float f3 = ((float) 1) - (f / 1000.0f);
                    view3.setTranslationX(-(((float) this.f12847a) * f3));
                    view3.setTranslationY(-(((float) this.b) * f3));
                }
            });
            cOUISpringAnimation3.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view2, viewHolder2, cOUISpringAnimation3, this) { // from class: com.oplus.aiunit.vision.a66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f1800a;
                public final /* synthetic */ EditShortcutItemAnimator b;
                public final /* synthetic */ RecyclerView.ViewHolder c;
                public final /* synthetic */ COUISpringAnimation d;

                {
                    this.f1800a = r1;
                    this.b = r4;
                    this.c = r2;
                    this.d = r3;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                    View view3 = this.f1800a;
                    Intrinsics.checkNotNullParameter(view3, "$itemView");
                    EditShortcutItemAnimator editShortcutItemAnimator = this.b;
                    Intrinsics.checkNotNullParameter(editShortcutItemAnimator, "this$0");
                    RecyclerView.ViewHolder viewHolder3 = this.c;
                    Intrinsics.checkNotNullParameter(viewHolder3, "$holder");
                    COUISpringAnimation cOUISpringAnimation4 = this.d;
                    Intrinsics.checkNotNullParameter(cOUISpringAnimation4, "$moveAnim");
                    view3.setTranslationX(0.0f);
                    view3.setTranslationY(0.0f);
                    view3.setElevation(0.0f);
                    editShortcutItemAnimator.dispatchMoveFinished(viewHolder3);
                    editShortcutItemAnimator.h.remove(viewHolder3);
                    editShortcutItemAnimator.i.remove(cOUISpringAnimation4);
                    editShortcutItemAnimator.dispatchFinishedWhenDone();
                }
            });
            cOUISpringAnimation3.animateToFinalPosition(1000.0f);
            this.i.add(cOUISpringAnimation3);
        }
        copyOnWriteArrayList3.clear();
        CopyOnWriteArrayList<a> copyOnWriteArrayList4 = this.f13437a;
        Iterator<a> it3 = copyOnWriteArrayList4.iterator();
        while (it3.hasNext()) {
            a next3 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            a aVar = next3;
            RecyclerView.ViewHolder viewHolder3 = aVar.f13438a;
            if (viewHolder3 != null) {
                View view3 = viewHolder3.itemView;
                Intrinsics.checkNotNullExpressionValue(view3, "itemView");
                RecyclerView.ViewHolder viewHolder4 = aVar.b;
                if (viewHolder4 != null) {
                    View view4 = viewHolder4.itemView;
                    Intrinsics.checkNotNullExpressionValue(view4, "itemView");
                    CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList5 = this.b;
                    copyOnWriteArrayList5.add(viewHolder3);
                    dispatchChangeStarting(viewHolder3, z);
                    copyOnWriteArrayList5.add(viewHolder4);
                    dispatchChangeStarting(viewHolder4, false);
                    b66 b66 = new COUIDynamicAnimation.OnAnimationUpdateListener(view4, view3) { // from class: com.oplus.aiunit.vision.b66

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ View f2227a;
                        public final /* synthetic */ View b;

                        {
                            this.f2227a = r1;
                            this.b = r2;
                        }

                        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                            View view5 = this.f2227a;
                            Intrinsics.checkNotNullParameter(view5, "$newItemView");
                            View view6 = this.b;
                            Intrinsics.checkNotNullParameter(view6, "$oldItemView");
                            float f3 = f / 1000.0f;
                            float f4 = (0.19999999f * f3) + 0.8f;
                            view5.setAlpha(f3);
                            view5.setScaleX(f4);
                            view5.setScaleY(f4);
                            view6.setAlpha(((float) 1) - f3);
                        }
                    };
                    COUISpringAnimation cOUISpringAnimation4 = new COUISpringAnimation(new FloatValueHolder());
                    COUISpringForce cOUISpringForce3 = new COUISpringForce();
                    cOUISpringForce3.setResponse(0.3f);
                    cOUISpringForce3.setBounce(0.0f);
                    cOUISpringAnimation4.setSpring(cOUISpringForce3);
                    cOUISpringAnimation4.setMinimumVisibleChange(1.0f);
                    cOUISpringAnimation4.setStartValue(0.0f);
                    cOUISpringAnimation4.addUpdateListener(b66);
                    cOUISpringAnimation4.animateToFinalPosition(1000.0f);
                    cOUISpringAnimation4.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view4, view3, this, viewHolder3, viewHolder4, cOUISpringAnimation4) { // from class: com.oplus.aiunit.vision.c66

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ View f2657a;
                        public final /* synthetic */ View b;
                        public final /* synthetic */ EditShortcutItemAnimator c;
                        public final /* synthetic */ RecyclerView.ViewHolder d;
                        public final /* synthetic */ RecyclerView.ViewHolder e;
                        public final /* synthetic */ COUISpringAnimation f;

                        {
                            this.f2657a = r1;
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                        }

                        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                            View view5 = this.f2657a;
                            Intrinsics.checkNotNullParameter(view5, "$newItemView");
                            View view6 = this.b;
                            Intrinsics.checkNotNullParameter(view6, "$oldItemView");
                            EditShortcutItemAnimator editShortcutItemAnimator = this.c;
                            Intrinsics.checkNotNullParameter(editShortcutItemAnimator, "this$0");
                            RecyclerView.ViewHolder viewHolder5 = this.d;
                            Intrinsics.checkNotNullParameter(viewHolder5, "$oldHolder");
                            RecyclerView.ViewHolder viewHolder6 = this.e;
                            Intrinsics.checkNotNullParameter(viewHolder6, "$newHolder");
                            COUISpringAnimation cOUISpringAnimation5 = this.f;
                            Intrinsics.checkNotNullParameter(cOUISpringAnimation5, "$changeAnim");
                            view5.setAlpha(1.0f);
                            view5.setScaleX(1.0f);
                            view5.setScaleY(1.0f);
                            view6.setAlpha(0.0f);
                            view6.setScaleX(1.0f);
                            view6.setScaleY(1.0f);
                            editShortcutItemAnimator.setSupportsChangeAnimations(false);
                            editShortcutItemAnimator.dispatchChangeFinished(viewHolder5, true);
                            CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList6 = editShortcutItemAnimator.b;
                            copyOnWriteArrayList6.remove(viewHolder5);
                            editShortcutItemAnimator.dispatchChangeFinished(viewHolder6, false);
                            copyOnWriteArrayList6.remove(viewHolder6);
                            editShortcutItemAnimator.c.remove(cOUISpringAnimation5);
                            editShortcutItemAnimator.dispatchFinishedWhenDone();
                        }
                    });
                    this.c.add(cOUISpringAnimation4);
                }
            }
            z = true;
        }
        copyOnWriteArrayList4.clear();
        CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList6 = this.j;
        Iterator<RecyclerView.ViewHolder> it4 = copyOnWriteArrayList6.iterator();
        while (it4.hasNext()) {
            RecyclerView.ViewHolder next4 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
            RecyclerView.ViewHolder viewHolder5 = next4;
            View view5 = viewHolder5.itemView;
            Intrinsics.checkNotNullExpressionValue(view5, "itemView");
            this.k.add(viewHolder5);
            dispatchAddStarting(viewHolder5);
            COUISpringAnimation cOUISpringAnimation5 = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce4 = new COUISpringForce();
            cOUISpringForce4.setResponse(0.3f);
            cOUISpringForce4.setBounce(0.0f);
            cOUISpringAnimation5.setSpring(cOUISpringForce4);
            cOUISpringAnimation5.setMinimumVisibleChange(1.0f);
            cOUISpringAnimation5.setStartValue(0.0f);
            cOUISpringAnimation5.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(view5) { // from class: com.oplus.aiunit.vision.d66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f3126a;

                {
                    this.f3126a = r1;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    View view6 = this.f3126a;
                    Intrinsics.checkNotNullParameter(view6, "$itemView");
                    float f3 = f / 1000.0f;
                    float f4 = (0.19999999f * f3) + 0.8f;
                    view6.setAlpha(f3);
                    view6.setScaleX(f4);
                    view6.setScaleY(f4);
                }
            });
            cOUISpringAnimation5.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view5, viewHolder5, cOUISpringAnimation5, this) { // from class: com.oplus.aiunit.vision.e66

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f3559a;
                public final /* synthetic */ EditShortcutItemAnimator b;
                public final /* synthetic */ RecyclerView.ViewHolder c;
                public final /* synthetic */ COUISpringAnimation d;

                {
                    this.f3559a = r1;
                    this.b = r4;
                    this.c = r2;
                    this.d = r3;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                    View view6 = this.f3559a;
                    Intrinsics.checkNotNullParameter(view6, "$itemView");
                    EditShortcutItemAnimator editShortcutItemAnimator = this.b;
                    Intrinsics.checkNotNullParameter(editShortcutItemAnimator, "this$0");
                    RecyclerView.ViewHolder viewHolder6 = this.c;
                    Intrinsics.checkNotNullParameter(viewHolder6, "$holder");
                    COUISpringAnimation cOUISpringAnimation6 = this.d;
                    Intrinsics.checkNotNullParameter(cOUISpringAnimation6, "$addAnim");
                    view6.setAlpha(1.0f);
                    view6.setScaleX(1.0f);
                    view6.setScaleY(1.0f);
                    editShortcutItemAnimator.dispatchAddFinished(viewHolder6);
                    editShortcutItemAnimator.k.remove(viewHolder6);
                    editShortcutItemAnimator.l.remove(cOUISpringAnimation6);
                    editShortcutItemAnimator.dispatchFinishedWhenDone();
                }
            });
            cOUISpringAnimation5.animateToFinalPosition(1000.0f);
            this.l.add(cOUISpringAnimation5);
        }
        copyOnWriteArrayList6.clear();
    }
}
