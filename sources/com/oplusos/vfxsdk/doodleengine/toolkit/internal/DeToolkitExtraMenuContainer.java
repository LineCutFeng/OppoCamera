package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.aiunit.vision.eha;
import com.oplus.channel.client.utils.Constants;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitExtraMenuContainer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitExtraMenuContainer.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¨\u0006\u000e"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitExtraMenuContainer;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "Lkotlin/Function1;", "", "", Constants.METHOD_CALLBACK, "setFingerStateChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class DeToolkitExtraMenuContainer extends LinearLayout implements View.OnClickListener {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final COUISwitch f16281a;
    public Function1<? super Boolean, Unit> b;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitExtraMenuContainer(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i = R$id.de_toolkit_menu_use_finger;
        if (num != null && num.intValue() == i) {
            COUISwitch cOUISwitch = this.f16281a;
            if (cOUISwitch != null) {
                cOUISwitch.toggle();
                return;
            }
            return;
        }
        int i2 = R$id.de_toolkit_menu_stylus_setting;
        if (num != null && num.intValue() == i2) {
            eha.d(getContext());
        }
    }

    public final void setFingerStateChangedListener(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.b = function1;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitExtraMenuContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.de_toolkit_layout_pop_stylus, this);
        findViewById(R$id.de_toolkit_menu_use_finger).setOnClickListener(this);
        findViewById(R$id.de_toolkit_menu_stylus_setting).setOnClickListener(this);
        COUISwitch cOUISwitch = (COUISwitch) findViewById(R$id.de_toolkit_menu_use_finger_state);
        this.f16281a = cOUISwitch;
        if (cOUISwitch != null) {
            cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.w75
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i = DeToolkitExtraMenuContainer.c;
                    DeToolkitExtraMenuContainer deToolkitExtraMenuContainer = DeToolkitExtraMenuContainer.this;
                    Intrinsics.checkNotNullParameter(deToolkitExtraMenuContainer, "this$0");
                    Function1<? super Boolean, Unit> function1 = deToolkitExtraMenuContainer.b;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(z));
                    }
                }
            });
        }
    }
}
