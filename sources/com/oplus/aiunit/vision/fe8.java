package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import com.oplus.gallery.pictureeditorpage.gl.widget.a;

/* compiled from: GLActionBarHelper.java */
/* loaded from: classes10.dex */
public final class fe8 implements zaa {

    /* renamed from: a  reason: collision with root package name */
    public final q8h f4096a;
    public final a b;
    public final n79 c = new n79();

    public fe8(BasePictureFragment basePictureFragment, a aVar) {
        this.f4096a = basePictureFragment;
        this.b = aVar;
        f();
        basePictureFragment.r0();
    }

    public static String h(int i, Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getResources().getString(i);
        } catch (Resources.NotFoundException e) {
            kg8.I("GLActionBarHelper", "getTitle, exception, e = " + e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void a() {
        this.c.getClass();
        if (this.b == null) {
            kg8.K("GLActionBarHelper", "setBackTitle resId, getGLActionBar() is null!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void b() {
        this.c.getClass();
        a aVar = this.b;
        if (aVar != null) {
            aVar.z.T("");
        } else {
            kg8.K("GLActionBarHelper", "resetBackTitleText, getGLActionBar() is null!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void c() {
        this.c.getClass();
        if (this.b == null) {
            kg8.K("GLActionBarHelper", "setBackTitle, getGLActionBar() is null!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void d(boolean z) {
        int i;
        int i2;
        a aVar = this.b;
        if (aVar != null) {
            int i3 = 0;
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            int i4 = i | 8;
            aVar.q = i4;
            if ((i4 & 8) == 8) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            wf8 wf8 = aVar.y;
            if (wf8 != null) {
                wf8.K(i2 ^ 1);
            }
            wf8 wf82 = aVar.A;
            if (wf82 != null) {
                if (i2 == 0 || TextUtils.isEmpty(wf82.M())) {
                    aVar.A.K(1);
                } else {
                    aVar.A.K(0);
                }
            }
            if ((aVar.q & 4) == 4) {
                i3 = 1;
            }
            wf8 wf83 = aVar.z;
            if (wf83 != null) {
                wf83.K(i3 ^ 1);
                if (i3 == 0) {
                    aVar.z.T("");
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final a e() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void f() {
        q8h q8h = this.f4096a;
        q8h.d0();
        q8h.getResources().getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_default_top_padding);
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final int getVisibility() {
        return !this.b.T();
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void setVisibility(int i) {
        a aVar = this.b;
        if (i == 0) {
            if (!aVar.T()) {
                aVar.K(0);
            }
        } else if (aVar.T()) {
            aVar.K(1);
        }
    }

    @Override // com.oplus.aiunit.vision.zaa
    public final void g() {
    }
}
