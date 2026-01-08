package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.uln;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumLoadViewDataBinding.kt */
/* loaded from: classes8.dex */
public abstract class ch0<TViewData extends uln> extends bob<TViewData> {
    public final ina f;

    /* compiled from: AlbumLoadViewDataBinding.kt */
    /* JADX WARN: Incorrect field signature: TTViewData; */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ WeakReference<View> $refContentView;
        final /* synthetic */ ax1 $thumbnailTask;
        final /* synthetic */ uln $viewData;
        final /* synthetic */ ch0<TViewData> this$0;

        /* compiled from: AlbumLoadViewDataBinding.kt */
        /* renamed from: com.oplus.aiunit.vision.ch0$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0133a extends Lambda implements Function0<String> {
            final /* synthetic */ String $curId;
            final /* synthetic */ String $lastId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0133a(String str, String str2) {
                super(0);
                this.$curId = str;
                this.$lastId = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[processThumbnailLoaded] curId:" + this.$curId + ", lastId:" + this.$lastId;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TViewData tviewdata, WeakReference<View> weakReference, ch0<TViewData> ch0, ax1 ax1) {
            super(1);
            this.$viewData = tviewdata;
            this.$refContentView = weakReference;
            this.this$0 = ch0;
            this.$thumbnailTask = ax1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            String id = this.$viewData.getId();
            View view = this.$refContentView.get();
            String str = null;
            Object tag = view != null ? view.getTag() : null;
            uln uln = tag instanceof uln ? (uln) tag : null;
            if (uln != null) {
                str = uln.getId();
            }
            kg8.c(this.this$0.d(), 5, new C0133a(id, str));
            if (Intrinsics.areEqual(id, str)) {
                this.this$0.r(this.$thumbnailTask.f);
                ch0<TViewData> ch0 = this.this$0;
                ch0.t(ch0.q(drawable, this.$viewData));
                this.this$0.u(this.$viewData);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ch0(Context context, ina ina) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = ina;
    }

    public Drawable q(Drawable drawable, TViewData tviewdata) {
        Intrinsics.checkNotNullParameter(tviewdata, "viewData");
        return drawable;
    }

    public void s(ax1 ax1, TViewData tviewdata, View view) {
        Intrinsics.checkNotNullParameter(ax1, "thumbnailTask");
        Intrinsics.checkNotNullParameter(tviewdata, "viewData");
        Intrinsics.checkNotNullParameter(view, "contentView");
        ax1.e = new a(tviewdata, new WeakReference(view), this, ax1);
    }

    public abstract void t(Drawable drawable);

    public void r(Bitmap bitmap) {
    }

    public void u(uln uln) {
    }
}
