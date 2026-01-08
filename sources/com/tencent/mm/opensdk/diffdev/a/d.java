package com.tencent.mm.opensdk.diffdev.a;

import com.oplus.tbluniformeditor.plugins.transform.Const;

/* loaded from: classes4.dex */
public enum d {
    UUID_EXPIRED(402),
    UUID_CANCELED(403),
    UUID_SCANED(404),
    UUID_CONFIRM(Const.TRANSFORM_CODE_ROAD_COUNT_INVALID),
    UUID_KEEP_CONNECT(408),
    UUID_ERROR(500);
    

    /* renamed from: a  reason: collision with root package name */
    private int f16335a;

    d(int i) {
        this.f16335a = i;
    }

    public int a() {
        return this.f16335a;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "UUIDStatusCode:" + this.f16335a;
    }
}
