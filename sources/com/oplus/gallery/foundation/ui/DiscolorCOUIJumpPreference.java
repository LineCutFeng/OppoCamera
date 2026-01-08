package com.oplus.gallery.foundation.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.support.appcompat.R$attr;
import com.support.preference.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiscolorCOUIJumpPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ui/DiscolorCOUIJumpPreference;", "Lcom/coui/appcompat/preference/COUIJumpPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DiscolorCOUIJumpPreference extends COUIJumpPreference {

    /* renamed from: a  reason: collision with root package name */
    public final int f13992a;
    public final int b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DiscolorCOUIJumpPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Context context2 = getContext();
        int i = R$attr.couiColorSecondNeutral;
        this.f13992a = COUIContextUtil.getAttrColor(context2, i);
        this.b = COUIContextUtil.getAttrColor(getContext(), i);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View view;
        TextView textView;
        View view2;
        super.onBindViewHolder(preferenceViewHolder);
        TextView textView2 = null;
        if (preferenceViewHolder != null) {
            view = preferenceViewHolder.findViewById(16908304);
        } else {
            view = null;
        }
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setTextColor(this.f13992a);
        }
        if (preferenceViewHolder != null) {
            view2 = preferenceViewHolder.findViewById(R$id.assignment);
        } else {
            view2 = null;
        }
        if (view2 instanceof TextView) {
            textView2 = (TextView) view2;
        }
        if (textView2 != null) {
            textView2.setTextColor(this.b);
        }
    }
}
