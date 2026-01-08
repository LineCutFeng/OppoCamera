package com.oplus.aiunit.vision;

/* compiled from: ExceptionHelper.java */
/* loaded from: classes4.dex */
public final class ed7 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f3643a = new a("No further exceptions");

    /* compiled from: ExceptionHelper.java */
    /* loaded from: classes4.dex */
    public static class a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public a(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
