package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.oplus.aiunit.vision.ifo;
import com.oplus.aiunit.vision.jc3;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.aiunit.vision.wfo;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.api.a.c;

/* loaded from: classes11.dex */
public final class a<O extends c> {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC1053a<?, O> f15974a;
    public final f<?> b;
    public final boolean c;

    /* renamed from: com.oplus.ocs.base.common.api.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static abstract class AbstractC1053a<T extends e, O> extends d<T, O> {
        public abstract T buildClient(Context context, Looper looper, jc3 jc3, O o);
    }

    /* loaded from: classes11.dex */
    public static class b<C> {
    }

    /* loaded from: classes11.dex */
    public interface c {

        /* renamed from: com.oplus.ocs.base.common.api.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static class C1054a implements c {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class d<T, O> {
        public static final int API_PRIORITY_GAMES = 1;
        public static final int API_PRIORITY_OTHER = Integer.MAX_VALUE;
        public static final int API_PRIORITY_PLUS = 2;

        public int getPriority() {
            return Integer.MAX_VALUE;
        }
    }

    /* loaded from: classes11.dex */
    public interface e {
        <T> void addQueue(f<T> fVar);

        void connect();

        void disconnect();

        AuthResult getAuthResult();

        int getMinApkVersion();

        IBinder getRemoteService();

        boolean isConnected();

        void setOnCapabilityAuthListener(wfo wfo);

        void setOnClearListener(ifo ifo);

        void setOnConnectionFailedListener(m9e m9e, Handler handler);

        void setOnConnectionSucceedListener(n9e n9e, Handler handler);
    }

    /* loaded from: classes11.dex */
    public static class f<C extends e> extends b<C> {
    }

    public a() {
        throw null;
    }

    public a(AbstractC1053a aVar, f fVar) {
        this.f15974a = aVar;
        this.b = fVar;
        this.c = true;
    }

    public final f<?> a() {
        f<?> fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalStateException("This API was constructed with null clientKey.");
    }
}
