package com.oplus.gallery.standard_lib.ui.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.gallery.foundation.ui.R$styleable;
import com.support.bottomnavigation.R$id;
import kotlin.Metadata;

/* compiled from: GalleryRedDotListPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/preference/GalleryRedDotListPreference;", "Lcom/coui/appcompat/preference/COUIListPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryRedDotListPreference extends COUIListPreference {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15561a;
    public int b;
    public int c;

    public GalleryRedDotListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes;
        this.f15561a = true;
        if (context != null && (obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GalleryRedDotListPreference)) != null) {
            this.f15561a = obtainStyledAttributes.getBoolean(R$styleable.GalleryRedDotListPreference_common_hasRedDot, true);
            this.b = obtainStyledAttributes.getInt(R$styleable.GalleryRedDotListPreference_common_redDotMode, 0);
            this.c = obtainStyledAttributes.getInt(R$styleable.GalleryRedDotListPreference_common_redDotNum, 0);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // com.coui.appcompat.preference.COUIListPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUIHintRedDot cOUIHintRedDot;
        super.onBindViewHolder(preferenceViewHolder);
        if (preferenceViewHolder != null && preferenceViewHolder.itemView != null) {
            View findViewById = preferenceViewHolder.findViewById(R$id.red_dot);
            if (findViewById instanceof COUIHintRedDot) {
                cOUIHintRedDot = (COUIHintRedDot) findViewById;
            } else {
                cOUIHintRedDot = null;
            }
            if (cOUIHintRedDot != null) {
                cOUIHintRedDot.setLaidOut();
                if (this.f15561a) {
                    cOUIHintRedDot.setVisibility(0);
                    cOUIHintRedDot.setScaleX(1.0f);
                    cOUIHintRedDot.setScaleY(1.0f);
                    cOUIHintRedDot.setPointMode(this.b);
                    cOUIHintRedDot.setPointNumber(this.c);
                    return;
                }
                cOUIHintRedDot.setVisibility(8);
            }
        }
    }
}
