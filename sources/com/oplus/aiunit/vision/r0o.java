package com.oplus.aiunit.vision;

/* compiled from: WatermarkTypeItemViewData.kt */
/* loaded from: classes10.dex */
public final class r0o extends sl6 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9230a;
    public int b;
    public CharSequence c;
    public final jh2 d;

    public r0o() {
        this(0, 0, null, null, 15);
    }

    @Override // com.oplus.aiunit.vision.tyl
    public final CharSequence getText() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.tyl
    public final int getTextId() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fy1
    public final int getViewId() {
        return this.f9230a;
    }

    @Override // com.oplus.aiunit.vision.tyl
    public final void setText(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // com.oplus.aiunit.vision.tyl
    public final void setTextId(int i) {
        this.b = i;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0o(int i, int i2, String str, jh2 jh2, int i3) {
        super(0, false, false, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777215, null);
        int i4 = (i3 & 1) != 0 ? -1 : i;
        int i5 = (i3 & 2) != 0 ? 0 : i2;
        String str2 = (i3 & 4) != 0 ? null : str;
        jh2 jh22 = (i3 & 8) != 0 ? null : jh2;
        this.f9230a = i4;
        this.b = i5;
        this.c = str2;
        this.d = jh22;
    }
}
