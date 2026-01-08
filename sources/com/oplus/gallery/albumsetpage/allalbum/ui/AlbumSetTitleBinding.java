package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.albumsetpage.R$id;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetTitleBinding.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetTitleBinding;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumSetTitleBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetTitleBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetTitleBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,126:1\n147#2,8:127\n147#2,8:135\n147#2,8:143\n262#2,2:151\n262#2,2:153\n262#2,2:155\n*S KotlinDebug\n*F\n+ 1 AlbumSetTitleBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetTitleBinding\n*L\n77#1:127,8\n81#1:135,8\n90#1:143,8\n95#1:151,2\n101#1:153,2\n105#1:155,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumSetTitleBinding implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f13315a;
    public TextView b;
    public ImageView c;
    public Function1<? super Boolean, String> d = a.INSTANCE;

    /* compiled from: AlbumSetTitleBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1 {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Void invoke(boolean z) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Boolean) obj).booleanValue());
        }
    }

    public AlbumSetTitleBinding(Lifecycle lifecycle, View view) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (view != null) {
            lifecycle.addObserver(this);
            this.f13315a = (ViewGroup) view.findViewById(R$id.llTitle);
            this.b = (TextView) view.findViewById(R$id.tvTitle);
            this.c = (ImageView) view.findViewById(R$id.ivTitleArrow);
        }
    }

    public final void b(boolean z) {
        float f;
        if (z) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setRotation(f);
            imageView.setContentDescription(this.d.invoke(Boolean.valueOf(z)));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        super.onDestroy(lifecycleOwner);
        this.f13315a = null;
        this.b = null;
        this.c = null;
    }
}
