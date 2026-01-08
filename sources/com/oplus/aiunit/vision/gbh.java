package com.oplus.aiunit.vision;

/* compiled from: PlayInfo.java */
/* loaded from: classes7.dex */
public final class gbh {

    /* renamed from: a  reason: collision with root package name */
    public String f4510a = null;
    public final jbh b = new jbh();
    public String c = null;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public double h = 1.0d;
    public String i = null;

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayInfo {mCurrentPlayer='");
        sb.append(this.f4510a);
        sb.append("', mPlayState='");
        sb.append(this.b.f5826a);
        sb.append("', mCurrentPlayUniqueId='");
        sb.append(this.c);
        sb.append("', mPosition='");
        sb.append(this.d);
        sb.append("', mDuration='");
        sb.append(this.e);
        sb.append("', mVolume='");
        sb.append(this.f);
        sb.append("', mMuted='");
        sb.append(this.g);
        sb.append("', mPlaySpeed='");
        sb.append(this.h);
        sb.append("', mCustomExtra='");
        return vdo.a(sb, this.i, "'}");
    }
}
