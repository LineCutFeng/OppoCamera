package com.oplus.gallery.foundation.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextButtonTopTipsPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ui/TextButtonTopTipsPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTextButtonTopTipsPreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextButtonTopTipsPreference.kt\ncom/oplus/gallery/foundation/ui/TextButtonTopTipsPreference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes9.dex */
public final class TextButtonTopTipsPreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public Integer f13994a;
    public View.OnClickListener b;
    public COUIDefaultTopTips c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextButtonTopTipsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutResource(R$layout.common_top_tips_preference);
        setSelectable(false);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUIDefaultTopTips cOUIDefaultTopTips;
        String str;
        View view;
        super.onBindViewHolder(preferenceViewHolder);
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
            } else {
                str = null;
            }
            cOUIDefaultTopTips.setTipsText(str);
            cOUIDefaultTopTips.setStartIcon(getIcon());
            cOUIDefaultTopTips.setPositiveButton(null);
            cOUIDefaultTopTips.setPositiveButtonListener(this.b);
            Integer num = this.f13994a;
            if (num != null) {
                cOUIDefaultTopTips.setPositiveButton(cOUIDefaultTopTips.getContext().getString(num.intValue()));
            }
            cOUIDefaultTopTips.setNegativeButton(null);
            cOUIDefaultTopTips.setNegativeButtonListener(null);
            View findViewById = cOUIDefaultTopTips.findViewById(R$id.title);
            if (findViewById != null) {
                Intrinsics.checkNotNull(findViewById);
                findViewById.setTextDirection(2);
                findViewById.setTextAlignment(5);
            }
        }
    }

    public /* synthetic */ TextButtonTopTipsPreference(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
