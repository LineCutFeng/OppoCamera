package com.oplus.aiunit.vision;

import com.oplus.log.core.CLoganProtocol;

/* compiled from: LoganProtocol.java */
/* loaded from: classes.dex */
public final class lfo implements tfo {

    /* renamed from: a  reason: collision with root package name */
    public CLoganProtocol f6750a;
    public boolean b;
    public ago c;

    @Override // com.oplus.aiunit.vision.tfo
    public final void logan_debug(boolean z) {
        CLoganProtocol cLoganProtocol = this.f6750a;
        if (cLoganProtocol != null) {
            cLoganProtocol.logan_debug(false);
        }
    }

    @Override // com.oplus.aiunit.vision.tfo
    public final void logan_flush() {
        CLoganProtocol cLoganProtocol = this.f6750a;
        if (cLoganProtocol != null) {
            cLoganProtocol.logan_flush();
        }
    }

    @Override // com.oplus.aiunit.vision.tfo
    public final void logan_init(String str, String str2, int i, String str3, String str4) {
        if (!this.b) {
            if (CLoganProtocol.isCloganSuccess()) {
                CLoganProtocol cLoganProtocol = new CLoganProtocol();
                this.f6750a = cLoganProtocol;
                cLoganProtocol.setOnLoganProtocolStatus(this.c);
                this.f6750a.logan_init(str, str2, i, str3, str4);
                this.b = true;
                return;
            }
            this.f6750a = null;
        }
    }

    @Override // com.oplus.aiunit.vision.tfo
    public final void logan_open(String str) {
        CLoganProtocol cLoganProtocol = this.f6750a;
        if (cLoganProtocol != null) {
            cLoganProtocol.logan_open(str);
        }
    }

    @Override // com.oplus.aiunit.vision.tfo
    public final void logan_write(int i, String str, long j, String str2, long j2) {
        CLoganProtocol cLoganProtocol = this.f6750a;
        if (cLoganProtocol != null) {
            cLoganProtocol.logan_write(i, str, j, str2, j2);
        }
    }

    @Override // com.oplus.aiunit.vision.tfo
    public final void setOnLoganProtocolStatus(ago ago) {
        throw null;
    }
}
