package javolution.context;

/* loaded from: classes4.dex */
public class ConcurrentException extends RuntimeException {
    private static final long serialVersionUID = 1;
    private Throwable _cause;

    public ConcurrentException(Throwable th) {
        this._cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._cause;
    }
}
