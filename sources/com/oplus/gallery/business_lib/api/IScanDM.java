package com.oplus.gallery.business_lib.api;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.w15;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IScanDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IScanDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface IScanDM {
    ArrayList A(Bitmap bitmap, qlc qlc);

    Pair B(ContextWrapper contextWrapper, LinkedHashMap linkedHashMap);

    String C(int i, long j);

    void D(Context context);

    Integer E();

    List F(Context context, qwb qwb, CropRatio[] cropRatioArr);

    void G();

    int H();

    boolean I(int i, ArrayList arrayList);

    void J(int i, ArrayList arrayList, boolean z);

    String K(Context context);

    Boolean L();

    boolean M(ArrayList arrayList, int i, long j, boolean z);

    void N(int i);

    boolean O();

    int P();

    void Q();

    void R(boolean z);

    void S(int i);

    boolean T(int i, long j, ArrayList arrayList);

    Integer U();

    oz1[] V(ArrayList arrayList);

    boolean W(FragmentActivity fragmentActivity, long j, long j2, int i);

    String X();

    Boolean Y(int i);

    ArrayList Z(String str, long j);

    ArrayList a(int i, String... strArr);

    StringBuilder a0(Context context, qlc qlc);

    List b(List list, ArrayList arrayList, boolean z);

    void c(Context context);

    int d(List list, Context context);

    Object e(qlc qlc);

    List f(ArrayList arrayList);

    void g(Application application);

    String h(int i);

    void i();

    String j();

    boolean k(int i, int i2, long j, String str);

    Pair l(Context context, String str, long j, int i);

    ArrayList m(ArrayList arrayList);

    Integer n();

    Integer o();

    String p();

    String q();

    boolean r(Context context);

    void s(List<w15> list);

    ArrayList t(qlc qlc, boolean z);

    int u();

    Integer v();

    void w(ArrayList arrayList, boolean z);

    Rect[] x(Context context, Bitmap bitmap, String str, float[] fArr);

    ArrayList y(int i, String str, int... iArr);

    int z();
}
