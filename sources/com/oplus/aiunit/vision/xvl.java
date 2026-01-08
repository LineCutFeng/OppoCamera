package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$string;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TextEnhanceConstant.java */
/* loaded from: classes10.dex */
public final class xvl {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f12294a;

    static {
        ArrayList arrayList = new ArrayList();
        f12294a = arrayList;
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_origin, R$drawable.picture3d_enhance_effect_original, 0));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_auto, R$drawable.picture3d_enhance_effect_auto, 1));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_color_figure, R$drawable.picture3d_enhance_effect_color_figure, 3));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_color_text, R$drawable.picture3d_enhance_effect_color_text, 6));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_brightness, R$drawable.picture3d_enhance_effect_brightness, 4));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_gary_scale, R$drawable.picture3d_enhance_effect_gray_scale, 5));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_black_white, R$drawable.picture3d_enhance_effect_black_white, 2));
        arrayList.add(new yvl(R$string.picture3d_enhance_effect_ink_saving, R$drawable.picture3d_enhance_effect_ink_saving, 7));
    }

    public static yvl a(int i) {
        ArrayList arrayList = f12294a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yvl yvl = (yvl) it.next();
            if (i == yvl.c) {
                return yvl;
            }
        }
        return (yvl) arrayList.get(0);
    }
}
