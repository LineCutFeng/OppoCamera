package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotCoverAnimManager.kt */
@ExperimentalUnsignedTypes
/* loaded from: classes8.dex */
public final class do2 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<MotionEvent, Unit> f3354a;
    public final ImageView b;
    public final Function2<Integer, Integer, Rect> c;
    public boolean d;
    public boolean e;

    /* compiled from: CShotCoverAnimManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stopPresent] error state, anim has not started yet";
        }
    }

    /* compiled from: CShotCoverAnimManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stopPresent] finish present cover mask";
        }
    }

    public do2(jn2 jn2, ImageView imageView, kn2 kn2) {
        Intrinsics.checkNotNullParameter(jn2, "onCoverTouchEvent");
        Intrinsics.checkNotNullParameter(imageView, "coverMaskImageView");
        Intrinsics.checkNotNullParameter(kn2, "onGetTargetPresentationRect");
        this.f3354a = jn2;
        this.b = imageView;
        this.c = kn2;
        imageView.setOnTouchListener(new zpl(this, 1));
    }

    @MainThread
    public final void a() {
        if (!this.d) {
            kg8.u("CShotEnterCoverMaskAnimManager", null, a.INSTANCE, 2);
        }
        this.b.setVisibility(8);
        this.e = true;
        kg8.i("CShotEnterCoverMaskAnimManager", b.INSTANCE, 2);
    }
}
