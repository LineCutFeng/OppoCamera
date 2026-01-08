package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.aiunit.vision.gjh;
import com.oplus.aiunit.vision.hjh;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SupportPopupAlignCardView.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/SupportPopupAlignCardView;", "Lcom/coui/appcompat/cardview/COUICardView;", "Lcom/oplus/aiunit/vision/gjh;", "", "getType", "getBarrierDirection", "Landroid/graphics/Rect;", "getDisplayFrame", "getOutsets", "", "enable", "", "setPopupMenuRuleEnabled", "getPopupMenuRuleEnabled", "offsetX", "setOffsetX", "Lcom/oplus/aiunit/vision/hjh;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getPopupMenuConfigRuleImpl", "()Lcom/oplus/aiunit/vision/hjh;", "popupMenuConfigRuleImpl", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SupportPopupAlignCardView extends COUICardView implements gjh {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13525a;

    /* compiled from: SupportPopupAlignCardView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<hjh> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SupportPopupAlignCardView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SupportPopupAlignCardView supportPopupAlignCardView, Context context) {
            super(0);
            this.this$0 = supportPopupAlignCardView;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hjh invoke() {
            return new hjh(this.this$0, this.$context);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SupportPopupAlignCardView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final hjh getPopupMenuConfigRuleImpl() {
        return (hjh) this.f13525a.getValue();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        return getPopupMenuConfigRuleImpl().getBarrierDirection();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getDisplayFrame() {
        return getPopupMenuConfigRuleImpl().getDisplayFrame();
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getOutsets() {
        return getPopupMenuConfigRuleImpl().c;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return getPopupMenuConfigRuleImpl().d;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        getPopupMenuConfigRuleImpl().getClass();
        return 2;
    }

    @Override // com.oplus.aiunit.vision.gjh
    public void setOffsetX(int i) {
        getPopupMenuConfigRuleImpl().e = i;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        getPopupMenuConfigRuleImpl().d = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SupportPopupAlignCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SupportPopupAlignCardView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SupportPopupAlignCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13525a = LazyKt.lazy(new a(this, context));
    }
}
