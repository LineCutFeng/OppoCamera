package com.oplus.gallery.standard_lib.ui.toolbar.actionview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuCheckButton.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0013R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/actionview/MenuCheckButton;", "Lcom/oplus/gallery/standard_lib/ui/toolbar/actionview/MenuButton;", "", "value", "b", "I", "getState", "()I", "setState", "(I)V", "state", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ResourceType"})
/* loaded from: classes10.dex */
public final class MenuCheckButton extends MenuButton {
    public int b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCheckButton(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
    }

    public final int getState() {
        return this.b;
    }

    public final void setState(int i) {
        this.b = i;
        if (i == 0) {
            setText(R$string.common_select_all);
        } else {
            setText(R$string.common_select_none);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCheckButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCheckButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
    }
}
