package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.addon.screenshot.OplusLongshotView;
import com.heytap.addon.screenshot.OplusLongshotViewInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusLongShotCustomControllerWrapper.kt */
/* loaded from: classes6.dex */
public final class ohe {

    /* renamed from: a  reason: collision with root package name */
    public final a f8057a;
    public final Lazy b = LazyKt.lazy(new phe(this, "GLView"));

    /* compiled from: OplusLongShotCustomControllerWrapper.kt */
    /* loaded from: classes6.dex */
    public interface a {
    }

    /* compiled from: OplusLongShotCustomControllerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final OplusLongshotViewInfo f8058a;

        public b(OplusLongshotViewInfo oplusLongshotViewInfo) {
            this.f8058a = oplusLongshotViewInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.areEqual(this.f8058a, ((b) obj).f8058a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            OplusLongshotViewInfo oplusLongshotViewInfo = this.f8058a;
            if (oplusLongshotViewInfo == null) {
                return 0;
            }
            return oplusLongshotViewInfo.hashCode();
        }

        public final String toString() {
            return "OplusLongShotViewInfoWrapper(info=" + this.f8058a + ')';
        }
    }

    /* compiled from: OplusLongShotCustomControllerWrapper.kt */
    /* loaded from: classes6.dex */
    public final class c implements OplusLongshotView {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final boolean canLongScroll() {
            ohe.this.f8057a.getClass();
            return true;
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final int computeLongScrollExtent() {
            return ((hg8) ohe.this.f8057a).p();
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final int computeLongScrollOffset() {
            ohe.this.f8057a.getClass();
            return 0;
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final int computeLongScrollRange() {
            return ((hg8) ohe.this.f8057a).p();
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final boolean findViewsLongshotInfo(OplusLongshotViewInfo oplusLongshotViewInfo) {
            return ((hg8) ohe.this.f8057a).f(new b(oplusLongshotViewInfo));
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final Context getContext() {
            return ((hg8) ohe.this.f8057a).e;
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotViewBase
        public final boolean isLongshotVisibleToUser() {
            if (((hg8) ohe.this.f8057a).r() == 0) {
                return true;
            }
            return false;
        }

        @Override // com.heytap.addon.screenshot.OplusLongshotView
        public final boolean pointInView(float f, float f2, float f3) {
            ohe.this.f8057a.getClass();
            return true;
        }
    }

    public ohe(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "glView");
        Intrinsics.checkNotNullParameter("GLView", "source");
        this.f8057a = aVar;
    }
}
