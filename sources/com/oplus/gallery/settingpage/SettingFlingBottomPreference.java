package com.oplus.gallery.settingpage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.oplus.aiunit.vision.iy7;
import com.oplus.aiunit.vision.nm2;
import com.oplus.aiunit.vision.ps7;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingFlingBottomPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingFlingBottomPreference;", "Landroidx/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingFlingBottomPreference extends Preference {
    public SettingFlingBottomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutResource(R$layout.setting_about_preference_bottom_filing_info);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View view;
        TextView textView;
        super.onBindViewHolder(preferenceViewHolder);
        if (preferenceViewHolder != null) {
            view = preferenceViewHolder.findViewById(R$id.txt_filing_info);
        } else {
            view = null;
        }
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else {
            textView = null;
        }
        if (textView == null) {
            return;
        }
        if (!ps7.h()) {
            textView.setVisibility(8);
            return;
        }
        textView.setClickable(true);
        COUIChangeTextUtil.adaptFontSize(textView, 3);
        textView.setOnClickListener(new nm2(textView, 2));
        COUITextViewCompatUtil.setPressRippleDrawable(textView);
        if (ResourceUtils.e(textView.getContext())) {
            Drawable drawable = textView.getContext().getDrawable(R$drawable.basebiz_filing_info_arrow_left);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            textView.setCompoundDrawables(drawable, null, null, null);
        } else {
            Drawable drawable2 = textView.getContext().getDrawable(R$drawable.basebiz_filing_info_arrow);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            }
            textView.setCompoundDrawables(null, null, drawable2, null);
        }
        Rect rect = new Rect();
        iy7 iy7 = new iy7();
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iy7.a(context, textView.getText().toString(), rect);
        textView.setOnLongClickListener(new View.OnLongClickListener(textView, iy7, rect) { // from class: com.oplus.aiunit.vision.u1k

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f10620a;
            public final /* synthetic */ iy7 b;
            public final /* synthetic */ Rect c;

            {
                this.f10620a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                Activity activity;
                TextView textView2 = this.f10620a;
                Intrinsics.checkNotNullParameter(textView2, "$this_apply");
                iy7 iy72 = this.b;
                Intrinsics.checkNotNullParameter(iy72, "$filingPopupWindow");
                Rect rect2 = this.c;
                Intrinsics.checkNotNullParameter(rect2, "$rect");
                Context context2 = textView2.getContext();
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                if (activity == null) {
                    return true;
                }
                if (activity.isFinishing() || activity.isDestroyed()) {
                    kg8.e("SettingFlingBottomPreference", "activity is not ready", null);
                    return true;
                }
                Intrinsics.checkNotNull(view2);
                iy72.b(activity, rect2, view2);
                return true;
            }
        });
    }
}
