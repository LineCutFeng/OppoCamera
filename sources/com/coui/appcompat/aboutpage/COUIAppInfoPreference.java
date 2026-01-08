package com.coui.appcompat.aboutpage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.res.ResourcesCompat;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.aboutpage.COUIAppInfoPreference;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.support.component.R$dimen;
import com.support.component.R$id;
import com.support.component.R$layout;
import com.support.component.R$styleable;
import com.support.poplist.R$drawable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIAppInfoPreference.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0016J\u0018\u0010-\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010.\u001a\u00020/H\u0002R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/coui/appcompat/aboutpage/COUIAppInfoPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "appIcon", "Landroid/graphics/drawable/Drawable;", "getAppIcon", "()Landroid/graphics/drawable/Drawable;", "setAppIcon", "(Landroid/graphics/drawable/Drawable;)V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", RequestParamConstant.PARAM_KEY_APP_VERSION, "getAppVersion", "setAppVersion", "copyFinishText", "getCopyFinishText", "setCopyFinishText", "copyText", "getCopyText", "setCopyText", "popupWindow", "Lcom/coui/appcompat/poplist/COUIPopupWindow;", "toast", "Landroid/widget/Toast;", "initPopupWindow", "", "drawableRect", "Landroid/graphics/Rect;", "onBindViewHolder", "holder", "Landroidx/preference/PreferenceViewHolder;", "showPopupWindow", "view", "Landroid/view/View;", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIAppInfoPreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIAppInfoPreference.kt\ncom/coui/appcompat/aboutpage/COUIAppInfoPreference\n+ 2 Locale.kt\nandroidx/core/text/LocaleKt\n*L\n1#1,199:1\n33#2:200\n*S KotlinDebug\n*F\n+ 1 COUIAppInfoPreference.kt\ncom/coui/appcompat/aboutpage/COUIAppInfoPreference\n*L\n194#1:200\n*E\n"})
/* loaded from: classes5.dex */
public final class COUIAppInfoPreference extends COUIPreference {
    private Drawable appIcon;
    private String appName;
    private String appVersion;
    private String copyFinishText;
    private String copyText;
    private COUIPopupWindow popupWindow;
    private Toast toast;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public COUIAppInfoPreference(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void initPopupWindow(Rect rect) {
        COUIPopupWindow cOUIPopupWindow = new COUIPopupWindow(getContext());
        cOUIPopupWindow.setContentView(LayoutInflater.from(getContext()).inflate(R$layout.coui_component_popup_window_layout, (ViewGroup) null, false));
        Drawable drawable = ResourcesCompat.getDrawable(getContext().getResources(), R$drawable.coui_popup_window_bg, null);
        if (drawable != null) {
            drawable.getPadding(rect);
            cOUIPopupWindow.setBackgroundDrawable(drawable);
        }
        TextView textView = (TextView) cOUIPopupWindow.getContentView().findViewById(R$id.popup_window_copy_body);
        textView.setText(this.copyText);
        textView.setOnClickListener(new View.OnClickListener(textView, this, cOUIPopupWindow) { // from class: com.oplus.aiunit.vision.hj2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f5102a;
            public final /* synthetic */ COUIAppInfoPreference b;
            public final /* synthetic */ COUIPopupWindow c;

            {
                this.f5102a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                COUIAppInfoPreference.a(this.f5102a, this.b, this.c, view);
            }
        });
        cOUIPopupWindow.setDismissTouchOutside(true);
        this.popupWindow = cOUIPopupWindow;
    }

    /* access modifiers changed from: private */
    public static final void initPopupWindow$lambda$11$lambda$10$lambda$9(TextView textView, COUIAppInfoPreference cOUIAppInfoPreference, COUIPopupWindow cOUIPopupWindow, View view) {
        Intrinsics.checkNotNullParameter(cOUIAppInfoPreference, "this$0");
        Intrinsics.checkNotNullParameter(cOUIPopupWindow, "$this_apply$1");
        Object systemService = textView.getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, cOUIAppInfoPreference.appVersion));
        Toast toast = cOUIAppInfoPreference.toast;
        if (toast != null) {
            toast.cancel();
        }
        String str = cOUIAppInfoPreference.copyFinishText;
        if (str != null) {
            Toast makeText = Toast.makeText(textView.getContext().getApplicationContext(), str, 0);
            makeText.show();
            cOUIAppInfoPreference.toast = makeText;
        }
        cOUIPopupWindow.dismiss();
    }

    /* access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$5$lambda$4(COUIAppInfoPreference cOUIAppInfoPreference, Rect rect, TextView textView, View view) {
        Intrinsics.checkNotNullParameter(cOUIAppInfoPreference, "this$0");
        Intrinsics.checkNotNullParameter(rect, "$drawableRect");
        Intrinsics.checkNotNullParameter(textView, "$this_apply");
        if (cOUIAppInfoPreference.copyText == null) {
            return true;
        }
        if (cOUIAppInfoPreference.popupWindow == null) {
            cOUIAppInfoPreference.initPopupWindow(rect);
        }
        cOUIAppInfoPreference.showPopupWindow(rect, textView);
        return true;
    }

    private final void showPopupWindow(Rect rect, View view) {
        TextView textView;
        Integer num;
        float f;
        int i;
        int i2;
        TextPaint paint;
        View contentView;
        COUIPopupWindow cOUIPopupWindow = this.popupWindow;
        Integer num2 = null;
        if (cOUIPopupWindow == null || (contentView = cOUIPopupWindow.getContentView()) == null) {
            textView = null;
        } else {
            textView = (TextView) contentView.findViewById(R$id.popup_window_copy_body);
        }
        if (textView != null) {
            num = Integer.valueOf(textView.getPaddingStart());
        } else {
            num = null;
        }
        if (textView != null) {
            num2 = Integer.valueOf(textView.getPaddingEnd());
        }
        if (textView == null || (paint = textView.getPaint()) == null) {
            f = 0.0f;
        } else {
            f = paint.measureText(this.copyText);
        }
        int i3 = rect.left + rect.right;
        int i4 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i5 = i3 + i;
        if (num2 != null) {
            i4 = num2.intValue();
        }
        int measuredWidth = (((i5 + i4) + ((int) f)) - view.getMeasuredWidth()) / 2;
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_copy_window_margin_bottom) + getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_copy_window_height) + view.getMeasuredHeight() + rect.top;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        if (TextUtils.getLayoutDirectionFromLocale(locale) == 1) {
            i2 = (-view.getMeasuredWidth()) - measuredWidth;
        } else {
            i2 = -measuredWidth;
        }
        COUIPopupWindow cOUIPopupWindow2 = this.popupWindow;
        if (cOUIPopupWindow2 != null) {
            cOUIPopupWindow2.showAsDropDown(view, i2, -dimensionPixelOffset);
        }
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getCopyFinishText() {
        return this.copyFinishText;
    }

    public final String getCopyText() {
        return this.copyText;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        Intrinsics.checkNotNullParameter(preferenceViewHolder, "holder");
        super.onBindViewHolder(preferenceViewHolder);
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R$id.about_app_icon);
        if (imageView != null) {
            ViewParent parent = imageView.getParent();
            if (parent != null) {
                Intrinsics.checkNotNullExpressionValue(parent, "parent");
                imageView.setOnClickListener(null);
                imageView.setBackground(null);
            }
            imageView.setImageDrawable(this.appIcon);
            imageView.setContentDescription(this.appName);
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(R$id.about_app_name);
        if (textView != null) {
            textView.setText(this.appName);
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R$id.about_app_version);
        if (textView2 != null) {
            textView2.setText(this.appVersion);
            textView2.setOnLongClickListener(new View.OnLongClickListener(new Rect(), textView2) { // from class: com.oplus.aiunit.vision.ij2
                public final /* synthetic */ Rect b;
                public final /* synthetic */ TextView c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return COUIAppInfoPreference.b(COUIAppInfoPreference.this, this.b, this.c, view);
                }
            });
        }
    }

    public final void setAppIcon(Drawable drawable) {
        this.appIcon = drawable;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setCopyFinishText(String str) {
        this.copyFinishText = str;
    }

    public final void setCopyText(String str) {
        this.copyText = str;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public COUIAppInfoPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.preferenceStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public COUIAppInfoPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIAppInfoPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutResource(R$layout.coui_component_preference_application_info);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAppInfoPreference, 0, 0);
        this.appName = obtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_appName);
        this.appIcon = obtainStyledAttributes.getDrawable(R$styleable.COUIAppInfoPreference_appIcon);
        this.appVersion = obtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_appVersion);
        this.copyText = obtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_copyText);
        this.copyFinishText = obtainStyledAttributes.getString(R$styleable.COUIAppInfoPreference_copyFinishText);
        obtainStyledAttributes.recycle();
    }
}
