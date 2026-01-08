package io.reactivex.internal.util;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.vsd;
import java.io.Serializable;

/* loaded from: classes4.dex */
public enum NotificationLite {
    COMPLETE;

    /* loaded from: classes4.dex */
    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final mm5 d;

        public a(mm5 mm5) {
            this.d = mm5;
        }

        @Override // java.lang.Object
        public String toString() {
            return "NotificationLite.Disposable[" + this.d + "]";
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public b(Throwable th) {
            this.e = th;
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            Throwable th = this.e;
            Throwable th2 = ((b) obj).e;
            if (th == th2 || (th != null && th.equals(th2))) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public int hashCode() {
            return this.e.hashCode();
        }

        @Override // java.lang.Object
        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final qgl s;

        public c(qgl qgl) {
            this.s = qgl;
        }

        @Override // java.lang.Object
        public String toString() {
            return "NotificationLite.Subscription[" + this.s + "]";
        }
    }

    public static <T> boolean accept(Object obj, pgl<? super T> pgl) {
        if (obj == COMPLETE) {
            pgl.onComplete();
            return true;
        } else if (obj instanceof b) {
            pgl.onError(((b) obj).e);
            return true;
        } else {
            pgl.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, pgl<? super T> pgl) {
        if (obj == COMPLETE) {
            pgl.onComplete();
            return true;
        } else if (obj instanceof b) {
            pgl.onError(((b) obj).e);
            return true;
        } else if (obj instanceof c) {
            pgl.onSubscribe(((c) obj).s);
            return false;
        } else {
            pgl.onNext(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(mm5 mm5) {
        return new a(mm5);
    }

    public static Object error(Throwable th) {
        return new b(th);
    }

    public static mm5 getDisposable(Object obj) {
        return ((a) obj).d;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).e;
    }

    public static qgl getSubscription(Object obj) {
        return ((c) obj).s;
    }

    public static boolean isComplete(Object obj) {
        if (obj == COMPLETE) {
            return true;
        }
        return false;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static Object subscription(qgl qgl) {
        return new c(qgl);
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, vsd<? super T> vsd) {
        if (obj == COMPLETE) {
            vsd.onComplete();
            return true;
        } else if (obj instanceof b) {
            vsd.onError(((b) obj).e);
            return true;
        } else {
            vsd.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, vsd<? super T> vsd) {
        if (obj == COMPLETE) {
            vsd.onComplete();
            return true;
        } else if (obj instanceof b) {
            vsd.onError(((b) obj).e);
            return true;
        } else if (obj instanceof a) {
            vsd.onSubscribe(((a) obj).d);
            return false;
        } else {
            vsd.onNext(obj);
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }
}
