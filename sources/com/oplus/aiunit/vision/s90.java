package com.oplus.aiunit.vision;

/* compiled from: AiWatermarkElementExtInfo.kt */
/* loaded from: classes9.dex */
public final class s90 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9803a;
    public final short b;
    public final String c;
    public final String d;
    public final String e;
    public final short f;
    public final String g;
    public final boolean h;

    /* compiled from: AiWatermarkElementExtInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f9804a;
        public short b = -1;
        public String c = "";
        public String d = "";
        public String e = "";
        public short f = -1;
        public String g = "";
        public boolean h = true;
    }

    public s90(a aVar) {
        int i = aVar.f9804a;
        short s = aVar.b;
        String str = aVar.c;
        String str2 = aVar.d;
        String str3 = aVar.e;
        short s2 = aVar.f;
        String str4 = aVar.g;
        boolean z = aVar.h;
        this.f9803a = i;
        this.b = s;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = s2;
        this.g = str4;
        this.h = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiWatermarkElementExtInfo(elementId=");
        sb.append(this.f9803a);
        sb.append(", textSource=");
        sb.append((int) this.b);
        sb.append(", content='");
        sb.append(this.c);
        sb.append("', aiContent='");
        sb.append(this.d);
        sb.append("', logoResName='");
        sb.append(this.e);
        sb.append("', bitmapType=");
        sb.append((int) this.f);
        sb.append(", bitmap='");
        sb.append(this.g);
        sb.append(", visible=");
        return c21.b(sb, this.h, "')");
    }
}
