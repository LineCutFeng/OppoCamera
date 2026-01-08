package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl;
import java.util.List;

/* compiled from: IWatermarkStyleOperator.kt */
/* loaded from: classes9.dex */
public interface iqa {

    /* compiled from: IWatermarkStyleOperator.kt */
    /* loaded from: classes9.dex */
    public interface a {
        WatermarkStyleOperatorImpl.a a(int i, int i2, String str);

        WatermarkStyleOperatorImpl.a b(int i, int i2, int i3, int i4);

        WatermarkStyleOperatorImpl.a c(float f, int i, String str);

        WatermarkStyleOperatorImpl.a d(String str, String str2);

        WatermarkStyleOperatorImpl.a e(int i, String str, boolean z);

        WatermarkStyleOperatorImpl.a f(int i, String str, String str2);

        WatermarkStyleOperatorImpl.a g(int i);
    }

    void a(int i, int i2);

    void b(int i, String str);

    void c(int i, List list, List list2, List list3);

    void d(String str);

    void e(boolean z);

    WatermarkStyleOperatorImpl.a edit();

    void f();

    void g(int i, List<String> list);

    void h(jsn jsn);

    void i(boolean z);

    void j();

    void k(boolean z);

    @WorkerThread
    void l(t90 t90, boolean z);

    void m();

    int n(int i, int i2);

    void o(FrameBackgroundColor frameBackgroundColor, String str);

    void p(int i, String str);

    WatermarkMasterStyle q();

    @WorkerThread
    void r();

    @WorkerThread
    void s(t90 t90, boolean z);

    void t();

    void u(WatermarkMasterStyle watermarkMasterStyle, boolean z);
}
