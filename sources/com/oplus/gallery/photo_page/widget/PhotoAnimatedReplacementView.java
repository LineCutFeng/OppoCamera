package com.oplus.gallery.photo_page.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.k6f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6f;
import com.oplus.aiunit.vision.m6f;
import com.oplus.aiunit.vision.q7a;
import com.oplus.aiunit.vision.qmf;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.photo_page.ui.anim.PhotoRenderAlphaSpringAnimation;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoAnimatedReplacementView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002)*R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@BX\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u0013\u0010\"\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8BX\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8BX\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006+"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/q7a;", "", "c", "Z", "getShouldUseRenderThread", "()Z", "setShouldUseRenderThread", "(Z)V", "shouldUseRenderThread", "d", "Lkotlin/Lazy;", "getCouldEnableRenderSpring", "couldEnableRenderSpring", "Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView$ShowDirection;", "e", "Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView$ShowDirection;", "getShowDirection", "()Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView$ShowDirection;", "showDirection", "Lcom/oplus/aiunit/vision/k6f;", "value", "f", "Lcom/oplus/aiunit/vision/k6f;", "setHideAnimation", "(Lcom/oplus/aiunit/vision/k6f;)V", "hideAnimation", "h", "setShowAnimation", "showAnimation", "Landroid/view/View;", "getCurrentContent", "()Landroid/view/View;", "currentContent", "", "getOldestIndex", "()I", "oldestIndex", "getIndexToAddContent", "indexToAddContent", com.baidu.mapauto.auth.net.a.b, "ShowDirection", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoAnimatedReplacementView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoAnimatedReplacementView.kt\ncom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,314:1\n316#2,7:315\n179#2,2:322\n48#3:324\n48#3:325\n*S KotlinDebug\n*F\n+ 1 PhotoAnimatedReplacementView.kt\ncom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView\n*L\n77#1:315,7\n78#1:322,2\n85#1:324\n95#1:325\n*E\n"})
/* loaded from: classes8.dex */
public class PhotoAnimatedReplacementView extends FrameLayout implements q7a {
    public static final a i = new a(0.3f);

    /* renamed from: a  reason: collision with root package name */
    public final a f14652a;
    public final a b;
    public boolean c;
    public final Lazy d;
    public final ShowDirection e;
    public k6f f;
    public View g;
    public k6f h;

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView$ShowDirection;", "", "(Ljava/lang/String;I)V", "SHOW_AT_TOP", "SHOW_AT_BOTTOM", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ShowDirection extends Enum<ShowDirection> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ShowDirection[] $VALUES;
        public static final ShowDirection SHOW_AT_TOP = new ShowDirection("SHOW_AT_TOP", 0);
        public static final ShowDirection SHOW_AT_BOTTOM = new ShowDirection("SHOW_AT_BOTTOM", 1);

        private static final /* synthetic */ ShowDirection[] $values() {
            return new ShowDirection[]{SHOW_AT_TOP, SHOW_AT_BOTTOM};
        }

        static {
            ShowDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ShowDirection(String str, int i) {
        }

        public static EnumEntries<ShowDirection> getEntries() {
            return $ENTRIES;
        }

        public static ShowDirection valueOf(String str) {
            return (ShowDirection) Enum.valueOf(ShowDirection.class, str);
        }

        public static ShowDirection[] values() {
            return (ShowDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f14653a = 0.0f;
        public final float b;

        public a(float f) {
            this.b = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f14653a, aVar.f14653a) == 0 && Float.compare(this.b, aVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.b) + (Float.hashCode(this.f14653a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnimationParam(bounce=");
            sb.append(this.f14653a);
            sb.append(", response=");
            return tue.b(sb, this.b, ')');
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14654a;

        static {
            int[] iArr = new int[ShowDirection.values().length];
            try {
                iArr[ShowDirection.SHOW_AT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShowDirection.SHOW_AT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14654a = iArr;
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(h01.a());
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createAlphaSpringAnimation] WRONG! render spring is not supported! anim will keep in main thread, check your code plz.";
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $child;
        final /* synthetic */ Function0<Unit> $onContentShown;
        final /* synthetic */ float $showAlphaValue;
        final /* synthetic */ PhotoAnimatedReplacementView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoAnimatedReplacementView photoAnimatedReplacementView, View view, float f, Function0<Unit> function0) {
            super(0);
            this.this$0 = photoAnimatedReplacementView;
            this.$child = view;
            this.$showAlphaValue = f;
            this.$onContentShown = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoAnimatedReplacementView photoAnimatedReplacementView = this.this$0;
            photoAnimatedReplacementView.h(this.$child, photoAnimatedReplacementView.f14652a, this.$showAlphaValue, this.$onContentShown);
        }
    }

    /* compiled from: PhotoAnimatedReplacementView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0<Unit> $onEnd;
        final /* synthetic */ PhotoAnimatedReplacementView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoAnimatedReplacementView photoAnimatedReplacementView, Function0<Unit> function0) {
            super(1);
            this.this$0 = photoAnimatedReplacementView;
            this.$onEnd = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.setShowAnimation(null);
            Function0<Unit> function0 = this.$onEnd;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoAnimatedReplacementView(Context context) {
        this(context, null, 0, 30);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void f(PhotoAnimatedReplacementView photoAnimatedReplacementView, View view, a aVar, Function0 function0, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            aVar = photoAnimatedReplacementView.b;
        }
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        photoAnimatedReplacementView.getClass();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "param");
        k6f e2 = photoAnimatedReplacementView.e(view);
        photoAnimatedReplacementView.setHideAnimation(e2);
        photoAnimatedReplacementView.g = view;
        k6f.c(e2, aVar.f14653a, aVar.b, null, new a(photoAnimatedReplacementView, z, view, function0), null, 20);
    }

    private final boolean getCouldEnableRenderSpring() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    private final int getIndexToAddContent() {
        int i2 = b.f14654a[getShowDirection().ordinal()];
        boolean z = true;
        if (i2 == 1) {
            return -1;
        }
        if (i2 == 2) {
            if (getChildCount() != 0) {
                z = false;
            }
            if (z) {
                return -1;
            }
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* access modifiers changed from: private */
    public final int getOldestIndex() {
        int i2 = b.f14654a[getShowDirection().ordinal()];
        boolean z = true;
        if (i2 == 1) {
            if (getChildCount() != 0) {
                z = false;
            }
            if (z) {
                return -1;
            }
            return 0;
        } else if (i2 == 2) {
            return getChildCount() - 1;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: private */
    public final void setHideAnimation(k6f k6f) {
        k6f k6f2;
        k6f k6f3 = this.f;
        boolean z = false;
        if (k6f3 != null && k6f3.d()) {
            z = true;
        }
        if (z && (k6f2 = this.f) != null) {
            k6f2.a();
        }
        this.f = k6f;
    }

    /* access modifiers changed from: private */
    public final void setShowAnimation(k6f k6f) {
        k6f k6f2;
        k6f k6f3 = this.h;
        boolean z = false;
        if (k6f3 != null && k6f3.d()) {
            z = true;
        }
        if (z && (k6f2 = this.h) != null) {
            k6f2.a();
        }
        this.h = k6f;
    }

    @Override // com.oplus.aiunit.vision.q7a
    public final void a(Function0 function0, boolean z) {
        if (z) {
            View currentContent = getCurrentContent();
            if (currentContent != null) {
                f(this, currentContent, null, function0, 3);
            } else if (function0 != null) {
                function0.invoke();
            }
        } else {
            View currentContent2 = getCurrentContent();
            if (currentContent2 != null) {
                super.removeView(currentContent2);
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final k6f e(View view) {
        if (this.c && getCouldEnableRenderSpring()) {
            return new PhotoRenderAlphaSpringAnimation(view);
        }
        if (!this.c) {
            return new qmf(view);
        }
        kg8.s("AnimatedReplacementView", 3, null, d.INSTANCE, 4);
        return new qmf(view);
    }

    public final void g(View view, boolean z, float f2, Function0<Unit> function0, long j) {
        Intrinsics.checkNotNullParameter(view, "child");
        if (Intrinsics.areEqual(view, this.g)) {
            setShowAnimation(null);
            setHideAnimation(null);
            super.removeAllViews();
        } else {
            View currentContent = getCurrentContent();
            if (currentContent != null) {
                f(this, currentContent, this.b, null, 6);
            }
        }
        view.setAlpha(0.0f);
        while (true) {
            boolean z2 = true;
            if (getChildCount() + 1 <= 2) {
                break;
            }
            int childCount = getChildCount();
            int oldestIndex = getOldestIndex();
            if (oldestIndex < 0 || oldestIndex >= childCount) {
                z2 = false;
            }
            if (!z2) {
                kg8.s("AnimatedReplacementView", 3, null, new m6f(this), 4);
                break;
            }
            super.removeViewAt(getOldestIndex());
        }
        super.addView(view, getIndexToAddContent());
        e eVar = new e(this, view, f2, function0);
        if (j <= 0) {
            eVar.invoke();
        } else {
            postDelayed(new l6f(0, eVar), j);
        }
    }

    public final View getCurrentContent() {
        int i2 = b.f14654a[getShowDirection().ordinal()];
        View view = null;
        if (i2 == 1) {
            for (View view2 : ViewGroupKt.getChildren(this)) {
                if (!Intrinsics.areEqual(view2, this.g)) {
                    view = view2;
                }
            }
            return view;
        } else if (i2 == 2) {
            Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View next = it.next();
                if (!Intrinsics.areEqual(next, this.g)) {
                    view = next;
                    break;
                }
            }
            return view;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean getShouldUseRenderThread() {
        return this.c;
    }

    public ShowDirection getShowDirection() {
        return this.e;
    }

    public final void h(View view, a aVar, float f2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "param");
        k6f e2 = e(view);
        setShowAnimation(e2);
        k6f.h(e2, aVar.f14653a, aVar.b, null, new f(this, function0), null, f2, 20);
    }

    public final void setShouldUseRenderThread(boolean z) {
        this.c = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoAnimatedReplacementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoAnimatedReplacementView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 24);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PhotoAnimatedReplacementView(android.content.Context r9, android.util.AttributeSet r10, int r11, int r12) {
        /*
            r8 = this;
            r0 = r12 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r4 = r1
            goto L_0x0008
        L_0x0007:
            r4 = r10
        L_0x0008:
            r10 = r12 & 4
            if (r10 == 0) goto L_0x000d
            r11 = 0
        L_0x000d:
            r5 = r11
            r10 = r12 & 8
            com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView$a r11 = com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView.i
            if (r10 == 0) goto L_0x0016
            r6 = r11
            goto L_0x0017
        L_0x0016:
            r6 = r1
        L_0x0017:
            r10 = r12 & 16
            if (r10 == 0) goto L_0x001d
            r7 = r11
            goto L_0x001e
        L_0x001d:
            r7 = r1
        L_0x001e:
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoAnimatedReplacementView(Context context, AttributeSet attributeSet, int i2, a aVar, a aVar2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "showAnimationParam");
        Intrinsics.checkNotNullParameter(aVar2, "hideAnimationParam");
        this.f14652a = aVar;
        this.b = aVar2;
        this.d = LazyKt.lazy(c.INSTANCE);
        this.e = ShowDirection.SHOW_AT_BOTTOM;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
    }
}
