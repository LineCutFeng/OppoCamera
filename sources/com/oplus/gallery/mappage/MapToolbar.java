package com.oplus.gallery.mappage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapToolbar.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/mappage/MapToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getBackButton", "()Landroid/widget/ImageView;", "backButton", "b", "getLocationButton", "locationButton", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mappage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MapToolbar extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14259a;
    public final Lazy b;

    /* compiled from: MapToolbar.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ MapToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapToolbar mapToolbar) {
            super(0);
            this.this$0 = mapToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.backIcon);
        }
    }

    /* compiled from: MapToolbar.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ImageView> {
        final /* synthetic */ MapToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapToolbar mapToolbar) {
            super(0);
            this.this$0 = mapToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.locationIcon);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapToolbar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ImageView getBackButton() {
        Object value = this.f14259a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView getLocationButton() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MapToolbar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14259a = LazyKt.lazy(new a(this));
        this.b = LazyKt.lazy(new b(this));
        View.inflate(context, R$layout.layout_map_toolbar, this);
    }
}
