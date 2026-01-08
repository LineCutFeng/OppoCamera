package com.oplus.gallery.settingpage.widget.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.ax6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.yt4;
import com.oplus.gallery.settingpage.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TipsSwitchPreference.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/settingpage/widget/preference/TipsSwitchPreference;", "Lcom/coui/appcompat/preference/COUISwitchPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TipsSwitchPreference extends COUISwitchPreference {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15412a;

    /* compiled from: TipsSwitchPreference.kt */
    /* loaded from: classes10.dex */
    public static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public String f15413a = "";
        public COUIToolTips b;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Unit unit;
            Intrinsics.checkNotNullParameter(view, "view");
            COUIToolTips cOUIToolTips = this.b;
            if (cOUIToolTips != null) {
                cOUIToolTips.show(view);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
            if (yt4.b(view.getContext())) {
                kg8.K("TipsSwitchPreference", "[onClick] skip show tool tips, activity invalid, content :" + this.f15413a, null);
                return;
            }
            COUIToolTips cOUIToolTips2 = new COUIToolTips(view.getContext(), 1);
            cOUIToolTips2.setDismissOnTouchOutside(true);
            cOUIToolTips2.setContent(this.f15413a);
            cOUIToolTips2.show(view);
            this.b = cOUIToolTips2;
        }
    }

    /* compiled from: TipsSwitchPreference.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TipsSwitchPreference(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.coui.appcompat.preference.COUISwitchPreference, androidx.preference.SwitchPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(preferenceViewHolder, "holder");
        super.onBindViewHolder(preferenceViewHolder);
        View findViewById = preferenceViewHolder.findViewById(R$id.setting_title_right_icon);
        TextView textView = null;
        if (findViewById instanceof ImageView) {
            imageView = (ImageView) findViewById;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setOnClickListener((a) this.f15412a.getValue());
        }
        View dividerStartAlignView = getDividerStartAlignView();
        if (dividerStartAlignView instanceof TextView) {
            textView = (TextView) dividerStartAlignView;
        }
        if (textView != null) {
            textView.post(new ax6(1, textView, imageView));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TipsSwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TipsSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.switchPreferenceStyle : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TipsSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15412a = LazyKt.lazy(b.INSTANCE);
    }
}
