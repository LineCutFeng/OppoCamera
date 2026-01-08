package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkPermissionAlertInterceptor.kt */
/* loaded from: classes10.dex */
public final class uid<T> extends um1<T> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(new tid(this));

    /* compiled from: NetworkPermissionAlertInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements y2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ uid<T> f10824a;

        public a(uid<T> uid) {
            this.f10824a = uid;
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void dismiss() {
            ((er4) this.f10824a.f.getValue()).b();
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final void show() {
            ((er4) this.f10824a.f.getValue()).k();
        }

        @Override // com.oplus.aiunit.vision.y2a
        public final int type() {
            return -1;
        }
    }

    public uid(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.e = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<T> vn0) {
        return !vid.d();
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return new a(this);
    }
}
