package javolution.context;

import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;

/* loaded from: classes4.dex */
public abstract class SecurityContext extends Context {
    private static volatile SecurityContext _Default = new c(null);
    public static final br4<Class<? extends SecurityContext>> DEFAULT = new a();

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(c.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new c(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends SecurityContext {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        gsd.f(new b(), c.class);
    }

    public static SecurityContext getCurrentSecurityContext() {
        for (Context currentContext = Context.getCurrentContext(); currentContext != null; currentContext = currentContext.getOuter()) {
            if (currentContext instanceof SecurityContext) {
                return (SecurityContext) currentContext;
            }
        }
        return _Default;
    }

    public static SecurityContext getDefault() {
        return _Default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [javolution.context.Context] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // javolution.context.Context
    public final void enterAction() {
        SecurityContext securityContext = _Default;
        ?? r2 = this;
        while (true) {
            Context outer = r2.getOuter();
            if (outer == null) {
                break;
            }
            boolean z = outer instanceof SecurityContext;
            r2 = outer;
            if (z) {
                securityContext = (SecurityContext) outer;
                break;
            }
        }
        if (!securityContext.isReplaceable()) {
            throw new SecurityException("Current Security Context not Replaceable");
        }
    }

    public boolean isConfigurable(br4 br4) {
        return true;
    }

    public boolean isReplaceable() {
        return true;
    }

    @Override // javolution.context.Context
    public final void exitAction() {
    }
}
