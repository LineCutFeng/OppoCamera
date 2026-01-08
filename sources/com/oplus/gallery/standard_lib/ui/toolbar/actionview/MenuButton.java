package com.oplus.gallery.standard_lib.ui.toolbar.actionview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import com.baidu.mapauto.auth.net.a;
import com.coui.appcompat.button.COUIButton;
import com.support.appcompat.R$color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuButton.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0013R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/actionview/MenuButton;", "Lcom/coui/appcompat/button/COUIButton;", "", "value", a.b, "I", "getSlidingState", "()I", "setSlidingState", "(I)V", "slidingState", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ResourceType"})
/* loaded from: classes10.dex */
public class MenuButton extends COUIButton {

    /* renamed from: a  reason: collision with root package name */
    public int f15563a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuButton(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
    }

    public final int getSlidingState() {
        return this.f15563a;
    }

    public final void setSlidingState(int i) {
        this.f15563a = i;
        if (i == 0) {
            setDrawableColor(17170445);
            setTextColor(getContext().getColor(R$color.coui_color_primary_text_blue));
            return;
        }
        setDrawableColor(getContext().getColor(com.oplus.gallery.foundation.ui.R$color.common_toolbar_item_button_background_color));
        setTextColor(getContext().getColor(com.oplus.gallery.foundation.ui.R$color.common_custom_LoadingViewDefaultColor));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
    }
}
