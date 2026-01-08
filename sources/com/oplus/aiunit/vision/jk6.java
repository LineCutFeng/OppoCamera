package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.animation.PathInterpolator;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class jk6 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5928a;
    public Function1<? super Float, Unit> b;
    public final PathInterpolator c;
    public final PathInterpolator d;
    public final hk6 e;
    public final xx0<Rect> f;
    public xx0<Rect> g;
    public a h = a.INIT;

    /* compiled from: EditorImageTransitionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a INIT = new a("INIT", 0);
        public static final a ENTER_RUNNING = new a("ENTER_RUNNING", 1);
        public static final a ENTER_FINISHED = new a("ENTER_FINISHED", 2);
        public static final a EXIT_RUNNING = new a("EXIT_RUNNING", 3);
        public static final a EXIT_FINISHED = new a("EXIT_FINISHED", 4);

        private static final /* synthetic */ a[] $values() {
            return new a[]{INIT, ENTER_RUNNING, ENTER_FINISHED, EXIT_RUNNING, EXIT_FINISHED};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x015f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jk6(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r47, com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView r48, android.graphics.Rect r49, android.graphics.Rect r50, android.util.Size r51, boolean r52) {
        /*
        // Method dump skipped, instructions count: 388
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jk6.<init>(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView, android.graphics.Rect, android.graphics.Rect, android.util.Size, boolean):void");
    }

    public final void a(Rect rect, Rect rect2) {
        long j;
        PathInterpolator pathInterpolator;
        Intrinsics.checkNotNullParameter(rect, "startRect");
        Intrinsics.checkNotNullParameter(rect2, "endRect");
        boolean z = this.f5928a;
        if (z) {
            j = 420;
        } else {
            j = 333;
        }
        if (z) {
            pathInterpolator = this.d;
        } else {
            pathInterpolator = this.c;
        }
        this.g = new xx0<>(j, 0, new Rect[]{rect, rect2}, null, pathInterpolator, null, null, 0.0f, 0.0f, 0, 1000);
    }
}
