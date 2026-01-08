package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

/* loaded from: classes.dex */
public final class c extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    public Throwable f859a;

    public c(String str, Exception exc) {
        super(str);
        this.f859a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f859a;
    }
}
