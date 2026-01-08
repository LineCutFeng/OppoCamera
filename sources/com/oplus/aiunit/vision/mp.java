package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.HashMap;

/* compiled from: AbstractBeautySheet.java */
/* loaded from: classes10.dex */
public abstract class mp extends ljk {
    public BeautyEntry r;
    public HashMap s;
    public HashMap t;
    public sz1 u;
    public tz1 v;
    public int w = 0;

    public mp() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void E(boolean z) {
        yyl yyl = this.c.b.f;
        if (yyl == null) {
            kg8.I("AbstractBeautySheet", "onCompare, postTexture is null!");
        } else if (!z) {
            int i = this.w;
            if (i != 0) {
                yyl.m(i);
                this.w = 0;
                this.d.d0(yyl);
                return;
            }
            kg8.I("AbstractBeautySheet", "onCompare, currentId is invalid!");
        } else if (yyl.h()) {
            this.w = yyl.e();
            yyl.k(false);
            this.d.d0(yyl);
        } else {
            kg8.I("AbstractBeautySheet", "onCompare, texture not changed!");
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void F() {
        i02 i02 = (i02) this;
        a02 a02 = new a02(i02.f);
        i02.y = a02;
        a02.g(i02);
        super.F();
        zd6 zd6 = this.e;
        if (zd6 instanceof ue6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof xe6) {
                xe6 xe6 = (xe6) pe6;
                xe6.P = new qok(this, 5);
                tz1 tz1 = this.v;
                if (tz1 != null) {
                    this.u = tz1.b();
                    this.v.d = new rok(this);
                } else {
                    kg8.K("AbstractBeautySheet", "onCreate, BFBeautyProcessor is null!", null);
                }
                BeautyEntry beautyEntry = xe6.F;
                if (beautyEntry != null) {
                    this.r = beautyEntry;
                }
                HashMap hashMap = xe6.B;
                if (hashMap != null) {
                    this.s = hashMap;
                }
                HashMap hashMap2 = xe6.C;
                if (hashMap2 != null) {
                    this.t = hashMap2;
                }
            }
        }
    }

    public abstract void a0(BeautyEntry beautyEntry, HashMap hashMap);
}
