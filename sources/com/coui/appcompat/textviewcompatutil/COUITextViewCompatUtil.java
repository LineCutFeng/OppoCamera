package com.coui.appcompat.textviewcompatutil;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.version.COUICompatUtil;
import com.support.appcompat.R$dimen;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class COUITextViewCompatUtil {
    private static final String TAG = "COUITextViewCompatUtil";
    private static final String TEXT_VIEW_WRAPPER = "android.view.OplusBaseView";
    private static String mTextViewCompatName;

    private static boolean canReachFrameworkWrapper() {
        try {
            Class.forName(TEXT_VIEW_WRAPPER);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static float getParaSpacing(TextView textView) {
        String str;
        if (canReachFrameworkWrapper()) {
            str = TEXT_VIEW_WRAPPER;
        } else {
            str = COUICompatUtil.getInstance().getBaseViewName();
        }
        mTextViewCompatName = str;
        try {
            return reflectGetParaSpacing(textView);
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
            return 0.0f;
        }
    }

    private static float reflectGetParaSpacing(TextView textView) {
        Method declaredMethod = Class.forName(mTextViewCompatName).getDeclaredMethod("getParaSpacing", new Class[0]);
        declaredMethod.setAccessible(true);
        return ((Float) declaredMethod.invoke(textView, new Object[0])).floatValue();
    }

    private static void reflectSetParaSpacing(TextView textView, float f) {
        Method declaredMethod = Class.forName(mTextViewCompatName).getDeclaredMethod("setParaSpacing", Float.TYPE);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(textView, Float.valueOf(f));
    }

    public static void setButtonTextView(TextView textView) {
        setPressRippleDrawable(textView);
        COUIChangeTextUtil.adaptFontSize(textView, 4);
    }

    public static boolean setParaSpacing(TextView textView, float f) {
        String str;
        if (canReachFrameworkWrapper()) {
            str = TEXT_VIEW_WRAPPER;
        } else {
            str = COUICompatUtil.getInstance().getBaseViewName();
        }
        mTextViewCompatName = str;
        try {
            reflectSetParaSpacing(textView, f);
            return true;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
            return false;
        }
    }

    public static void setPressRippleDrawable(TextView textView) {
        setPressRippleDrawable(textView, false);
    }

    public static void setPressRippleDrawable(View view, boolean z) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-2, -2);
            } else {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            view.setLayoutParams(layoutParams);
            if (!z) {
                int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_vertical);
                int dimensionPixelOffset2 = view.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_horizontal);
                view.setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
            }
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(view.getContext());
            cOUIMaskRippleDrawable.setCustomRippleMask();
            view.setBackground(cOUIMaskRippleDrawable);
            COUIDarkModeUtil.setForceDarkAllow(view, false);
            if (ViewCompat.getAccessibilityDelegate(view) == null) {
                ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil.1
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public void onInitializeAccessibilityNodeInfo(@NonNull View view2, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
                    }
                });
            }
        }
    }
}
