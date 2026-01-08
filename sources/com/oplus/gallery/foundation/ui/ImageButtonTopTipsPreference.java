package com.oplus.gallery.foundation.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.aiunit.vision.de8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageButtonTopTipsPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ui/ImageButtonTopTipsPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nImageButtonTopTipsPreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageButtonTopTipsPreference.kt\ncom/oplus/gallery/foundation/ui/ImageButtonTopTipsPreference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes9.dex */
public final class ImageButtonTopTipsPreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public Integer f13993a;
    public View.OnClickListener b;
    public COUIDefaultTopTips c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageButtonTopTipsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutResource(R$layout.common_top_tips_preference);
        setSelectable(false);
    }

    public final void a(Integer num, de8 de8) {
        this.f13993a = num;
        this.b = de8;
        COUIDefaultTopTips cOUIDefaultTopTips = this.c;
        if (cOUIDefaultTopTips != null) {
            if (num != null) {
                cOUIDefaultTopTips.setCloseDrawable(ContextCompat.getDrawable(cOUIDefaultTopTips.getContext(), num.intValue()));
            }
            cOUIDefaultTopTips.setCloseBtnListener(de8);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUIDefaultTopTips cOUIDefaultTopTips;
        View view;
        super.onBindViewHolder(preferenceViewHolder);
        String str = null;
        if (preferenceViewHolder == null || (view = preferenceViewHolder.itemView) == null) {
            cOUIDefaultTopTips = null;
        } else {
            cOUIDefaultTopTips = (COUIDefaultTopTips) view.findViewById(R$id.top_tip_view);
        }
        this.c = cOUIDefaultTopTips;
        if (cOUIDefaultTopTips != null) {
            CharSequence title = getTitle();
            if (title != null) {
                str = title.toString();
            }
            cOUIDefaultTopTips.setTipsText(str);
            cOUIDefaultTopTips.setStartIcon(getIcon());
            Integer num = this.f13993a;
            if (num != null) {
                cOUIDefaultTopTips.setCloseDrawable(ContextCompat.getDrawable(cOUIDefaultTopTips.getContext(), num.intValue()));
                cOUIDefaultTopTips.setCloseBtnListener(this.b);
            }
            View findViewById = cOUIDefaultTopTips.findViewById(R$id.title);
            if (findViewById != null) {
                Intrinsics.checkNotNull(findViewById);
                findViewById.setTextDirection(2);
                findViewById.setTextAlignment(5);
            }
        }
    }

    public /* synthetic */ ImageButtonTopTipsPreference(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
