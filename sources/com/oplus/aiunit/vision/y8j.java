package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeBoxAlbumModel.kt */
/* loaded from: classes9.dex */
public final class y8j<Data> extends com.oplus.gallery.framework.abilities.data.model.a<Data> {

    /* renamed from: a  reason: collision with root package name */
    public final a f12453a = new a(this);

    /* compiled from: SafeBoxAlbumModel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ y8j<Data> b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y8j<Data> y8j) {
            super(null);
            this.b = y8j;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            com.oplus.gallery.framework.abilities.data.model.a.notifyContentChanged$default(this.b, null, 1, null);
        }
    }

    public y8j() {
        super(null, 1, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Object obj;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        if (isEmptyListeners()) {
            try {
                Result.Companion companion = Result.Companion;
                kg8.e("SafeBoxAlbumModel", "registerContentObserver", null);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                et4.a(context, i9j.f5405a, false, this.f12453a);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kk.c("registerContentObserver exception : ", r2, "SafeBoxAlbumModel", null);
            }
        }
        super.registerContentChangedListener(o9e);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Object obj;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners()) {
            try {
                Result.Companion companion = Result.Companion;
                kg8.e("SafeBoxAlbumModel", "unregisterContentObserver", null);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                et4.b(context, this.f12453a);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kk.c("unregisterContentObserver exception : ", r2, "SafeBoxAlbumModel", null);
            }
        }
    }
}
