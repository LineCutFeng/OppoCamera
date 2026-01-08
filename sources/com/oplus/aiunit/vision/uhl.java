package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;

/* compiled from: SuperTextContract.kt */
/* loaded from: classes5.dex */
public interface uhl {
    void a();

    void b();

    void c();

    void d(float f, float f2);

    void e(int i, int i2, snb snb, String str);

    void f(boolean z);

    boolean g();

    i95 getDeepLinkManager();

    boolean getDoubleClickEnable();

    List<cil> getSuperTextEventListeners();

    sjl getSuperTextTouchEventCallback();

    float getToolBarHeight();

    Rect getViewGlobalRect();

    int getViewHeight();

    float getViewStartX();

    float getViewStartY();

    int getViewWidth();

    void h();

    void i(String str, int i, int i2, boolean z);

    boolean isStatic();

    void j();

    void k();

    void setLinkMenuStatus(boolean z);
}
