package javolution.context;

import javolution.util.FastMap;

/* loaded from: classes4.dex */
public class LocalContext extends Context {
    final FastMap _references = new FastMap();

    /* loaded from: classes4.dex */
    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public T f16346a;
        public boolean b;

        public a(T t) {
            this.f16346a = t;
        }

        public final T a() {
            T t;
            if (!this.b) {
                return this.f16346a;
            }
            for (Context currentContext = Context.getCurrentContext(); currentContext != null; currentContext = currentContext.getOuter()) {
                if ((currentContext instanceof LocalContext) && (t = (T) ((LocalContext) currentContext)._references.get(this)) != null) {
                    return t;
                }
            }
            return this.f16346a;
        }

        public final String toString() {
            return String.valueOf(a());
        }
    }

    public static void enter() {
        Context.enter(LocalContext.class);
    }

    public static void exit() {
        Context.exit(LocalContext.class);
    }

    @Override // javolution.context.Context
    public void exitAction() {
        this._references.clear();
    }

    @Override // javolution.context.Context
    public void enterAction() {
    }
}
