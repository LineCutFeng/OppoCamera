package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.oplus.gallery.basebiz.R$string;
import com.support.component.R$dimen;
import com.support.component.R$id;
import com.support.component.R$layout;
import com.support.poplist.R$drawable;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilingPopupWindow.kt */
@SourceDebugExtension({"SMAP\nFilingPopupWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilingPopupWindow.kt\ncom/oplus/gallery/settingpage/FilingPopupWindow\n+ 2 Locale.kt\nandroidx/core/text/LocaleKt\n*L\n1#1,95:1\n33#2:96\n*S KotlinDebug\n*F\n+ 1 FilingPopupWindow.kt\ncom/oplus/gallery/settingpage/FilingPopupWindow\n*L\n88#1:96\n*E\n"})
/* loaded from: classes10.dex */
public final class iy7 {

    /* renamed from: a  reason: collision with root package name */
    public COUIPopupWindow f5677a;

    @SuppressLint({"ClipboardManagerDetector"})
    public final void a(Context context, String str, Rect rect) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rect, "drawableRect");
        Intrinsics.checkNotNullParameter(str, "textContent");
        COUIPopupWindow cOUIPopupWindow = new COUIPopupWindow(context);
        cOUIPopupWindow.setContentView(LayoutInflater.from(context).inflate(R$layout.coui_component_popup_window_layout, (ViewGroup) null, false));
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R$drawable.coui_popup_window_bg, null);
        if (drawable != null) {
            drawable.getPadding(rect);
            cOUIPopupWindow.setBackgroundDrawable(drawable);
        }
        TextView textView = (TextView) cOUIPopupWindow.getContentView().findViewById(R$id.popup_window_copy_body);
        textView.setText(textView.getResources().getString(R$string.common_copy_to));
        textView.setOnClickListener(new View.OnClickListener(context, str, cOUIPopupWindow) { // from class: com.oplus.aiunit.vision.hy7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f5265a;
            public final /* synthetic */ String b;
            public final /* synthetic */ COUIPopupWindow c;

            {
                this.f5265a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context context2 = this.f5265a;
                Intrinsics.checkNotNullParameter(context2, "$context");
                String str2 = this.b;
                Intrinsics.checkNotNullParameter(str2, "$textContent");
                COUIPopupWindow cOUIPopupWindow2 = this.c;
                Intrinsics.checkNotNullParameter(cOUIPopupWindow2, "$this_apply");
                Object systemService = context2.getSystemService("clipboard");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, str2));
                kim.h(context2.getString(R$string.base_copied));
                cOUIPopupWindow2.dismiss();
            }
        });
        cOUIPopupWindow.setDismissTouchOutside(true);
        this.f5677a = cOUIPopupWindow;
    }

    public final void b(Activity activity, Rect rect, View view) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(rect, "drawableRect");
        Intrinsics.checkNotNullParameter(view, "view");
        int dimensionPixelOffset = ((activity.getResources().getDimensionPixelOffset(R$dimen.coui_component_copy_window_width) + (rect.left + rect.right)) - view.getMeasuredWidth()) / 2;
        int dimensionPixelOffset2 = activity.getResources().getDimensionPixelOffset(R$dimen.coui_component_copy_window_margin_bottom) + activity.getResources().getDimensionPixelOffset(R$dimen.coui_component_copy_window_height) + view.getMeasuredHeight() + rect.top;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        if (TextUtils.getLayoutDirectionFromLocale(locale) == 1) {
            i = (-view.getMeasuredWidth()) - dimensionPixelOffset;
        } else {
            i = -dimensionPixelOffset;
        }
        COUIPopupWindow cOUIPopupWindow = this.f5677a;
        if (cOUIPopupWindow != null) {
            cOUIPopupWindow.showAsDropDown(view, i, -dimensionPixelOffset2);
        }
    }
}
